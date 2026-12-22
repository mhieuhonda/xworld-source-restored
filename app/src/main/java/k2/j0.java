package k2;

import android.util.Size;

/* JADX INFO: loaded from: classes.dex */
public abstract class j0 {
    public static j0 create(Size size, int i10) {
        return new e(size, i10);
    }

    public abstract int getInputFormat();

    public abstract Size getResolution();
}
