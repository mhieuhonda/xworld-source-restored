package c0;

import Sudthrow.Sudint;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends c {
    public i(int i10) {
        super(i10);
    }

    @Override // c0.c
    public void Suddo() throws Sudint {
        if (!this.f16370Suddo) {
            throw new Sudint("Control frame cant have fin==false set");
        }
        if (this.Sudnew) {
            throw new Sudint("Control frame cant have rsv1==true set");
        }
        if (this.Sudtry) {
            throw new Sudint("Control frame cant have rsv2==true set");
        }
        if (this.Sudbyte) {
            throw new Sudint("Control frame cant have rsv3==true set");
        }
    }
}
