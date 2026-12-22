package p2;

import android.media.ImageWriter;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Method f37443a;

    static {
        try {
            Class cls = Integer.TYPE;
            f37443a = ImageWriter.class.getMethod("newInstance", Surface.class, cls, cls);
        } catch (NoSuchMethodException e10) {
            Log.i("ImageWriterCompatApi26", "Unable to initialize via reflection.", e10);
        }
    }

    public static ImageWriter a(Surface surface, int i10, int i11) {
        Throwable th2 = null;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                try {
                    return (ImageWriter) androidx.core.util.i.checkNotNull(f37443a.invoke(null, surface, Integer.valueOf(i10), Integer.valueOf(i11)));
                } catch (InvocationTargetException e10) {
                    e = e10;
                    th2 = e;
                    throw new RuntimeException("Unable to invoke newInstance(Surface, int, int) via reflection.", th2);
                }
            } catch (IllegalAccessException | InvocationTargetException e11) {
                e = e11;
            }
        }
        throw new RuntimeException("Unable to invoke newInstance(Surface, int, int) via reflection.", th2);
    }
}
