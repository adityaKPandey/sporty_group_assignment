package com.sportygroup.dataingestion.controller;

import com.sportygroup.dataingestion.model.request.OddsUpdateMessage;
import com.sportygroup.dataingestion.model.request.SettlementMessage;
import com.sportygroup.dataingestion.service.handler.BetSettlementMessageHandler;
import com.sportygroup.dataingestion.service.handler.OddsUpdateMessageHandler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.nio.charset.StandardCharsets;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ProviderAlphaFeedControllerTest {

    private MockMvc mockMvc;

    @Mock
    private BetSettlementMessageHandler betSettlementMessageHandler;

    @Mock
    private OddsUpdateMessageHandler oddsUpdateMessageHandler;

    @InjectMocks
    private ProviderAlphaFeedController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    private String readJson(String path) throws Exception {
        return new ClassPathResource(path).getContentAsString(StandardCharsets.UTF_8);
    }

    @Test
    void handleOddsUpdate_returnsOkAndInvokesOddsHandler() throws Exception {
        String json = readJson("provideralpha/odds_update.json");

        mockMvc.perform(post("/provider-alpha/feed")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk());

        verify(oddsUpdateMessageHandler).handle(any(OddsUpdateMessage.class));
        verifyNoInteractions(betSettlementMessageHandler);
    }

    @Test
    void handleBetSettlement_returnsOkAndInvokesSettlementHandler() throws Exception {
        String json = readJson("provideralpha/bet_settlement.json");

        mockMvc.perform(post("/provider-alpha/feed")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk());

        verify(betSettlementMessageHandler).handle(any(SettlementMessage.class));
        verifyNoInteractions(oddsUpdateMessageHandler);
    }

    @Test
    void handleUnknownMsgType_returnsBadRequest() throws Exception {
        String json = "{\"msg_type\": \"unknown\", \"event_id\": \"ev000\"}";

        mockMvc.perform(post("/provider-alpha/feed")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest());
    }
}
