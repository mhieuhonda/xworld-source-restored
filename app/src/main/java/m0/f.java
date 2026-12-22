package m0;

import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements e {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final TreeMap f33041Suddo = new TreeMap(String.CASE_INSENSITIVE_ORDER);

    public final String Suddo(String str) {
        String str2 = (String) this.f33041Suddo.get(str);
        return str2 == null ? "" : str2;
    }
}
