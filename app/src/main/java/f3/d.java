package f3;

import android.util.Size;
import androidx.camera.core.impl.g3;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.w1;
import androidx.camera.video.internal.compat.quirk.StretchedVideoResolutionQuirk;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d implements u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u1 f24645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g3 f24646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f24647c = new HashMap();

    public d(u1 u1Var, g3 g3Var) {
        this.f24645a = u1Var;
        this.f24646b = g3Var;
    }

    public static w1.c b(w1.c cVar, Size size) {
        return w1.c.create(cVar.getCodec(), cVar.getMediaType(), cVar.getBitrate(), cVar.getFrameRate(), size.getWidth(), size.getHeight(), cVar.getProfile(), cVar.getBitDepth(), cVar.getChromaSubsampling(), cVar.getHdrFormat());
    }

    private w1 d(int i10) {
        w1 w1VarA;
        if (this.f24647c.containsKey(Integer.valueOf(i10))) {
            return (w1) this.f24647c.get(Integer.valueOf(i10));
        }
        if (this.f24645a.hasProfile(i10)) {
            w1 all = this.f24645a.getAll(i10);
            Objects.requireNonNull(all);
            w1VarA = all;
            Size sizeC = c(i10);
            if (sizeC != null) {
                w1VarA = a(w1VarA, sizeC);
            }
        } else {
            w1VarA = null;
        }
        this.f24647c.put(Integer.valueOf(i10), w1VarA);
        return w1VarA;
    }

    public final w1 a(w1 w1Var, Size size) {
        ArrayList arrayList = new ArrayList();
        Iterator<w1.c> it = w1Var.getVideoProfiles().iterator();
        while (it.hasNext()) {
            arrayList.add(b(it.next(), size));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return w1.b.create(w1Var.getDefaultDurationSeconds(), w1Var.getRecommendedFileFormat(), w1Var.getAudioProfiles(), arrayList);
    }

    public final Size c(int i10) {
        for (StretchedVideoResolutionQuirk stretchedVideoResolutionQuirk : this.f24646b.getAll(StretchedVideoResolutionQuirk.class)) {
            if (stretchedVideoResolutionQuirk != null) {
                return stretchedVideoResolutionQuirk.getAlternativeResolution(i10);
            }
        }
        return null;
    }

    @Override // androidx.camera.core.impl.u1
    public w1 getAll(int i10) {
        return d(i10);
    }

    @Override // androidx.camera.core.impl.u1
    public boolean hasProfile(int i10) {
        return this.f24645a.hasProfile(i10) && d(i10) != null;
    }
}
