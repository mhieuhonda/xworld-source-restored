package androidx.datastore.preferences.protobuf;

import java.nio.Buffer;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e0 {
    public static void a(Buffer buffer) {
        buffer.clear();
    }

    public static void b(Buffer buffer, int i10) {
        buffer.limit(i10);
    }

    public static void c(Buffer buffer) {
        buffer.mark();
    }

    public static void d(Buffer buffer, int i10) {
        buffer.position(i10);
    }

    public static void e(Buffer buffer) {
        buffer.reset();
    }
}
