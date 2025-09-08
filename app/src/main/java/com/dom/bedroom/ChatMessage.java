package com.dom.bedroom;

public class ChatMessage {
    private String content;
    private boolean isUserMessage;

    public ChatMessage(String content, boolean isUserMessage) {
        this.content = content;
        this.isUserMessage = isUserMessage;
    }

    public String getContent() {
        return content;
    }

    public boolean isUserMessage() {
        return isUserMessage;
    }
}