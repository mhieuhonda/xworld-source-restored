package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.camera.core.impl.Config;
import j$.util.Objects;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class v2 extends a3 implements u2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Config.OptionPriority f2995b = Config.OptionPriority.OPTIONAL;

    public v2(TreeMap treeMap) {
        super(treeMap);
    }

    public static v2 create() {
        return new v2(new TreeMap(a3.ID_COMPARE));
    }

    public static v2 from(Config config) {
        TreeMap treeMap = new TreeMap(a3.ID_COMPARE);
        for (Config.a aVar : config.listOptions()) {
            Set<Config.OptionPriority> priorities = config.getPriorities(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (Config.OptionPriority optionPriority : priorities) {
                arrayMap.put(optionPriority, config.retrieveOptionWithPriority(aVar, optionPriority));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new v2(treeMap);
    }

    @Override // androidx.camera.core.impl.u2
    public <ValueT> void insertOption(Config.a aVar, ValueT valuet) {
        insertOption(aVar, f2995b, valuet);
    }

    @Override // androidx.camera.core.impl.u2
    public <ValueT> ValueT removeOption(Config.a aVar) {
        return (ValueT) this.mOptions.remove(aVar);
    }

    @Override // androidx.camera.core.impl.u2
    public <ValueT> void insertOption(Config.a aVar, Config.OptionPriority optionPriority, ValueT valuet) {
        Map<Config.OptionPriority, Object> map = this.mOptions.get(aVar);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            this.mOptions.put(aVar, arrayMap);
            arrayMap.put(optionPriority, valuet);
            return;
        }
        Config.OptionPriority optionPriority2 = (Config.OptionPriority) Collections.min(map.keySet());
        if (Objects.equals(map.get(optionPriority2), valuet) || !i1.a(optionPriority2, optionPriority)) {
            map.put(optionPriority, valuet);
            return;
        }
        throw new IllegalArgumentException("Option values conflicts: " + aVar.getId() + ", existing value (" + optionPriority2 + ")=" + map.get(optionPriority2) + ", conflicting (" + optionPriority + ")=" + valuet);
    }
}
