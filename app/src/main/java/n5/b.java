package n5;

import android.text.Editable;
import androidx.annotation.NonNull;
import m5.k;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f33407a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Editable.Factory f33408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class f33409c;

    public b() {
        try {
            f33409c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f33408b == null) {
            synchronized (f33407a) {
                try {
                    if (f33408b == null) {
                        f33408b = new b();
                    }
                } finally {
                }
            }
        }
        return f33408b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(@NonNull CharSequence charSequence) {
        Class cls = f33409c;
        return cls != null ? k.create(cls, charSequence) : super.newEditable(charSequence);
    }
}
