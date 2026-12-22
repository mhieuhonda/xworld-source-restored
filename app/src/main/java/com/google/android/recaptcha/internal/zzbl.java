package com.google.android.recaptcha.internal;

import androidx.core.view.a1;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbl {

    @NotNull
    public static final zzbl zza = new zzbl(9999);

    @NotNull
    public static final zzbl zzb = new zzbl(a1.TYPE_WAIT);

    @NotNull
    public static final zzbl zzc = new zzbl(WebSocketProtocol.CLOSE_NO_STATUS_CODE);

    @NotNull
    public static final zzbl zzd = new zzbl(a1.TYPE_CELL);

    @NotNull
    public static final zzbl zze = new zzbl(a1.TYPE_CROSSHAIR);

    @NotNull
    public static final zzbl zzf = new zzbl(a1.TYPE_TEXT);

    @NotNull
    public static final zzbl zzg = new zzbl(a1.TYPE_VERTICAL_TEXT);

    @NotNull
    public static final zzbl zzh = new zzbl(1010);
    private final int zzi;

    private zzbl(int i10) {
        this.zzi = i10;
    }

    public final int zza() {
        return this.zzi;
    }
}
