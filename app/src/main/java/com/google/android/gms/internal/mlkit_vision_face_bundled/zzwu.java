package com.google.android.gms.internal.mlkit_vision_face_bundled;

/* JADX INFO: loaded from: classes4.dex */
public final class zzwu extends RuntimeException {
    public zzwu(zzvw zzvwVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final zzve zza() {
        return new zzve(getMessage());
    }
}
