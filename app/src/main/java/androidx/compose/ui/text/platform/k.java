package androidx.compose.ui.text.platform;

import androidx.compose.runtime.j3;
import androidx.compose.runtime.r3;
import androidx.compose.runtime.s1;
import androidx.emoji2.text.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r3 f10638a;

    public static final class a extends c.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s1 f10639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ k f10640b;

        public a(s1 s1Var, k kVar) {
            this.f10639a = s1Var;
            this.f10640b = kVar;
        }

        @Override // androidx.emoji2.text.c.f
        public void onFailed(Throwable th2) {
            this.f10640b.f10638a = o.f10643a;
        }

        @Override // androidx.emoji2.text.c.f
        public void onInitialized() {
            this.f10639a.setValue(Boolean.TRUE);
            this.f10640b.f10638a = new p(true);
        }
    }

    public k() {
        this.f10638a = androidx.emoji2.text.c.isConfigured() ? a() : null;
    }

    public final r3 a() {
        androidx.emoji2.text.c cVar = androidx.emoji2.text.c.get();
        if (cVar.getLoadState() == 1) {
            return new p(true);
        }
        s1 s1VarMutableStateOf$default = j3.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        cVar.registerInitCallback(new a(s1VarMutableStateOf$default, this));
        return s1VarMutableStateOf$default;
    }

    @Override // androidx.compose.ui.text.platform.n
    @NotNull
    public r3 getFontLoaded() {
        r3 r3Var = this.f10638a;
        if (r3Var != null) {
            Intrinsics.checkNotNull(r3Var);
            return r3Var;
        }
        if (!androidx.emoji2.text.c.isConfigured()) {
            return o.f10643a;
        }
        r3 r3VarA = a();
        this.f10638a = r3VarA;
        Intrinsics.checkNotNull(r3VarA);
        return r3VarA;
    }
}
