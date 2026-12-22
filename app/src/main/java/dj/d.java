package dj;

import cj.i;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f24254a = Collections.EMPTY_LIST;

    @Override // dj.e
    public List<Exception> validateTestClass(i iVar) {
        if (iVar.isPublic()) {
            return f24254a;
        }
        return Collections.singletonList(new Exception("The class " + iVar.getName() + " is not public."));
    }
}
