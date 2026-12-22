package kotlin.io;

import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {
    public static final void closeFinally(Closeable closeable, Throwable th2) throws IllegalAccessException, IOException, InvocationTargetException {
        if (closeable != null) {
            if (th2 == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th3) {
                kotlin.e.addSuppressed(th2, th3);
            }
        }
    }
}
