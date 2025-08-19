package org.example.classes;

public class SystemCall {
    public static final String RECEIVE_DATA = "receive_data";

    private String type;
    private String data;

    public SystemCall(String type, String data) {
        this.type = type;
        this.data = data;
    }

    public String getType() {
        return type;
    }

    public String getData() {
        return data;
    }
}