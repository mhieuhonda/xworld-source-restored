package io.adjoe.sdk.connect.bridge;

import io.adjoe.joshi.JsonClass;
import io.adjoe.utils.Time;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/adjoe/sdk/connect/bridge/ApplicationClickInfo;", "", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ApplicationClickInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Time f27663a;

    public ApplicationClickInfo(Time clickTime) {
        Intrinsics.checkNotNullParameter(clickTime, "clickTime");
        this.f27663a = clickTime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ApplicationClickInfo) && Intrinsics.areEqual(this.f27663a, ((ApplicationClickInfo) obj).f27663a);
    }

    public final int hashCode() {
        return this.f27663a.hashCode();
    }

    public final String toString() {
        return "ApplicationClickInfo(clickTime=" + this.f27663a + ')';
    }
}
