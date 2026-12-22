package androidx.camera.core.impl;

import android.util.Range;
import androidx.camera.core.impl.Config;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class g1 {
    public static final String CAPTURE_CONFIG_ID_TAG_KEY = "CAPTURE_CONFIG_ID_KEY";
    public static final int DEFAULT_ID = -1;
    public static final int TEMPLATE_TYPE_NONE = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f2722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Config f2723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f2726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2727f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s3 f2728g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u f2729h;
    public static final Config.a OPTION_ROTATION = Config.a.create("camerax.core.captureConfig.rotation", Integer.TYPE);
    public static final Config.a OPTION_JPEG_QUALITY = Config.a.create("camerax.core.captureConfig.jpegQuality", Integer.class);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Config.a f2721i = Config.a.create("camerax.core.captureConfig.resolvedFrameRate", Range.class);

    public interface b {
        void unpack(b4 b4Var, a aVar);
    }

    public g1(List list, Config config, int i10, boolean z10, List list2, boolean z11, s3 s3Var, u uVar) {
        this.f2722a = list;
        this.f2723b = config;
        this.f2724c = i10;
        this.f2726e = DesugarCollections.unmodifiableList(list2);
        this.f2727f = z11;
        this.f2728g = s3Var;
        this.f2729h = uVar;
        this.f2725d = z10;
    }

    public static g1 defaultEmptyCaptureConfig() {
        return new a().build();
    }

    public List<r> getCameraCaptureCallbacks() {
        return this.f2726e;
    }

    public u getCameraCaptureResult() {
        return this.f2729h;
    }

    public Range<Integer> getExpectedFrameRateRange() {
        Range<Integer> range = (Range) this.f2723b.retrieveOption(f2721i, o3.FRAME_RATE_RANGE_UNSPECIFIED);
        Objects.requireNonNull(range);
        return range;
    }

    public int getId() {
        Object tag = this.f2728g.getTag(CAPTURE_CONFIG_ID_TAG_KEY);
        if (tag == null) {
            return -1;
        }
        return ((Integer) tag).intValue();
    }

    public Config getImplementationOptions() {
        return this.f2723b;
    }

    public int getPreviewStabilizationMode() {
        Integer num = (Integer) this.f2723b.retrieveOption(b4.OPTION_PREVIEW_STABILIZATION_MODE, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public List<DeferrableSurface> getSurfaces() {
        return DesugarCollections.unmodifiableList(this.f2722a);
    }

    public s3 getTagBundle() {
        return this.f2728g;
    }

    public int getTemplateType() {
        return this.f2724c;
    }

    public int getVideoStabilizationMode() {
        Integer num = (Integer) this.f2723b.retrieveOption(b4.OPTION_VIDEO_STABILIZATION_MODE, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public boolean isPostviewEnabled() {
        return this.f2725d;
    }

    public boolean isUseRepeatingSurface() {
        return this.f2727f;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set f2730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public u2 f2731b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2732c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f2733d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List f2734e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f2735f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public x2 f2736g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public u f2737h;

        public a() {
            this.f2730a = new HashSet();
            this.f2731b = v2.create();
            this.f2732c = -1;
            this.f2733d = false;
            this.f2734e = new ArrayList();
            this.f2735f = false;
            this.f2736g = x2.create();
        }

        public static a createFrom(b4 b4Var) {
            b captureOptionUnpacker = b4Var.getCaptureOptionUnpacker(null);
            if (captureOptionUnpacker != null) {
                a aVar = new a();
                captureOptionUnpacker.unpack(b4Var, aVar);
                return aVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + b4Var.getTargetName(b4Var.toString()));
        }

        public static a from(g1 g1Var) {
            return new a(g1Var);
        }

        public void addAllCameraCaptureCallbacks(Collection<r> collection) {
            Iterator<r> it = collection.iterator();
            while (it.hasNext()) {
                addCameraCaptureCallback(it.next());
            }
        }

        public void addAllTags(s3 s3Var) {
            this.f2736g.addTagBundle(s3Var);
        }

        public void addCameraCaptureCallback(r rVar) {
            if (this.f2734e.contains(rVar)) {
                return;
            }
            this.f2734e.add(rVar);
        }

        public <T> void addImplementationOption(Config.a aVar, T t10) {
            this.f2731b.insertOption(aVar, t10);
        }

        public void addImplementationOptions(Config config) {
            for (Config.a aVar : config.listOptions()) {
                Object objRetrieveOption = this.f2731b.retrieveOption(aVar, null);
                Object objRetrieveOption2 = config.retrieveOption(aVar);
                if (objRetrieveOption instanceof t2) {
                    ((t2) objRetrieveOption).addAll(((t2) objRetrieveOption2).getAllItems());
                } else {
                    if (objRetrieveOption2 instanceof t2) {
                        objRetrieveOption2 = ((t2) objRetrieveOption2).m178clone();
                    }
                    this.f2731b.insertOption(aVar, config.getOptionPriority(aVar), objRetrieveOption2);
                }
            }
        }

        public void addSurface(DeferrableSurface deferrableSurface) {
            this.f2730a.add(deferrableSurface);
        }

        public void addTag(String str, Object obj) {
            this.f2736g.putTag(str, obj);
        }

        public g1 build() {
            return new g1(new ArrayList(this.f2730a), a3.from(this.f2731b), this.f2732c, this.f2733d, new ArrayList(this.f2734e), this.f2735f, s3.from(this.f2736g), this.f2737h);
        }

        public void clearSurfaces() {
            this.f2730a.clear();
        }

        public Range<Integer> getExpectedFrameRateRange() {
            return (Range) this.f2731b.retrieveOption(g1.f2721i, o3.FRAME_RATE_RANGE_UNSPECIFIED);
        }

        public Config getImplementationOptions() {
            return this.f2731b;
        }

        public Set<DeferrableSurface> getSurfaces() {
            return this.f2730a;
        }

        public Object getTag(String str) {
            return this.f2736g.getTag(str);
        }

        public int getTemplateType() {
            return this.f2732c;
        }

        public boolean isUseRepeatingSurface() {
            return this.f2735f;
        }

        public boolean removeCameraCaptureCallback(r rVar) {
            return this.f2734e.remove(rVar);
        }

        public void removeSurface(DeferrableSurface deferrableSurface) {
            this.f2730a.remove(deferrableSurface);
        }

        public void setCameraCaptureResult(u uVar) {
            this.f2737h = uVar;
        }

        public void setExpectedFrameRateRange(Range<Integer> range) {
            addImplementationOption(g1.f2721i, range);
        }

        public void setId(int i10) {
            this.f2736g.putTag(g1.CAPTURE_CONFIG_ID_TAG_KEY, Integer.valueOf(i10));
        }

        public void setImplementationOptions(Config config) {
            this.f2731b = v2.from(config);
        }

        public void setPostviewEnabled(boolean z10) {
            this.f2733d = z10;
        }

        public void setPreviewStabilization(int i10) {
            if (i10 != 0) {
                addImplementationOption(b4.OPTION_PREVIEW_STABILIZATION_MODE, Integer.valueOf(i10));
            }
        }

        public void setTemplateType(int i10) {
            this.f2732c = i10;
        }

        public void setUseRepeatingSurface(boolean z10) {
            this.f2735f = z10;
        }

        public void setVideoStabilization(int i10) {
            if (i10 != 0) {
                addImplementationOption(b4.OPTION_VIDEO_STABILIZATION_MODE, Integer.valueOf(i10));
            }
        }

        public a(g1 g1Var) {
            HashSet hashSet = new HashSet();
            this.f2730a = hashSet;
            this.f2731b = v2.create();
            this.f2732c = -1;
            this.f2733d = false;
            this.f2734e = new ArrayList();
            this.f2735f = false;
            this.f2736g = x2.create();
            hashSet.addAll(g1Var.f2722a);
            this.f2731b = v2.from(g1Var.f2723b);
            this.f2732c = g1Var.f2724c;
            this.f2734e.addAll(g1Var.getCameraCaptureCallbacks());
            this.f2735f = g1Var.isUseRepeatingSurface();
            this.f2736g = x2.from(g1Var.getTagBundle());
            this.f2733d = g1Var.f2725d;
        }
    }
}
