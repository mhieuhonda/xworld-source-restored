package androidx.camera.video.internal.compat.quirk;

import android.media.MediaFormat;
import android.os.Build;
import android.util.Size;
import androidx.camera.core.impl.c3;
import f3.b;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes.dex */
public class MediaCodecInfoReportIncorrectInfoQuirk implements c3 {
    public static final List<String> INCORRECT_FHD_PROFILE_MODEL_LIST = Arrays.asList("lg-k430", "redmi note 4", "m2003j15sc", "m2004j19c", "rmx3231", "v2117", "sm-a032f", "moto g(20)", "sm-a035m", "v2204", "23078pnd5g", "pht110", "23053rn02l", "rmx3710", "rmx3511", "v2207", "moto e20");

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaFormat f3726a;

        public a(MediaFormat mediaFormat) {
            this.f3726a = mediaFormat;
        }

        public final String a() {
            return this.f3726a.getString(IMediaFormat.KEY_MIME);
        }

        public boolean b() {
            return b.DEFAULT_VIDEO_MIME_TYPE.equalsIgnoreCase(a());
        }

        public boolean c() {
            return "video/mp4v-es".equalsIgnoreCase(a());
        }

        public boolean d(int i10, int i11) {
            return this.f3726a.getInteger("width") == i10 && this.f3726a.getInteger("height") == i11;
        }

        public boolean e() {
            String strA = a();
            return strA != null && strA.contains("video/");
        }
    }

    public static boolean a() {
        return INCORRECT_FHD_PROFILE_MODEL_LIST.contains(Build.MODEL.toLowerCase(Locale.US));
    }

    private static boolean b() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean c() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean d() {
        return "Nokia".equalsIgnoreCase(Build.BRAND) && "Nokia 1".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean e() {
        return "positivo".equalsIgnoreCase(Build.BRAND) && "twist 2 pro".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean f() {
        return "Redmi".equalsIgnoreCase(Build.BRAND) && "Redmi Note 8 Pro".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean g() {
        return "LGE".equalsIgnoreCase(Build.BRAND) && "LG-X230".equalsIgnoreCase(Build.MODEL);
    }

    public static Set<Size> getExtraSupportedSizes() {
        return a() ? Collections.singleton(new Size(1920, 1080)) : Collections.EMPTY_SET;
    }

    public static boolean h() {
        return "infinix".equalsIgnoreCase(Build.BRAND) && "infinix x650".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean i() {
        return d() || c() || h() || g() || b() || f() || e() || a();
    }

    public boolean isUnSupportMediaCodecInfo(MediaFormat mediaFormat) {
        a aVar = new a(mediaFormat);
        return (d() || c() || h() || g() || e()) ? aVar.c() : (b() || f()) ? aVar.e() && aVar.d(3840, 2160) : a() && aVar.b() && aVar.d(1920, 1080);
    }
}
