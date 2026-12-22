package f3;

import android.util.Size;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.w1;
import androidx.camera.video.internal.encoder.r1;
import androidx.camera.video.w;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.e0;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b implements u1 {

    @NotNull
    public static final a Companion = new a(null);
    public static final int DEFAULT_AUDIO_BITRATE = 96000;
    public static final int DEFAULT_AUDIO_CHANNELS = 1;
    public static final int DEFAULT_AUDIO_CODEC = 3;

    @NotNull
    public static final String DEFAULT_AUDIO_MIME_TYPE = "audio/mp4a-latm";
    public static final int DEFAULT_AUDIO_PROFILE = 2;
    public static final int DEFAULT_AUDIO_SAMPLE_RATE = 44100;
    public static final int DEFAULT_DURATION_SECONDS = 60;
    public static final int DEFAULT_OUTPUT_FORMAT = 2;
    public static final int DEFAULT_VIDEO_BITRATE_FHD = 10000000;
    public static final int DEFAULT_VIDEO_BITRATE_HD = 4000000;
    public static final int DEFAULT_VIDEO_BITRATE_SD = 2000000;
    public static final int DEFAULT_VIDEO_BITRATE_UHD = 40000000;
    public static final int DEFAULT_VIDEO_BIT_DEPTH = 8;
    public static final int DEFAULT_VIDEO_CHROMA_SUBSAMPLING = 0;
    public static final int DEFAULT_VIDEO_CODEC = 2;
    public static final int DEFAULT_VIDEO_FRAME_RATE = 30;
    public static final int DEFAULT_VIDEO_HDR_FORMAT = 0;

    @NotNull
    public static final String DEFAULT_VIDEO_MIME_TYPE = "video/avc";
    public static final int DEFAULT_VIDEO_PROFILE = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f24638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f24639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r1.a f24640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f24641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f24642e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public b(@NotNull j0 cameraInfo, @NotNull List<? extends w> targetQualities, @NotNull r1.a videoEncoderInfoFinder) {
        Intrinsics.checkNotNullParameter(cameraInfo, "cameraInfo");
        Intrinsics.checkNotNullParameter(targetQualities, "targetQualities");
        Intrinsics.checkNotNullParameter(videoEncoderInfoFinder, "videoEncoderInfoFinder");
        this.f24638a = cameraInfo;
        this.f24639b = targetQualities;
        this.f24640c = videoEncoderInfoFinder;
        this.f24641d = j.lazy(new Function0() { // from class: f3.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return b.o(this.f24637a);
            }
        });
        this.f24642e = new LinkedHashMap();
    }

    public static /* synthetic */ w1.a c(b bVar, int i10, String str, int i11, int i12, int i13, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i10 = 3;
        }
        if ((i15 & 2) != 0) {
            str = DEFAULT_AUDIO_MIME_TYPE;
        }
        if ((i15 & 4) != 0) {
            i11 = DEFAULT_AUDIO_BITRATE;
        }
        if ((i15 & 8) != 0) {
            i12 = DEFAULT_AUDIO_SAMPLE_RATE;
        }
        if ((i15 & 16) != 0) {
            i13 = 1;
        }
        if ((i15 & 32) != 0) {
            i14 = 2;
        }
        int i16 = i13;
        int i17 = i14;
        return bVar.b(i10, str, i11, i12, i16, i17);
    }

    public static /* synthetic */ w1 e(b bVar, int i10, int i11, w1.c cVar, w1.a aVar, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 60;
        }
        if ((i12 & 2) != 0) {
            i11 = 2;
        }
        return bVar.d(i10, i11, cVar, aVar);
    }

    public static /* synthetic */ w1.c g(b bVar, int i10, String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, Object obj) {
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        String str2;
        b bVar2;
        if ((i19 & 1) != 0) {
            i10 = 2;
        }
        if ((i19 & 2) != 0) {
            str = DEFAULT_VIDEO_MIME_TYPE;
        }
        if ((i19 & 32) != 0) {
            i14 = 30;
        }
        if ((i19 & 64) != 0) {
            i15 = -1;
        }
        if ((i19 & 128) != 0) {
            i16 = 8;
        }
        if ((i19 & 256) != 0) {
            i17 = 0;
        }
        if ((i19 & 512) != 0) {
            i20 = 0;
            i23 = i16;
            i21 = i17;
            i25 = i14;
            i22 = i15;
            i27 = i12;
            i24 = i13;
            str2 = str;
            i26 = i11;
            bVar2 = bVar;
            i28 = i10;
        } else {
            i20 = i18;
            i21 = i17;
            i22 = i15;
            i23 = i16;
            i24 = i13;
            i25 = i14;
            i26 = i11;
            i27 = i12;
            i28 = i10;
            str2 = str;
            bVar2 = bVar;
        }
        return bVar2.f(i28, str2, i26, i27, i24, i25, i22, i23, i21, i20);
    }

    public static final List o(b bVar) {
        return bVar.f24638a.getSupportedResolutions(34);
    }

    public final w1.a b(int i10, String str, int i11, int i12, int i13, int i14) {
        w1.a aVarCreate = w1.a.create(i10, str, i11, i12, i13, i14);
        Intrinsics.checkNotNullExpressionValue(aVarCreate, "create(...)");
        return aVarCreate;
    }

    public final w1 d(int i10, int i11, w1.c cVar, w1.a aVar) {
        w1.b bVarCreate = w1.b.create(i10, i11, e0.listOf(aVar), e0.listOf(cVar));
        Intrinsics.checkNotNullExpressionValue(bVarCreate, "create(...)");
        return bVarCreate;
    }

    public final w1.c f(int i10, String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        w1.c cVarCreate = w1.c.create(i10, str, i13, i14, i11, i12, i15, i16, i17, i18);
        Intrinsics.checkNotNullExpressionValue(cVarCreate, "create(...)");
        return cVarCreate;
    }

    @Override // androidx.camera.core.impl.u1
    public w1 getAll(int i10) {
        return k(i10);
    }

    public final w.b h(List list, int i10) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            w wVar = (w) next;
            Intrinsics.checkNotNull(wVar, "null cannot be cast to non-null type androidx.camera.video.Quality.ConstantQuality");
            if (((w.b) wVar).getQualityValue(1) == i10) {
                break;
            }
        }
        if (next instanceof w.b) {
            return (w.b) next;
        }
        return null;
    }

    @Override // androidx.camera.core.impl.u1
    public boolean hasProfile(int i10) {
        return k(i10) != null;
    }

    public final w1 i(int i10) {
        w1.c cVarJ = j(i10);
        if (cVarJ == null) {
            return null;
        }
        return e(this, 0, 0, cVarJ, c(this, 0, null, 0, 0, 0, 0, 63, null), 3, null);
    }

    public final w1.c j(int i10) {
        w1.c cVarN;
        w.b bVarH = h(this.f24639b, i10);
        if (bVarH == null) {
            return null;
        }
        for (Size size : bVarH.getTypicalSizes()) {
            if (l().contains(size) && (cVarN = n(size.getWidth(), size.getHeight(), m(bVarH))) != null) {
                return cVarN;
            }
        }
        return null;
    }

    public final w1 k(int i10) {
        if (this.f24642e.containsKey(Integer.valueOf(i10))) {
            return (w1) this.f24642e.get(Integer.valueOf(i10));
        }
        w1 w1VarI = i(i10);
        this.f24642e.put(Integer.valueOf(i10), w1VarI);
        return w1VarI;
    }

    public final List l() {
        return (List) this.f24641d.getValue();
    }

    public final int m(w wVar) {
        if (Intrinsics.areEqual(wVar, w.UHD)) {
            return DEFAULT_VIDEO_BITRATE_UHD;
        }
        if (Intrinsics.areEqual(wVar, w.FHD)) {
            return DEFAULT_VIDEO_BITRATE_FHD;
        }
        if (Intrinsics.areEqual(wVar, w.HD)) {
            return DEFAULT_VIDEO_BITRATE_HD;
        }
        if (Intrinsics.areEqual(wVar, w.SD)) {
            return DEFAULT_VIDEO_BITRATE_SD;
        }
        throw new IllegalArgumentException("Undefined bitrate for quality: " + wVar);
    }

    public final w1.c n(int i10, int i11, int i12) {
        w1.c cVarG = g(this, 0, null, i10, i11, i12, 0, 0, 0, 0, 0, 995, null);
        r1 r1VarFind = this.f24640c.find(cVarG.getMediaType());
        if (r1VarFind == null || !r1VarFind.isSizeSupportedAllowSwapping(i10, i11)) {
            return null;
        }
        Integer num = (Integer) r1VarFind.getSupportedBitrateRange().clamp(Integer.valueOf(i12));
        if (num != null && num.intValue() == i12) {
            return cVarG;
        }
        Intrinsics.checkNotNull(num);
        return g(this, 0, null, i10, i11, num.intValue(), 0, 0, 0, 0, 0, 995, null);
    }
}
