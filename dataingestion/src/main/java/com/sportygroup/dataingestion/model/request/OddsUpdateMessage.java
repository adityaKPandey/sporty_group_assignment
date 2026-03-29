package com.sportygroup.dataingestion.model.request;

import java.util.Map;

public interface OddsUpdateMessage extends IncomingFeedMessage {
    Map<String, Double> getOdds();
}
