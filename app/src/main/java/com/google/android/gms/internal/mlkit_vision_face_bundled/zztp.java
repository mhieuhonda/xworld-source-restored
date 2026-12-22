package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* JADX INFO: loaded from: classes4.dex */
final class zztp extends zztt {
    private final int zzc;

    public zztp(byte[] bArr, int i10, int i11) {
        super(bArr);
        zztu.zzh(0, i11, bArr.length);
        this.zzc = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zztt, com.google.android.gms.internal.mlkit_vision_face_bundled.zztu
    public final byte zza(int i10) {
        int i11 = this.zzc;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return ((zztt) this).zza[i10];
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zztt, com.google.android.gms.internal.mlkit_vision_face_bundled.zztu
    public final byte zzb(int i10) {
        return ((zztt) this).zza[i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zztt
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zztt, com.google.android.gms.internal.mlkit_vision_face_bundled.zztu
    public final int zzd() {
        return this.zzc;
    }
}
