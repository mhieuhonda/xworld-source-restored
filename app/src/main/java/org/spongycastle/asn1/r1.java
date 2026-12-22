package org.spongycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes7.dex */
public class r1 extends u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36641c;

    public r1() {
        this.f36641c = -1;
    }

    private int h() {
        if (this.f36641c < 0) {
            Enumeration objects = getObjects();
            int iB = 0;
            while (objects.hasMoreElements()) {
                iB += ((f) objects.nextElement()).toASN1Primitive().d().b();
            }
            this.f36641c = iB;
        }
        return this.f36641c;
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        int iH = h();
        return a2.a(iH) + 1 + iH;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) throws IOException {
        q qVarB = qVar.b();
        int iH = h();
        qVar.write(49);
        qVar.h(iH);
        Enumeration objects = getObjects();
        while (objects.hasMoreElements()) {
            qVarB.writeObject((f) objects.nextElement());
        }
    }

    public r1(f fVar) {
        super(fVar);
        this.f36641c = -1;
    }

    public r1(g gVar) {
        super(gVar, false);
        this.f36641c = -1;
    }

    public r1(f[] fVarArr) {
        super(fVarArr, false);
        this.f36641c = -1;
    }
}
