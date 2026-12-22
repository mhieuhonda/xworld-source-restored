package androidx.camera.core;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    public static final int IMAGE_CAPTURE = 4;
    public static final int OUTPUT_OPTION_ONE_FOR_ALL_TARGETS = 0;
    public static final int OUTPUT_OPTION_ONE_FOR_EACH_TARGET = 1;
    public static final int PREVIEW = 1;
    public static final int TRANSFORMATION_ARBITRARY = 0;
    public static final int TRANSFORMATION_CAMERA_AND_SURFACE_ROTATION = 1;
    public static final int TRANSFORMATION_PASSTHROUGH = 2;
    public static final int VIDEO_CAPTURE = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List f3342g = Arrays.asList(1, 2, 3, 7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Executor f3346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d3 f3347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.core.util.b f3348f;

    public q(int i10, Executor executor, x1 x1Var, androidx.core.util.b bVar) {
        androidx.core.util.i.checkArgument(i10 == 4, "Currently ImageProcessor can only target IMAGE_CAPTURE.");
        this.f3343a = i10;
        this.f3345c = 0;
        this.f3344b = 0;
        this.f3346d = executor;
        this.f3347e = null;
        this.f3348f = bVar;
    }

    public androidx.camera.core.processing.u0 createSurfaceProcessorInternal() {
        return new androidx.camera.core.processing.a1(this);
    }

    public androidx.core.util.b getErrorListener() {
        return this.f3348f;
    }

    public Executor getExecutor() {
        return this.f3346d;
    }

    public x1 getImageProcessor() {
        return null;
    }

    public int getOutputOption() {
        return this.f3344b;
    }

    public d3 getSurfaceProcessor() {
        return this.f3347e;
    }

    public int getTargets() {
        return this.f3343a;
    }

    public int getTransformation() {
        return this.f3345c;
    }

    public q(int i10, int i11, Executor executor, d3 d3Var, androidx.core.util.b bVar) {
        this(i10, 0, i11, executor, d3Var, bVar);
    }

    public q(int i10, int i11, int i12, Executor executor, d3 d3Var, androidx.core.util.b bVar) {
        androidx.camera.core.processing.b1.checkSupportedTargets(f3342g, i10);
        this.f3343a = i10;
        this.f3344b = i11;
        this.f3345c = i12;
        this.f3346d = executor;
        this.f3347e = d3Var;
        this.f3348f = bVar;
    }

    public q(int i10, Executor executor, d3 d3Var, androidx.core.util.b bVar) {
        this(i10, 0, 0, executor, d3Var, bVar);
    }
}
