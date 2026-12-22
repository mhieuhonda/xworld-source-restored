package a3;

import androidx.camera.core.impl.w1;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w1.a f123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w1.c f124f;

    public a(int i10, int i11, List list, List list2, w1.a aVar, w1.c cVar) {
        this.f119a = i10;
        this.f120b = i11;
        if (list == null) {
            throw new NullPointerException("Null audioProfiles");
        }
        this.f121c = list;
        if (list2 == null) {
            throw new NullPointerException("Null videoProfiles");
        }
        this.f122d = list2;
        this.f123e = aVar;
        if (cVar == null) {
            throw new NullPointerException("Null defaultVideoProfile");
        }
        this.f124f = cVar;
    }

    public boolean equals(Object obj) {
        w1.a aVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f119a == hVar.getDefaultDurationSeconds() && this.f120b == hVar.getRecommendedFileFormat() && this.f121c.equals(hVar.getAudioProfiles()) && this.f122d.equals(hVar.getVideoProfiles()) && ((aVar = this.f123e) != null ? aVar.equals(hVar.getDefaultAudioProfile()) : hVar.getDefaultAudioProfile() == null) && this.f124f.equals(hVar.getDefaultVideoProfile())) {
                return true;
            }
        }
        return false;
    }

    @Override // a3.h, androidx.camera.core.impl.w1
    public List<w1.a> getAudioProfiles() {
        return this.f121c;
    }

    @Override // a3.h
    public w1.a getDefaultAudioProfile() {
        return this.f123e;
    }

    @Override // a3.h, androidx.camera.core.impl.w1
    public int getDefaultDurationSeconds() {
        return this.f119a;
    }

    @Override // a3.h
    public w1.c getDefaultVideoProfile() {
        return this.f124f;
    }

    @Override // a3.h, androidx.camera.core.impl.w1
    public int getRecommendedFileFormat() {
        return this.f120b;
    }

    @Override // a3.h, androidx.camera.core.impl.w1
    public List<w1.c> getVideoProfiles() {
        return this.f122d;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f119a ^ 1000003) * 1000003) ^ this.f120b) * 1000003) ^ this.f121c.hashCode()) * 1000003) ^ this.f122d.hashCode()) * 1000003;
        w1.a aVar = this.f123e;
        return ((iHashCode ^ (aVar == null ? 0 : aVar.hashCode())) * 1000003) ^ this.f124f.hashCode();
    }

    public String toString() {
        return "VideoValidatedEncoderProfilesProxy{defaultDurationSeconds=" + this.f119a + ", recommendedFileFormat=" + this.f120b + ", audioProfiles=" + this.f121c + ", videoProfiles=" + this.f122d + ", defaultAudioProfile=" + this.f123e + ", defaultVideoProfile=" + this.f124f + "}";
    }
}
