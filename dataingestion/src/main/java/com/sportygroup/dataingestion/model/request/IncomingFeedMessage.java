package com.sportygroup.dataingestion.model.request;

public interface IncomingFeedMessage {

    String getMsgType();

    String getEventId();
}

