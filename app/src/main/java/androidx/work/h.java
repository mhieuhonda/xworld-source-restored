package androidx.work;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f15789a = j.tagWithPrefix("InputMerger");

    public static h fromClassName(String str) {
        try {
            return (h) Class.forName(str).newInstance();
        } catch (Exception e10) {
            j.get().error(f15789a, "Trouble instantiating + " + str, e10);
            return null;
        }
    }

    @NonNull
    public abstract d merge(@NonNull List<d> list);
}
