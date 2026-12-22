package androidx.core.view;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;

/* JADX INFO: loaded from: classes3.dex */
public interface g0 {
    void addMenuProvider(@NonNull m0 m0Var);

    void addMenuProvider(@NonNull m0 m0Var, @NonNull androidx.lifecycle.a0 a0Var);

    @SuppressLint({"LambdaLast"})
    void addMenuProvider(@NonNull m0 m0Var, @NonNull androidx.lifecycle.a0 a0Var, @NonNull Lifecycle.State state);

    void invalidateMenu();

    void removeMenuProvider(@NonNull m0 m0Var);
}
