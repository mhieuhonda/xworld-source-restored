package tech.sud.runtime.component.g;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f46329a = 4096;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f46330b = -1;

    public static byte[] a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        a(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static long b(InputStream inputStream, OutputStream outputStream) {
        return a(inputStream, outputStream, new byte[f46329a]);
    }

    public static int a(InputStream inputStream, OutputStream outputStream) {
        long jB = b(inputStream, outputStream);
        if (jB > 2147483647L) {
            return -1;
        }
        return (int) jB;
    }

    public static long a(InputStream inputStream, OutputStream outputStream, byte[] bArr) throws IOException {
        long j10 = 0;
        while (true) {
            int i10 = f46330b;
            int i11 = inputStream.read(bArr);
            if (i10 == i11) {
                return j10;
            }
            outputStream.write(bArr, 0, i11);
            j10 += (long) i11;
        }
    }
}
