package com.sportygroup.dataingestion.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sportygroup.dataingestion.model.StandardizedBetSettlement;
import com.sportygroup.dataingestion.model.request.provideralpha.BetSettlementMessage;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BetSettlementFormatConverterTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void providerAlphaConverter_mapsFieldsCorrectlyFromAlphaJson() throws Exception {
        BetSettlementFormatConverter converter = new ProviderAlphaBetSettlementFormatConverter();
        String json = new ClassPathResource("provideralpha/bet_settlement.json")
                .getContentAsString(StandardCharsets.UTF_8);
        BetSettlementMessage realInput = mapper.readValue(json, BetSettlementMessage.class);

        assertTrue(converter.supports(realInput));
        StandardizedBetSettlement result = converter.convert(realInput);

        assertEquals("settlement", result.getMsgType());
        assertEquals("ev123", result.getEventId());
        // '1' maps to 'home_team_win' based on our alpha rules
        assertEquals(BetSettlementFormatConverter.HOME_TEAM_WIN, result.getOutcome());
    }

    @Test
    void providerBetaConverter_mapsFieldsCorrectlyFromBetaJson() throws Exception {
        BetSettlementFormatConverter converter = new ProviderBetaBetSettlementFormatConverter();
        String json = new ClassPathResource("providerbeta/bet_settlement.json")
                .getContentAsString(StandardCharsets.UTF_8);
        com.sportygroup.dataingestion.model.request.providerbeta.BetSettlementMessage realInput = mapper.readValue(json,
                com.sportygroup.dataingestion.model.request.providerbeta.BetSettlementMessage.class);

        assertTrue(converter.supports(realInput));
        StandardizedBetSettlement result = converter.convert(realInput);

        assertEquals("SETTLEMENT", result.getMsgType());
        assertEquals("ev456", result.getEventId());
        assertEquals(BetSettlementFormatConverter.AWAY_TEAM_WIN, result.getOutcome());
    }
}
