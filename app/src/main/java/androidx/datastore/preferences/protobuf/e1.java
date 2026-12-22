package androidx.datastore.preferences.protobuf;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes3.dex */
public final class e1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e1 f13355c = new e1();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f13356d = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentMap f13358b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1 f13357a = new m0();

    public static e1 getInstance() {
        return f13355c;
    }

    public <T> void makeImmutable(T t10) {
        schemaFor(t10).makeImmutable(t10);
    }

    public <T> void mergeFrom(T t10, h1 h1Var) throws IOException {
        mergeFrom(t10, h1Var, o.getEmptyRegistry());
    }

    public i1 registerSchema(Class<?> cls, i1 i1Var) {
        y.b(cls, "messageType");
        y.b(i1Var, "schema");
        return (i1) this.f13358b.putIfAbsent(cls, i1Var);
    }

    public i1 registerSchemaOverride(Class<?> cls, i1 i1Var) {
        y.b(cls, "messageType");
        y.b(i1Var, "schema");
        return (i1) this.f13358b.put(cls, i1Var);
    }

    public <T> i1 schemaFor(Class<T> cls) {
        i1 i1VarRegisterSchema;
        y.b(cls, "messageType");
        i1 i1VarCreateSchema = (i1) this.f13358b.get(cls);
        return (i1VarCreateSchema != null || (i1VarRegisterSchema = registerSchema(cls, (i1VarCreateSchema = this.f13357a.createSchema(cls)))) == null) ? i1VarCreateSchema : i1VarRegisterSchema;
    }

    public <T> void writeTo(T t10, Writer writer) throws IOException {
        schemaFor(t10).writeTo(t10, writer);
    }

    public <T> void mergeFrom(T t10, h1 h1Var, o oVar) throws IOException {
        schemaFor(t10).mergeFrom(t10, h1Var, oVar);
    }

    public <T> i1 schemaFor(T t10) {
        return schemaFor((Class) t10.getClass());
    }
}
