package io.adjoe.core.net;

import android.graphics.Point;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Point f26157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f26158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f26161e;

    public h1(Point screenSize, long j10, String appId, String deviceType, int i10) {
        Intrinsics.checkNotNullParameter(screenSize, "screenSize");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        this.f26157a = screenSize;
        this.f26158b = j10;
        this.f26159c = appId;
        this.f26160d = deviceType;
        this.f26161e = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return Intrinsics.areEqual(this.f26157a, h1Var.f26157a) && this.f26158b == h1Var.f26158b && Intrinsics.areEqual(this.f26159c, h1Var.f26159c) && Intrinsics.areEqual(this.f26160d, h1Var.f26160d) && this.f26161e == h1Var.f26161e;
    }

    public final int hashCode() {
        return this.f26161e + ((this.f26160d.hashCode() + ((this.f26159c.hashCode() + ((a2.k.a(this.f26158b) + (this.f26157a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "BackendSetupInfo(screenSize=" + this.f26157a + ", appVersion=" + this.f26158b + ", appId=" + this.f26159c + ", deviceType=" + this.f26160d + ", targetSDKVersion=" + this.f26161e + ')';
    }
}
