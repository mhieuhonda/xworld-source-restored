package g2;

import androidx.camera.core.featuregroup.impl.feature.FeatureTypeInternal;
import androidx.camera.core.featuregroup.impl.feature.VideoStabilizationFeature;
import androidx.camera.core.impl.j0;
import androidx.camera.core.p0;
import androidx.camera.core.y2;
import i2.c;
import kotlin.NoWhenBranchMatchedException;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    @NotNull
    public static final a Companion = new a(null);
    public static final int FEATURE_TYPE_DYNAMIC_RANGE = 0;
    public static final int FEATURE_TYPE_FPS_RANGE = 1;
    public static final int FEATURE_TYPE_IMAGE_FORMAT = 3;
    public static final int FEATURE_TYPE_VIDEO_STABILIZATION = 2;

    @NotNull
    public static final b FPS_60;

    @NotNull
    public static final b HDR_HLG10;

    @NotNull
    public static final b IMAGE_ULTRA_HDR;

    @NotNull
    public static final b PREVIEW_STABILIZATION;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f24975a = j.lazy(new Function0() { // from class: g2.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(b.b(this.f24974a));
        }
    });

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: g2.b$b, reason: collision with other inner class name */
    public /* synthetic */ class C0376b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FeatureTypeInternal.values().length];
            try {
                iArr[FeatureTypeInternal.DYNAMIC_RANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FeatureTypeInternal.FPS_RANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FeatureTypeInternal.VIDEO_STABILIZATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FeatureTypeInternal.IMAGE_FORMAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        p0 HLG_10_BIT = p0.HLG_10_BIT;
        Intrinsics.checkNotNullExpressionValue(HLG_10_BIT, "HLG_10_BIT");
        HDR_HLG10 = new i2.a(HLG_10_BIT);
        FPS_60 = new i2.b(60, 60);
        PREVIEW_STABILIZATION = new VideoStabilizationFeature(VideoStabilizationFeature.StabilizationMode.PREVIEW);
        IMAGE_ULTRA_HDR = new c(1);
    }

    public static final int b(b bVar) {
        return bVar.c(bVar.getFeatureTypeInternal$camera_core_release());
    }

    public final int c(FeatureTypeInternal featureTypeInternal) {
        int i10 = C0376b.$EnumSwitchMapping$0[featureTypeInternal.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int getFeatureType() {
        return ((Number) this.f24975a.getValue()).intValue();
    }

    @NotNull
    public abstract FeatureTypeInternal getFeatureTypeInternal$camera_core_release();

    public boolean isSupportedIndividually(@NotNull j0 cameraInfoInternal, @NotNull y2 sessionConfig) {
        Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
        Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
        return true;
    }
}
