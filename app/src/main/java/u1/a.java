package u1;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import u1.b;

/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f46628e = new HashMap();

    public Map.Entry<Object, Object> ceil(Object obj) {
        if (contains(obj)) {
            return ((b.c) this.f46628e.get(obj)).f46636d;
        }
        return null;
    }

    public boolean contains(Object obj) {
        return this.f46628e.containsKey(obj);
    }

    @Override // u1.b
    public b.c get(Object obj) {
        return (b.c) this.f46628e.get(obj);
    }

    @Override // u1.b
    public Object putIfAbsent(@NonNull Object obj, @NonNull Object obj2) {
        b.c cVar = get(obj);
        if (cVar != null) {
            return cVar.f46634b;
        }
        this.f46628e.put(obj, b(obj, obj2));
        return null;
    }

    @Override // u1.b
    public Object remove(@NonNull Object obj) {
        Object objRemove = super.remove(obj);
        this.f46628e.remove(obj);
        return objRemove;
    }
}
