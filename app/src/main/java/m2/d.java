package m2;

import android.media.CamcorderProfile;
import androidx.camera.core.impl.v1;
import androidx.camera.core.impl.w1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static List a(CamcorderProfile camcorderProfile) {
        ArrayList arrayList = new ArrayList();
        int i10 = camcorderProfile.audioCodec;
        arrayList.add(w1.a.create(i10, v1.a(i10), camcorderProfile.audioBitRate, camcorderProfile.audioSampleRate, camcorderProfile.audioChannels, v1.b(camcorderProfile.audioCodec)));
        return arrayList;
    }

    public static List b(CamcorderProfile camcorderProfile) {
        ArrayList arrayList = new ArrayList();
        int i10 = camcorderProfile.videoCodec;
        arrayList.add(w1.c.create(i10, v1.c(i10), camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
        return arrayList;
    }

    public static w1 from(CamcorderProfile camcorderProfile) {
        return w1.b.create(camcorderProfile.duration, camcorderProfile.fileFormat, a(camcorderProfile), b(camcorderProfile));
    }
}
