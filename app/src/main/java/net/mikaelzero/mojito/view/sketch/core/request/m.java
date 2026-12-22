package net.mikaelzero.mojito.view.sketch.core.request;

import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33689b;

    public m(int i10, int i11) {
        this.f33688a = i10;
        this.f33689b = i11;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f33688a == mVar.f33688a && this.f33689b == mVar.f33689b) {
                return true;
            }
        }
        return false;
    }

    public int getHeight() {
        return this.f33689b;
    }

    public int getWidth() {
        return this.f33688a;
    }

    @NonNull
    public String toString() {
        return String.format(Locale.US, "FixedSize(%dx%d)", Integer.valueOf(this.f33688a), Integer.valueOf(this.f33689b));
    }
}
