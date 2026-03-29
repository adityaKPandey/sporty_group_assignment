package com.sportygroup.dataingestion.model;

import com.sportygroup.dataingestion.model.request.OddsUpdateMessage;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StandardizedOddsUpdate implements OddsUpdateMessage {

    private String msgType;
    private String eventId;
    private Map<String, Double> odds;

    @Override
    public String toString() {
        return "StandardizedOddsUpdate{" +
                "msgType='" + msgType + '\'' +
                ", eventId='" + eventId + '\'' +
                ", odds=" + odds +
                '}';
    }
}
