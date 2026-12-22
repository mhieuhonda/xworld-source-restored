package c0;

import Sudthrow.Sudfor;
import androidx.core.view.a1;

/* JADX INFO: loaded from: classes.dex */
public final class j extends k {
    public j() {
        super(2);
    }

    @Override // c0.k, c0.c
    public final void Suddo() throws Sudfor {
        if (!w0.b.Sudif(this.Sudfor)) {
            throw new Sudfor(a1.TYPE_CROSSHAIR, "Received text is no valid utf8 string!");
        }
    }
}
