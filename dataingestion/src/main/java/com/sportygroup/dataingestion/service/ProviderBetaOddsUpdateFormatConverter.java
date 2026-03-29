package com.sportygroup.dataingestion.service;

import com.sportygroup.dataingestion.model.StandardizedOddsUpdate;
import com.sportygroup.dataingestion.model.request.OddsUpdateMessage;
import com.sportygroup.dataingestion.model.request.providerbeta.BettingOddsUpdateMessage;

import java.util.HashMap;
import java.util.Map;

public class ProviderBetaOddsUpdateFormatConverter implements OddsUpdateFormatConverter {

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
            if (originalOdds.containsKey("home")) standardOdds.put(HOME_TEAM_WIN, originalOdds.get("home"));
            if (originalOdds.containsKey("draw")) standardOdds.put(DRAW, originalOdds.get("draw"));
            if (originalOdds.containsKey("away")) standardOdds.put(AWAY_TEAM_WIN, originalOdds.get("away"));
        }

        return standardizedOddsUpdate;
    }
}
