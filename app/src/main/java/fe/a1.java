package fe;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a1 {

    @NotNull
    public static final a1 INSTANCE = new a1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f24765a = 65536;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z0 f24766b = new z0(new byte[0], 0, 0, false, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f24767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicReference[] f24768d;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f24767c = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i10 = 0; i10 < iHighestOneBit; i10++) {
            atomicReferenceArr[i10] = new AtomicReference();
        }
        f24768d = atomicReferenceArr;
    }

    public static final void recycle(@NotNull z0 segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        if (segment.next != null || segment.prev != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.shared) {
            return;
        }
        AtomicReference atomicReferenceA = INSTANCE.a();
        z0 z0Var = f24766b;
        z0 z0Var2 = (z0) atomicReferenceA.getAndSet(z0Var);
        if (z0Var2 == z0Var) {
            return;
        }
        int i10 = z0Var2 != null ? z0Var2.limit : 0;
        if (i10 >= f24765a) {
            atomicReferenceA.set(z0Var2);
            return;
        }
        segment.next = z0Var2;
        segment.pos = 0;
        segment.limit = i10 + 8192;
        atomicReferenceA.set(segment);
    }

    @NotNull
    public static final z0 take() {
        AtomicReference atomicReferenceA = INSTANCE.a();
        z0 z0Var = f24766b;
        z0 z0Var2 = (z0) atomicReferenceA.getAndSet(z0Var);
        if (z0Var2 == z0Var) {
            return new z0();
        }
        if (z0Var2 == null) {
            atomicReferenceA.set(null);
            return new z0();
        }
        atomicReferenceA.set(z0Var2.next);
        z0Var2.next = null;
        z0Var2.limit = 0;
        return z0Var2;
    }

    public final AtomicReference a() {
        return f24768d[(int) (Thread.currentThread().getId() & (((long) f24767c) - 1))];
    }

    public final int getByteCount() {
        z0 z0Var = (z0) a().get();
        if (z0Var == null) {
            return 0;
        }
        return z0Var.limit;
    }

    public final int getMAX_SIZE() {
        return f24765a;
    }
}
