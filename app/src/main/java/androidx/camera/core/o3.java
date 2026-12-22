package androidx.camera.core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p3 f3150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f3151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f3152c;

    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final List f3153d = Arrays.asList(1, 2, 4, 3, 7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p3 f3154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List f3155b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f3156c = new ArrayList();

        public final void a() {
            Iterator it = this.f3156c.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                int targets = ((q) it.next()).getTargets();
                androidx.camera.core.processing.b1.checkSupportedTargets(f3153d, targets);
                int i11 = i10 & targets;
                if (i11 > 0) {
                    throw new IllegalArgumentException(String.format(Locale.US, "More than one effects has targets %s.", androidx.camera.core.processing.b1.getHumanReadableName(i11)));
                }
                i10 |= targets;
            }
        }

        public a addEffect(q qVar) {
            this.f3156c.add(qVar);
            return this;
        }

        public a addUseCase(UseCase useCase) {
            this.f3155b.add(useCase);
            return this;
        }

        public o3 build() {
            androidx.core.util.i.checkArgument(!this.f3155b.isEmpty(), "UseCase must not be empty.");
            a();
            return new o3(this.f3154a, this.f3155b, this.f3156c);
        }

        public a setViewPort(p3 p3Var) {
            this.f3154a = p3Var;
            return this;
        }
    }

    public o3(p3 p3Var, List list, List list2) {
        this.f3150a = p3Var;
        this.f3151b = list;
        this.f3152c = list2;
    }

    public List<q> getEffects() {
        return this.f3152c;
    }

    public List<UseCase> getUseCases() {
        return this.f3151b;
    }

    public p3 getViewPort() {
        return this.f3150a;
    }
}
