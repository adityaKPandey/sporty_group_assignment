package com.sportygroup.dataingestion.service;

import com.sportygroup.dataingestion.model.StandardizedOddsUpdate;
import com.sportygroup.dataingestion.model.request.OddsUpdateMessage;
import com.sportygroup.dataingestion.model.request.provideralpha.BettingOddsUpdateMessage;

import java.util.HashMap;
import java.util.Map;

public class ProviderAlphaOddsUpdateFormatConverter implements OddsUpdateFormatConverter {

    @Override
    public boolean supports(OddsUpdateMessage message) {
        return message instanceof BettingOddsUpdateMessage;
    }

    @Override
    public StandardizedOddsUpdate convert(OddsUpdateMessage message) {
        StandardizedOddsUpdate standardizedOddsUpdate = new StandardizedOddsUpdate(
                message.getMsgType(),
                message.getEventId(),
                new HashMap<>()
        );

        Map<String, Double> originalOdds = message.getOdds();
        if (originalOdds != null) {
            Map<String, Double> standardOdds = standardizedOddsUpdate.getOdds();
            if (originalOdds.containsKey("1")) standardOdds.put(HOME_TEAM_WIN, originalOdds.get("1"));
            if (originalOdds.containsKey("X")) standardOdds.put(DRAW, originalOdds.get("X"));
            if (originalOdds.containsKey("2")) standardOdds.put(AWAY_TEAM_WIN, originalOdds.get("2"));
        }
        
        return standardizedOddsUpdate;
    }
}
