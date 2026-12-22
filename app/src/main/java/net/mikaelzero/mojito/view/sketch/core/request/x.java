package net.mikaelzero.mojito.view.sketch.core.request;

import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public class x implements nd.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33721b;

    public x(int i10, int i11) {
        this.f33720a = i10;
        this.f33721b = i11;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof x) {
            x xVar = (x) obj;
            if (this.f33720a == xVar.f33720a && this.f33721b == xVar.f33721b) {
                return true;
            }
        }
        return false;
    }

    public int getHeight() {
        return this.f33721b;
    }

    @Override // nd.d
    public String getKey() {
        return toString();
    }

    public int getWidth() {
        return this.f33720a;
    }

    @NonNull
    public String toString() {
        return String.format(Locale.US, "MaxSize(%dx%d)", Integer.valueOf(this.f33720a), Integer.valueOf(this.f33721b));
    }
}
