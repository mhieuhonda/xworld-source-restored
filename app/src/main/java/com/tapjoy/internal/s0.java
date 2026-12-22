package com.tapjoy.internal;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.CharBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
public final class s0 {
    public static String a(File file) {
        Charset charset = b0.f22378a;
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, charset);
            StringBuilder sb2 = new StringBuilder();
            CharBuffer charBufferAllocate = CharBuffer.allocate(2048);
            while (true) {
                int i10 = inputStreamReader.read(charBufferAllocate);
                if (i10 == -1) {
                    return sb2.toString();
                }
                charBufferAllocate.flip();
                sb2.append((CharSequence) charBufferAllocate, 0, i10);
            }
        } finally {
            i6.a(fileInputStream);
        }
    }
}
