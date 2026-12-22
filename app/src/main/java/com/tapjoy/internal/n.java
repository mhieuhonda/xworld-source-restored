package com.tapjoy.internal;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class n implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f22937a = new n();

    public class a implements p0<Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InputStream f22938a;

        public a(n nVar, InputStream inputStream) {
            this.f22938a = inputStream;
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            InputStream inputStream = this.f22938a;
            return inputStream instanceof q0 ? BitmapFactory.decodeStream(inputStream) : BitmapFactory.decodeStream(new q0(inputStream));
        }
    }

    @Override // com.tapjoy.internal.r0
    public void a(OutputStream outputStream, Object obj) {
        if (!((Bitmap) obj).compress(Bitmap.CompressFormat.PNG, 100, outputStream)) {
            throw new RuntimeException();
        }
    }

    @Override // com.tapjoy.internal.r0
    public Bitmap a(InputStream inputStream) {
        try {
            a aVar = new a(this, inputStream);
            int i10 = 1;
            while (true) {
                try {
                    return (Bitmap) aVar.call();
                } catch (OutOfMemoryError e10) {
                    if (i10 < 10) {
                        System.gc();
                        i10++;
                    } else {
                        throw e10;
                    }
                }
            }
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }
}
