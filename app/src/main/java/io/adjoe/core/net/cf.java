package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeExtensions;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.storage.Storage;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class cf {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bf f25968b = new bf();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile cf f25969c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Storage f25970a;

    public cf(Storage storage) {
        this.f25970a = storage;
    }

    public final long a() {
        Intrinsics.checkNotNullParameter("bg", v8.a.DID_METHOD_KEY);
        return this.f25970a.get("bg", 0L);
    }

    public final PlaytimeOptions b() {
        PlaytimeOptions playtimeOptions = new PlaytimeOptions();
        String str = (String) a("g", String.class, null);
        if (str != null) {
            playtimeOptions.setUserId(str);
        }
        PlaytimeExtensions playtimeExtensionsFromJson = PlaytimeExtensions.INSTANCE.fromJson((String) a("PlaytimeSubIds", String.class, null));
        if (playtimeExtensionsFromJson != null) {
            playtimeOptions.setExtensions(playtimeExtensionsFromJson);
        }
        String str2 = (String) a("h", String.class, null);
        if (str2 != null) {
            playtimeOptions.setSDKHash(str2);
        }
        playtimeOptions.setParams(new PlaytimeParams.Builder().setPlacement((String) a("aop", String.class, null)).setUaChannel((String) a("ai", String.class, null)).setUaNetwork((String) a("ah", String.class, null)).setUaSubPublisherEncrypted((String) a("auspe", String.class, null)).setUaSubPublisherCleartext((String) a("auspc", String.class, null)).build());
        return playtimeOptions;
    }

    public final Object a(String key, Class clazz, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            if (Intrinsics.areEqual(clazz, String.class)) {
                return obj == null ? this.f25970a.get(key) : this.f25970a.get(key, (String) obj);
            }
            boolean zAreEqual = true;
            if (Intrinsics.areEqual(clazz, Integer.TYPE) ? true : Intrinsics.areEqual(clazz, Integer.class)) {
                Storage storage = this.f25970a;
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                return Integer.valueOf(storage.get(key, num != null ? num.intValue() : -1));
            }
            if (Intrinsics.areEqual(clazz, Boolean.TYPE) ? true : Intrinsics.areEqual(clazz, Boolean.class)) {
                Storage storage2 = this.f25970a;
                Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                return Boolean.valueOf(storage2.get(key, bool != null ? bool.booleanValue() : false));
            }
            if (Intrinsics.areEqual(clazz, Float.TYPE) ? true : Intrinsics.areEqual(clazz, Float.class)) {
                Storage storage3 = this.f25970a;
                Float f10 = obj instanceof Float ? (Float) obj : null;
                return Float.valueOf(storage3.get(key, f10 != null ? f10.floatValue() : -1.0f));
            }
            if (Intrinsics.areEqual(clazz, Long.TYPE) ? true : Intrinsics.areEqual(clazz, Long.class)) {
                Storage storage4 = this.f25970a;
                Long l10 = obj instanceof Long ? (Long) obj : null;
                return Long.valueOf(storage4.get(key, l10 != null ? l10.longValue() : -1L));
            }
            if (!Intrinsics.areEqual(clazz, Set.class)) {
                zAreEqual = Intrinsics.areEqual(clazz, Set.class);
            }
            if (!zAreEqual) {
                throw new IllegalArgumentException("Unsupported type: ".concat(clazz.getSimpleName()));
            }
            Storage storage5 = this.f25970a;
            Set<String> setEmptySet = obj instanceof Set ? (Set) obj : null;
            if (setEmptySet == null) {
                setEmptySet = kotlin.collections.m1.emptySet();
            }
            Set<String> set = storage5.get(key, setEmptySet);
            return !set.isEmpty() ? new ConcurrentSkipListSet(set) : obj;
        } catch (ClassCastException e10) {
            e10.printStackTrace();
            return obj;
        }
    }

    public final void a(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            if (obj instanceof String) {
                this.f25970a.set(key, (String) obj);
                return;
            }
            if (obj instanceof Integer) {
                this.f25970a.set(key, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Boolean) {
                this.f25970a.set(key, ((Boolean) obj).booleanValue());
                return;
            }
            if (obj instanceof Float) {
                this.f25970a.set(key, ((Number) obj).floatValue());
                return;
            }
            if (obj instanceof Long) {
                this.f25970a.set(key, ((Number) obj).longValue());
                return;
            }
            if (obj instanceof Set) {
                Iterable iterable = (Iterable) obj;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (!(it.next() instanceof String)) {
                            throw new IllegalArgumentException("Set contains non-string elements");
                        }
                    }
                }
                Storage storage = this.f25970a;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                storage.set(key, (Set<String>) obj);
                return;
            }
            throw new IllegalArgumentException("Unsupported type: ".concat(obj.getClass().getSimpleName()));
        }
    }

    public final void a(String sdkHash) {
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        a("h", sdkHash);
    }

    public final void a(PlaytimeExtensions playtimeExtensions) {
        a("PlaytimeSubIds", String.valueOf(playtimeExtensions != null ? playtimeExtensions.toJson() : null));
    }
}
