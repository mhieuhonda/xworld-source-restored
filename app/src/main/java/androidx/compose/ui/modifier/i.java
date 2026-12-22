package androidx.compose.ui.modifier;

import androidx.compose.ui.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface i extends m, androidx.compose.ui.node.g {
    @Override // androidx.compose.ui.modifier.m
    <T> T getCurrent(@NotNull c cVar);

    @Override // androidx.compose.ui.node.g
    @NotNull
    /* synthetic */ m.c getNode();

    @NotNull
    g getProvidedValues();

    <T> void provide(@NotNull c cVar, T t10);
}
