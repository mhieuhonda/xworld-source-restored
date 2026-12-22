package co.touchlab.stately.collections;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableSet;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends a implements Set, KMutableSet {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Set f16924b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull Set<Object> set) {
        super(set);
        Intrinsics.checkNotNullParameter(set, "set");
        this.f16924b = set;
    }

    @NotNull
    public final Set<Object> getSet$stately_concurrent_collections() {
        return this.f16924b;
    }

    public final void setSet$stately_concurrent_collections(@NotNull Set<Object> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f16924b = set;
    }
}
