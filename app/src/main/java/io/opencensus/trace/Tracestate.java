package io.opencensus.trace;

import io.opencensus.internal.Utils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import v8.a;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Tracestate {
    private static final int KEY_MAX_SIZE = 256;
    private static final int MAX_KEY_VALUE_PAIRS = 32;
    private static final int VALUE_MAX_SIZE = 256;

    public static final class Builder {
        private static final Tracestate EMPTY = Tracestate.create(Collections.EMPTY_LIST);
        private ArrayList<Entry> entries;
        private final Tracestate parent;

        public Tracestate build() {
            ArrayList<Entry> arrayList = this.entries;
            return arrayList == null ? this.parent : Tracestate.create(arrayList);
        }

        public Builder remove(String str) {
            Utils.checkNotNull(str, a.DID_METHOD_KEY);
            if (this.entries == null) {
                this.entries = new ArrayList<>(this.parent.getEntries());
            }
            for (int i10 = 0; i10 < this.entries.size(); i10++) {
                if (this.entries.get(i10).getKey().equals(str)) {
                    this.entries.remove(i10);
                    return this;
                }
            }
            return this;
        }

        public Builder set(String str, String str2) {
            Entry entryCreate = Entry.create(str, str2);
            if (this.entries == null) {
                this.entries = new ArrayList<>(this.parent.getEntries());
            }
            int i10 = 0;
            while (true) {
                if (i10 >= this.entries.size()) {
                    break;
                }
                if (this.entries.get(i10).getKey().equals(entryCreate.getKey())) {
                    this.entries.remove(i10);
                    break;
                }
                i10++;
            }
            this.entries.add(0, entryCreate);
            return this;
        }

        private Builder(Tracestate tracestate) {
            Utils.checkNotNull(tracestate, "parent");
            this.parent = tracestate;
            this.entries = null;
        }
    }

    public static abstract class Entry {
        public static Entry create(String str, String str2) {
            Utils.checkNotNull(str, a.DID_METHOD_KEY);
            Utils.checkNotNull(str2, "value");
            Utils.checkArgument(Tracestate.validateKey(str), "Invalid key %s", str);
            Utils.checkArgument(Tracestate.validateValue(str2), "Invalid value %s", str2);
            return new AutoValue_Tracestate_Entry(str, str2);
        }

        public abstract String getKey();

        public abstract String getValue();
    }

    public static Builder builder() {
        return new Builder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Tracestate create(List<Entry> list) {
        Utils.checkState(list.size() <= 32, "Invalid size");
        return new AutoValue_Tracestate(DesugarCollections.unmodifiableList(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean validateKey(String str) {
        if (str.length() > 256 || str.isEmpty() || str.charAt(0) < 'a' || str.charAt(0) > 'z') {
            return false;
        }
        for (int i10 = 1; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if ((cCharAt < 'a' || cCharAt > 'z') && !((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '_' || cCharAt == '-' || cCharAt == '*' || cCharAt == '/')) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean validateValue(String str) {
        if (str.length() > 256 || str.charAt(str.length() - 1) == ' ') {
            return false;
        }
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == ',' || cCharAt == '=' || cCharAt < ' ' || cCharAt > '~') {
                return false;
            }
        }
        return true;
    }

    public String get(String str) {
        for (Entry entry : getEntries()) {
            if (entry.getKey().equals(str)) {
                return entry.getValue();
            }
        }
        return null;
    }

    public abstract List<Entry> getEntries();

    public Builder toBuilder() {
        return new Builder();
    }
}
