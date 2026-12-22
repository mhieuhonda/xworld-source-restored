package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements t {
    @Override // com.google.android.play.core.integrity.t
    public final ApiException a(Bundle bundle) {
        int i10 = bundle.getInt("error");
        if (i10 == 0) {
            return null;
        }
        return new StandardIntegrityException(i10, bundle.getBoolean("is.error.remediable"), null);
    }
}
