package b0;

import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {
    public boolean Sudbyte;
    public boolean Sudcase;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final b f16068Suddo;
    public final l Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final f0 f16069Sudif;
    public final int Sudint;
    public final String Sudnew;
    public final v Sudtry;

    public v(b bVar, ImageView imageView, f0 f0Var, int i10, String str) {
        this.f16068Suddo = bVar;
        this.f16069Sudif = f0Var;
        this.Sudfor = imageView == null ? null : new l(this, imageView, bVar.Sudcase);
        this.Sudint = i10;
        this.Sudnew = str;
        this.Sudtry = this;
    }

    public abstract void Suddo();

    public final Object Sudif() {
        l lVar = this.Sudfor;
        if (lVar == null) {
            return null;
        }
        return lVar.get();
    }
}
