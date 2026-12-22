package androidx.window.layout;

import android.content.Context;
import androidx.window.layout.x;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class w {
    static {
        x.a aVar = x.Companion;
    }

    public static x a(Context context) {
        return x.Companion.getOrCreate(context);
    }

    public static void b(y yVar) {
        x.Companion.overrideDecorator(yVar);
    }

    public static void c() {
        x.Companion.reset();
    }
}
