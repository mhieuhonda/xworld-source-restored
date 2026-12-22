package fe;

import kotlin.jvm.internal.Intrinsics;
import okio.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class v0 implements Source {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f24836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f24837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z0 f24838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f24840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f24841f;

    public v0(@NotNull f upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        this.f24836a = upstream;
        d buffer = upstream.getBuffer();
        this.f24837b = buffer;
        z0 z0Var = buffer.head;
        this.f24838c = z0Var;
        this.f24839d = z0Var != null ? z0Var.pos : -1;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f24840e = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r4.pos) goto L15;
     */
    @Override // okio.Source
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long read(@org.jetbrains.annotations.NotNull fe.d r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L74
            boolean r3 = r8.f24840e
            if (r3 != 0) goto L6c
            fe.z0 r3 = r8.f24838c
            if (r3 == 0) goto L2b
            fe.d r4 = r8.f24837b
            fe.z0 r4 = r4.head
            if (r3 != r4) goto L23
            int r3 = r8.f24839d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r4 = r4.pos
            if (r3 != r4) goto L23
            goto L2b
        L23:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            r9.<init>(r10)
            throw r9
        L2b:
            if (r2 != 0) goto L2e
            return r0
        L2e:
            fe.f r0 = r8.f24836a
            long r1 = r8.f24841f
            r3 = 1
            long r1 = r1 + r3
            boolean r0 = r0.request(r1)
            if (r0 != 0) goto L3e
            r9 = -1
            return r9
        L3e:
            fe.z0 r0 = r8.f24838c
            if (r0 != 0) goto L51
            fe.d r0 = r8.f24837b
            fe.z0 r0 = r0.head
            if (r0 == 0) goto L51
            r8.f24838c = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.pos
            r8.f24839d = r0
        L51:
            fe.d r0 = r8.f24837b
            long r0 = r0.size()
            long r2 = r8.f24841f
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r10, r0)
            fe.d r2 = r8.f24837b
            long r4 = r8.f24841f
            r3 = r9
            r2.copyTo(r3, r4, r6)
            long r9 = r8.f24841f
            long r9 = r9 + r6
            r8.f24841f = r9
            return r6
        L6c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            r9.<init>(r10)
            throw r9
        L74:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = "byteCount < 0: "
            r9.append(r0)
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: fe.v0.read(fe.d, long):long");
    }

    @Override // okio.Source
    @NotNull
    public d1 timeout() {
        return this.f24836a.timeout();
    }
}
