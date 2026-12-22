package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.WireFormat;
import androidx.datastore.preferences.protobuf.t0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class q extends p {

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13497a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f13497a = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13497a[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13497a[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13497a[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13497a[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13497a[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13497a[WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13497a[WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13497a[WireFormat.FieldType.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13497a[WireFormat.FieldType.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13497a[WireFormat.FieldType.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13497a[WireFormat.FieldType.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f13497a[WireFormat.FieldType.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f13497a[WireFormat.FieldType.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f13497a[WireFormat.FieldType.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f13497a[WireFormat.FieldType.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f13497a[WireFormat.FieldType.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f13497a[WireFormat.FieldType.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.p
    public int a(Map.Entry entry) {
        return ((GeneratedMessageLite.f) entry.getKey()).getNumber();
    }

    @Override // androidx.datastore.preferences.protobuf.p
    public Object b(o oVar, t0 t0Var, int i10) {
        return oVar.findLiteExtensionByNumber(t0Var, i10);
    }

    @Override // androidx.datastore.preferences.protobuf.p
    public t c(Object obj) {
        return ((GeneratedMessageLite.d) obj).extensions;
    }

    @Override // androidx.datastore.preferences.protobuf.p
    public t d(Object obj) {
        return ((GeneratedMessageLite.d) obj).C();
    }

    @Override // androidx.datastore.preferences.protobuf.p
    public boolean e(t0 t0Var) {
        return t0Var instanceof GeneratedMessageLite.d;
    }

    @Override // androidx.datastore.preferences.protobuf.p
    public void f(Object obj) {
        c(obj).makeImmutable();
    }

    @Override // androidx.datastore.preferences.protobuf.p
    public Object g(Object obj, h1 h1Var, Object obj2, o oVar, t tVar, Object obj3, o1 o1Var) throws IOException {
        Object objValueOf;
        Object field;
        ArrayList arrayList;
        GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj2;
        int number = gVar.getNumber();
        if (gVar.f13310d.isRepeated() && gVar.f13310d.isPacked()) {
            switch (a.f13497a[gVar.getLiteType().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    h1Var.readDoubleList(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    h1Var.readFloatList(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    h1Var.readInt64List(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    h1Var.readUInt64List(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    h1Var.readInt32List(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    h1Var.readFixed64List(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    h1Var.readFixed32List(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    h1Var.readBoolList(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    h1Var.readUInt32List(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    h1Var.readSFixed32List(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    h1Var.readSFixed64List(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    h1Var.readSInt32List(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    h1Var.readSInt64List(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    h1Var.readEnumList(arrayList);
                    obj3 = k1.z(obj, number, arrayList, gVar.f13310d.getEnumType(), obj3, o1Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + gVar.f13310d.getLiteType());
            }
            tVar.setField(gVar.f13310d, arrayList);
            return obj3;
        }
        if (gVar.getLiteType() != WireFormat.FieldType.ENUM) {
            switch (a.f13497a[gVar.getLiteType().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(h1Var.readDouble());
                    break;
                case 2:
                    objValueOf = Float.valueOf(h1Var.readFloat());
                    break;
                case 3:
                    objValueOf = Long.valueOf(h1Var.readInt64());
                    break;
                case 4:
                    objValueOf = Long.valueOf(h1Var.readUInt64());
                    break;
                case 5:
                    objValueOf = Integer.valueOf(h1Var.readInt32());
                    break;
                case 6:
                    objValueOf = Long.valueOf(h1Var.readFixed64());
                    break;
                case 7:
                    objValueOf = Integer.valueOf(h1Var.readFixed32());
                    break;
                case 8:
                    objValueOf = Boolean.valueOf(h1Var.readBool());
                    break;
                case 9:
                    objValueOf = Integer.valueOf(h1Var.readUInt32());
                    break;
                case 10:
                    objValueOf = Integer.valueOf(h1Var.readSFixed32());
                    break;
                case 11:
                    objValueOf = Long.valueOf(h1Var.readSFixed64());
                    break;
                case 12:
                    objValueOf = Integer.valueOf(h1Var.readSInt32());
                    break;
                case 13:
                    objValueOf = Long.valueOf(h1Var.readSInt64());
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    objValueOf = h1Var.readBytes();
                    break;
                case 16:
                    objValueOf = h1Var.readString();
                    break;
                case 17:
                    if (!gVar.isRepeated()) {
                        Object field2 = tVar.getField(gVar.f13310d);
                        if (field2 instanceof GeneratedMessageLite) {
                            i1 i1VarSchemaFor = e1.getInstance().schemaFor(field2);
                            if (!((GeneratedMessageLite) field2).t()) {
                                Object objNewInstance = i1VarSchemaFor.newInstance();
                                i1VarSchemaFor.mergeFrom(objNewInstance, field2);
                                tVar.setField(gVar.f13310d, objNewInstance);
                                field2 = objNewInstance;
                            }
                            h1Var.mergeGroupField(field2, i1VarSchemaFor, oVar);
                            return obj3;
                        }
                    }
                    objValueOf = h1Var.readGroup(gVar.getMessageDefaultInstance().getClass(), oVar);
                    break;
                case 18:
                    if (!gVar.isRepeated()) {
                        Object field3 = tVar.getField(gVar.f13310d);
                        if (field3 instanceof GeneratedMessageLite) {
                            i1 i1VarSchemaFor2 = e1.getInstance().schemaFor(field3);
                            if (!((GeneratedMessageLite) field3).t()) {
                                Object objNewInstance2 = i1VarSchemaFor2.newInstance();
                                i1VarSchemaFor2.mergeFrom(objNewInstance2, field3);
                                tVar.setField(gVar.f13310d, objNewInstance2);
                                field3 = objNewInstance2;
                            }
                            h1Var.mergeMessageField(field3, i1VarSchemaFor2, oVar);
                            return obj3;
                        }
                    }
                    objValueOf = h1Var.readMessage(gVar.getMessageDefaultInstance().getClass(), oVar);
                    break;
                default:
                    objValueOf = null;
                    break;
            }
        } else {
            int int32 = h1Var.readInt32();
            if (gVar.f13310d.getEnumType().findValueByNumber(int32) == null) {
                return k1.I(obj, number, int32, obj3, o1Var);
            }
            objValueOf = Integer.valueOf(int32);
        }
        if (gVar.isRepeated()) {
            tVar.addRepeatedField(gVar.f13310d, objValueOf);
            return obj3;
        }
        int i10 = a.f13497a[gVar.getLiteType().ordinal()];
        if ((i10 == 17 || i10 == 18) && (field = tVar.getField(gVar.f13310d)) != null) {
            objValueOf = y.d(field, objValueOf);
        }
        tVar.setField(gVar.f13310d, objValueOf);
        return obj3;
    }

    @Override // androidx.datastore.preferences.protobuf.p
    public void h(h1 h1Var, Object obj, o oVar, t tVar) throws IOException {
        GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
        tVar.setField(gVar.f13310d, h1Var.readMessage(gVar.getMessageDefaultInstance().getClass(), oVar));
    }

    @Override // androidx.datastore.preferences.protobuf.p
    public void i(ByteString byteString, Object obj, o oVar, t tVar) throws IOException {
        GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
        t0.a aVarNewBuilderForType = gVar.getMessageDefaultInstance().newBuilderForType();
        i iVarNewCodedInput = byteString.newCodedInput();
        aVarNewBuilderForType.mergeFrom(iVarNewCodedInput, oVar);
        tVar.setField(gVar.f13310d, aVarNewBuilderForType.buildPartial());
        iVarNewCodedInput.checkLastTagWas(0);
    }

    @Override // androidx.datastore.preferences.protobuf.p
    public void j(Writer writer, Map.Entry entry) throws IOException {
        GeneratedMessageLite.f fVar = (GeneratedMessageLite.f) entry.getKey();
        if (!fVar.isRepeated()) {
            switch (a.f13497a[fVar.getLiteType().ordinal()]) {
                case 1:
                    writer.writeDouble(fVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    writer.writeFloat(fVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    writer.writeInt64(fVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    writer.writeUInt64(fVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    writer.writeInt32(fVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    writer.writeFixed64(fVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    writer.writeFixed32(fVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    writer.writeBool(fVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    writer.writeUInt32(fVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    writer.writeSFixed32(fVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    writer.writeSFixed64(fVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    writer.writeSInt32(fVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    writer.writeSInt64(fVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    writer.writeInt32(fVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    writer.writeBytes(fVar.getNumber(), (ByteString) entry.getValue());
                    break;
                case 16:
                    writer.writeString(fVar.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    writer.writeGroup(fVar.getNumber(), entry.getValue(), e1.getInstance().schemaFor((Class) entry.getValue().getClass()));
                    break;
                case 18:
                    writer.writeMessage(fVar.getNumber(), entry.getValue(), e1.getInstance().schemaFor((Class) entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.f13497a[fVar.getLiteType().ordinal()]) {
            case 1:
                k1.writeDoubleList(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                break;
            case 2:
                k1.writeFloatList(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                break;
            case 3:
                k1.writeInt64List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                break;
            case 4:
                k1.writeUInt64List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                break;
            case 5:
                k1.writeInt32List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                break;
            case 6:
                k1.writeFixed64List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                break;
            case 7:
                k1.writeFixed32List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                break;
            case 8:
                k1.writeBoolList(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                break;
            case 9:
                k1.writeUInt32List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                break;
            case 10:
                k1.writeSFixed32List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                break;
            case 11:
                k1.writeSFixed64List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                break;
            case 12:
                k1.writeSInt32List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                break;
            case 13:
                k1.writeSInt64List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                break;
            case 14:
                k1.writeInt32List(fVar.getNumber(), (List) entry.getValue(), writer, fVar.isPacked());
                break;
            case 15:
                k1.writeBytesList(fVar.getNumber(), (List) entry.getValue(), writer);
                break;
            case 16:
                k1.writeStringList(fVar.getNumber(), (List) entry.getValue(), writer);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    k1.writeGroupList(fVar.getNumber(), (List) entry.getValue(), writer, e1.getInstance().schemaFor((Class) list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    k1.writeMessageList(fVar.getNumber(), (List) entry.getValue(), writer, e1.getInstance().schemaFor((Class) list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}
