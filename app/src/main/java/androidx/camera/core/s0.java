package androidx.camera.core;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class s0 {
    public static final long DEFAULT_AUTO_CANCEL_DURATION_MILLIS = 5000;
    public static final int FLAG_AE = 2;
    public static final int FLAG_AF = 1;
    public static final int FLAG_AWB = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f3372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f3373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3374d;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f3375a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List f3376b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f3377c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f3378d;

        public a(i2 i2Var) {
            this(i2Var, 7);
        }

        public a addPoint(i2 i2Var) {
            return addPoint(i2Var, 7);
        }

        public s0 build() {
            return new s0(this);
        }

        public a disableAutoCancel() {
            this.f3378d = 0L;
            return this;
        }

        public a removePoints(int i10) {
            if ((i10 & 1) != 0) {
                this.f3375a.clear();
            }
            if ((i10 & 2) != 0) {
                this.f3376b.clear();
            }
            if ((i10 & 4) != 0) {
                this.f3377c.clear();
            }
            return this;
        }

        public a setAutoCancelDuration(long j10, TimeUnit timeUnit) {
            androidx.core.util.i.checkArgument(j10 >= 1, "autoCancelDuration must be at least 1");
            this.f3378d = timeUnit.toMillis(j10);
            return this;
        }

        public a(i2 i2Var, int i10) {
            this.f3375a = new ArrayList();
            this.f3376b = new ArrayList();
            this.f3377c = new ArrayList();
            this.f3378d = 5000L;
            addPoint(i2Var, i10);
        }

        public a addPoint(i2 i2Var, int i10) {
            boolean z10 = false;
            androidx.core.util.i.checkArgument(i2Var != null, "Point cannot be null.");
            if (i10 >= 1 && i10 <= 7) {
                z10 = true;
            }
            androidx.core.util.i.checkArgument(z10, "Invalid metering mode " + i10);
            if ((i10 & 1) != 0) {
                this.f3375a.add(i2Var);
            }
            if ((i10 & 2) != 0) {
                this.f3376b.add(i2Var);
            }
            if ((i10 & 4) != 0) {
                this.f3377c.add(i2Var);
            }
            return this;
        }

        public a(s0 s0Var) {
            ArrayList arrayList = new ArrayList();
            this.f3375a = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f3376b = arrayList2;
            ArrayList arrayList3 = new ArrayList();
            this.f3377c = arrayList3;
            this.f3378d = 5000L;
            arrayList.addAll(s0Var.getMeteringPointsAf());
            arrayList2.addAll(s0Var.getMeteringPointsAe());
            arrayList3.addAll(s0Var.getMeteringPointsAwb());
            this.f3378d = s0Var.getAutoCancelDurationInMillis();
        }
    }

    public s0(a aVar) {
        this.f3371a = DesugarCollections.unmodifiableList(aVar.f3375a);
        this.f3372b = DesugarCollections.unmodifiableList(aVar.f3376b);
        this.f3373c = DesugarCollections.unmodifiableList(aVar.f3377c);
        this.f3374d = aVar.f3378d;
    }

    public long getAutoCancelDurationInMillis() {
        return this.f3374d;
    }

    public List<i2> getMeteringPointsAe() {
        return this.f3372b;
    }

    public List<i2> getMeteringPointsAf() {
        return this.f3371a;
    }

    public List<i2> getMeteringPointsAwb() {
        return this.f3373c;
    }

    public boolean isAutoCancelEnabled() {
        return this.f3374d > 0;
    }
}
