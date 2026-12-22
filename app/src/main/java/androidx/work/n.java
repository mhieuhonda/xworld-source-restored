package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public interface n {
    @NonNull
    ListenableFuture<Void> updateProgress(@NonNull Context context, @NonNull UUID uuid, @NonNull d dVar);
}
