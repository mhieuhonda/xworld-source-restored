package y;

import h0.l;
import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteOrder;
import java.util.Arrays;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Closeable {

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public static final int[] f47786Sudchar;
    public static final int[] Sudelse;
    public l Sudfor;
    public final InputStream Sudint;
    public static final short[] Sudtry = {96, 128, 160, 192, 224, 256, 288, 320, 353, 417, 481, 545, 610, 738, 866, 994, 1123, 1379, 1635, 1891, 2148, 2660, 3172, 3684, 4197, 5221, 6245, 7269, org.spongycastle.crypto.tls.a.unrecognized_name};
    public static final int[] Sudbyte = {16, 32, 48, 64, 81, 113, 146, 210, 275, 403, 532, 788, 1045, 1557, 2070, 3094, 4119, 6167, 8216, 12312, 16409, 24601, 32794, 49178, 65563, 98331, 131100, 196636, 262173, 393245, 524318, 786462};
    public static final int[] Sudcase = {16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15};

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public boolean f47787Suddo = false;
    public final f Sudnew = new f();

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public d f47788Sudif = new h();

    static {
        int[] iArr = new int[288];
        f47786Sudchar = iArr;
        Arrays.fill(iArr, 0, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 8);
        Arrays.fill(iArr, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 256, 9);
        Arrays.fill(iArr, 256, 280, 7);
        Arrays.fill(iArr, 280, 288, 8);
        int[] iArr2 = new int[32];
        Sudelse = iArr2;
        Arrays.fill(iArr2, 5);
    }

    public b(InputStream inputStream) {
        this.Sudfor = new l(inputStream, ByteOrder.LITTLE_ENDIAN);
        this.Sudint = inputStream;
    }

    public static int Suddo(l lVar, e eVar) {
        while (eVar != null && eVar.f47792Sudif == -1) {
            eVar = Suddo(lVar, 1) == 0 ? eVar.Sudfor : eVar.Sudint;
        }
        if (eVar != null) {
            return eVar.f47792Sudif;
        }
        return -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f47788Sudif = new h();
        this.Sudfor = null;
    }

    public static e Suddo(int[] iArr) {
        int[] iArr2 = new int[65];
        int iMax = 0;
        for (int i10 : iArr) {
            iMax = Math.max(iMax, i10);
            iArr2[i10] = iArr2[i10] + 1;
        }
        int i11 = iMax + 1;
        int[] iArrCopyOf = Arrays.copyOf(iArr2, i11);
        int[] iArr3 = new int[i11];
        int i12 = 0;
        for (int i13 = 0; i13 <= iMax; i13++) {
            i12 = (i12 + iArrCopyOf[i13]) << 1;
            iArr3[i13] = i12;
        }
        e eVar = new e(0);
        for (int i14 = 0; i14 < iArr.length; i14++) {
            int i15 = iArr[i14];
            if (i15 != 0) {
                int i16 = i15 - 1;
                int i17 = iArr3[i16];
                e eVar2 = eVar;
                for (int i18 = i16; i18 >= 0; i18--) {
                    if (((1 << i18) & i17) == 0) {
                        if (eVar2.Sudfor == null && eVar2.f47792Sudif == -1) {
                            eVar2.Sudfor = new e(eVar2.f47791Suddo + 1);
                        }
                        eVar2 = eVar2.Sudfor;
                    } else {
                        if (eVar2.Sudint == null && eVar2.f47792Sudif == -1) {
                            eVar2.Sudint = new e(eVar2.f47791Suddo + 1);
                        }
                        eVar2 = eVar2.Sudint;
                    }
                }
                eVar2.f47792Sudif = i14;
                eVar2.Sudfor = null;
                eVar2.Sudint = null;
                iArr3[i16] = iArr3[i16] + 1;
            }
        }
        return eVar;
    }

    public static long Suddo(l lVar, int i10) throws EOFException {
        long bits = lVar.readBits(i10);
        if (bits != -1) {
            return bits;
        }
        throw new EOFException("Truncated Deflate64 Stream");
    }
}
