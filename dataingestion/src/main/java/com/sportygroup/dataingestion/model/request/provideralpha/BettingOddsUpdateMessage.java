package com.sportygroup.dataingestion.model.request.provideralpha;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sportygroup.dataingestion.model.request.OddsUpdateMessage;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BettingOddsUpdateMessage implements AlphaFeedMessage, OddsUpdateMessage {

    @JsonProperty("msg_type")
    private String msgType;

    @JsonProperty("event_id")
    private String eventId;

    @JsonProperty("values")
    private Map<String, Double> odds;
}
