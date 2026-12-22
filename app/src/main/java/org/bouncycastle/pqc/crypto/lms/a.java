package org.bouncycastle.pqc.crypto.lms;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteArrayOutputStream f35924a = new ByteArrayOutputStream();

    public static a compose() {
        return new a();
    }

    public a bool(boolean z10) {
        this.f35924a.write(z10 ? 1 : 0);
        return this;
    }

    public byte[] build() {
        return this.f35924a.toByteArray();
    }

    public a bytes(org.bouncycastle.util.e eVar) {
        try {
            this.f35924a.write(eVar.getEncoded());
            return this;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public a pad(int i10, int i11) {
        while (i11 >= 0) {
            try {
                this.f35924a.write(i10);
                i11--;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage(), e10);
            }
        }
        return this;
    }

    public a padUntil(int i10, int i11) {
        while (this.f35924a.size() < i11) {
            this.f35924a.write(i10);
        }
        return this;
    }

    public a u16str(int i10) {
        int i11 = i10 & 65535;
        this.f35924a.write((byte) (i11 >>> 8));
        this.f35924a.write((byte) i11);
        return this;
    }

    public a u32str(int i10) {
        this.f35924a.write((byte) (i10 >>> 24));
        this.f35924a.write((byte) (i10 >>> 16));
        this.f35924a.write((byte) (i10 >>> 8));
        this.f35924a.write((byte) i10);
        return this;
    }

    public a u64str(long j10) {
        u32str((int) (j10 >>> 32));
        u32str((int) j10);
        return this;
    }

    public a bytes(byte[] bArr) {
        try {
            this.f35924a.write(bArr);
            return this;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public a bytes(byte[] bArr, int i10, int i11) {
        try {
            this.f35924a.write(bArr, i10, i11);
            return this;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public a bytes(org.bouncycastle.util.e[] eVarArr) {
        try {
            for (org.bouncycastle.util.e eVar : eVarArr) {
                this.f35924a.write(eVar.getEncoded());
            }
            return this;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public a bytes(byte[][] bArr) {
        try {
            for (byte[] bArr2 : bArr) {
                this.f35924a.write(bArr2);
            }
            return this;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public a bytes(byte[][] bArr, int i10, int i11) {
        while (i10 != i11) {
            try {
                this.f35924a.write(bArr[i10]);
                i10++;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage(), e10);
            }
        }
        return this;
    }
}
