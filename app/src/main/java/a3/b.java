package a3;

import android.util.Rational;
import androidx.camera.core.e2;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.v1;
import androidx.camera.core.impl.w1;
import androidx.camera.video.internal.encoder.r1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b implements u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u1 f125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r1.a f126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f127c = new HashMap();

    public b(u1 u1Var, r1.a aVar) {
        this.f125a = u1Var;
        this.f126b = aVar;
    }

    public static int b(int i10) {
        if (i10 == 0 || i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            return 5;
        }
        throw new IllegalArgumentException("Unexpected HDR format: " + i10);
    }

    public static String c(int i10) {
        return v1.c(i10);
    }

    public static int d(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return 2;
        }
        if (i10 == 2) {
            return 4096;
        }
        if (i10 == 3) {
            return 8192;
        }
        if (i10 == 4) {
            return -1;
        }
        throw new IllegalArgumentException("Unexpected HDR format: " + i10);
    }

    public static w1.c e(w1.c cVar, int i10, int i11) {
        if (cVar == null) {
            return null;
        }
        int codec = cVar.getCodec();
        String mediaType = cVar.getMediaType();
        int profile = cVar.getProfile();
        if (i10 != cVar.getHdrFormat()) {
            codec = b(i10);
            mediaType = c(codec);
            profile = d(i10);
        }
        return w1.c.create(codec, mediaType, h(cVar.getBitrate(), i11, cVar.getBitDepth()), cVar.getFrameRate(), cVar.getWidth(), cVar.getHeight(), profile, i11, cVar.getChromaSubsampling(), i10);
    }

    private w1 f(int i10) {
        if (this.f127c.containsKey(Integer.valueOf(i10))) {
            return (w1) this.f127c.get(Integer.valueOf(i10));
        }
        if (!this.f125a.hasProfile(i10)) {
            return null;
        }
        w1 w1VarA = a(this.f125a.getAll(i10), 1, 10);
        this.f127c.put(Integer.valueOf(i10), w1VarA);
        return w1VarA;
    }

    public static w1.c g(w1.c cVar, int i10) {
        return w1.c.create(cVar.getCodec(), cVar.getMediaType(), i10, cVar.getFrameRate(), cVar.getWidth(), cVar.getHeight(), cVar.getProfile(), cVar.getBitDepth(), cVar.getChromaSubsampling(), cVar.getHdrFormat());
    }

    public static int h(int i10, int i11, int i12) {
        if (i11 == i12) {
            return i10;
        }
        int iDoubleValue = (int) (((double) i10) * new Rational(i11, i12).doubleValue());
        if (e2.isDebugEnabled("BackupHdrProfileEncoderProfilesProvider")) {
            e2.d("BackupHdrProfileEncoderProfilesProvider", String.format("Base Bitrate(%dbps) * Bit Depth Ratio (%d / %d) = %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(iDoubleValue)));
        }
        return iDoubleValue;
    }

    public static w1.c i(w1.c cVar, r1.a aVar) {
        r1 r1VarFind;
        if (cVar == null || (r1VarFind = aVar.find(cVar.getMediaType())) == null || !r1VarFind.isSizeSupportedAllowSwapping(cVar.getWidth(), cVar.getHeight())) {
            return null;
        }
        int bitrate = cVar.getBitrate();
        int iIntValue = ((Integer) r1VarFind.getSupportedBitrateRange().clamp(Integer.valueOf(bitrate))).intValue();
        return iIntValue == bitrate ? cVar : g(cVar, iIntValue);
    }

    public final w1 a(w1 w1Var, int i10, int i11) {
        w1.c next;
        if (w1Var == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(w1Var.getVideoProfiles());
        Iterator<w1.c> it = w1Var.getVideoProfiles().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next.getHdrFormat() == 0) {
                break;
            }
        }
        w1.c cVarI = i(e(next, i10, i11), this.f126b);
        if (cVarI != null) {
            arrayList.add(cVarI);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return w1.b.create(w1Var.getDefaultDurationSeconds(), w1Var.getRecommendedFileFormat(), w1Var.getAudioProfiles(), arrayList);
    }

    @Override // androidx.camera.core.impl.u1
    public w1 getAll(int i10) {
        return f(i10);
    }

    @Override // androidx.camera.core.impl.u1
    public boolean hasProfile(int i10) {
        return this.f125a.hasProfile(i10) && f(i10) != null;
    }
}
