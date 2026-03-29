package com.sportygroup.dataingestion.model.request.providerbeta;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.sportygroup.dataingestion.model.request.IncomingFeedMessage;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type", visible = true)
@JsonSubTypes({
    @JsonSubTypes.Type(value = BettingOddsUpdateMessage.class, name = "ODDS"),
    @JsonSubTypes.Type(value = BetSettlementMessage.class,     name = "SETTLEMENT")
})
public interface BetaFeedMessage extends IncomingFeedMessage {
}
