package com.google.api.client.googleapis.notifications;

import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class NotificationUtils {
    private NotificationUtils() {
    }

    public static String randomUuidString() {
        return UUID.randomUUID().toString();
    }
}
