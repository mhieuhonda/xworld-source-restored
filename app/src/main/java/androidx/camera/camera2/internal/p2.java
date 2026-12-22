package androidx.camera.camera2.internal;

import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.os.Build;
import androidx.camera.camera2.internal.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.internal.compat.quirk.InvalidVideoProfilesQuirk;
import androidx.camera.core.impl.w1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class p2 implements androidx.camera.core.impl.u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f2155d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.camera.core.impl.g3 f2156e;

    public static class a {
        public static EncoderProfiles a(String str, int i10) {
            return CamcorderProfile.getAll(str, i10);
        }
    }

    public p2(String str, androidx.camera.core.impl.g3 g3Var) {
        boolean z10;
        int i10;
        this.f2153b = str;
        try {
            i10 = Integer.parseInt(str);
            z10 = true;
        } catch (NumberFormatException unused) {
            androidx.camera.core.e2.w("Camera2EncoderProfilesProvider", "Camera id is not an integer: " + str + ", unable to create Camera2EncoderProfilesProvider");
            z10 = false;
            i10 = -1;
        }
        this.f2152a = z10;
        this.f2154c = i10;
        this.f2156e = g3Var;
    }

    public final androidx.camera.core.impl.w1 a(int i10) {
        CamcorderProfile camcorderProfile;
        try {
            camcorderProfile = CamcorderProfile.get(this.f2154c, i10);
        } catch (RuntimeException e10) {
            androidx.camera.core.e2.w("Camera2EncoderProfilesProvider", "Unable to get CamcorderProfile by quality: " + i10, e10);
            camcorderProfile = null;
        }
        if (camcorderProfile != null) {
            return m2.a.from(camcorderProfile);
        }
        return null;
    }

    public final androidx.camera.core.impl.w1 b() {
        Iterator<Integer> it = androidx.camera.core.impl.u1.QUALITY_HIGH_TO_LOW.iterator();
        while (it.hasNext()) {
            androidx.camera.core.impl.w1 all = getAll(it.next().intValue());
            if (all != null) {
                return all;
            }
        }
        return null;
    }

    public final androidx.camera.core.impl.w1 c() {
        for (int size = androidx.camera.core.impl.u1.QUALITY_HIGH_TO_LOW.size() - 1; size >= 0; size--) {
            androidx.camera.core.impl.w1 all = getAll(size);
            if (all != null) {
                return all;
            }
        }
        return null;
    }

    public final androidx.camera.core.impl.w1 d(int i10) {
        if (Build.VERSION.SDK_INT >= 31) {
            EncoderProfiles encoderProfilesA = a.a(this.f2153b, i10);
            if (encoderProfilesA == null) {
                return null;
            }
            if (b2.f.get(InvalidVideoProfilesQuirk.class) != null) {
                androidx.camera.core.e2.d("Camera2EncoderProfilesProvider", "EncoderProfiles contains invalid video profiles, use CamcorderProfile to create EncoderProfilesProxy.");
            } else {
                try {
                    return m2.a.from(encoderProfilesA);
                } catch (NullPointerException e10) {
                    androidx.camera.core.e2.w("Camera2EncoderProfilesProvider", "Failed to create EncoderProfilesProxy, EncoderProfiles might  contain invalid video profiles. Use CamcorderProfile instead.", e10);
                }
            }
        }
        return a(i10);
    }

    public final boolean e(androidx.camera.core.impl.w1 w1Var) {
        CamcorderProfileResolutionQuirk camcorderProfileResolutionQuirk = (CamcorderProfileResolutionQuirk) this.f2156e.get(CamcorderProfileResolutionQuirk.class);
        if (camcorderProfileResolutionQuirk == null) {
            return true;
        }
        List<w1.c> videoProfiles = w1Var.getVideoProfiles();
        if (videoProfiles.isEmpty()) {
            return true;
        }
        return camcorderProfileResolutionQuirk.getSupportedResolutions().contains(videoProfiles.get(0).getResolution());
    }

    @Override // androidx.camera.core.impl.u1
    public androidx.camera.core.impl.w1 getAll(int i10) {
        androidx.camera.core.impl.w1 w1VarC = null;
        if (!this.f2152a || !CamcorderProfile.hasProfile(this.f2154c, i10)) {
            return null;
        }
        if (this.f2155d.containsKey(Integer.valueOf(i10))) {
            return (androidx.camera.core.impl.w1) this.f2155d.get(Integer.valueOf(i10));
        }
        androidx.camera.core.impl.w1 w1VarD = d(i10);
        if (w1VarD == null || e(w1VarD)) {
            w1VarC = w1VarD;
        } else if (i10 == 1) {
            w1VarC = b();
        } else if (i10 == 0) {
            w1VarC = c();
        }
        this.f2155d.put(Integer.valueOf(i10), w1VarC);
        return w1VarC;
    }

    @Override // androidx.camera.core.impl.u1
    public boolean hasProfile(int i10) {
        return this.f2152a && getAll(i10) != null;
    }
}
