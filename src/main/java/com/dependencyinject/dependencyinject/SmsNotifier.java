package com.dependencyinject.dependencyinject;

public class SmsNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println(message);

    }
}
