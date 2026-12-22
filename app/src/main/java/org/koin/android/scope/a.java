package org.koin.android.scope;

import org.jetbrains.annotations.NotNull;
import yj.b;

/* JADX INFO: loaded from: classes7.dex */
public interface a {

    /* JADX INFO: renamed from: org.koin.android.scope.a$a, reason: collision with other inner class name */
    public static final class C0513a {
        public static void onCloseScope(@NotNull a aVar) {
        }
    }

    @NotNull
    b getScope();

    void onCloseScope();
}
