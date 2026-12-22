package io.adjoe.core.net;

import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ge {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReference f26147a = new AtomicReference();

    public static String a() {
        AtomicReference atomicReference = f26147a;
        if (TextUtils.isEmpty((String) atomicReference.get())) {
            atomicReference.set((String) ((cf) z3.Z.getValue()).a("ADJOE_SDK_WRAPPER_NAME", String.class, null));
        }
        return (String) atomicReference.get();
    }
}
