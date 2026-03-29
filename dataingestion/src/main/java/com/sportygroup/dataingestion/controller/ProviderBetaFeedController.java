package com.sportygroup.dataingestion.controller;

import com.sportygroup.dataingestion.model.request.OddsUpdateMessage;
import com.sportygroup.dataingestion.model.request.SettlementMessage;
import com.sportygroup.dataingestion.model.request.providerbeta.BetaFeedMessage;
import com.sportygroup.dataingestion.service.handler.BetSettlementMessageHandler;
import com.sportygroup.dataingestion.service.handler.OddsUpdateMessageHandler;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProviderBetaFeedController {

    private final BetSettlementMessageHandler betSettlementMessageHandler;
    private final OddsUpdateMessageHandler oddsUpdateMessageHandler;

    public ProviderBetaFeedController(BetSettlementMessageHandler betSettlementMessageHandler,
                                      OddsUpdateMessageHandler oddsUpdateMessageHandler) {
        this.betSettlementMessageHandler = betSettlementMessageHandler;
        this.oddsUpdateMessageHandler = oddsUpdateMessageHandler;
    }

    @PostMapping("/provider-beta/feed")
    public ResponseEntity<Void> handleFeed(@RequestBody BetaFeedMessage message) {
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
