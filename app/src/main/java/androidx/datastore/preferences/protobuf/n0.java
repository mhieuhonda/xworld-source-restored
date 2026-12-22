package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.WireFormat;
import androidx.datastore.preferences.protobuf.t0;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f13478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f13480c;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13481a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f13481a = iArr;
            try {
                iArr[WireFormat.FieldType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13481a[WireFormat.FieldType.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13481a[WireFormat.FieldType.GROUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class b {
        public final Object defaultKey;
        public final Object defaultValue;
        public final WireFormat.FieldType keyType;
        public final WireFormat.FieldType valueType;

        public b(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
            this.keyType = fieldType;
            this.defaultKey = obj;
            this.valueType = fieldType2;
            this.defaultValue = obj2;
        }
    }

    public n0(WireFormat.FieldType fieldType, Object obj, WireFormat.FieldType fieldType2, Object obj2) {
        this.f13478a = new b(fieldType, obj, fieldType2, obj2);
        this.f13479b = obj;
        this.f13480c = obj2;
    }

    public static int a(b bVar, Object obj, Object obj2) {
        return t.k(bVar.keyType, 1, obj) + t.k(bVar.valueType, 2, obj2);
    }

    public static Map.Entry c(i iVar, b bVar, o oVar) throws IOException {
        Object objD = bVar.defaultKey;
        Object objD2 = bVar.defaultValue;
        while (true) {
            int tag = iVar.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == WireFormat.a(1, bVar.keyType.getWireType())) {
                objD = d(iVar, oVar, bVar.keyType, objD);
            } else if (tag == WireFormat.a(2, bVar.valueType.getWireType())) {
                objD2 = d(iVar, oVar, bVar.valueType, objD2);
            } else if (!iVar.skipField(tag)) {
                break;
            }
        }
        return new AbstractMap.SimpleImmutableEntry(objD, objD2);
    }

    public static Object d(i iVar, o oVar, WireFormat.FieldType fieldType, Object obj) throws IOException {
        int i10 = a.f13481a[fieldType.ordinal()];
        if (i10 == 1) {
            t0.a builder = ((t0) obj).toBuilder();
            iVar.readMessage(builder, oVar);
            return builder.buildPartial();
        }
        if (i10 == 2) {
            return Integer.valueOf(iVar.readEnum());
        }
        if (i10 != 3) {
            return t.readPrimitiveField(iVar, fieldType, true);
        }
        throw new RuntimeException("Groups are not allowed in maps.");
    }

    public static void e(CodedOutputStream codedOutputStream, b bVar, Object obj, Object obj2) throws IOException {
        t.v(codedOutputStream, bVar.keyType, 1, obj);
        t.v(codedOutputStream, bVar.valueType, 2, obj2);
    }

    public static <K, V> n0 newDefaultInstance(WireFormat.FieldType fieldType, K k10, WireFormat.FieldType fieldType2, V v10) {
        return new n0(fieldType, k10, fieldType2, v10);
    }

    public b b() {
        return this.f13478a;
    }

    public int computeMessageSize(int i10, Object obj, Object obj2) {
        return CodedOutputStream.computeTagSize(i10) + CodedOutputStream.d(a(this.f13478a, obj, obj2));
    }

    public Object getKey() {
        return this.f13479b;
    }

    public Object getValue() {
        return this.f13480c;
    }

    public Map.Entry<Object, Object> parseEntry(ByteString byteString, o oVar) throws IOException {
        return c(byteString.newCodedInput(), this.f13478a, oVar);
    }

    public void parseInto(MapFieldLite<Object, Object> mapFieldLite, i iVar, o oVar) throws IOException {
        int iPushLimit = iVar.pushLimit(iVar.readRawVarint32());
        b bVar = this.f13478a;
        Object objD = bVar.defaultKey;
        Object objD2 = bVar.defaultValue;
        while (true) {
            int tag = iVar.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == WireFormat.a(1, this.f13478a.keyType.getWireType())) {
                objD = d(iVar, oVar, this.f13478a.keyType, objD);
            } else if (tag == WireFormat.a(2, this.f13478a.valueType.getWireType())) {
                objD2 = d(iVar, oVar, this.f13478a.valueType, objD2);
            } else if (!iVar.skipField(tag)) {
                break;
            }
        }
        iVar.checkLastTagWas(0);
        iVar.popLimit(iPushLimit);
        mapFieldLite.put(objD, objD2);
    }

    public void serializeTo(CodedOutputStream codedOutputStream, int i10, Object obj, Object obj2) throws IOException {
        codedOutputStream.writeTag(i10, 2);
        codedOutputStream.writeUInt32NoTag(a(this.f13478a, obj, obj2));
        e(codedOutputStream, this.f13478a, obj, obj2);
    }
}
