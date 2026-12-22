package v3;

import java.util.Map;
import kotlin.jvm.internal.markers.KMutableMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b extends t3.b implements Map.Entry, KMutableMap.Entry {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f47004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f47005d;

    public b(@NotNull Map<Object, a> map, Object obj, @NotNull a aVar) {
        super(obj, aVar.getValue());
        this.f47004c = map;
        this.f47005d = aVar;
    }

    @Override // t3.b, java.util.Map.Entry
    public Object getValue() {
        return this.f47005d.getValue();
    }

    @Override // t3.b, java.util.Map.Entry
    public Object setValue(Object obj) {
        Object value = this.f47005d.getValue();
        this.f47005d = this.f47005d.withValue(obj);
        this.f47004c.put(getKey(), this.f47005d);
        return value;
    }
}
