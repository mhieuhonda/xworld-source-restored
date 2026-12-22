package com.tapjoy.internal;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes6.dex */
public class c8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f22500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22501b;

    public static c8 a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            c8 c8Var = new c8();
            int length = str.length() - 1;
            char cCharAt = str.charAt(length);
            if (cCharAt == 'w') {
                c8Var.f22500a = Float.valueOf(str.substring(0, length)).floatValue();
                c8Var.f22501b = 1;
                return c8Var;
            }
            if (cCharAt == 'h') {
                c8Var.f22500a = Float.valueOf(str.substring(0, length)).floatValue();
                c8Var.f22501b = 2;
                return c8Var;
            }
            c8Var.f22500a = Float.valueOf(str).floatValue();
            c8Var.f22501b = 0;
            return c8Var;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public float a(float f10, float f11) {
        int i10 = this.f22501b;
        if (i10 == 1) {
            return (this.f22500a * f10) / 100.0f;
        }
        if (i10 == 2) {
            return (this.f22500a * f11) / 100.0f;
        }
        return this.f22500a;
    }
}
