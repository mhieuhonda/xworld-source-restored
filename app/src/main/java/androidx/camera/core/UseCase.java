package androidx.camera.core;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.featuregroup.impl.feature.VideoStabilizationFeature;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.b4;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.camera.core.internal.compat.quirk.AeFpsRangeQuirk;
import com.tapjoy.TJAdUnitConstants;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class UseCase {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b4 f2455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b4 f2456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Set f2457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b4 f2458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.camera.core.impl.o3 f2459i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b4 f2460j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f2461k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CameraInternal f2463m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CameraInternal f2464n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public q f2465o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f2466p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2451a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f2452b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2453c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public State f2454d = State.INACTIVE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Matrix f2462l = new Matrix();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public SessionConfig f2467q = SessionConfig.defaultEmptySessionConfig();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public SessionConfig f2468r = SessionConfig.defaultEmptySessionConfig();

    public enum State {
        ACTIVE,
        INACTIVE
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2469a;

        static {
            int[] iArr = new int[VideoStabilizationFeature.StabilizationMode.values().length];
            f2469a = iArr;
            try {
                iArr[VideoStabilizationFeature.StabilizationMode.OFF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2469a[VideoStabilizationFeature.StabilizationMode.ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2469a[VideoStabilizationFeature.StabilizationMode.PREVIEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface b {
        void onUseCaseActive(UseCase useCase);

        void onUseCaseInactive(UseCase useCase);

        void onUseCaseReset(UseCase useCase);

        void onUseCaseUpdated(UseCase useCase);
    }

    public UseCase(b4 b4Var) {
        this.f2456f = b4Var;
        this.f2458h = b4Var;
    }

    public static int snapToSurfaceRotation(int i10) {
        androidx.core.util.i.checkArgumentInRange(i10, 0, 359, TJAdUnitConstants.String.ORIENTATION);
        if (i10 >= 315 || i10 < 45) {
            return 0;
        }
        if (i10 >= 225) {
            return 1;
        }
        return i10 >= 135 ? 2 : 3;
    }

    public final void a(b bVar) {
        this.f2452b.add(bVar);
    }

    public void applyExpectedFrameRateRange(SessionConfig.b bVar, androidx.camera.core.impl.o3 o3Var) {
        if (!androidx.camera.core.impl.o3.FRAME_RATE_RANGE_UNSPECIFIED.equals(o3Var.getExpectedFrameRateRange())) {
            bVar.setExpectedFrameRateRange(o3Var.getExpectedFrameRateRange());
            return;
        }
        synchronized (this.f2453c) {
            try {
                List all = ((CameraInternal) androidx.core.util.i.checkNotNull(this.f2463m)).getCameraInfoInternal().getCameraQuirks().getAll(AeFpsRangeQuirk.class);
                boolean z10 = true;
                if (all.size() > 1) {
                    z10 = false;
                }
                androidx.core.util.i.checkArgument(z10, "There should not have more than one AeFpsRangeQuirk.");
                if (!all.isEmpty()) {
                    bVar.setExpectedFrameRateRange(((AeFpsRangeQuirk) all.get(0)).getTargetAeFpsRange());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(androidx.camera.core.impl.v2 v2Var) {
        e2.d("UseCase", "applyFeaturesToConfig: mFeatureGroup = " + this.f2457g + ", this = " + this);
        Set<g2.b> set = this.f2457g;
        if (set == null) {
            return;
        }
        p0 dynamicRange = i2.a.DEFAULT_DYNAMIC_RANGE;
        Range<Integer> range = androidx.camera.core.impl.o3.FRAME_RATE_RANGE_UNSPECIFIED;
        VideoStabilizationFeature.StabilizationMode mode = VideoStabilizationFeature.DEFAULT_STABILIZATION_MODE;
        for (g2.b bVar : set) {
            if (bVar instanceof i2.a) {
                dynamicRange = ((i2.a) bVar).getDynamicRange();
            } else if (bVar instanceof i2.b) {
                i2.b bVar2 = (i2.b) bVar;
                range = new Range<>(Integer.valueOf(bVar2.getMinFps()), Integer.valueOf(bVar2.getMaxFps()));
            } else if (bVar instanceof VideoStabilizationFeature) {
                mode = ((VideoStabilizationFeature) bVar).getMode();
            }
        }
        if ((this instanceof o2) || CameraUseCaseAdapter.isVideoCapture(this)) {
            v2Var.insertOption(androidx.camera.core.impl.e2.OPTION_INPUT_DYNAMIC_RANGE, dynamicRange);
        }
        v2Var.insertOption(b4.OPTION_TARGET_FRAME_RATE, range);
        int i10 = a.f2469a[mode.ordinal()];
        if (i10 == 1) {
            v2Var.insertOption(b4.OPTION_PREVIEW_STABILIZATION_MODE, 1);
            v2Var.insertOption(b4.OPTION_VIDEO_STABILIZATION_MODE, 1);
        } else if (i10 == 2) {
            v2Var.insertOption(b4.OPTION_PREVIEW_STABILIZATION_MODE, 0);
            v2Var.insertOption(b4.OPTION_VIDEO_STABILIZATION_MODE, 2);
        } else {
            if (i10 != 3) {
                return;
            }
            v2Var.insertOption(b4.OPTION_PREVIEW_STABILIZATION_MODE, 2);
            v2Var.insertOption(b4.OPTION_VIDEO_STABILIZATION_MODE, 0);
        }
    }

    @SuppressLint({"WrongConstant"})
    public final void bindToCamera(CameraInternal cameraInternal, CameraInternal cameraInternal2, b4 b4Var, b4 b4Var2) {
        synchronized (this.f2453c) {
            try {
                this.f2463m = cameraInternal;
                this.f2464n = cameraInternal2;
                a(cameraInternal);
                if (cameraInternal2 != null) {
                    a(cameraInternal2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f2455e = b4Var;
        this.f2460j = b4Var2;
        this.f2458h = mergeConfigs(cameraInternal.getCameraInfoInternal(), this.f2455e, this.f2460j);
        onBind();
    }

    public final void c(b bVar) {
        this.f2452b.remove(bVar);
    }

    public b4 getAppConfig() {
        return this.f2456f;
    }

    public int getAppTargetRotation() {
        return ((androidx.camera.core.impl.g2) this.f2458h).getAppTargetRotation(-1);
    }

    public androidx.camera.core.impl.o3 getAttachedStreamSpec() {
        return this.f2459i;
    }

    public Size getAttachedSurfaceResolution() {
        androidx.camera.core.impl.o3 o3Var = this.f2459i;
        if (o3Var != null) {
            return o3Var.getResolution();
        }
        return null;
    }

    public CameraInternal getCamera() {
        CameraInternal cameraInternal;
        synchronized (this.f2453c) {
            cameraInternal = this.f2463m;
        }
        return cameraInternal;
    }

    public CameraControlInternal getCameraControl() {
        synchronized (this.f2453c) {
            try {
                CameraInternal cameraInternal = this.f2463m;
                if (cameraInternal == null) {
                    return CameraControlInternal.DEFAULT_EMPTY_INSTANCE;
                }
                return cameraInternal.getCameraControlInternal();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String getCameraId() {
        return ((CameraInternal) androidx.core.util.i.checkNotNull(getCamera(), "No camera attached to use case: " + this)).getCameraInfoInternal().getCameraId();
    }

    public b4 getCurrentConfig() {
        return this.f2458h;
    }

    public abstract b4 getDefaultConfig(boolean z10, UseCaseConfigFactory useCaseConfigFactory);

    public q getEffect() {
        return this.f2465o;
    }

    public Set<g2.b> getFeatureGroup() {
        return this.f2457g;
    }

    public int getImageFormat() {
        return this.f2458h.getInputFormat();
    }

    public int getMirrorModeInternal() {
        return ((androidx.camera.core.impl.g2) this.f2458h).getMirrorMode(-1);
    }

    public String getName() {
        String targetName = this.f2458h.getTargetName("<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(targetName);
        return targetName;
    }

    public String getPhysicalCameraId() {
        return this.f2466p;
    }

    public int getRelativeRotation(CameraInternal cameraInternal) {
        return getRelativeRotation(cameraInternal, false);
    }

    public q2 getResolutionInfoInternal() {
        CameraInternal camera = getCamera();
        Size attachedSurfaceResolution = getAttachedSurfaceResolution();
        if (camera == null || attachedSurfaceResolution == null) {
            return null;
        }
        Rect viewPortCropRect = getViewPortCropRect();
        if (viewPortCropRect == null) {
            viewPortCropRect = new Rect(0, 0, attachedSurfaceResolution.getWidth(), attachedSurfaceResolution.getHeight());
        }
        return new q2(attachedSurfaceResolution, viewPortCropRect, getRelativeRotation(camera));
    }

    public CameraInternal getSecondaryCamera() {
        CameraInternal cameraInternal;
        synchronized (this.f2453c) {
            cameraInternal = this.f2464n;
        }
        return cameraInternal;
    }

    public String getSecondaryCameraId() {
        if (getSecondaryCamera() == null) {
            return null;
        }
        return getSecondaryCamera().getCameraInfoInternal().getCameraId();
    }

    public SessionConfig getSecondarySessionConfig() {
        return this.f2468r;
    }

    public Matrix getSensorToBufferTransformMatrix() {
        return this.f2462l;
    }

    public SessionConfig getSessionConfig() {
        return this.f2467q;
    }

    public Set<p0> getSupportedDynamicRanges(androidx.camera.core.impl.j0 j0Var) {
        return null;
    }

    public Set<Integer> getSupportedEffectTargets() {
        return Collections.EMPTY_SET;
    }

    public Range<Integer> getTargetFrameRateInternal() {
        return this.f2458h.getTargetFrameRate(androidx.camera.core.impl.o3.FRAME_RATE_RANGE_UNSPECIFIED);
    }

    @SuppressLint({"WrongConstant"})
    public int getTargetRotationInternal() {
        return ((androidx.camera.core.impl.g2) this.f2458h).getTargetRotation(0);
    }

    public abstract b4.a getUseCaseConfigBuilder(Config config);

    public Rect getViewPortCropRect() {
        return this.f2461k;
    }

    public boolean isCurrentCamera(String str) {
        if (getCamera() == null) {
            return false;
        }
        return Objects.equals(str, getCameraId());
    }

    public boolean isEffectTargetsSupported(int i10) {
        Iterator<Integer> it = getSupportedEffectTargets().iterator();
        while (it.hasNext()) {
            if (androidx.camera.core.processing.b1.isSuperset(i10, it.next().intValue())) {
                return true;
            }
        }
        return false;
    }

    public boolean isInSession() {
        return this.f2451a;
    }

    public boolean isMirroringRequired(CameraInternal cameraInternal) {
        int mirrorModeInternal = getMirrorModeInternal();
        if (mirrorModeInternal == -1 || mirrorModeInternal == 0) {
            return false;
        }
        if (mirrorModeInternal == 1) {
            return true;
        }
        if (mirrorModeInternal == 2) {
            return cameraInternal.isFrontFacing();
        }
        throw new AssertionError("Unknown mirrorMode: " + mirrorModeInternal);
    }

    public b4 mergeConfigs(androidx.camera.core.impl.j0 j0Var, b4 b4Var, b4 b4Var2) {
        androidx.camera.core.impl.v2 v2VarCreate;
        if (b4Var2 != null) {
            v2VarCreate = androidx.camera.core.impl.v2.from((Config) b4Var2);
            v2VarCreate.removeOption(o2.q.OPTION_TARGET_NAME);
        } else {
            v2VarCreate = androidx.camera.core.impl.v2.create();
        }
        if (this.f2456f.containsOption(androidx.camera.core.impl.g2.OPTION_TARGET_ASPECT_RATIO) || this.f2456f.containsOption(androidx.camera.core.impl.g2.OPTION_TARGET_RESOLUTION)) {
            Config.a aVar = androidx.camera.core.impl.g2.OPTION_RESOLUTION_SELECTOR;
            if (v2VarCreate.containsOption(aVar)) {
                v2VarCreate.removeOption(aVar);
            }
        }
        b4 b4Var3 = this.f2456f;
        Config.a aVar2 = androidx.camera.core.impl.g2.OPTION_RESOLUTION_SELECTOR;
        if (b4Var3.containsOption(aVar2)) {
            Config.a aVar3 = androidx.camera.core.impl.g2.OPTION_MAX_RESOLUTION;
            if (v2VarCreate.containsOption(aVar3) && ((u2.c) this.f2456f.retrieveOption(aVar2)).getResolutionStrategy() != null) {
                v2VarCreate.removeOption(aVar3);
            }
        }
        Iterator it = this.f2456f.listOptions().iterator();
        while (it.hasNext()) {
            androidx.camera.core.impl.i1.c(v2VarCreate, v2VarCreate, this.f2456f, (Config.a) it.next());
        }
        if (b4Var != null) {
            for (Config.a aVar4 : b4Var.listOptions()) {
                if (!aVar4.getId().equals(o2.q.OPTION_TARGET_NAME.getId())) {
                    androidx.camera.core.impl.i1.c(v2VarCreate, v2VarCreate, b4Var, aVar4);
                }
            }
        }
        if (v2VarCreate.containsOption(androidx.camera.core.impl.g2.OPTION_TARGET_RESOLUTION)) {
            Config.a aVar5 = androidx.camera.core.impl.g2.OPTION_TARGET_ASPECT_RATIO;
            if (v2VarCreate.containsOption(aVar5)) {
                v2VarCreate.removeOption(aVar5);
            }
        }
        Config.a aVar6 = androidx.camera.core.impl.g2.OPTION_RESOLUTION_SELECTOR;
        if (v2VarCreate.containsOption(aVar6) && ((u2.c) v2VarCreate.retrieveOption(aVar6)).getAllowedResolutionMode() != 0) {
            v2VarCreate.insertOption(b4.OPTION_ZSL_DISABLED, Boolean.TRUE);
        }
        b(v2VarCreate);
        return onMergeConfig(j0Var, getUseCaseConfigBuilder(v2VarCreate));
    }

    public final void notifyActive() {
        this.f2454d = State.ACTIVE;
        notifyState();
    }

    public final void notifyInactive() {
        this.f2454d = State.INACTIVE;
        notifyState();
    }

    public final void notifyReset() {
        Iterator it = this.f2452b.iterator();
        while (it.hasNext()) {
            ((b) it.next()).onUseCaseReset(this);
        }
    }

    public final void notifyState() {
        int iOrdinal = this.f2454d.ordinal();
        if (iOrdinal == 0) {
            Iterator it = this.f2452b.iterator();
            while (it.hasNext()) {
                ((b) it.next()).onUseCaseActive(this);
            }
        } else {
            if (iOrdinal != 1) {
                return;
            }
            Iterator it2 = this.f2452b.iterator();
            while (it2.hasNext()) {
                ((b) it2.next()).onUseCaseInactive(this);
            }
        }
    }

    public final void notifyUpdated() {
        Iterator it = this.f2452b.iterator();
        while (it.hasNext()) {
            ((b) it.next()).onUseCaseUpdated(this);
        }
    }

    public void onBind() {
    }

    public void onCameraControlReady() {
    }

    public b4 onMergeConfig(androidx.camera.core.impl.j0 j0Var, b4.a aVar) {
        return aVar.getUseCaseConfig();
    }

    public void onSessionStart() {
        this.f2451a = true;
    }

    public void onSessionStop() {
        this.f2451a = false;
    }

    public androidx.camera.core.impl.o3 onSuggestedStreamSpecImplementationOptionsUpdated(Config config) {
        androidx.camera.core.impl.o3 o3Var = this.f2459i;
        if (o3Var != null) {
            return o3Var.toBuilder().setImplementationOptions(config).build();
        }
        throw new UnsupportedOperationException("Attempt to update the implementation options for a use case without attached stream specifications.");
    }

    public androidx.camera.core.impl.o3 onSuggestedStreamSpecUpdated(androidx.camera.core.impl.o3 o3Var, androidx.camera.core.impl.o3 o3Var2) {
        return o3Var;
    }

    public void onUnbind() {
    }

    public void setEffect(q qVar) {
        androidx.core.util.i.checkArgument(qVar == null || isEffectTargetsSupported(qVar.getTargets()));
        this.f2465o = qVar;
    }

    public void setFeatureGroup(Set<g2.b> set) {
        this.f2457g = set != null ? new HashSet(set) : null;
    }

    public void setPhysicalCameraId(String str) {
        this.f2466p = str;
    }

    public void setSensorToBufferTransformMatrix(Matrix matrix) {
        this.f2462l = new Matrix(matrix);
    }

    public boolean setTargetRotationInternal(int i10) {
        int targetRotation = ((androidx.camera.core.impl.g2) getCurrentConfig()).getTargetRotation(-1);
        if (targetRotation != -1 && targetRotation == i10) {
            return false;
        }
        b4.a useCaseConfigBuilder = getUseCaseConfigBuilder(this.f2456f);
        s2.d.updateTargetRotationAndRelatedConfigs(useCaseConfigBuilder, i10);
        this.f2456f = useCaseConfigBuilder.getUseCaseConfig();
        CameraInternal camera = getCamera();
        if (camera == null) {
            this.f2458h = this.f2456f;
            return true;
        }
        this.f2458h = mergeConfigs(camera.getCameraInfoInternal(), this.f2455e, this.f2460j);
        return true;
    }

    public void setViewPortCropRect(Rect rect) {
        this.f2461k = rect;
    }

    public final void unbindFromCamera(CameraInternal cameraInternal) {
        onUnbind();
        synchronized (this.f2453c) {
            try {
                CameraInternal cameraInternal2 = this.f2463m;
                if (cameraInternal == cameraInternal2) {
                    c(cameraInternal2);
                    this.f2463m = null;
                }
                CameraInternal cameraInternal3 = this.f2464n;
                if (cameraInternal == cameraInternal3) {
                    c(cameraInternal3);
                    this.f2464n = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f2459i = null;
        this.f2461k = null;
        this.f2458h = this.f2456f;
        this.f2455e = null;
        this.f2460j = null;
    }

    public void updateSessionConfig(List<SessionConfig> list) {
        if (list.isEmpty()) {
            return;
        }
        this.f2467q = list.get(0);
        if (list.size() > 1) {
            this.f2468r = list.get(1);
        }
        Iterator<SessionConfig> it = list.iterator();
        while (it.hasNext()) {
            for (DeferrableSurface deferrableSurface : it.next().getSurfaces()) {
                if (deferrableSurface.getContainerClass() == null) {
                    deferrableSurface.setContainerClass(getClass());
                }
            }
        }
    }

    public void updateSuggestedStreamSpec(androidx.camera.core.impl.o3 o3Var, androidx.camera.core.impl.o3 o3Var2) {
        this.f2459i = onSuggestedStreamSpecUpdated(o3Var, o3Var2);
    }

    public void updateSuggestedStreamSpecImplementationOptions(Config config) {
        this.f2459i = onSuggestedStreamSpecImplementationOptionsUpdated(config);
    }

    public int getRelativeRotation(CameraInternal cameraInternal, boolean z10) {
        int sensorRotationDegrees = cameraInternal.getCameraInfoInternal().getSensorRotationDegrees(getTargetRotationInternal());
        return (cameraInternal.getHasTransform() || !z10) ? sensorRotationDegrees : androidx.camera.core.impl.utils.a0.within360(-sensorRotationDegrees);
    }
}
