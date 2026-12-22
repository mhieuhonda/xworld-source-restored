package org.spongycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes7.dex */
public class q1 extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36639a;

    public q1() {
        this.f36639a = -1;
    }

    private int f() {
        if (this.f36639a < 0) {
            Enumeration objects = getObjects();
            int iB = 0;
            while (objects.hasMoreElements()) {
                iB += ((f) objects.nextElement()).toASN1Primitive().d().b();
            }
            this.f36639a = iB;
        }
        return this.f36639a;
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        int iF = f();
        return a2.a(iF) + 1 + iF;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) throws IOException {
        q qVarB = qVar.b();
        int iF = f();
        qVar.write(48);
        qVar.h(iF);
        Enumeration objects = getObjects();
        while (objects.hasMoreElements()) {
            qVarB.writeObject((f) objects.nextElement());
        }
    }

    public q1(f fVar) {
        super(fVar);
        this.f36639a = -1;
    }

    public q1(g gVar) {
        super(gVar);
        this.f36639a = -1;
    }

    public q1(f[] fVarArr) {
        super(fVarArr);
        this.f36639a = -1;
    }
}
