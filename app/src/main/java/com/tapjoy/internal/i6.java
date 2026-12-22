package com.tapjoy.internal;

import java.io.Closeable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public final class i6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f22797a = Logger.getLogger(i6.class.getName());

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e10) {
                try {
                    f22797a.log(Level.WARNING, "IOException thrown while closing Closeable.", (Throwable) e10);
                } catch (IOException e11) {
                    f22797a.log(Level.SEVERE, "IOException should not have been thrown.", (Throwable) e11);
                }
            }
        }
    }
}
