package androidx.credentials;

import android.content.Context;
import android.os.CancellationSignal;
import androidx.credentials.PrepareGetCredentialResponse;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface q {
    boolean isAvailableOnDevice();

    void onClearCredential(@NotNull a aVar, CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull m mVar);

    void onCreateCredential(@NotNull Context context, @NotNull b bVar, CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull m mVar);

    void onGetCredential(@NotNull Context context, @NotNull PrepareGetCredentialResponse.a aVar, CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull m mVar);

    void onGetCredential(@NotNull Context context, @NotNull g1 g1Var, CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull m mVar);

    void onPrepareCredential(@NotNull g1 g1Var, CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull m mVar);
}
