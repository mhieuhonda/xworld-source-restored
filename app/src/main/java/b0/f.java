package b0;

import android.content.Context;
import com.facebook.share.internal.ShareInternalUtility;

/* JADX INFO: loaded from: classes.dex */
public final class f extends n {
    public f(Context context) {
        super(context);
    }

    @Override // b0.n, b0.k0
    public final boolean Suddo(f0 f0Var) {
        return ShareInternalUtility.STAGING_PARAM.equals(f0Var.f16038Suddo.getScheme());
    }

    @Override // b0.n, b0.k0
    public final j Suddo(f0 f0Var, int i10) {
        return new j(null, fe.p0.source(this.f16052Suddo.getContentResolver().openInputStream(f0Var.f16038Suddo)), 2, new o5.a(f0Var.f16038Suddo.getPath()).getAttributeInt(o5.a.TAG_ORIENTATION, 1));
    }
}
