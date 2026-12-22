package b6;

import androidx.annotation.NonNull;
import f6.e;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public final int endVersion;
    public final int startVersion;

    public a(int i10, int i11) {
        this.startVersion = i10;
        this.endVersion = i11;
    }

    public abstract void migrate(@NonNull e eVar);
}
