package kc;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$MemberKind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Modality;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Visibility;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {
    public static final d CLASS_KIND;
    public static final C0409b DECLARES_DEFAULT_VALUE;
    public static final C0409b DEFINITELY_NOT_NULL_TYPE;
    public static final C0409b HAS_ANNOTATIONS;
    public static final C0409b HAS_CONSTANT;
    public static final C0409b HAS_GETTER;
    public static final C0409b HAS_SETTER;
    public static final C0409b IS_CONST;
    public static final C0409b IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES;
    public static final C0409b IS_CROSSINLINE;
    public static final C0409b IS_DATA;
    public static final C0409b IS_DELEGATED;
    public static final C0409b IS_EXPECT_CLASS;
    public static final C0409b IS_EXPECT_FUNCTION;
    public static final C0409b IS_EXPECT_PROPERTY;
    public static final C0409b IS_EXTERNAL_ACCESSOR;
    public static final C0409b IS_EXTERNAL_CLASS;
    public static final C0409b IS_EXTERNAL_FUNCTION;
    public static final C0409b IS_EXTERNAL_PROPERTY;
    public static final C0409b IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES;
    public static final C0409b IS_FUN_INTERFACE;
    public static final C0409b IS_INFIX;
    public static final C0409b IS_INLINE;
    public static final C0409b IS_INLINE_ACCESSOR;
    public static final C0409b IS_INNER;
    public static final C0409b IS_LATEINIT;
    public static final C0409b IS_NEGATED;
    public static final C0409b IS_NOINLINE;
    public static final C0409b IS_NOT_DEFAULT;
    public static final C0409b IS_NULL_CHECK_PREDICATE;
    public static final C0409b IS_OPERATOR;
    public static final C0409b IS_SECONDARY;
    public static final C0409b IS_SUSPEND;
    public static final C0409b IS_TAILREC;
    public static final C0409b IS_UNSIGNED;
    public static final C0409b IS_VALUE_CLASS;
    public static final C0409b IS_VAR;
    public static final d MEMBER_KIND;
    public static final d MODALITY;
    public static final C0409b SUSPEND_TYPE;
    public static final d VISIBILITY;

    /* JADX INFO: renamed from: kc.b$b, reason: collision with other inner class name */
    public static class C0409b extends d {
        public C0409b(int i10) {
            super(i10, 1);
        }

        @Override // kc.b.d
        @NotNull
        public Boolean get(int i10) {
            return Boolean.valueOf((i10 & (1 << this.offset)) != 0);
        }

        @Override // kc.b.d
        public int toFlags(Boolean bool) {
            if (bool.booleanValue()) {
                return 1 << this.offset;
            }
            return 0;
        }
    }

    public static class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h.a[] f30103a;

        public c(int i10, h.a[] aVarArr) {
            super(i10, b(aVarArr));
            this.f30103a = aVarArr;
        }

        private static /* synthetic */ void a(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "enumEntries", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField", "bitWidth"));
        }

        public static int b(Object[] objArr) {
            if (objArr == null) {
                a(0);
            }
            int length = objArr.length - 1;
            if (length == 0) {
                return 1;
            }
            for (int i10 = 31; i10 >= 0; i10--) {
                if (((1 << i10) & length) != 0) {
                    return i10 + 1;
                }
            }
            throw new IllegalStateException("Empty enum: " + objArr.getClass());
        }

        @Override // kc.b.d
        public h.a get(int i10) {
            int i11 = (1 << this.bitWidth) - 1;
            int i12 = this.offset;
            int i13 = (i10 & (i11 << i12)) >> i12;
            for (h.a aVar : this.f30103a) {
                if (aVar.getNumber() == i13) {
                    return aVar;
                }
            }
            return null;
        }

        @Override // kc.b.d
        public int toFlags(h.a aVar) {
            return aVar.getNumber() << this.offset;
        }
    }

    public static abstract class d {
        public final int bitWidth;
        public final int offset;

        public static <E extends h.a> d after(d dVar, E[] eArr) {
            return new c(dVar.offset + dVar.bitWidth, eArr);
        }

        public static C0409b booleanAfter(d dVar) {
            return new C0409b(dVar.offset + dVar.bitWidth);
        }

        public static C0409b booleanFirst() {
            return new C0409b(0);
        }

        public abstract Object get(int i10);

        public abstract int toFlags(Object obj);

        public d(int i10, int i11) {
            this.offset = i10;
            this.bitWidth = i11;
        }
    }

    static {
        C0409b c0409bBooleanFirst = d.booleanFirst();
        SUSPEND_TYPE = c0409bBooleanFirst;
        DEFINITELY_NOT_NULL_TYPE = d.booleanAfter(c0409bBooleanFirst);
        C0409b c0409bBooleanFirst2 = d.booleanFirst();
        HAS_ANNOTATIONS = c0409bBooleanFirst2;
        d dVarAfter = d.after(c0409bBooleanFirst2, ProtoBuf$Visibility.values());
        VISIBILITY = dVarAfter;
        d dVarAfter2 = d.after(dVarAfter, ProtoBuf$Modality.values());
        MODALITY = dVarAfter2;
        d dVarAfter3 = d.after(dVarAfter2, ProtoBuf$Class.Kind.values());
        CLASS_KIND = dVarAfter3;
        C0409b c0409bBooleanAfter = d.booleanAfter(dVarAfter3);
        IS_INNER = c0409bBooleanAfter;
        C0409b c0409bBooleanAfter2 = d.booleanAfter(c0409bBooleanAfter);
        IS_DATA = c0409bBooleanAfter2;
        C0409b c0409bBooleanAfter3 = d.booleanAfter(c0409bBooleanAfter2);
        IS_EXTERNAL_CLASS = c0409bBooleanAfter3;
        C0409b c0409bBooleanAfter4 = d.booleanAfter(c0409bBooleanAfter3);
        IS_EXPECT_CLASS = c0409bBooleanAfter4;
        C0409b c0409bBooleanAfter5 = d.booleanAfter(c0409bBooleanAfter4);
        IS_VALUE_CLASS = c0409bBooleanAfter5;
        IS_FUN_INTERFACE = d.booleanAfter(c0409bBooleanAfter5);
        C0409b c0409bBooleanAfter6 = d.booleanAfter(dVarAfter);
        IS_SECONDARY = c0409bBooleanAfter6;
        IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES = d.booleanAfter(c0409bBooleanAfter6);
        d dVarAfter4 = d.after(dVarAfter2, ProtoBuf$MemberKind.values());
        MEMBER_KIND = dVarAfter4;
        C0409b c0409bBooleanAfter7 = d.booleanAfter(dVarAfter4);
        IS_OPERATOR = c0409bBooleanAfter7;
        C0409b c0409bBooleanAfter8 = d.booleanAfter(c0409bBooleanAfter7);
        IS_INFIX = c0409bBooleanAfter8;
        C0409b c0409bBooleanAfter9 = d.booleanAfter(c0409bBooleanAfter8);
        IS_INLINE = c0409bBooleanAfter9;
        C0409b c0409bBooleanAfter10 = d.booleanAfter(c0409bBooleanAfter9);
        IS_TAILREC = c0409bBooleanAfter10;
        C0409b c0409bBooleanAfter11 = d.booleanAfter(c0409bBooleanAfter10);
        IS_EXTERNAL_FUNCTION = c0409bBooleanAfter11;
        C0409b c0409bBooleanAfter12 = d.booleanAfter(c0409bBooleanAfter11);
        IS_SUSPEND = c0409bBooleanAfter12;
        C0409b c0409bBooleanAfter13 = d.booleanAfter(c0409bBooleanAfter12);
        IS_EXPECT_FUNCTION = c0409bBooleanAfter13;
        IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES = d.booleanAfter(c0409bBooleanAfter13);
        C0409b c0409bBooleanAfter14 = d.booleanAfter(dVarAfter4);
        IS_VAR = c0409bBooleanAfter14;
        C0409b c0409bBooleanAfter15 = d.booleanAfter(c0409bBooleanAfter14);
        HAS_GETTER = c0409bBooleanAfter15;
        C0409b c0409bBooleanAfter16 = d.booleanAfter(c0409bBooleanAfter15);
        HAS_SETTER = c0409bBooleanAfter16;
        C0409b c0409bBooleanAfter17 = d.booleanAfter(c0409bBooleanAfter16);
        IS_CONST = c0409bBooleanAfter17;
        C0409b c0409bBooleanAfter18 = d.booleanAfter(c0409bBooleanAfter17);
        IS_LATEINIT = c0409bBooleanAfter18;
        C0409b c0409bBooleanAfter19 = d.booleanAfter(c0409bBooleanAfter18);
        HAS_CONSTANT = c0409bBooleanAfter19;
        C0409b c0409bBooleanAfter20 = d.booleanAfter(c0409bBooleanAfter19);
        IS_EXTERNAL_PROPERTY = c0409bBooleanAfter20;
        C0409b c0409bBooleanAfter21 = d.booleanAfter(c0409bBooleanAfter20);
        IS_DELEGATED = c0409bBooleanAfter21;
        IS_EXPECT_PROPERTY = d.booleanAfter(c0409bBooleanAfter21);
        C0409b c0409bBooleanAfter22 = d.booleanAfter(c0409bBooleanFirst2);
        DECLARES_DEFAULT_VALUE = c0409bBooleanAfter22;
        C0409b c0409bBooleanAfter23 = d.booleanAfter(c0409bBooleanAfter22);
        IS_CROSSINLINE = c0409bBooleanAfter23;
        IS_NOINLINE = d.booleanAfter(c0409bBooleanAfter23);
        C0409b c0409bBooleanAfter24 = d.booleanAfter(dVarAfter2);
        IS_NOT_DEFAULT = c0409bBooleanAfter24;
        C0409b c0409bBooleanAfter25 = d.booleanAfter(c0409bBooleanAfter24);
        IS_EXTERNAL_ACCESSOR = c0409bBooleanAfter25;
        IS_INLINE_ACCESSOR = d.booleanAfter(c0409bBooleanAfter25);
        C0409b c0409bBooleanFirst3 = d.booleanFirst();
        IS_NEGATED = c0409bBooleanFirst3;
        IS_NULL_CHECK_PREDICATE = d.booleanAfter(c0409bBooleanFirst3);
        IS_UNSIGNED = d.booleanFirst();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void a(int r5) {
        /*
            r0 = 3
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r2 = 2
            r3 = 1
            if (r5 == r3) goto L2b
            if (r5 == r2) goto L26
            r4 = 5
            if (r5 == r4) goto L2b
            r4 = 6
            if (r5 == r4) goto L21
            r4 = 8
            if (r5 == r4) goto L2b
            r4 = 9
            if (r5 == r4) goto L21
            r4 = 11
            if (r5 == r4) goto L2b
            java.lang.String r4 = "visibility"
            r0[r1] = r4
            goto L2f
        L21:
            java.lang.String r4 = "memberKind"
            r0[r1] = r4
            goto L2f
        L26:
            java.lang.String r4 = "kind"
            r0[r1] = r4
            goto L2f
        L2b:
            java.lang.String r4 = "modality"
            r0[r1] = r4
        L2f:
            java.lang.String r1 = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags"
            r0[r3] = r1
            switch(r5) {
                case 3: goto L4a;
                case 4: goto L45;
                case 5: goto L45;
                case 6: goto L45;
                case 7: goto L40;
                case 8: goto L40;
                case 9: goto L40;
                case 10: goto L3b;
                case 11: goto L3b;
                default: goto L36;
            }
        L36:
            java.lang.String r5 = "getClassFlags"
            r0[r2] = r5
            goto L4e
        L3b:
            java.lang.String r5 = "getAccessorFlags"
            r0[r2] = r5
            goto L4e
        L40:
            java.lang.String r5 = "getPropertyFlags"
            r0[r2] = r5
            goto L4e
        L45:
            java.lang.String r5 = "getFunctionFlags"
            r0[r2] = r5
            goto L4e
        L4a:
            java.lang.String r5 = "getConstructorFlags"
            r0[r2] = r5
        L4e:
            java.lang.String r5 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            java.lang.String r5 = java.lang.String.format(r5, r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kc.b.a(int):void");
    }

    public static int getAccessorFlags(boolean z10, @NotNull ProtoBuf$Visibility protoBuf$Visibility, @NotNull ProtoBuf$Modality protoBuf$Modality, boolean z11, boolean z12, boolean z13) {
        if (protoBuf$Visibility == null) {
            a(10);
        }
        if (protoBuf$Modality == null) {
            a(11);
        }
        return HAS_ANNOTATIONS.toFlags(Boolean.valueOf(z10)) | MODALITY.toFlags(protoBuf$Modality) | VISIBILITY.toFlags(protoBuf$Visibility) | IS_NOT_DEFAULT.toFlags(Boolean.valueOf(z11)) | IS_EXTERNAL_ACCESSOR.toFlags(Boolean.valueOf(z12)) | IS_INLINE_ACCESSOR.toFlags(Boolean.valueOf(z13));
    }
}
