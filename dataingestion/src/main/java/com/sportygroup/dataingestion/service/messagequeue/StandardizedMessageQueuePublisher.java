package com.sportygroup.dataingestion.service.messagequeue;

import com.sportygroup.dataingestion.model.request.SettlementMessage;
import com.sportygroup.dataingestion.model.request.OddsUpdateMessage;

public class StandardizedMessageQueuePublisher implements MessageQueuePublisher {

    @Override
    public void publish(SettlementMessage settlementMessage) {
        System.out.println("Publishing standardized bet settlement: " + settlementMessage);
    }

    @Override
    public void publish(OddsUpdateMessage oddsUpdateMessage) {
        System.out.println("Publishing standardized odds update: " + oddsUpdateMessage);
    }

}
