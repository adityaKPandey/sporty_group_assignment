package com.sportygroup.dataingestion.model;

import com.sportygroup.dataingestion.model.request.SettlementMessage;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StandardizedBetSettlement implements SettlementMessage {

    private String msgType;
    private String eventId;
    private String outcome;
}
