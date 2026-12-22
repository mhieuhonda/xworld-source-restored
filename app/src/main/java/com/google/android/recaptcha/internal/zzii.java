package com.google.android.recaptcha.internal;

import android.content.Context;
import java.util.Map;
import kotlin.collections.c1;
import kotlin.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class zzii implements zzih {

    @NotNull
    private final Context zza;

    @NotNull
    private final Map zzb = c1.mapOf(m.to(2, Context.ACTIVITY_SERVICE), m.to(3, Context.TELEPHONY_SERVICE), m.to(4, Context.INPUT_METHOD_SERVICE), m.to(5, Context.AUDIO_SERVICE));

    public zzii(@NotNull Context context) {
        this.zza = context;
    }

    @Override // com.google.android.recaptcha.internal.zzih
    public final /* synthetic */ Object cs(Object[] objArr) {
        return zzie.zza(this, objArr);
    }

    @Override // com.google.android.recaptcha.internal.zzih
    public final Object zza(@NotNull Object... objArr) throws zzce {
        Object obj = objArr[0];
        if (true != (obj instanceof Integer)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num == null) {
            throw new zzce(4, 5, null);
        }
        Object obj2 = this.zzb.get(Integer.valueOf(num.intValue()));
        if (obj2 != null) {
            return this.zza.getSystemService((String) obj2);
        }
        throw new zzce(4, 4, null);
    }
}
