package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class i implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator f31805a;

    public i(Iterator<Map.Entry<Object, Object>> it) {
        this.f31805a = it;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f31805a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f31805a.remove();
    }

    @Override // java.util.Iterator
    public Map.Entry<Object, Object> next() {
        Map.Entry<Object, Object> entry = (Map.Entry) this.f31805a.next();
        entry.getValue();
        return entry;
    }
}
