package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class q extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32741b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(@NotNull w writer, boolean z10) {
        super(writer);
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.f32741b = z10;
    }

    @Override // kotlinx.serialization.json.internal.m
    public void print(int i10) {
        boolean z10 = this.f32741b;
        String string = Long.toString(((long) kotlin.p.m4972constructorimpl(i10)) & 4294967295L, 10);
        if (z10) {
            printQuoted(string);
        } else {
            print(string);
        }
    }

    @Override // kotlinx.serialization.json.internal.m
    public void print(long j10) {
        boolean z10 = this.f32741b;
        long jM4997constructorimpl = kotlin.r.m4997constructorimpl(j10);
        if (z10) {
            printQuoted(dd.i.a(jM4997constructorimpl, 10));
        } else {
            print(dd.i.a(jM4997constructorimpl, 10));
        }
    }

    @Override // kotlinx.serialization.json.internal.m
    public void print(byte b10) {
        boolean z10 = this.f32741b;
        String strM4951toStringimpl = kotlin.n.m4951toStringimpl(kotlin.n.m4947constructorimpl(b10));
        if (z10) {
            printQuoted(strM4951toStringimpl);
        } else {
            print(strM4951toStringimpl);
        }
    }

    @Override // kotlinx.serialization.json.internal.m
    public void print(short s10) {
        boolean z10 = this.f32741b;
        String strM5168toStringimpl = kotlin.u.m5168toStringimpl(kotlin.u.m5164constructorimpl(s10));
        if (z10) {
            printQuoted(strM5168toStringimpl);
        } else {
            print(strM5168toStringimpl);
        }
    }
}
