package com.sportygroup.dataingestion.service.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sportygroup.dataingestion.model.StandardizedOddsUpdate;
import com.sportygroup.dataingestion.model.request.provideralpha.BettingOddsUpdateMessage;
import com.sportygroup.dataingestion.service.OddsUpdateFormatConverter;
import com.sportygroup.dataingestion.service.messagequeue.MessageQueuePublisher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.core.io.ClassPathResource;

import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class OddsUpdateMessageHandlerTest {

    @Mock
    private OddsUpdateFormatConverter converter;

    @Mock
    private MessageQueuePublisher publisher;

    private OddsUpdateMessageHandler handler;
    private final ObjectMapper mapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        handler = new OddsUpdateMessageHandler(List.of(converter), publisher);
    }

    @Test
    void handle_convertsAndPublishesRealAlphaJson() throws Exception {
        String json = new ClassPathResource("provideralpha/odds_update.json").getContentAsString(StandardCharsets.UTF_8);
        BettingOddsUpdateMessage realInput = mapper.readValue(json, BettingOddsUpdateMessage.class);

        StandardizedOddsUpdate mockOutput = new StandardizedOddsUpdate();
        when(converter.supports(realInput)).thenReturn(true);
        when(converter.convert(realInput)).thenReturn(mockOutput);

        handler.handle(realInput);

        verify(converter).convert(realInput);
        verify(publisher).publish(mockOutput);
    }
}
