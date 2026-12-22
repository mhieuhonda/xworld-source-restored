package net.zetetic.database.sqlcipher;

import android.util.Log;

/* JADX INFO: loaded from: classes7.dex */
public final class CloseGuard {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CloseGuard f33805b = new CloseGuard();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f33806c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile Reporter f33807d = new DefaultReporter();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f33808a;

    public static final class DefaultReporter implements Reporter {
        public DefaultReporter() {
        }

        @Override // net.zetetic.database.sqlcipher.CloseGuard.Reporter
        public void report(String str, Throwable th2) {
            Log.w(str, th2);
        }
    }

    public interface Reporter {
        void report(String str, Throwable th2);
    }

    public static CloseGuard get() {
        return !f33806c ? f33805b : new CloseGuard();
    }

    public static Reporter getReporter() {
        return f33807d;
    }

    public static void setEnabled(boolean z10) {
        f33806c = z10;
    }

    public static void setReporter(Reporter reporter) {
        if (reporter == null) {
            throw new NullPointerException("reporter == null");
        }
        f33807d = reporter;
    }

    public void close() {
        this.f33808a = null;
    }

    public void open(String str) {
        if (str == null) {
            throw new NullPointerException("closer == null");
        }
        if (this == f33805b || !f33806c) {
            return;
        }
        this.f33808a = new Throwable("Explicit termination method '" + str + "' not called");
    }

    public void warnIfOpen() {
        if (this.f33808a == null || !f33806c) {
            return;
        }
        f33807d.report("A resource was acquired at attached stack trace but never released. See java.io.Closeable for information on avoiding resource leaks.", this.f33808a);
    }
}
