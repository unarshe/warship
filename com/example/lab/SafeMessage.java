package com.example.lab;

import java.io.Serializable;

public final class SafeMessage implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String text;

    public SafeMessage(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}
