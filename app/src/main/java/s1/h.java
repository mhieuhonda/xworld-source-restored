package s1;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.a2;
import androidx.core.view.b2;
import androidx.core.view.z1;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Interpolator f45452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a2 f45453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f45454e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f45451b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b2 f45455f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f45450a = new ArrayList();

    public class a extends b2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f45456a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f45457b = 0;

        public a() {
        }

        public void a() {
            this.f45457b = 0;
            this.f45456a = false;
            h.this.a();
        }

        @Override // androidx.core.view.b2, androidx.core.view.a2
        public void onAnimationEnd(View view) {
            int i10 = this.f45457b + 1;
            this.f45457b = i10;
            if (i10 == h.this.f45450a.size()) {
                a2 a2Var = h.this.f45453d;
                if (a2Var != null) {
                    a2Var.onAnimationEnd(null);
                }
                a();
            }
        }

        @Override // androidx.core.view.b2, androidx.core.view.a2
        public void onAnimationStart(View view) {
            if (this.f45456a) {
                return;
            }
            this.f45456a = true;
            a2 a2Var = h.this.f45453d;
            if (a2Var != null) {
                a2Var.onAnimationStart(null);
            }
        }
    }

    public void a() {
        this.f45454e = false;
    }

    public void cancel() {
        if (this.f45454e) {
            Iterator it = this.f45450a.iterator();
            while (it.hasNext()) {
                ((z1) it.next()).cancel();
            }
            this.f45454e = false;
        }
    }

    public h play(z1 z1Var) {
        if (!this.f45454e) {
            this.f45450a.add(z1Var);
        }
        return this;
    }

    public h playSequentially(z1 z1Var, z1 z1Var2) {
        this.f45450a.add(z1Var);
        z1Var2.setStartDelay(z1Var.getDuration());
        this.f45450a.add(z1Var2);
        return this;
    }

    public h setDuration(long j10) {
        if (!this.f45454e) {
            this.f45451b = j10;
        }
        return this;
    }

    public h setInterpolator(Interpolator interpolator) {
        if (!this.f45454e) {
            this.f45452c = interpolator;
        }
        return this;
    }

    public h setListener(a2 a2Var) {
        if (!this.f45454e) {
            this.f45453d = a2Var;
        }
        return this;
    }

    public void start() {
        if (this.f45454e) {
            return;
        }
        for (z1 z1Var : this.f45450a) {
            long j10 = this.f45451b;
            if (j10 >= 0) {
                z1Var.setDuration(j10);
            }
            Interpolator interpolator = this.f45452c;
            if (interpolator != null) {
                z1Var.setInterpolator(interpolator);
            }
            if (this.f45453d != null) {
                z1Var.setListener(this.f45455f);
            }
            z1Var.start();
        }
        this.f45454e = true;
    }
}
