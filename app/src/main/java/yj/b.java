package yj;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.f0;
import kotlin.collections.k0;
import kotlin.collections.m;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.koin.core.definition.Kind;
import org.koin.core.error.ClosedScopeException;
import org.koin.core.error.MissingPropertyException;
import org.koin.core.error.MissingScopeValueException;
import org.koin.core.error.NoDefinitionFoundException;
import org.koin.core.logger.Level;
import rj.f;
import vj.d;
import wj.a;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vj.a f47962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f47964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f47965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final mj.a f47966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f47967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f47968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashSet f47969h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ThreadLocal f47970i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f47971j;

    public static final class a implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f47973b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ vj.a f47974c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ List f47975d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f47976e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f47977f;

        /* JADX INFO: renamed from: yj.b$a$a, reason: collision with other inner class name */
        public static final class C0712a implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Object f47978a;

            public C0712a(Object obj) {
                this.f47978a = obj;
            }

            /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public final T invoke(b bVar, uj.a it) {
                Intrinsics.checkNotNullParameter(bVar, "<this>");
                Intrinsics.checkNotNullParameter(it, "it");
                return this.f47978a;
            }
        }

        public a(T t10, vj.a aVar, List<? extends kotlin.reflect.d> list, boolean z10, boolean z11) {
            this.f47973b = t10;
            this.f47974c = aVar;
            this.f47975d = list;
            this.f47976e = z10;
            this.f47977f = z11;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m6812invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m6812invoke() {
            Function2 c0712a;
            String value;
            String value2;
            wj.a instanceRegistry = b.this.get_koin().getInstanceRegistry();
            Object obj = this.f47973b;
            vj.a scopeQualifier = b.this.getScopeQualifier();
            String id2 = b.this.getId();
            vj.a aVar = this.f47974c;
            List list = this.f47975d;
            boolean z10 = this.f47976e;
            boolean z11 = this.f47977f;
            Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
            kotlin.reflect.d orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(bk.a.getFullName(orCreateKotlinClass));
            sb2.append(kotlinx.serialization.json.internal.b.COLON);
            sb2.append((aVar == null || (value2 = aVar.getValue()) == null) ? "" : value2);
            sb2.append(kotlinx.serialization.json.internal.b.COLON);
            sb2.append(scopeQualifier);
            String string = sb2.toString();
            rj.b bVar = instanceRegistry.getInstances().get(string);
            f fVar = bVar instanceof f ? (f) bVar : null;
            if (fVar != null) {
                fVar.saveValue(id2, obj);
                return;
            }
            if (z11) {
                Intrinsics.needClassReification();
                c0712a = new C0712a(obj);
            } else {
                c0712a = new a.b(orCreateKotlinClass);
            }
            Kind kind = Kind.Scoped;
            Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
            pj.b bVar2 = new pj.b(scopeQualifier, Reflection.getOrCreateKotlinClass(Object.class), aVar, c0712a, kind, list);
            f fVar2 = new f(bVar2, z11);
            wj.a.saveMapping$default(instanceRegistry, z10, string, fVar2, false, 8, null);
            for (kotlin.reflect.d dVar : bVar2.getSecondaryTypes()) {
                vj.a qualifier = bVar2.getQualifier();
                vj.a scopeQualifier2 = bVar2.getScopeQualifier();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(bk.a.getFullName(dVar));
                sb3.append(kotlinx.serialization.json.internal.b.COLON);
                if (qualifier == null || (value = qualifier.getValue()) == null) {
                    value = "";
                }
                sb3.append(value);
                sb3.append(kotlinx.serialization.json.internal.b.COLON);
                sb3.append(scopeQualifier2);
                wj.a.saveMapping$default(instanceRegistry, z10, sb3.toString(), fVar2, false, 8, null);
            }
            fVar2.saveValue(id2, obj);
        }
    }

    /* JADX INFO: renamed from: yj.b$b, reason: collision with other inner class name */
    public static final class C0713b implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ vj.a f47980b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function0 f47981c;

        public C0713b(vj.a aVar, Function0<? extends uj.a> function0) {
            this.f47980b = aVar;
            this.f47981c = function0;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            b bVar = b.this;
            vj.a aVar = this.f47980b;
            Function0<? extends uj.a> function0 = this.f47981c;
            Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
            return bVar.get(Reflection.getOrCreateKotlinClass(Object.class), aVar, function0);
        }
    }

    public static final class c implements Function0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ vj.a f47983b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function0 f47984c;

        public c(vj.a aVar, Function0<? extends uj.a> function0) {
            this.f47983b = aVar;
            this.f47984c = function0;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            b bVar = b.this;
            vj.a aVar = this.f47983b;
            Function0<? extends uj.a> function0 = this.f47984c;
            Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
            return bVar.getOrNull(Reflection.getOrCreateKotlinClass(Object.class), aVar, function0);
        }
    }

    public /* synthetic */ b(vj.a aVar, String str, boolean z10, d dVar, mj.a aVar2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, str, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? null : dVar, aVar2);
    }

    public static final Unit c(b bVar) {
        m mVar;
        bVar.f47966e.getLogger().debug("|- (-) Scope - id:'" + bVar.f47963b + '\'');
        Iterator it = bVar.f47969h.iterator();
        while (it.hasNext()) {
            ((yj.c) it.next()).onScopeClose(bVar);
        }
        bVar.f47969h.clear();
        bVar.f47971j = true;
        bVar.f47968g = null;
        ThreadLocal threadLocal = bVar.f47970i;
        if (threadLocal != null && (mVar = (m) threadLocal.get()) != null) {
            mVar.clear();
        }
        bVar.f47970i = null;
        bVar.f47966e.getScopeRegistry().deleteScope$koin_core(bVar);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void declare$default(b bVar, Object obj, vj.a aVar, List list, boolean z10, boolean z11, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        vj.a aVar2 = aVar;
        if ((i10 & 4) != 0) {
            list = f0.emptyList();
        }
        List secondaryTypes = list;
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        boolean z12 = z10;
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        Intrinsics.checkNotNullParameter(secondaryTypes, "secondaryTypes");
        ck.a aVar3 = ck.a.INSTANCE;
        Intrinsics.needClassReification();
        aVar3.m3901synchronized(bVar, bVar.new a(obj, aVar2, secondaryTypes, z12, z11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object get$default(b bVar, vj.a aVar, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return bVar.get(Reflection.getOrCreateKotlinClass(Object.class), aVar, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getOrNull$default(b bVar, vj.a aVar, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return bVar.getOrNull(Reflection.getOrCreateKotlinClass(Object.class), aVar, function0);
    }

    public static /* synthetic */ Object getWithParameters$default(b bVar, kotlin.reflect.d dVar, vj.a aVar, uj.a aVar2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        if ((i10 & 4) != 0) {
            aVar2 = null;
        }
        return bVar.getWithParameters(dVar, aVar, aVar2);
    }

    public static /* synthetic */ i inject$default(b bVar, vj.a aVar, LazyThreadSafetyMode mode, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            mode = LazyThreadSafetyMode.SYNCHRONIZED;
        }
        if ((i10 & 4) != 0) {
            function0 = null;
        }
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.needClassReification();
        return j.lazy(mode, (Function0) bVar.new C0713b(aVar, function0));
    }

    public static /* synthetic */ i injectOrNull$default(b bVar, vj.a aVar, LazyThreadSafetyMode mode, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            mode = LazyThreadSafetyMode.SYNCHRONIZED;
        }
        if ((i10 & 4) != 0) {
            function0 = null;
        }
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.needClassReification();
        return j.lazy(mode, (Function0) bVar.new c(aVar, function0));
    }

    public final void b(m mVar) {
        mVar.removeFirstOrNull();
        if (mVar.isEmpty()) {
            ThreadLocal threadLocal = this.f47970i;
            if (threadLocal != null) {
                threadLocal.remove();
            }
            this.f47970i = null;
        }
    }

    public final void close() {
        ck.a.INSTANCE.m3901synchronized(this, new Function0() { // from class: yj.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return b.c(this.f47961a);
            }
        });
    }

    public final void create$koin_core(@NotNull List<b> links) {
        Intrinsics.checkNotNullParameter(links, "links");
        this.f47967f.addAll(links);
    }

    public final m d() {
        m mVar;
        ThreadLocal threadLocal = this.f47970i;
        if (threadLocal != null && (mVar = (m) threadLocal.get()) != null) {
            return mVar;
        }
        m mVar2 = new m();
        ThreadLocal threadLocal2 = new ThreadLocal();
        this.f47970i = threadLocal2;
        threadLocal2.set(mVar2);
        return mVar2;
    }

    public final /* synthetic */ <T> void declare(T t10, vj.a aVar, List<? extends kotlin.reflect.d> secondaryTypes, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(secondaryTypes, "secondaryTypes");
        ck.a aVar2 = ck.a.INSTANCE;
        Intrinsics.needClassReification();
        aVar2.m3901synchronized(this, new a(t10, aVar, secondaryTypes, z10, z11));
    }

    public final m e(uj.a aVar) {
        m mVarD = d();
        mVarD.addFirst(aVar);
        return mVarD;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(kotlin.reflect.d r9, vj.a r10, uj.a r11) {
        /*
            r8 = this;
            mj.a r0 = r8.f47966e
            sj.b r0 = r0.getLogger()
            org.koin.core.logger.Level r1 = org.koin.core.logger.Level.DEBUG
            org.koin.core.logger.Level r0 = r0.getLevel()
            int r0 = r0.compareTo(r1)
            if (r0 > 0) goto Lc0
            java.lang.String r0 = ""
            r2 = 39
            if (r10 == 0) goto L2e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = " with qualifier '"
            r3.append(r4)
            r3.append(r10)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            if (r3 != 0) goto L2f
        L2e:
            r3 = r0
        L2f:
            boolean r4 = r8.f47964c
            if (r4 == 0) goto L34
            goto L4a
        L34:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = " - scope:'"
            r0.append(r4)
            java.lang.String r4 = r8.f47963b
            r0.append(r4)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
        L4a:
            mj.a r4 = r8.f47966e
            sj.b r4 = r4.getLogger()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "|- '"
            r5.append(r6)
            java.lang.String r7 = bk.a.getFullName(r9)
            r5.append(r7)
            r5.append(r2)
            r5.append(r3)
            r5.append(r0)
            java.lang.String r0 = "..."
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            r4.display(r1, r0)
            kotlin.time.u$b r0 = kotlin.time.u.b.INSTANCE
            long r2 = r0.m5140markNowz9LOYto()
            java.lang.Object r10 = r8.h(r10, r9, r11)
            kotlin.time.v r11 = new kotlin.time.v
            long r2 = kotlin.time.u.b.a.m5145elapsedNowUwyO8pc(r2)
            r0 = 0
            r11.<init>(r10, r2, r0)
            long r2 = r11.m5162getDurationUwyO8pc()
            mj.a r10 = r8.f47966e
            sj.b r10 = r10.getLogger()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r6)
            java.lang.String r9 = bk.a.getFullName(r9)
            r0.append(r9)
            java.lang.String r9 = "' in "
            r0.append(r9)
            double r2 = zj.a.m6942getInMsLRDsOJo(r2)
            r0.append(r2)
            java.lang.String r9 = " ms"
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r10.display(r1, r9)
            java.lang.Object r9 = r11.getValue()
            return r9
        Lc0:
            java.lang.Object r9 = r8.h(r10, r9, r11)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: yj.b.f(kotlin.reflect.d, vj.a, uj.a):java.lang.Object");
    }

    public final Object g(rj.d dVar) {
        return this.f47966e.getResolver().resolveFromContext(this, dVar);
    }

    public final /* synthetic */ <T> T get(vj.a aVar, Function0<? extends uj.a> function0) {
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return (T) get(Reflection.getOrCreateKotlinClass(Object.class), aVar, function0);
    }

    public final /* synthetic */ <T> List<T> getAll() {
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return getAll(Reflection.getOrCreateKotlinClass(Object.class));
    }

    public final boolean getClosed() {
        return this.f47971j;
    }

    @NotNull
    public final String getId() {
        return this.f47963b;
    }

    @NotNull
    public final mj.a getKoin() {
        return this.f47966e;
    }

    @NotNull
    public final ArrayList<b> getLinkedScopes$koin_core() {
        return this.f47967f;
    }

    @NotNull
    public final sj.b getLogger() {
        return this.f47966e.getLogger();
    }

    public final /* synthetic */ <T> T getOrNull(vj.a aVar, Function0<? extends uj.a> function0) {
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return (T) getOrNull(Reflection.getOrCreateKotlinClass(Object.class), aVar, function0);
    }

    public final <T> T getOrNull$koin_core(@NotNull rj.d ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            return (T) getWithParameters(ctx.getClazz(), ctx.getQualifier(), ctx.getParameters());
        } catch (ClosedScopeException unused) {
            this.f47966e.getLogger().debug("* Scope closed - no instance found for " + bk.a.getFullName(ctx.getClazz()) + " on scope " + this);
            return null;
        } catch (NoDefinitionFoundException unused2) {
            this.f47966e.getLogger().debug("* No instance found for type '" + bk.a.getFullName(ctx.getClazz()) + "' on scope '" + this + '\'');
            return null;
        }
    }

    public final ThreadLocal<m<uj.a>> getParameterStack$koin_core() {
        return this.f47970i;
    }

    @NotNull
    public final <T> T getProperty(@NotNull String key, @NotNull T defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return (T) this.f47966e.getProperty(key, defaultValue);
    }

    public final <T> T getPropertyOrNull(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) this.f47966e.getProperty(key);
    }

    @NotNull
    public final b getScope(@NotNull String scopeID) {
        Intrinsics.checkNotNullParameter(scopeID, "scopeID");
        return getKoin().getScope(scopeID);
    }

    public final d getScopeArchetype() {
        return this.f47965d;
    }

    @NotNull
    public final vj.a getScopeQualifier() {
        return this.f47962a;
    }

    public final /* synthetic */ <T> T getSource() {
        T t10 = (T) getSourceValue();
        Intrinsics.reifiedOperationMarker(2, o5.a.GPS_DIRECTION_TRUE);
        return t10;
    }

    public final Object getSourceValue() {
        return this.f47968g;
    }

    public final <T> T getWithParameters(@NotNull kotlin.reflect.d clazz, vj.a aVar, uj.a aVar2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) f(clazz, aVar, aVar2);
    }

    @NotNull
    public final mj.a get_koin() {
        return this.f47966e;
    }

    public final Object h(vj.a aVar, kotlin.reflect.d dVar, uj.a aVar2) throws ClosedScopeException {
        if (!this.f47971j) {
            return i(aVar2, new rj.d(this.f47966e.getLogger(), this, dVar, aVar, aVar2));
        }
        throw new ClosedScopeException("Scope '" + this.f47963b + "' is closed");
    }

    public final Object i(uj.a aVar, rj.d dVar) {
        if (aVar == null) {
            return g(dVar);
        }
        sj.b logger = this.f47966e.getLogger();
        Level level = Level.DEBUG;
        if (logger.getLevel().compareTo(level) <= 0) {
            logger.display(level, "| >> parameters " + aVar);
        }
        m mVarE = e(aVar);
        try {
            return g(dVar);
        } finally {
            this.f47966e.getLogger().debug("| << parameters");
            b(mVarE);
        }
    }

    public final /* synthetic */ <T> i inject(vj.a aVar, LazyThreadSafetyMode mode, Function0<? extends uj.a> function0) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.needClassReification();
        return j.lazy(mode, (Function0) new C0713b(aVar, function0));
    }

    public final /* synthetic */ <T> i injectOrNull(vj.a aVar, LazyThreadSafetyMode mode, Function0<? extends uj.a> function0) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.needClassReification();
        return j.lazy(mode, (Function0) new c(aVar, function0));
    }

    public final boolean isNotClosed() {
        return !getClosed();
    }

    public final boolean isRoot() {
        return this.f47964c;
    }

    public final void linkTo(@NotNull b... scopes) {
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        if (this.f47964c) {
            throw new IllegalStateException("Can't add scope link to a root scope");
        }
        this.f47967f.addAll(0, z.toList(scopes));
    }

    public final void registerCallback(@NotNull yj.c callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f47969h.add(callback);
    }

    public final void setParameterStack$koin_core(ThreadLocal<m<uj.a>> threadLocal) {
        this.f47970i = threadLocal;
    }

    public final void setSourceValue(Object obj) {
        this.f47968g = obj;
    }

    @NotNull
    public String toString() {
        return "['" + this.f47963b + "']";
    }

    public final void unlink(@NotNull b... scopes) {
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        if (this.f47964c) {
            throw new IllegalStateException("Can't remove scope link to a root scope");
        }
        k0.removeAll(this.f47967f, scopes);
    }

    public b(@NotNull vj.a scopeQualifier, @NotNull String id2, boolean z10, d dVar, @NotNull mj.a _koin) {
        Intrinsics.checkNotNullParameter(scopeQualifier, "scopeQualifier");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(_koin, "_koin");
        this.f47962a = scopeQualifier;
        this.f47963b = id2;
        this.f47964c = z10;
        this.f47965d = dVar;
        this.f47966e = _koin;
        this.f47967f = new ArrayList();
        this.f47969h = new LinkedHashSet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object get$default(b bVar, kotlin.reflect.d dVar, vj.a aVar, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        if ((i10 & 4) != 0) {
            function0 = null;
        }
        return bVar.get(dVar, aVar, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getOrNull$default(b bVar, kotlin.reflect.d dVar, vj.a aVar, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        if ((i10 & 4) != 0) {
            function0 = null;
        }
        return bVar.getOrNull(dVar, aVar, function0);
    }

    public final <T> T get(@NotNull kotlin.reflect.d clazz, vj.a aVar, Function0<? extends uj.a> function0) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) f(clazz, aVar, function0 != null ? function0.invoke() : null);
    }

    @NotNull
    public final <T> List<T> getAll(@NotNull kotlin.reflect.d clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        List<T> all$koin_core = this.f47966e.getInstanceRegistry().getAll$koin_core(clazz, new rj.d(this.f47966e.getLogger(), this, clazz, null, null, 24, null));
        ArrayList arrayList = this.f47967f;
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            k0.addAll(arrayList2, ((b) it.next()).getAll(clazz));
        }
        return p0.plus((Collection) all$koin_core, (Iterable) arrayList2);
    }

    public final <T> T getOrNull(@NotNull kotlin.reflect.d clazz, vj.a aVar, Function0<? extends uj.a> function0) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            return (T) get(clazz, aVar, function0);
        } catch (ClosedScopeException unused) {
            this.f47966e.getLogger().debug("* Scope closed - no instance found for " + bk.a.getFullName(clazz) + " on scope " + this);
            return null;
        } catch (MissingScopeValueException unused2) {
            this.f47966e.getLogger().debug("* No Scoped value found for type '" + bk.a.getFullName(clazz) + "' on scope '" + this + '\'');
            return null;
        } catch (NoDefinitionFoundException unused3) {
            this.f47966e.getLogger().debug("* No instance found for type '" + bk.a.getFullName(clazz) + "' on scope '" + this + '\'');
            return null;
        }
    }

    @NotNull
    public final <T> T getProperty(@NotNull String key) throws MissingPropertyException {
        Intrinsics.checkNotNullParameter(key, "key");
        T t10 = (T) this.f47966e.getProperty(key);
        if (t10 != null) {
            return t10;
        }
        throw new MissingPropertyException("Property '" + key + "' not found");
    }

    public static /* synthetic */ void getParameterStack$koin_core$annotations() {
    }

    public static /* synthetic */ void getSourceValue$annotations() {
    }

    public static /* synthetic */ void get_koin$annotations() {
    }
}
