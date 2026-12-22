package androidx.privacysandbox.ads.adservices.topics;

import j$.util.Objects;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.f0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f14571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f14572b;

    public h(@NotNull List<t> topics, @NotNull List<a> encryptedTopics) {
        Intrinsics.checkNotNullParameter(topics, "topics");
        Intrinsics.checkNotNullParameter(encryptedTopics, "encryptedTopics");
        this.f14571a = topics;
        this.f14572b = encryptedTopics;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f14571a.size() == hVar.f14571a.size() && this.f14572b.size() == hVar.f14572b.size() && Intrinsics.areEqual(new HashSet(this.f14571a), new HashSet(hVar.f14571a)) && Intrinsics.areEqual(new HashSet(this.f14572b), new HashSet(hVar.f14572b));
    }

    @NotNull
    public final List<a> getEncryptedTopics() {
        return this.f14572b;
    }

    @NotNull
    public final List<t> getTopics() {
        return this.f14571a;
    }

    public int hashCode() {
        return Objects.hash(this.f14571a, this.f14572b);
    }

    @NotNull
    public String toString() {
        return "GetTopicsResponse: Topics=" + this.f14571a + ", EncryptedTopics=" + this.f14572b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(@NotNull List<t> topics) {
        this(topics, f0.emptyList());
        Intrinsics.checkNotNullParameter(topics, "topics");
    }
}
