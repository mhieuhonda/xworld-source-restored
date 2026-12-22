package com.tapjoy.internal;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class d7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f22526a;

    public d7(File file) {
        this.f22526a = file;
    }

    public synchronized boolean a() {
        if (b() != null) {
            return false;
        }
        try {
            c();
            return b() != null;
        } catch (IOException unused) {
            return false;
        }
    }

    public final String b() {
        if (!this.f22526a.exists()) {
            return null;
        }
        try {
            String strA = s0.a(this.f22526a);
            if (strA.length() > 0) {
                return strA;
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    public final void c() throws IOException {
        try {
            File file = this.f22526a;
            String string = UUID.randomUUID().toString();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, b0.f22378a);
                outputStreamWriter.write(string);
                outputStreamWriter.flush();
            } finally {
                i6.a(fileOutputStream);
            }
        } catch (IOException e10) {
            this.f22526a.delete();
            throw e10;
        }
    }
}
