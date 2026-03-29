package com.sportygroup.dataingestion.config;

import com.sportygroup.dataingestion.service.BetSettlementFormatConverter;
import com.sportygroup.dataingestion.service.handler.BetSettlementMessageHandler;
import com.sportygroup.dataingestion.service.ProviderAlphaBetSettlementFormatConverter;
import com.sportygroup.dataingestion.service.ProviderBetaBetSettlementFormatConverter;
import com.sportygroup.dataingestion.service.OddsUpdateFormatConverter;
import com.sportygroup.dataingestion.service.ProviderAlphaOddsUpdateFormatConverter;
import com.sportygroup.dataingestion.service.ProviderBetaOddsUpdateFormatConverter;
import com.sportygroup.dataingestion.service.handler.OddsUpdateMessageHandler;
import com.sportygroup.dataingestion.service.messagequeue.MessageQueuePublisher;
import com.sportygroup.dataingestion.service.messagequeue.StandardizedMessageQueuePublisher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class HandlerConfig {

    @Bean
    public MessageQueuePublisher messageQueuePublisher() {
        return new StandardizedMessageQueuePublisher();
    }

    @Bean
    public ProviderAlphaBetSettlementFormatConverter providerAlphaBetSettlementFormatConverter() {
        return new ProviderAlphaBetSettlementFormatConverter();
    }

    @Bean
    public ProviderBetaBetSettlementFormatConverter providerBetaBetSettlementFormatConverter() {
        return new ProviderBetaBetSettlementFormatConverter();
    }

    @Bean
    public ProviderAlphaOddsUpdateFormatConverter providerAlphaOddsUpdateFormatConverter() {
        return new ProviderAlphaOddsUpdateFormatConverter();
    }

    @Bean
    public ProviderBetaOddsUpdateFormatConverter providerBetaOddsUpdateFormatConverter() {
        return new ProviderBetaOddsUpdateFormatConverter();
    }

    @Bean
    public BetSettlementMessageHandler betSettlementMessageHandler(
            List<BetSettlementFormatConverter> converters, MessageQueuePublisher publisher) {
        return new BetSettlementMessageHandler(converters, publisher);
    }

    @Bean
    public OddsUpdateMessageHandler oddsUpdateMessageHandler(
            List<OddsUpdateFormatConverter> converters, MessageQueuePublisher publisher) {
        return new OddsUpdateMessageHandler(converters, publisher);
    }
}
