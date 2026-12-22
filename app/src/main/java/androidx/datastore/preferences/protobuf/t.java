package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.WireFormat;
import androidx.datastore.preferences.protobuf.f0;
import androidx.datastore.preferences.protobuf.t0;
import androidx.datastore.preferences.protobuf.y;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t f13552d = new t(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f13553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13555c;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f13557b;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f13557b = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13557b[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13557b[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13557b[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13557b[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13557b[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13557b[WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13557b[WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13557b[WireFormat.FieldType.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13557b[WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13557b[WireFormat.FieldType.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13557b[WireFormat.FieldType.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f13557b[WireFormat.FieldType.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f13557b[WireFormat.FieldType.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f13557b[WireFormat.FieldType.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f13557b[WireFormat.FieldType.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f13557b[WireFormat.FieldType.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f13557b[WireFormat.FieldType.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat.JavaType.values().length];
            f13556a = iArr2;
            try {
                iArr2[WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f13556a[WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f13556a[WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f13556a[WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f13556a[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f13556a[WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f13556a[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f13556a[WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f13556a[WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public l1 f13558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f13559b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f13560c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f13561d;

        public /* synthetic */ b(a aVar) {
            this();
        }

        public static Object f(Object obj, boolean z10) {
            if (!(obj instanceof t0.a)) {
                return obj;
            }
            t0.a aVar = (t0.a) obj;
            return z10 ? aVar.buildPartial() : aVar.build();
        }

        public static <T extends c> b fromFieldSet(t tVar) {
            b bVar = new b(t.h(tVar.f13553a, true, false));
            bVar.f13559b = tVar.f13555c;
            return bVar;
        }

        public static Object g(c cVar, Object obj, boolean z10) {
            if (obj == null || cVar.getLiteJavaType() != WireFormat.JavaType.MESSAGE) {
                return obj;
            }
            if (!cVar.isRepeated()) {
                return f(obj, z10);
            }
            if (!(obj instanceof List)) {
                throw new IllegalStateException("Repeated field should contains a List but actually contains type: " + obj.getClass());
            }
            List arrayList = (List) obj;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                Object obj2 = arrayList.get(i10);
                Object objF = f(obj2, z10);
                if (objF != obj2) {
                    if (arrayList == obj) {
                        arrayList = new ArrayList(arrayList);
                    }
                    arrayList.set(i10, objF);
                }
            }
            return arrayList;
        }

        public static void h(l1 l1Var, boolean z10) {
            int numArrayEntries = l1Var.getNumArrayEntries();
            for (int i10 = 0; i10 < numArrayEntries; i10++) {
                i(l1Var.getArrayEntryAt(i10), z10);
            }
            Iterator<Map.Entry<Comparable<Object>, Object>> it = l1Var.getOverflowEntries().iterator();
            while (it.hasNext()) {
                i(it.next(), z10);
            }
        }

        public static void i(Map.Entry entry, boolean z10) {
            entry.setValue(g((c) entry.getKey(), entry.getValue(), z10));
        }

        public final t a(boolean z10) {
            if (this.f13558a.isEmpty()) {
                return t.emptySet();
            }
            this.f13560c = false;
            l1 l1VarH = this.f13558a;
            if (this.f13561d) {
                l1VarH = t.h(l1VarH, false, false);
                h(l1VarH, z10);
            }
            t tVar = new t(l1VarH, null);
            tVar.f13555c = this.f13559b;
            return tVar;
        }

        public void addRepeatedField(c cVar, Object obj) {
            List arrayList;
            b();
            if (!cVar.isRepeated()) {
                throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
            }
            this.f13561d = this.f13561d || (obj instanceof t0.a);
            j(cVar, obj);
            Object objC = c(cVar);
            if (objC == null) {
                arrayList = new ArrayList();
                this.f13558a.put((Comparable<Object>) cVar, (Object) arrayList);
            } else {
                arrayList = (List) objC;
            }
            arrayList.add(obj);
        }

        public final void b() {
            if (this.f13560c) {
                return;
            }
            this.f13558a = t.h(this.f13558a, true, false);
            this.f13560c = true;
        }

        public t build() {
            return a(false);
        }

        public t buildPartial() {
            return a(true);
        }

        public Object c(c cVar) {
            Object obj = this.f13558a.get(cVar);
            return obj instanceof f0 ? ((f0) obj).getValue() : obj;
        }

        public void clearField(c cVar) {
            b();
            this.f13558a.remove(cVar);
            if (this.f13558a.isEmpty()) {
                this.f13559b = false;
            }
        }

        public Object d(c cVar, int i10) {
            if (!cVar.isRepeated()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object objC = c(cVar);
            if (objC != null) {
                return ((List) objC).get(i10);
            }
            throw new IndexOutOfBoundsException();
        }

        public final void e(Map.Entry entry) {
            c cVar = (c) entry.getKey();
            Object value = entry.getValue();
            boolean z10 = value instanceof f0;
            if (cVar.isRepeated()) {
                if (z10) {
                    throw new IllegalStateException("Lazy fields can not be repeated");
                }
                List arrayList = (List) c(cVar);
                List list = (List) value;
                int size = list.size();
                if (arrayList == null) {
                    arrayList = new ArrayList(size);
                    this.f13558a.put((Comparable<Object>) cVar, (Object) arrayList);
                }
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add(t.j(list.get(i10)));
                }
                return;
            }
            if (cVar.getLiteJavaType() != WireFormat.JavaType.MESSAGE) {
                if (z10) {
                    throw new IllegalStateException("Lazy fields must be message-valued");
                }
                this.f13558a.put((Comparable<Object>) cVar, t.j(value));
                return;
            }
            Object objC = c(cVar);
            if (objC == null) {
                this.f13558a.put((Comparable<Object>) cVar, t.j(value));
                if (z10) {
                    this.f13559b = true;
                    return;
                }
                return;
            }
            if (z10) {
                value = ((f0) value).getValue();
            }
            if (objC instanceof t0.a) {
                cVar.internalMergeFrom((t0.a) objC, (t0) value);
            } else {
                this.f13558a.put((Comparable<Object>) cVar, (Object) cVar.internalMergeFrom(((t0) objC).toBuilder(), (t0) value).build());
            }
        }

        public Map<c, Object> getAllFields() {
            if (!this.f13559b) {
                return this.f13558a.isImmutable() ? this.f13558a : DesugarCollections.unmodifiableMap(this.f13558a);
            }
            l1 l1VarH = t.h(this.f13558a, false, true);
            if (this.f13558a.isImmutable()) {
                l1VarH.makeImmutable();
                return l1VarH;
            }
            h(l1VarH, true);
            return l1VarH;
        }

        public Object getField(c cVar) {
            return g(cVar, c(cVar), true);
        }

        public Object getRepeatedField(c cVar, int i10) {
            if (this.f13561d) {
                b();
            }
            return f(d(cVar, i10), true);
        }

        public int getRepeatedFieldCount(c cVar) {
            if (!cVar.isRepeated()) {
                throw new IllegalArgumentException("getRepeatedFieldCount() can only be called on repeated fields.");
            }
            Object objC = c(cVar);
            if (objC == null) {
                return 0;
            }
            return ((List) objC).size();
        }

        public boolean hasField(c cVar) {
            if (cVar.isRepeated()) {
                throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
            }
            return this.f13558a.get(cVar) != null;
        }

        public boolean isInitialized() {
            int numArrayEntries = this.f13558a.getNumArrayEntries();
            for (int i10 = 0; i10 < numArrayEntries; i10++) {
                if (!t.q(this.f13558a.getArrayEntryAt(i10))) {
                    return false;
                }
            }
            Iterator<Map.Entry<Comparable<Object>, Object>> it = this.f13558a.getOverflowEntries().iterator();
            while (it.hasNext()) {
                if (!t.q(it.next())) {
                    return false;
                }
            }
            return true;
        }

        public final void j(c cVar, Object obj) {
            if (t.s(cVar.getLiteType(), obj)) {
                return;
            }
            if (cVar.getLiteType().getJavaType() != WireFormat.JavaType.MESSAGE || !(obj instanceof t0.a)) {
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(cVar.getNumber()), cVar.getLiteType().getJavaType(), obj.getClass().getName()));
            }
        }

        public void mergeFrom(t tVar) {
            b();
            int numArrayEntries = tVar.f13553a.getNumArrayEntries();
            for (int i10 = 0; i10 < numArrayEntries; i10++) {
                e(tVar.f13553a.getArrayEntryAt(i10));
            }
            Iterator<Map.Entry<Comparable<Object>, Object>> it = tVar.f13553a.getOverflowEntries().iterator();
            while (it.hasNext()) {
                e(it.next());
            }
        }

        public void setField(c cVar, Object obj) {
            b();
            if (!cVar.isRepeated()) {
                j(cVar, obj);
            } else {
                if (!(obj instanceof List)) {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                ArrayList arrayList = new ArrayList((List) obj);
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj2 = arrayList.get(i10);
                    j(cVar, obj2);
                    this.f13561d = this.f13561d || (obj2 instanceof t0.a);
                }
                obj = arrayList;
            }
            if (obj instanceof f0) {
                this.f13559b = true;
            }
            this.f13561d = this.f13561d || (obj instanceof t0.a);
            this.f13558a.put((Comparable<Object>) cVar, obj);
        }

        public void setRepeatedField(c cVar, int i10, Object obj) {
            b();
            if (!cVar.isRepeated()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            this.f13561d = this.f13561d || (obj instanceof t0.a);
            Object objC = c(cVar);
            if (objC == null) {
                throw new IndexOutOfBoundsException();
            }
            j(cVar, obj);
            ((List) objC).set(i10, obj);
        }

        public b() {
            this(l1.k());
        }

        public b(l1 l1Var) {
            this.f13558a = l1Var;
            this.f13560c = true;
        }
    }

    public interface c extends Comparable {
        y.d getEnumType();

        WireFormat.JavaType getLiteJavaType();

        WireFormat.FieldType getLiteType();

        int getNumber();

        t0.a internalMergeFrom(t0.a aVar, t0 t0Var);

        boolean isPacked();

        boolean isRepeated();
    }

    public /* synthetic */ t(l1 l1Var, a aVar) {
        this(l1Var);
    }

    public static int computeFieldSize(c cVar, Object obj) {
        WireFormat.FieldType liteType = cVar.getLiteType();
        int number = cVar.getNumber();
        if (!cVar.isRepeated()) {
            return k(liteType, number, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i10 = 0;
        if (!cVar.isPacked()) {
            int iK = 0;
            while (i10 < size) {
                iK += k(liteType, number, list.get(i10));
                i10++;
            }
            return iK;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iL = 0;
        while (i10 < size) {
            iL += l(liteType, list.get(i10));
            i10++;
        }
        return CodedOutputStream.computeTagSize(number) + iL + CodedOutputStream.computeUInt32SizeNoTag(iL);
    }

    public static <T extends c> t emptySet() {
        return f13552d;
    }

    public static l1 h(l1 l1Var, boolean z10, boolean z11) {
        l1 l1VarK = l1.k();
        int numArrayEntries = l1Var.getNumArrayEntries();
        for (int i10 = 0; i10 < numArrayEntries; i10++) {
            i(l1VarK, l1Var.getArrayEntryAt(i10), z10, z11);
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = l1Var.getOverflowEntries().iterator();
        while (it.hasNext()) {
            i(l1VarK, it.next(), z10, z11);
        }
        return l1VarK;
    }

    public static void i(Map map, Map.Entry entry, boolean z10, boolean z11) {
        c cVar = (c) entry.getKey();
        Object value = entry.getValue();
        if (z11 && (value instanceof f0)) {
            map.put(cVar, ((f0) value).getValue());
        } else if (z10 && (value instanceof List)) {
            map.put(cVar, new ArrayList((List) value));
        } else {
            map.put(cVar, value);
        }
    }

    public static Object j(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public static int k(WireFormat.FieldType fieldType, int i10, Object obj) {
        int iComputeTagSize = CodedOutputStream.computeTagSize(i10);
        if (fieldType == WireFormat.FieldType.GROUP) {
            iComputeTagSize *= 2;
        }
        return iComputeTagSize + l(fieldType, obj);
    }

    public static int l(WireFormat.FieldType fieldType, Object obj) {
        switch (a.f13557b[fieldType.ordinal()]) {
            case 1:
                return CodedOutputStream.computeDoubleSizeNoTag(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.computeFloatSizeNoTag(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.computeInt64SizeNoTag(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.computeUInt64SizeNoTag(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.computeInt32SizeNoTag(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.computeFixed64SizeNoTag(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.computeFixed32SizeNoTag(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.computeBoolSizeNoTag(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.computeGroupSizeNoTag((t0) obj);
            case 10:
                return obj instanceof f0 ? CodedOutputStream.computeLazyFieldSizeNoTag((f0) obj) : CodedOutputStream.computeMessageSizeNoTag((t0) obj);
            case 11:
                return obj instanceof ByteString ? CodedOutputStream.computeBytesSizeNoTag((ByteString) obj) : CodedOutputStream.computeStringSizeNoTag((String) obj);
            case 12:
                return obj instanceof ByteString ? CodedOutputStream.computeBytesSizeNoTag((ByteString) obj) : CodedOutputStream.computeByteArraySizeNoTag((byte[]) obj);
            case 13:
                return CodedOutputStream.computeUInt32SizeNoTag(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.computeSFixed32SizeNoTag(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.computeSFixed64SizeNoTag(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.computeSInt32SizeNoTag(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.computeSInt64SizeNoTag(((Long) obj).longValue());
            case 18:
                return obj instanceof y.c ? CodedOutputStream.computeEnumSizeNoTag(((y.c) obj).getNumber()) : CodedOutputStream.computeEnumSizeNoTag(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static <T extends c> b newBuilder() {
        return new b((a) null);
    }

    public static <T extends c> t newFieldSet() {
        return new t();
    }

    public static int o(WireFormat.FieldType fieldType, boolean z10) {
        if (z10) {
            return 2;
        }
        return fieldType.getWireType();
    }

    public static boolean q(Map.Entry entry) {
        c cVar = (c) entry.getKey();
        if (cVar.getLiteJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        if (!cVar.isRepeated()) {
            return r(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!r(list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public static boolean r(Object obj) {
        if (obj instanceof u0) {
            return ((u0) obj).isInitialized();
        }
        if (obj instanceof f0) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    public static Object readPrimitiveField(i iVar, WireFormat.FieldType fieldType, boolean z10) throws IOException {
        return z10 ? WireFormat.b(iVar, fieldType, WireFormat.Utf8Validation.STRICT) : WireFormat.b(iVar, fieldType, WireFormat.Utf8Validation.LOOSE);
    }

    public static boolean s(WireFormat.FieldType fieldType, Object obj) {
        y.a(obj);
        switch (a.f13556a[fieldType.getJavaType().ordinal()]) {
            case 7:
                if ((obj instanceof ByteString) || (obj instanceof byte[])) {
                }
                break;
            case 8:
                if ((obj instanceof Integer) || (obj instanceof y.c)) {
                }
                break;
            case 9:
                if ((obj instanceof t0) || (obj instanceof f0)) {
                }
                break;
        }
        return false;
    }

    public static void v(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, int i10, Object obj) throws IOException {
        if (fieldType == WireFormat.FieldType.GROUP) {
            codedOutputStream.writeGroup(i10, (t0) obj);
        } else {
            codedOutputStream.writeTag(i10, o(fieldType, false));
            w(codedOutputStream, fieldType, obj);
        }
    }

    public static void w(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, Object obj) throws IOException {
        switch (a.f13557b[fieldType.ordinal()]) {
            case 1:
                codedOutputStream.writeDoubleNoTag(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.writeFloatNoTag(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.writeInt64NoTag(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.writeUInt64NoTag(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.writeInt32NoTag(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.writeFixed64NoTag(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.writeFixed32NoTag(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.writeBoolNoTag(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.writeGroupNoTag((t0) obj);
                break;
            case 10:
                codedOutputStream.writeMessageNoTag((t0) obj);
                break;
            case 11:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.writeStringNoTag((String) obj);
                } else {
                    codedOutputStream.writeBytesNoTag((ByteString) obj);
                }
                break;
            case 12:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.writeByteArrayNoTag((byte[]) obj);
                } else {
                    codedOutputStream.writeBytesNoTag((ByteString) obj);
                }
                break;
            case 13:
                codedOutputStream.writeUInt32NoTag(((Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.writeSFixed32NoTag(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.writeSFixed64NoTag(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.writeSInt32NoTag(((Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.writeSInt64NoTag(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof y.c)) {
                    codedOutputStream.writeEnumNoTag(((Integer) obj).intValue());
                } else {
                    codedOutputStream.writeEnumNoTag(((y.c) obj).getNumber());
                }
                break;
        }
    }

    public static void writeField(c cVar, Object obj, CodedOutputStream codedOutputStream) throws IOException {
        WireFormat.FieldType liteType = cVar.getLiteType();
        int number = cVar.getNumber();
        if (!cVar.isRepeated()) {
            if (obj instanceof f0) {
                v(codedOutputStream, liteType, number, ((f0) obj).getValue());
                return;
            } else {
                v(codedOutputStream, liteType, number, obj);
                return;
            }
        }
        List list = (List) obj;
        int size = list.size();
        int i10 = 0;
        if (!cVar.isPacked()) {
            while (i10 < size) {
                v(codedOutputStream, liteType, number, list.get(i10));
                i10++;
            }
        } else {
            if (list.isEmpty()) {
                return;
            }
            codedOutputStream.writeTag(number, 2);
            int iL = 0;
            for (int i11 = 0; i11 < size; i11++) {
                iL += l(liteType, list.get(i11));
            }
            codedOutputStream.writeUInt32NoTag(iL);
            while (i10 < size) {
                w(codedOutputStream, liteType, list.get(i10));
                i10++;
            }
        }
    }

    public void addRepeatedField(c cVar, Object obj) {
        List arrayList;
        if (!cVar.isRepeated()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        u(cVar, obj);
        Object field = getField(cVar);
        if (field == null) {
            arrayList = new ArrayList();
            this.f13553a.put((Comparable<Object>) cVar, (Object) arrayList);
        } else {
            arrayList = (List) field;
        }
        arrayList.add(obj);
    }

    public void clear() {
        this.f13553a.clear();
        this.f13555c = false;
    }

    public void clearField(c cVar) {
        this.f13553a.remove(cVar);
        if (this.f13553a.isEmpty()) {
            this.f13555c = false;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            return this.f13553a.equals(((t) obj).f13553a);
        }
        return false;
    }

    public Map<c, Object> getAllFields() {
        if (!this.f13555c) {
            return this.f13553a.isImmutable() ? this.f13553a : DesugarCollections.unmodifiableMap(this.f13553a);
        }
        l1 l1VarH = h(this.f13553a, false, true);
        if (this.f13553a.isImmutable()) {
            l1VarH.makeImmutable();
        }
        return l1VarH;
    }

    public Object getField(c cVar) {
        Object obj = this.f13553a.get(cVar);
        return obj instanceof f0 ? ((f0) obj).getValue() : obj;
    }

    public int getMessageSetSerializedSize() {
        int numArrayEntries = this.f13553a.getNumArrayEntries();
        int iN = 0;
        for (int i10 = 0; i10 < numArrayEntries; i10++) {
            iN += n(this.f13553a.getArrayEntryAt(i10));
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = this.f13553a.getOverflowEntries().iterator();
        while (it.hasNext()) {
            iN += n(it.next());
        }
        return iN;
    }

    public Object getRepeatedField(c cVar, int i10) {
        if (!cVar.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object field = getField(cVar);
        if (field != null) {
            return ((List) field).get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    public int getRepeatedFieldCount(c cVar) {
        if (!cVar.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object field = getField(cVar);
        if (field == null) {
            return 0;
        }
        return ((List) field).size();
    }

    public int getSerializedSize() {
        int numArrayEntries = this.f13553a.getNumArrayEntries();
        int iComputeFieldSize = 0;
        for (int i10 = 0; i10 < numArrayEntries; i10++) {
            Map.Entry<Comparable<Object>, Object> arrayEntryAt = this.f13553a.getArrayEntryAt(i10);
            iComputeFieldSize += computeFieldSize((c) arrayEntryAt.getKey(), arrayEntryAt.getValue());
        }
        for (Map.Entry<Comparable<Object>, Object> entry : this.f13553a.getOverflowEntries()) {
            iComputeFieldSize += computeFieldSize((c) entry.getKey(), entry.getValue());
        }
        return iComputeFieldSize;
    }

    public boolean hasField(c cVar) {
        if (cVar.isRepeated()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f13553a.get(cVar) != null;
    }

    public int hashCode() {
        return this.f13553a.hashCode();
    }

    public boolean isImmutable() {
        return this.f13554b;
    }

    public boolean isInitialized() {
        int numArrayEntries = this.f13553a.getNumArrayEntries();
        for (int i10 = 0; i10 < numArrayEntries; i10++) {
            if (!q(this.f13553a.getArrayEntryAt(i10))) {
                return false;
            }
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = this.f13553a.getOverflowEntries().iterator();
        while (it.hasNext()) {
            if (!q(it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<c, Object>> iterator() {
        return p() ? Collections.emptyIterator() : this.f13555c ? new f0.c(this.f13553a.entrySet().iterator()) : this.f13553a.entrySet().iterator();
    }

    public Iterator m() {
        return p() ? Collections.emptyIterator() : this.f13555c ? new f0.c(this.f13553a.h().iterator()) : this.f13553a.h().iterator();
    }

    public void makeImmutable() {
        if (this.f13554b) {
            return;
        }
        int numArrayEntries = this.f13553a.getNumArrayEntries();
        for (int i10 = 0; i10 < numArrayEntries; i10++) {
            Map.Entry<Comparable<Object>, Object> arrayEntryAt = this.f13553a.getArrayEntryAt(i10);
            if (arrayEntryAt.getValue() instanceof GeneratedMessageLite) {
                ((GeneratedMessageLite) arrayEntryAt.getValue()).makeImmutable();
            }
        }
        this.f13553a.makeImmutable();
        this.f13554b = true;
    }

    public void mergeFrom(t tVar) {
        int numArrayEntries = tVar.f13553a.getNumArrayEntries();
        for (int i10 = 0; i10 < numArrayEntries; i10++) {
            t(tVar.f13553a.getArrayEntryAt(i10));
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = tVar.f13553a.getOverflowEntries().iterator();
        while (it.hasNext()) {
            t(it.next());
        }
    }

    public final int n(Map.Entry entry) {
        c cVar = (c) entry.getKey();
        Object value = entry.getValue();
        return (cVar.getLiteJavaType() != WireFormat.JavaType.MESSAGE || cVar.isRepeated() || cVar.isPacked()) ? computeFieldSize(cVar, value) : value instanceof f0 ? CodedOutputStream.computeLazyFieldMessageSetExtensionSize(((c) entry.getKey()).getNumber(), (f0) value) : CodedOutputStream.computeMessageSetExtensionSize(((c) entry.getKey()).getNumber(), (t0) value);
    }

    public boolean p() {
        return this.f13553a.isEmpty();
    }

    public void setField(c cVar, Object obj) {
        if (!cVar.isRepeated()) {
            u(cVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                u(cVar, it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof f0) {
            this.f13555c = true;
        }
        this.f13553a.put((Comparable<Object>) cVar, obj);
    }

    public void setRepeatedField(c cVar, int i10, Object obj) {
        if (!cVar.isRepeated()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object field = getField(cVar);
        if (field == null) {
            throw new IndexOutOfBoundsException();
        }
        u(cVar, obj);
        ((List) field).set(i10, obj);
    }

    public final void t(Map.Entry entry) {
        c cVar = (c) entry.getKey();
        Object value = entry.getValue();
        boolean z10 = value instanceof f0;
        if (cVar.isRepeated()) {
            if (z10) {
                throw new IllegalStateException("Lazy fields can not be repeated");
            }
            Object field = getField(cVar);
            if (field == null) {
                field = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) field).add(j(it.next()));
            }
            this.f13553a.put((Comparable<Object>) cVar, field);
            return;
        }
        if (cVar.getLiteJavaType() != WireFormat.JavaType.MESSAGE) {
            if (z10) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.f13553a.put((Comparable<Object>) cVar, j(value));
            return;
        }
        Object field2 = getField(cVar);
        if (field2 == null) {
            this.f13553a.put((Comparable<Object>) cVar, j(value));
            if (z10) {
                this.f13555c = true;
                return;
            }
            return;
        }
        if (z10) {
            value = ((f0) value).getValue();
        }
        this.f13553a.put((Comparable<Object>) cVar, (Object) cVar.internalMergeFrom(((t0) field2).toBuilder(), (t0) value).build());
    }

    public final void u(c cVar, Object obj) {
        if (!s(cVar.getLiteType(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(cVar.getNumber()), cVar.getLiteType().getJavaType(), obj.getClass().getName()));
        }
    }

    public void writeMessageSetTo(CodedOutputStream codedOutputStream) throws IOException {
        int numArrayEntries = this.f13553a.getNumArrayEntries();
        for (int i10 = 0; i10 < numArrayEntries; i10++) {
            x(this.f13553a.getArrayEntryAt(i10), codedOutputStream);
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = this.f13553a.getOverflowEntries().iterator();
        while (it.hasNext()) {
            x(it.next(), codedOutputStream);
        }
    }

    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        int numArrayEntries = this.f13553a.getNumArrayEntries();
        for (int i10 = 0; i10 < numArrayEntries; i10++) {
            Map.Entry<Comparable<Object>, Object> arrayEntryAt = this.f13553a.getArrayEntryAt(i10);
            writeField((c) arrayEntryAt.getKey(), arrayEntryAt.getValue(), codedOutputStream);
        }
        for (Map.Entry<Comparable<Object>, Object> entry : this.f13553a.getOverflowEntries()) {
            writeField((c) entry.getKey(), entry.getValue(), codedOutputStream);
        }
    }

    public final void x(Map.Entry entry, CodedOutputStream codedOutputStream) throws IOException {
        c cVar = (c) entry.getKey();
        if (cVar.getLiteJavaType() != WireFormat.JavaType.MESSAGE || cVar.isRepeated() || cVar.isPacked()) {
            writeField(cVar, entry.getValue(), codedOutputStream);
            return;
        }
        Object value = entry.getValue();
        if (!(value instanceof f0)) {
            codedOutputStream.writeMessageSetExtension(((c) entry.getKey()).getNumber(), (t0) value);
        } else {
            codedOutputStream.writeRawMessageSetExtension(((c) entry.getKey()).getNumber(), ((f0) value).toByteString());
        }
    }

    public t() {
        this.f13553a = l1.k();
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public t m3807clone() {
        t tVarNewFieldSet = newFieldSet();
        int numArrayEntries = this.f13553a.getNumArrayEntries();
        for (int i10 = 0; i10 < numArrayEntries; i10++) {
            Map.Entry<Comparable<Object>, Object> arrayEntryAt = this.f13553a.getArrayEntryAt(i10);
            tVarNewFieldSet.setField((c) arrayEntryAt.getKey(), arrayEntryAt.getValue());
        }
        for (Map.Entry<Comparable<Object>, Object> entry : this.f13553a.getOverflowEntries()) {
            tVarNewFieldSet.setField((c) entry.getKey(), entry.getValue());
        }
        tVarNewFieldSet.f13555c = this.f13555c;
        return tVarNewFieldSet;
    }

    public t(boolean z10) {
        this(l1.k());
        makeImmutable();
    }

    public t(l1 l1Var) {
        this.f13553a = l1Var;
        makeImmutable();
    }
}
