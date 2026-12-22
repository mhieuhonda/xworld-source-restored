package b0;

import android.graphics.Bitmap;
import okio.Source;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final int f16045Suddo;
    public final Source Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final Bitmap f16046Sudif;
    public final int Sudint;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(Source source, int i10) {
        this(null, source, i10, 0);
        StringBuilder sb2 = u0.f16066Suddo;
        if (source == null) {
            throw new NullPointerException("source == null");
        }
    }

    public j(Bitmap bitmap, Source source, int i10, int i11) {
        if ((bitmap != null) != (source != null)) {
            this.f16046Sudif = bitmap;
            this.Sudfor = source;
            StringBuilder sb2 = u0.f16066Suddo;
            if (i10 != 0) {
                this.f16045Suddo = i10;
                this.Sudint = i11;
                return;
            }
            throw new NullPointerException("loadedFrom == null");
        }
        throw new AssertionError();
    }
}
