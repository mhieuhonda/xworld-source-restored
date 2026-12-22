package io.opencensus.tags.propagation;

import io.opencensus.tags.TagContext;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class TagContextTextFormat {

    public static abstract class Getter<C> {
        public abstract String get(C c10, String str);
    }

    public static abstract class Setter<C> {
        public abstract void put(C c10, String str, String str2);
    }

    public abstract <C> TagContext extract(C c10, Getter<C> getter) throws TagContextDeserializationException;

    public abstract List<String> fields();

    public abstract <C> void inject(TagContext tagContext, C c10, Setter<C> setter) throws TagContextSerializationException;
}
