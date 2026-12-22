package io.adjoe.core.net;

import io.adjoe.internal.InitType;
import io.adjoe.monitoring.AsyncTimer;
import io.adjoe.sdk.PlaytimeInitialisationListener;
import io.adjoe.sdk.PlaytimeOptions;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PlaytimeOptions f26178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PlaytimeInitialisationListener f26179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InitType f26180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AsyncTimer f26181e;

    public h9(String str, PlaytimeOptions playtimeOptions, PlaytimeInitialisationListener playtimeInitialisationListener, InitType initType, AsyncTimer initMetric) {
        Intrinsics.checkNotNullParameter(initType, "initType");
        Intrinsics.checkNotNullParameter(initMetric, "initMetric");
        this.f26177a = str;
        this.f26178b = playtimeOptions;
        this.f26179c = playtimeInitialisationListener;
        this.f26180d = initType;
        this.f26181e = initMetric;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h9)) {
            return false;
        }
        h9 h9Var = (h9) obj;
        return Intrinsics.areEqual(this.f26177a, h9Var.f26177a) && Intrinsics.areEqual(this.f26178b, h9Var.f26178b) && Intrinsics.areEqual(this.f26179c, h9Var.f26179c) && this.f26180d == h9Var.f26180d && Intrinsics.areEqual(this.f26181e, h9Var.f26181e);
    }

    public final int hashCode() {
        String str = this.f26177a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PlaytimeOptions playtimeOptions = this.f26178b;
        int iHashCode2 = (iHashCode + (playtimeOptions == null ? 0 : playtimeOptions.hashCode())) * 31;
        PlaytimeInitialisationListener playtimeInitialisationListener = this.f26179c;
        return this.f26181e.hashCode() + ((this.f26180d.hashCode() + ((iHashCode2 + (playtimeInitialisationListener != null ? playtimeInitialisationListener.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "PendingInitRequest(sdkHash=" + this.f26177a + ", options=" + this.f26178b + ", listener=" + this.f26179c + ", initType=" + this.f26180d + ", initMetric=" + this.f26181e + ')';
    }
}
