package vi;

import java.util.Comparator;
import org.junit.runner.Description;
import org.junit.runner.f;
import org.junit.runner.h;
import zi.d;

/* JADX INFO: loaded from: classes7.dex */
public class c extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f47206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Comparator f47207b;

    public c(f fVar, Comparator<Description> comparator) {
        this.f47206a = fVar;
        this.f47207b = comparator;
    }

    @Override // org.junit.runner.f
    public h getRunner() {
        h runner = this.f47206a.getRunner();
        new d(this.f47207b).apply(runner);
        return runner;
    }
}
