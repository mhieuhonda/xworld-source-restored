package androidx.compose.runtime;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface f0 extends r3 {

    public interface a {
        Object getCurrentValue();

        @NotNull
        androidx.collection.g0 getDependencies();
    }

    @NotNull
    a getCurrentRecord();

    f3 getPolicy();

    @Override // androidx.compose.runtime.r3
    /* synthetic */ Object getValue();
}
