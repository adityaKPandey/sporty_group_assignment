package com.sportygroup.dataingestion.controller;

import com.sportygroup.dataingestion.model.request.OddsUpdateMessage;
import com.sportygroup.dataingestion.model.request.SettlementMessage;
import com.sportygroup.dataingestion.model.request.provideralpha.AlphaFeedMessage;
import com.sportygroup.dataingestion.service.handler.BetSettlementMessageHandler;
import com.sportygroup.dataingestion.service.handler.OddsUpdateMessageHandler;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProviderAlphaFeedController {

    private final BetSettlementMessageHandler betSettlementMessageHandler;
    private final OddsUpdateMessageHandler oddsUpdateMessageHandler;

    public ProviderAlphaFeedController(BetSettlementMessageHandler betSettlementMessageHandler,
                                       OddsUpdateMessageHandler oddsUpdateMessageHandler) {
        this.betSettlementMessageHandler = betSettlementMessageHandler;
        this.oddsUpdateMessageHandler = oddsUpdateMessageHandler;
    }

    @PostMapping("/provider-alpha/feed")
    public ResponseEntity<Void> handleFeed(@RequestBody AlphaFeedMessage message) {
        if (message instanceof SettlementMessage settlementMessage) {
            betSettlementMessageHandler.handle(settlementMessage);
        } else if (message instanceof OddsUpdateMessage oddsUpdateMessage) {
            oddsUpdateMessageHandler.handle(oddsUpdateMessage);
        } else {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok().build();
    }
}
