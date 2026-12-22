package org.spongycastle.asn1;

/* JADX INFO: loaded from: classes7.dex */
public abstract class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f36646a = new d1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f36647b = new f1();

    public static s a(g gVar) {
        return gVar.size() < 1 ? f36646a : new q1(gVar);
    }

    public static u b(g gVar) {
        return gVar.size() < 1 ? f36647b : new r1(gVar);
    }
}
