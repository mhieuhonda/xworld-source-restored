package b0;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.facebook.share.internal.ShareInternalUtility;

/* JADX INFO: loaded from: classes.dex */
public final class t extends k0 {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final Context f16063Suddo;
    public AssetManager Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final Object f16064Sudif = new Object();

    public t(Context context) {
        this.f16063Suddo = context;
    }

    @Override // b0.k0
    public final boolean Suddo(f0 f0Var) {
        Uri uri = f0Var.f16038Suddo;
        return ShareInternalUtility.STAGING_PARAM.equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }

    @Override // b0.k0
    public final j Suddo(f0 f0Var, int i10) {
        if (this.Sudfor == null) {
            synchronized (this.f16064Sudif) {
                try {
                    if (this.Sudfor == null) {
                        this.Sudfor = this.f16063Suddo.getAssets();
                    }
                } finally {
                }
            }
        }
        return new j(fe.p0.source(this.Sudfor.open(f0Var.f16038Suddo.toString().substring(22))), 2);
    }
}
