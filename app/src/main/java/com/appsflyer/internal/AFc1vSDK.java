package com.appsflyer.internal;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AFc1vSDK {
    public static final double values(@NotNull String str) throws ParseException {
        Intrinsics.checkNotNullParameter(str, "");
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException unused) {
            Number number = NumberFormat.getInstance(Locale.getDefault()).parse(str);
            if (number != null) {
                return number.doubleValue();
            }
            throw new ParseException("Failed parse String into number", 0);
        }
    }
}
