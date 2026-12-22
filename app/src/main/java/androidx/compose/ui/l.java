package androidx.compose.ui;

import androidx.compose.ui.m;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class l {
    static {
        m.a aVar = m.Companion;
    }

    public static m a(m mVar, m mVar2) {
        return mVar2 == m.Companion ? mVar : new CombinedModifier(mVar, mVar2);
    }
}
