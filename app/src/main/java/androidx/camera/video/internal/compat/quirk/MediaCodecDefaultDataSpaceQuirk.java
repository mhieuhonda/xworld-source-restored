package androidx.camera.video.internal.compat.quirk;

import androidx.camera.core.impl.c3;
import androidx.camera.video.internal.encoder.p1;

/* JADX INFO: loaded from: classes.dex */
public class MediaCodecDefaultDataSpaceQuirk implements c3 {
    public static boolean a() {
        return true;
    }

    public p1 getSuggestedDataSpace() {
        return p1.ENCODER_DATA_SPACE_SRGB;
    }
}
