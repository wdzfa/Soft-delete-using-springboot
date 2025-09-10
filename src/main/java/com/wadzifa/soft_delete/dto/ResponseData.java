package com.wadzifa.soft_delete.dto;

import java.util.ArrayList;
import java.util.List;

public class ResponseData<T> {

    private boolean status;
    private List<String> messages = new ArrayList<>();
    private Object payload;

    public boolean getStatus() {
        return status;
    }
    public void setStatus(boolean status) {
        this.status = status;
    }
    public List<String> getMessages() {
        return messages;
    }
    public void setMessages(List<String> messages) {
        this.messages = messages;
    }
    public Object getPayload() {
        return payload;
    }
    public void setPayload(Object payload) {
        this.payload = payload;
    }

}
