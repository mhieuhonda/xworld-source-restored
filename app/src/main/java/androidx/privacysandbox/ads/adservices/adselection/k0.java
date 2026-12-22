package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.adselection.GetAdSelectionDataOutcome;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f14497b;

    public k0(long j10) {
        this(j10, null, 2, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.f14496a == k0Var.f14496a && Arrays.equals(this.f14497b, k0Var.f14497b);
    }

    public final byte[] getAdSelectionData() {
        return this.f14497b;
    }

    public final long getAdSelectionId() {
        return this.f14496a;
    }

    public int hashCode() {
        int iA = a2.k.a(this.f14496a) * 31;
        byte[] bArr = this.f14497b;
        return iA + (bArr != null ? bArr.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GetAdSelectionDataOutcome: adSelectionId=" + this.f14496a + ", adSelectionData=" + this.f14497b;
    }

    public k0(long j10, byte[] bArr) {
        this.f14496a = j10;
        this.f14497b = bArr;
    }

    public /* synthetic */ k0(long j10, byte[] bArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, (i10 & 2) != 0 ? null : bArr);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k0(@NotNull GetAdSelectionDataOutcome response) {
        this(response.getAdSelectionId(), response.getAdSelectionData());
        Intrinsics.checkNotNullParameter(response, "response");
    }
}
