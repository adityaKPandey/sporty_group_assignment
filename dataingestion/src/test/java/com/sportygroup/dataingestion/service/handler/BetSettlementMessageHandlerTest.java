package com.sportygroup.dataingestion.service.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sportygroup.dataingestion.model.StandardizedBetSettlement;
import com.sportygroup.dataingestion.model.request.provideralpha.BetSettlementMessage;
import com.sportygroup.dataingestion.service.BetSettlementFormatConverter;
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

class BetSettlementMessageHandlerTest {

    @Mock
    private BetSettlementFormatConverter converter;

    @Mock
    private MessageQueuePublisher publisher;

    private BetSettlementMessageHandler handler;
    private final ObjectMapper mapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        handler = new BetSettlementMessageHandler(List.of(converter), publisher);
    }

    @Test
    void handle_convertsAndPublishesRealAlphaJson() throws Exception {
        String json = new ClassPathResource("provideralpha/bet_settlement.json").getContentAsString(StandardCharsets.UTF_8);
        BetSettlementMessage realInput = mapper.readValue(json, BetSettlementMessage.class);

        StandardizedBetSettlement mockOutput = new StandardizedBetSettlement();
        when(converter.supports(realInput)).thenReturn(true);
        when(converter.convert(realInput)).thenReturn(mockOutput);

        handler.handle(realInput);

        verify(converter).convert(realInput);
        verify(publisher).publish(mockOutput);
    }
}
