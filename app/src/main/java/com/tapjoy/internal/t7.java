package com.tapjoy.internal;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes6.dex */
public class t7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ URL f23194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InputStream f23195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f23196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u7 f23197d;

    public t7(u7 u7Var, URL url, InputStream inputStream, long j10) {
        this.f23197d = u7Var;
        this.f23194a = url;
        this.f23195b = inputStream;
        this.f23196c = j10;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            File fileCreateTempFile = File.createTempFile("tj_", null, this.f23197d.b());
            if (fileCreateTempFile == null) {
                return;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            a.a(this.f23195b, (OutputStream) fileOutputStream);
            fileOutputStream.close();
            long j10 = this.f23196c;
            if (j10 > 604800) {
                j10 = 604800;
            }
            long jA = (j10 * 1000) + p.a();
            synchronized (this.f23197d) {
                try {
                    String strB = this.f23197d.b(this.f23194a);
                    if (fileCreateTempFile.renameTo(this.f23197d.a(strB))) {
                        this.f23197d.f23240b.edit().putLong(strB, jA).commit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (FileNotFoundException | IOException unused) {
        }
    }
}
