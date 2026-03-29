package com.sportygroup.dataingestion.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sportygroup.dataingestion.model.StandardizedOddsUpdate;
import com.sportygroup.dataingestion.model.request.provideralpha.BettingOddsUpdateMessage;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OddsUpdateFormatConverterTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void providerAlphaConverter_mapsFieldsCorrectlyFromAlphaJson() throws Exception {
        OddsUpdateFormatConverter converter = new ProviderAlphaOddsUpdateFormatConverter();
        String json = new ClassPathResource("provideralpha/odds_update.json").getContentAsString(StandardCharsets.UTF_8);
        BettingOddsUpdateMessage realInput = mapper.readValue(json, BettingOddsUpdateMessage.class);

        assertTrue(converter.supports(realInput));
        StandardizedOddsUpdate result = converter.convert(realInput);

        assertEquals("odds_update", result.getMsgType());
        assertEquals("ev123", result.getEventId());
        assertEquals(3, result.getOdds().size());
        assertEquals(2.0, result.getOdds().get(OddsUpdateFormatConverter.HOME_TEAM_WIN));
        assertEquals(3.1, result.getOdds().get(OddsUpdateFormatConverter.DRAW));
        assertEquals(3.8, result.getOdds().get(OddsUpdateFormatConverter.AWAY_TEAM_WIN));
    }

    @Test
    void providerBetaConverter_mapsFieldsCorrectlyFromBetaJson() throws Exception {
        OddsUpdateFormatConverter converter = new ProviderBetaOddsUpdateFormatConverter();
        String json = new ClassPathResource("providerbeta/odds_update.json").getContentAsString(StandardCharsets.UTF_8);
        com.sportygroup.dataingestion.model.request.providerbeta.BettingOddsUpdateMessage realInput = mapper.readValue(json, com.sportygroup.dataingestion.model.request.providerbeta.BettingOddsUpdateMessage.class);

        assertTrue(converter.supports(realInput));
        StandardizedOddsUpdate result = converter.convert(realInput);

        assertEquals("ODDS", result.getMsgType());
        assertEquals("ev456", result.getEventId());
        assertEquals(3, result.getOdds().size());
        assertEquals(1.95, result.getOdds().get(OddsUpdateFormatConverter.HOME_TEAM_WIN));
        assertEquals(3.2, result.getOdds().get(OddsUpdateFormatConverter.DRAW));
        assertEquals(4.0, result.getOdds().get(OddsUpdateFormatConverter.AWAY_TEAM_WIN));
    }
}
