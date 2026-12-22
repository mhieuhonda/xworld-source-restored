package androidx.camera.core.impl;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface Config {

    public enum OptionPriority {
        ALWAYS_OVERRIDE,
        HIGH_PRIORITY_REQUIRED,
        REQUIRED,
        OPTIONAL
    }

    public static abstract class a {
        public static <T> a create(String str, Class<?> cls) {
            return create(str, cls, null);
        }

        public abstract String getId();

        public abstract Object getToken();

        public abstract Class<Object> getValueClass();

        public static <T> a create(String str, Class<?> cls, Object obj) {
            return new i(str, cls, obj);
        }
    }

    public interface b {
        boolean onOptionMatched(a aVar);
    }

    boolean containsOption(a aVar);

    void findOptions(String str, b bVar);

    OptionPriority getOptionPriority(a aVar);

    Set<OptionPriority> getPriorities(a aVar);

    Set<a> listOptions();

    <ValueT> ValueT retrieveOption(a aVar);

    <ValueT> ValueT retrieveOption(a aVar, ValueT valuet);

    <ValueT> ValueT retrieveOptionWithPriority(a aVar, OptionPriority optionPriority);
}
