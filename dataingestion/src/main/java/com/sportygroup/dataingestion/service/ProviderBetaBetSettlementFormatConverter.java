package com.sportygroup.dataingestion.service;

import com.sportygroup.dataingestion.model.StandardizedBetSettlement;
import com.sportygroup.dataingestion.model.request.SettlementMessage;
import com.sportygroup.dataingestion.model.request.providerbeta.BetSettlementMessage;

public class ProviderBetaBetSettlementFormatConverter implements BetSettlementFormatConverter {

    @Override
    public boolean supports(SettlementMessage message) {
        return message instanceof BetSettlementMessage;
    }

    @Override
    public StandardizedBetSettlement convert(SettlementMessage message) {
        StandardizedBetSettlement standardizedBetSettlement = new StandardizedBetSettlement();
        standardizedBetSettlement.setMsgType(message.getMsgType());
        standardizedBetSettlement.setEventId(message.getEventId());

        String originalOutcome = message.getOutcome();
        String standardOutcome = originalOutcome;
        
        if ("home".equals(originalOutcome)) {
            standardOutcome = HOME_TEAM_WIN;
        } else if ("draw".equals(originalOutcome)) {
            standardOutcome = DRAW;
        } else if ("away".equals(originalOutcome)) {
            standardOutcome = AWAY_TEAM_WIN;
        }
        
        standardizedBetSettlement.setOutcome(standardOutcome);
        return standardizedBetSettlement;
    }
}
