package androidx.camera.core.featuregroup.impl.feature;

import g2.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class VideoStabilizationFeature extends b {

    @NotNull
    public static final a Companion = new a(null);

    @NotNull
    public static final StabilizationMode DEFAULT_STABILIZATION_MODE = StabilizationMode.OFF;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StabilizationMode f2552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FeatureTypeInternal f2553c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/camera/core/featuregroup/impl/feature/VideoStabilizationFeature$StabilizationMode;", "", "<init>", "(Ljava/lang/String;I)V", "OFF", "ON", "PREVIEW", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class StabilizationMode {
        private static final /* synthetic */ kotlin.enums.a $ENTRIES;
        private static final /* synthetic */ StabilizationMode[] $VALUES;
        public static final StabilizationMode OFF = new StabilizationMode("OFF", 0);
        public static final StabilizationMode ON = new StabilizationMode("ON", 1);
        public static final StabilizationMode PREVIEW = new StabilizationMode("PREVIEW", 2);

        private static final /* synthetic */ StabilizationMode[] $values() {
            return new StabilizationMode[]{OFF, ON, PREVIEW};
        }

        static {
            StabilizationMode[] stabilizationModeArr$values = $values();
            $VALUES = stabilizationModeArr$values;
            $ENTRIES = kotlin.enums.b.enumEntries(stabilizationModeArr$values);
        }

        private StabilizationMode(String str, int i10) {
        }

        @NotNull
        public static kotlin.enums.a getEntries() {
            return $ENTRIES;
        }

        public static StabilizationMode valueOf(String str) {
            return (StabilizationMode) Enum.valueOf(StabilizationMode.class, str);
        }

        public static StabilizationMode[] values() {
            return (StabilizationMode[]) $VALUES.clone();
        }
    }

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public VideoStabilizationFeature(@NotNull StabilizationMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.f2552b = mode;
        this.f2553c = FeatureTypeInternal.VIDEO_STABILIZATION;
    }

    @Override // g2.b
    @NotNull
    public FeatureTypeInternal getFeatureTypeInternal$camera_core_release() {
        return this.f2553c;
    }

    @NotNull
    public final StabilizationMode getMode() {
        return this.f2552b;
    }

    @NotNull
    public String toString() {
        return "VideoStabilizationFeature(mode=" + this.f2552b.name() + ')';
    }
}
