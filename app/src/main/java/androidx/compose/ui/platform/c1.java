package androidx.compose.ui.platform;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class c1 implements g5 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9957a;

    public c1(@NotNull Context context) {
        this.f9957a = context;
    }

    @Override // androidx.compose.ui.platform.g5
    public void openUri(@NotNull String str) {
        this.f9957a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }
}
