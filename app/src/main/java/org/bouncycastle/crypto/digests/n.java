package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.CryptoServicePurpose;
import org.bouncycastle.crypto.o;

/* JADX INFO: loaded from: classes7.dex */
public abstract class n {

    public static class a implements org.bouncycastle.crypto.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f35241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f35242b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final CryptoServicePurpose f35243c;

        public a(int i10, String str, CryptoServicePurpose cryptoServicePurpose) {
            this.f35241a = i10;
            this.f35242b = str;
            this.f35243c = cryptoServicePurpose;
        }

        @Override // org.bouncycastle.crypto.g
        public int bitsOfSecurity() {
            return this.f35241a;
        }

        @Override // org.bouncycastle.crypto.g
        public Object getParams() {
            return null;
        }

        @Override // org.bouncycastle.crypto.g
        public CryptoServicePurpose getPurpose() {
            return this.f35243c;
        }

        @Override // org.bouncycastle.crypto.g
        public String getServiceName() {
            return this.f35242b;
        }
    }

    public static class b implements org.bouncycastle.crypto.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f35244a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f35245b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f35246c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final CryptoServicePurpose f35247d;

        public b(int i10, int i11, String str, CryptoServicePurpose cryptoServicePurpose) {
            this.f35244a = i10;
            this.f35245b = i11;
            this.f35246c = str;
            this.f35247d = cryptoServicePurpose;
        }

        @Override // org.bouncycastle.crypto.g
        public int bitsOfSecurity() {
            return this.f35247d == CryptoServicePurpose.PRF ? this.f35245b : this.f35244a;
        }

        @Override // org.bouncycastle.crypto.g
        public Object getParams() {
            return null;
        }

        @Override // org.bouncycastle.crypto.g
        public CryptoServicePurpose getPurpose() {
            return this.f35247d;
        }

        @Override // org.bouncycastle.crypto.g
        public String getServiceName() {
            return this.f35246c;
        }
    }

    public static org.bouncycastle.crypto.g a(o oVar, int i10, CryptoServicePurpose cryptoServicePurpose) {
        return new b(oVar.getDigestSize() * 4, i10, oVar.getAlgorithmName(), cryptoServicePurpose);
    }

    public static org.bouncycastle.crypto.g b(o oVar, CryptoServicePurpose cryptoServicePurpose) {
        return new a(oVar.getDigestSize() * 4, oVar.getAlgorithmName(), cryptoServicePurpose);
    }
}
