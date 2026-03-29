package com.sportygroup.dataingestion.model.request.providerbeta;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sportygroup.dataingestion.model.request.SettlementMessage;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BetSettlementMessage implements BetaFeedMessage, SettlementMessage {

    @JsonProperty("type")
    private String msgType;

    @JsonProperty("event_id")
    private String eventId;

    @JsonProperty("result")
    private String outcome;
}
