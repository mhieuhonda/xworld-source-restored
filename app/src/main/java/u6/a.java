package u6;

import androidx.annotation.NonNull;
import androidx.work.k;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    @NonNull
    public static a combine(@NonNull List<a> list) {
        return list.get(0).combineInternal(list);
    }

    @NonNull
    public abstract a combineInternal(@NonNull List<a> list);

    @NonNull
    public abstract ListenableFuture<Void> enqueue();

    @NonNull
    public final a then(@NonNull k kVar) {
        return then(Collections.singletonList(kVar));
    }

    @NonNull
    public abstract a then(@NonNull List<k> list);
}
