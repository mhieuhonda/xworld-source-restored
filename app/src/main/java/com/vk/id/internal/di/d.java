package com.vk.id.internal.di;

import android.os.Bundle;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d {
    public static final int a(Bundle bundle, String str) {
        int i10 = bundle.getInt(str, -1);
        if (i10 != -1) {
            return i10;
        }
        String str2 = String.format("VKID initialization error. Missing %s parameter in manifest placeholders", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        throw new IllegalStateException(str2);
    }

    public static final String b(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string != null) {
            return string;
        }
        String str2 = String.format("VKID initialization error. Missing %s parameter in manifest placeholders", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        throw new IllegalStateException(str2);
    }
}
