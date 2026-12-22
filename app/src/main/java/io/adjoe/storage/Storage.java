package io.adjoe.storage;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import io.adjoe.joshi.Joshi;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.joshi.Types;
import io.adjoe.logger.LogConfig;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0019\n\u0002\u0010\u0011\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0011H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0012J \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0014J \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0015H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0016J \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0017H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0018J&\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0019H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u001aJ;\u0010\u001f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00028\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010 J;\u0010\u001f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00028\u00002\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\b\b\u0002\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010#J1\u0010$\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00028\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c¢\u0006\u0004\b$\u0010%J1\u0010$\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00028\u00002\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!¢\u0006\u0004\b$\u0010&JA\u0010)\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b)\u0010*J7\u0010+\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c¢\u0006\u0004\b+\u0010,J;\u0010.\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010'\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\b\u0002\u0010-\u001a\u00020\u0013¢\u0006\u0004\b.\u0010/J=\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000'\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000'¢\u0006\u0004\b.\u00101JG\u00104\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0000022\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b4\u00105J=\u00106\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0000022\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c¢\u0006\u0004\b6\u00107JA\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0000\u0018\u000102\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\b\u0002\u0010-\u001a\u00020\u0013¢\u0006\u0004\b8\u00109JI\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u000002\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u000002¢\u0006\u0004\b8\u0010:J\u001a\u0010;\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b;\u0010<J \u0010;\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b;\u0010>J \u0010;\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u0011H\u0086\u0002¢\u0006\u0004\b;\u0010?J \u0010;\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0004\b;\u0010@J \u0010;\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u0015H\u0086\u0002¢\u0006\u0004\b;\u0010AJ \u0010;\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u0017H\u0086\u0002¢\u0006\u0004\b;\u0010BJ,\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00040\u00192\u0006\u0010\f\u001a\u00020\u00042\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00040\u0019H\u0086\u0002¢\u0006\u0004\b;\u0010CJ5\u0010D\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\b\b\u0002\u0010-\u001a\u00020\u0013¢\u0006\u0004\bD\u0010EJ1\u0010D\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0006\u00100\u001a\u00028\u0000¢\u0006\u0004\bD\u0010FJ5\u0010D\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\f\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\b\u0002\u0010-\u001a\u00020\u0013¢\u0006\u0004\bD\u0010HJ1\u0010D\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\f\u001a\u00020\u00042\f\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0006\u00100\u001a\u00028\u0000¢\u0006\u0004\bD\u0010IJ\u0015\u0010J\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\bJ\u0010KJ!\u0010N\u001a\u00020\u000e2\u0012\u0010M\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040L\"\u00020\u0004¢\u0006\u0004\bN\u0010OJ\u0013\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00040\u0019¢\u0006\u0004\bP\u0010QJ\u0015\u0010R\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\bR\u0010S¨\u0006T"}, d2 = {"Lio/adjoe/storage/Storage;", "", "Landroid/content/Context;", "context", "", "name", "Lio/adjoe/logger/LogConfig;", "logConfig", "Lio/adjoe/joshi/Joshi;", "joshi", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lio/adjoe/logger/LogConfig;Lio/adjoe/joshi/Joshi;)V", v8.a.DID_METHOD_KEY, "value", "", "set", "(Ljava/lang/String;Ljava/lang/String;)V", "", "(Ljava/lang/String;I)V", "", "(Ljava/lang/String;Z)V", "", "(Ljava/lang/String;F)V", "", "(Ljava/lang/String;J)V", "", "(Ljava/lang/String;Ljava/util/Set;)V", o5.a.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", "type", "logErrors", "trySetObject", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;Z)V", "Lio/adjoe/joshi/JsonAdapter;", "jsonAdapter", "(Ljava/lang/String;Ljava/lang/Object;Lio/adjoe/joshi/JsonAdapter;Z)V", "setObject", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;)V", "(Ljava/lang/String;Ljava/lang/Object;Lio/adjoe/joshi/JsonAdapter;)V", "", "elementClass", "trySetObjectList", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Class;Z)V", "setObjectList", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Class;)V", "report", "getObjectList", "(Ljava/lang/String;Ljava/lang/Class;Z)Ljava/util/List;", "default", "(Ljava/lang/String;Ljava/lang/Class;Ljava/util/List;)Ljava/util/List;", "", "valueClass", "trySetObjectMap", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/Class;Z)V", "setObjectMap", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/Class;)V", "getObjectMap", "(Ljava/lang/String;Ljava/lang/Class;Z)Ljava/util/Map;", "(Ljava/lang/String;Ljava/lang/Class;Ljava/util/Map;)Ljava/util/Map;", "get", "(Ljava/lang/String;)Ljava/lang/String;", "defaultValue", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "(Ljava/lang/String;I)I", "(Ljava/lang/String;Z)Z", "(Ljava/lang/String;F)F", "(Ljava/lang/String;J)J", "(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;", "getObject", "(Ljava/lang/String;Lio/adjoe/joshi/JsonAdapter;Z)Ljava/lang/Object;", "(Ljava/lang/String;Lio/adjoe/joshi/JsonAdapter;Ljava/lang/Object;)Ljava/lang/Object;", "objectClass", "(Ljava/lang/String;Ljava/lang/Class;Z)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;", "remove", "(Ljava/lang/String;)V", "", UserMetadata.KEYDATA_FILENAME, "removeKeys", "([Ljava/lang/String;)V", "getAllKeys", "()Ljava/util/Set;", "has", "(Ljava/lang/String;)Z", "storage_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Storage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LogConfig f27991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Joshi f27992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f27993e;

    public Storage(Context context, String name, LogConfig logConfig, Joshi joshi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(joshi, "joshi");
        this.f27989a = context;
        this.f27990b = name;
        this.f27991c = logConfig;
        this.f27992d = joshi;
        this.f27993e = j.lazy(new a(this));
    }

    public static /* synthetic */ Object getObject$default(Storage storage, String str, JsonAdapter jsonAdapter, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return storage.getObject(str, jsonAdapter, z10);
    }

    public static /* synthetic */ List getObjectList$default(Storage storage, String str, Class cls, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return storage.getObjectList(str, cls, z10);
    }

    public static /* synthetic */ Map getObjectMap$default(Storage storage, String str, Class cls, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return storage.getObjectMap(str, cls, z10);
    }

    public static /* synthetic */ void trySetObject$default(Storage storage, String str, Object obj, Class cls, boolean z10, int i10, Object obj2) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        storage.trySetObject(str, obj, (Class<Object>) cls, z10);
    }

    public static /* synthetic */ void trySetObjectList$default(Storage storage, String str, List list, Class cls, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        storage.trySetObjectList(str, list, cls, z10);
    }

    public static /* synthetic */ void trySetObjectMap$default(Storage storage, String str, Map map, Class cls, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        storage.trySetObjectMap(str, map, cls, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(String str, Pair pair, Exception exc) {
        LogConfig logConfig = this.f27991c;
        if (logConfig == null) {
            return;
        }
        logConfig.getLogger().error(str).withTag(this.f27991c.getLogTag()).withData((Pair<String, ? extends Object>[]) new Pair[]{pair}).withError(exc).log();
    }

    public final float get(String key, float defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((SharedPreferences) this.f27993e.getValue()).getFloat(key, defaultValue);
    }

    public final Set<String> getAllKeys() {
        return ((SharedPreferences) this.f27993e.getValue()).getAll().keySet();
    }

    public final <T> T getObject(String key, JsonAdapter<T> jsonAdapter, T t10) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(jsonAdapter, "jsonAdapter");
        try {
            String string = ((SharedPreferences) this.f27993e.getValue()).getString(key, null);
            if (string != null) {
                T tFromJson = jsonAdapter.fromJson(string);
                if (tFromJson != null) {
                    return tFromJson;
                }
            }
            return t10;
        } catch (Exception e10) {
            a("Cached object deserialization error", m.to("Key", key), e10);
            return t10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> List<T> getObjectList(String key, Class<T> elementClass, List<? extends T> list) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(elementClass, "elementClass");
        Intrinsics.checkNotNullParameter(list, "default");
        try {
            String string = ((SharedPreferences) this.f27993e.getValue()).getString(key, null);
            if (string != null) {
                List<T> list2 = (List) this.f27992d.adapter(Types.newParameterizedType(List.class, elementClass)).lenient().fromJson(string);
                if (list2 != null) {
                    return list2;
                }
            }
            return list;
        } catch (Exception e10) {
            a("Cached list deserialization error", m.to("Key", key), e10);
            return list;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> Map<String, T> getObjectMap(String key, Class<T> valueClass, Map<String, ? extends T> map) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(valueClass, "valueClass");
        Intrinsics.checkNotNullParameter(map, "default");
        try {
            String string = ((SharedPreferences) this.f27993e.getValue()).getString(key, null);
            if (string != null) {
                Map<String, T> map2 = (Map) this.f27992d.adapter(Types.newParameterizedType(Map.class, String.class, valueClass)).lenient().fromJson(string);
                if (map2 != null) {
                    return map2;
                }
            }
            return map;
        } catch (Exception e10) {
            a("Cached map deserialization error", m.to("Key", key), e10);
            return map;
        }
    }

    public final boolean has(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((SharedPreferences) this.f27993e.getValue()).contains(key);
    }

    public final void remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ((SharedPreferences) this.f27993e.getValue()).edit().remove(key).apply();
    }

    public final void removeKeys(String... keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        SharedPreferences.Editor editorEdit = ((SharedPreferences) this.f27993e.getValue()).edit();
        for (String str : keys) {
            editorEdit.remove(str);
        }
        if (editorEdit.commit()) {
            return;
        }
        Pair<String, ? extends Object> pair = m.to("Keys", keys);
        LogConfig logConfig = this.f27991c;
        if (logConfig == null) {
            return;
        }
        logConfig.getLogger().warn("Error trying to remove stored data").withTag(this.f27991c.getLogTag()).withData(pair).log();
    }

    public final void set(String key, float value) {
        Intrinsics.checkNotNullParameter(key, "key");
        ((SharedPreferences) this.f27993e.getValue()).edit().putFloat(key, value).apply();
    }

    public final <T> void setObject(String key, T value, Class<T> type) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        set(key, this.f27992d.adapter((Class) type).toJson(value));
    }

    public final <T> void setObjectList(String key, List<? extends T> value, Class<T> elementClass) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(elementClass, "elementClass");
        set(key, this.f27992d.adapter(Types.newParameterizedType(List.class, elementClass)).toJson(value));
    }

    public final <T> void setObjectMap(String key, Map<String, ? extends T> value, Class<T> valueClass) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(valueClass, "valueClass");
        set(key, this.f27992d.adapter(Types.newParameterizedType(Map.class, String.class, valueClass)).toJson(value));
    }

    public final <T> void trySetObject(String key, T value, Class<T> type, boolean logErrors) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            set(key, this.f27992d.adapter((Class) type).toJson(value));
        } catch (Exception e10) {
            if (logErrors) {
                a("Object serialization error", m.to("Key", key), e10);
            }
        }
    }

    public final <T> void trySetObjectList(String key, List<? extends T> value, Class<T> elementClass, boolean logErrors) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(elementClass, "elementClass");
        try {
            set(key, this.f27992d.adapter(Types.newParameterizedType(List.class, elementClass)).toJson(value));
        } catch (Exception e10) {
            if (logErrors) {
                a("List serialization error", m.to("Key", key), e10);
            }
        }
    }

    public final <T> void trySetObjectMap(String key, Map<String, ? extends T> value, Class<T> valueClass, boolean logErrors) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(valueClass, "valueClass");
        try {
            set(key, this.f27992d.adapter(Types.newParameterizedType(Map.class, String.class, valueClass)).toJson(value));
        } catch (Exception e10) {
            if (logErrors) {
                a("Map serialization error", m.to("Key", key), e10);
            }
        }
    }

    public static /* synthetic */ Object getObject$default(Storage storage, String str, Class cls, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return storage.getObject(str, cls, z10);
    }

    public static /* synthetic */ void trySetObject$default(Storage storage, String str, Object obj, JsonAdapter jsonAdapter, boolean z10, int i10, Object obj2) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        storage.trySetObject(str, obj, (JsonAdapter<Object>) jsonAdapter, z10);
    }

    public final int get(String key, int defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((SharedPreferences) this.f27993e.getValue()).getInt(key, defaultValue);
    }

    public final void set(String key, int value) {
        Intrinsics.checkNotNullParameter(key, "key");
        ((SharedPreferences) this.f27993e.getValue()).edit().putInt(key, value).apply();
    }

    public final <T> void setObject(String key, T value, JsonAdapter<T> jsonAdapter) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(jsonAdapter, "jsonAdapter");
        set(key, jsonAdapter.toJson(value));
    }

    public final long get(String key, long defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((SharedPreferences) this.f27993e.getValue()).getLong(key, defaultValue);
    }

    public final void set(String key, long value) {
        Intrinsics.checkNotNullParameter(key, "key");
        ((SharedPreferences) this.f27993e.getValue()).edit().putLong(key, value).apply();
    }

    public final <T> T getObject(String key, JsonAdapter<T> jsonAdapter, boolean report) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(jsonAdapter, "jsonAdapter");
        try {
            String string = ((SharedPreferences) this.f27993e.getValue()).getString(key, null);
            if (string == null) {
                return null;
            }
            return jsonAdapter.fromJson(string);
        } catch (Exception e10) {
            if (report) {
                a("Cached object deserialization error", m.to("Key", key), e10);
            }
            return null;
        }
    }

    public final <T> void trySetObject(String key, T value, JsonAdapter<T> jsonAdapter, boolean logErrors) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(jsonAdapter, "jsonAdapter");
        try {
            set(key, jsonAdapter.toJson(value));
        } catch (Exception e10) {
            if (logErrors) {
                a("Object serialization error", m.to("Key", key), e10);
            }
        }
    }

    public final String get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((SharedPreferences) this.f27993e.getValue()).getString(key, null);
    }

    public final <T> List<T> getObjectList(String key, Class<T> elementClass, boolean report) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(elementClass, "elementClass");
        try {
            String string = ((SharedPreferences) this.f27993e.getValue()).getString(key, null);
            if (string == null) {
                return null;
            }
            return (List) this.f27992d.adapter(Types.newParameterizedType(List.class, elementClass)).lenient().fromJson(string);
        } catch (Exception e10) {
            if (report) {
                a("Cached list deserialization error", m.to("Key", key), e10);
            }
            return null;
        }
    }

    public final <T> Map<String, T> getObjectMap(String key, Class<T> valueClass, boolean report) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(valueClass, "valueClass");
        try {
            String string = ((SharedPreferences) this.f27993e.getValue()).getString(key, null);
            if (string == null) {
                return null;
            }
            return (Map) this.f27992d.adapter(Types.newParameterizedType(Map.class, String.class, valueClass)).lenient().fromJson(string);
        } catch (Exception e10) {
            if (report) {
                a("Cached map deserialization error", m.to("Key", key), e10);
            }
            return null;
        }
    }

    public final void set(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((SharedPreferences) this.f27993e.getValue()).edit().putString(key, value).apply();
    }

    public final String get(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String string = ((SharedPreferences) this.f27993e.getValue()).getString(key, defaultValue);
        return string == null ? defaultValue : string;
    }

    public final void set(String key, Set<String> value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((SharedPreferences) this.f27993e.getValue()).edit().putStringSet(key, p0.toSet(value)).apply();
    }

    public final Set<String> get(String key, Set<String> defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Set<String> stringSet = ((SharedPreferences) this.f27993e.getValue()).getStringSet(key, p0.toSet(defaultValue));
        return stringSet == null ? defaultValue : stringSet;
    }

    public final <T> T getObject(String key, Class<T> objectClass, T t10) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(objectClass, "objectClass");
        try {
            String string = ((SharedPreferences) this.f27993e.getValue()).getString(key, null);
            if (string != null) {
                T tFromJson = this.f27992d.adapter((Class) objectClass).lenient().fromJson(string);
                if (tFromJson != null) {
                    return tFromJson;
                }
            }
            return t10;
        } catch (Exception e10) {
            a("Cached object deserialization error", m.to("Key", key), e10);
            return t10;
        }
    }

    public final void set(String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        ((SharedPreferences) this.f27993e.getValue()).edit().putBoolean(key, value).apply();
    }

    public final boolean get(String key, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((SharedPreferences) this.f27993e.getValue()).getBoolean(key, defaultValue);
    }

    public final <T> T getObject(String key, Class<T> objectClass, boolean report) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(objectClass, "objectClass");
        try {
            String string = ((SharedPreferences) this.f27993e.getValue()).getString(key, null);
            if (string == null) {
                return null;
            }
            return this.f27992d.adapter((Class) objectClass).lenient().fromJson(string);
        } catch (Exception e10) {
            if (report) {
                a("Cached object deserialization error", m.to("Key", key), e10);
            }
            return null;
        }
    }
}
