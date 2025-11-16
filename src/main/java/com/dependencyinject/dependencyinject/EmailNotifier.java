package com.dependencyinject.dependencyinject;

public class EmailNotifier implements Notifier {

    @Override
    public void send(String message) {
        System.out.println(message);
    }
}
