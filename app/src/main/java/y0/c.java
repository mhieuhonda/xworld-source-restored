package y0;

import java.util.Collection;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f47799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f47800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Timer f47801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TimerTask f47802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f47803e = 60;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f47804f = false;

    public void b() {
        if (this.f47803e <= 0) {
            return;
        }
        this.f47804f = true;
        Timer timer = this.f47801c;
        if (timer != null) {
            timer.cancel();
            this.f47801c = null;
        }
        TimerTask timerTask = this.f47802d;
        if (timerTask != null) {
            timerTask.cancel();
            this.f47802d = null;
        }
        this.f47801c = new Timer("WebSocketTimer");
        a aVar = new a(this);
        this.f47802d = aVar;
        Timer timer2 = this.f47801c;
        long j10 = this.f47803e * 1000;
        timer2.scheduleAtFixedRate(aVar, j10, j10);
    }

    public abstract Collection c();

    public boolean d() {
        return this.f47799a;
    }

    public boolean e() {
        return this.f47800b;
    }

    public void a() {
        Timer timer = this.f47801c;
        if (timer == null && this.f47802d == null) {
            return;
        }
        this.f47804f = false;
        if (timer != null) {
            timer.cancel();
            this.f47801c = null;
        }
        TimerTask timerTask = this.f47802d;
        if (timerTask != null) {
            timerTask.cancel();
            this.f47802d = null;
        }
    }

    public void a(boolean z10) {
        this.f47799a = z10;
    }

    public void b(boolean z10) {
        this.f47800b = z10;
    }
}
