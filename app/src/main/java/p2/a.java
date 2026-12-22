package p2;

import android.media.Image;
import android.media.ImageWriter;
import android.os.Build;
import android.view.Surface;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static void close(ImageWriter imageWriter) {
        d.c(imageWriter);
    }

    public static Image dequeueInputImage(ImageWriter imageWriter) {
        return d.d(imageWriter);
    }

    public static ImageWriter newInstance(Surface surface, int i10, int i11) {
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 29) {
            return f.a(surface, i10, i11);
        }
        if (i12 >= 26) {
            return e.a(surface, i10, i11);
        }
        throw new RuntimeException("Unable to call newInstance(Surface, int, int) on API " + i12 + ". Version 26 or higher required.");
    }

    public static void queueInputImage(ImageWriter imageWriter, Image image) {
        d.f(imageWriter, image);
    }

    public static void setOnImageReleasedListener(ImageWriter imageWriter, ImageWriter.OnImageReleasedListener onImageReleasedListener, Executor executor) {
        d.g(imageWriter, onImageReleasedListener, executor);
    }

    public static ImageWriter newInstance(Surface surface, int i10) {
        return d.e(surface, i10);
    }
}
