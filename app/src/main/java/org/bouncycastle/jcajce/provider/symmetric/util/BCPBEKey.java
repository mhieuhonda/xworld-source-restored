package org.bouncycastle.jcajce.provider.symmetric.util;

import eg.l0;
import eg.p0;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.PBEKeySpec;
import javax.security.auth.Destroyable;
import org.bouncycastle.asn1.u;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.t;

/* JADX INFO: loaded from: classes7.dex */
public class BCPBEKey implements PBEKey, Destroyable {
    String algorithm;
    int digest;
    private final AtomicBoolean hasBeenDestroyed;
    private final int iterationCount;
    int ivSize;
    int keySize;
    u oid;
    private final f param;
    private final char[] password;
    private final byte[] salt;
    boolean tryWrong;
    int type;

    public BCPBEKey(String str, u uVar, int i10, int i11, int i12, int i13, PBEKeySpec pBEKeySpec, f fVar) {
        this.hasBeenDestroyed = new AtomicBoolean(false);
        this.tryWrong = false;
        this.algorithm = str;
        this.oid = uVar;
        this.type = i10;
        this.digest = i11;
        this.keySize = i12;
        this.ivSize = i13;
        this.password = pBEKeySpec.getPassword();
        this.iterationCount = pBEKeySpec.getIterationCount();
        this.salt = pBEKeySpec.getSalt();
        this.param = fVar;
    }

    public static void checkDestroyed(Destroyable destroyable) {
        if (destroyable.isDestroyed()) {
            throw new IllegalStateException("key has been destroyed");
        }
    }

    @Override // javax.security.auth.Destroyable
    public void destroy() {
        if (this.hasBeenDestroyed.getAndSet(true)) {
            return;
        }
        char[] cArr = this.password;
        if (cArr != null) {
            org.bouncycastle.util.a.fill(cArr, (char) 0);
        }
        byte[] bArr = this.salt;
        if (bArr != null) {
            org.bouncycastle.util.a.fill(bArr, (byte) 0);
        }
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        String str = this.algorithm;
        checkDestroyed(this);
        return str;
    }

    public int getDigest() {
        int i10 = this.digest;
        checkDestroyed(this);
        return i10;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        byte[] bArrPKCS12PasswordToBytes;
        f parameters = this.param;
        if (parameters != null) {
            if (parameters instanceof p0) {
                parameters = ((p0) parameters).getParameters();
            }
            bArrPKCS12PasswordToBytes = ((l0) parameters).getKey();
        } else {
            int i10 = this.type;
            bArrPKCS12PasswordToBytes = i10 == 2 ? t.PKCS12PasswordToBytes(this.password) : i10 == 5 ? t.PKCS5PasswordToUTF8Bytes(this.password) : t.PKCS5PasswordToBytes(this.password);
        }
        checkDestroyed(this);
        return bArrPKCS12PasswordToBytes;
    }

    @Override // java.security.Key
    public String getFormat() {
        checkDestroyed(this);
        return "RAW";
    }

    @Override // javax.crypto.interfaces.PBEKey
    public int getIterationCount() {
        int i10 = this.iterationCount;
        checkDestroyed(this);
        return i10;
    }

    public int getIvSize() {
        int i10 = this.ivSize;
        checkDestroyed(this);
        return i10;
    }

    public int getKeySize() {
        int i10 = this.keySize;
        checkDestroyed(this);
        return i10;
    }

    public u getOID() {
        u uVar = this.oid;
        checkDestroyed(this);
        return uVar;
    }

    public f getParam() {
        f fVar = this.param;
        checkDestroyed(this);
        return fVar;
    }

    @Override // javax.crypto.interfaces.PBEKey
    public char[] getPassword() {
        char[] cArrClone = org.bouncycastle.util.a.clone(this.password);
        checkDestroyed(this);
        if (cArrClone != null) {
            return cArrClone;
        }
        throw new IllegalStateException("no password available");
    }

    @Override // javax.crypto.interfaces.PBEKey
    public byte[] getSalt() {
        byte[] bArrClone = org.bouncycastle.util.a.clone(this.salt);
        checkDestroyed(this);
        return bArrClone;
    }

    public int getType() {
        int i10 = this.type;
        checkDestroyed(this);
        return i10;
    }

    @Override // javax.security.auth.Destroyable
    public boolean isDestroyed() {
        return this.hasBeenDestroyed.get();
    }

    public void setTryWrongPKCS12Zero(boolean z10) {
        this.tryWrong = z10;
    }

    public boolean shouldTryWrongPKCS12() {
        return this.tryWrong;
    }

    public BCPBEKey(String str, f fVar) {
        this.hasBeenDestroyed = new AtomicBoolean(false);
        this.tryWrong = false;
        this.algorithm = str;
        this.param = fVar;
        this.password = null;
        this.iterationCount = -1;
        this.salt = null;
    }
}
