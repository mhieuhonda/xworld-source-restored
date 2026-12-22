package i2;

import androidx.camera.core.featuregroup.impl.feature.FeatureTypeInternal;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c extends g2.b {

    @NotNull
    public static final a Companion = new a(null);
    public static final int DEFAULT_IMAGE_CAPTURE_OUTPUT_FORMAT = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FeatureTypeInternal f25596c = FeatureTypeInternal.IMAGE_FORMAT;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public c(int i10) {
        this.f25595b = i10;
    }

    public final String d() {
        int i10 = this.f25595b;
        if (i10 == 0) {
            return "JPEG";
        }
        if (i10 == 1) {
            return "JPEG_R";
        }
        return "UNDEFINED(" + this.f25595b + ')';
    }

    @Override // g2.b
    @NotNull
    public FeatureTypeInternal getFeatureTypeInternal$camera_core_release() {
        return this.f25596c;
    }

    public final int getImageCaptureOutputFormat() {
        return this.f25595b;
    }

    @NotNull
    public String toString() {
        return "ImageFormatFeature(imageCaptureOutputFormat=" + d() + ')';
    }
}
