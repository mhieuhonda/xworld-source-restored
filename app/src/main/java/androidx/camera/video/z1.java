package androidx.camera.video;

import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.Timebase;
import androidx.camera.core.impl.y2;
import androidx.camera.video.VideoOutput;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class z1 {
    public static h1 a(VideoOutput videoOutput, androidx.camera.core.y yVar, int i10) {
        return h1.EMPTY;
    }

    public static y2 b(VideoOutput videoOutput) {
        return androidx.camera.core.impl.l1.withValue(null);
    }

    public static y2 c(VideoOutput videoOutput) {
        return StreamInfo.f3528c;
    }

    public static y2 d(VideoOutput videoOutput) {
        return androidx.camera.core.impl.l1.withValue(Boolean.FALSE);
    }

    public static void f(VideoOutput videoOutput, SurfaceRequest surfaceRequest, Timebase timebase, boolean z10) {
        videoOutput.onSurfaceRequested(surfaceRequest);
    }

    public static void e(VideoOutput videoOutput, VideoOutput.SourceState sourceState) {
    }
}
