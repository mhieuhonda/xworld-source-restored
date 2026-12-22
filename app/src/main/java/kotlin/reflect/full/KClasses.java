package kotlin.reflect.full;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.c1;
import kotlin.collections.e0;
import kotlin.collections.g0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KParameter;
import kotlin.reflect.d;
import kotlin.reflect.f;
import kotlin.reflect.g;
import kotlin.reflect.h;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.KClassImpl;
import kotlin.reflect.jvm.internal.KFunctionImpl;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.descriptors.j;
import kotlin.reflect.jvm.internal.impl.descriptors.w;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.d0;
import kotlin.reflect.jvm.internal.impl.types.j0;
import kotlin.reflect.jvm.internal.impl.utils.b;
import kotlin.reflect.n;
import kotlin.reflect.o;
import kotlin.reflect.p;
import kotlin.reflect.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class KClasses {

    public static final class a extends b.f {
        @Override // kotlin.reflect.jvm.internal.impl.utils.b.AbstractC0463b, kotlin.reflect.jvm.internal.impl.utils.b.e
        public boolean beforeChildren(@NotNull q current) {
            Intrinsics.checkNotNullParameter(current, "current");
            ((LinkedList) this.result).add(current);
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Iterable a(q qVar) {
        f classifier = qVar.getClassifier();
        Function0 function0 = null;
        Object[] objArr = 0;
        d dVar = classifier instanceof d ? (d) classifier : null;
        if (dVar == null) {
            throw new KotlinReflectionInternalError("Supertype not a class: " + qVar);
        }
        List<q> supertypes = dVar.getSupertypes();
        if (qVar.getArguments().isEmpty()) {
            return supertypes;
        }
        Intrinsics.checkNotNull(qVar, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
        TypeSubstitutor typeSubstitutorCreate = TypeSubstitutor.create(((KTypeImpl) qVar).getType());
        List<q> list = supertypes;
        ArrayList arrayList = new ArrayList(g0.collectionSizeOrDefault(list, 10));
        for (q qVar2 : list) {
            Intrinsics.checkNotNull(qVar2, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            d0 d0VarSubstitute = typeSubstitutorCreate.substitute(((KTypeImpl) qVar2).getType(), Variance.INVARIANT);
            if (d0VarSubstitute == null) {
                throw new KotlinReflectionInternalError("Type substitution failed: " + qVar2 + " (" + qVar + ')');
            }
            Intrinsics.checkNotNullExpressionValue(d0VarSubstitute, "substitutor.substitute((…: $supertype ($current)\")");
            arrayList.add(new KTypeImpl(d0VarSubstitute, function0, 2, objArr == true ? 1 : 0));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T> T cast(@NotNull d dVar, Object obj) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        if (dVar.isInstance(obj)) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of kotlin.reflect.full.KClasses.cast");
            return obj;
        }
        throw new TypeCastException("Value cannot be cast to " + dVar.getQualifiedName());
    }

    @NotNull
    public static final <T> T createInstance(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Iterator<T> it = dVar.getConstructors().iterator();
        T t10 = null;
        boolean z10 = false;
        T t11 = null;
        while (true) {
            if (it.hasNext()) {
                T next = it.next();
                List parameters = ((h) next).getParameters();
                if (!(parameters instanceof Collection) || !parameters.isEmpty()) {
                    Iterator<T> it2 = parameters.iterator();
                    while (it2.hasNext()) {
                        if (!((KParameter) it2.next()).isOptional()) {
                            break;
                        }
                    }
                }
                if (z10) {
                    break;
                }
                z10 = true;
                t11 = next;
            } else if (z10) {
                t10 = t11;
            }
        }
        h hVar = (h) t10;
        if (hVar != null) {
            return (T) hVar.callBy(c1.emptyMap());
        }
        throw new IllegalArgumentException("Class should have a single no-arg constructor: " + dVar);
    }

    public static final boolean d(KCallableImpl kCallableImpl) {
        return kCallableImpl.getDescriptor().getExtensionReceiverParameter() != null;
    }

    public static final boolean e(KCallableImpl kCallableImpl) {
        return !d(kCallableImpl);
    }

    public static final Iterable f(o tmp0, d dVar) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (Iterable) tmp0.invoke(dVar);
    }

    @NotNull
    public static final Collection<d> getAllSuperclasses(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Collection<q> allSupertypes = getAllSupertypes(dVar);
        ArrayList arrayList = new ArrayList(g0.collectionSizeOrDefault(allSupertypes, 10));
        for (q qVar : allSupertypes) {
            f classifier = qVar.getClassifier();
            d dVar2 = classifier instanceof d ? (d) classifier : null;
            if (dVar2 == null) {
                throw new KotlinReflectionInternalError("Supertype not a class: " + qVar);
            }
            arrayList.add(dVar2);
        }
        return arrayList;
    }

    public static /* synthetic */ void getAllSuperclasses$annotations(d dVar) {
    }

    @NotNull
    public static final Collection<q> getAllSupertypes(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Object objDfs = kotlin.reflect.jvm.internal.impl.utils.b.dfs(dVar.getSupertypes(), kotlin.reflect.full.a.INSTANCE, new b.h(), new a());
        Intrinsics.checkNotNullExpressionValue(objDfs, "dfs(\n        supertypes,…        }\n        }\n    )");
        return (Collection) objDfs;
    }

    public static /* synthetic */ void getAllSupertypes$annotations(d dVar) {
    }

    public static final d getCompanionObject(@NotNull d dVar) {
        Object next;
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Iterator<T> it = dVar.getNestedClasses().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            d dVar2 = (d) next;
            Intrinsics.checkNotNull(dVar2, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            if (((KClassImpl) dVar2).getDescriptor().isCompanionObject()) {
                break;
            }
        }
        return (d) next;
    }

    public static /* synthetic */ void getCompanionObject$annotations(d dVar) {
    }

    public static final Object getCompanionObjectInstance(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        d companionObject = getCompanionObject(dVar);
        if (companionObject != null) {
            return companionObject.getObjectInstance();
        }
        return null;
    }

    public static /* synthetic */ void getCompanionObjectInstance$annotations(d dVar) {
    }

    @NotNull
    public static final Collection<h> getDeclaredFunctions(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Collection<KCallableImpl> declaredMembers = ((KClassImpl.Data) ((KClassImpl) dVar).getData().invoke()).getDeclaredMembers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : declaredMembers) {
            if (obj instanceof h) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void getDeclaredFunctions$annotations(d dVar) {
    }

    @NotNull
    public static final Collection<h> getDeclaredMemberExtensionFunctions(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Collection<KCallableImpl> declaredNonStaticMembers = ((KClassImpl.Data) ((KClassImpl) dVar).getData().invoke()).getDeclaredNonStaticMembers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : declaredNonStaticMembers) {
            KCallableImpl kCallableImpl = (KCallableImpl) obj;
            if (d(kCallableImpl) && (kCallableImpl instanceof h)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void getDeclaredMemberExtensionFunctions$annotations(d dVar) {
    }

    @NotNull
    public static final <T> Collection<p> getDeclaredMemberExtensionProperties(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Collection<KCallableImpl> declaredNonStaticMembers = ((KClassImpl.Data) ((KClassImpl) dVar).getData().invoke()).getDeclaredNonStaticMembers();
        ArrayList arrayList = new ArrayList();
        for (T t10 : declaredNonStaticMembers) {
            KCallableImpl kCallableImpl = (KCallableImpl) t10;
            if (d(kCallableImpl) && (kCallableImpl instanceof p)) {
                arrayList.add(t10);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void getDeclaredMemberExtensionProperties$annotations(d dVar) {
    }

    @NotNull
    public static final Collection<h> getDeclaredMemberFunctions(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Collection<KCallableImpl> declaredNonStaticMembers = ((KClassImpl.Data) ((KClassImpl) dVar).getData().invoke()).getDeclaredNonStaticMembers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : declaredNonStaticMembers) {
            KCallableImpl kCallableImpl = (KCallableImpl) obj;
            if (e(kCallableImpl) && (kCallableImpl instanceof h)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void getDeclaredMemberFunctions$annotations(d dVar) {
    }

    @NotNull
    public static final <T> Collection<o> getDeclaredMemberProperties(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Collection<KCallableImpl> declaredNonStaticMembers = ((KClassImpl.Data) ((KClassImpl) dVar).getData().invoke()).getDeclaredNonStaticMembers();
        ArrayList arrayList = new ArrayList();
        for (T t10 : declaredNonStaticMembers) {
            KCallableImpl kCallableImpl = (KCallableImpl) t10;
            if (e(kCallableImpl) && (kCallableImpl instanceof o)) {
                arrayList.add(t10);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void getDeclaredMemberProperties$annotations(d dVar) {
    }

    @NotNull
    public static final Collection<kotlin.reflect.c> getDeclaredMembers(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        return ((KClassImpl.Data) ((KClassImpl) dVar).getData().invoke()).getDeclaredMembers();
    }

    public static /* synthetic */ void getDeclaredMembers$annotations(d dVar) {
    }

    @NotNull
    public static final q getDefaultType(@NotNull final d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        j0 defaultType = ((KClassImpl) dVar).getDescriptor().getDefaultType();
        Intrinsics.checkNotNullExpressionValue(defaultType, "this as KClassImpl<*>).descriptor.defaultType");
        return new KTypeImpl(defaultType, new Function0<Type>() { // from class: kotlin.reflect.full.KClasses$defaultType$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Type invoke() {
                return ((KClassImpl) dVar).getJClass();
            }
        });
    }

    public static /* synthetic */ void getDefaultType$annotations(d dVar) {
    }

    @NotNull
    public static final Collection<h> getFunctions(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Collection<kotlin.reflect.c> members = dVar.getMembers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : members) {
            if (obj instanceof h) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void getFunctions$annotations(d dVar) {
    }

    @NotNull
    public static final Collection<h> getMemberExtensionFunctions(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Collection<KCallableImpl> allNonStaticMembers = ((KClassImpl.Data) ((KClassImpl) dVar).getData().invoke()).getAllNonStaticMembers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : allNonStaticMembers) {
            KCallableImpl kCallableImpl = (KCallableImpl) obj;
            if (d(kCallableImpl) && (kCallableImpl instanceof h)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void getMemberExtensionFunctions$annotations(d dVar) {
    }

    @NotNull
    public static final <T> Collection<p> getMemberExtensionProperties(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Collection<KCallableImpl> allNonStaticMembers = ((KClassImpl.Data) ((KClassImpl) dVar).getData().invoke()).getAllNonStaticMembers();
        ArrayList arrayList = new ArrayList();
        for (T t10 : allNonStaticMembers) {
            KCallableImpl kCallableImpl = (KCallableImpl) t10;
            if (d(kCallableImpl) && (kCallableImpl instanceof p)) {
                arrayList.add(t10);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void getMemberExtensionProperties$annotations(d dVar) {
    }

    @NotNull
    public static final Collection<h> getMemberFunctions(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Collection<KCallableImpl> allNonStaticMembers = ((KClassImpl.Data) ((KClassImpl) dVar).getData().invoke()).getAllNonStaticMembers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : allNonStaticMembers) {
            KCallableImpl kCallableImpl = (KCallableImpl) obj;
            if (e(kCallableImpl) && (kCallableImpl instanceof h)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void getMemberFunctions$annotations(d dVar) {
    }

    @NotNull
    public static final <T> Collection<o> getMemberProperties(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Collection<KCallableImpl> allNonStaticMembers = ((KClassImpl.Data) ((KClassImpl) dVar).getData().invoke()).getAllNonStaticMembers();
        ArrayList arrayList = new ArrayList();
        for (T t10 : allNonStaticMembers) {
            KCallableImpl kCallableImpl = (KCallableImpl) t10;
            if (e(kCallableImpl) && (kCallableImpl instanceof o)) {
                arrayList.add(t10);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void getMemberProperties$annotations(d dVar) {
    }

    public static final <T> h getPrimaryConstructor(@NotNull d dVar) {
        T next;
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Iterator<T> it = ((KClassImpl) dVar).getConstructors().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            h hVar = (h) next;
            Intrinsics.checkNotNull(hVar, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KFunctionImpl");
            w descriptor = ((KFunctionImpl) hVar).getDescriptor();
            Intrinsics.checkNotNull(descriptor, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ConstructorDescriptor");
            if (((j) descriptor).isPrimary()) {
                break;
            }
        }
        return (h) next;
    }

    public static /* synthetic */ void getPrimaryConstructor$annotations(d dVar) {
    }

    @NotNull
    public static final Collection<h> getStaticFunctions(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Collection<KCallableImpl> allStaticMembers = ((KClassImpl.Data) ((KClassImpl) dVar).getData().invoke()).getAllStaticMembers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : allStaticMembers) {
            if (obj instanceof h) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void getStaticFunctions$annotations(d dVar) {
    }

    @NotNull
    public static final Collection<n> getStaticProperties(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Collection<KCallableImpl> allStaticMembers = ((KClassImpl.Data) ((KClassImpl) dVar).getData().invoke()).getAllStaticMembers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : allStaticMembers) {
            KCallableImpl kCallableImpl = (KCallableImpl) obj;
            if (e(kCallableImpl) && (kCallableImpl instanceof n)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void getStaticProperties$annotations(d dVar) {
    }

    @NotNull
    public static final List<d> getSuperclasses(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        List<q> supertypes = dVar.getSupertypes();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = supertypes.iterator();
        while (it.hasNext()) {
            f classifier = ((q) it.next()).getClassifier();
            d dVar2 = classifier instanceof d ? (d) classifier : null;
            if (dVar2 != null) {
                arrayList.add(dVar2);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void getSuperclasses$annotations(d dVar) {
    }

    public static final boolean isSubclassOf(@NotNull d dVar, @NotNull final d base) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(base, "base");
        if (Intrinsics.areEqual(dVar, base)) {
            return true;
        }
        Boolean boolIfAny = kotlin.reflect.jvm.internal.impl.utils.b.ifAny(e0.listOf(dVar), new b(new PropertyReference1() { // from class: kotlin.reflect.full.KClasses.isSubclassOf.1
            @Override // kotlin.jvm.internal.PropertyReference1, kotlin.reflect.o
            public Object get(Object obj) {
                return KClasses.getSuperclasses((d) obj);
            }

            @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.c, kotlin.reflect.h
            @NotNull
            public String getName() {
                return "superclasses";
            }

            @Override // kotlin.jvm.internal.CallableReference
            @NotNull
            public g getOwner() {
                return Reflection.getOrCreateKotlinPackage(KClasses.class, "kotlin-reflection");
            }

            @Override // kotlin.jvm.internal.CallableReference
            @NotNull
            public String getSignature() {
                return "getSuperclasses(Lkotlin/reflect/KClass;)Ljava/util/List;";
            }
        }), new Function1<d, Boolean>() { // from class: kotlin.reflect.full.KClasses.isSubclassOf.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(d dVar2) {
                return Boolean.valueOf(Intrinsics.areEqual(dVar2, base));
            }
        });
        Intrinsics.checkNotNullExpressionValue(boolIfAny, "base: KClass<*>): Boolea…erclasses) { it == base }");
        return boolIfAny.booleanValue();
    }

    public static final boolean isSuperclassOf(@NotNull d dVar, @NotNull d derived) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(derived, "derived");
        return isSubclassOf(derived, dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T safeCast(@NotNull d dVar, Object obj) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        if (!dVar.isInstance(obj)) {
            return null;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of kotlin.reflect.full.KClasses.safeCast");
        return obj;
    }
}
