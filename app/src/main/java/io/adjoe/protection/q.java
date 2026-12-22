package io.adjoe.protection;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
final class q {
    public static void a(Context context, boolean z10) {
        context.getSharedPreferences("adjoe-protection", 0).edit().putBoolean("tos-accepted", z10).apply();
    }
}
