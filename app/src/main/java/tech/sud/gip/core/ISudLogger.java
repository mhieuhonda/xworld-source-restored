package tech.sud.gip.core;

/* JADX INFO: loaded from: classes8.dex */
public interface ISudLogger {
    void log(int i10, String str, String str2);

    void log(int i10, String str, String str2, Throwable th2);

    void setLogLevel(int i10);
}
