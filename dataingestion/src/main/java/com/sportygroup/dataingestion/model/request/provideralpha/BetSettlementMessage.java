package com.sportygroup.dataingestion.model.request.provideralpha;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sportygroup.dataingestion.model.request.SettlementMessage;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BetSettlementMessage implements AlphaFeedMessage, SettlementMessage {

    @JsonProperty("msg_type")
    private String msgType;

    @JsonProperty("event_id")
    private String eventId;

    private String outcome;
}
