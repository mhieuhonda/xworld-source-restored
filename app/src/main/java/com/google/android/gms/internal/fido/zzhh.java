package com.google.android.gms.internal.fido;

import java.util.Arrays;
import org.msgpack.core.c;

/* JADX INFO: loaded from: classes4.dex */
public final class zzhh extends zzhp {
    private final boolean zza;

    public zzhh(boolean z10) {
        this.zza = z10;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        zzhp zzhpVar = (zzhp) obj;
        if (zzhp.zzd(c.a.NEGFIXINT_PREFIX) != zzhpVar.zza()) {
            return zzhp.zzd(c.a.NEGFIXINT_PREFIX) - zzhpVar.zza();
        }
        return (true != this.zza ? 20 : 21) - (true != ((zzhh) zzhpVar).zza ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && zzhh.class == obj.getClass() && this.zza == ((zzhh) obj).zza;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zzhp.zzd(c.a.NEGFIXINT_PREFIX)), Boolean.valueOf(this.zza)});
    }

    public final String toString() {
        return Boolean.toString(this.zza);
    }

    @Override // com.google.android.gms.internal.fido.zzhp
    public final int zza() {
        return zzhp.zzd(c.a.NEGFIXINT_PREFIX);
    }
}
