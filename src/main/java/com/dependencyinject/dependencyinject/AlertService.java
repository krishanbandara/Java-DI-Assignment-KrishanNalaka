package com.dependencyinject.dependencyinject;

public class AlertService {

    public Notifier notifier;

    public AlertService(Notifier notifier) {
        this.notifier = notifier;
    }

    public void alertUser(String message) {
        notifier.send(message);
    }

}
