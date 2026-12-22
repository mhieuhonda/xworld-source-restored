package rxhttp.wrapper.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.http.message.r;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class JSONStringer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f45364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f45365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f45366c;

    public enum Scope {
        EMPTY_ARRAY,
        NONEMPTY_ARRAY,
        EMPTY_OBJECT,
        DANGLING_KEY,
        NONEMPTY_OBJECT,
        NULL
    }

    public interface a {
    }

    public JSONStringer() {
        this.f45364a = new StringBuilder();
        this.f45365b = new ArrayList();
        this.f45366c = null;
    }

    public final void a() throws JSONException {
        Scope scopeF = f();
        if (scopeF == Scope.NONEMPTY_OBJECT) {
            this.f45364a.append(kotlinx.serialization.json.internal.b.COMMA);
        } else if (scopeF != Scope.EMPTY_OBJECT) {
            throw new JSONException("Nesting problem");
        }
        d();
        g(Scope.DANGLING_KEY);
    }

    public JSONStringer array() throws JSONException {
        return e(Scope.EMPTY_ARRAY, "[");
    }

    public final void b() throws JSONException {
        if (this.f45365b.isEmpty()) {
            return;
        }
        Scope scopeF = f();
        if (scopeF == Scope.EMPTY_ARRAY) {
            g(Scope.NONEMPTY_ARRAY);
            d();
        } else if (scopeF == Scope.NONEMPTY_ARRAY) {
            this.f45364a.append(kotlinx.serialization.json.internal.b.COMMA);
            d();
        } else if (scopeF == Scope.DANGLING_KEY) {
            this.f45364a.append(this.f45366c == null ? ":" : ": ");
            g(Scope.NONEMPTY_OBJECT);
        } else if (scopeF != Scope.NULL) {
            throw new JSONException("Nesting problem");
        }
    }

    public JSONStringer c(Scope scope, Scope scope2, String str) throws JSONException {
        Scope scopeF = f();
        if (scopeF != scope2 && scopeF != scope) {
            throw new JSONException("Nesting problem");
        }
        this.f45365b.remove(r3.size() - 1);
        if (scopeF == scope2) {
            d();
        }
        this.f45364a.append(str);
        return this;
    }

    public final void d() {
        if (this.f45366c == null) {
            return;
        }
        this.f45364a.append(he.f.LINE_SEPARATOR_UNIX);
        for (int i10 = 0; i10 < this.f45365b.size(); i10++) {
            this.f45364a.append(this.f45366c);
        }
    }

    public JSONStringer e(Scope scope, String str) throws JSONException {
        if (this.f45365b.isEmpty() && this.f45364a.length() > 0) {
            throw new JSONException("Nesting problem: multiple top-level roots");
        }
        b();
        this.f45365b.add(scope);
        this.f45364a.append(str);
        return this;
    }

    public JSONStringer endArray() throws JSONException {
        return c(Scope.EMPTY_ARRAY, Scope.NONEMPTY_ARRAY, "]");
    }

    public JSONStringer endObject() throws JSONException {
        return c(Scope.EMPTY_OBJECT, Scope.NONEMPTY_OBJECT, "}");
    }

    public final Scope f() throws JSONException {
        if (this.f45365b.isEmpty()) {
            throw new JSONException("Nesting problem");
        }
        return (Scope) this.f45365b.get(r0.size() - 1);
    }

    public final void g(Scope scope) {
        this.f45365b.set(r0.size() - 1, scope);
    }

    public final void h(String str) {
        this.f45364a.append("\"");
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\f') {
                this.f45364a.append("\\f");
            } else if (cCharAt == '\r') {
                this.f45364a.append("\\r");
            } else if (cCharAt != '\"' && cCharAt != '\\') {
                switch (cCharAt) {
                    case '\b':
                        this.f45364a.append("\\b");
                        break;
                    case '\t':
                        this.f45364a.append("\\t");
                        break;
                    case '\n':
                        this.f45364a.append("\\n");
                        break;
                    default:
                        if (cCharAt <= 31) {
                            this.f45364a.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                        } else {
                            this.f45364a.append(cCharAt);
                        }
                        break;
                }
            } else {
                StringBuilder sb2 = this.f45364a;
                sb2.append('\\');
                sb2.append(cCharAt);
            }
        }
        this.f45364a.append("\"");
    }

    public JSONStringer key(String str) throws JSONException {
        if (str == null) {
            throw new JSONException("Names must be non-null");
        }
        a();
        h(str);
        return this;
    }

    public JSONStringer object() throws JSONException {
        return e(Scope.EMPTY_OBJECT, "{");
    }

    public JSONStringer setSerializeCallback(a aVar) {
        return this;
    }

    public String toString() {
        if (this.f45364a.length() == 0) {
            return null;
        }
        return this.f45364a.toString();
    }

    public JSONStringer value(Object obj) throws JSONException {
        if (this.f45365b.isEmpty()) {
            throw new JSONException("Nesting problem");
        }
        if (obj instanceof JSONArray) {
            write((JSONArray) obj);
            return this;
        }
        if (obj instanceof JSONObject) {
            write((JSONObject) obj);
            return this;
        }
        if (obj instanceof Collection) {
            write((Collection<?>) obj);
            return this;
        }
        if (obj instanceof Map) {
            write((Map<?, ?>) obj);
            return this;
        }
        b();
        if (obj == null || (obj instanceof Boolean) || obj == JSONObject.NULL) {
            this.f45364a.append(obj);
            return this;
        }
        if (obj instanceof Number) {
            this.f45364a.append(JSONObject.numberToString((Number) obj));
            return this;
        }
        h(obj.toString());
        return this;
    }

    public JSONStringer write(Collection<?> collection) throws JSONException {
        array();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            value(it.next());
        }
        endArray();
        return this;
    }

    public JSONStringer(int i10) {
        this.f45364a = new StringBuilder();
        this.f45365b = new ArrayList();
        char[] cArr = new char[i10];
        Arrays.fill(cArr, r.SP);
        this.f45366c = new String(cArr);
    }

    public JSONStringer write(Map<?, ?> map) throws JSONException {
        object();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            key(entry.getKey().toString()).value(entry.getValue());
        }
        endObject();
        return this;
    }

    public JSONStringer write(JSONArray jSONArray) throws JSONException {
        array();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            value(jSONArray.opt(i10));
        }
        endArray();
        return this;
    }

    public JSONStringer write(JSONObject jSONObject) throws JSONException {
        object();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String string = itKeys.next().toString();
            key(string).value(jSONObject.opt(string));
        }
        endObject();
        return this;
    }

    public JSONStringer value(boolean z10) throws JSONException {
        if (!this.f45365b.isEmpty()) {
            b();
            this.f45364a.append(z10);
            return this;
        }
        throw new JSONException("Nesting problem");
    }

    public JSONStringer value(double d10) throws JSONException {
        if (!this.f45365b.isEmpty()) {
            b();
            this.f45364a.append(JSONObject.numberToString(Double.valueOf(d10)));
            return this;
        }
        throw new JSONException("Nesting problem");
    }

    public JSONStringer value(long j10) throws JSONException {
        if (!this.f45365b.isEmpty()) {
            b();
            this.f45364a.append(j10);
            return this;
        }
        throw new JSONException("Nesting problem");
    }
}
