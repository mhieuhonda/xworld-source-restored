package org.spongycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class m0 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f36619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f36620b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InputStream f36621c;

    public m0(w wVar) {
        this.f36619a = wVar;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        p pVar;
        int i12 = 0;
        if (this.f36621c == null) {
            if (!this.f36620b || (pVar = (p) this.f36619a.readObject()) == null) {
                return -1;
            }
            this.f36620b = false;
            this.f36621c = pVar.getOctetStream();
        }
        while (true) {
            int i13 = this.f36621c.read(bArr, i10 + i12, i11 - i12);
            if (i13 >= 0) {
                i12 += i13;
                if (i12 == i11) {
                    return i12;
                }
            } else {
                p pVar2 = (p) this.f36619a.readObject();
                if (pVar2 == null) {
                    this.f36621c = null;
                    if (i12 < 1) {
                        return -1;
                    }
                    return i12;
                }
                this.f36621c = pVar2.getOctetStream();
            }
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        p pVar;
        if (this.f36621c == null) {
            if (!this.f36620b || (pVar = (p) this.f36619a.readObject()) == null) {
                return -1;
            }
            this.f36620b = false;
            this.f36621c = pVar.getOctetStream();
        }
        while (true) {
            int i10 = this.f36621c.read();
            if (i10 >= 0) {
                return i10;
            }
            p pVar2 = (p) this.f36619a.readObject();
            if (pVar2 == null) {
                this.f36621c = null;
                return -1;
            }
            this.f36621c = pVar2.getOctetStream();
        }
    }
}
