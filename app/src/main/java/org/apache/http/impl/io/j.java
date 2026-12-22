package org.apache.http.impl.io;

/* JADX INFO: loaded from: classes7.dex */
public class j implements ef.f {
    public static final j INSTANCE = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.http.message.o f34889a;

    public j(org.apache.http.message.o oVar) {
        this.f34889a = oVar == null ? org.apache.http.message.i.INSTANCE : oVar;
    }

    @Override // ef.f
    public ef.e create(ef.i iVar) {
        return new i(iVar, this.f34889a);
    }

    public j() {
        this(null);
    }
}
