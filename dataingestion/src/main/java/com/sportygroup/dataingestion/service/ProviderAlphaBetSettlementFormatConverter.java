package com.sportygroup.dataingestion.service;

import com.sportygroup.dataingestion.model.StandardizedBetSettlement;
import com.sportygroup.dataingestion.model.request.SettlementMessage;
import com.sportygroup.dataingestion.model.request.provideralpha.BetSettlementMessage;

public class ProviderAlphaBetSettlementFormatConverter implements BetSettlementFormatConverter {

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
        
        if ("1".equals(originalOutcome)) {
            standardOutcome = HOME_TEAM_WIN;
        } else if ("X".equals(originalOutcome)) {
            standardOutcome = DRAW;
        } else if ("2".equals(originalOutcome)) {
            standardOutcome = AWAY_TEAM_WIN;
        }
        
        standardizedBetSettlement.setOutcome(standardOutcome);
        return standardizedBetSettlement;
    }
}
