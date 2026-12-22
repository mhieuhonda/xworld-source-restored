package androidx.camera.core.impl;

import android.util.Size;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface w1 {
    public static final int CODEC_PROFILE_NONE = -1;

    public static abstract class a {
        public static final String MEDIA_TYPE_NONE = "audio/none";

        public static a create(int i10, String str, int i11, int i12, int i13, int i14) {
            return new j(i10, str, i11, i12, i13, i14);
        }

        public abstract int getBitrate();

        public abstract int getChannels();

        public abstract int getCodec();

        public abstract String getMediaType();

        public abstract int getProfile();

        public abstract int getSampleRate();
    }

    public static abstract class b implements w1 {
        public static b create(int i10, int i11, List<a> list, List<c> list2) {
            return new k(i10, i11, DesugarCollections.unmodifiableList(new ArrayList(list)), DesugarCollections.unmodifiableList(new ArrayList(list2)));
        }

        @Override // androidx.camera.core.impl.w1
        public abstract /* synthetic */ List getAudioProfiles();

        @Override // androidx.camera.core.impl.w1
        public abstract /* synthetic */ int getDefaultDurationSeconds();

        @Override // androidx.camera.core.impl.w1
        public abstract /* synthetic */ int getRecommendedFileFormat();

        @Override // androidx.camera.core.impl.w1
        public abstract /* synthetic */ List getVideoProfiles();
    }

    public static abstract class c {
        public static final int BIT_DEPTH_10 = 10;
        public static final int BIT_DEPTH_8 = 8;
        public static final String MEDIA_TYPE_NONE = "video/none";

        public static c create(int i10, String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            return new l(i10, str, i11, i12, i13, i14, i15, i16, i17, i18);
        }

        public abstract int getBitDepth();

        public abstract int getBitrate();

        public abstract int getChromaSubsampling();

        public abstract int getCodec();

        public abstract int getFrameRate();

        public abstract int getHdrFormat();

        public abstract int getHeight();

        public abstract String getMediaType();

        public abstract int getProfile();

        public Size getResolution() {
            return new Size(getWidth(), getHeight());
        }

        public abstract int getWidth();
    }

    List<a> getAudioProfiles();

    int getDefaultDurationSeconds();

    int getRecommendedFileFormat();

    List<c> getVideoProfiles();
}
