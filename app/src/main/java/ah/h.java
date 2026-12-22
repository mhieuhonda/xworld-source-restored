package ah;

import java.security.spec.EncodedKeySpec;
import org.bouncycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public class h extends EncodedKeySpec {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f386b = {"ssh-rsa", "ssh-ed25519", "ssh-dss"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f387a;

    public h(byte[] bArr) {
        super(bArr);
        int i10 = 0;
        int i11 = (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) + 4;
        if (i11 >= bArr.length) {
            throw new IllegalArgumentException("invalid public key blob: type field longer than blob");
        }
        String strFromByteArray = Strings.fromByteArray(org.bouncycastle.util.a.copyOfRange(bArr, 4, i11));
        this.f387a = strFromByteArray;
        if (strFromByteArray.startsWith("ecdsa")) {
            return;
        }
        while (true) {
            String[] strArr = f386b;
            if (i10 >= strArr.length) {
                throw new IllegalArgumentException("unrecognised public key type " + this.f387a);
            }
            if (strArr[i10].equals(this.f387a)) {
                return;
            } else {
                i10++;
            }
        }
    }

    @Override // java.security.spec.EncodedKeySpec
    public String getFormat() {
        return "OpenSSH";
    }

    public String getType() {
        return this.f387a;
    }
}
