package org.bouncycastle.crypto.engines;

import eg.l0;
import eg.p0;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.MaxBytesExceededException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.y;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.i;
import org.bouncycastle.util.n;

/* JADX INFO: loaded from: classes7.dex */
public class f implements y {
    public static final int DEFAULT_ROUNDS = 20;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f35274g = n.littleEndianToInt(Strings.toByteArray("expand 16-byte kexpand 32-byte k"), 0, 8);
    protected static final byte[] sigma = Strings.toByteArray("expand 32-byte k");
    protected static final byte[] tau = Strings.toByteArray("expand 16-byte k");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f35276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f35277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35279e;
    protected int[] engineState;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35280f;
    protected int rounds;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f35281x;

    public f() {
        this(20);
    }

    public static void salsaCore(int i10, int[] iArr, int[] iArr2) {
        if (iArr.length != 16) {
            throw new IllegalArgumentException();
        }
        if (iArr2.length != 16) {
            throw new IllegalArgumentException();
        }
        if (i10 % 2 != 0) {
            throw new IllegalArgumentException("Number of rounds must be even");
        }
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        char c10 = 3;
        int i14 = iArr[3];
        char c11 = 4;
        int i15 = iArr[4];
        char c12 = 5;
        int i16 = iArr[5];
        char c13 = 6;
        int i17 = iArr[6];
        int i18 = 7;
        int i19 = iArr[7];
        int i20 = iArr[8];
        int i21 = 9;
        int i22 = iArr[9];
        int i23 = iArr[10];
        int i24 = iArr[11];
        int i25 = iArr[12];
        int i26 = 13;
        int i27 = iArr[13];
        int i28 = iArr[14];
        int iRotateLeft = iArr[15];
        int iRotateLeft2 = i28;
        int iRotateLeft3 = i27;
        int iRotateLeft4 = i25;
        int iRotateLeft5 = i24;
        int iRotateLeft6 = i23;
        int i29 = i22;
        int i30 = i20;
        int i31 = i19;
        int i32 = i17;
        int iRotateLeft7 = i16;
        int i33 = i15;
        int i34 = i14;
        int i35 = i13;
        int i36 = i12;
        int iRotateLeft8 = i11;
        int i37 = i10;
        while (true) {
            char c14 = c10;
            if (i37 <= 0) {
                char c15 = c11;
                char c16 = c12;
                char c17 = c13;
                iArr2[0] = iRotateLeft8 + iArr[0];
                iArr2[1] = i36 + iArr[1];
                iArr2[2] = i35 + iArr[2];
                iArr2[c14] = i34 + iArr[c14];
                iArr2[c15] = i33 + iArr[c15];
                iArr2[c16] = iRotateLeft7 + iArr[c16];
                iArr2[c17] = i32 + iArr[c17];
                iArr2[7] = i31 + iArr[7];
                iArr2[8] = i30 + iArr[8];
                iArr2[9] = i29 + iArr[9];
                iArr2[10] = iRotateLeft6 + iArr[10];
                iArr2[11] = iRotateLeft5 + iArr[11];
                iArr2[12] = iRotateLeft4 + iArr[12];
                iArr2[13] = iRotateLeft3 + iArr[13];
                iArr2[14] = iRotateLeft2 + iArr[14];
                iArr2[15] = iRotateLeft + iArr[15];
                return;
            }
            int iRotateLeft9 = i.rotateLeft(iRotateLeft8 + iRotateLeft4, i18) ^ i33;
            int iRotateLeft10 = i30 ^ i.rotateLeft(iRotateLeft9 + iRotateLeft8, i21);
            char c18 = c11;
            int iRotateLeft11 = iRotateLeft4 ^ i.rotateLeft(iRotateLeft10 + iRotateLeft9, i26);
            char c19 = c12;
            char c20 = c13;
            int iRotateLeft12 = iRotateLeft8 ^ i.rotateLeft(iRotateLeft11 + iRotateLeft10, 18);
            int iRotateLeft13 = i29 ^ i.rotateLeft(iRotateLeft7 + i36, i18);
            int iRotateLeft14 = iRotateLeft3 ^ i.rotateLeft(iRotateLeft13 + iRotateLeft7, i21);
            int iRotateLeft15 = i.rotateLeft(iRotateLeft14 + iRotateLeft13, i26) ^ i36;
            int iRotateLeft16 = i.rotateLeft(iRotateLeft15 + iRotateLeft14, 18) ^ iRotateLeft7;
            int iRotateLeft17 = iRotateLeft2 ^ i.rotateLeft(iRotateLeft6 + i32, 7);
            int iRotateLeft18 = i35 ^ i.rotateLeft(iRotateLeft17 + iRotateLeft6, 9);
            int iRotateLeft19 = i32 ^ i.rotateLeft(iRotateLeft18 + iRotateLeft17, 13);
            int iRotateLeft20 = iRotateLeft6 ^ i.rotateLeft(iRotateLeft19 + iRotateLeft18, 18);
            int iRotateLeft21 = i34 ^ i.rotateLeft(iRotateLeft + iRotateLeft5, 7);
            int iRotateLeft22 = i31 ^ i.rotateLeft(iRotateLeft21 + iRotateLeft, 9);
            int iRotateLeft23 = iRotateLeft5 ^ i.rotateLeft(iRotateLeft22 + iRotateLeft21, 13);
            int iRotateLeft24 = iRotateLeft ^ i.rotateLeft(iRotateLeft23 + iRotateLeft22, 18);
            int iRotateLeft25 = iRotateLeft15 ^ i.rotateLeft(iRotateLeft12 + iRotateLeft21, 7);
            int iRotateLeft26 = i.rotateLeft(iRotateLeft25 + iRotateLeft12, 9) ^ iRotateLeft18;
            int iRotateLeft27 = iRotateLeft21 ^ i.rotateLeft(iRotateLeft26 + iRotateLeft25, 13);
            iRotateLeft8 = iRotateLeft12 ^ i.rotateLeft(iRotateLeft27 + iRotateLeft26, 18);
            int iRotateLeft28 = i.rotateLeft(iRotateLeft16 + iRotateLeft9, 7) ^ iRotateLeft19;
            int iRotateLeft29 = i.rotateLeft(iRotateLeft28 + iRotateLeft16, 9) ^ iRotateLeft22;
            int iRotateLeft30 = iRotateLeft9 ^ i.rotateLeft(iRotateLeft29 + iRotateLeft28, 13);
            iRotateLeft7 = iRotateLeft16 ^ i.rotateLeft(iRotateLeft30 + iRotateLeft29, 18);
            iRotateLeft5 = iRotateLeft23 ^ i.rotateLeft(iRotateLeft20 + iRotateLeft13, 7);
            int iRotateLeft31 = i.rotateLeft(iRotateLeft5 + iRotateLeft20, 9) ^ iRotateLeft10;
            int iRotateLeft32 = i.rotateLeft(iRotateLeft31 + iRotateLeft5, 13) ^ iRotateLeft13;
            iRotateLeft6 = iRotateLeft20 ^ i.rotateLeft(iRotateLeft32 + iRotateLeft31, 18);
            iRotateLeft4 = iRotateLeft11 ^ i.rotateLeft(iRotateLeft24 + iRotateLeft17, 7);
            iRotateLeft3 = iRotateLeft14 ^ i.rotateLeft(iRotateLeft4 + iRotateLeft24, 9);
            iRotateLeft2 = iRotateLeft17 ^ i.rotateLeft(iRotateLeft3 + iRotateLeft4, 13);
            iRotateLeft = iRotateLeft24 ^ i.rotateLeft(iRotateLeft2 + iRotateLeft3, 18);
            i37 -= 2;
            i30 = iRotateLeft31;
            i36 = iRotateLeft25;
            i32 = iRotateLeft28;
            i33 = iRotateLeft30;
            i31 = iRotateLeft29;
            i29 = iRotateLeft32;
            c10 = c14;
            c11 = c18;
            c12 = c19;
            c13 = c20;
            i18 = 7;
            i35 = iRotateLeft26;
            i34 = iRotateLeft27;
            i21 = 9;
            i26 = 13;
        }
    }

    public final boolean a() {
        int i10 = this.f35278d + 1;
        this.f35278d = i10;
        if (i10 == 0) {
            int i11 = this.f35279e + 1;
            this.f35279e = i11;
            if (i11 == 0) {
                int i12 = this.f35280f + 1;
                this.f35280f = i12;
                if ((i12 & 32) != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public void advanceCounter() {
        int[] iArr = this.engineState;
        int i10 = iArr[8] + 1;
        iArr[8] = i10;
        if (i10 == 0) {
            iArr[9] = iArr[9] + 1;
        }
    }

    public final boolean b(int i10) {
        int i11 = this.f35278d + i10;
        this.f35278d = i11;
        if (i11 < i10 && i11 >= 0) {
            int i12 = this.f35279e + 1;
            this.f35279e = i12;
            if (i12 == 0) {
                int i13 = this.f35280f + 1;
                this.f35280f = i13;
                if ((i13 & 32) != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c() {
        this.f35278d = 0;
        this.f35279e = 0;
        this.f35280f = 0;
    }

    public void generateKeyStream(byte[] bArr) {
        salsaCore(this.rounds, this.engineState, this.f35281x);
        n.intToLittleEndian(this.f35281x, bArr, 0);
    }

    @Override // org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    public String getAlgorithmName() {
        if (this.rounds == 20) {
            return "Salsa20";
        }
        return "Salsa20/" + this.rounds;
    }

    public long getCounter() {
        int[] iArr = this.engineState;
        return (((long) iArr[9]) << 32) | (((long) iArr[8]) & 4294967295L);
    }

    public int getNonceSize() {
        return 8;
    }

    @Override // org.bouncycastle.crypto.y, org.bouncycastle.crypto.x
    public long getPosition() {
        return (getCounter() * 64) + ((long) this.f35275a);
    }

    @Override // org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    public void init(boolean z10, org.bouncycastle.crypto.f fVar) {
        if (!(fVar instanceof p0)) {
            throw new IllegalArgumentException(getAlgorithmName() + " Init parameters must include an IV");
        }
        p0 p0Var = (p0) fVar;
        byte[] iv = p0Var.getIV();
        if (iv == null || iv.length != getNonceSize()) {
            throw new IllegalArgumentException(getAlgorithmName() + " requires exactly " + getNonceSize() + " bytes of IV");
        }
        org.bouncycastle.crypto.f parameters = p0Var.getParameters();
        if (parameters == null) {
            if (!this.f35277c) {
                throw new IllegalStateException(getAlgorithmName() + " KeyParameter can not be null for first initialisation");
            }
            setKey(null, iv);
        } else {
            if (!(parameters instanceof l0)) {
                throw new IllegalArgumentException(getAlgorithmName() + " Init parameters must contain a KeyParameter (or null for re-init)");
            }
            byte[] key = ((l0) parameters).getKey();
            setKey(key, iv);
            org.bouncycastle.crypto.i.checkConstraints(new zf.b(getAlgorithmName(), key.length * 8, fVar, g.a(z10)));
        }
        reset();
        this.f35277c = true;
    }

    public void packTauOrSigma(int i10, int[] iArr, int i11) {
        int i12 = (i10 - 16) / 4;
        int[] iArr2 = f35274g;
        iArr[i11] = iArr2[i12];
        iArr[i11 + 1] = iArr2[i12 + 1];
        iArr[i11 + 2] = iArr2[i12 + 2];
        iArr[i11 + 3] = iArr2[i12 + 3];
    }

    @Override // org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (!this.f35277c) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        }
        if (i10 + i11 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i12 + i11 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        if (b(i11)) {
            throw new MaxBytesExceededException("2^70 byte limit per IV would be exceeded; Change IV");
        }
        for (int i13 = 0; i13 < i11; i13++) {
            byte[] bArr3 = this.f35276b;
            int i14 = this.f35275a;
            bArr2[i13 + i12] = (byte) (bArr3[i14] ^ bArr[i13 + i10]);
            int i15 = (i14 + 1) & 63;
            this.f35275a = i15;
            if (i15 == 0) {
                advanceCounter();
                generateKeyStream(this.f35276b);
            }
        }
        return i11;
    }

    @Override // org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    public void reset() {
        this.f35275a = 0;
        c();
        resetCounter();
        generateKeyStream(this.f35276b);
    }

    public void resetCounter() {
        int[] iArr = this.engineState;
        iArr[9] = 0;
        iArr[8] = 0;
    }

    public void retreatCounter() {
        int[] iArr = this.engineState;
        int i10 = iArr[8];
        if (i10 == 0 && iArr[9] == 0) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        int i11 = i10 - 1;
        iArr[8] = i11;
        if (i11 == -1) {
            iArr[9] = iArr[9] - 1;
        }
    }

    @Override // org.bouncycastle.crypto.y, org.bouncycastle.crypto.a0
    public byte returnByte(byte b10) {
        if (a()) {
            throw new MaxBytesExceededException("2^70 byte limit per IV; Change IV");
        }
        byte[] bArr = this.f35276b;
        int i10 = this.f35275a;
        byte b11 = (byte) (b10 ^ bArr[i10]);
        int i11 = (i10 + 1) & 63;
        this.f35275a = i11;
        if (i11 == 0) {
            advanceCounter();
            generateKeyStream(this.f35276b);
        }
        return b11;
    }

    @Override // org.bouncycastle.crypto.y, org.bouncycastle.crypto.x
    public long seekTo(long j10) {
        reset();
        return skip(j10);
    }

    public void setKey(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            if (bArr.length != 16 && bArr.length != 32) {
                throw new IllegalArgumentException(getAlgorithmName() + " requires 128 bit or 256 bit key");
            }
            int length = (bArr.length - 16) / 4;
            int[] iArr = this.engineState;
            int[] iArr2 = f35274g;
            iArr[0] = iArr2[length];
            iArr[5] = iArr2[length + 1];
            iArr[10] = iArr2[length + 2];
            iArr[15] = iArr2[length + 3];
            n.littleEndianToInt(bArr, 0, iArr, 1, 4);
            n.littleEndianToInt(bArr, bArr.length - 16, this.engineState, 11, 4);
        }
        n.littleEndianToInt(bArr2, 0, this.engineState, 6, 2);
    }

    @Override // org.bouncycastle.crypto.y, org.bouncycastle.crypto.x
    public long skip(long j10) {
        long j11;
        if (j10 >= 0) {
            if (j10 >= 64) {
                long j12 = j10 / 64;
                advanceCounter(j12);
                j11 = j10 - (j12 * 64);
            } else {
                j11 = j10;
            }
            int i10 = this.f35275a;
            int i11 = (((int) j11) + i10) & 63;
            this.f35275a = i11;
            if (i11 < i10) {
                advanceCounter();
            }
        } else {
            long j13 = -j10;
            if (j13 >= 64) {
                long j14 = j13 / 64;
                retreatCounter(j14);
                j13 -= j14 * 64;
            }
            for (long j15 = 0; j15 < j13; j15++) {
                if (this.f35275a == 0) {
                    retreatCounter();
                }
                this.f35275a = (this.f35275a - 1) & 63;
            }
        }
        generateKeyStream(this.f35276b);
        return j10;
    }

    public f(int i10) {
        this.f35275a = 0;
        this.engineState = new int[16];
        this.f35281x = new int[16];
        this.f35276b = new byte[64];
        this.f35277c = false;
        if (i10 <= 0 || (i10 & 1) != 0) {
            throw new IllegalArgumentException("'rounds' must be a positive, even number");
        }
        this.rounds = i10;
    }

    public void advanceCounter(long j10) {
        int i10 = (int) (j10 >>> 32);
        int i11 = (int) j10;
        if (i10 > 0) {
            int[] iArr = this.engineState;
            iArr[9] = iArr[9] + i10;
        }
        int[] iArr2 = this.engineState;
        int i12 = iArr2[8];
        int i13 = i11 + i12;
        iArr2[8] = i13;
        if (i12 == 0 || i13 >= i12) {
            return;
        }
        iArr2[9] = iArr2[9] + 1;
    }

    public void retreatCounter(long j10) {
        int i10 = (int) (j10 >>> 32);
        int i11 = (int) j10;
        if (i10 != 0) {
            int[] iArr = this.engineState;
            int i12 = iArr[9];
            if ((((long) i12) & 4294967295L) < (((long) i10) & 4294967295L)) {
                throw new IllegalStateException("attempt to reduce counter past zero.");
            }
            iArr[9] = i12 - i10;
        }
        int[] iArr2 = this.engineState;
        int i13 = iArr2[8];
        if ((((long) i13) & 4294967295L) >= (4294967295L & ((long) i11))) {
            iArr2[8] = i13 - i11;
            return;
        }
        int i14 = iArr2[9];
        if (i14 == 0) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        iArr2[9] = i14 - 1;
        iArr2[8] = i13 - i11;
    }
}
