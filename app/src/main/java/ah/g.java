package ah;

import java.security.spec.EncodedKeySpec;

/* JADX INFO: loaded from: classes7.dex */
public class g extends EncodedKeySpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f385a;

    public g(byte[] bArr) {
        String str;
        super(bArr);
        byte b10 = bArr[0];
        if (b10 == 48) {
            str = "ASN.1";
        } else {
            if (b10 != 111) {
                throw new IllegalArgumentException("unknown byte encoding");
            }
            str = "OpenSSH";
        }
        this.f385a = str;
    }

    @Override // java.security.spec.EncodedKeySpec
    public String getFormat() {
        return this.f385a;
    }
}
