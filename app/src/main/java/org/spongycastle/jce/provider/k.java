package org.spongycastle.jce.provider;

import bl.w;

/* JADX INFO: loaded from: classes7.dex */
public class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f36954b = new k(33023);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36955a;

    public k(w wVar) {
        this.f36955a = wVar.intValue();
    }

    public void a(k kVar) {
        this.f36955a = kVar.b() | this.f36955a;
    }

    public int b() {
        return this.f36955a;
    }

    public boolean c(k kVar) {
        return ((kVar.b() ^ this.f36955a) | this.f36955a) != 0;
    }

    public k d(k kVar) {
        k kVar2 = new k();
        kVar2.a(new k(kVar.b() & this.f36955a));
        return kVar2;
    }

    public boolean e() {
        return this.f36955a == f36954b.f36955a;
    }

    public k(int i10) {
        this.f36955a = i10;
    }

    public k() {
        this(0);
    }
}
