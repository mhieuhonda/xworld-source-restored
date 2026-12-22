package org.bouncycastle.pqc.crypto.rainbow;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes7.dex */
public class f extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f36032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final short[][] f36033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final short[][] f36034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final short[][] f36035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final short[][] f36036h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final short[][][] f36037i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final short[][][] f36038j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final short[][][] f36039k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final short[][][] f36040l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final short[][][] f36041m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final short[][][] f36042n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final short[][][] f36043o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final byte[] f36044p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public byte[] f36045q;

    public f(e eVar, byte[] bArr) {
        super(true, eVar);
        if (eVar.i() == Version.COMPRESSED) {
            byte[] bArrCopyOfRange = org.bouncycastle.util.a.copyOfRange(bArr, 0, eVar.b());
            this.f36044p = bArrCopyOfRange;
            byte[] bArrCopyOfRange2 = org.bouncycastle.util.a.copyOfRange(bArr, eVar.b(), eVar.b() + eVar.c());
            this.f36032d = bArrCopyOfRange2;
            f fVarJ = new c(eVar, bArrCopyOfRange, bArrCopyOfRange2).j();
            this.f36045q = fVarJ.f36045q;
            this.f36033e = fVarJ.f36033e;
            this.f36034f = fVarJ.f36034f;
            this.f36035g = fVarJ.f36035g;
            this.f36036h = fVarJ.f36036h;
            this.f36037i = fVarJ.f36037i;
            this.f36038j = fVarJ.f36038j;
            this.f36039k = fVarJ.f36039k;
            this.f36040l = fVarJ.f36040l;
            this.f36041m = fVarJ.f36041m;
            this.f36042n = fVarJ.f36042n;
            this.f36043o = fVarJ.f36043o;
            return;
        }
        int iH = eVar.h();
        int iF = eVar.f();
        int iG = eVar.g();
        Class cls = Short.TYPE;
        short[][] sArr = (short[][]) Array.newInstance((Class<?>) cls, iF, iG);
        this.f36033e = sArr;
        short[][] sArr2 = (short[][]) Array.newInstance((Class<?>) cls, iH, iF);
        this.f36034f = sArr2;
        short[][] sArr3 = (short[][]) Array.newInstance((Class<?>) cls, iH, iG);
        this.f36036h = sArr3;
        short[][] sArr4 = (short[][]) Array.newInstance((Class<?>) cls, iF, iG);
        this.f36035g = sArr4;
        short[][][] sArr5 = (short[][][]) Array.newInstance((Class<?>) cls, iF, iH, iH);
        this.f36037i = sArr5;
        short[][][] sArr6 = (short[][][]) Array.newInstance((Class<?>) cls, iF, iH, iF);
        this.f36038j = sArr6;
        short[][][] sArr7 = (short[][][]) Array.newInstance((Class<?>) cls, iG, iH, iH);
        this.f36039k = sArr7;
        short[][][] sArr8 = (short[][][]) Array.newInstance((Class<?>) cls, iG, iH, iF);
        this.f36040l = sArr8;
        short[][][] sArr9 = (short[][][]) Array.newInstance((Class<?>) cls, iG, iH, iG);
        this.f36041m = sArr9;
        short[][][] sArr10 = (short[][][]) Array.newInstance((Class<?>) cls, iG, iF, iF);
        this.f36042n = sArr10;
        short[][][] sArr11 = (short[][][]) Array.newInstance((Class<?>) cls, iG, iF, iG);
        this.f36043o = sArr11;
        this.f36044p = null;
        byte[] bArrCopyOfRange3 = org.bouncycastle.util.a.copyOfRange(bArr, 0, eVar.c());
        this.f36032d = bArrCopyOfRange3;
        int length = bArrCopyOfRange3.length;
        int iLoadEncoded = length + h.loadEncoded(sArr, bArr, length);
        int iLoadEncoded2 = iLoadEncoded + h.loadEncoded(sArr2, bArr, iLoadEncoded);
        int iLoadEncoded3 = iLoadEncoded2 + h.loadEncoded(sArr3, bArr, iLoadEncoded2);
        int iLoadEncoded4 = iLoadEncoded3 + h.loadEncoded(sArr4, bArr, iLoadEncoded3);
        int iLoadEncoded5 = iLoadEncoded4 + h.loadEncoded(sArr5, bArr, iLoadEncoded4, true);
        int iLoadEncoded6 = iLoadEncoded5 + h.loadEncoded(sArr6, bArr, iLoadEncoded5, false);
        int iLoadEncoded7 = iLoadEncoded6 + h.loadEncoded(sArr7, bArr, iLoadEncoded6, true);
        int iLoadEncoded8 = iLoadEncoded7 + h.loadEncoded(sArr8, bArr, iLoadEncoded7, false);
        int iLoadEncoded9 = iLoadEncoded8 + h.loadEncoded(sArr9, bArr, iLoadEncoded8, false);
        int iLoadEncoded10 = iLoadEncoded9 + h.loadEncoded(sArr10, bArr, iLoadEncoded9, true);
        this.f36045q = org.bouncycastle.util.a.copyOfRange(bArr, iLoadEncoded10 + h.loadEncoded(sArr11, bArr, iLoadEncoded10, false), bArr.length);
    }

    public byte[] getEncoded() {
        return getParameters().i() == Version.COMPRESSED ? org.bouncycastle.util.a.concatenate(this.f36044p, this.f36032d) : org.bouncycastle.util.a.concatenate(getPrivateKey(), this.f36045q);
    }

    public byte[] getPrivateKey() {
        return getParameters().i() == Version.COMPRESSED ? org.bouncycastle.util.a.concatenate(this.f36044p, this.f36032d) : org.bouncycastle.util.a.concatenate(org.bouncycastle.util.a.concatenate(org.bouncycastle.util.a.concatenate(org.bouncycastle.util.a.concatenate(org.bouncycastle.util.a.concatenate(org.bouncycastle.util.a.concatenate(org.bouncycastle.util.a.concatenate(org.bouncycastle.util.a.concatenate(org.bouncycastle.util.a.concatenate(org.bouncycastle.util.a.concatenate(org.bouncycastle.util.a.concatenate(this.f36032d, h.getEncoded(this.f36033e)), h.getEncoded(this.f36034f)), h.getEncoded(this.f36036h)), h.getEncoded(this.f36035g)), h.getEncoded(this.f36037i, true)), h.getEncoded(this.f36038j, false)), h.getEncoded(this.f36039k, true)), h.getEncoded(this.f36040l, false)), h.getEncoded(this.f36041m, false)), h.getEncoded(this.f36042n, true)), h.getEncoded(this.f36043o, false));
    }

    public byte[] getPublicKey() {
        return this.f36045q;
    }

    public f(e eVar, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        super(true, eVar);
        f fVarJ = new c(eVar, bArr, bArr2).j();
        this.f36044p = bArr;
        this.f36045q = bArr3;
        this.f36032d = bArr2;
        this.f36033e = fVarJ.f36033e;
        this.f36034f = fVarJ.f36034f;
        this.f36035g = fVarJ.f36035g;
        this.f36036h = fVarJ.f36036h;
        this.f36037i = fVarJ.f36037i;
        this.f36038j = fVarJ.f36038j;
        this.f36039k = fVarJ.f36039k;
        this.f36040l = fVarJ.f36040l;
        this.f36041m = fVarJ.f36041m;
        this.f36042n = fVarJ.f36042n;
        this.f36043o = fVarJ.f36043o;
    }

    public f(e eVar, byte[] bArr, short[][] sArr, short[][] sArr2, short[][] sArr3, short[][] sArr4, short[][][] sArr5, short[][][] sArr6, short[][][] sArr7, short[][][] sArr8, short[][][] sArr9, short[][][] sArr10, short[][][] sArr11, byte[] bArr2) {
        super(true, eVar);
        this.f36044p = null;
        this.f36045q = bArr2;
        this.f36032d = (byte[]) bArr.clone();
        this.f36033e = h.cloneArray(sArr);
        this.f36034f = h.cloneArray(sArr2);
        this.f36035g = h.cloneArray(sArr3);
        this.f36036h = h.cloneArray(sArr4);
        this.f36037i = h.cloneArray(sArr5);
        this.f36038j = h.cloneArray(sArr6);
        this.f36039k = h.cloneArray(sArr7);
        this.f36040l = h.cloneArray(sArr8);
        this.f36041m = h.cloneArray(sArr9);
        this.f36042n = h.cloneArray(sArr10);
        this.f36043o = h.cloneArray(sArr11);
    }
}
