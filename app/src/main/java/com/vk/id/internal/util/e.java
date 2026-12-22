package com.vk.id.internal.util;

import android.os.Build;
import android.os.SystemClock;
import j$.time.Clock;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e {
    public static final long currentTime() {
        if (Build.VERSION.SDK_INT < 33) {
            return System.currentTimeMillis();
        }
        try {
            return Clock.VivifiedWrapper.convert(SystemClock.currentNetworkTimeClock()).millis();
        } catch (RuntimeException e10) {
            com.vk.id.internal.log.d.INSTANCE.createLoggerForTag$vkid_release("com.vk.id.internal.util.currentTime").error("Most likely device was started without access to internet", e10);
            return System.currentTimeMillis();
        }
    }
}
