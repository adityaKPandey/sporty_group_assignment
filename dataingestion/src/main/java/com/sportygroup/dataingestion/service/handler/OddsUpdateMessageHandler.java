package com.sportygroup.dataingestion.service.handler;

import com.sportygroup.dataingestion.model.StandardizedOddsUpdate;
import com.sportygroup.dataingestion.model.request.OddsUpdateMessage;
import com.sportygroup.dataingestion.service.OddsUpdateFormatConverter;
import com.sportygroup.dataingestion.service.messagequeue.MessageQueuePublisher;

import java.util.List;

public class OddsUpdateMessageHandler {

    private final List<OddsUpdateFormatConverter> converters;
    private final MessageQueuePublisher messageQueuePublisher;

    public OddsUpdateMessageHandler(List<OddsUpdateFormatConverter> converters,
                                    MessageQueuePublisher messageQueuePublisher) {
        this.converters = converters;
        this.messageQueuePublisher = messageQueuePublisher;
    }

    public void handle(OddsUpdateMessage oddsUpdateMessage) {
        OddsUpdateFormatConverter converter = converters.stream()
                .filter(c -> c.supports(oddsUpdateMessage))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No suitable OddsUpdateFormatConverter found for message type: " + oddsUpdateMessage.getClass()));

        StandardizedOddsUpdate standardizedOddsUpdate = converter.convert(oddsUpdateMessage);
        messageQueuePublisher.publish(standardizedOddsUpdate);
    }
}
