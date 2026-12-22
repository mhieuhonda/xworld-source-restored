package androidx.work;

import android.net.Network;
import android.net.Uri;
import androidx.annotation.NonNull;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class WorkerParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public UUID f15730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f15731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Set f15732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f15733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Executor f15735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t6.a f15736g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t f15737h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public n f15738i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f f15739j;

    public static class a {
        public Network network;

        @NonNull
        public List<String> triggeredContentAuthorities;

        @NonNull
        public List<Uri> triggeredContentUris;

        public a() {
            List list = Collections.EMPTY_LIST;
            this.triggeredContentAuthorities = list;
            this.triggeredContentUris = list;
        }
    }

    public WorkerParameters(@NonNull UUID uuid, @NonNull d dVar, @NonNull Collection<String> collection, @NonNull a aVar, int i10, @NonNull Executor executor, @NonNull t6.a aVar2, @NonNull t tVar, @NonNull n nVar, @NonNull f fVar) {
        this.f15730a = uuid;
        this.f15731b = dVar;
        this.f15732c = new HashSet(collection);
        this.f15733d = aVar;
        this.f15734e = i10;
        this.f15735f = executor;
        this.f15736g = aVar2;
        this.f15737h = tVar;
        this.f15738i = nVar;
        this.f15739j = fVar;
    }

    @NonNull
    public Executor getBackgroundExecutor() {
        return this.f15735f;
    }

    @NonNull
    public f getForegroundUpdater() {
        return this.f15739j;
    }

    @NonNull
    public UUID getId() {
        return this.f15730a;
    }

    @NonNull
    public d getInputData() {
        return this.f15731b;
    }

    public Network getNetwork() {
        return this.f15733d.network;
    }

    @NonNull
    public n getProgressUpdater() {
        return this.f15738i;
    }

    public int getRunAttemptCount() {
        return this.f15734e;
    }

    @NonNull
    public a getRuntimeExtras() {
        return this.f15733d;
    }

    @NonNull
    public Set<String> getTags() {
        return this.f15732c;
    }

    @NonNull
    public t6.a getTaskExecutor() {
        return this.f15736g;
    }

    @NonNull
    public List<String> getTriggeredContentAuthorities() {
        return this.f15733d.triggeredContentAuthorities;
    }

    @NonNull
    public List<Uri> getTriggeredContentUris() {
        return this.f15733d.triggeredContentUris;
    }

    @NonNull
    public t getWorkerFactory() {
        return this.f15737h;
    }
}
