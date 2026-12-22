package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.adselection.PersistAdSelectionResultRequest;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f14504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y5.p f14505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f14506c;

    public v0(long j10) {
        this(j10, null, null, 6, null);
    }

    @NotNull
    public final PersistAdSelectionResultRequest convertToAdServices$ads_adservices_release() {
        PersistAdSelectionResultRequest.Builder adSelectionId = u0.a().setAdSelectionId(this.f14504a);
        y5.p pVar = this.f14505b;
        PersistAdSelectionResultRequest persistAdSelectionResultRequestBuild = adSelectionId.setSeller(pVar != null ? pVar.convertToAdServices$ads_adservices_release() : null).setAdSelectionResult(this.f14506c).build();
        Intrinsics.checkNotNullExpressionValue(persistAdSelectionResultRequestBuild, "Builder()\n            .s…ult)\n            .build()");
        return persistAdSelectionResultRequestBuild;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return this.f14504a == v0Var.f14504a && Intrinsics.areEqual(this.f14505b, v0Var.f14505b) && Arrays.equals(this.f14506c, v0Var.f14506c);
    }

    public final long getAdSelectionId() {
        return this.f14504a;
    }

    public final byte[] getAdSelectionResult() {
        return this.f14506c;
    }

    public final y5.p getSeller() {
        return this.f14505b;
    }

    public int hashCode() {
        int iA = a2.k.a(this.f14504a) * 31;
        y5.p pVar = this.f14505b;
        int iHashCode = (iA + (pVar != null ? pVar.hashCode() : 0)) * 31;
        byte[] bArr = this.f14506c;
        return iHashCode + (bArr != null ? bArr.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PersistAdSelectionResultRequest: adSelectionId=" + this.f14504a + ", seller=" + this.f14505b + ", adSelectionResult=" + this.f14506c;
    }

    public v0(long j10, y5.p pVar) {
        this(j10, pVar, null, 4, null);
    }

    public v0(long j10, y5.p pVar, byte[] bArr) {
        this.f14504a = j10;
        this.f14505b = pVar;
        this.f14506c = bArr;
    }

    public /* synthetic */ v0(long j10, y5.p pVar, byte[] bArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, (i10 & 2) != 0 ? null : pVar, (i10 & 4) != 0 ? null : bArr);
    }
}
