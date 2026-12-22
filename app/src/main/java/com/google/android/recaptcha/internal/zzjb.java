package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.Map;
import kotlin.collections.c1;
import kotlin.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class zzjb {
    @NotNull
    public static final Map zza() {
        Map mapMutableMapOf = c1.mutableMapOf(m.to(-4, zzba.zzo), m.to(-12, zzba.zzp), m.to(-6, zzba.zzk), m.to(-11, zzba.zzm), m.to(-13, zzba.zzq), m.to(-14, zzba.zzr), m.to(-2, zzba.zzl), m.to(-7, zzba.zzs), m.to(-5, zzba.zzt), m.to(-9, zzba.zzu), m.to(-8, zzba.zzE), m.to(-15, zzba.zzn), m.to(-1, zzba.zzv), m.to(-3, zzba.zzx), m.to(-10, zzba.zzy));
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            mapMutableMapOf.put(-16, zzba.zzw);
        }
        if (i10 >= 27) {
            mapMutableMapOf.put(1, zzba.zzA);
            mapMutableMapOf.put(2, zzba.zzB);
            mapMutableMapOf.put(0, zzba.zzC);
            mapMutableMapOf.put(3, zzba.zzD);
        }
        if (i10 >= 29) {
            mapMutableMapOf.put(4, zzba.zzz);
        }
        return mapMutableMapOf;
    }
}
