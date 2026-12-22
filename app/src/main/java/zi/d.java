package zi;

import java.util.Comparator;
import org.junit.runner.Description;

/* JADX INFO: loaded from: classes7.dex */
public class d implements Comparator {
    public static final d NULL = new d(new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparator f48188a;

    public static class a implements Comparator {
        @Override // java.util.Comparator
        public int compare(Description description, Description description2) {
            return 0;
        }
    }

    public d(Comparator<Description> comparator) {
        this.f48188a = comparator;
    }

    public void apply(Object obj) {
        if (obj instanceof c) {
            ((c) obj).sort(this);
        }
    }

    @Override // java.util.Comparator
    public int compare(Description description, Description description2) {
        return this.f48188a.compare(description, description2);
    }
}
