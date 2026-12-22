package org.spongycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes7.dex */
public class f1 extends u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36599c;

    public f1() {
        this.f36599c = -1;
    }

    private int h() {
        if (this.f36599c < 0) {
            Enumeration objects = getObjects();
            int iB = 0;
            while (objects.hasMoreElements()) {
                iB += ((f) objects.nextElement()).toASN1Primitive().c().b();
            }
            this.f36599c = iB;
        }
        return this.f36599c;
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        int iH = h();
        return a2.a(iH) + 1 + iH;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) throws IOException {
        q qVarA = qVar.a();
        int iH = h();
        qVar.write(49);
        qVar.h(iH);
        Enumeration objects = getObjects();
        while (objects.hasMoreElements()) {
            qVarA.writeObject((f) objects.nextElement());
        }
    }

    public f1(f fVar) {
        super(fVar);
        this.f36599c = -1;
    }

    public f1(g gVar) {
        super(gVar, true);
        this.f36599c = -1;
    }

    public f1(f[] fVarArr) {
        super(fVarArr, true);
        this.f36599c = -1;
    }

    public f1(g gVar, boolean z10) {
        super(gVar, z10);
        this.f36599c = -1;
    }
}
