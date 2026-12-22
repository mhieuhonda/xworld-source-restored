package fe;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class z0 {

    @NotNull
    public static final a Companion = new a(null);
    public static final int SHARE_MINIMUM = 1024;
    public static final int SIZE = 8192;

    @NotNull
    public final byte[] data;
    public int limit;
    public z0 next;
    public boolean owner;
    public int pos;
    public z0 prev;
    public boolean shared;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public z0() {
        this.data = new byte[8192];
        this.owner = true;
        this.shared = false;
    }

    public final void compact() {
        int i10;
        z0 z0Var = this.prev;
        if (z0Var == this) {
            throw new IllegalStateException("cannot compact");
        }
        Intrinsics.checkNotNull(z0Var);
        if (z0Var.owner) {
            int i11 = this.limit - this.pos;
            z0 z0Var2 = this.prev;
            Intrinsics.checkNotNull(z0Var2);
            int i12 = 8192 - z0Var2.limit;
            z0 z0Var3 = this.prev;
            Intrinsics.checkNotNull(z0Var3);
            if (z0Var3.shared) {
                i10 = 0;
            } else {
                z0 z0Var4 = this.prev;
                Intrinsics.checkNotNull(z0Var4);
                i10 = z0Var4.pos;
            }
            if (i11 > i12 + i10) {
                return;
            }
            z0 z0Var5 = this.prev;
            Intrinsics.checkNotNull(z0Var5);
            writeTo(z0Var5, i11);
            pop();
            a1.recycle(this);
        }
    }

    public final z0 pop() {
        z0 z0Var = this.next;
        if (z0Var == this) {
            z0Var = null;
        }
        z0 z0Var2 = this.prev;
        Intrinsics.checkNotNull(z0Var2);
        z0Var2.next = this.next;
        z0 z0Var3 = this.next;
        Intrinsics.checkNotNull(z0Var3);
        z0Var3.prev = this.prev;
        this.next = null;
        this.prev = null;
        return z0Var;
    }

    @NotNull
    public final z0 push(@NotNull z0 segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        segment.prev = this;
        segment.next = this.next;
        z0 z0Var = this.next;
        Intrinsics.checkNotNull(z0Var);
        z0Var.prev = segment;
        this.next = segment;
        return segment;
    }

    @NotNull
    public final z0 sharedCopy() {
        this.shared = true;
        return new z0(this.data, this.pos, this.limit, true, false);
    }

    @NotNull
    public final z0 split(int i10) {
        z0 z0VarTake;
        if (i10 <= 0 || i10 > this.limit - this.pos) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (i10 >= 1024) {
            z0VarTake = sharedCopy();
        } else {
            z0VarTake = a1.take();
            byte[] bArr = this.data;
            byte[] bArr2 = z0VarTake.data;
            int i11 = this.pos;
            kotlin.collections.p.copyInto$default(bArr, bArr2, 0, i11, i11 + i10, 2, (Object) null);
        }
        z0VarTake.limit = z0VarTake.pos + i10;
        this.pos += i10;
        z0 z0Var = this.prev;
        Intrinsics.checkNotNull(z0Var);
        z0Var.push(z0VarTake);
        return z0VarTake;
    }

    @NotNull
    public final z0 unsharedCopy() {
        byte[] bArr = this.data;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return new z0(bArrCopyOf, this.pos, this.limit, false, true);
    }

    public final void writeTo(@NotNull z0 sink, int i10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (!sink.owner) {
            throw new IllegalStateException("only owner can write");
        }
        int i11 = sink.limit;
        if (i11 + i10 > 8192) {
            if (sink.shared) {
                throw new IllegalArgumentException();
            }
            int i12 = sink.pos;
            if ((i11 + i10) - i12 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.data;
            kotlin.collections.p.copyInto$default(bArr, bArr, 0, i12, i11, 2, (Object) null);
            sink.limit -= sink.pos;
            sink.pos = 0;
        }
        byte[] bArr2 = this.data;
        byte[] bArr3 = sink.data;
        int i13 = sink.limit;
        int i14 = this.pos;
        kotlin.collections.p.copyInto(bArr2, bArr3, i13, i14, i14 + i10);
        sink.limit += i10;
        this.pos += i10;
    }

    public z0(@NotNull byte[] data, int i10, int i11, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.pos = i10;
        this.limit = i11;
        this.shared = z10;
        this.owner = z11;
    }
}
