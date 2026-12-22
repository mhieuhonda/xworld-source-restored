package qi;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements b {
    public final b a(String str, String str2, String str3, Iterator it) {
        append(str);
        boolean z10 = false;
        while (it.hasNext()) {
            if (z10) {
                append(str2);
            }
            appendDescriptionOf((e) it.next());
            z10 = true;
        }
        append(str3);
        return this;
    }

    public abstract void append(char c10);

    public void append(String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            append(str.charAt(i10));
        }
    }

    @Override // qi.b
    public b appendDescriptionOf(e eVar) {
        eVar.describeTo(this);
        return this;
    }

    @Override // qi.b
    public b appendList(String str, String str2, String str3, Iterable<? extends e> iterable) {
        return a(str, str2, str3, iterable.iterator());
    }

    @Override // qi.b
    public b appendText(String str) {
        append(str);
        return this;
    }

    @Override // qi.b
    public b appendValue(Object obj) {
        if (obj == null) {
            append(kotlinx.serialization.json.internal.b.NULL);
            return this;
        }
        if (obj instanceof String) {
            e((String) obj);
            return this;
        }
        if (obj instanceof Character) {
            append('\"');
            d(((Character) obj).charValue());
            append('\"');
            return this;
        }
        if (obj instanceof Short) {
            append('<');
            append(c(obj));
            append("s>");
            return this;
        }
        if (obj instanceof Long) {
            append('<');
            append(c(obj));
            append("L>");
            return this;
        }
        if (obj instanceof Float) {
            append('<');
            append(c(obj));
            append("F>");
            return this;
        }
        if (obj.getClass().isArray()) {
            b("[", ", ", "]", new ri.a(obj));
            return this;
        }
        append('<');
        append(c(obj));
        append('>');
        return this;
    }

    @Override // qi.b
    public <T> b appendValueList(String str, String str2, String str3, T... tArr) {
        return appendValueList(str, str2, str3, Arrays.asList(tArr));
    }

    public final b b(String str, String str2, String str3, Iterator it) {
        return a(str, str2, str3, new ri.c(it));
    }

    public final String c(Object obj) {
        try {
            return String.valueOf(obj);
        } catch (Exception unused) {
            return obj.getClass().getName() + "@" + Integer.toHexString(obj.hashCode());
        }
    }

    public final void d(char c10) {
        if (c10 == '\t') {
            append("\\t");
            return;
        }
        if (c10 == '\n') {
            append("\\n");
            return;
        }
        if (c10 == '\r') {
            append("\\r");
        } else if (c10 != '\"') {
            append(c10);
        } else {
            append("\\\"");
        }
    }

    public final void e(String str) {
        append('\"');
        for (int i10 = 0; i10 < str.length(); i10++) {
            d(str.charAt(i10));
        }
        append('\"');
    }

    @Override // qi.b
    public <T> b appendValueList(String str, String str2, String str3, Iterable<T> iterable) {
        return b(str, str2, str3, iterable.iterator());
    }
}
