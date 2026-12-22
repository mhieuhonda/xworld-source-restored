package il;

import com.google.common.base.Ascii;
import org.msgpack.core.c;

/* JADX INFO: loaded from: classes7.dex */
public class b extends c0 {
    public static final int DES_KEY_LENGTH = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static byte[] f25718b = {1, 1, 1, 1, 1, 1, 1, 1, Ascii.US, Ascii.US, Ascii.US, Ascii.US, Ascii.SO, Ascii.SO, Ascii.SO, Ascii.SO, c.a.NEGFIXINT_PREFIX, c.a.NEGFIXINT_PREFIX, c.a.NEGFIXINT_PREFIX, c.a.NEGFIXINT_PREFIX, -15, -15, -15, -15, -2, -2, -2, -2, -2, -2, -2, -2, 1, -2, 1, -2, 1, -2, 1, -2, Ascii.US, c.a.NEGFIXINT_PREFIX, Ascii.US, c.a.NEGFIXINT_PREFIX, Ascii.SO, -15, Ascii.SO, -15, 1, c.a.NEGFIXINT_PREFIX, 1, c.a.NEGFIXINT_PREFIX, 1, -15, 1, -15, Ascii.US, -2, Ascii.US, -2, Ascii.SO, -2, Ascii.SO, -2, 1, Ascii.US, 1, Ascii.US, 1, Ascii.SO, 1, Ascii.SO, c.a.NEGFIXINT_PREFIX, -2, c.a.NEGFIXINT_PREFIX, -2, -15, -2, -15, -2, -2, 1, -2, 1, -2, 1, -2, 1, c.a.NEGFIXINT_PREFIX, Ascii.US, c.a.NEGFIXINT_PREFIX, Ascii.US, -15, Ascii.SO, -15, Ascii.SO, c.a.NEGFIXINT_PREFIX, 1, c.a.NEGFIXINT_PREFIX, 1, -15, 1, -15, 1, -2, Ascii.US, -2, Ascii.US, -2, Ascii.SO, -2, Ascii.SO, Ascii.US, 1, Ascii.US, 1, Ascii.SO, 1, Ascii.SO, 1, -2, c.a.NEGFIXINT_PREFIX, -2, c.a.NEGFIXINT_PREFIX, -2, -15, -2, -15};

    public b(byte[] bArr) {
        super(bArr);
        if (isWeakKey(bArr, 0)) {
            throw new IllegalArgumentException("attempt to create weak DES key");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isWeakKey(byte[] r7, int r8) {
        /*
            int r0 = r7.length
            int r0 = r0 - r8
            r1 = 8
            if (r0 < r1) goto L25
            r0 = 0
            r2 = r0
        L8:
            r3 = 16
            if (r2 >= r3) goto L24
            r3 = r0
        Ld:
            if (r3 >= r1) goto L22
            int r4 = r3 + r8
            r4 = r7[r4]
            byte[] r5 = il.b.f25718b
            int r6 = r2 * 8
            int r6 = r6 + r3
            r5 = r5[r6]
            if (r4 == r5) goto L1f
            int r2 = r2 + 1
            goto L8
        L1f:
            int r3 = r3 + 1
            goto Ld
        L22:
            r7 = 1
            return r7
        L24:
            return r0
        L25:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "key material too short."
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: il.b.isWeakKey(byte[], int):boolean");
    }

    public static void setOddParity(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            bArr[i10] = (byte) (((((b10 >> 7) ^ ((((((b10 >> 1) ^ (b10 >> 2)) ^ (b10 >> 3)) ^ (b10 >> 4)) ^ (b10 >> 5)) ^ (b10 >> 6))) ^ 1) & 1) | (b10 & 254));
        }
    }
}
