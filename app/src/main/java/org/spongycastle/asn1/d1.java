package org.spongycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes7.dex */
public class d1 extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36593a;

    public d1() {
        this.f36593a = -1;
    }

    @Override // org.spongycastle.asn1.r
    public int b() {
        int iF = f();
        return a2.a(iF) + 1 + iF;
    }

    @Override // org.spongycastle.asn1.r
    public void encode(q qVar) throws IOException {
        q qVarA = qVar.a();
        int iF = f();
        qVar.write(48);
        qVar.h(iF);
        Enumeration objects = getObjects();
        while (objects.hasMoreElements()) {
            qVarA.writeObject((f) objects.nextElement());
        }
    }

    public final int f() {
        if (this.f36593a < 0) {
            Enumeration objects = getObjects();
            int iB = 0;
            while (objects.hasMoreElements()) {
                iB += ((f) objects.nextElement()).toASN1Primitive().c().b();
            }
            this.f36593a = iB;
        }
        return this.f36593a;
    }

    public d1(f fVar) {
        super(fVar);
        this.f36593a = -1;
    }

    public d1(g gVar) {
        super(gVar);
        this.f36593a = -1;
    }

    public d1(f[] fVarArr) {
        super(fVarArr);
        this.f36593a = -1;
    }
}
