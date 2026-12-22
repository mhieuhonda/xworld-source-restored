package fe;

import java.io.RandomAccessFile;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class w extends j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RandomAccessFile f24842e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(boolean z10, @NotNull RandomAccessFile randomAccessFile) {
        super(z10);
        Intrinsics.checkNotNullParameter(randomAccessFile, "randomAccessFile");
        this.f24842e = randomAccessFile;
    }

    @Override // fe.j
    public synchronized void protectedClose() {
        this.f24842e.close();
    }

    @Override // fe.j
    public synchronized void protectedFlush() {
        this.f24842e.getFD().sync();
    }

    @Override // fe.j
    public synchronized int protectedRead(long j10, @NotNull byte[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f24842e.seek(j10);
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                break;
            }
            int i13 = this.f24842e.read(array, i10, i11 - i12);
            if (i13 != -1) {
                i12 += i13;
            } else if (i12 == 0) {
                return -1;
            }
        }
        return i12;
    }

    @Override // fe.j
    public synchronized void protectedResize(long j10) throws Throwable {
        try {
            try {
                long size = size();
                long j11 = j10 - size;
                if (j11 > 0) {
                    int i10 = (int) j11;
                    protectedWrite(size, new byte[i10], 0, i10);
                } else {
                    this.f24842e.setLength(j10);
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    @Override // fe.j
    public synchronized long protectedSize() {
        return this.f24842e.length();
    }

    @Override // fe.j
    public synchronized void protectedWrite(long j10, @NotNull byte[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f24842e.seek(j10);
        this.f24842e.write(array, i10, i11);
    }
}
