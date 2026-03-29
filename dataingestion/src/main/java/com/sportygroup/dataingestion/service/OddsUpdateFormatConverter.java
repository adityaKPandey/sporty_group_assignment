package com.sportygroup.dataingestion.service;

import com.sportygroup.dataingestion.model.StandardizedOddsUpdate;
import com.sportygroup.dataingestion.model.request.OddsUpdateMessage;

public interface OddsUpdateFormatConverter {

    String HOME_TEAM_WIN = "home_team_win";
    String DRAW = "draw";
    String AWAY_TEAM_WIN = "away_team_win";

    boolean supports(OddsUpdateMessage message);

    StandardizedOddsUpdate convert(OddsUpdateMessage message);
}
