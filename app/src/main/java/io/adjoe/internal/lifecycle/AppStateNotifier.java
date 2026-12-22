package io.adjoe.internal.lifecycle;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J&\u0010\u0004\u001a\u00020\u00052\u001c\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00020\u0003`\bH&¨\u0006\t"}, d2 = {"Lio/adjoe/internal/lifecycle/AppStateNotifier;", "", "getState", "Lio/adjoe/internal/lifecycle/AppState;", "onStateChange", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/Function1;", "Lio/adjoe/utils/Action;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface AppStateNotifier {
    @NotNull
    AppState getState();

    void onStateChange(@NotNull Function1<? super AppState, Unit> listener);
}
