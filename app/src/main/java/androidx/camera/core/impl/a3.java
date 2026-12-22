package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.camera.core.impl.Config;
import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class a3 implements Config {
    protected static final Comparator<Config.a> ID_COMPARE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a3 f2666a;
    protected final TreeMap<Config.a, Map<Config.OptionPriority, Object>> mOptions;

    static {
        Comparator<Config.a> comparator = new Comparator() { // from class: androidx.camera.core.impl.z2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((Config.a) obj).getId().compareTo(((Config.a) obj2).getId());
            }
        };
        ID_COMPARE = comparator;
        f2666a = new a3(new TreeMap(comparator));
    }

    public a3(TreeMap treeMap) {
        this.mOptions = treeMap;
    }

    public static a3 emptyBundle() {
        return f2666a;
    }

    public static a3 from(Config config) {
        if (a3.class.equals(config.getClass())) {
            return (a3) config;
        }
        TreeMap treeMap = new TreeMap(ID_COMPARE);
        for (Config.a aVar : config.listOptions()) {
            Set<Config.OptionPriority> priorities = config.getPriorities(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (Config.OptionPriority optionPriority : priorities) {
                arrayMap.put(optionPriority, config.retrieveOptionWithPriority(aVar, optionPriority));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new a3(treeMap);
    }

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public boolean containsOption(Config.a aVar) {
        return this.mOptions.containsKey(aVar);
    }

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public void findOptions(String str, Config.b bVar) {
        for (Map.Entry<Config.a, Map<Config.OptionPriority, Object>> entry : this.mOptions.tailMap(Config.a.create(str, Void.class)).entrySet()) {
            if (!entry.getKey().getId().startsWith(str) || !bVar.onOptionMatched(entry.getKey())) {
                return;
            }
        }
    }

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public Config.OptionPriority getOptionPriority(Config.a aVar) {
        Map<Config.OptionPriority, Object> map = this.mOptions.get(aVar);
        if (map != null) {
            return (Config.OptionPriority) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public Set<Config.OptionPriority> getPriorities(Config.a aVar) {
        Map<Config.OptionPriority, Object> map = this.mOptions.get(aVar);
        return map == null ? Collections.EMPTY_SET : DesugarCollections.unmodifiableSet(map.keySet());
    }

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public Set<Config.a> listOptions() {
        return DesugarCollections.unmodifiableSet(this.mOptions.keySet());
    }

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public <ValueT> ValueT retrieveOption(Config.a aVar) {
        Map<Config.OptionPriority, Object> map = this.mOptions.get(aVar);
        if (map != null) {
            return (ValueT) map.get((Config.OptionPriority) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public <ValueT> ValueT retrieveOptionWithPriority(Config.a aVar, Config.OptionPriority optionPriority) {
        Map<Config.OptionPriority, Object> map = this.mOptions.get(aVar);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + aVar);
        }
        if (map.containsKey(optionPriority)) {
            return (ValueT) map.get(optionPriority);
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar + " with priority=" + optionPriority);
    }

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public <ValueT> ValueT retrieveOption(Config.a aVar, ValueT valuet) {
        Map<Config.OptionPriority, Object> map = this.mOptions.get(aVar);
        return map == null ? valuet : (ValueT) map.get((Config.OptionPriority) Collections.min(map.keySet()));
    }
}
