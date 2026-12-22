package x;

import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import androidx.constraintlayout.core.widgets.i;
import h0.l;
import h0.n;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import java.util.Arrays;
import org.apache.http.message.r;

/* JADX INFO: loaded from: classes.dex */
public final class c extends w.a {

    /* JADX INFO: renamed from: Sudbreak, reason: collision with root package name */
    public int f47653Sudbreak;
    public l Sudbyte;
    public int Sudcatch;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public int f47654Sudchar;
    public int Sudclass;
    public int Sudconst;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public int f47655Suddo;
    public int Sudelse;
    public int Sudfinal;
    public char Sudfloat;
    public int Sudfor;
    public int Sudgoto;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public int f47656Sudif;
    public boolean Sudint;
    public int Sudlong;
    public a Sudshort;
    public int Sudthis;
    public int Sudtry;
    public int Sudvoid;
    public final b Sudnew = new b();
    public int Sudcase = 1;

    public c(InputStream inputStream) throws IOException {
        l lVar = new l(inputStream == System.in ? new n(inputStream) : inputStream, ByteOrder.BIG_ENDIAN);
        this.Sudbyte = lVar;
        int bits = (int) lVar.readBits(8);
        int bits2 = (int) this.Sudbyte.readBits(8);
        int bits3 = (int) this.Sudbyte.readBits(8);
        if (bits != 66 || bits2 != 90 || bits3 != 104) {
            throw new IOException("Stream is not in the BZip2 format");
        }
        int bits4 = (int) this.Sudbyte.readBits(8);
        if (bits4 < 49 || bits4 > 57) {
            throw new IOException("BZip2 block size is invalid");
        }
        this.Sudfor = bits4 - 48;
        this.Sudgoto = 0;
        Suddo();
    }

    public final void Suddo() throws IOException {
        char c10;
        int i10;
        char c11;
        l lVar = this.Sudbyte;
        char cSuddo = (char) Suddo(lVar, 8);
        char cSuddo2 = (char) Suddo(lVar, 8);
        char cSuddo3 = (char) Suddo(lVar, 8);
        char cSuddo4 = (char) Suddo(lVar, 8);
        char cSuddo5 = (char) Suddo(lVar, 8);
        char cSuddo6 = (char) Suddo(lVar, 8);
        char c12 = 0;
        if (cSuddo == 23 && cSuddo2 == 'r' && cSuddo3 == 'E' && cSuddo4 == '8' && cSuddo5 == 'P' && cSuddo6 == 144) {
            int iSuddo = Suddo(this.Sudbyte, 32);
            this.Sudelse = iSuddo;
            this.Sudcase = 0;
            this.Sudshort = null;
            if (iSuddo != this.Sudgoto) {
                throw new IOException("BZip2 CRC error");
            }
            return;
        }
        if (cSuddo != '1' || cSuddo2 != 'A' || cSuddo3 != 'Y' || cSuddo4 != '&' || cSuddo5 != 'S' || cSuddo6 != 'Y') {
            this.Sudcase = 0;
            throw new IOException("Bad block header");
        }
        this.f47654Sudchar = Suddo(lVar, 32);
        int i11 = 1;
        this.Sudint = Suddo(lVar, 1) == 1;
        if (this.Sudshort == null) {
            this.Sudshort = new a(this.Sudfor);
        }
        l lVar2 = this.Sudbyte;
        this.f47656Sudif = Suddo(lVar2, 24);
        l lVar3 = this.Sudbyte;
        a aVar = this.Sudshort;
        boolean[] zArr = aVar.f47649Suddo;
        byte[] bArr = aVar.Sudthis;
        byte[] bArr2 = aVar.Sudfor;
        byte[] bArr3 = aVar.Sudint;
        int i12 = 0;
        for (int i13 = 0; i13 < 16; i13++) {
            if (Suddo(lVar3, 1) != 0) {
                i12 |= 1 << i13;
            }
        }
        Arrays.fill(zArr, false);
        for (int i14 = 0; i14 < 16; i14++) {
            if ((i12 & (1 << i14)) != 0) {
                int i15 = i14 << 4;
                for (int i16 = 0; i16 < 16; i16++) {
                    if (Suddo(lVar3, 1) != 0) {
                        zArr[i15 + i16] = true;
                    }
                }
            }
        }
        a aVar2 = this.Sudshort;
        boolean[] zArr2 = aVar2.f47649Suddo;
        byte[] bArr4 = aVar2.f47650Sudif;
        int i17 = 0;
        int i18 = 0;
        while (i17 < 256) {
            if (zArr2[i17]) {
                c11 = c12;
                bArr4[i18] = (byte) i17;
                i18++;
            } else {
                c11 = c12;
            }
            i17++;
            c12 = c11;
        }
        char c13 = c12;
        this.Sudtry = i18;
        int i19 = i18 + 2;
        int iSuddo2 = Suddo(lVar3, 3);
        int iSuddo3 = Suddo(lVar3, 15);
        if (iSuddo3 < 0) {
            throw new IOException("Corrupted input, nSelectors value negative");
        }
        Suddo(i19, 259, "alphaSize");
        Suddo(iSuddo2, 7, "nGroups");
        for (int i20 = c13; i20 < iSuddo3; i20++) {
            int i21 = c13;
            while (Suddo(lVar3, 1) != 0) {
                i21++;
            }
            if (i20 < 18002) {
                bArr3[i20] = (byte) i21;
            }
        }
        if (iSuddo3 > 18002) {
            iSuddo3 = 18002;
        }
        int i22 = iSuddo2;
        while (true) {
            i22--;
            if (i22 < 0) {
                break;
            } else {
                bArr[i22] = (byte) i22;
            }
        }
        for (int i23 = c13; i23 < iSuddo3; i23++) {
            int i24 = bArr3[i23] & 255;
            Suddo(i24, 6, "selectorMtf");
            byte b10 = bArr[i24];
            while (i24 > 0) {
                bArr[i24] = bArr[i24 - 1];
                i24--;
            }
            bArr[c13] = b10;
            bArr2[i23] = b10;
        }
        char[][] cArr = aVar.Sudlong;
        for (int i25 = c13; i25 < iSuddo2; i25++) {
            int iSuddo4 = Suddo(lVar3, 5);
            char[] cArr2 = cArr[i25];
            for (int i26 = c13; i26 < i19; i26++) {
                while (Suddo(lVar3, 1) != 0) {
                    iSuddo4 += Suddo(lVar3, 1) != 0 ? -1 : 1;
                }
                cArr2[i26] = (char) iSuddo4;
            }
        }
        a aVar3 = this.Sudshort;
        char[][] cArr3 = aVar3.Sudlong;
        int[] iArr = aVar3.f47648Sudchar;
        int[][] iArr2 = aVar3.Sudtry;
        int[][] iArr3 = aVar3.Sudbyte;
        int[][] iArr4 = aVar3.Sudcase;
        int i27 = c13;
        while (i27 < iSuddo2) {
            char[] cArr4 = cArr3[i27];
            int i28 = i11;
            int i29 = i19;
            char c14 = c13;
            char c15 = r.SP;
            while (true) {
                i29--;
                if (i29 < 0) {
                    break;
                }
                char c16 = cArr4[i29];
                if (c16 > c14) {
                    c14 = c16;
                }
                if (c16 < c15) {
                    c15 = c16;
                }
            }
            int[] iArr5 = iArr2[i27];
            int[] iArr6 = iArr3[i27];
            int[] iArr7 = iArr4[i27];
            char[] cArr5 = cArr3[i27];
            int i30 = c13;
            for (int i31 = c15; i31 <= c14; i31++) {
                int i32 = c13;
                while (i32 < i19) {
                    char c17 = c15;
                    if (cArr5[i32] == i31) {
                        iArr7[i30] = i32;
                        i30++;
                    }
                    i32++;
                    c15 = c17;
                }
            }
            char c18 = c15;
            int i33 = 23;
            while (true) {
                i33--;
                if (i33 <= 0) {
                    break;
                }
                iArr6[i33] = c13;
                iArr5[i33] = c13;
            }
            for (int i34 = c13; i34 < i19; i34++) {
                char c19 = cArr5[i34];
                Suddo(c19, 258, "length");
                int i35 = c19 + 1;
                iArr6[i35] = iArr6[i35] + 1;
            }
            int i36 = iArr6[c13];
            for (int i37 = i28; i37 < 23; i37++) {
                i36 += iArr6[i37];
                iArr6[i37] = i36;
            }
            int i38 = iArr6[c18];
            int i39 = c13;
            int i40 = c18;
            while (i40 <= c14) {
                int i41 = i40 + 1;
                int i42 = iArr6[i41];
                int i43 = (i42 - i38) + i39;
                iArr5[i40] = i43 - 1;
                i39 = i43 << 1;
                i40 = i41;
                i38 = i42;
            }
            for (int i44 = c18 + 1; i44 <= c14; i44++) {
                iArr6[i44] = ((iArr5[i44 - 1] + 1) << 1) - iArr6[i44];
            }
            iArr[i27] = c18;
            i27++;
            i11 = i28;
        }
        int i45 = i11;
        a aVar4 = this.Sudshort;
        byte[] bArr5 = aVar4.f47647Sudbreak;
        int[] iArr8 = aVar4.Sudnew;
        byte[] bArr6 = aVar4.Sudfor;
        byte[] bArr7 = aVar4.f47650Sudif;
        char[] cArr6 = aVar4.Sudgoto;
        int[] iArr9 = aVar4.f47648Sudchar;
        int[][] iArr10 = aVar4.Sudtry;
        int[][] iArr11 = aVar4.Sudbyte;
        int[][] iArr12 = aVar4.Sudcase;
        int i46 = this.Sudfor * AndroidComposeViewAccessibilityDelegateCompat.ParcelSafeTextLength;
        int i47 = 256;
        while (true) {
            i47--;
            if (i47 < 0) {
                break;
            }
            cArr6[i47] = (char) i47;
            iArr8[i47] = c13;
        }
        int i48 = this.Sudtry + 1;
        a aVar5 = this.Sudshort;
        int i49 = aVar5.Sudfor[c13] & 255;
        Suddo(i49, 6, "zt");
        int[] iArr13 = aVar5.Sudtry[i49];
        int i50 = aVar5.f47648Sudchar[i49];
        Suddo(i50, 258, "zn");
        int iSuddo5 = Suddo(this.Sudbyte, i50);
        int i51 = i50;
        while (iSuddo5 > iArr13[i51]) {
            int i52 = i51 + 1;
            Suddo(i52, 258, "zn");
            i51 = i52;
            iSuddo5 = (iSuddo5 << 1) | Suddo(this.Sudbyte, i45);
            i45 = 1;
        }
        int i53 = iSuddo5 - aVar5.Sudbyte[i49][i51];
        Suddo(i53, 258, "zvec");
        int i54 = aVar5.Sudcase[i49][i53];
        int i55 = bArr6[c13] & 255;
        Suddo(i55, 6, "zt");
        int[] iArr14 = iArr11[i55];
        int[] iArr15 = iArr10[i55];
        int[] iArr16 = iArr12[i55];
        int i56 = iArr9[i55];
        int i57 = -1;
        int[] iArr17 = iArr16;
        int i58 = 49;
        int i59 = c13;
        while (i54 != i48) {
            int[] iArr18 = iArr9;
            int[][] iArr19 = iArr10;
            int[][] iArr20 = iArr11;
            int i60 = i48;
            if (i54 == 0 || i54 == 1) {
                int[] iArr21 = iArr14;
                int i61 = -1;
                int i62 = 1;
                while (true) {
                    if (i54 == 0) {
                        i61 += i62;
                    } else if (i54 != 1) {
                        break;
                    } else {
                        i61 += i62 << 1;
                    }
                    if (i58 == 0) {
                        int i63 = i59 + 1;
                        Suddo(i63, 18002, "groupNo");
                        int i64 = bArr6[i63] & 255;
                        Suddo(i64, 6, "zt");
                        iArr21 = iArr20[i64];
                        int[] iArr22 = iArr19[i64];
                        iArr17 = iArr12[i64];
                        i56 = iArr18[i64];
                        i59 = i63;
                        iArr15 = iArr22;
                        i58 = 49;
                    } else {
                        i58--;
                    }
                    int i65 = i56;
                    Suddo(i65, 258, "zn");
                    i56 = i65;
                    int iSuddo6 = Suddo(lVar2, i65);
                    int i66 = i56;
                    while (iSuddo6 > iArr15[i66]) {
                        int i67 = i66 + 1;
                        Suddo(i67, 258, "zn");
                        iSuddo6 = (iSuddo6 << 1) | Suddo(lVar2, 1);
                        i66 = i67;
                        cArr6 = cArr6;
                    }
                    int i68 = iSuddo6 - iArr21[i66];
                    Suddo(i68, 258, "zvec");
                    i54 = iArr17[i68];
                    i62 <<= 1;
                    cArr6 = cArr6;
                }
                char[] cArr7 = cArr6;
                char c20 = cArr7[0];
                Suddo(c20, 256, "yy");
                byte b11 = bArr7[c20];
                int i69 = b11 & 255;
                iArr8[i69] = i61 + 1 + iArr8[i69];
                int i70 = i57 + 1;
                int i71 = i70 + i61;
                Arrays.fill(bArr5, i70, i71 + 1, b11);
                if (i71 >= i46) {
                    throw new IOException("Block overrun while expanding RLE in MTF, " + i71 + " exceeds " + i46);
                }
                i57 = i71;
                iArr9 = iArr18;
                iArr10 = iArr19;
                iArr11 = iArr20;
                i48 = i60;
                iArr14 = iArr21;
                cArr6 = cArr7;
            } else {
                i57++;
                if (i57 >= i46) {
                    throw new IOException("Block overrun in MTF, " + i57 + " exceeds " + i46);
                }
                Suddo(i54, i.OPTIMIZATION_STANDARD, "nextSym");
                int i72 = i54 - 1;
                char c21 = cArr6[i72];
                int[] iArr23 = iArr14;
                Suddo(c21, 256, "yy");
                byte b12 = bArr7[c21];
                int i73 = b12 & 255;
                iArr8[i73] = iArr8[i73] + 1;
                bArr5[i57] = b12;
                if (i54 <= 16) {
                    while (i72 > 0) {
                        int i74 = i72 - 1;
                        cArr6[i72] = cArr6[i74];
                        i72 = i74;
                    }
                    c10 = c13;
                } else {
                    c10 = c13;
                    System.arraycopy(cArr6, c10, cArr6, 1, i72);
                }
                cArr6[c10] = c21;
                if (i58 == 0) {
                    int i75 = i59 + 1;
                    Suddo(i75, 18002, "groupNo");
                    int i76 = bArr6[i75] & 255;
                    Suddo(i76, 6, "zt");
                    int[] iArr24 = iArr20[i76];
                    int[] iArr25 = iArr19[i76];
                    int[] iArr26 = iArr12[i76];
                    i10 = iArr18[i76];
                    i59 = i75;
                    iArr23 = iArr24;
                    iArr15 = iArr25;
                    iArr17 = iArr26;
                    i58 = 49;
                } else {
                    i58--;
                    i10 = i56;
                }
                Suddo(i10, 258, "zn");
                int iSuddo7 = Suddo(lVar2, i10);
                int i77 = i10;
                while (iSuddo7 > iArr15[i77]) {
                    i77++;
                    Suddo(i77, 258, "zn");
                    iSuddo7 = (iSuddo7 << 1) | Suddo(lVar2, 1);
                }
                int i78 = iSuddo7 - iArr23[i77];
                Suddo(i78, 258, "zvec");
                i54 = iArr17[i78];
                i56 = i10;
                iArr9 = iArr18;
                iArr10 = iArr19;
                iArr11 = iArr20;
                i48 = i60;
                iArr14 = iArr23;
            }
            c13 = 0;
        }
        this.f47655Suddo = i57;
        this.Sudnew.f47652Suddo = -1;
        this.Sudcase = 1;
    }

    public final int Sudfor() throws IOException {
        a aVar;
        if (this.Sudcase == 0 || (aVar = this.Sudshort) == null) {
            return -1;
        }
        int[] iArr = aVar.Sudelse;
        int i10 = this.f47655Suddo + 1;
        int[] iArr2 = aVar.Sudvoid;
        if (iArr2 == null || iArr2.length < i10) {
            iArr2 = new int[i10];
            aVar.Sudvoid = iArr2;
        }
        byte[] bArr = aVar.f47647Sudbreak;
        iArr[0] = 0;
        System.arraycopy(aVar.Sudnew, 0, iArr, 1, 256);
        int i11 = iArr[0];
        for (int i12 = 1; i12 <= 256; i12++) {
            i11 += iArr[i12];
            iArr[i12] = i11;
        }
        int i13 = this.f47655Suddo;
        for (int i14 = 0; i14 <= i13; i14++) {
            int i15 = bArr[i14] & 255;
            int i16 = iArr[i15];
            iArr[i15] = i16 + 1;
            Suddo(i16, i10, "tt index");
            iArr2[i16] = i14;
        }
        int i17 = this.f47656Sudif;
        if (i17 < 0 || i17 >= iArr2.length) {
            throw new IOException("Stream corrupted");
        }
        this.Sudfinal = iArr2[i17];
        this.Sudlong = 0;
        this.f47653Sudbreak = 0;
        this.Sudthis = 256;
        if (!this.Sudint) {
            return Sudint();
        }
        this.Sudclass = 0;
        this.Sudconst = 0;
        return Sudnew();
    }

    public final int Sudif() throws IOException {
        switch (this.Sudcase) {
            case 0:
                return -1;
            case 1:
                return Sudfor();
            case 2:
                throw new IllegalStateException();
            case 3:
                if (this.Sudthis != this.Sudvoid) {
                    this.Sudcase = 2;
                    this.Sudlong = 1;
                    return Sudnew();
                }
                int i10 = this.Sudlong + 1;
                this.Sudlong = i10;
                if (i10 < 4) {
                    this.Sudcase = 2;
                    return Sudnew();
                }
                a aVar = this.Sudshort;
                byte[] bArr = aVar.f47647Sudbreak;
                int i11 = this.Sudfinal;
                this.Sudfloat = (char) (bArr[i11] & 255);
                Suddo(i11, aVar.Sudvoid.length, "su_tPos");
                this.Sudfinal = this.Sudshort.Sudvoid[this.Sudfinal];
                int i12 = this.Sudclass;
                if (i12 == 0) {
                    int i13 = this.Sudconst;
                    this.Sudclass = d.f47657Suddo[i13] - 1;
                    int i14 = i13 + 1;
                    this.Sudconst = i14;
                    if (i14 == 512) {
                        this.Sudconst = 0;
                    }
                } else {
                    this.Sudclass = i12 - 1;
                }
                this.Sudcatch = 0;
                this.Sudcase = 4;
                if (this.Sudclass == 1) {
                    this.Sudfloat = (char) (this.Sudfloat ^ 1);
                }
                if (this.Sudfloat > 0) {
                    this.Sudnew.Suddo(this.Sudthis);
                    this.Sudcatch++;
                    return this.Sudthis;
                }
                this.Sudcase = 2;
                this.f47653Sudbreak++;
                this.Sudlong = 0;
                return Sudnew();
            case 4:
                if (this.Sudcatch < this.Sudfloat) {
                    this.Sudnew.Suddo(this.Sudthis);
                    this.Sudcatch++;
                    return this.Sudthis;
                }
                this.Sudcase = 2;
                this.f47653Sudbreak++;
                this.Sudlong = 0;
                return Sudnew();
            case 5:
                throw new IllegalStateException();
            case 6:
                if (this.Sudthis != this.Sudvoid) {
                    this.Sudlong = 1;
                    return Sudint();
                }
                int i15 = this.Sudlong + 1;
                this.Sudlong = i15;
                if (i15 < 4) {
                    return Sudint();
                }
                Suddo(this.Sudfinal, this.Sudshort.f47647Sudbreak.length, "su_tPos");
                a aVar2 = this.Sudshort;
                byte[] bArr2 = aVar2.f47647Sudbreak;
                int i16 = this.Sudfinal;
                char c10 = (char) (bArr2[i16] & 255);
                this.Sudfloat = c10;
                this.Sudfinal = aVar2.Sudvoid[i16];
                this.Sudcatch = 0;
                if (c10 <= 0) {
                    this.f47653Sudbreak++;
                    this.Sudlong = 0;
                    return Sudint();
                }
                int i17 = this.Sudthis;
                this.Sudnew.Suddo(i17);
                this.Sudcatch++;
                this.Sudcase = 7;
                return i17;
            case 7:
                if (this.Sudcatch >= this.Sudfloat) {
                    this.f47653Sudbreak++;
                    this.Sudlong = 0;
                    return Sudint();
                }
                int i18 = this.Sudthis;
                this.Sudnew.Suddo(i18);
                this.Sudcatch++;
                this.Sudcase = 7;
                return i18;
            default:
                throw new IllegalStateException();
        }
    }

    public final int Sudint() throws IOException {
        if (this.f47653Sudbreak <= this.f47655Suddo) {
            this.Sudvoid = this.Sudthis;
            a aVar = this.Sudshort;
            byte[] bArr = aVar.f47647Sudbreak;
            int i10 = this.Sudfinal;
            int i11 = bArr[i10] & 255;
            this.Sudthis = i11;
            Suddo(i10, aVar.Sudvoid.length, "su_tPos");
            this.Sudfinal = this.Sudshort.Sudvoid[this.Sudfinal];
            this.f47653Sudbreak++;
            this.Sudcase = 6;
            this.Sudnew.Suddo(i11);
            return i11;
        }
        this.Sudcase = 5;
        int i12 = ~this.Sudnew.f47652Suddo;
        int i13 = this.f47654Sudchar;
        if (i13 != i12) {
            int i14 = this.Sudelse;
            this.Sudgoto = ((i14 >>> 31) | (i14 << 1)) ^ i13;
            throw new IOException("BZip2 CRC error");
        }
        int i15 = this.Sudgoto;
        this.Sudgoto = i12 ^ ((i15 >>> 31) | (i15 << 1));
        Suddo();
        return Sudfor();
    }

    public final int Sudnew() throws IOException {
        if (this.f47653Sudbreak > this.f47655Suddo) {
            int i10 = ~this.Sudnew.f47652Suddo;
            int i11 = this.f47654Sudchar;
            if (i11 != i10) {
                int i12 = this.Sudelse;
                this.Sudgoto = ((i12 >>> 31) | (i12 << 1)) ^ i11;
                throw new IOException("BZip2 CRC error");
            }
            int i13 = this.Sudgoto;
            this.Sudgoto = i10 ^ ((i13 >>> 31) | (i13 << 1));
            Suddo();
            return Sudfor();
        }
        this.Sudvoid = this.Sudthis;
        a aVar = this.Sudshort;
        byte[] bArr = aVar.f47647Sudbreak;
        int i14 = this.Sudfinal;
        int i15 = bArr[i14] & 255;
        Suddo(i14, aVar.Sudvoid.length, "su_tPos");
        this.Sudfinal = this.Sudshort.Sudvoid[this.Sudfinal];
        int i16 = this.Sudclass;
        if (i16 == 0) {
            int i17 = this.Sudconst;
            this.Sudclass = d.f47657Suddo[i17] - 1;
            int i18 = i17 + 1;
            this.Sudconst = i18;
            if (i18 == 512) {
                this.Sudconst = 0;
            }
        } else {
            this.Sudclass = i16 - 1;
        }
        int i19 = i15 ^ (this.Sudclass == 1 ? 1 : 0);
        this.Sudthis = i19;
        this.f47653Sudbreak++;
        this.Sudcase = 3;
        this.Sudnew.Suddo(i19);
        return i19;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        l lVar = this.Sudbyte;
        if (lVar != null) {
            try {
                lVar.close();
            } finally {
                this.Sudshort = null;
                this.Sudbyte = null;
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.Sudbyte == null) {
            throw new IOException("Stream closed");
        }
        int iSudif = Sudif();
        count(iSudif < 0 ? -1 : 1);
        return iSudif;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("offs(" + i10 + ") < 0.");
        }
        if (i11 >= 0) {
            int i12 = i10 + i11;
            if (i12 <= bArr.length) {
                if (this.Sudbyte == null) {
                    throw new IOException("Stream closed");
                }
                if (i11 == 0) {
                    return 0;
                }
                int i13 = i10;
                while (i13 < i12) {
                    int iSudif = Sudif();
                    if (iSudif < 0) {
                        break;
                    }
                    bArr[i13] = (byte) iSudif;
                    count(1);
                    i13++;
                }
                if (i13 == i10) {
                    return -1;
                }
                return i13 - i10;
            }
            throw new IndexOutOfBoundsException("offs(" + i10 + ") + len(" + i11 + ") > dest.length(" + bArr.length + ").");
        }
        throw new IndexOutOfBoundsException("len(" + i11 + ") < 0.");
    }

    public static int Suddo(l lVar, int i10) throws IOException {
        long bits = lVar.readBits(i10);
        if (bits >= 0) {
            return (int) bits;
        }
        throw new IOException("Unexpected end of stream");
    }

    public static void Suddo(int i10, int i11, String str) throws IOException {
        if (i10 < 0) {
            throw new IOException("Corrupted input, " + str + " value negative");
        }
        if (i10 < i11) {
            return;
        }
        throw new IOException("Corrupted input, " + str + " value too big");
    }
}
