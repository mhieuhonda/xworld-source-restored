package org.bouncycastle.math.ec;

/* JADX INFO: loaded from: classes7.dex */
public class w implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f35802a = 4;
    protected int confWidth = -1;
    protected i[] preComp = null;
    protected i[] preCompNeg = null;
    protected i twice = null;
    protected int width = -1;

    public int a() {
        int i10 = this.f35802a;
        if (i10 <= 0) {
            return i10;
        }
        int i11 = i10 - 1;
        this.f35802a = i11;
        return i11;
    }

    public int b() {
        return this.f35802a;
    }

    public void c(int i10) {
        this.f35802a = i10;
    }

    public int getConfWidth() {
        return this.confWidth;
    }

    public i[] getPreComp() {
        return this.preComp;
    }

    public i[] getPreCompNeg() {
        return this.preCompNeg;
    }

    public i getTwice() {
        return this.twice;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isPromoted() {
        return this.f35802a <= 0;
    }

    public void setConfWidth(int i10) {
        this.confWidth = i10;
    }

    public void setPreComp(i[] iVarArr) {
        this.preComp = iVarArr;
    }

    public void setPreCompNeg(i[] iVarArr) {
        this.preCompNeg = iVarArr;
    }

    public void setTwice(i iVar) {
        this.twice = iVar;
    }

    public void setWidth(int i10) {
        this.width = i10;
    }
}
