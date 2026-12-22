package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.g3;
import androidx.compose.runtime.r3;
import androidx.compose.runtime.s1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class u implements r3 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f5638e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s1 f5641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5642d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final IntRange a(int i10, int i11, int i12) {
            int i13 = (i10 / i11) * i11;
            return kotlin.ranges.f.until(Math.max(i13 - i12, 0), i13 + i11 + i12);
        }

        public a() {
        }
    }

    public u(int i10, int i11, int i12) {
        this.f5639a = i11;
        this.f5640b = i12;
        this.f5641c = g3.mutableStateOf(f5638e.a(i10, i11, i12), g3.structuralEqualityPolicy());
        this.f5642d = i10;
    }

    public final void a(IntRange intRange) {
        this.f5641c.setValue(intRange);
    }

    public final void update(int i10) {
        if (i10 != this.f5642d) {
            this.f5642d = i10;
            a(f5638e.a(i10, this.f5639a, this.f5640b));
        }
    }

    @Override // androidx.compose.runtime.r3
    @NotNull
    public IntRange getValue() {
        return (IntRange) this.f5641c.getValue();
    }
}
