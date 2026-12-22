package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.adselection.ReportEventRequest;
import android.annotation.SuppressLint;
import android.util.Log;
import android.view.InputEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class w0 {

    @NotNull
    public static final a Companion = new a(null);
    public static final int FLAG_REPORTING_DESTINATION_BUYER = 2;
    public static final int FLAG_REPORTING_DESTINATION_SELLER = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InputEvent f14511e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public static final class b {

        @NotNull
        public static final a Companion = new a(null);

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final ReportEventRequest convertReportEventRequest(@NotNull w0 request) {
                Intrinsics.checkNotNullParameter(request, "request");
                a1.a();
                ReportEventRequest reportEventRequestBuild = z0.a(request.getAdSelectionId(), request.getEventKey(), request.getEventData(), request.getReportingDestinations()).setInputEvent(request.getInputEvent()).build();
                Intrinsics.checkNotNullExpressionValue(reportEventRequestBuild, "Builder(\n               …                 .build()");
                return reportEventRequestBuild;
            }

            public a() {
            }
        }
    }

    public static final class c {

        @NotNull
        public static final a Companion = new a(null);

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final ReportEventRequest convertReportEventRequest(@NotNull w0 request) {
                Intrinsics.checkNotNullParameter(request, "request");
                if (request.getInputEvent() != null) {
                    Log.w("ReportEventRequest", "inputEvent is ignored. Min version to use inputEvent is API 31 ext 10");
                }
                a1.a();
                ReportEventRequest reportEventRequestBuild = z0.a(request.getAdSelectionId(), request.getEventKey(), request.getEventData(), request.getReportingDestinations()).build();
                Intrinsics.checkNotNullExpressionValue(reportEventRequestBuild, "Builder(\n               …                 .build()");
                return reportEventRequestBuild;
            }

            public a() {
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w0(long j10, @NotNull String eventKey, @NotNull String eventData, int i10) {
        this(j10, eventKey, eventData, i10, null, 16, null);
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
    }

    public static /* synthetic */ void getInputEvent$annotations() {
    }

    @SuppressLint({"NewApi"})
    @NotNull
    public final ReportEventRequest convertToAdServices$ads_adservices_release() {
        z5.a aVar = z5.a.INSTANCE;
        return (aVar.adServicesVersion() >= 10 || aVar.extServicesVersionS() >= 10) ? b.Companion.convertReportEventRequest(this) : c.Companion.convertReportEventRequest(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return this.f14507a == w0Var.f14507a && Intrinsics.areEqual(this.f14508b, w0Var.f14508b) && Intrinsics.areEqual(this.f14509c, w0Var.f14509c) && this.f14510d == w0Var.f14510d && Intrinsics.areEqual(this.f14511e, w0Var.f14511e);
    }

    public final long getAdSelectionId() {
        return this.f14507a;
    }

    @NotNull
    public final String getEventData() {
        return this.f14509c;
    }

    @NotNull
    public final String getEventKey() {
        return this.f14508b;
    }

    public final InputEvent getInputEvent() {
        return this.f14511e;
    }

    public final int getReportingDestinations() {
        return this.f14510d;
    }

    public int hashCode() {
        int iA = ((((((a2.k.a(this.f14507a) * 31) + this.f14508b.hashCode()) * 31) + this.f14509c.hashCode()) * 31) + this.f14510d) * 31;
        InputEvent inputEvent = this.f14511e;
        return iA + (inputEvent != null ? inputEvent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReportEventRequest: adSelectionId=" + this.f14507a + ", eventKey=" + this.f14508b + ", eventData=" + this.f14509c + ", reportingDestinations=" + this.f14510d + "inputEvent=" + this.f14511e;
    }

    public w0(long j10, @NotNull String eventKey, @NotNull String eventData, int i10, InputEvent inputEvent) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        this.f14507a = j10;
        this.f14508b = eventKey;
        this.f14509c = eventData;
        this.f14510d = i10;
        this.f14511e = inputEvent;
        if (i10 <= 0 || i10 > 3) {
            throw new IllegalArgumentException("Invalid reporting destinations bitfield.");
        }
    }

    public /* synthetic */ w0(long j10, String str, String str2, int i10, InputEvent inputEvent, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, str, str2, i10, (i11 & 16) != 0 ? null : inputEvent);
    }
}
