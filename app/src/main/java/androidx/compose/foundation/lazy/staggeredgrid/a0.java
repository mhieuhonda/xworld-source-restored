package androidx.compose.foundation.lazy.staggeredgrid;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0 f5729b = new a0(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a0 f5730c = new a0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5731a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a0 getFullLine() {
            return a0.f5729b;
        }

        @NotNull
        public final a0 getSingleLane() {
            return a0.f5730c;
        }

        public a() {
        }
    }

    public a0(int i10) {
        this.f5731a = i10;
    }

    public final int getValue$foundation_release() {
        return this.f5731a;
    }
}
