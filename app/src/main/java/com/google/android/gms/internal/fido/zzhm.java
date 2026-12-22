package com.google.android.gms.internal.fido;

import he.f;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import org.msgpack.core.c;

/* JADX INFO: loaded from: classes4.dex */
public final class zzhm extends zzhp {
    private final int zza;
    private final zzcj zzb;

    public zzhm(zzcj zzcjVar) throws zzhf {
        zzcjVar.getClass();
        this.zzb = zzcjVar;
        zzdc zzdcVarZzd = zzcjVar.entrySet().iterator();
        int i10 = 0;
        while (zzdcVarZzd.hasNext()) {
            Map.Entry entry = (Map.Entry) zzdcVarZzd.next();
            int iZzb = ((zzhp) entry.getKey()).zzb();
            i10 = i10 < iZzb ? iZzb : i10;
            int iZzb2 = ((zzhp) entry.getValue()).zzb();
            if (i10 < iZzb2) {
                i10 = iZzb2;
            }
        }
        int i11 = i10 + 1;
        this.zza = i11;
        if (i11 > 8) {
            throw new zzhf("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        int iCompareTo;
        int size;
        int size2;
        zzhp zzhpVar = (zzhp) obj;
        if (zzhp.zzd(c.a.FIXSTR_PREFIX) != zzhpVar.zza()) {
            size2 = zzhpVar.zza();
            size = zzhp.zzd(c.a.FIXSTR_PREFIX);
        } else {
            zzhm zzhmVar = (zzhm) zzhpVar;
            if (this.zzb.size() == zzhmVar.zzb.size()) {
                zzdc zzdcVarZzd = this.zzb.entrySet().iterator();
                zzdc zzdcVarZzd2 = zzhmVar.zzb.entrySet().iterator();
                do {
                    if (!zzdcVarZzd.hasNext() && !zzdcVarZzd2.hasNext()) {
                        return 0;
                    }
                    Map.Entry entry = (Map.Entry) zzdcVarZzd.next();
                    Map.Entry entry2 = (Map.Entry) zzdcVarZzd2.next();
                    int iCompareTo2 = ((zzhp) entry.getKey()).compareTo((zzhp) entry2.getKey());
                    if (iCompareTo2 != 0) {
                        return iCompareTo2;
                    }
                    iCompareTo = ((zzhp) entry.getValue()).compareTo((zzhp) entry2.getValue());
                } while (iCompareTo == 0);
                return iCompareTo;
            }
            size = this.zzb.size();
            size2 = zzhmVar.zzb.size();
        }
        return size - size2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzhm.class == obj.getClass()) {
            return this.zzb.equals(((zzhm) obj).zzb);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(zzhp.zzd(c.a.FIXSTR_PREFIX)), this.zzb});
    }

    public final String toString() {
        if (this.zzb.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        zzdc zzdcVarZzd = this.zzb.entrySet().iterator();
        while (zzdcVarZzd.hasNext()) {
            Map.Entry entry = (Map.Entry) zzdcVarZzd.next();
            linkedHashMap.put(((zzhp) entry.getKey()).toString().replace(f.LINE_SEPARATOR_UNIX, "\n  "), ((zzhp) entry.getValue()).toString().replace(f.LINE_SEPARATOR_UNIX, "\n  "));
        }
        zzbd zzbdVarZza = zzbd.zza(",\n  ");
        StringBuilder sb2 = new StringBuilder("{\n  ");
        try {
            zzbc.zza(sb2, linkedHashMap.entrySet().iterator(), zzbdVarZza, " : ");
            sb2.append("\n}");
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // com.google.android.gms.internal.fido.zzhp
    public final int zza() {
        return zzhp.zzd(c.a.FIXSTR_PREFIX);
    }

    @Override // com.google.android.gms.internal.fido.zzhp
    public final int zzb() {
        return this.zza;
    }

    public final zzcj zzc() {
        return this.zzb;
    }
}
