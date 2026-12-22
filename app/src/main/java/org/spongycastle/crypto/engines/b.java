package org.spongycastle.crypto.engines;

import il.c0;
import il.f0;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.MaxBytesExceededException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.h;
import org.spongycastle.crypto.r;
import org.spongycastle.util.Strings;
import org.spongycastle.util.i;

/* JADX INFO: loaded from: classes7.dex */
public class b implements r {
    public static final int DEFAULT_ROUNDS = 20;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f36819g = i.littleEndianToInt(Strings.toByteArray("expand 16-byte kexpand 32-byte k"), 0, 8);
    protected static final byte[] sigma = Strings.toByteArray("expand 32-byte k");
    protected static final byte[] tau = Strings.toByteArray("expand 16-byte k");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f36821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36824e;
    protected int[] engineState;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36825f;
    protected int rounds;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected int[] f36826x;

    public b() {
        this(20);
    }

    public static int rotl(int i10, int i11) {
        return (i10 >>> (-i11)) | (i10 << i11);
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
        int iRotl = iArr[15];
        int iRotl2 = i28;
        int iRotl3 = i27;
        int iRotl4 = i25;
        int iRotl5 = i24;
        int iRotl6 = i23;
        int i29 = i22;
        int i30 = i20;
        int i31 = i19;
        int i32 = i17;
        int iRotl7 = i16;
        int i33 = i15;
        int i34 = i14;
        int i35 = i13;
        int i36 = i12;
        int iRotl8 = i11;
        int i37 = i10;
        while (i37 > 0) {
            char c14 = c10;
            int iRotl9 = rotl(iRotl8 + iRotl4, i18) ^ i33;
            int iRotl10 = i30 ^ rotl(iRotl9 + iRotl8, i21);
            char c15 = c11;
            int iRotl11 = iRotl4 ^ rotl(iRotl10 + iRotl9, i26);
            char c16 = c12;
            char c17 = c13;
            int iRotl12 = iRotl8 ^ rotl(iRotl11 + iRotl10, 18);
            int iRotl13 = i29 ^ rotl(iRotl7 + i36, i18);
            int iRotl14 = iRotl3 ^ rotl(iRotl13 + iRotl7, i21);
            int iRotl15 = rotl(iRotl14 + iRotl13, i26) ^ i36;
            int iRotl16 = rotl(iRotl15 + iRotl14, 18) ^ iRotl7;
            int iRotl17 = iRotl2 ^ rotl(iRotl6 + i32, 7);
            int iRotl18 = i35 ^ rotl(iRotl17 + iRotl6, 9);
            int iRotl19 = i32 ^ rotl(iRotl18 + iRotl17, 13);
            int iRotl20 = iRotl6 ^ rotl(iRotl19 + iRotl18, 18);
            int iRotl21 = i34 ^ rotl(iRotl + iRotl5, 7);
            int iRotl22 = i31 ^ rotl(iRotl21 + iRotl, 9);
            int iRotl23 = iRotl5 ^ rotl(iRotl22 + iRotl21, 13);
            int iRotl24 = iRotl ^ rotl(iRotl23 + iRotl22, 18);
            int iRotl25 = iRotl15 ^ rotl(iRotl12 + iRotl21, 7);
            int iRotl26 = rotl(iRotl25 + iRotl12, 9) ^ iRotl18;
            int iRotl27 = iRotl21 ^ rotl(iRotl26 + iRotl25, 13);
            iRotl8 = iRotl12 ^ rotl(iRotl27 + iRotl26, 18);
            int iRotl28 = rotl(iRotl16 + iRotl9, 7) ^ iRotl19;
            int iRotl29 = rotl(iRotl28 + iRotl16, 9) ^ iRotl22;
            int iRotl30 = iRotl9 ^ rotl(iRotl29 + iRotl28, 13);
            iRotl7 = iRotl16 ^ rotl(iRotl30 + iRotl29, 18);
            iRotl5 = iRotl23 ^ rotl(iRotl20 + iRotl13, 7);
            int iRotl31 = rotl(iRotl5 + iRotl20, 9) ^ iRotl10;
            int iRotl32 = rotl(iRotl31 + iRotl5, 13) ^ iRotl13;
            iRotl6 = iRotl20 ^ rotl(iRotl32 + iRotl31, 18);
            iRotl4 = iRotl11 ^ rotl(iRotl24 + iRotl17, 7);
            iRotl3 = iRotl14 ^ rotl(iRotl4 + iRotl24, 9);
            iRotl2 = iRotl17 ^ rotl(iRotl3 + iRotl4, 13);
            iRotl = iRotl24 ^ rotl(iRotl2 + iRotl3, 18);
            i37 -= 2;
            i30 = iRotl31;
            i36 = iRotl25;
            i32 = iRotl28;
            i33 = iRotl30;
            i31 = iRotl29;
            i29 = iRotl32;
            c10 = c14;
            c11 = c15;
            c12 = c16;
            c13 = c17;
            i18 = 7;
            i35 = iRotl26;
            i34 = iRotl27;
            i21 = 9;
            i26 = 13;
        }
        char c18 = c10;
        char c19 = c11;
        char c20 = c12;
        char c21 = c13;
        iArr2[0] = iRotl8 + iArr[0];
        iArr2[1] = i36 + iArr[1];
        iArr2[2] = i35 + iArr[2];
        iArr2[c18] = i34 + iArr[c18];
        iArr2[c19] = i33 + iArr[c19];
        iArr2[c20] = iRotl7 + iArr[c20];
        iArr2[c21] = i32 + iArr[c21];
        iArr2[7] = i31 + iArr[7];
        iArr2[8] = i30 + iArr[8];
        iArr2[9] = i29 + iArr[9];
        iArr2[10] = iRotl6 + iArr[10];
        iArr2[11] = iRotl5 + iArr[11];
        iArr2[12] = iRotl4 + iArr[12];
        iArr2[13] = iRotl3 + iArr[13];
        iArr2[14] = iRotl2 + iArr[14];
        iArr2[15] = iRotl + iArr[15];
    }

    public final boolean a() {
        int i10 = this.f36823d + 1;
        this.f36823d = i10;
        if (i10 == 0) {
            int i11 = this.f36824e + 1;
            this.f36824e = i11;
            if (i11 == 0) {
                int i12 = this.f36825f + 1;
                this.f36825f = i12;
                if ((i12 & 32) != 0) {
                    return true;
                }
            }
        }
        return false;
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

    public final boolean b(int i10) {
        int i11 = this.f36823d + i10;
        this.f36823d = i11;
        if (i11 < i10 && i11 >= 0) {
            int i12 = this.f36824e + 1;
            this.f36824e = i12;
            if (i12 == 0) {
                int i13 = this.f36825f + 1;
                this.f36825f = i13;
                if ((i13 & 32) != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c() {
        this.f36823d = 0;
        this.f36824e = 0;
        this.f36825f = 0;
    }

    public void generateKeyStream(byte[] bArr) {
        salsaCore(this.rounds, this.engineState, this.f36826x);
        i.intToLittleEndian(this.f36826x, bArr, 0);
    }

    @Override // org.spongycastle.crypto.r, org.spongycastle.crypto.s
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

    @Override // org.spongycastle.crypto.r, org.spongycastle.crypto.q
    public long getPosition() {
        return (getCounter() * 64) + ((long) this.f36820a);
    }

    @Override // org.spongycastle.crypto.r, org.spongycastle.crypto.s
    public void init(boolean z10, h hVar) {
        if (!(hVar instanceof f0)) {
            throw new IllegalArgumentException(getAlgorithmName() + " Init parameters must include an IV");
        }
        f0 f0Var = (f0) hVar;
        byte[] iv = f0Var.getIV();
        if (iv == null || iv.length != getNonceSize()) {
            throw new IllegalArgumentException(getAlgorithmName() + " requires exactly " + getNonceSize() + " bytes of IV");
        }
        h parameters = f0Var.getParameters();
        if (parameters == null) {
            if (!this.f36822c) {
                throw new IllegalStateException(getAlgorithmName() + " KeyParameter can not be null for first initialisation");
            }
            setKey(null, iv);
        } else {
            if (!(parameters instanceof c0)) {
                throw new IllegalArgumentException(getAlgorithmName() + " Init parameters must contain a KeyParameter (or null for re-init)");
            }
            setKey(((c0) parameters).getKey(), iv);
        }
        reset();
        this.f36822c = true;
    }

    public void packTauOrSigma(int i10, int[] iArr, int i11) {
        int i12 = (i10 - 16) / 4;
        int[] iArr2 = f36819g;
        iArr[i11] = iArr2[i12];
        iArr[i11 + 1] = iArr2[i12 + 1];
        iArr[i11 + 2] = iArr2[i12 + 2];
        iArr[i11 + 3] = iArr2[i12 + 3];
    }

    @Override // org.spongycastle.crypto.r, org.spongycastle.crypto.s
    public int processBytes(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (!this.f36822c) {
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
            byte[] bArr3 = this.f36821b;
            int i14 = this.f36820a;
            bArr2[i13 + i12] = (byte) (bArr3[i14] ^ bArr[i13 + i10]);
            int i15 = (i14 + 1) & 63;
            this.f36820a = i15;
            if (i15 == 0) {
                advanceCounter();
                generateKeyStream(this.f36821b);
            }
        }
        return i11;
    }

    @Override // org.spongycastle.crypto.r, org.spongycastle.crypto.s
    public void reset() {
        this.f36820a = 0;
        c();
        resetCounter();
        generateKeyStream(this.f36821b);
    }

    public void resetCounter() {
        int[] iArr = this.engineState;
        iArr[9] = 0;
        iArr[8] = 0;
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

    @Override // org.spongycastle.crypto.r, org.spongycastle.crypto.s
    public byte returnByte(byte b10) {
        if (a()) {
            throw new MaxBytesExceededException("2^70 byte limit per IV; Change IV");
        }
        byte[] bArr = this.f36821b;
        int i10 = this.f36820a;
        byte b11 = (byte) (b10 ^ bArr[i10]);
        int i11 = (i10 + 1) & 63;
        this.f36820a = i11;
        if (i11 == 0) {
            advanceCounter();
            generateKeyStream(this.f36821b);
        }
        return b11;
    }

    @Override // org.spongycastle.crypto.r, org.spongycastle.crypto.q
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
            int[] iArr2 = f36819g;
            iArr[0] = iArr2[length];
            iArr[5] = iArr2[length + 1];
            iArr[10] = iArr2[length + 2];
            iArr[15] = iArr2[length + 3];
            i.littleEndianToInt(bArr, 0, iArr, 1, 4);
            i.littleEndianToInt(bArr, bArr.length - 16, this.engineState, 11, 4);
        }
        i.littleEndianToInt(bArr2, 0, this.engineState, 6, 2);
    }

    @Override // org.spongycastle.crypto.r, org.spongycastle.crypto.q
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
            int i10 = this.f36820a;
            int i11 = (((int) j11) + i10) & 63;
            this.f36820a = i11;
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
                if (this.f36820a == 0) {
                    retreatCounter();
                }
                this.f36820a = (this.f36820a - 1) & 63;
            }
        }
        generateKeyStream(this.f36821b);
        return j10;
    }

    public b(int i10) {
        this.f36820a = 0;
        this.engineState = new int[16];
        this.f36826x = new int[16];
        this.f36821b = new byte[64];
        this.f36822c = false;
        if (i10 <= 0 || (i10 & 1) != 0) {
            throw new IllegalArgumentException("'rounds' must be a positive, even number");
        }
        this.rounds = i10;
    }

    public void advanceCounter() {
        int[] iArr = this.engineState;
        int i10 = iArr[8] + 1;
        iArr[8] = i10;
        if (i10 == 0) {
            iArr[9] = iArr[9] + 1;
        }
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
}
