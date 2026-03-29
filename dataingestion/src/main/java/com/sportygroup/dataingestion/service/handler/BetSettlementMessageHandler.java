package com.sportygroup.dataingestion.service.handler;

import com.sportygroup.dataingestion.model.StandardizedBetSettlement;
import com.sportygroup.dataingestion.model.request.SettlementMessage;
import com.sportygroup.dataingestion.service.BetSettlementFormatConverter;
import com.sportygroup.dataingestion.service.messagequeue.MessageQueuePublisher;

import java.util.List;

public class BetSettlementMessageHandler {

    private final List<BetSettlementFormatConverter> converters;
    private final MessageQueuePublisher messageQueuePublisher;

    public BetSettlementMessageHandler(List<BetSettlementFormatConverter> converters,
                                       MessageQueuePublisher messageQueuePublisher) {
        this.converters = converters;
        this.messageQueuePublisher = messageQueuePublisher;
    }

    public void handle(SettlementMessage settlementMessage) {
        BetSettlementFormatConverter converter = converters.stream()
                .filter(c -> c.supports(settlementMessage))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No suitable BetSettlementFormatConverter found for message type: " + settlementMessage.getClass()));

        StandardizedBetSettlement standardizedBetSettlement = converter.convert(settlementMessage);
        messageQueuePublisher.publish(standardizedBetSettlement);
    }
}
