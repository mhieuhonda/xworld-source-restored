package e3;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.w1;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static w1.c deriveVideoProfile(w1.c cVar, Size size, Range<Integer> range) {
        return w1.c.create(cVar.getCodec(), cVar.getMediaType(), d3.d.scaleAndClampBitrate(cVar.getBitrate(), cVar.getBitDepth(), cVar.getBitDepth(), cVar.getFrameRate(), cVar.getFrameRate(), size.getWidth(), cVar.getWidth(), size.getHeight(), cVar.getHeight(), range), cVar.getFrameRate(), size.getWidth(), size.getHeight(), cVar.getProfile(), cVar.getBitDepth(), cVar.getChromaSubsampling(), cVar.getHdrFormat());
    }

    public static w1.c getFirstVideoProfile(w1 w1Var) {
        if (w1Var == null || w1Var.getVideoProfiles().isEmpty()) {
            return null;
        }
        return w1Var.getVideoProfiles().get(0);
    }
}
