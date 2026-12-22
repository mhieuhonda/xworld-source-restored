package androidx.activity.compose;

import androidx.activity.g0;
import kotlin.Unit;
import kotlin.coroutines.e;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CoroutineScope f538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Function2 f539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public OnBackInstance f540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f541d;

    public d(boolean z10, @NotNull CoroutineScope coroutineScope, @NotNull Function2<? super Flow<androidx.activity.c>, ? super e<? super Unit>, ? extends Object> function2) {
        super(z10);
        this.f538a = coroutineScope;
        this.f539b = function2;
    }

    @NotNull
    public final Function2<Flow<androidx.activity.c>, e<? super Unit>, Object> getCurrentOnBack() {
        return this.f539b;
    }

    @NotNull
    public final CoroutineScope getOnBackScope() {
        return this.f538a;
    }

    @Override // androidx.activity.g0
    public void handleOnBackCancelled() {
        super.handleOnBackCancelled();
        OnBackInstance onBackInstance = this.f540c;
        if (onBackInstance != null) {
            onBackInstance.cancel();
        }
        OnBackInstance onBackInstance2 = this.f540c;
        if (onBackInstance2 != null) {
            onBackInstance2.setPredictiveBack(false);
        }
        this.f541d = false;
    }

    @Override // androidx.activity.g0
    public void handleOnBackPressed() {
        OnBackInstance onBackInstance = this.f540c;
        if (onBackInstance != null && !onBackInstance.isPredictiveBack()) {
            onBackInstance.cancel();
            this.f540c = null;
        }
        if (this.f540c == null) {
            this.f540c = new OnBackInstance(this.f538a, false, this.f539b, this);
        }
        OnBackInstance onBackInstance2 = this.f540c;
        if (onBackInstance2 != null) {
            onBackInstance2.close();
        }
        OnBackInstance onBackInstance3 = this.f540c;
        if (onBackInstance3 != null) {
            onBackInstance3.setPredictiveBack(false);
        }
        this.f541d = false;
    }

    @Override // androidx.activity.g0
    public void handleOnBackProgressed(@NotNull androidx.activity.c cVar) {
        super.handleOnBackProgressed(cVar);
        OnBackInstance onBackInstance = this.f540c;
        if (onBackInstance != null) {
            ChannelResult.m5221boximpl(onBackInstance.m176sendJP2dKIU(cVar));
        }
    }

    @Override // androidx.activity.g0
    public void handleOnBackStarted(@NotNull androidx.activity.c cVar) {
        super.handleOnBackStarted(cVar);
        OnBackInstance onBackInstance = this.f540c;
        if (onBackInstance != null) {
            onBackInstance.cancel();
        }
        if (isEnabled()) {
            this.f540c = new OnBackInstance(this.f538a, true, this.f539b, this);
        }
        this.f541d = true;
    }

    public final void setCurrentOnBack(@NotNull Function2<? super Flow<androidx.activity.c>, ? super e<? super Unit>, ? extends Object> function2) {
        this.f539b = function2;
    }

    public final void setIsEnabled(boolean z10) {
        OnBackInstance onBackInstance;
        if (!z10 && !this.f541d && isEnabled() && (onBackInstance = this.f540c) != null) {
            onBackInstance.cancel();
        }
        setEnabled(z10);
    }

    public final void setOnBackScope(@NotNull CoroutineScope coroutineScope) {
        this.f538a = coroutineScope;
    }
}
