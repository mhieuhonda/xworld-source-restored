package fe;

import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class x extends j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FileChannel f24857e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(boolean z10, @NotNull FileChannel fileChannel) {
        super(z10);
        Intrinsics.checkNotNullParameter(fileChannel, "fileChannel");
        this.f24857e = fileChannel;
    }

    @Override // fe.j
    public synchronized void protectedClose() {
        this.f24857e.close();
    }

    @Override // fe.j
    public synchronized void protectedFlush() {
        this.f24857e.force(true);
    }

    @Override // fe.j
    public synchronized int protectedRead(long j10, @NotNull byte[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f24857e.position(j10);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(array, i10, i11);
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                break;
            }
            int i13 = this.f24857e.read(byteBufferWrap);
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
                    this.f24857e.truncate(j10);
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
        return this.f24857e.size();
    }

    @Override // fe.j
    public synchronized void protectedWrite(long j10, @NotNull byte[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f24857e.position(j10);
        this.f24857e.write(ByteBuffer.wrap(array, i10, i11));
    }
}
