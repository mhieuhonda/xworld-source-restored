package t3;

import java.util.Map;
import kotlin.jvm.internal.markers.KMutableMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b implements Map.Entry, KMutableMap.Entry {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f45869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f45870d;

    public c(@NotNull i iVar, Object obj, Object obj2) {
        super(obj, obj2);
        this.f45869c = iVar;
        this.f45870d = obj2;
    }

    @Override // t3.b, java.util.Map.Entry
    public Object getValue() {
        return this.f45870d;
    }

    @Override // java.util.Map.Entry
    public void setValue(Object obj) {
        this.f45870d = obj;
    }

    @Override // t3.b, java.util.Map.Entry
    public Object setValue(Object obj) {
        Object value = getValue();
        setValue(obj);
        this.f45869c.setValue(getKey(), obj);
        return value;
    }
}
