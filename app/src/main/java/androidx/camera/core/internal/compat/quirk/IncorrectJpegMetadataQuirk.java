package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.c3;
import androidx.camera.core.z1;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class IncorrectJpegMetadataQuirk implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f3056a = new HashSet(Arrays.asList("A24", "BEYOND0", "BEYOND2"));

    public static boolean c() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && f3056a.contains(Build.DEVICE.toUpperCase(Locale.US));
    }

    public static boolean d() {
        return c();
    }

    public final boolean a(byte[] bArr) {
        byte b10;
        int i10 = 2;
        while (i10 + 4 <= bArr.length && (b10 = bArr[i10]) == -1) {
            if (b10 == -1 && bArr[i10 + 1] == -38) {
                return true;
            }
            i10 += (((bArr[i10 + 2] & 255) << 8) | (bArr[i10 + 3] & 255)) + 2;
        }
        return false;
    }

    public final int b(byte[] bArr) {
        int i10 = 2;
        while (true) {
            int i11 = i10 + 1;
            if (i11 > bArr.length) {
                return -1;
            }
            if (bArr[i10] == -1 && bArr[i11] == -40) {
                return i10;
            }
            i10 = i11;
        }
    }

    public byte[] jpegImageToJpegByteArray(z1 z1Var) {
        int iB = 0;
        ByteBuffer buffer = z1Var.getPlanes()[0].getBuffer();
        byte[] bArr = new byte[buffer.capacity()];
        buffer.rewind();
        buffer.get(bArr);
        return (a(bArr) || (iB = b(bArr)) != -1) ? Arrays.copyOfRange(bArr, iB, buffer.limit()) : bArr;
    }
}
