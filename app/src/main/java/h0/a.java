package h0;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public static final byte[] f25392Suddo = new byte[4096];

    public static long Suddo(InputStream inputStream, long j10) throws IOException {
        int iSuddo;
        long j11 = j10;
        while (j11 > 0) {
            long jSkip = inputStream.skip(j11);
            if (jSkip == 0) {
                break;
            }
            j11 -= jSkip;
        }
        while (j11 > 0 && (iSuddo = Suddo(inputStream, f25392Suddo, 0, (int) Math.min(j11, 4096L))) >= 1) {
            j11 -= (long) iSuddo;
        }
        return j10 - j11;
    }

    public static int Suddo(InputStream inputStream, byte[] bArr, int i10, int i11) throws IOException {
        if (i11 < 0 || i10 < 0 || i11 + i10 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        int i12 = 0;
        while (i12 != i11) {
            int i13 = inputStream.read(bArr, i10 + i12, i11 - i12);
            if (i13 == -1) {
                break;
            }
            i12 += i13;
        }
        return i12;
    }

    public static void Suddo(ReadableByteChannel readableByteChannel, ByteBuffer byteBuffer) throws IOException {
        int iRemaining = byteBuffer.remaining();
        int i10 = 0;
        while (i10 < iRemaining) {
            int i11 = readableByteChannel.read(byteBuffer);
            if (i11 <= 0) {
                break;
            } else {
                i10 += i11;
            }
        }
        if (i10 < iRemaining) {
            throw new EOFException();
        }
    }

    public static void Suddo(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
