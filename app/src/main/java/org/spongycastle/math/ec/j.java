package org.spongycastle.math.ec;

/* JADX INFO: loaded from: classes7.dex */
public class j implements n {
    protected g offset = null;
    protected g[] preComp = null;
    protected int width = -1;

    public g getOffset() {
        return this.offset;
    }

    public g[] getPreComp() {
        return this.preComp;
    }

    public int getWidth() {
        return this.width;
    }

    public void setOffset(g gVar) {
        this.offset = gVar;
    }

    public void setPreComp(g[] gVarArr) {
        this.preComp = gVarArr;
    }

    public void setWidth(int i10) {
        this.width = i10;
    }
}
