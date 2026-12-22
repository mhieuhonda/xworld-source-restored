package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public enum PasswordConverter implements e {
    ASCII { // from class: org.bouncycastle.crypto.PasswordConverter.1
        @Override // org.bouncycastle.crypto.PasswordConverter, org.bouncycastle.crypto.e
        public byte[] convert(char[] cArr) {
            return t.PKCS5PasswordToBytes(cArr);
        }

        @Override // org.bouncycastle.crypto.PasswordConverter, org.bouncycastle.crypto.e
        public String getType() {
            return org.apache.http.protocol.e.ASCII;
        }
    },
    UTF8 { // from class: org.bouncycastle.crypto.PasswordConverter.2
        @Override // org.bouncycastle.crypto.PasswordConverter, org.bouncycastle.crypto.e
        public byte[] convert(char[] cArr) {
            return t.PKCS5PasswordToUTF8Bytes(cArr);
        }

        @Override // org.bouncycastle.crypto.PasswordConverter, org.bouncycastle.crypto.e
        public String getType() {
            return "UTF8";
        }
    },
    PKCS12 { // from class: org.bouncycastle.crypto.PasswordConverter.3
        @Override // org.bouncycastle.crypto.PasswordConverter, org.bouncycastle.crypto.e
        public byte[] convert(char[] cArr) {
            return t.PKCS12PasswordToBytes(cArr);
        }

        @Override // org.bouncycastle.crypto.PasswordConverter, org.bouncycastle.crypto.e
        public String getType() {
            return "PKCS12";
        }
    };

    @Override // org.bouncycastle.crypto.e
    public abstract /* synthetic */ byte[] convert(char[] cArr);

    @Override // org.bouncycastle.crypto.e
    public abstract /* synthetic */ String getType();
}
