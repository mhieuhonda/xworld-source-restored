package com.reown.android.internal.common.crypto.codec;

import com.reown.android.internal.common.model.EnvelopeType;
import com.reown.android.internal.common.model.Participants;
import q8.e;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ byte[] a(Codec codec, e eVar, String str, EnvelopeType envelopeType, Participants participants, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encrypt");
        }
        if ((i10 & 8) != 0) {
            participants = null;
        }
        return codec.encrypt(eVar, str, envelopeType, participants);
    }
}
