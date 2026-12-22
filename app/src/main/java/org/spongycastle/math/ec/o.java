package org.spongycastle.math.ec;

/* JADX INFO: loaded from: classes7.dex */
public class o implements h {
    protected final e scale;

    public o(e eVar) {
        this.scale = eVar;
    }

    @Override // org.spongycastle.math.ec.h
    public g map(g gVar) {
        return gVar.scaleX(this.scale);
    }
}
