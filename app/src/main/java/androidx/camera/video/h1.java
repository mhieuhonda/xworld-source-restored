package androidx.camera.video;

import android.util.Size;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface h1 {
    public static final h1 EMPTY = new a();

    public class a implements h1 {
        @Override // androidx.camera.video.h1
        public /* bridge */ /* synthetic */ a3.h findNearestHigherSupportedEncoderProfilesFor(Size size, androidx.camera.core.p0 p0Var) {
            return g1.a(this, size, p0Var);
        }

        @Override // androidx.camera.video.h1
        public /* bridge */ /* synthetic */ w findNearestHigherSupportedQualityFor(Size size, androidx.camera.core.p0 p0Var) {
            return g1.b(this, size, p0Var);
        }

        @Override // androidx.camera.video.h1
        public /* bridge */ /* synthetic */ a3.h getProfiles(w wVar, androidx.camera.core.p0 p0Var) {
            return g1.c(this, wVar, p0Var);
        }

        @Override // androidx.camera.video.h1
        public Set<androidx.camera.core.p0> getSupportedDynamicRanges() {
            return new HashSet();
        }

        @Override // androidx.camera.video.h1
        public List<w> getSupportedQualities(androidx.camera.core.p0 p0Var) {
            return new ArrayList();
        }

        @Override // androidx.camera.video.h1
        public boolean isQualitySupported(w wVar, androidx.camera.core.p0 p0Var) {
            return false;
        }

        @Override // androidx.camera.video.h1
        public /* bridge */ /* synthetic */ boolean isStabilizationSupported() {
            return g1.d(this);
        }
    }

    a3.h findNearestHigherSupportedEncoderProfilesFor(Size size, androidx.camera.core.p0 p0Var);

    w findNearestHigherSupportedQualityFor(Size size, androidx.camera.core.p0 p0Var);

    a3.h getProfiles(w wVar, androidx.camera.core.p0 p0Var);

    Set<androidx.camera.core.p0> getSupportedDynamicRanges();

    List<w> getSupportedQualities(androidx.camera.core.p0 p0Var);

    boolean isQualitySupported(w wVar, androidx.camera.core.p0 p0Var);

    boolean isStabilizationSupported();
}
