package com.google.android.gms.internal.mlkit_vision_face_bundled;

import com.google.firebase.encoders.annotations.Encodable;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: loaded from: classes4.dex */
@Encodable
public final class zznk {
    private final zzqy zza;
    private final zznh zzb;
    private final zznf zzc;
    private final zzmi zzd;

    public /* synthetic */ zznk(zzni zzniVar, zznj zznjVar) {
        this.zza = zzniVar.zza;
        this.zzb = zzniVar.zzb;
        this.zzc = zzniVar.zzc;
        this.zzd = zzniVar.zzd;
    }

    @zzbm(zza = 60)
    public final zzmi zza() {
        return this.zzd;
    }

    @zzbm(zza = LockFreeTaskQueueCore.CLOSED_SHIFT)
    public final zznf zzb() {
        return this.zzc;
    }

    @zzbm(zza = 2)
    public final zznh zzc() {
        return this.zzb;
    }

    @zzbm(zza = 1)
    public final zzqy zzd() {
        return this.zza;
    }
}
