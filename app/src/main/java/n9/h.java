package n9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33449b;

    public h(@NotNull String pairingTopic, @NotNull String responseTopic) {
        Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
        Intrinsics.checkNotNullParameter(responseTopic, "responseTopic");
        this.f33448a = pairingTopic;
        this.f33449b = responseTopic;
    }

    public static /* synthetic */ h copy$default(h hVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = hVar.f33448a;
        }
        if ((i10 & 2) != 0) {
            str2 = hVar.f33449b;
        }
        return hVar.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.f33448a;
    }

    @NotNull
    public final String component2() {
        return this.f33449b;
    }

    @NotNull
    public final h copy(@NotNull String pairingTopic, @NotNull String responseTopic) {
        Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
        Intrinsics.checkNotNullParameter(responseTopic, "responseTopic");
        return new h(pairingTopic, responseTopic);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.areEqual(this.f33448a, hVar.f33448a) && Intrinsics.areEqual(this.f33449b, hVar.f33449b);
    }

    @NotNull
    public final String getPairingTopic() {
        return this.f33448a;
    }

    @NotNull
    public final String getResponseTopic() {
        return this.f33449b;
    }

    public int hashCode() {
        return (this.f33448a.hashCode() * 31) + this.f33449b.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetListOfTopics(pairingTopic=" + this.f33448a + ", responseTopic=" + this.f33449b + ")";
    }
}
