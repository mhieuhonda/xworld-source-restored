package h2;

import android.util.Size;
import androidx.camera.core.featuregroup.impl.a;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.b4;
import androidx.camera.core.p0;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    static {
        a.b bVar = androidx.camera.core.featuregroup.impl.a.Companion;
    }

    public static SessionConfig.b a(b4 b4Var, Size size, p0 p0Var) {
        return androidx.camera.core.featuregroup.impl.a.Companion.createSessionConfigBuilder(b4Var, size, p0Var);
    }
}
