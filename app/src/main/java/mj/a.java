package mj;

import java.util.List;
import java.util.Set;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.f0;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.time.u;
import org.jetbrains.annotations.NotNull;
import org.koin.core.definition.Kind;
import org.koin.core.error.ScopeNotCreatedException;
import rj.h;
import vj.d;
import wj.e;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public sj.b f33190a = new sj.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xj.a f33191b = new xj.a(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f33192c = new e(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wj.a f33193d = new wj.a(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final wj.c f33194e = new wj.c(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qj.a f33195f = new qj.a(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final wj.b f33196g = new wj.b();

    /* JADX INFO: renamed from: mj.a$a, reason: collision with other inner class name */
    public static final class C0477a implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f33197a;

        public C0477a(Object obj) {
            this.f33197a = obj;
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public final T invoke(yj.b _createDefinition, uj.a it) {
            Intrinsics.checkNotNullParameter(_createDefinition, "$this$_createDefinition");
            Intrinsics.checkNotNullParameter(it, "it");
            return this.f33197a;
        }
    }

    public static final class b implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ yj.b f33198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ vj.a f33199b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function0 f33200c;

        public b(yj.b bVar, vj.a aVar, Function0 function0) {
            this.f33198a = bVar;
            this.f33199b = aVar;
            this.f33200c = function0;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            yj.b bVar = this.f33198a;
            vj.a aVar = this.f33199b;
            Function0<? extends uj.a> function0 = this.f33200c;
            Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
            return bVar.get(Reflection.getOrCreateKotlinClass(Object.class), aVar, function0);
        }
    }

    public static final class c implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ yj.b f33201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ vj.a f33202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function0 f33203c;

        public c(yj.b bVar, vj.a aVar, Function0 function0) {
            this.f33201a = bVar;
            this.f33202b = aVar;
            this.f33203c = function0;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            yj.b bVar = this.f33201a;
            vj.a aVar = this.f33202b;
            Function0<? extends uj.a> function0 = this.f33203c;
            Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
            return bVar.getOrNull(Reflection.getOrCreateKotlinClass(Object.class), aVar, function0);
        }
    }

    public static /* synthetic */ yj.b createScope$default(a aVar, String str, vj.a aVar2, Object obj, d dVar, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            obj = null;
        }
        if ((i10 & 8) != 0) {
            dVar = null;
        }
        return aVar.createScope(str, aVar2, obj, dVar);
    }

    public static /* synthetic */ void declare$default(a aVar, Object obj, vj.a aVar2, List list, boolean z10, int i10, Object obj2) {
        String value;
        String value2;
        vj.a aVar3 = (i10 & 2) != 0 ? null : aVar2;
        List secondaryTypes = (i10 & 4) != 0 ? f0.emptyList() : list;
        boolean z11 = (i10 & 8) != 0 ? true : z10;
        Intrinsics.checkNotNullParameter(secondaryTypes, "secondaryTypes");
        wj.a instanceRegistry = aVar.getInstanceRegistry();
        vj.a scopeQualifier = instanceRegistry.get_koin().getScopeRegistry().getRootScope().getScopeQualifier();
        Kind kind = Kind.Scoped;
        Intrinsics.needClassReification();
        C0477a c0477a = new C0477a(obj);
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        pj.b bVar = new pj.b(scopeQualifier, Reflection.getOrCreateKotlinClass(Object.class), aVar3, c0477a, kind, secondaryTypes);
        h hVar = new h(bVar);
        kotlin.reflect.d primaryType = bVar.getPrimaryType();
        vj.a qualifier = bVar.getQualifier();
        vj.a scopeQualifier2 = bVar.getScopeQualifier();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(bk.a.getFullName(primaryType));
        sb2.append(kotlinx.serialization.json.internal.b.COLON);
        if (qualifier == null || (value = qualifier.getValue()) == null) {
            value = "";
        }
        sb2.append(value);
        sb2.append(kotlinx.serialization.json.internal.b.COLON);
        sb2.append(scopeQualifier2);
        wj.a.saveMapping$default(instanceRegistry, z11, sb2.toString(), hVar, false, 8, null);
        for (kotlin.reflect.d dVar : bVar.getSecondaryTypes()) {
            vj.a qualifier2 = bVar.getQualifier();
            vj.a scopeQualifier3 = bVar.getScopeQualifier();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(bk.a.getFullName(dVar));
            sb3.append(kotlinx.serialization.json.internal.b.COLON);
            if (qualifier2 == null || (value2 = qualifier2.getValue()) == null) {
                value2 = "";
            }
            sb3.append(value2);
            sb3.append(kotlinx.serialization.json.internal.b.COLON);
            sb3.append(scopeQualifier3);
            wj.a.saveMapping$default(instanceRegistry, z11, sb3.toString(), hVar, false, 8, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object get$default(a aVar, vj.a aVar2, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar2 = null;
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        yj.b rootScope = aVar.getScopeRegistry().getRootScope();
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return rootScope.get(Reflection.getOrCreateKotlinClass(Object.class), aVar2, function0);
    }

    public static /* synthetic */ yj.b getOrCreateScope$default(a aVar, String str, vj.a aVar2, Object obj, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            obj = null;
        }
        return aVar.getOrCreateScope(str, aVar2, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getOrNull$default(a aVar, vj.a aVar2, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar2 = null;
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        yj.b rootScope = aVar.getScopeRegistry().getRootScope();
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return rootScope.getOrNull(Reflection.getOrCreateKotlinClass(Object.class), aVar2, function0);
    }

    public static /* synthetic */ i inject$default(a aVar, vj.a aVar2, LazyThreadSafetyMode mode, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar2 = null;
        }
        if ((i10 & 2) != 0) {
            mode = ck.a.INSTANCE.defaultLazyMode();
        }
        if ((i10 & 4) != 0) {
            function0 = null;
        }
        Intrinsics.checkNotNullParameter(mode, "mode");
        yj.b rootScope = aVar.getScopeRegistry().getRootScope();
        Intrinsics.needClassReification();
        return j.lazy(mode, (Function0) new b(rootScope, aVar2, function0));
    }

    public static /* synthetic */ i injectOrNull$default(a aVar, vj.a aVar2, LazyThreadSafetyMode mode, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar2 = null;
        }
        if ((i10 & 2) != 0) {
            mode = ck.a.INSTANCE.defaultLazyMode();
        }
        if ((i10 & 4) != 0) {
            function0 = null;
        }
        Intrinsics.checkNotNullParameter(mode, "mode");
        yj.b rootScope = aVar.getScopeRegistry().getRootScope();
        Intrinsics.needClassReification();
        return j.lazy(mode, (Function0) new c(rootScope, aVar2, function0));
    }

    public static /* synthetic */ void loadModules$default(a aVar, List list, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        aVar.loadModules(list, z10, z11);
    }

    public final void close() {
        this.f33192c.close$koin_core();
        this.f33193d.close$koin_core();
        this.f33194e.close();
        this.f33195f.close();
    }

    public final void createEagerInstances() {
        this.f33190a.debug("Create eager instances ...");
        long jM5140markNowz9LOYto = u.b.INSTANCE.m5140markNowz9LOYto();
        this.f33193d.createAllEagerInstances$koin_core();
        long jM5145elapsedNowUwyO8pc = u.b.a.m5145elapsedNowUwyO8pc(jM5140markNowz9LOYto);
        this.f33190a.debug("Created eager instances in " + zj.a.m6942getInMsLRDsOJo(jM5145elapsedNowUwyO8pc) + " ms");
    }

    @NotNull
    public final yj.b createScope(@NotNull String scopeId, @NotNull vj.a qualifier, Object obj, d dVar) {
        Intrinsics.checkNotNullParameter(scopeId, "scopeId");
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        return this.f33192c.createScope(scopeId, qualifier, obj, dVar);
    }

    public final /* synthetic */ <T> void declare(T t10, vj.a aVar, List<? extends kotlin.reflect.d> secondaryTypes, boolean z10) {
        String value;
        String value2;
        Intrinsics.checkNotNullParameter(secondaryTypes, "secondaryTypes");
        wj.a instanceRegistry = getInstanceRegistry();
        vj.a scopeQualifier = instanceRegistry.get_koin().getScopeRegistry().getRootScope().getScopeQualifier();
        Kind kind = Kind.Scoped;
        Intrinsics.needClassReification();
        C0477a c0477a = new C0477a(t10);
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        pj.b bVar = new pj.b(scopeQualifier, Reflection.getOrCreateKotlinClass(Object.class), aVar, c0477a, kind, secondaryTypes);
        h hVar = new h(bVar);
        kotlin.reflect.d primaryType = bVar.getPrimaryType();
        vj.a qualifier = bVar.getQualifier();
        vj.a scopeQualifier2 = bVar.getScopeQualifier();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(bk.a.getFullName(primaryType));
        sb2.append(kotlinx.serialization.json.internal.b.COLON);
        if (qualifier == null || (value = qualifier.getValue()) == null) {
            value = "";
        }
        sb2.append(value);
        sb2.append(kotlinx.serialization.json.internal.b.COLON);
        sb2.append(scopeQualifier2);
        wj.a.saveMapping$default(instanceRegistry, z10, sb2.toString(), hVar, false, 8, null);
        for (kotlin.reflect.d dVar : bVar.getSecondaryTypes()) {
            vj.a qualifier2 = bVar.getQualifier();
            vj.a scopeQualifier3 = bVar.getScopeQualifier();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(bk.a.getFullName(dVar));
            sb3.append(kotlinx.serialization.json.internal.b.COLON);
            if (qualifier2 == null || (value2 = qualifier2.getValue()) == null) {
                value2 = "";
            }
            sb3.append(value2);
            sb3.append(kotlinx.serialization.json.internal.b.COLON);
            sb3.append(scopeQualifier3);
            wj.a.saveMapping$default(instanceRegistry, z10, sb3.toString(), hVar, false, 8, null);
        }
    }

    public final void deleteProperty(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f33194e.deleteProperty(key);
    }

    public final void deleteScope(@NotNull String scopeId) {
        Intrinsics.checkNotNullParameter(scopeId, "scopeId");
        this.f33192c.deleteScope$koin_core(scopeId);
    }

    public final /* synthetic */ <T> T get(vj.a aVar, Function0<? extends uj.a> function0) {
        yj.b rootScope = getScopeRegistry().getRootScope();
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return (T) rootScope.get(Reflection.getOrCreateKotlinClass(Object.class), aVar, function0);
    }

    public final /* synthetic */ <T> List<T> getAll() {
        yj.b rootScope = getScopeRegistry().getRootScope();
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return rootScope.getAll(Reflection.getOrCreateKotlinClass(Object.class));
    }

    @NotNull
    public final qj.a getExtensionManager() {
        return this.f33195f;
    }

    @NotNull
    public final wj.a getInstanceRegistry() {
        return this.f33193d;
    }

    @NotNull
    public final sj.b getLogger() {
        return this.f33190a;
    }

    @NotNull
    public final wj.b getOptionRegistry() {
        return this.f33196g;
    }

    @NotNull
    public final yj.b getOrCreateScope(@NotNull String scopeId, @NotNull vj.a qualifier, Object obj) {
        Intrinsics.checkNotNullParameter(scopeId, "scopeId");
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        yj.b scopeOrNull = this.f33192c.getScopeOrNull(scopeId);
        return scopeOrNull == null ? createScope$default(this, scopeId, qualifier, obj, null, 8, null) : scopeOrNull;
    }

    public final /* synthetic */ <T> T getOrNull(vj.a aVar, Function0<? extends uj.a> function0) {
        yj.b rootScope = getScopeRegistry().getRootScope();
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return (T) rootScope.getOrNull(Reflection.getOrCreateKotlinClass(Object.class), aVar, function0);
    }

    @NotNull
    public final <T> T getProperty(@NotNull String key, @NotNull T defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        T t10 = (T) this.f33194e.getProperty(key);
        return t10 == null ? defaultValue : t10;
    }

    @NotNull
    public final wj.c getPropertyRegistry() {
        return this.f33194e;
    }

    @NotNull
    public final xj.a getResolver() {
        return this.f33191b;
    }

    @NotNull
    public final yj.b getScope(@NotNull String scopeId) throws ScopeNotCreatedException {
        Intrinsics.checkNotNullParameter(scopeId, "scopeId");
        yj.b scopeOrNull = this.f33192c.getScopeOrNull(scopeId);
        if (scopeOrNull != null) {
            return scopeOrNull;
        }
        throw new ScopeNotCreatedException("No scope found for id '" + scopeId + '\'');
    }

    public final yj.b getScopeOrNull(@NotNull String scopeId) {
        Intrinsics.checkNotNullParameter(scopeId, "scopeId");
        return this.f33192c.getScopeOrNull(scopeId);
    }

    @NotNull
    public final e getScopeRegistry() {
        return this.f33192c;
    }

    public final /* synthetic */ <T> i inject(vj.a aVar, LazyThreadSafetyMode mode, Function0<? extends uj.a> function0) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        yj.b rootScope = getScopeRegistry().getRootScope();
        Intrinsics.needClassReification();
        return j.lazy(mode, (Function0) new b(rootScope, aVar, function0));
    }

    public final /* synthetic */ <T> i injectOrNull(vj.a aVar, LazyThreadSafetyMode mode, Function0<? extends uj.a> function0) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        yj.b rootScope = getScopeRegistry().getRootScope();
        Intrinsics.needClassReification();
        return j.lazy(mode, (Function0) new c(rootScope, aVar, function0));
    }

    public final void loadModules(@NotNull List<tj.a> modules, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        Set<tj.a> setFlatten = tj.b.flatten(modules);
        this.f33193d.loadModules$koin_core(setFlatten, z10);
        this.f33192c.loadScopes(setFlatten);
        if (z11) {
            createEagerInstances();
        }
    }

    public final void setProperty(@NotNull String key, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f33194e.saveProperty$koin_core(key, value);
    }

    public final void setupLogger(@NotNull sj.b logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        if (this.f33190a instanceof sj.a) {
            this.f33190a = logger;
            return;
        }
        throw new IllegalStateException(("Trying to register Koin logger '" + logger + "' but " + this.f33190a + " is already registered!").toString());
    }

    public final void unloadModules(@NotNull List<tj.a> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        this.f33193d.unloadModules$koin_core(tj.b.flatten(modules));
    }

    public static /* synthetic */ yj.b createScope$default(a aVar, String scopeId, Object obj, d dVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            obj = null;
        }
        if ((i10 & 4) != 0) {
            dVar = null;
        }
        Intrinsics.checkNotNullParameter(scopeId, "scopeId");
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return aVar.getScopeRegistry().createScope(scopeId, new d(Reflection.getOrCreateKotlinClass(Object.class)), obj, dVar);
    }

    public final /* synthetic */ <T> yj.b createScope(String scopeId, Object obj, d dVar) {
        Intrinsics.checkNotNullParameter(scopeId, "scopeId");
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return getScopeRegistry().createScope(scopeId, new d(Reflection.getOrCreateKotlinClass(Object.class)), obj, dVar);
    }

    public final /* synthetic */ <T> yj.b getOrCreateScope(String scopeId) {
        Intrinsics.checkNotNullParameter(scopeId, "scopeId");
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        d dVar = new d(Reflection.getOrCreateKotlinClass(Object.class));
        yj.b scopeOrNull = getScopeRegistry().getScopeOrNull(scopeId);
        return scopeOrNull == null ? createScope$default(this, scopeId, dVar, null, null, 12, null) : scopeOrNull;
    }

    public final <T> T getProperty(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) this.f33194e.getProperty(key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object get$default(a aVar, kotlin.reflect.d dVar, vj.a aVar2, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar2 = null;
        }
        if ((i10 & 4) != 0) {
            function0 = null;
        }
        return aVar.get(dVar, aVar2, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getOrNull$default(a aVar, kotlin.reflect.d dVar, vj.a aVar2, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar2 = null;
        }
        if ((i10 & 4) != 0) {
            function0 = null;
        }
        return aVar.getOrNull(dVar, aVar2, function0);
    }

    public final <T> T get(@NotNull kotlin.reflect.d clazz, vj.a aVar, Function0<? extends uj.a> function0) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.f33192c.getRootScope().get(clazz, aVar, function0);
    }

    public final <T> T getOrNull(@NotNull kotlin.reflect.d clazz, vj.a aVar, Function0<? extends uj.a> function0) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.f33192c.getRootScope().getOrNull(clazz, aVar, function0);
    }

    public final /* synthetic */ <T> yj.b createScope(String scopeId) {
        Intrinsics.checkNotNullParameter(scopeId, "scopeId");
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return e.createScope$default(getScopeRegistry(), scopeId, new d(Reflection.getOrCreateKotlinClass(Object.class)), null, null, 8, null);
    }

    public static /* synthetic */ yj.b createScope$default(a aVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = ck.b.generateId(ck.a.INSTANCE);
        }
        String scopeId = str;
        Intrinsics.checkNotNullParameter(scopeId, "scopeId");
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return e.createScope$default(aVar.getScopeRegistry(), scopeId, new d(Reflection.getOrCreateKotlinClass(Object.class)), null, null, 8, null);
    }

    @NotNull
    public final <T extends nj.b> yj.b createScope(@NotNull T t10) {
        Intrinsics.checkNotNullParameter(t10, "t");
        return e.createScope$default(this.f33192c, nj.e.getScopeId(t10), nj.e.getScopeName(t10), null, null, 8, null);
    }

    public static /* synthetic */ void getExtensionManager$annotations() {
    }

    public static /* synthetic */ void getInstanceRegistry$annotations() {
    }

    public static /* synthetic */ void getLogger$annotations() {
    }

    public static /* synthetic */ void getOptionRegistry$annotations() {
    }

    public static /* synthetic */ void getPropertyRegistry$annotations() {
    }

    public static /* synthetic */ void getResolver$annotations() {
    }

    public static /* synthetic */ void getScopeRegistry$annotations() {
    }
}
