package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Field f13526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FieldType f13527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f13528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Field f13530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f13532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f13533h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b1 f13534i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Field f13535j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Class f13536k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f13537l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final y.e f13538m;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13539a;

        static {
            int[] iArr = new int[FieldType.values().length];
            f13539a = iArr;
            try {
                iArr[FieldType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13539a[FieldType.GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13539a[FieldType.MESSAGE_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13539a[FieldType.GROUP_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Field f13540a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public FieldType f13541b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13542c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Field f13543d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f13544e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f13545f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f13546g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public b1 f13547h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Class f13548i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Object f13549j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public y.e f13550k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Field f13551l;

        public /* synthetic */ b(a aVar) {
            this();
        }

        public s build() {
            b1 b1Var = this.f13547h;
            if (b1Var != null) {
                return s.forOneofMemberField(this.f13542c, this.f13541b, b1Var, this.f13548i, this.f13546g, this.f13550k);
            }
            Object obj = this.f13549j;
            if (obj != null) {
                return s.forMapField(this.f13540a, this.f13542c, obj, this.f13550k);
            }
            Field field = this.f13543d;
            if (field != null) {
                return this.f13545f ? s.forLegacyRequiredField(this.f13540a, this.f13542c, this.f13541b, field, this.f13544e, this.f13546g, this.f13550k) : s.forExplicitPresenceField(this.f13540a, this.f13542c, this.f13541b, field, this.f13544e, this.f13546g, this.f13550k);
            }
            y.e eVar = this.f13550k;
            if (eVar != null) {
                Field field2 = this.f13551l;
                return field2 == null ? s.forFieldWithEnumVerifier(this.f13540a, this.f13542c, this.f13541b, eVar) : s.forPackedFieldWithEnumVerifier(this.f13540a, this.f13542c, this.f13541b, eVar, field2);
            }
            Field field3 = this.f13551l;
            return field3 == null ? s.forField(this.f13540a, this.f13542c, this.f13541b, this.f13546g) : s.forPackedField(this.f13540a, this.f13542c, this.f13541b, field3);
        }

        public b withCachedSizeField(Field field) {
            this.f13551l = field;
            return this;
        }

        public b withEnforceUtf8(boolean z10) {
            this.f13546g = z10;
            return this;
        }

        public b withEnumVerifier(y.e eVar) {
            this.f13550k = eVar;
            return this;
        }

        public b withField(Field field) {
            if (this.f13547h != null) {
                throw new IllegalStateException("Cannot set field when building a oneof.");
            }
            this.f13540a = field;
            return this;
        }

        public b withFieldNumber(int i10) {
            this.f13542c = i10;
            return this;
        }

        public b withMapDefaultEntry(Object obj) {
            this.f13549j = obj;
            return this;
        }

        public b withOneof(b1 b1Var, Class<?> cls) {
            if (this.f13540a != null || this.f13543d != null) {
                throw new IllegalStateException("Cannot set oneof when field or presenceField have been provided");
            }
            this.f13547h = b1Var;
            this.f13548i = cls;
            return this;
        }

        public b withPresence(Field field, int i10) {
            this.f13543d = (Field) y.b(field, "presenceField");
            this.f13544e = i10;
            return this;
        }

        public b withRequired(boolean z10) {
            this.f13545f = z10;
            return this;
        }

        public b withType(FieldType fieldType) {
            this.f13541b = fieldType;
            return this;
        }

        public b() {
        }
    }

    public s(Field field, int i10, FieldType fieldType, Class cls, Field field2, int i11, boolean z10, boolean z11, b1 b1Var, Class cls2, Object obj, y.e eVar, Field field3) {
        this.f13526a = field;
        this.f13527b = fieldType;
        this.f13528c = cls;
        this.f13529d = i10;
        this.f13530e = field2;
        this.f13531f = i11;
        this.f13532g = z10;
        this.f13533h = z11;
        this.f13534i = b1Var;
        this.f13536k = cls2;
        this.f13537l = obj;
        this.f13538m = eVar;
        this.f13535j = field3;
    }

    public static void a(int i10) {
        if (i10 > 0) {
            return;
        }
        throw new IllegalArgumentException("fieldNumber must be positive: " + i10);
    }

    public static boolean b(int i10) {
        return i10 != 0 && (i10 & (i10 + (-1))) == 0;
    }

    public static s forExplicitPresenceField(Field field, int i10, FieldType fieldType, Field field2, int i11, boolean z10, y.e eVar) {
        a(i10);
        y.b(field, "field");
        y.b(fieldType, "fieldType");
        y.b(field2, "presenceField");
        if (field2 == null || b(i11)) {
            return new s(field, i10, fieldType, null, field2, i11, false, z10, null, null, null, eVar, null);
        }
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + i11);
    }

    public static s forField(Field field, int i10, FieldType fieldType, boolean z10) {
        a(i10);
        y.b(field, "field");
        y.b(fieldType, "fieldType");
        if (fieldType == FieldType.MESSAGE_LIST || fieldType == FieldType.GROUP_LIST) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new s(field, i10, fieldType, null, null, 0, false, z10, null, null, null, null, null);
    }

    public static s forFieldWithEnumVerifier(Field field, int i10, FieldType fieldType, y.e eVar) {
        a(i10);
        y.b(field, "field");
        return new s(field, i10, fieldType, null, null, 0, false, false, null, null, null, eVar, null);
    }

    public static s forLegacyRequiredField(Field field, int i10, FieldType fieldType, Field field2, int i11, boolean z10, y.e eVar) {
        a(i10);
        y.b(field, "field");
        y.b(fieldType, "fieldType");
        y.b(field2, "presenceField");
        if (field2 == null || b(i11)) {
            return new s(field, i10, fieldType, null, field2, i11, true, z10, null, null, null, eVar, null);
        }
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + i11);
    }

    public static s forMapField(Field field, int i10, Object obj, y.e eVar) {
        y.b(obj, "mapDefaultEntry");
        a(i10);
        y.b(field, "field");
        return new s(field, i10, FieldType.MAP, null, null, 0, false, true, null, null, obj, eVar, null);
    }

    public static s forOneofMemberField(int i10, FieldType fieldType, b1 b1Var, Class<?> cls, boolean z10, y.e eVar) {
        a(i10);
        y.b(fieldType, "fieldType");
        y.b(b1Var, "oneof");
        y.b(cls, "oneofStoredType");
        if (fieldType.isScalar()) {
            return new s(null, i10, fieldType, null, null, 0, false, z10, b1Var, cls, null, eVar, null);
        }
        throw new IllegalArgumentException("Oneof is only supported for scalar fields. Field " + i10 + " is of type " + fieldType);
    }

    public static s forPackedField(Field field, int i10, FieldType fieldType, Field field2) {
        a(i10);
        y.b(field, "field");
        y.b(fieldType, "fieldType");
        if (fieldType == FieldType.MESSAGE_LIST || fieldType == FieldType.GROUP_LIST) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new s(field, i10, fieldType, null, null, 0, false, false, null, null, null, null, field2);
    }

    public static s forPackedFieldWithEnumVerifier(Field field, int i10, FieldType fieldType, y.e eVar, Field field2) {
        a(i10);
        y.b(field, "field");
        return new s(field, i10, fieldType, null, null, 0, false, false, null, null, null, eVar, field2);
    }

    public static s forRepeatedMessageField(Field field, int i10, FieldType fieldType, Class<?> cls) {
        a(i10);
        y.b(field, "field");
        y.b(fieldType, "fieldType");
        y.b(cls, "messageClass");
        return new s(field, i10, fieldType, cls, null, 0, false, false, null, null, null, null, null);
    }

    public static b newBuilder() {
        return new b(null);
    }

    public Field getCachedSizeField() {
        return this.f13535j;
    }

    public y.e getEnumVerifier() {
        return this.f13538m;
    }

    public Field getField() {
        return this.f13526a;
    }

    public int getFieldNumber() {
        return this.f13529d;
    }

    public Class<?> getListElementType() {
        return this.f13528c;
    }

    public Object getMapDefaultEntry() {
        return this.f13537l;
    }

    public Class<?> getMessageFieldClass() {
        int i10 = a.f13539a[this.f13527b.ordinal()];
        if (i10 == 1 || i10 == 2) {
            Field field = this.f13526a;
            return field != null ? field.getType() : this.f13536k;
        }
        if (i10 == 3 || i10 == 4) {
            return this.f13528c;
        }
        return null;
    }

    public b1 getOneof() {
        return this.f13534i;
    }

    public Class<?> getOneofStoredType() {
        return this.f13536k;
    }

    public Field getPresenceField() {
        return this.f13530e;
    }

    public int getPresenceMask() {
        return this.f13531f;
    }

    public FieldType getType() {
        return this.f13527b;
    }

    public boolean isEnforceUtf8() {
        return this.f13533h;
    }

    public boolean isRequired() {
        return this.f13532g;
    }

    @Override // java.lang.Comparable
    public int compareTo(s sVar) {
        return this.f13529d - sVar.f13529d;
    }
}
