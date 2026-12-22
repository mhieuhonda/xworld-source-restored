package androidx.camera.core.impl;

import androidx.camera.core.impl.w1;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class v1 {
    public static String a(int i10) {
        switch (i10) {
            case 1:
                return "audio/3gpp";
            case 2:
                return "audio/amr-wb";
            case 3:
            case 4:
            case 5:
                return f3.b.DEFAULT_AUDIO_MIME_TYPE;
            case 6:
                return "audio/vorbis";
            case 7:
                return "audio/opus";
            default:
                return w1.a.MEDIA_TYPE_NONE;
        }
    }

    public static int b(int i10) {
        if (i10 == 3) {
            return 2;
        }
        if (i10 != 4) {
            return i10 != 5 ? -1 : 39;
        }
        return 5;
    }

    public static String c(int i10) {
        switch (i10) {
            case 1:
                return "video/3gpp";
            case 2:
                return f3.b.DEFAULT_VIDEO_MIME_TYPE;
            case 3:
                return "video/mp4v-es";
            case 4:
                return "video/x-vnd.on2.vp8";
            case 5:
                return "video/hevc";
            case 6:
                return "video/x-vnd.on2.vp9";
            case 7:
                return "video/dolby-vision";
            case 8:
                return "video/av01";
            default:
                return w1.c.MEDIA_TYPE_NONE;
        }
    }
}
