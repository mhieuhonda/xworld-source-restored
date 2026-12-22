package com.reown.android.pulse.domain;

import com.reown.android.internal.utils.Time;
import com.reown.android.pulse.model.SDKType;
import com.reown.android.pulse.model.properties.Props;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ void a(SendEventInterface sendEventInterface, Props props, SDKType sDKType, Long l10, Long l11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: send");
        }
        if ((i10 & 2) != 0) {
            sDKType = SDKType.APPKIT;
        }
        if ((i10 & 4) != 0) {
            l10 = Long.valueOf(Time.getCurrentTimeInSeconds());
        }
        if ((i10 & 8) != 0) {
            l11 = Long.valueOf(v9.a.generateId());
        }
        sendEventInterface.send(props, sDKType, l10, l11);
    }
}
