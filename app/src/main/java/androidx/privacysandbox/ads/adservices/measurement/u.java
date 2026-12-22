package androidx.privacysandbox.ads.adservices.measurement;

import android.net.Uri;
import android.view.InputEvent;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f14561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InputEvent f14562b;

    public u(@NotNull List<? extends Uri> registrationUris, InputEvent inputEvent) {
        Intrinsics.checkNotNullParameter(registrationUris, "registrationUris");
        this.f14561a = registrationUris;
        this.f14562b = inputEvent;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.areEqual(this.f14561a, uVar.f14561a) && Intrinsics.areEqual(this.f14562b, uVar.f14562b);
    }

    public final InputEvent getInputEvent() {
        return this.f14562b;
    }

    @NotNull
    public final List<Uri> getRegistrationUris() {
        return this.f14561a;
    }

    public int hashCode() {
        int iHashCode = this.f14561a.hashCode();
        InputEvent inputEvent = this.f14562b;
        return inputEvent != null ? (iHashCode * 31) + inputEvent.hashCode() : iHashCode;
    }

    @NotNull
    public String toString() {
        return "AppSourcesRegistrationRequest { " + ("RegistrationUris=[" + this.f14561a + "], InputEvent=" + this.f14562b) + " }";
    }

    public /* synthetic */ u(List list, InputEvent inputEvent, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i10 & 2) != 0 ? null : inputEvent);
    }
}
