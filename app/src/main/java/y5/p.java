package y5;

import android.adservices.common.AdTechIdentifier;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47847a;

    public p(@NotNull String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.f47847a = identifier;
    }

    @NotNull
    public final AdTechIdentifier convertToAdServices$ads_adservices_release() {
        AdTechIdentifier adTechIdentifierFromString = AdTechIdentifier.fromString(this.f47847a);
        Intrinsics.checkNotNullExpressionValue(adTechIdentifierFromString, "fromString(identifier)");
        return adTechIdentifierFromString;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            return Intrinsics.areEqual(this.f47847a, ((p) obj).f47847a);
        }
        return false;
    }

    @NotNull
    public final String getIdentifier() {
        return this.f47847a;
    }

    public int hashCode() {
        return this.f47847a.hashCode();
    }

    @NotNull
    public String toString() {
        return String.valueOf(this.f47847a);
    }
}
