package com.sportygroup.dataingestion.service;

import com.sportygroup.dataingestion.model.StandardizedBetSettlement;
import com.sportygroup.dataingestion.model.request.SettlementMessage;

public interface BetSettlementFormatConverter {

    String HOME_TEAM_WIN = "home_team_win";
    String DRAW = "draw";
    String AWAY_TEAM_WIN = "away_team_win";

    boolean supports(SettlementMessage message);

    StandardizedBetSettlement convert(SettlementMessage message);
}
