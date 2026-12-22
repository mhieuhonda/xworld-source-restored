package com.tapjoy.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r6 f22695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f22696c;

    public static void a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception unused) {
        }
    }

    public abstract void a(a7 a7Var);

    public abstract boolean a();

    public abstract void b();
}
