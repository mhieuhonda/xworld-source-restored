package androidx.camera.video;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class g extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f3596a;

    public g(Uri uri) {
        if (uri == null) {
            throw new NullPointerException("Null outputUri");
        }
        this.f3596a = uri;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            return this.f3596a.equals(((u) obj).getOutputUri());
        }
        return false;
    }

    @Override // androidx.camera.video.u
    public Uri getOutputUri() {
        return this.f3596a;
    }

    public int hashCode() {
        return this.f3596a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "OutputResults{outputUri=" + this.f3596a + "}";
    }
}
