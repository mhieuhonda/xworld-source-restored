package io.opencensus.trace.propagation;

import io.opencensus.internal.Utils;
import io.opencensus.trace.SpanContext;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class TextFormat {
    private static final NoopTextFormat NOOP_TEXT_FORMAT = new NoopTextFormat();

    public static abstract class Getter<C> {
        public abstract String get(C c10, String str);
    }

    public static final class NoopTextFormat extends TextFormat {
        @Override // io.opencensus.trace.propagation.TextFormat
        public <C> SpanContext extract(C c10, Getter<C> getter) {
            Utils.checkNotNull(c10, "carrier");
            Utils.checkNotNull(getter, "getter");
            return SpanContext.INVALID;
        }

        @Override // io.opencensus.trace.propagation.TextFormat
        public List<String> fields() {
            return Collections.EMPTY_LIST;
        }

        @Override // io.opencensus.trace.propagation.TextFormat
        public <C> void inject(SpanContext spanContext, C c10, Setter<C> setter) {
            Utils.checkNotNull(spanContext, "spanContext");
            Utils.checkNotNull(c10, "carrier");
            Utils.checkNotNull(setter, "setter");
        }

        private NoopTextFormat() {
        }
    }

    public static abstract class Setter<C> {
        public abstract void put(C c10, String str, String str2);
    }

    public static TextFormat getNoopTextFormat() {
        return NOOP_TEXT_FORMAT;
    }

    public abstract <C> SpanContext extract(C c10, Getter<C> getter) throws SpanContextParseException;

    public abstract List<String> fields();

    public abstract <C> void inject(SpanContext spanContext, C c10, Setter<C> setter);
}
