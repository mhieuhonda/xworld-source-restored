package d3;

import a3.h;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.e2;
import androidx.camera.core.impl.Timebase;
import androidx.camera.core.impl.w1;
import androidx.camera.core.p0;
import androidx.camera.video.b2;
import androidx.camera.video.internal.compat.quirk.MediaCodecDefaultDataSpaceQuirk;
import androidx.camera.video.internal.encoder.o1;
import androidx.camera.video.internal.encoder.p1;
import androidx.camera.video.r;
import androidx.core.util.i;
import d3.g;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final int VIDEO_FRAME_RATE_FIXED_DEFAULT = 30;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f23845a;

    static {
        HashMap map = new HashMap();
        f23845a = map;
        HashMap map2 = new HashMap();
        p1 p1Var = p1.ENCODER_DATA_SPACE_UNSPECIFIED;
        map2.put(1, p1Var);
        p1 p1Var2 = p1.ENCODER_DATA_SPACE_BT2020_HLG;
        map2.put(2, p1Var2);
        p1 p1Var3 = p1.ENCODER_DATA_SPACE_BT2020_PQ;
        map2.put(4096, p1Var3);
        map2.put(8192, p1Var3);
        HashMap map3 = new HashMap();
        map3.put(1, p1Var);
        map3.put(2, p1Var2);
        map3.put(4096, p1Var3);
        map3.put(8192, p1Var3);
        HashMap map4 = new HashMap();
        map4.put(1, p1Var);
        map4.put(4, p1Var2);
        map4.put(4096, p1Var3);
        map4.put(16384, p1Var3);
        map4.put(2, p1Var);
        map4.put(8, p1Var2);
        map4.put(8192, p1Var3);
        map4.put(32768, p1Var3);
        HashMap map5 = new HashMap();
        map5.put(256, p1Var2);
        map5.put(512, p1.ENCODER_DATA_SPACE_BT709);
        map.put("video/hevc", map2);
        map.put("video/av01", map3);
        map.put("video/x-vnd.on2.vp9", map4);
        map.put("video/dolby-vision", map5);
    }

    public static String a(p0 p0Var) {
        int encoding = p0Var.getEncoding();
        if (encoding == 1) {
            return f3.b.DEFAULT_VIDEO_MIME_TYPE;
        }
        if (encoding == 3 || encoding == 4 || encoding == 5) {
            return "video/hevc";
        }
        if (encoding == 6) {
            return "video/dolby-vision";
        }
        throw new UnsupportedOperationException("Unsupported dynamic range: " + p0Var + "\nNo supported default mime type available.");
    }

    public static b b(b2 b2Var, Range range) {
        Range<Integer> range2 = SurfaceRequest.FRAME_RATE_RANGE_UNSPECIFIED;
        int iIntValue = range2.equals(range) ? 30 : ((Integer) range.getUpper()).intValue();
        int encodeFrameRate = b2Var.getEncodeFrameRate() != 0 ? b2Var.getEncodeFrameRate() : iIntValue;
        Locale locale = Locale.ENGLISH;
        Integer numValueOf = Integer.valueOf(iIntValue);
        Integer numValueOf2 = Integer.valueOf(encodeFrameRate);
        boolean zEquals = range2.equals(range);
        Object obj = range;
        if (zEquals) {
            obj = "<UNSPECIFIED>";
        }
        e2.d("VideoConfigUtil", String.format(locale, "Resolved capture/encode frame rate %dfps/%dfps, [Expected operating range: %s]", numValueOf, numValueOf2, obj));
        return new b(iIntValue, encodeFrameRate);
    }

    public static p1 mimeAndProfileToEncoderDataSpace(String str, int i10) {
        p1 p1Var;
        Map map = (Map) f23845a.get(str);
        if (map != null && (p1Var = (p1) map.get(Integer.valueOf(i10))) != null) {
            return p1Var;
        }
        e2.w("VideoConfigUtil", String.format("Unsupported mime type %s or profile level %d. Data space is unspecified.", str, Integer.valueOf(i10)));
        return p1.ENCODER_DATA_SPACE_UNSPECIFIED;
    }

    public static o1 resolveVideoEncoderConfig(g gVar, Timebase timebase, b2 b2Var, Size size, p0 p0Var, Range<Integer> range) {
        w1.c compatibleVideoProfile = gVar.getCompatibleVideoProfile();
        return (o1) (compatibleVideoProfile != null ? new f(gVar.getMimeType(), timebase, b2Var, size, compatibleVideoProfile, p0Var, range) : new e(gVar.getMimeType(), timebase, b2Var, size, p0Var, range)).get();
    }

    public static g resolveVideoMimeInfo(r rVar, p0 p0Var, h hVar) {
        i.checkState(p0Var.isFullySpecified(), "Dynamic range must be a fully specified dynamic range [provided dynamic range: " + p0Var + "]");
        String strOutputFormatToVideoMime = r.outputFormatToVideoMime(rVar.getOutputFormat());
        if (hVar != null) {
            Set<Integer> setDynamicRangeToVideoProfileHdrFormats = e3.b.dynamicRangeToVideoProfileHdrFormats(p0Var);
            Set<Integer> setDynamicRangeToVideoProfileBitDepth = e3.b.dynamicRangeToVideoProfileBitDepth(p0Var);
            for (w1.c cVar : hVar.getVideoProfiles()) {
                if (setDynamicRangeToVideoProfileHdrFormats.contains(Integer.valueOf(cVar.getHdrFormat())) && setDynamicRangeToVideoProfileBitDepth.contains(Integer.valueOf(cVar.getBitDepth()))) {
                    String mediaType = cVar.getMediaType();
                    if (Objects.equals(strOutputFormatToVideoMime, mediaType)) {
                        e2.d("VideoConfigUtil", "MediaSpec video mime matches EncoderProfiles. Using EncoderProfiles to derive VIDEO settings [mime type: " + strOutputFormatToVideoMime + "]");
                    } else if (rVar.getOutputFormat() == -1) {
                        e2.d("VideoConfigUtil", "MediaSpec contains OUTPUT_FORMAT_AUTO. Using CamcorderProfile to derive VIDEO settings [mime type: " + strOutputFormatToVideoMime + ", dynamic range: " + p0Var + "]");
                    }
                    strOutputFormatToVideoMime = mediaType;
                    break;
                }
            }
            cVar = null;
        } else {
            cVar = null;
        }
        if (cVar == null) {
            if (rVar.getOutputFormat() == -1) {
                strOutputFormatToVideoMime = a(p0Var);
            }
            if (hVar == null) {
                e2.d("VideoConfigUtil", "No EncoderProfiles present. May rely on fallback defaults to derive VIDEO settings [chosen mime type: " + strOutputFormatToVideoMime + ", dynamic range: " + p0Var + "]");
            } else {
                e2.d("VideoConfigUtil", "No video EncoderProfile is compatible with requested output format and dynamic range. May rely on fallback defaults to derive VIDEO settings [chosen mime type: " + strOutputFormatToVideoMime + ", dynamic range: " + p0Var + "]");
            }
        }
        g.a aVarBuilder = g.builder(strOutputFormatToVideoMime);
        if (cVar != null) {
            aVarBuilder.setCompatibleVideoProfile(cVar);
        }
        return aVarBuilder.build();
    }

    public static int scaleAndClampBitrate(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, Range<Integer> range) {
        char c10;
        String string;
        int iDoubleValue = (int) (((double) i10) * new Rational(i11, i12).doubleValue() * new Rational(i13, i14).doubleValue() * new Rational(i15, i16).doubleValue() * new Rational(i17, i18).doubleValue());
        if (e2.isDebugEnabled("VideoConfigUtil")) {
            c10 = 1;
            string = String.format("Base Bitrate(%dbps) * Bit Depth Ratio (%d / %d) * Frame Rate Ratio(%d / %d) * Width Ratio(%d / %d) * Height Ratio(%d / %d) = %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(iDoubleValue));
        } else {
            c10 = 1;
            string = "";
        }
        if (!b2.BITRATE_RANGE_AUTO.equals(range)) {
            Integer num = (Integer) range.clamp(Integer.valueOf(iDoubleValue));
            int iIntValue = num.intValue();
            if (e2.isDebugEnabled("VideoConfigUtil")) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                Object[] objArr = new Object[2];
                objArr[0] = range;
                objArr[c10] = num;
                sb2.append(String.format("\nClamped to range %s -> %dbps", objArr));
                string = sb2.toString();
            }
            iDoubleValue = iIntValue;
        }
        e2.d("VideoConfigUtil", string);
        return iDoubleValue;
    }

    public static o1 workaroundDataSpaceIfRequired(o1 o1Var, boolean z10) {
        if (o1Var.getDataSpace() != p1.ENCODER_DATA_SPACE_UNSPECIFIED) {
            return o1Var;
        }
        MediaCodecDefaultDataSpaceQuirk mediaCodecDefaultDataSpaceQuirk = (MediaCodecDefaultDataSpaceQuirk) c3.c.get(MediaCodecDefaultDataSpaceQuirk.class);
        if (!z10 || mediaCodecDefaultDataSpaceQuirk == null) {
            return o1Var;
        }
        return o1Var.toBuilder().setDataSpace(mediaCodecDefaultDataSpaceQuirk.getSuggestedDataSpace()).build();
    }
}
