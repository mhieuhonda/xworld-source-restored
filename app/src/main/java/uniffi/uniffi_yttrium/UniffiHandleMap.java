package uniffi.uniffi_yttrium;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o5.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u000bR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0016\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Luniffi/uniffi_yttrium/UniffiHandleMap;", "", a.GPS_DIRECTION_TRUE, "<init>", "()V", "obj", "", "insert", "(Ljava/lang/Object;)J", "handle", "get", "(J)Ljava/lang/Object;", "remove", "j$/util/concurrent/ConcurrentHashMap", "map", "Lj$/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/atomic/AtomicLong;", "counter", "Ljava/util/concurrent/atomic/AtomicLong;", "", "getSize", "()I", "size", "android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class UniffiHandleMap<T> {

    @NotNull
    private final ConcurrentHashMap<Long, T> map = new ConcurrentHashMap<>();

    @NotNull
    private final AtomicLong counter = new AtomicLong(0);

    @NotNull
    public final T get(long handle) throws InternalException {
        T t10 = this.map.get(Long.valueOf(handle));
        if (t10 != null) {
            return t10;
        }
        throw new InternalException("UniffiHandleMap.get: Invalid handle");
    }

    public final int getSize() {
        return this.map.size();
    }

    public final long insert(@NotNull T obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        long andAdd = this.counter.getAndAdd(1L);
        this.map.put(Long.valueOf(andAdd), obj);
        return andAdd;
    }

    @NotNull
    public final T remove(long handle) throws InternalException {
        T tRemove = this.map.remove(Long.valueOf(handle));
        if (tRemove != null) {
            return tRemove;
        }
        throw new InternalException("UniffiHandleMap: Invalid handle");
    }
}
