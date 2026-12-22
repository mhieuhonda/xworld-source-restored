package androidx.camera.core;

import android.util.Range;
import androidx.camera.core.featuregroup.impl.UseCaseType;
import androidx.camera.core.featuregroup.impl.feature.FeatureTypeInternal;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p3 f3412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f3413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Range f3414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f3415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f3416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f3417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3418g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3419h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.core.util.b f3420i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Executor f3421j;

    public /* synthetic */ class a {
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y2(@NotNull List<? extends UseCase> useCases) {
        this(useCases, null, null, null, null, null, 62, null);
        Intrinsics.checkNotNullParameter(useCases, "useCases");
    }

    public static final void b(Set set) {
    }

    public static /* synthetic */ void setFeatureSelectionListener$default(y2 y2Var, Executor executor, androidx.core.util.b bVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setFeatureSelectionListener");
        }
        if ((i10 & 1) != 0) {
            executor = androidx.camera.core.impl.utils.executor.c.mainThreadExecutor();
        }
        y2Var.setFeatureSelectionListener(executor, bVar);
    }

    public final String c(UseCase useCase) {
        return useCase instanceof o2 ? "Preview" : useCase instanceof q1 ? "ImageCapture" : useCase instanceof c1 ? "ImageAnalysis" : CameraUseCaseAdapter.isVideoCapture(useCase) ? "VideoCapture" : "UseCase";
    }

    public final void d(UseCase useCase) {
        String str;
        String str2;
        String str3;
        String strC = c(useCase);
        FeatureTypeInternal appConfiguredGroupableFeatureType$camera_core_release = UseCaseType.INSTANCE.getAppConfiguredGroupableFeatureType$camera_core_release(useCase);
        if (appConfiguredGroupableFeatureType$camera_core_release == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("A ");
        Intrinsics.checkNotNull(appConfiguredGroupableFeatureType$camera_core_release);
        sb2.append(appConfiguredGroupableFeatureType$camera_core_release.name());
        sb2.append(" value is set to ");
        sb2.append(strC);
        sb2.append(" despite using feature groups. Do not use APIs like ");
        sb2.append(strC);
        sb2.append(".Builder.");
        int[] iArr = a.$EnumSwitchMapping$0;
        int i10 = iArr[appConfiguredGroupableFeatureType$camera_core_release.ordinal()];
        if (i10 == 1) {
            str = "setDynamicRange";
        } else if (i10 == 2) {
            str = "setTargetFrameRateRange";
        } else if (i10 == 3) {
            str = CameraUseCaseAdapter.isVideoCapture(useCase) ? "setVideoStabilizationEnabled" : "setPreviewStabilizationEnabled";
        } else {
            if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            str = "setOutputFormat";
        }
        sb2.append(str);
        sb2.append(" while using feature groups. If ");
        int i11 = iArr[appConfiguredGroupableFeatureType$camera_core_release.ordinal()];
        if (i11 == 1) {
            str2 = "HDR";
        } else if (i11 == 2) {
            str2 = "60 FPS";
        } else if (i11 == 3) {
            str2 = "stabilization";
        } else {
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            str2 = "JPEG_R output format";
        }
        sb2.append(str2);
        sb2.append(" is required, instead set ");
        int i12 = iArr[appConfiguredGroupableFeatureType$camera_core_release.ordinal()];
        if (i12 == 1) {
            str3 = "GroupableFeature.HDR_HLG10";
        } else if (i12 == 2) {
            str3 = "GroupableFeature.FPS_60";
        } else if (i12 == 3) {
            str3 = "GroupableFeature.PREVIEW_STABILIZATION";
        } else {
            if (i12 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            str3 = "GroupableFeature.IMAGE_ULTRA_HDR";
        }
        sb2.append(str3);
        sb2.append(" as either a required or preferred feature.");
        throw new IllegalArgumentException(sb2.toString().toString());
    }

    public final void e() {
        if (this.f3415d.isEmpty() && this.f3416e.isEmpty()) {
            return;
        }
        g();
        if (kotlin.collections.p0.distinct(this.f3416e).size() != this.f3416e.size()) {
            throw new IllegalArgumentException(("Duplicate values in preferredFeatures(" + this.f3416e + ')').toString());
        }
        Set setIntersect = kotlin.collections.p0.intersect(this.f3415d, this.f3416e);
        if (!setIntersect.isEmpty()) {
            throw new IllegalArgumentException(("requiredFeatures and preferredFeatures have duplicate values: " + setIntersect).toString());
        }
        for (UseCase useCase : this.f3417f) {
            if (UseCaseType.INSTANCE.getFeatureGroupUseCaseType(useCase) == UseCaseType.UNDEFINED) {
                throw new IllegalArgumentException((useCase + " is not supported with feature group").toString());
            }
            d(useCase);
        }
        if (!this.f3413b.isEmpty()) {
            throw new IllegalArgumentException("Effects aren't supported with feature group yet");
        }
    }

    public final void f() {
        if (Intrinsics.areEqual(this.f3414c, androidx.camera.core.impl.o3.FRAME_RATE_RANGE_UNSPECIFIED)) {
            return;
        }
        Iterator it = this.f3417f.iterator();
        while (it.hasNext()) {
            if (((UseCase) it.next()).getAppConfig().hasTargetFrameRate()) {
                throw new IllegalArgumentException("Can't set target frame rate on a UseCase (by Preview.Builder.setTargetFrameRate() or VideoCapture.Builder.setTargetFrameRate()) if the frame rate range has already been set in the SessionConfig.");
            }
        }
    }

    public final void g() {
        Set set = this.f3415d;
        ArrayList arrayList = new ArrayList(kotlin.collections.g0.collectionSizeOrDefault(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((g2.b) it.next()).getFeatureTypeInternal$camera_core_release());
        }
        for (FeatureTypeInternal featureTypeInternal : kotlin.collections.p0.distinct(arrayList)) {
            Set set2 = this.f3415d;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : set2) {
                if (((g2.b) obj).getFeatureTypeInternal$camera_core_release() == featureTypeInternal) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.size() > 1) {
                throw new IllegalArgumentException(("requiredFeatures has conflicting feature values: " + arrayList2).toString());
            }
        }
    }

    @NotNull
    public final List<q> getEffects() {
        return this.f3413b;
    }

    @NotNull
    public final androidx.core.util.b getFeatureSelectionListener() {
        return this.f3420i;
    }

    @NotNull
    public final Executor getFeatureSelectionListenerExecutor() {
        return this.f3421j;
    }

    @NotNull
    public final Range<Integer> getFrameRateRange() {
        return this.f3414c;
    }

    @NotNull
    public final List<g2.b> getPreferredFeatureGroup() {
        return this.f3416e;
    }

    @NotNull
    public final Set<g2.b> getRequiredFeatureGroup() {
        return this.f3415d;
    }

    public int getSessionType() {
        return this.f3419h;
    }

    @NotNull
    public final List<UseCase> getUseCases() {
        return this.f3417f;
    }

    public final p3 getViewPort() {
        return this.f3412a;
    }

    public boolean isLegacy() {
        return this.f3418g;
    }

    public final void setFeatureSelectionListener(@NotNull androidx.core.util.b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setFeatureSelectionListener$default(this, null, listener, 1, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y2(@NotNull List<? extends UseCase> useCases, p3 p3Var) {
        this(useCases, p3Var, null, null, null, null, 60, null);
        Intrinsics.checkNotNullParameter(useCases, "useCases");
    }

    public final void setFeatureSelectionListener(@NotNull Executor executor, @NotNull androidx.core.util.b listener) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f3420i = listener;
        this.f3421j = executor;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y2(@NotNull List<? extends UseCase> useCases, p3 p3Var, @NotNull List<? extends q> effects) {
        this(useCases, p3Var, effects, null, null, null, 56, null);
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        Intrinsics.checkNotNullParameter(effects, "effects");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y2(@NotNull List<? extends UseCase> useCases, p3 p3Var, @NotNull List<? extends q> effects, @NotNull Range<Integer> frameRateRange) {
        this(useCases, p3Var, effects, frameRateRange, null, null, 48, null);
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(frameRateRange, "frameRateRange");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y2(@NotNull List<? extends UseCase> useCases, p3 p3Var, @NotNull List<? extends q> effects, @NotNull Range<Integer> frameRateRange, @NotNull Set<? extends g2.b> requiredFeatureGroup) {
        this(useCases, p3Var, effects, frameRateRange, requiredFeatureGroup, null, 32, null);
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(frameRateRange, "frameRateRange");
        Intrinsics.checkNotNullParameter(requiredFeatureGroup, "requiredFeatureGroup");
    }

    public y2(@NotNull List<? extends UseCase> useCases, p3 p3Var, @NotNull List<? extends q> effects, @NotNull Range<Integer> frameRateRange, @NotNull Set<? extends g2.b> requiredFeatureGroup, @NotNull List<? extends g2.b> preferredFeatureGroup) {
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(frameRateRange, "frameRateRange");
        Intrinsics.checkNotNullParameter(requiredFeatureGroup, "requiredFeatureGroup");
        Intrinsics.checkNotNullParameter(preferredFeatureGroup, "preferredFeatureGroup");
        this.f3412a = p3Var;
        this.f3413b = effects;
        this.f3414c = frameRateRange;
        this.f3415d = requiredFeatureGroup;
        this.f3416e = preferredFeatureGroup;
        this.f3417f = kotlin.collections.p0.distinct(useCases);
        this.f3420i = new androidx.core.util.b() { // from class: androidx.camera.core.x2
            @Override // androidx.core.util.b
            public final void accept(Object obj) {
                y2.b((Set) obj);
            }
        };
        ScheduledExecutorService scheduledExecutorServiceMainThreadExecutor = androidx.camera.core.impl.utils.executor.c.mainThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceMainThreadExecutor, "mainThreadExecutor(...)");
        this.f3421j = scheduledExecutorServiceMainThreadExecutor;
        f();
        e();
    }

    public /* synthetic */ y2(List list, p3 p3Var, List list2, Range range, Set set, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i10 & 2) != 0 ? null : p3Var, (i10 & 4) != 0 ? kotlin.collections.f0.emptyList() : list2, (i10 & 8) != 0 ? androidx.camera.core.impl.o3.FRAME_RATE_RANGE_UNSPECIFIED : range, (i10 & 16) != 0 ? kotlin.collections.m1.emptySet() : set, (i10 & 32) != 0 ? kotlin.collections.f0.emptyList() : list3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y2(@NotNull UseCase... useCases) {
        this(kotlin.collections.z.toList(useCases), null, null, null, null, null, 62, null);
        Intrinsics.checkNotNullParameter(useCases, "useCases");
    }
}
