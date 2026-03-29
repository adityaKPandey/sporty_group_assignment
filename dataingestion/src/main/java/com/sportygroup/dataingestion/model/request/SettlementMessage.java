package com.sportygroup.dataingestion.model.request;

public interface SettlementMessage extends IncomingFeedMessage {
    String getOutcome();
}
