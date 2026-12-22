package androidx.compose.material3;

import androidx.compose.ui.c;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class g2 implements f2, androidx.compose.foundation.layout.s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.layout.s0 f7439a;

    public g2(@NotNull androidx.compose.foundation.layout.s0 s0Var) {
        this.f7439a = s0Var;
    }

    @Override // androidx.compose.material3.f2, androidx.compose.foundation.layout.s0
    @NotNull
    public androidx.compose.ui.m align(@NotNull androidx.compose.ui.m mVar, @NotNull c.InterfaceC0137c interfaceC0137c) {
        return this.f7439a.align(mVar, interfaceC0137c);
    }

    @Override // androidx.compose.material3.f2, androidx.compose.foundation.layout.s0
    @NotNull
    public androidx.compose.ui.m alignBy(@NotNull androidx.compose.ui.m mVar, @NotNull androidx.compose.ui.layout.k kVar) {
        return this.f7439a.alignBy(mVar, kVar);
    }

    @Override // androidx.compose.material3.f2, androidx.compose.foundation.layout.s0
    @NotNull
    public androidx.compose.ui.m alignByBaseline(@NotNull androidx.compose.ui.m mVar) {
        return this.f7439a.alignByBaseline(mVar);
    }

    @Override // androidx.compose.material3.f2, androidx.compose.foundation.layout.s0
    @NotNull
    public androidx.compose.ui.m weight(@NotNull androidx.compose.ui.m mVar, float f10, boolean z10) {
        return this.f7439a.weight(mVar, f10, z10);
    }

    @Override // androidx.compose.material3.f2, androidx.compose.foundation.layout.s0
    @NotNull
    public androidx.compose.ui.m alignBy(@NotNull androidx.compose.ui.m mVar, @NotNull Function1<? super androidx.compose.ui.layout.q0, Integer> function1) {
        return this.f7439a.alignBy(mVar, function1);
    }
}
