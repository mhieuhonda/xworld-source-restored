package b0;

import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes.dex */
public class n extends k0 {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final Context f16052Suddo;

    public n(Context context) {
        this.f16052Suddo = context;
    }

    @Override // b0.k0
    public boolean Suddo(f0 f0Var) {
        return FirebaseAnalytics.Param.CONTENT.equals(f0Var.f16038Suddo.getScheme());
    }

    @Override // b0.k0
    public j Suddo(f0 f0Var, int i10) {
        return new j(fe.p0.source(this.f16052Suddo.getContentResolver().openInputStream(f0Var.f16038Suddo)), 2);
    }
}
