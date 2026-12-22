package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.a;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class WorkManagerInitializer implements h6.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f15728a = j.tagWithPrefix("WrkMgrInitializer");

    @Override // h6.b
    @NonNull
    public List<Class<? extends h6.b>> dependencies() {
        return Collections.EMPTY_LIST;
    }

    @Override // h6.b
    @NonNull
    public q create(@NonNull Context context) {
        j.get().debug(f15728a, "Initializing WorkManager with default configuration.", new Throwable[0]);
        q.initialize(context, new a.b().build());
        return q.getInstance(context);
    }
}
