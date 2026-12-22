package androidx.camera.core.impl;

import androidx.camera.core.impl.w1;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k extends w1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f2755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f2756d;

    public k(int i10, int i11, List list, List list2) {
        this.f2753a = i10;
        this.f2754b = i11;
        if (list == null) {
            throw new NullPointerException("Null audioProfiles");
        }
        this.f2755c = list;
        if (list2 == null) {
            throw new NullPointerException("Null videoProfiles");
        }
        this.f2756d = list2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w1.b) {
            w1.b bVar = (w1.b) obj;
            if (this.f2753a == bVar.getDefaultDurationSeconds() && this.f2754b == bVar.getRecommendedFileFormat() && this.f2755c.equals(bVar.getAudioProfiles()) && this.f2756d.equals(bVar.getVideoProfiles())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.w1.b, androidx.camera.core.impl.w1
    public List<w1.a> getAudioProfiles() {
        return this.f2755c;
    }

    @Override // androidx.camera.core.impl.w1.b, androidx.camera.core.impl.w1
    public int getDefaultDurationSeconds() {
        return this.f2753a;
    }

    @Override // androidx.camera.core.impl.w1.b, androidx.camera.core.impl.w1
    public int getRecommendedFileFormat() {
        return this.f2754b;
    }

    @Override // androidx.camera.core.impl.w1.b, androidx.camera.core.impl.w1
    public List<w1.c> getVideoProfiles() {
        return this.f2756d;
    }

    public int hashCode() {
        return ((((((this.f2753a ^ 1000003) * 1000003) ^ this.f2754b) * 1000003) ^ this.f2755c.hashCode()) * 1000003) ^ this.f2756d.hashCode();
    }

    public String toString() {
        return "ImmutableEncoderProfilesProxy{defaultDurationSeconds=" + this.f2753a + ", recommendedFileFormat=" + this.f2754b + ", audioProfiles=" + this.f2755c + ", videoProfiles=" + this.f2756d + "}";
    }
}
