package wa;

import com.google.common.base.Ascii;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final char[] f47386e = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f47387f = {-128, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f47388a = new long[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f47389b = new long[2];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f47390c = new byte[64];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f47391d = new byte[16];
    public String digestHexStr;

    public b() {
        l();
    }

    public static long b2iu(byte b10) {
        return b10 >= 0 ? b10 : b10 & 255;
    }

    public static String byteHEX(byte b10) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        return new String(new char[]{cArr[(b10 >>> 4) & 15], cArr[b10 & Ascii.SI]});
    }

    public static String compute(String str) {
        MessageDigest messageDigest = null;
        try {
            messageDigest = MessageDigest.getInstance("MD5");
            try {
                messageDigest.update(str.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
            }
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
        }
        byte[] bArrDigest = messageDigest.digest();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < bArrDigest.length; i10++) {
            stringBuffer.append(Character.forDigit((bArrDigest[i10] & 240) >> 4, 16));
            stringBuffer.append(Character.forDigit(bArrDigest[i10] & Ascii.SI, 16));
        }
        return stringBuffer.toString();
    }

    public static String mD5(String str) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        try {
            byte[] bytes = str.getBytes("utf-8");
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr2 = new char[bArrDigest.length * 2];
            int i10 = 0;
            for (byte b10 : bArrDigest) {
                int i11 = i10 + 1;
                cArr2[i10] = cArr[(b10 >>> 4) & 15];
                i10 += 2;
                cArr2[i11] = cArr[b10 & Ascii.SI];
            }
            return new String(cArr2);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String toMD5(String str) {
        return new b().getMD5ofStr(str);
    }

    public final void a(long[] jArr, byte[] bArr, int i10) {
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12 += 4) {
            jArr[i11] = b2iu(bArr[i12]) | (b2iu(bArr[i12 + 1]) << 8) | (b2iu(bArr[i12 + 2]) << 16) | (b2iu(bArr[i12 + 3]) << 24);
            i11++;
        }
    }

    public final void b(byte[] bArr, long[] jArr, int i10) {
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12 += 4) {
            long j10 = jArr[i11];
            bArr[i12] = (byte) (j10 & 255);
            bArr[i12 + 1] = (byte) ((j10 >>> 8) & 255);
            bArr[i12 + 2] = (byte) ((j10 >>> 16) & 255);
            bArr[i12 + 3] = (byte) ((j10 >>> 24) & 255);
            i11++;
        }
    }

    public final long c(long j10, long j11, long j12) {
        return ((~j10) & j12) | (j11 & j10);
    }

    public final long d(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        int iC = (int) (j10 + c(j11, j12, j13) + j14 + j16);
        return ((long) ((iC >>> ((int) (32 - j15))) | (iC << ((int) j15)))) + j11;
    }

    public final long e(long j10, long j11, long j12) {
        return (j10 & j12) | (j11 & (~j12));
    }

    public final long f(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        int iE = (int) (j10 + e(j11, j12, j13) + j14 + j16);
        return ((long) ((iE >>> ((int) (32 - j15))) | (iE << ((int) j15)))) + j11;
    }

    public final long g(long j10, long j11, long j12) {
        return (j10 ^ j11) ^ j12;
    }

    public String getMD5ofStr(String str) {
        l();
        o(str.getBytes(), str.length());
        k();
        this.digestHexStr = "";
        for (int i10 = 0; i10 < 16; i10++) {
            this.digestHexStr += byteHEX(this.f47391d[i10]);
        }
        return this.digestHexStr;
    }

    public final long h(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        int iG = (int) (j10 + g(j11, j12, j13) + j14 + j16);
        return ((long) ((iG >>> ((int) (32 - j15))) | (iG << ((int) j15)))) + j11;
    }

    public final long i(long j10, long j11, long j12) {
        return (j10 | (~j12)) ^ j11;
    }

    public final long j(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        int i10 = (int) (j10 + i(j11, j12, j13) + j14 + j16);
        return ((long) ((i10 >>> ((int) (32 - j15))) | (i10 << ((int) j15)))) + j11;
    }

    public final void k() {
        byte[] bArr = new byte[8];
        b(bArr, this.f47389b, 8);
        int i10 = ((int) (this.f47389b[0] >>> 3)) & 63;
        o(f47387f, i10 >= 56 ? 120 - i10 : 56 - i10);
        o(bArr, 8);
        b(this.f47391d, this.f47388a, 16);
    }

    public final void l() {
        long[] jArr = this.f47389b;
        jArr[0] = 0;
        jArr[1] = 0;
        long[] jArr2 = this.f47388a;
        jArr2[0] = 1732584193;
        jArr2[1] = 4023233417L;
        jArr2[2] = 2562383102L;
        jArr2[3] = 271733878;
    }

    public final void m(byte[] bArr, byte[] bArr2, int i10, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            bArr[i10 + i13] = bArr2[i11 + i13];
        }
    }

    public final void n(byte[] bArr) {
        long[] jArr = this.f47388a;
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = jArr[2];
        long j13 = jArr[3];
        long[] jArr2 = new long[16];
        a(jArr2, bArr, 64);
        long jD = d(j10, j11, j12, j13, jArr2[0], 7L, 3614090360L);
        long jD2 = d(j13, jD, j11, j12, jArr2[1], 12L, 3905402710L);
        long jD3 = d(j12, jD2, jD, j11, jArr2[2], 17L, 606105819L);
        long jD4 = d(j11, jD3, jD2, jD, jArr2[3], 22L, 3250441966L);
        long jD5 = d(jD, jD4, jD3, jD2, jArr2[4], 7L, 4118548399L);
        long jD6 = d(jD2, jD5, jD4, jD3, jArr2[5], 12L, 1200080426L);
        long jD7 = d(jD3, jD6, jD5, jD4, jArr2[6], 17L, 2821735955L);
        long jD8 = d(jD4, jD7, jD6, jD5, jArr2[7], 22L, 4249261313L);
        long jD9 = d(jD5, jD8, jD7, jD6, jArr2[8], 7L, 1770035416L);
        long jD10 = d(jD6, jD9, jD8, jD7, jArr2[9], 12L, 2336552879L);
        long jD11 = d(jD7, jD10, jD9, jD8, jArr2[10], 17L, 4294925233L);
        long jD12 = d(jD8, jD11, jD10, jD9, jArr2[11], 22L, 2304563134L);
        long jD13 = d(jD9, jD12, jD11, jD10, jArr2[12], 7L, 1804603682L);
        long jD14 = d(jD10, jD13, jD12, jD11, jArr2[13], 12L, 4254626195L);
        long jD15 = d(jD11, jD14, jD13, jD12, jArr2[14], 17L, 2792965006L);
        long jD16 = d(jD12, jD15, jD14, jD13, jArr2[15], 22L, 1236535329L);
        long jF = f(jD13, jD16, jD15, jD14, jArr2[1], 5L, 4129170786L);
        long jF2 = f(jD14, jF, jD16, jD15, jArr2[6], 9L, 3225465664L);
        long jF3 = f(jD15, jF2, jF, jD16, jArr2[11], 14L, 643717713L);
        long jF4 = f(jD16, jF3, jF2, jF, jArr2[0], 20L, 3921069994L);
        long jF5 = f(jF, jF4, jF3, jF2, jArr2[5], 5L, 3593408605L);
        long jF6 = f(jF2, jF5, jF4, jF3, jArr2[10], 9L, 38016083L);
        long jF7 = f(jF3, jF6, jF5, jF4, jArr2[15], 14L, 3634488961L);
        long jF8 = f(jF4, jF7, jF6, jF5, jArr2[4], 20L, 3889429448L);
        long jF9 = f(jF5, jF8, jF7, jF6, jArr2[9], 5L, 568446438L);
        long jF10 = f(jF6, jF9, jF8, jF7, jArr2[14], 9L, 3275163606L);
        long jF11 = f(jF7, jF10, jF9, jF8, jArr2[3], 14L, 4107603335L);
        long jF12 = f(jF8, jF11, jF10, jF9, jArr2[8], 20L, 1163531501L);
        long jF13 = f(jF9, jF12, jF11, jF10, jArr2[13], 5L, 2850285829L);
        long jF14 = f(jF10, jF13, jF12, jF11, jArr2[2], 9L, 4243563512L);
        long jF15 = f(jF11, jF14, jF13, jF12, jArr2[7], 14L, 1735328473L);
        long jF16 = f(jF12, jF15, jF14, jF13, jArr2[12], 20L, 2368359562L);
        long jH = h(jF13, jF16, jF15, jF14, jArr2[5], 4L, 4294588738L);
        long jH2 = h(jF14, jH, jF16, jF15, jArr2[8], 11L, 2272392833L);
        long jH3 = h(jF15, jH2, jH, jF16, jArr2[11], 16L, 1839030562L);
        long jH4 = h(jF16, jH3, jH2, jH, jArr2[14], 23L, 4259657740L);
        long jH5 = h(jH, jH4, jH3, jH2, jArr2[1], 4L, 2763975236L);
        long jH6 = h(jH2, jH5, jH4, jH3, jArr2[4], 11L, 1272893353L);
        long jH7 = h(jH3, jH6, jH5, jH4, jArr2[7], 16L, 4139469664L);
        long jH8 = h(jH4, jH7, jH6, jH5, jArr2[10], 23L, 3200236656L);
        long jH9 = h(jH5, jH8, jH7, jH6, jArr2[13], 4L, 681279174L);
        long jH10 = h(jH6, jH9, jH8, jH7, jArr2[0], 11L, 3936430074L);
        long jH11 = h(jH7, jH10, jH9, jH8, jArr2[3], 16L, 3572445317L);
        long jH12 = h(jH8, jH11, jH10, jH9, jArr2[6], 23L, 76029189L);
        long jH13 = h(jH9, jH12, jH11, jH10, jArr2[9], 4L, 3654602809L);
        long jH14 = h(jH10, jH13, jH12, jH11, jArr2[12], 11L, 3873151461L);
        long jH15 = h(jH11, jH14, jH13, jH12, jArr2[15], 16L, 530742520L);
        long jH16 = h(jH12, jH15, jH14, jH13, jArr2[2], 23L, 3299628645L);
        long j14 = j(jH13, jH16, jH15, jH14, jArr2[0], 6L, 4096336452L);
        long j15 = j(jH14, j14, jH16, jH15, jArr2[7], 10L, 1126891415L);
        long j16 = j(jH15, j15, j14, jH16, jArr2[14], 15L, 2878612391L);
        long j17 = j(jH16, j16, j15, j14, jArr2[5], 21L, 4237533241L);
        long j18 = j(j14, j17, j16, j15, jArr2[12], 6L, 1700485571L);
        long j19 = j(j15, j18, j17, j16, jArr2[3], 10L, 2399980690L);
        long j20 = j(j16, j19, j18, j17, jArr2[10], 15L, 4293915773L);
        long j21 = j(j17, j20, j19, j18, jArr2[1], 21L, 2240044497L);
        long j22 = j(j18, j21, j20, j19, jArr2[8], 6L, 1873313359L);
        long j23 = j(j19, j22, j21, j20, jArr2[15], 10L, 4264355552L);
        long j24 = j(j20, j23, j22, j21, jArr2[6], 15L, 2734768916L);
        long j25 = j(j21, j24, j23, j22, jArr2[13], 21L, 1309151649L);
        long j26 = j(j22, j25, j24, j23, jArr2[4], 6L, 4149444226L);
        long j27 = j(j23, j26, j25, j24, jArr2[11], 10L, 3174756917L);
        long j28 = j(j24, j27, j26, j25, jArr2[2], 15L, 718787259L);
        long j29 = j(j25, j28, j27, j26, jArr2[9], 21L, 3951481745L);
        long[] jArr3 = this.f47388a;
        jArr3[0] = jArr3[0] + j26;
        jArr3[1] = jArr3[1] + j29;
        jArr3[2] = jArr3[2] + j28;
        jArr3[3] = jArr3[3] + j27;
    }

    public final void o(byte[] bArr, int i10) {
        int i11;
        int i12;
        byte[] bArr2 = new byte[64];
        long[] jArr = this.f47389b;
        long j10 = jArr[0];
        int i13 = ((int) (j10 >>> 3)) & 63;
        long j11 = i10 << 3;
        long j12 = j10 + j11;
        jArr[0] = j12;
        if (j12 < j11) {
            jArr[1] = jArr[1] + 1;
        }
        jArr[1] = jArr[1] + ((long) (i10 >>> 29));
        int i14 = 64 - i13;
        if (i10 >= i14) {
            m(this.f47390c, bArr, i13, 0, i14);
            n(this.f47390c);
            i12 = i14;
            while (i12 + 63 < i10) {
                m(bArr2, bArr, 0, i12, 64);
                n(bArr2);
                i12 += 64;
            }
            i11 = 0;
        } else {
            i11 = i13;
            i12 = 0;
        }
        m(this.f47390c, bArr, i11, i12, i10 - i12);
    }

    public String getMD5ofStr(byte[] bArr) {
        l();
        o(bArr, bArr.length);
        k();
        this.digestHexStr = "";
        for (int i10 = 0; i10 < 16; i10++) {
            this.digestHexStr += byteHEX(this.f47391d[i10]);
        }
        return this.digestHexStr;
    }
}
