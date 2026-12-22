package i2;

import android.util.Range;
import androidx.camera.core.featuregroup.impl.feature.FeatureTypeInternal;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b extends g2.b {

    @NotNull
    public static final a Companion = new a(null);

    @NotNull
    public static final Range<Integer> DEFAULT_FPS_RANGE = new Range<>(30, 30);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FeatureTypeInternal f25594d = FeatureTypeInternal.FPS_RANGE;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public b(int i10, int i11) {
        this.f25592b = i10;
        this.f25593c = i11;
    }

    @Override // g2.b
    @NotNull
    public FeatureTypeInternal getFeatureTypeInternal$camera_core_release() {
        return this.f25594d;
    }

    public final int getMaxFps() {
        return this.f25593c;
    }

    public final int getMinFps() {
        return this.f25592b;
    }

    @NotNull
    public String toString() {
        return "FpsRangeFeature(minFps=" + this.f25592b + ", maxFps=" + this.f25593c + ')';
    }
}
