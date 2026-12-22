package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public enum PasswordConverter implements g {
    ASCII { // from class: org.spongycastle.crypto.PasswordConverter.1
        @Override // org.spongycastle.crypto.PasswordConverter, org.spongycastle.crypto.g
        public byte[] convert(char[] cArr) {
            return p.PKCS5PasswordToBytes(cArr);
        }

        @Override // org.spongycastle.crypto.PasswordConverter, org.spongycastle.crypto.g
        public String getType() {
            return org.apache.http.protocol.e.ASCII;
        }
    },
    UTF8 { // from class: org.spongycastle.crypto.PasswordConverter.2
        @Override // org.spongycastle.crypto.PasswordConverter, org.spongycastle.crypto.g
        public byte[] convert(char[] cArr) {
            return p.PKCS5PasswordToUTF8Bytes(cArr);
        }

        @Override // org.spongycastle.crypto.PasswordConverter, org.spongycastle.crypto.g
        public String getType() {
            return "UTF8";
        }
    },
    PKCS12 { // from class: org.spongycastle.crypto.PasswordConverter.3
        @Override // org.spongycastle.crypto.PasswordConverter, org.spongycastle.crypto.g
        public byte[] convert(char[] cArr) {
            return p.PKCS12PasswordToBytes(cArr);
        }

        @Override // org.spongycastle.crypto.PasswordConverter, org.spongycastle.crypto.g
        public String getType() {
            return "PKCS12";
        }
    };

    @Override // org.spongycastle.crypto.g
    public abstract /* synthetic */ byte[] convert(char[] cArr);

    @Override // org.spongycastle.crypto.g
    public abstract /* synthetic */ String getType();
}
