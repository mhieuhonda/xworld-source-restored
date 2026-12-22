package e3;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.util.LruCache;
import androidx.camera.video.internal.encoder.InvalidConfigException;
import androidx.camera.video.internal.encoder.o;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LruCache f24316a = new LruCache(10);

    public static MediaCodec a(String str) throws InvalidConfigException {
        try {
            return MediaCodec.createEncoderByType(str);
        } catch (IOException | IllegalArgumentException e10) {
            throw new InvalidConfigException(e10);
        }
    }

    public static MediaCodec createCodec(o oVar) throws InvalidConfigException {
        return a(oVar.getMimeType());
    }

    public static MediaCodecInfo findCodecAndGetCodecInfo(String str) throws Throwable {
        MediaCodecInfo mediaCodecInfo;
        MediaCodec mediaCodecA;
        LruCache lruCache = f24316a;
        synchronized (lruCache) {
            mediaCodecInfo = (MediaCodecInfo) lruCache.get(str);
        }
        if (mediaCodecInfo != null) {
            return mediaCodecInfo;
        }
        try {
            mediaCodecA = a(str);
            try {
                MediaCodecInfo codecInfo = mediaCodecA.getCodecInfo();
                synchronized (lruCache) {
                    lruCache.put(str, codecInfo);
                }
                mediaCodecA.release();
                return codecInfo;
            } catch (Throwable th2) {
                th = th2;
                if (mediaCodecA != null) {
                    mediaCodecA.release();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            mediaCodecA = null;
        }
    }
}
