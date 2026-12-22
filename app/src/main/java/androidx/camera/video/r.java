package androidx.camera.video;

import androidx.camera.video.a;
import androidx.camera.video.b2;
import androidx.camera.video.f;
import j$.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public static final int OUTPUT_FORMAT_AUTO = -1;
    public static final int OUTPUT_FORMAT_MPEG_4 = 0;
    public static final int OUTPUT_FORMAT_WEBM = 1;

    public static abstract class a {
        public abstract androidx.camera.video.a a();

        public abstract b2 b();

        public abstract r build();

        public a configureAudio(androidx.core.util.b bVar) {
            a.AbstractC0025a builder = a().toBuilder();
            bVar.accept(builder);
            setAudioSpec(builder.build());
            return this;
        }

        public a configureVideo(androidx.core.util.b bVar) {
            b2.a builder = b().toBuilder();
            bVar.accept(builder);
            setVideoSpec(builder.build());
            return this;
        }

        public abstract a setAudioSpec(androidx.camera.video.a aVar);

        public abstract a setOutputFormat(int i10);

        public abstract a setVideoSpec(b2 b2Var);
    }

    public static int a(int i10) {
        return i10 != 1 ? 0 : 1;
    }

    public static a builder() {
        return new f.b().setOutputFormat(-1).setAudioSpec(androidx.camera.video.a.builder().build()).setVideoSpec(b2.builder().build());
    }

    public static String outputFormatToAudioMime(int i10) {
        return i10 != 1 ? f3.b.DEFAULT_AUDIO_MIME_TYPE : "audio/vorbis";
    }

    public static int outputFormatToAudioProfile(int i10) {
        return Objects.equals(outputFormatToAudioMime(i10), f3.b.DEFAULT_AUDIO_MIME_TYPE) ? 2 : -1;
    }

    public static String outputFormatToVideoMime(int i10) {
        return i10 != 1 ? f3.b.DEFAULT_VIDEO_MIME_TYPE : "video/x-vnd.on2.vp8";
    }

    public abstract androidx.camera.video.a getAudioSpec();

    public abstract int getOutputFormat();

    public abstract b2 getVideoSpec();

    public abstract a toBuilder();
}
