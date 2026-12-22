package fl;

import il.g0;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.SecureRandom;
import org.spongycastle.crypto.InvalidCipherTextException;
import org.spongycastle.crypto.h;

/* JADX INFO: loaded from: classes7.dex */
public class c implements org.spongycastle.crypto.a {
    public static final String NOT_STRICT_LENGTH_ENABLED_PROPERTY = "org.spongycastle.pkcs1.not_strict";
    public static final String STRICT_LENGTH_ENABLED_PROPERTY = "org.spongycastle.pkcs1.strict";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SecureRandom f24909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.spongycastle.crypto.a f24910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f24912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f24913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f24915g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f24916h;

    public class a implements PrivilegedAction {
        public a() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return System.getProperty(c.STRICT_LENGTH_ENABLED_PROPERTY);
        }
    }

    public class b implements PrivilegedAction {
        public b() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return System.getProperty(c.NOT_STRICT_LENGTH_ENABLED_PROPERTY);
        }
    }

    public c(org.spongycastle.crypto.a aVar) {
        this.f24914f = -1;
        this.f24915g = null;
        this.f24910b = aVar;
        this.f24913e = f();
    }

    public static int a(byte[] bArr, int i10) {
        int i11 = bArr[0] ^ 2;
        int i12 = i10 + 1;
        int length = bArr.length - i12;
        for (int i13 = 1; i13 < length; i13++) {
            byte b10 = bArr[i13];
            int i14 = b10 | (b10 >> 1);
            int i15 = i14 | (i14 >> 2);
            i11 |= ((i15 | (i15 >> 4)) & 1) - 1;
        }
        int i16 = bArr[bArr.length - i12] | i11;
        int i17 = i16 | (i16 >> 1);
        int i18 = i17 | (i17 >> 2);
        return ~(((i18 | (i18 >> 4)) & 1) - 1);
    }

    private byte[] b(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        if (this.f24914f != -1) {
            return c(bArr, i10, i11);
        }
        byte[] bArrProcessBlock = this.f24910b.processBlock(bArr, i10, i11);
        boolean z10 = this.f24913e & (bArrProcessBlock.length != this.f24910b.getOutputBlockSize());
        if (bArrProcessBlock.length < getOutputBlockSize()) {
            bArrProcessBlock = this.f24916h;
        }
        byte b10 = bArrProcessBlock[0];
        boolean z11 = !this.f24912d ? b10 == 1 : b10 == 2;
        int iE = e(b10, bArrProcessBlock) + 1;
        if (z11 || (iE < 10)) {
            org.spongycastle.util.a.fill(bArrProcessBlock, (byte) 0);
            throw new InvalidCipherTextException("block incorrect");
        }
        if (z10) {
            org.spongycastle.util.a.fill(bArrProcessBlock, (byte) 0);
            throw new InvalidCipherTextException("block incorrect size");
        }
        int length = bArrProcessBlock.length - iE;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArrProcessBlock, iE, bArr2, 0, length);
        return bArr2;
    }

    private byte[] d(byte[] bArr, int i10, int i11) {
        if (i11 > getInputBlockSize()) {
            throw new IllegalArgumentException("input data too large");
        }
        int inputBlockSize = this.f24910b.getInputBlockSize();
        byte[] bArr2 = new byte[inputBlockSize];
        if (this.f24912d) {
            bArr2[0] = 1;
            for (int i12 = 1; i12 != (inputBlockSize - i11) - 1; i12++) {
                bArr2[i12] = -1;
            }
        } else {
            this.f24909a.nextBytes(bArr2);
            bArr2[0] = 2;
            for (int i13 = 1; i13 != (inputBlockSize - i11) - 1; i13++) {
                while (bArr2[i13] == 0) {
                    bArr2[i13] = (byte) this.f24909a.nextInt();
                }
            }
        }
        int i14 = inputBlockSize - i11;
        bArr2[i14 - 1] = 0;
        System.arraycopy(bArr, i10, bArr2, i14, i11);
        return this.f24910b.processBlock(bArr2, 0, inputBlockSize);
    }

    public final byte[] c(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        if (!this.f24912d) {
            throw new InvalidCipherTextException("sorry, this method is only for decryption, not for signing");
        }
        byte[] bArrProcessBlock = this.f24910b.processBlock(bArr, i10, i11);
        byte[] bArr2 = this.f24915g;
        if (bArr2 == null) {
            bArr2 = new byte[this.f24914f];
            this.f24909a.nextBytes(bArr2);
        }
        if (this.f24913e & (bArrProcessBlock.length != this.f24910b.getOutputBlockSize())) {
            bArrProcessBlock = this.f24916h;
        }
        int iA = a(bArrProcessBlock, this.f24914f);
        byte[] bArr3 = new byte[this.f24914f];
        int i12 = 0;
        while (true) {
            int i13 = this.f24914f;
            if (i12 >= i13) {
                org.spongycastle.util.a.fill(bArrProcessBlock, (byte) 0);
                return bArr3;
            }
            bArr3[i12] = (byte) ((bArrProcessBlock[(bArrProcessBlock.length - i13) + i12] & (~iA)) | (bArr2[i12] & iA));
            i12++;
        }
    }

    public final int e(byte b10, byte[] bArr) {
        int i10 = -1;
        boolean z10 = false;
        for (int i11 = 1; i11 != bArr.length; i11++) {
            byte b11 = bArr[i11];
            if ((b11 == 0) & (i10 < 0)) {
                i10 = i11;
            }
            z10 |= (b11 != -1) & (b10 == 1) & (i10 < 0);
        }
        if (z10) {
            return -1;
        }
        return i10;
    }

    public final boolean f() {
        String str = (String) AccessController.doPrivileged(new a());
        return ((String) AccessController.doPrivileged(new b())) != null ? !r1.equals("true") : str == null || str.equals("true");
    }

    @Override // org.spongycastle.crypto.a
    public int getInputBlockSize() {
        int inputBlockSize = this.f24910b.getInputBlockSize();
        return this.f24911c ? inputBlockSize - 10 : inputBlockSize;
    }

    @Override // org.spongycastle.crypto.a
    public int getOutputBlockSize() {
        int outputBlockSize = this.f24910b.getOutputBlockSize();
        return this.f24911c ? outputBlockSize : outputBlockSize - 10;
    }

    public org.spongycastle.crypto.a getUnderlyingCipher() {
        return this.f24910b;
    }

    @Override // org.spongycastle.crypto.a
    public void init(boolean z10, h hVar) {
        il.a aVar;
        if (hVar instanceof g0) {
            g0 g0Var = (g0) hVar;
            this.f24909a = g0Var.getRandom();
            aVar = (il.a) g0Var.getParameters();
        } else {
            aVar = (il.a) hVar;
            if (!aVar.isPrivate() && z10) {
                this.f24909a = new SecureRandom();
            }
        }
        this.f24910b.init(z10, hVar);
        this.f24912d = aVar.isPrivate();
        this.f24911c = z10;
        this.f24916h = new byte[this.f24910b.getOutputBlockSize()];
        if (this.f24914f > 0 && this.f24915g == null && this.f24909a == null) {
            throw new IllegalArgumentException("encoder requires random");
        }
    }

    @Override // org.spongycastle.crypto.a
    public byte[] processBlock(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        return this.f24911c ? d(bArr, i10, i11) : b(bArr, i10, i11);
    }

    public c(org.spongycastle.crypto.a aVar, int i10) {
        this.f24914f = -1;
        this.f24915g = null;
        this.f24910b = aVar;
        this.f24913e = f();
        this.f24914f = i10;
    }

    public c(org.spongycastle.crypto.a aVar, byte[] bArr) {
        this.f24914f = -1;
        this.f24915g = null;
        this.f24910b = aVar;
        this.f24913e = f();
        this.f24915g = bArr;
        this.f24914f = bArr.length;
    }
}
