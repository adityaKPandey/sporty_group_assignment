package com.sportygroup.dataingestion.model.request.provideralpha;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.sportygroup.dataingestion.model.request.IncomingFeedMessage;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "msg_type", visible = true)
@JsonSubTypes({
    @JsonSubTypes.Type(value = BettingOddsUpdateMessage.class, name = "odds_update"),
    @JsonSubTypes.Type(value = BetSettlementMessage.class,     name = "settlement")
})
public interface AlphaFeedMessage extends IncomingFeedMessage {
}
