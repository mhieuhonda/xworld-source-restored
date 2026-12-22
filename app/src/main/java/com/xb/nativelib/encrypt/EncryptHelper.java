package com.xb.nativelib.encrypt;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b\u0005\u0010\u0006J\"\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0086 ¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/xb/nativelib/encrypt/EncryptHelper;", "", "<init>", "()V", "", "stringFromJNI", "()Ljava/lang/String;", "Landroid/content/Context;", "ctx", "plain", "encrypt", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "", "verifySign", "(Landroid/content/Context;)Z", "Companion", "a", "encrypt_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EncryptHelper {
    static {
        System.loadLibrary("encrypt");
    }

    public final native String encrypt(@NotNull Context ctx, @NotNull String plain);

    @NotNull
    public final native String stringFromJNI();

    public final native boolean verifySign(@NotNull Context ctx);
}
