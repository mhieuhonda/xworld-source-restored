package b0;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class s implements e {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final i f16061Suddo;

    public s(Context context) {
        this.f16061Suddo = new i(u0.Suddo(context));
    }

    public final Bitmap Suddo(String str) {
        p pVar = (p) this.f16061Suddo.get(str);
        if (pVar != null) {
            return pVar.f16054Suddo;
        }
        return null;
    }

    public final int Sudif() {
        return this.f16061Suddo.size();
    }

    public final void Suddo(String str, Bitmap bitmap) {
        if (str != null && bitmap != null) {
            int iSuddo = u0.Suddo(bitmap);
            if (iSuddo > this.f16061Suddo.maxSize()) {
                this.f16061Suddo.remove(str);
                return;
            } else {
                this.f16061Suddo.put(str, new p(bitmap, iSuddo));
                return;
            }
        }
        throw new NullPointerException("key == null || bitmap == null");
    }

    public final int Suddo() {
        return this.f16061Suddo.maxSize();
    }
}
