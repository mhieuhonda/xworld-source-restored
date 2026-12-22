package io.adjoe.core.net;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.internal.DeviceStatusService;

/* JADX INFO: loaded from: classes6.dex */
public final class s4 implements ServiceConnection {
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ((JoeLogger) e7.f26033a.getValue()).trace("Adjoe Service Connected").withTag(DeviceStatusService.f27761c).log();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ((JoeLogger) e7.f26033a.getValue()).warn("Adjoe Service Disconnected").withTag(DeviceStatusService.f27761c).log();
    }
}
