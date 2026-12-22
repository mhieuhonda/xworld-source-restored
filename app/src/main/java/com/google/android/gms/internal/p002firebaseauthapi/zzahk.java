package com.google.android.gms.internal.p002firebaseauthapi;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.auth.zzan;
import com.google.firebase.auth.zze;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzahk {
    private String zza;
    private String zzb;
    private boolean zzc;
    private String zzd;
    private String zze;
    private zzaia zzf;
    private String zzg;
    private long zzh;
    private long zzi;
    private boolean zzj;
    private zze zzk;
    private List<zzahy> zzl;
    private zzah<zzan> zzm;

    public zzahk() {
        this.zzf = new zzaia();
        this.zzm = zzah.zzg();
    }

    public final long zza() {
        return this.zzh;
    }

    public final long zzb() {
        return this.zzi;
    }

    public final Uri zzc() {
        if (TextUtils.isEmpty(this.zze)) {
            return null;
        }
        return Uri.parse(this.zze);
    }

    @NonNull
    public final zzah<zzan> zzd() {
        return this.zzm;
    }

    public final zze zze() {
        return this.zzk;
    }

    public final zzaia zzf() {
        return this.zzf;
    }

    public final String zzg() {
        return this.zzd;
    }

    public final String zzh() {
        return this.zzb;
    }

    @NonNull
    public final String zzi() {
        return this.zza;
    }

    public final String zzj() {
        return this.zzg;
    }

    @NonNull
    public final List<zzahy> zzk() {
        return this.zzl;
    }

    @NonNull
    public final List<zzaib> zzl() {
        return this.zzf.zza();
    }

    public final boolean zzm() {
        return this.zzc;
    }

    public final boolean zzn() {
        return this.zzj;
    }

    @NonNull
    public final zzahk zza(zze zzeVar) {
        this.zzk = zzeVar;
        return this;
    }

    @NonNull
    public final zzahk zzb(String str) {
        this.zzb = str;
        return this;
    }

    @NonNull
    public final zzahk zza(String str) {
        this.zzd = str;
        return this;
    }

    @NonNull
    public final zzahk zzc(String str) {
        this.zze = str;
        return this;
    }

    public zzahk(String str, String str2, boolean z10, String str3, String str4, zzaia zzaiaVar, String str5, String str6, long j10, long j11, boolean z11, zze zzeVar, List<zzahy> list, zzah<zzan> zzahVar) {
        zzaia zzaiaVar2;
        this.zza = str;
        this.zzb = str2;
        this.zzc = z10;
        this.zzd = str3;
        this.zze = str4;
        if (zzaiaVar == null) {
            zzaiaVar2 = new zzaia();
        } else {
            List<zzaib> listZza = zzaiaVar.zza();
            zzaia zzaiaVar3 = new zzaia();
            if (listZza != null) {
                zzaiaVar3.zza().addAll(listZza);
            }
            zzaiaVar2 = zzaiaVar3;
        }
        this.zzf = zzaiaVar2;
        this.zzg = str6;
        this.zzh = j10;
        this.zzi = j11;
        this.zzj = false;
        this.zzk = null;
        this.zzl = list == null ? new ArrayList<>() : list;
        this.zzm = zzahVar;
    }

    public final zzahk zza(boolean z10) {
        this.zzj = z10;
        return this;
    }

    @NonNull
    public final zzahk zza(zzah<zzan> zzahVar) {
        Preconditions.checkNotNull(zzahVar);
        this.zzm = zzahVar;
        return this;
    }

    @NonNull
    public final zzahk zza(List<zzaib> list) {
        Preconditions.checkNotNull(list);
        zzaia zzaiaVar = new zzaia();
        this.zzf = zzaiaVar;
        zzaiaVar.zza().addAll(list);
        return this;
    }
}
