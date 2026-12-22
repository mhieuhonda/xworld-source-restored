package zi;

import java.util.Iterator;
import org.junit.runner.Description;
import org.junit.runner.manipulation.NoTestsRemainException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static final a ALL = new C0730a();

    public static class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Description f48184a;

        public b(Description description) {
            this.f48184a = description;
        }

        @Override // zi.a
        public String describe() {
            return String.format("Method %s", this.f48184a.getDisplayName());
        }

        @Override // zi.a
        public boolean shouldRun(Description description) {
            if (description.isTest()) {
                return this.f48184a.equals(description);
            }
            Iterator<Description> it = description.getChildren().iterator();
            while (it.hasNext()) {
                if (shouldRun(it.next())) {
                    return true;
                }
            }
            return false;
        }
    }

    public class c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f48185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ a f48186b;

        public c(a aVar, a aVar2) {
            this.f48185a = aVar;
            this.f48186b = aVar2;
        }

        @Override // zi.a
        public String describe() {
            return this.f48185a.describe() + " and " + this.f48186b.describe();
        }

        @Override // zi.a
        public boolean shouldRun(Description description) {
            return this.f48185a.shouldRun(description) && this.f48186b.shouldRun(description);
        }
    }

    public static a matchMethodDescription(Description description) {
        return new b(description);
    }

    public void apply(Object obj) throws NoTestsRemainException {
        if (obj instanceof zi.b) {
            ((zi.b) obj).filter(this);
        }
    }

    public abstract String describe();

    public a intersect(a aVar) {
        return (aVar == this || aVar == ALL) ? this : new c(this, aVar);
    }

    public abstract boolean shouldRun(Description description);

    /* JADX INFO: renamed from: zi.a$a, reason: collision with other inner class name */
    public static class C0730a extends a {
        @Override // zi.a
        public String describe() {
            return "all tests";
        }

        @Override // zi.a
        public boolean shouldRun(Description description) {
            return true;
        }

        @Override // zi.a
        public void apply(Object obj) throws NoTestsRemainException {
        }

        @Override // zi.a
        public a intersect(a aVar) {
            return aVar;
        }
    }
}
