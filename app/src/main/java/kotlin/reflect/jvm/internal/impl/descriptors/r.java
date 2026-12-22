package kotlin.reflect.jvm.internal.impl.descriptors;

import com.google.firebase.messaging.Constants;
import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.collections.m1;
import kotlin.reflect.jvm.internal.impl.descriptors.e1;
import kotlin.reflect.jvm.internal.impl.util.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class r {
    public static final kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.h ALWAYS_SUITABLE_RECEIVER;
    public static final s DEFAULT_VISIBILITY;

    @Deprecated
    public static final kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.h FALSE_IF_PROTECTED;

    @NotNull
    public static final s INHERITED;

    @NotNull
    public static final s INTERNAL;

    @NotNull
    public static final s INVISIBLE_FAKE;
    public static final Set<s> INVISIBLE_FROM_OTHER_MODULES;

    @NotNull
    public static final s LOCAL;

    @NotNull
    public static final s PRIVATE;

    @NotNull
    public static final s PRIVATE_TO_THIS;

    @NotNull
    public static final s PROTECTED;

    @NotNull
    public static final s PUBLIC;

    @NotNull
    public static final s UNKNOWN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f30995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.h f30996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.util.k f30997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f30998d;

    public static class a implements kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.h {
        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.h
        @NotNull
        public kotlin.reflect.jvm.internal.impl.types.d0 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    public static class b implements kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.h {
        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.h
        @NotNull
        public kotlin.reflect.jvm.internal.impl.types.d0 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    public static class c implements kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.h {
        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.h
        @NotNull
        public kotlin.reflect.jvm.internal.impl.types.d0 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    public static class d extends p {
        public d(f1 f1Var) {
            super(f1Var);
        }

        public static /* synthetic */ void a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "what";
            } else if (i10 != 2) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "isVisible";
            } else {
                objArr[2] = "hasContainingSourceFile";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public final boolean b(kotlin.reflect.jvm.internal.impl.descriptors.k kVar) {
            if (kVar == null) {
                a(0);
            }
            return kotlin.reflect.jvm.internal.impl.resolve.d.getContainingSourceFile(kVar) != t0.NO_SOURCE_FILE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.s
        public boolean isVisible(kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.h hVar, @NotNull o oVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.k kVar, boolean z10) {
            if (oVar == 0) {
                a(1);
            }
            if (kVar == null) {
                a(2);
            }
            if (kotlin.reflect.jvm.internal.impl.resolve.d.isTopLevelDeclaration(oVar) && b(kVar)) {
                return r.inSameFile(oVar, kVar);
            }
            if (oVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.j) {
                kotlin.reflect.jvm.internal.impl.descriptors.g containingDeclaration = ((kotlin.reflect.jvm.internal.impl.descriptors.j) oVar).getContainingDeclaration();
                if (z10 && kotlin.reflect.jvm.internal.impl.resolve.d.isSealedClass(containingDeclaration) && kotlin.reflect.jvm.internal.impl.resolve.d.isTopLevelDeclaration(containingDeclaration) && (kVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.j) && kotlin.reflect.jvm.internal.impl.resolve.d.isTopLevelDeclaration(kVar.getContainingDeclaration()) && r.inSameFile(oVar, kVar)) {
                    return true;
                }
            }
            while (oVar != 0) {
                oVar = oVar.getContainingDeclaration();
                if (((oVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) && !kotlin.reflect.jvm.internal.impl.resolve.d.isCompanionObject(oVar)) || (oVar instanceof f0)) {
                    break;
                }
            }
            if (oVar == 0) {
                return false;
            }
            while (kVar != null) {
                if (oVar == kVar) {
                    return true;
                }
                if (kVar instanceof f0) {
                    return (oVar instanceof f0) && ((f0) oVar).getFqName().equals(((f0) kVar).getFqName()) && kotlin.reflect.jvm.internal.impl.resolve.d.areInSameModule(kVar, oVar);
                }
                kVar = kVar.getContainingDeclaration();
            }
            return false;
        }
    }

    public static class e extends p {
        public e(f1 f1Var) {
            super(f1Var);
        }

        private static /* synthetic */ void a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.s
        public boolean isVisible(kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.h hVar, @NotNull o oVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.k kVar, boolean z10) {
            kotlin.reflect.jvm.internal.impl.descriptors.k parentOfType;
            if (oVar == null) {
                a(0);
            }
            if (kVar == null) {
                a(1);
            }
            if (r.PRIVATE.isVisible(hVar, oVar, kVar, z10)) {
                if (hVar == r.ALWAYS_SUITABLE_RECEIVER) {
                    return true;
                }
                if (hVar != r.f30996b && (parentOfType = kotlin.reflect.jvm.internal.impl.resolve.d.getParentOfType(oVar, kotlin.reflect.jvm.internal.impl.descriptors.d.class)) != null && (hVar instanceof kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.i)) {
                    return ((kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.i) hVar).getClassDescriptor().getOriginal().equals(parentOfType.getOriginal());
                }
            }
            return false;
        }
    }

    public static class f extends p {
        public f(f1 f1Var) {
            super(f1Var);
        }

        private static /* synthetic */ void a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            } else if (i10 == 2) {
                objArr[0] = "whatDeclaration";
            } else if (i10 != 3) {
                objArr[0] = "what";
            } else {
                objArr[0] = "fromClass";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3";
            if (i10 == 2 || i10 == 3) {
                objArr[2] = "doesReceiverFitForProtectedVisibility";
            } else {
                objArr[2] = "isVisible";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public final boolean b(kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.h hVar, o oVar, kotlin.reflect.jvm.internal.impl.descriptors.d dVar) {
            if (oVar == null) {
                a(2);
            }
            if (dVar == null) {
                a(3);
            }
            if (hVar == r.FALSE_IF_PROTECTED) {
                return false;
            }
            if (!(oVar instanceof CallableMemberDescriptor) || (oVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.j) || hVar == r.ALWAYS_SUITABLE_RECEIVER) {
                return true;
            }
            if (hVar == r.f30996b || hVar == null) {
                return false;
            }
            kotlin.reflect.jvm.internal.impl.types.d0 type = hVar.getType();
            return kotlin.reflect.jvm.internal.impl.resolve.d.isSubtypeOfClass(type, dVar) || kotlin.reflect.jvm.internal.impl.types.u.isDynamic(type);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.s
        public boolean isVisible(kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.h hVar, @NotNull o oVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.k kVar, boolean z10) {
            kotlin.reflect.jvm.internal.impl.descriptors.d dVar;
            if (oVar == null) {
                a(0);
            }
            if (kVar == null) {
                a(1);
            }
            kotlin.reflect.jvm.internal.impl.descriptors.d dVar2 = (kotlin.reflect.jvm.internal.impl.descriptors.d) kotlin.reflect.jvm.internal.impl.resolve.d.getParentOfType(oVar, kotlin.reflect.jvm.internal.impl.descriptors.d.class);
            kotlin.reflect.jvm.internal.impl.descriptors.d dVar3 = (kotlin.reflect.jvm.internal.impl.descriptors.d) kotlin.reflect.jvm.internal.impl.resolve.d.getParentOfType(kVar, kotlin.reflect.jvm.internal.impl.descriptors.d.class, false);
            if (dVar3 == null) {
                return false;
            }
            if (dVar2 != null && kotlin.reflect.jvm.internal.impl.resolve.d.isCompanionObject(dVar2) && (dVar = (kotlin.reflect.jvm.internal.impl.descriptors.d) kotlin.reflect.jvm.internal.impl.resolve.d.getParentOfType(dVar2, kotlin.reflect.jvm.internal.impl.descriptors.d.class)) != null && kotlin.reflect.jvm.internal.impl.resolve.d.isSubclass(dVar3, dVar)) {
                return true;
            }
            o oVarUnwrapFakeOverrideToAnyDeclaration = kotlin.reflect.jvm.internal.impl.resolve.d.unwrapFakeOverrideToAnyDeclaration(oVar);
            kotlin.reflect.jvm.internal.impl.descriptors.d dVar4 = (kotlin.reflect.jvm.internal.impl.descriptors.d) kotlin.reflect.jvm.internal.impl.resolve.d.getParentOfType(oVarUnwrapFakeOverrideToAnyDeclaration, kotlin.reflect.jvm.internal.impl.descriptors.d.class);
            if (dVar4 == null) {
                return false;
            }
            if (kotlin.reflect.jvm.internal.impl.resolve.d.isSubclass(dVar3, dVar4) && b(hVar, oVarUnwrapFakeOverrideToAnyDeclaration, dVar3)) {
                return true;
            }
            return isVisible(hVar, oVar, dVar3.getContainingDeclaration(), z10);
        }
    }

    public static class g extends p {
        public g(f1 f1Var) {
            super(f1Var);
        }

        private static /* synthetic */ void a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.s
        public boolean isVisible(kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.h hVar, @NotNull o oVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.k kVar, boolean z10) {
            if (oVar == null) {
                a(0);
            }
            if (kVar == null) {
                a(1);
            }
            if (kotlin.reflect.jvm.internal.impl.resolve.d.getContainingModule(kVar).shouldSeeInternalsOf(kotlin.reflect.jvm.internal.impl.resolve.d.getContainingModule(oVar))) {
                return r.f30997c.isInFriendModule(oVar, kVar);
            }
            return false;
        }
    }

    public static class h extends p {
        public h(f1 f1Var) {
            super(f1Var);
        }

        private static /* synthetic */ void a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.s
        public boolean isVisible(kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.h hVar, @NotNull o oVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.k kVar, boolean z10) {
            if (oVar == null) {
                a(0);
            }
            if (kVar == null) {
                a(1);
            }
            return true;
        }
    }

    public static class i extends p {
        public i(f1 f1Var) {
            super(f1Var);
        }

        private static /* synthetic */ void a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.s
        public boolean isVisible(kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.h hVar, @NotNull o oVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.k kVar, boolean z10) {
            if (oVar == null) {
                a(0);
            }
            if (kVar == null) {
                a(1);
            }
            throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
        }
    }

    public static class j extends p {
        public j(f1 f1Var) {
            super(f1Var);
        }

        private static /* synthetic */ void a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.s
        public boolean isVisible(kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.h hVar, @NotNull o oVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.k kVar, boolean z10) {
            if (oVar == null) {
                a(0);
            }
            if (kVar == null) {
                a(1);
            }
            throw new IllegalStateException("Visibility is unknown yet");
        }
    }

    public static class k extends p {
        public k(f1 f1Var) {
            super(f1Var);
        }

        private static /* synthetic */ void a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.s
        public boolean isVisible(kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.h hVar, @NotNull o oVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.k kVar, boolean z10) {
            if (oVar == null) {
                a(0);
            }
            if (kVar == null) {
                a(1);
            }
            return false;
        }
    }

    public static class l extends p {
        public l(f1 f1Var) {
            super(f1Var);
        }

        private static /* synthetic */ void a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.s
        public boolean isVisible(kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.h hVar, @NotNull o oVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.k kVar, boolean z10) {
            if (oVar == null) {
                a(0);
            }
            if (kVar == null) {
                a(1);
            }
            return false;
        }
    }

    static {
        d dVar = new d(e1.e.INSTANCE);
        PRIVATE = dVar;
        e eVar = new e(e1.f.INSTANCE);
        PRIVATE_TO_THIS = eVar;
        f fVar = new f(e1.g.INSTANCE);
        PROTECTED = fVar;
        g gVar = new g(e1.b.INSTANCE);
        INTERNAL = gVar;
        h hVar = new h(e1.h.INSTANCE);
        PUBLIC = hVar;
        i iVar = new i(e1.d.INSTANCE);
        LOCAL = iVar;
        j jVar = new j(e1.a.INSTANCE);
        INHERITED = jVar;
        k kVar = new k(e1.c.INSTANCE);
        INVISIBLE_FAKE = kVar;
        l lVar = new l(e1.i.INSTANCE);
        UNKNOWN = lVar;
        INVISIBLE_FROM_OTHER_MODULES = DesugarCollections.unmodifiableSet(m1.setOf((Object[]) new s[]{dVar, eVar, gVar, iVar}));
        HashMap mapNewHashMapWithExpectedSize = kotlin.reflect.jvm.internal.impl.utils.a.newHashMapWithExpectedSize(4);
        mapNewHashMapWithExpectedSize.put(eVar, 0);
        mapNewHashMapWithExpectedSize.put(dVar, 0);
        mapNewHashMapWithExpectedSize.put(gVar, 1);
        mapNewHashMapWithExpectedSize.put(fVar, 1);
        mapNewHashMapWithExpectedSize.put(hVar, 2);
        f30995a = DesugarCollections.unmodifiableMap(mapNewHashMapWithExpectedSize);
        DEFAULT_VISIBILITY = hVar;
        f30996b = new a();
        ALWAYS_SUITABLE_RECEIVER = new b();
        FALSE_IF_PROTECTED = new c();
        Iterator it = ServiceLoader.load(kotlin.reflect.jvm.internal.impl.util.k.class, kotlin.reflect.jvm.internal.impl.util.k.class.getClassLoader()).iterator();
        f30997c = it.hasNext() ? (kotlin.reflect.jvm.internal.impl.util.k) it.next() : k.a.INSTANCE;
        f30998d = new HashMap();
        d(dVar);
        d(eVar);
        d(fVar);
        d(gVar);
        d(hVar);
        d(iVar);
        d(jVar);
        d(kVar);
        d(lVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void a(int r8) {
        /*
            r0 = 16
            if (r8 == r0) goto L7
            java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L9
        L7:
            java.lang.String r1 = "@NotNull method %s.%s must not return null"
        L9:
            r2 = 3
            r3 = 2
            if (r8 == r0) goto Lf
            r4 = r2
            goto L10
        Lf:
            r4 = r3
        L10:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities"
            r6 = 1
            r7 = 0
            if (r8 == r6) goto L3a
            if (r8 == r2) goto L3a
            r2 = 5
            if (r8 == r2) goto L3a
            r2 = 7
            if (r8 == r2) goto L3a
            switch(r8) {
                case 9: goto L3a;
                case 10: goto L35;
                case 11: goto L30;
                case 12: goto L35;
                case 13: goto L30;
                case 14: goto L2b;
                case 15: goto L2b;
                case 16: goto L28;
                default: goto L23;
            }
        L23:
            java.lang.String r2 = "what"
            r4[r7] = r2
            goto L3e
        L28:
            r4[r7] = r5
            goto L3e
        L2b:
            java.lang.String r2 = "visibility"
            r4[r7] = r2
            goto L3e
        L30:
            java.lang.String r2 = "second"
            r4[r7] = r2
            goto L3e
        L35:
            java.lang.String r2 = "first"
            r4[r7] = r2
            goto L3e
        L3a:
            java.lang.String r2 = "from"
            r4[r7] = r2
        L3e:
            java.lang.String r2 = "toDescriptorVisibility"
            if (r8 == r0) goto L45
            r4[r6] = r5
            goto L47
        L45:
            r4[r6] = r2
        L47:
            switch(r8) {
                case 2: goto L70;
                case 3: goto L70;
                case 4: goto L6b;
                case 5: goto L6b;
                case 6: goto L66;
                case 7: goto L66;
                case 8: goto L61;
                case 9: goto L61;
                case 10: goto L5c;
                case 11: goto L5c;
                case 12: goto L57;
                case 13: goto L57;
                case 14: goto L52;
                case 15: goto L4f;
                case 16: goto L74;
                default: goto L4a;
            }
        L4a:
            java.lang.String r2 = "isVisible"
            r4[r3] = r2
            goto L74
        L4f:
            r4[r3] = r2
            goto L74
        L52:
            java.lang.String r2 = "isPrivate"
            r4[r3] = r2
            goto L74
        L57:
            java.lang.String r2 = "compare"
            r4[r3] = r2
            goto L74
        L5c:
            java.lang.String r2 = "compareLocal"
            r4[r3] = r2
            goto L74
        L61:
            java.lang.String r2 = "findInvisibleMember"
            r4[r3] = r2
            goto L74
        L66:
            java.lang.String r2 = "inSameFile"
            r4[r3] = r2
            goto L74
        L6b:
            java.lang.String r2 = "isVisibleWithAnyReceiver"
            r4[r3] = r2
            goto L74
        L70:
            java.lang.String r2 = "isVisibleIgnoringReceiver"
            r4[r3] = r2
        L74:
            java.lang.String r1 = java.lang.String.format(r1, r4)
            if (r8 == r0) goto L80
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r1)
            goto L85
        L80:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r1)
        L85:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.descriptors.r.a(int):void");
    }

    public static Integer compare(@NotNull s sVar, @NotNull s sVar2) {
        if (sVar == null) {
            a(12);
        }
        if (sVar2 == null) {
            a(13);
        }
        Integer numCompareTo = sVar.compareTo(sVar2);
        if (numCompareTo != null) {
            return numCompareTo;
        }
        Integer numCompareTo2 = sVar2.compareTo(sVar);
        if (numCompareTo2 != null) {
            return Integer.valueOf(-numCompareTo2.intValue());
        }
        return null;
    }

    public static void d(s sVar) {
        f30998d.put(sVar.getDelegate(), sVar);
    }

    public static o findInvisibleMember(kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.h hVar, @NotNull o oVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.k kVar, boolean z10) {
        o oVarFindInvisibleMember;
        if (oVar == null) {
            a(8);
        }
        if (kVar == null) {
            a(9);
        }
        for (o oVar2 = (o) oVar.getOriginal(); oVar2 != null && oVar2.getVisibility() != LOCAL; oVar2 = (o) kotlin.reflect.jvm.internal.impl.resolve.d.getParentOfType(oVar2, o.class)) {
            if (!oVar2.getVisibility().isVisible(hVar, oVar2, kVar, z10)) {
                return oVar2;
            }
        }
        if (!(oVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.impl.f0) || (oVarFindInvisibleMember = findInvisibleMember(hVar, ((kotlin.reflect.jvm.internal.impl.descriptors.impl.f0) oVar).getUnderlyingConstructorDescriptor(), kVar, z10)) == null) {
            return null;
        }
        return oVarFindInvisibleMember;
    }

    public static boolean inSameFile(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.k kVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.k kVar2) {
        if (kVar == null) {
            a(6);
        }
        if (kVar2 == null) {
            a(7);
        }
        t0 containingSourceFile = kotlin.reflect.jvm.internal.impl.resolve.d.getContainingSourceFile(kVar2);
        if (containingSourceFile != t0.NO_SOURCE_FILE) {
            return containingSourceFile.equals(kotlin.reflect.jvm.internal.impl.resolve.d.getContainingSourceFile(kVar));
        }
        return false;
    }

    public static boolean isPrivate(@NotNull s sVar) {
        if (sVar == null) {
            a(14);
        }
        return sVar == PRIVATE || sVar == PRIVATE_TO_THIS;
    }

    public static boolean isVisibleIgnoringReceiver(@NotNull o oVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.k kVar, boolean z10) {
        if (oVar == null) {
            a(2);
        }
        if (kVar == null) {
            a(3);
        }
        return findInvisibleMember(ALWAYS_SUITABLE_RECEIVER, oVar, kVar, z10) == null;
    }

    @NotNull
    public static s toDescriptorVisibility(@NotNull f1 f1Var) {
        if (f1Var == null) {
            a(15);
        }
        s sVar = (s) f30998d.get(f1Var);
        if (sVar != null) {
            return sVar;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + f1Var);
    }
}
