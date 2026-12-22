package l6;

import androidx.annotation.NonNull;
import androidx.work.j;
import androidx.work.o;
import java.util.HashMap;
import java.util.Map;
import r6.r;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f32870d = j.tagWithPrefix("DelayedWorkTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f32871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f32872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f32873c = new HashMap();

    /* JADX INFO: renamed from: l6.a$a, reason: collision with other inner class name */
    public class RunnableC0470a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ r f32874a;

        public RunnableC0470a(r rVar) {
            this.f32874a = rVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.get().debug(a.f32870d, String.format("Scheduling work %s", this.f32874a.f45089id), new Throwable[0]);
            a.this.f32871a.schedule(this.f32874a);
        }
    }

    public a(@NonNull b bVar, @NonNull o oVar) {
        this.f32871a = bVar;
        this.f32872b = oVar;
    }

    public void schedule(@NonNull r rVar) {
        Runnable runnable = (Runnable) this.f32873c.remove(rVar.f45089id);
        if (runnable != null) {
            this.f32872b.cancel(runnable);
        }
        RunnableC0470a runnableC0470a = new RunnableC0470a(rVar);
        this.f32873c.put(rVar.f45089id, runnableC0470a);
        this.f32872b.scheduleWithDelay(rVar.calculateNextRunTime() - System.currentTimeMillis(), runnableC0470a);
    }

    public void unschedule(@NonNull String str) {
        Runnable runnable = (Runnable) this.f32873c.remove(str);
        if (runnable != null) {
            this.f32872b.cancel(runnable);
        }
    }
}
