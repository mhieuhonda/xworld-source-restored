package androidx.compose.material3;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class o0 {
    public static /* synthetic */ String a(p0 p0Var, Long l10, Locale locale, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: formatDate");
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return p0Var.formatDate(l10, locale, z10);
    }
}
