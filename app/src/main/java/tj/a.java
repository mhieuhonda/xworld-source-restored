package tj;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.e0;
import kotlin.collections.f0;
import kotlin.collections.k0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.koin.core.definition.Kind;
import pj.d;
import rj.h;
import vj.c;
import wj.e;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f46557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f46558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinkedHashSet f46559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f46560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f46561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f46562f;

    public a() {
        this(false, 1, null);
    }

    public static /* synthetic */ d factory$default(a aVar, vj.a aVar2, Function2 definition, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar2 = null;
        }
        Intrinsics.checkNotNullParameter(definition, "definition");
        c rootScopeQualifier = e.Companion.getRootScopeQualifier();
        Kind kind = Kind.Factory;
        List listEmptyList = f0.emptyList();
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        rj.a aVar3 = new rj.a(new pj.b(rootScopeQualifier, Reflection.getOrCreateKotlinClass(Object.class), aVar2, definition, kind, listEmptyList));
        aVar.indexPrimaryType(aVar3);
        return new d(aVar, aVar3);
    }

    public static /* synthetic */ d single$default(a aVar, vj.a aVar2, boolean z10, Function2 definition, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar2 = null;
        }
        vj.a aVar3 = aVar2;
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        Intrinsics.checkNotNullParameter(definition, "definition");
        c rootScopeQualifier = e.Companion.getRootScopeQualifier();
        Kind kind = Kind.Singleton;
        List listEmptyList = f0.emptyList();
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        h hVar = new h(new pj.b(rootScopeQualifier, Reflection.getOrCreateKotlinClass(Object.class), aVar3, definition, kind, listEmptyList));
        aVar.indexPrimaryType(hVar);
        if (z10 || aVar.get_createdAtStart()) {
            aVar.prepareForCreationAtStart(hVar);
        }
        return new d(aVar, hVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return Intrinsics.areEqual(this.f46558b, ((a) obj).f46558b);
        }
        return false;
    }

    public final /* synthetic */ <T> d factory(vj.a aVar, Function2<? super yj.b, ? super uj.a, ? extends T> definition) {
        Intrinsics.checkNotNullParameter(definition, "definition");
        c rootScopeQualifier = e.Companion.getRootScopeQualifier();
        Kind kind = Kind.Factory;
        List listEmptyList = f0.emptyList();
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        rj.a aVar2 = new rj.a(new pj.b(rootScopeQualifier, Reflection.getOrCreateKotlinClass(Object.class), aVar, definition, kind, listEmptyList));
        indexPrimaryType(aVar2);
        return new d(this, aVar2);
    }

    @NotNull
    public final LinkedHashSet<h> getEagerInstances() {
        return this.f46559c;
    }

    @NotNull
    public final String getId() {
        return this.f46558b;
    }

    @NotNull
    public final List<a> getIncludedModules() {
        return this.f46562f;
    }

    @NotNull
    public final LinkedHashMap<String, rj.b> getMappings() {
        return this.f46560d;
    }

    @NotNull
    public final LinkedHashSet<vj.a> getScopes() {
        return this.f46561e;
    }

    public final boolean get_createdAtStart() {
        return this.f46557a;
    }

    public int hashCode() {
        return this.f46558b.hashCode();
    }

    public final void includes(@NotNull a... module) {
        Intrinsics.checkNotNullParameter(module, "module");
        k0.addAll(this.f46562f, module);
    }

    public final void indexPrimaryType(@NotNull rj.b instanceFactory) {
        String value;
        Intrinsics.checkNotNullParameter(instanceFactory, "instanceFactory");
        pj.b beanDefinition = instanceFactory.getBeanDefinition();
        kotlin.reflect.d primaryType = beanDefinition.getPrimaryType();
        vj.a qualifier = beanDefinition.getQualifier();
        vj.a scopeQualifier = beanDefinition.getScopeQualifier();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(bk.a.getFullName(primaryType));
        sb2.append(kotlinx.serialization.json.internal.b.COLON);
        if (qualifier == null || (value = qualifier.getValue()) == null) {
            value = "";
        }
        sb2.append(value);
        sb2.append(kotlinx.serialization.json.internal.b.COLON);
        sb2.append(scopeQualifier);
        saveMapping(sb2.toString(), instanceFactory);
    }

    public final void indexSecondaryTypes(@NotNull rj.b instanceFactory) {
        String value;
        Intrinsics.checkNotNullParameter(instanceFactory, "instanceFactory");
        pj.b beanDefinition = instanceFactory.getBeanDefinition();
        for (kotlin.reflect.d dVar : beanDefinition.getSecondaryTypes()) {
            vj.a qualifier = beanDefinition.getQualifier();
            vj.a scopeQualifier = beanDefinition.getScopeQualifier();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(bk.a.getFullName(dVar));
            sb2.append(kotlinx.serialization.json.internal.b.COLON);
            if (qualifier == null || (value = qualifier.getValue()) == null) {
                value = "";
            }
            sb2.append(value);
            sb2.append(kotlinx.serialization.json.internal.b.COLON);
            sb2.append(scopeQualifier);
            saveMapping(sb2.toString(), instanceFactory);
        }
    }

    public final boolean isLoaded() {
        return !this.f46560d.isEmpty();
    }

    @NotNull
    public final List<a> plus(@NotNull a module) {
        Intrinsics.checkNotNullParameter(module, "module");
        return f0.listOf((Object[]) new a[]{this, module});
    }

    public final void prepareForCreationAtStart(@NotNull h instanceFactory) {
        Intrinsics.checkNotNullParameter(instanceFactory, "instanceFactory");
        this.f46559c.add(instanceFactory);
    }

    public final void saveMapping(@NotNull String mapping, @NotNull rj.b factory) {
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.f46560d.put(mapping, factory);
    }

    public final void scope(@NotNull vj.a qualifier, @NotNull Function1<? super ak.c, Unit> scopeSet) {
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        Intrinsics.checkNotNullParameter(scopeSet, "scopeSet");
        scopeSet.invoke(new ak.c(qualifier, this));
        this.f46561e.add(qualifier);
    }

    public final void setEagerInstances$koin_core(@NotNull LinkedHashSet<h> linkedHashSet) {
        Intrinsics.checkNotNullParameter(linkedHashSet, "<set-?>");
        this.f46559c = linkedHashSet;
    }

    public final /* synthetic */ <T> d single(vj.a aVar, boolean z10, Function2<? super yj.b, ? super uj.a, ? extends T> definition) {
        Intrinsics.checkNotNullParameter(definition, "definition");
        c rootScopeQualifier = e.Companion.getRootScopeQualifier();
        Kind kind = Kind.Singleton;
        List listEmptyList = f0.emptyList();
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        h hVar = new h(new pj.b(rootScopeQualifier, Reflection.getOrCreateKotlinClass(Object.class), aVar, definition, kind, listEmptyList));
        indexPrimaryType(hVar);
        if (z10 || get_createdAtStart()) {
            prepareForCreationAtStart(hVar);
        }
        return new d(this, hVar);
    }

    public a(boolean z10) {
        this.f46557a = z10;
        this.f46558b = ck.b.generateId(ck.a.INSTANCE);
        this.f46559c = new LinkedHashSet();
        this.f46560d = new LinkedHashMap();
        this.f46561e = new LinkedHashSet();
        this.f46562f = new ArrayList();
    }

    public final void includes(@NotNull Collection<a> module) {
        Intrinsics.checkNotNullParameter(module, "module");
        this.f46562f.addAll(module);
    }

    @NotNull
    public final List<a> plus(@NotNull List<a> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        return p0.plus((Collection) e0.listOf(this), (Iterable) modules);
    }

    public final /* synthetic */ <T> void scope(Function1<? super ak.c, Unit> scopeSet) {
        Intrinsics.checkNotNullParameter(scopeSet, "scopeSet");
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        vj.d dVar = new vj.d(Reflection.getOrCreateKotlinClass(Object.class));
        scopeSet.invoke(new ak.c(dVar, this));
        getScopes().add(dVar);
    }

    public /* synthetic */ a(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }

    public final /* synthetic */ <T> d factory(vj.a aVar, Function2<? super yj.b, ? super uj.a, ? extends T> definition, vj.a scopeQualifier) {
        Intrinsics.checkNotNullParameter(definition, "definition");
        Intrinsics.checkNotNullParameter(scopeQualifier, "scopeQualifier");
        Kind kind = Kind.Factory;
        List listEmptyList = f0.emptyList();
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        rj.a aVar2 = new rj.a(new pj.b(scopeQualifier, Reflection.getOrCreateKotlinClass(Object.class), aVar, definition, kind, listEmptyList));
        indexPrimaryType(aVar2);
        return new d(this, aVar2);
    }

    public static /* synthetic */ d factory$default(a aVar, vj.a aVar2, Function2 definition, vj.a scopeQualifier, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar2 = null;
        }
        Intrinsics.checkNotNullParameter(definition, "definition");
        Intrinsics.checkNotNullParameter(scopeQualifier, "scopeQualifier");
        Kind kind = Kind.Factory;
        List listEmptyList = f0.emptyList();
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        rj.a aVar3 = new rj.a(new pj.b(scopeQualifier, Reflection.getOrCreateKotlinClass(Object.class), aVar2, definition, kind, listEmptyList));
        aVar.indexPrimaryType(aVar3);
        return new d(aVar, aVar3);
    }

    public static /* synthetic */ void getIncludedModules$annotations() {
    }

    public static /* synthetic */ void getMappings$annotations() {
    }

    public static /* synthetic */ void getScopes$annotations() {
    }

    public static /* synthetic */ void get_createdAtStart$annotations() {
    }
}
