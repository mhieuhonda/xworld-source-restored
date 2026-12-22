package androidx.media;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class q implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f14395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14397c;

    public q(String str, int i10, int i11) {
        this.f14395a = str;
        this.f14396b = i10;
        this.f14397c = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return TextUtils.equals(this.f14395a, qVar.f14395a) && this.f14396b == qVar.f14396b && this.f14397c == qVar.f14397c;
    }

    @Override // androidx.media.j
    public String getPackageName() {
        return this.f14395a;
    }

    @Override // androidx.media.j
    public int getPid() {
        return this.f14396b;
    }

    @Override // androidx.media.j
    public int getUid() {
        return this.f14397c;
    }

    public int hashCode() {
        return androidx.core.util.d.hash(this.f14395a, Integer.valueOf(this.f14396b), Integer.valueOf(this.f14397c));
    }
}
