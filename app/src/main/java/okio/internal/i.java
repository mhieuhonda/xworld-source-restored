package okio.internal;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends fe.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f34302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f34304c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull Source delegate, long j10, boolean z10) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f34302a = j10;
        this.f34303b = z10;
    }

    public final void a(fe.d dVar, long j10) throws IOException {
        fe.d dVar2 = new fe.d();
        dVar2.writeAll(dVar);
        dVar.write(dVar2, j10);
        dVar2.clear();
    }

    @Override // fe.o, okio.Source
    public long read(@NotNull fe.d sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j11 = this.f34304c;
        long j12 = this.f34302a;
        if (j11 > j12) {
            j10 = 0;
        } else if (this.f34303b) {
            long j13 = j12 - j11;
            if (j13 == 0) {
                return -1L;
            }
            j10 = Math.min(j10, j13);
        }
        long j14 = super.read(sink, j10);
        if (j14 != -1) {
            this.f34304c += j14;
        }
        long j15 = this.f34304c;
        long j16 = this.f34302a;
        if ((j15 >= j16 || j14 != -1) && j15 <= j16) {
            return j14;
        }
        if (j14 > 0 && j15 > j16) {
            a(sink, sink.size() - (this.f34304c - this.f34302a));
        }
        throw new IOException("expected " + this.f34302a + " bytes but got " + this.f34304c);
    }
}
