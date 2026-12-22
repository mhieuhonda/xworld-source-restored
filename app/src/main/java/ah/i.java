package ah;

import java.security.spec.EncodedKeySpec;

/* JADX INFO: loaded from: classes7.dex */
public class i extends EncodedKeySpec {
    public i(byte[] bArr) {
        super(bArr);
    }

    @Override // java.security.spec.EncodedKeySpec
    public String getFormat() {
        return "RAW";
    }
}
