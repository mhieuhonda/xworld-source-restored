package a3;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.Build;
import android.text.TextUtils;
import androidx.camera.core.e2;
import androidx.camera.video.internal.encoder.o;
import androidx.core.util.i;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static void a(StringBuilder sb2, MediaCodecInfo.AudioCapabilities audioCapabilities, MediaFormat mediaFormat) {
        f(sb2, "[AudioCaps] getBitrateRange = " + audioCapabilities.getBitrateRange());
        f(sb2, "[AudioCaps] getMaxInputChannelCount = " + audioCapabilities.getMaxInputChannelCount());
        if (Build.VERSION.SDK_INT >= 31) {
            f(sb2, "[AudioCaps] getMinInputChannelCount = " + b3.e.getMinInputChannelCount(audioCapabilities));
            f(sb2, "[AudioCaps] getInputChannelCountRanges = " + Arrays.toString(b3.e.getInputChannelCountRanges(audioCapabilities)));
        }
        f(sb2, "[AudioCaps] getSupportedSampleRateRanges = " + Arrays.toString(audioCapabilities.getSupportedSampleRateRanges()));
        f(sb2, "[AudioCaps] getSupportedSampleRates = " + Arrays.toString(audioCapabilities.getSupportedSampleRates()));
        try {
            int integer = mediaFormat.getInteger("sample-rate");
            f(sb2, "[AudioCaps] isSampleRateSupported for " + integer + " = " + audioCapabilities.isSampleRateSupported(integer));
        } catch (IllegalArgumentException | NullPointerException unused) {
            f(sb2, "[AudioCaps] mediaFormat does not contain sample rate");
        }
    }

    public static void b(StringBuilder sb2, MediaCodecInfo.CodecCapabilities codecCapabilities, MediaFormat mediaFormat) {
        try {
            f(sb2, "[CodecCaps] isFormatSupported = " + codecCapabilities.isFormatSupported(mediaFormat));
        } catch (ClassCastException unused) {
            f(sb2, "[CodecCaps] isFormatSupported=false");
        }
        f(sb2, "[CodecCaps] getDefaultFormat = " + codecCapabilities.getDefaultFormat());
        if (codecCapabilities.profileLevels != null) {
            StringBuilder sb3 = new StringBuilder("[");
            ArrayList arrayList = new ArrayList();
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecCapabilities.profileLevels) {
                arrayList.add(h(codecProfileLevel));
            }
            sb3.append(TextUtils.join(", ", arrayList));
            sb3.append("]");
            f(sb2, "[CodecCaps] profileLevels = " + ((Object) sb3));
        }
        if (codecCapabilities.colorFormats != null) {
            f(sb2, "[CodecCaps] colorFormats = " + Arrays.toString(codecCapabilities.colorFormats));
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities != null) {
            d(sb2, videoCapabilities, mediaFormat);
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities != null) {
            a(sb2, audioCapabilities, mediaFormat);
        }
        MediaCodecInfo.EncoderCapabilities encoderCapabilities = codecCapabilities.getEncoderCapabilities();
        if (encoderCapabilities != null) {
            c(sb2, encoderCapabilities, mediaFormat);
        }
    }

    public static String byteBufferToHex(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return kotlinx.serialization.json.internal.b.NULL;
        }
        int iPosition = byteBuffer.position();
        try {
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            return bytesToHexString(bArr);
        } finally {
            byteBuffer.position(iPosition);
        }
    }

    public static String bytesToHexString(byte[] bArr) {
        if (bArr == null) {
            return kotlinx.serialization.json.internal.b.NULL;
        }
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            sb2.append(String.format("%02X ", Byte.valueOf(b10)));
        }
        return sb2.toString().trim();
    }

    public static void c(StringBuilder sb2, MediaCodecInfo.EncoderCapabilities encoderCapabilities, MediaFormat mediaFormat) {
        f(sb2, "[EncoderCaps] getComplexityRange = " + encoderCapabilities.getComplexityRange());
        if (Build.VERSION.SDK_INT >= 28) {
            f(sb2, "[EncoderCaps] getQualityRange = " + b3.c.getQualityRange(encoderCapabilities));
        }
        try {
            f(sb2, "[EncoderCaps] isBitrateModeSupported = " + encoderCapabilities.isBitrateModeSupported(mediaFormat.getInteger("bitrate-mode")));
        } catch (IllegalArgumentException | NullPointerException unused) {
            f(sb2, "[EncoderCaps] mediaFormat does not contain bitrate mode");
        }
    }

    public static void d(StringBuilder sb2, MediaCodecInfo.VideoCapabilities videoCapabilities, MediaFormat mediaFormat) {
        int integer;
        int integer2;
        boolean z10;
        f(sb2, "[VideoCaps] getBitrateRange = " + videoCapabilities.getBitrateRange());
        f(sb2, "[VideoCaps] getSupportedWidths = " + videoCapabilities.getSupportedWidths() + ", getWidthAlignment = " + videoCapabilities.getWidthAlignment());
        f(sb2, "[VideoCaps] getSupportedHeights = " + videoCapabilities.getSupportedHeights() + ", getHeightAlignment = " + videoCapabilities.getHeightAlignment());
        int i10 = 0;
        boolean z11 = true;
        try {
            integer = mediaFormat.getInteger("width");
            integer2 = mediaFormat.getInteger("height");
            i.checkArgument(integer > 0 && integer2 > 0);
            z10 = true;
        } catch (IllegalArgumentException | NullPointerException unused) {
            f(sb2, "[VideoCaps] mediaFormat does not contain valid width and height");
            integer = 0;
            integer2 = 0;
            z10 = false;
        }
        if (z10) {
            try {
                f(sb2, "[VideoCaps] getSupportedHeightsFor " + integer + " = " + videoCapabilities.getSupportedHeightsFor(integer));
            } catch (IllegalArgumentException unused2) {
                f(sb2, "[VideoCaps] could not getSupportedHeightsFor " + integer);
            }
            try {
                f(sb2, "[VideoCaps] getSupportedWidthsFor " + integer2 + " = " + videoCapabilities.getSupportedWidthsFor(integer2));
            } catch (IllegalArgumentException unused3) {
                f(sb2, "[VideoCaps] could not getSupportedWidthsFor " + integer2);
            }
            f(sb2, "[VideoCaps] isSizeSupported for " + integer + "x" + integer2 + " = " + videoCapabilities.isSizeSupported(integer, integer2));
        }
        f(sb2, "[VideoCaps] getSupportedFrameRates = " + videoCapabilities.getSupportedFrameRates());
        try {
            int integer3 = mediaFormat.getInteger("frame-rate");
            if (integer3 <= 0) {
                z11 = false;
            }
            i.checkArgument(z11);
            i10 = integer3;
        } catch (IllegalArgumentException | NullPointerException unused4) {
            f(sb2, "[VideoCaps] mediaFormat does not contain frame rate");
        }
        if (z10) {
            f(sb2, "[VideoCaps] getSupportedFrameRatesFor " + integer + "x" + integer2 + " = " + videoCapabilities.getSupportedFrameRatesFor(integer, integer2));
        }
        if (!z10 || i10 <= 0) {
            return;
        }
        f(sb2, "[VideoCaps] areSizeAndRateSupported for " + integer + "x" + integer2 + ", " + i10 + " = " + videoCapabilities.areSizeAndRateSupported(integer, integer2, i10));
    }

    public static String dumpCodecCapabilities(String str, MediaCodec mediaCodec, MediaFormat mediaFormat) {
        StringBuilder sb2 = new StringBuilder();
        try {
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodec.getCodecInfo().getCapabilitiesForType(str);
            i.checkArgument(capabilitiesForType != null);
            b(sb2, capabilitiesForType, mediaFormat);
        } catch (IllegalArgumentException unused) {
            f(sb2, "[" + mediaCodec.getName() + "] does not support mime " + str);
        }
        return sb2.toString();
    }

    public static String dumpMediaCodecListForFormat(MediaCodecList mediaCodecList, MediaFormat mediaFormat) {
        StringBuilder sb2 = new StringBuilder();
        f(sb2, "[Start] Dump MediaCodecList for mediaFormat " + mediaFormat);
        String string = mediaFormat.getString(IMediaFormat.KEY_MIME);
        for (MediaCodecInfo mediaCodecInfo : mediaCodecList.getCodecInfos()) {
            if (mediaCodecInfo.isEncoder()) {
                boolean z10 = true;
                try {
                    i.checkArgument(string != null);
                    MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(string);
                    if (capabilitiesForType == null) {
                        z10 = false;
                    }
                    i.checkArgument(z10);
                    f(sb2, "[Start] [" + mediaCodecInfo.getName() + "]");
                    b(sb2, capabilitiesForType, mediaFormat);
                    f(sb2, "[End] [" + mediaCodecInfo.getName() + "]");
                } catch (IllegalArgumentException unused) {
                    f(sb2, "[" + mediaCodecInfo.getName() + "] does not support mime " + string);
                }
            }
        }
        f(sb2, "[End] Dump MediaCodecList");
        String string2 = sb2.toString();
        g(string2);
        return string2;
    }

    public static String e(long j10) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long hours = timeUnit.toHours(j10);
        TimeUnit timeUnit2 = TimeUnit.HOURS;
        long minutes = timeUnit.toMinutes(j10 - timeUnit2.toMillis(hours));
        long millis = j10 - timeUnit2.toMillis(hours);
        TimeUnit timeUnit3 = TimeUnit.MINUTES;
        long seconds = timeUnit.toSeconds(millis - timeUnit3.toMillis(minutes));
        return String.format(Locale.US, "%02d:%02d:%02d.%03d", Long.valueOf(hours), Long.valueOf(minutes), Long.valueOf(seconds), Long.valueOf(((j10 - timeUnit2.toMillis(hours)) - timeUnit3.toMillis(minutes)) - TimeUnit.SECONDS.toMillis(seconds)));
    }

    public static void f(StringBuilder sb2, String str) {
        sb2.append(str);
        sb2.append(he.f.LINE_SEPARATOR_UNIX);
    }

    public static void g(String str) {
        if (e2.isInfoEnabled("DebugUtils")) {
            Scanner scanner = new Scanner(str);
            while (scanner.hasNextLine()) {
                e2.i("DebugUtils", scanner.nextLine());
            }
        }
    }

    public static String getCsdHex(MediaFormat mediaFormat) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{");
        sb2.append(o.KEY_CSD_0);
        sb2.append(" = ");
        sb2.append(byteBufferToHex(mediaFormat.getByteBuffer(o.KEY_CSD_0)));
        if (mediaFormat.containsKey(o.KEY_CSD_1)) {
            sb2.append(", ");
            sb2.append(o.KEY_CSD_1);
            sb2.append(" = ");
            sb2.append(byteBufferToHex(mediaFormat.getByteBuffer(o.KEY_CSD_1)));
        }
        if (mediaFormat.containsKey(o.KEY_CSD_2)) {
            sb2.append(", ");
            sb2.append(o.KEY_CSD_2);
            sb2.append(" = ");
            sb2.append(byteBufferToHex(mediaFormat.getByteBuffer(o.KEY_CSD_2)));
        }
        sb2.append("}");
        return sb2.toString();
    }

    public static String h(MediaCodecInfo.CodecProfileLevel codecProfileLevel) {
        return codecProfileLevel == null ? kotlinx.serialization.json.internal.b.NULL : String.format("{level=%d, profile=%d}", Integer.valueOf(codecProfileLevel.level), Integer.valueOf(codecProfileLevel.profile));
    }

    public static String readableBufferInfo(MediaCodec.BufferInfo bufferInfo) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Dump BufferInfo: " + bufferInfo.toString() + he.f.LINE_SEPARATOR_UNIX);
        sb2.append("\toffset: " + bufferInfo.offset + he.f.LINE_SEPARATOR_UNIX);
        sb2.append("\tsize: " + bufferInfo.size + he.f.LINE_SEPARATOR_UNIX);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("\tflag: ");
        sb3.append(bufferInfo.flags);
        sb2.append(sb3.toString());
        ArrayList arrayList = new ArrayList();
        if ((bufferInfo.flags & 4) != 0) {
            arrayList.add("EOS");
        }
        if ((bufferInfo.flags & 2) != 0) {
            arrayList.add("CODEC_CONFIG");
        }
        if ((bufferInfo.flags & 1) != 0) {
            arrayList.add("KEY_FRAME");
        }
        if ((bufferInfo.flags & 8) != 0) {
            arrayList.add("PARTIAL_FRAME");
        }
        if (!arrayList.isEmpty()) {
            sb2.append(" (");
            sb2.append(TextUtils.join(" | ", arrayList));
            sb2.append(")");
        }
        sb2.append(he.f.LINE_SEPARATOR_UNIX);
        sb2.append("\tpresentationTime: " + bufferInfo.presentationTimeUs + " (" + readableUs(bufferInfo.presentationTimeUs) + ")\n");
        return sb2.toString();
    }

    public static String readableMs(long j10) {
        return e(j10);
    }

    public static String readableUs(long j10) {
        return readableMs(TimeUnit.MICROSECONDS.toMillis(j10));
    }
}
