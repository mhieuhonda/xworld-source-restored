package org.bouncycastle.pqc.crypto.rainbow;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes7.dex */
public class g extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public short[][][] f36046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f36047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public short[][][] f36048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public short[][][] f36049g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public short[][][] f36050h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public short[][][] f36051i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public short[][][] f36052j;

    public g(e eVar, byte[] bArr) {
        super(false, eVar);
        int iD = eVar.d();
        int iE = eVar.e();
        Version versionI = getParameters().i();
        Version version = Version.CLASSIC;
        Class cls = Short.TYPE;
        if (versionI != version) {
            this.f36047e = org.bouncycastle.util.a.copyOfRange(bArr, 0, eVar.b());
            this.f36048f = (short[][][]) Array.newInstance((Class<?>) cls, eVar.f(), eVar.h(), eVar.g());
            this.f36049g = (short[][][]) Array.newInstance((Class<?>) cls, eVar.f(), eVar.f(), eVar.f());
            this.f36050h = (short[][][]) Array.newInstance((Class<?>) cls, eVar.f(), eVar.f(), eVar.g());
            this.f36051i = (short[][][]) Array.newInstance((Class<?>) cls, eVar.f(), eVar.g(), eVar.g());
            this.f36052j = (short[][][]) Array.newInstance((Class<?>) cls, eVar.g(), eVar.g(), eVar.g());
            int iB = eVar.b();
            int iLoadEncoded = iB + h.loadEncoded(this.f36048f, bArr, iB, false);
            int iLoadEncoded2 = iLoadEncoded + h.loadEncoded(this.f36049g, bArr, iLoadEncoded, true);
            int iLoadEncoded3 = iLoadEncoded2 + h.loadEncoded(this.f36050h, bArr, iLoadEncoded2, false);
            int iLoadEncoded4 = iLoadEncoded3 + h.loadEncoded(this.f36051i, bArr, iLoadEncoded3, true);
            if (iLoadEncoded4 + h.loadEncoded(this.f36052j, bArr, iLoadEncoded4, true) != bArr.length) {
                throw new IllegalArgumentException("unparsed data in key encoding");
            }
            return;
        }
        this.f36046d = (short[][][]) Array.newInstance((Class<?>) cls, iD, iE, iE);
        int i10 = 0;
        for (int i11 = 0; i11 < iE; i11++) {
            for (int i12 = 0; i12 < iE; i12++) {
                for (int i13 = 0; i13 < iD; i13++) {
                    short[][][] sArr = this.f36046d;
                    if (i11 > i12) {
                        sArr[i13][i11][i12] = 0;
                    } else {
                        sArr[i13][i11][i12] = (short) (bArr[i10] & 255);
                        i10++;
                    }
                }
            }
        }
    }

    public byte[] getEncoded() {
        return getParameters().i() != Version.CLASSIC ? org.bouncycastle.util.a.concatenate(org.bouncycastle.util.a.concatenate(org.bouncycastle.util.a.concatenate(org.bouncycastle.util.a.concatenate(org.bouncycastle.util.a.concatenate(this.f36047e, h.getEncoded(this.f36048f, false)), h.getEncoded(this.f36049g, true)), h.getEncoded(this.f36050h, false)), h.getEncoded(this.f36051i, true)), h.getEncoded(this.f36052j, true)) : h.getEncoded(this.f36046d, true);
    }

    public short[][][] getPk() {
        return h.cloneArray(this.f36046d);
    }

    public g(e eVar, byte[] bArr, short[][][] sArr, short[][][] sArr2, short[][][] sArr3, short[][][] sArr4, short[][][] sArr5) {
        super(false, eVar);
        this.f36047e = (byte[]) bArr.clone();
        this.f36048f = h.cloneArray(sArr);
        this.f36049g = h.cloneArray(sArr2);
        this.f36050h = h.cloneArray(sArr3);
        this.f36051i = h.cloneArray(sArr4);
        this.f36052j = h.cloneArray(sArr5);
    }

    public g(e eVar, short[][][] sArr, short[][][] sArr2, short[][][] sArr3, short[][][] sArr4, short[][][] sArr5, short[][][] sArr6, short[][][] sArr7, short[][][] sArr8, short[][][] sArr9, short[][][] sArr10, short[][][] sArr11, short[][][] sArr12) {
        super(false, eVar);
        int iH = eVar.h();
        int iF = eVar.f();
        int iG = eVar.g();
        this.f36046d = (short[][][]) Array.newInstance((Class<?>) Short.TYPE, eVar.d(), eVar.e(), eVar.e());
        for (int i10 = 0; i10 < iF; i10++) {
            for (int i11 = 0; i11 < iH; i11++) {
                System.arraycopy(sArr[i10][i11], 0, this.f36046d[i10][i11], 0, iH);
                System.arraycopy(sArr2[i10][i11], 0, this.f36046d[i10][i11], iH, iF);
                System.arraycopy(sArr3[i10][i11], 0, this.f36046d[i10][i11], iH + iF, iG);
            }
            for (int i12 = 0; i12 < iF; i12++) {
                int i13 = i12 + iH;
                System.arraycopy(sArr4[i10][i12], 0, this.f36046d[i10][i13], iH, iF);
                System.arraycopy(sArr5[i10][i12], 0, this.f36046d[i10][i13], iH + iF, iG);
            }
            for (int i14 = 0; i14 < iG; i14++) {
                System.arraycopy(sArr6[i10][i14], 0, this.f36046d[i10][i14 + iH + iF], iH + iF, iG);
            }
        }
        for (int i15 = 0; i15 < iG; i15++) {
            for (int i16 = 0; i16 < iH; i16++) {
                int i17 = i15 + iF;
                System.arraycopy(sArr7[i15][i16], 0, this.f36046d[i17][i16], 0, iH);
                System.arraycopy(sArr8[i15][i16], 0, this.f36046d[i17][i16], iH, iF);
                System.arraycopy(sArr9[i15][i16], 0, this.f36046d[i17][i16], iH + iF, iG);
            }
            for (int i18 = 0; i18 < iF; i18++) {
                int i19 = i15 + iF;
                int i20 = i18 + iH;
                System.arraycopy(sArr10[i15][i18], 0, this.f36046d[i19][i20], iH, iF);
                System.arraycopy(sArr11[i15][i18], 0, this.f36046d[i19][i20], iH + iF, iG);
            }
            for (int i21 = 0; i21 < iG; i21++) {
                System.arraycopy(sArr12[i15][i21], 0, this.f36046d[i15 + iF][i21 + iH + iF], iH + iF, iG);
            }
        }
    }
}
