package com.sportygroup.dataingestion.service.messagequeue;

import com.sportygroup.dataingestion.model.request.SettlementMessage;
import com.sportygroup.dataingestion.model.request.OddsUpdateMessage;

public interface MessageQueuePublisher {
    void publish(SettlementMessage settlementMessage);
    void publish(OddsUpdateMessage oddsUpdateMessage);
}
