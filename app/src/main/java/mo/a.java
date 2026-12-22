package mo;

import java.util.List;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import rxhttp.wrapper.param.Method;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ho.j f33287i;

    public a(String str, Method method) {
        super(str, method);
    }

    @Override // mo.b, mo.q, mo.j
    public abstract /* synthetic */ q add(String str, Object obj);

    @Override // mo.b, mo.q, mo.j
    public /* bridge */ /* synthetic */ q addAll(@NotNull Map map) {
        return i.a(this, map);
    }

    @Override // mo.b, mo.q, mo.j
    public /* bridge */ /* synthetic */ q addAllEncodedQuery(String str, List list) {
        return i.b(this, str, list);
    }

    @Override // mo.b, mo.q, mo.h
    public /* bridge */ /* synthetic */ q addAllHeader(@NotNull Map map) {
        return g.a(this, map);
    }

    @Override // mo.b, mo.q, mo.j
    public /* bridge */ /* synthetic */ q addAllQuery(String str, List list) {
        return i.d(this, str, list);
    }

    @Override // mo.b, mo.q, mo.h
    public /* bridge */ /* synthetic */ q addHeader(String str) {
        return g.c(this, str);
    }

    @Override // mo.b, mo.q, mo.h
    public /* bridge */ /* synthetic */ q addNonAsciiHeader(String str, String str2) {
        return g.e(this, str, str2);
    }

    @Override // mo.b, mo.q, mo.m
    public final RequestBody buildRequestBody() {
        RequestBody requestBody = getRequestBody();
        return this.f33287i != null ? new no.a(requestBody, this.f33287i) : requestBody;
    }

    @Override // mo.b, mo.q, mo.h
    public /* bridge */ /* synthetic */ String getHeader(String str) {
        return g.f(this, str);
    }

    @Override // mo.b, mo.q, mo.m
    public abstract /* synthetic */ RequestBody getRequestBody();

    @Override // mo.b, mo.q, mo.h
    public /* bridge */ /* synthetic */ q removeAllHeader(String str) {
        return g.g(this, str);
    }

    @Override // mo.b, mo.q, mo.h
    public /* bridge */ /* synthetic */ q setAllHeader(@NotNull Map map) {
        return g.h(this, map);
    }

    @Override // mo.b, mo.q, mo.j
    public /* bridge */ /* synthetic */ q setEncodedQuery(String str, Object obj) {
        return i.f(this, str, obj);
    }

    @Override // mo.b, mo.q, mo.h
    public /* bridge */ /* synthetic */ q setHeader(String str, String str2) {
        return g.i(this, str, str2);
    }

    @Override // mo.b, mo.q, mo.h
    public /* bridge */ /* synthetic */ q setNonAsciiHeader(String str, String str2) {
        return g.j(this, str, str2);
    }

    public final a setProgressCallback(int i10, ho.i iVar) {
        this.f33287i = new ho.j(i10, iVar);
        return (a) self();
    }

    @Override // mo.b, mo.q, mo.j
    public /* bridge */ /* synthetic */ q setQuery(String str, Object obj) {
        return i.g(this, str, obj);
    }

    @Override // mo.b, mo.q, mo.h
    public /* bridge */ /* synthetic */ q setRangeHeader(long j10) {
        return g.k(this, j10);
    }

    @Override // mo.b, mo.q, mo.j
    public /* bridge */ /* synthetic */ q tag(Object obj) {
        return i.h(this, obj);
    }

    @Override // mo.b, mo.q, mo.j
    public /* bridge */ /* synthetic */ q addAllEncodedQuery(@NotNull Map map) {
        return i.c(this, map);
    }

    @Override // mo.b, mo.q, mo.h
    public /* bridge */ /* synthetic */ q addAllHeader(Headers headers) {
        return g.b(this, headers);
    }

    @Override // mo.b, mo.q, mo.j
    public /* bridge */ /* synthetic */ q addAllQuery(@NotNull Map map) {
        return i.e(this, map);
    }

    @Override // mo.b, mo.q, mo.h
    public /* bridge */ /* synthetic */ q addHeader(String str, String str2) {
        return g.d(this, str, str2);
    }

    @Override // mo.b, mo.q, mo.h
    public /* bridge */ /* synthetic */ q setRangeHeader(long j10, long j11) {
        return g.l(this, j10, j11);
    }
}
