package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.WireFormat;
import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.e;
import androidx.datastore.preferences.protobuf.t;
import androidx.datastore.preferences.protobuf.t0;
import androidx.datastore.preferences.protobuf.y;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class GeneratedMessageLite extends androidx.datastore.preferences.protobuf.a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, GeneratedMessageLite> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected p1 unknownFields = p1.getDefaultInstance();

    public enum MethodToInvoke {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    public static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final byte[] asBytes;
        private final Class<?> messageClass;
        private final String messageClassName;

        public SerializedForm(t0 t0Var) {
            this.messageClass = t0Var.getClass();
            this.messageClassName = t0Var.getClass().getName();
            this.asBytes = t0Var.toByteArray();
        }

        public static SerializedForm of(t0 t0Var) {
            return new SerializedForm(t0Var);
        }

        private Class<?> resolveMessageClass() throws ClassNotFoundException {
            Class<?> cls = this.messageClass;
            return cls != null ? cls : Class.forName(this.messageClassName);
        }

        public Object readResolve() throws ObjectStreamException {
            try {
                Field declaredField = resolveMessageClass().getDeclaredField("DEFAULT_INSTANCE");
                declaredField.setAccessible(true);
                return ((t0) declaredField.get(null)).newBuilderForType().mergeFrom(this.asBytes).buildPartial();
            } catch (InvalidProtocolBufferException e10) {
                throw new RuntimeException("Unable to understand proto buffer", e10);
            } catch (ClassNotFoundException e11) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e11);
            } catch (IllegalAccessException e12) {
                throw new RuntimeException("Unable to call parsePartialFrom", e12);
            } catch (NoSuchFieldException e13) {
                throw new RuntimeException("Unable to find DEFAULT_INSTANCE in " + this.messageClassName, e13);
            } catch (SecurityException e14) {
                throw new RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.messageClassName, e14);
            }
        }
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13295a;

        static {
            int[] iArr = new int[WireFormat.JavaType.values().length];
            f13295a = iArr;
            try {
                iArr[WireFormat.JavaType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13295a[WireFormat.JavaType.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static abstract class b extends a.AbstractC0196a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final GeneratedMessageLite f13296a;
        protected GeneratedMessageLite instance;

        public b(GeneratedMessageLite generatedMessageLite) {
            this.f13296a = generatedMessageLite;
            if (generatedMessageLite.t()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.instance = d();
        }

        public static void c(Object obj, Object obj2) {
            e1.getInstance().schemaFor(obj).mergeFrom(obj, obj2);
        }

        private GeneratedMessageLite d() {
            return this.f13296a.v();
        }

        public final void copyOnWrite() {
            if (this.instance.t()) {
                return;
            }
            copyOnWriteInternal();
        }

        public void copyOnWriteInternal() {
            GeneratedMessageLite generatedMessageLiteD = d();
            c(generatedMessageLiteD, this.instance);
            this.instance = generatedMessageLiteD;
        }

        @Override // androidx.datastore.preferences.protobuf.a.AbstractC0196a, androidx.datastore.preferences.protobuf.t0.a, androidx.datastore.preferences.protobuf.u0
        public final boolean isInitialized() {
            return GeneratedMessageLite.isInitialized(this.instance, false);
        }

        @Override // androidx.datastore.preferences.protobuf.a.AbstractC0196a, androidx.datastore.preferences.protobuf.t0.a
        public final GeneratedMessageLite build() {
            GeneratedMessageLite generatedMessageLiteBuildPartial = buildPartial();
            if (generatedMessageLiteBuildPartial.isInitialized()) {
                return generatedMessageLiteBuildPartial;
            }
            throw a.AbstractC0196a.newUninitializedMessageException(generatedMessageLiteBuildPartial);
        }

        @Override // androidx.datastore.preferences.protobuf.a.AbstractC0196a, androidx.datastore.preferences.protobuf.t0.a
        public GeneratedMessageLite buildPartial() {
            if (!this.instance.t()) {
                return this.instance;
            }
            this.instance.makeImmutable();
            return this.instance;
        }

        @Override // androidx.datastore.preferences.protobuf.a.AbstractC0196a, androidx.datastore.preferences.protobuf.t0.a
        public final b clear() {
            if (this.f13296a.t()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.instance = d();
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.a.AbstractC0196a, androidx.datastore.preferences.protobuf.t0.a, androidx.datastore.preferences.protobuf.u0
        public GeneratedMessageLite getDefaultInstanceForType() {
            return this.f13296a;
        }

        @Override // androidx.datastore.preferences.protobuf.a.AbstractC0196a
        public b internalMergeFrom(GeneratedMessageLite generatedMessageLite) {
            return mergeFrom(generatedMessageLite);
        }

        @Override // androidx.datastore.preferences.protobuf.a.AbstractC0196a
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public b mo3806clone() {
            b bVarNewBuilderForType = getDefaultInstanceForType().newBuilderForType();
            bVarNewBuilderForType.instance = buildPartial();
            return bVarNewBuilderForType;
        }

        public b mergeFrom(GeneratedMessageLite generatedMessageLite) {
            if (getDefaultInstanceForType().equals(generatedMessageLite)) {
                return this;
            }
            copyOnWrite();
            c(this.instance, generatedMessageLite);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.a.AbstractC0196a, androidx.datastore.preferences.protobuf.t0.a
        public b mergeFrom(byte[] bArr, int i10, int i11, o oVar) throws InvalidProtocolBufferException {
            copyOnWrite();
            try {
                e1.getInstance().schemaFor(this.instance).mergeFrom(this.instance, bArr, i10, i10 + i11, new e.b(oVar));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e11);
            } catch (IndexOutOfBoundsException unused) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.a.AbstractC0196a, androidx.datastore.preferences.protobuf.t0.a
        public b mergeFrom(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
            return mergeFrom(bArr, i10, i11, o.getEmptyRegistry());
        }

        @Override // androidx.datastore.preferences.protobuf.a.AbstractC0196a, androidx.datastore.preferences.protobuf.t0.a
        public b mergeFrom(i iVar, o oVar) throws IOException {
            copyOnWrite();
            try {
                e1.getInstance().schemaFor(this.instance).mergeFrom(this.instance, j.forCodedInput(iVar), oVar);
                return this;
            } catch (RuntimeException e10) {
                if (e10.getCause() instanceof IOException) {
                    throw ((IOException) e10.getCause());
                }
                throw e10;
            }
        }
    }

    public interface e extends u0 {
        @Override // androidx.datastore.preferences.protobuf.u0
        /* synthetic */ t0 getDefaultInstanceForType();

        <Type> Type getExtension(m mVar);

        <Type> Type getExtension(m mVar, int i10);

        <Type> int getExtensionCount(m mVar);

        <Type> boolean hasExtension(m mVar);

        @Override // androidx.datastore.preferences.protobuf.u0
        /* synthetic */ boolean isInitialized();
    }

    public static final class f implements t.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y.d f13302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f13303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WireFormat.FieldType f13304c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f13305d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f13306e;

        public f(y.d dVar, int i10, WireFormat.FieldType fieldType, boolean z10, boolean z11) {
            this.f13302a = dVar;
            this.f13303b = i10;
            this.f13304c = fieldType;
            this.f13305d = z10;
            this.f13306e = z11;
        }

        @Override // androidx.datastore.preferences.protobuf.t.c
        public y.d getEnumType() {
            return this.f13302a;
        }

        @Override // androidx.datastore.preferences.protobuf.t.c
        public WireFormat.JavaType getLiteJavaType() {
            return this.f13304c.getJavaType();
        }

        @Override // androidx.datastore.preferences.protobuf.t.c
        public WireFormat.FieldType getLiteType() {
            return this.f13304c;
        }

        @Override // androidx.datastore.preferences.protobuf.t.c
        public int getNumber() {
            return this.f13303b;
        }

        @Override // androidx.datastore.preferences.protobuf.t.c
        public t0.a internalMergeFrom(t0.a aVar, t0 t0Var) {
            return ((b) aVar).mergeFrom((GeneratedMessageLite) t0Var);
        }

        @Override // androidx.datastore.preferences.protobuf.t.c
        public boolean isPacked() {
            return this.f13306e;
        }

        @Override // androidx.datastore.preferences.protobuf.t.c
        public boolean isRepeated() {
            return this.f13305d;
        }

        @Override // java.lang.Comparable
        public int compareTo(f fVar) {
            return this.f13303b - fVar.f13303b;
        }
    }

    public static class g extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t0 f13307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f13308b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final t0 f13309c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final f f13310d;

        public g(t0 t0Var, Object obj, t0 t0Var2, f fVar, Class cls) {
            if (t0Var == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (fVar.getLiteType() == WireFormat.FieldType.MESSAGE && t0Var2 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f13307a = t0Var;
            this.f13308b = obj;
            this.f13309c = t0Var2;
            this.f13310d = fVar;
        }

        public Object b(Object obj) {
            if (!this.f13310d.isRepeated()) {
                return c(obj);
            }
            if (this.f13310d.getLiteJavaType() != WireFormat.JavaType.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(c(it.next()));
            }
            return arrayList;
        }

        public Object c(Object obj) {
            return this.f13310d.getLiteJavaType() == WireFormat.JavaType.ENUM ? this.f13310d.f13302a.findValueByNumber(((Integer) obj).intValue()) : obj;
        }

        public Object d(Object obj) {
            return this.f13310d.getLiteJavaType() == WireFormat.JavaType.ENUM ? Integer.valueOf(((y.c) obj).getNumber()) : obj;
        }

        public t0 getContainingTypeDefaultInstance() {
            return this.f13307a;
        }

        @Override // androidx.datastore.preferences.protobuf.m
        public Object getDefaultValue() {
            return this.f13308b;
        }

        @Override // androidx.datastore.preferences.protobuf.m
        public WireFormat.FieldType getLiteType() {
            return this.f13310d.getLiteType();
        }

        @Override // androidx.datastore.preferences.protobuf.m
        public t0 getMessageDefaultInstance() {
            return this.f13309c;
        }

        @Override // androidx.datastore.preferences.protobuf.m
        public int getNumber() {
            return this.f13310d.getNumber();
        }

        @Override // androidx.datastore.preferences.protobuf.m
        public boolean isRepeated() {
            return this.f13310d.f13305d;
        }
    }

    public static y.a emptyBooleanList() {
        return androidx.datastore.preferences.protobuf.f.emptyList();
    }

    public static y.b emptyDoubleList() {
        return l.emptyList();
    }

    public static y.f emptyFloatList() {
        return u.emptyList();
    }

    public static y.g emptyIntList() {
        return w.emptyList();
    }

    public static y.h emptyLongList() {
        return l0.emptyList();
    }

    public static <E> y.i emptyProtobufList() {
        return f1.emptyList();
    }

    public static g i(m mVar) {
        if (mVar.a()) {
            return (g) mVar;
        }
        throw new IllegalArgumentException("Expected a lite extension.");
    }

    public static GeneratedMessageLite j(GeneratedMessageLite generatedMessageLite) throws InvalidProtocolBufferException {
        if (generatedMessageLite == null || generatedMessageLite.isInitialized()) {
            return generatedMessageLite;
        }
        throw generatedMessageLite.d().asInvalidProtocolBufferException().setUnfinishedMessage(generatedMessageLite);
    }

    public static y.g mutableCopy(y.g gVar) {
        int size = gVar.size();
        return gVar.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    public static Object newMessageInfo(t0 t0Var, String str, Object[] objArr) {
        return new g1(t0Var, str, objArr);
    }

    public static <ContainingType extends t0, Type> g newRepeatedGeneratedExtension(ContainingType containingtype, t0 t0Var, y.d dVar, int i10, WireFormat.FieldType fieldType, boolean z10, Class cls) {
        return new g(containingtype, Collections.EMPTY_LIST, t0Var, new f(dVar, i10, fieldType, true, z10), cls);
    }

    public static <ContainingType extends t0, Type> g newSingularGeneratedExtension(ContainingType containingtype, Type type, t0 t0Var, y.d dVar, int i10, WireFormat.FieldType fieldType, Class cls) {
        return new g(containingtype, type, t0Var, new f(dVar, i10, fieldType, false, false), cls);
    }

    public static GeneratedMessageLite p(Class cls) {
        GeneratedMessageLite generatedMessageLite = defaultInstanceMap.get(cls);
        if (generatedMessageLite == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                generatedMessageLite = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (generatedMessageLite != null) {
            return generatedMessageLite;
        }
        GeneratedMessageLite defaultInstanceForType = ((GeneratedMessageLite) r1.l(cls)).getDefaultInstanceForType();
        if (defaultInstanceForType == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, defaultInstanceForType);
        return defaultInstanceForType;
    }

    public static <T extends GeneratedMessageLite> T parseDelimitedFrom(T t10, InputStream inputStream) throws InvalidProtocolBufferException {
        return (T) j(w(t10, inputStream, o.getEmptyRegistry()));
    }

    public static <T extends GeneratedMessageLite> T parseFrom(T t10, ByteBuffer byteBuffer, o oVar) throws InvalidProtocolBufferException {
        return (T) j(parseFrom(t10, i.newInstance(byteBuffer), oVar));
    }

    public static <T extends GeneratedMessageLite> T parsePartialFrom(T t10, i iVar) throws InvalidProtocolBufferException {
        return (T) y(t10, iVar, o.getEmptyRegistry());
    }

    public static <T extends GeneratedMessageLite> void registerDefaultInstance(Class<T> cls, T t10) {
        t10.u();
        defaultInstanceMap.put(cls, t10);
    }

    public static Object s(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static GeneratedMessageLite w(GeneratedMessageLite generatedMessageLite, InputStream inputStream, o oVar) throws InvalidProtocolBufferException {
        try {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return null;
            }
            i iVarNewInstance = i.newInstance(new a.AbstractC0196a.C0197a(inputStream, i.readRawVarint32(i10, inputStream)));
            GeneratedMessageLite generatedMessageLiteY = y(generatedMessageLite, iVarNewInstance, oVar);
            try {
                iVarNewInstance.checkLastTagWas(0);
                return generatedMessageLiteY;
            } catch (InvalidProtocolBufferException e10) {
                throw e10.setUnfinishedMessage(generatedMessageLiteY);
            }
        } catch (InvalidProtocolBufferException e11) {
            if (e11.getThrownFromInputStream()) {
                throw new InvalidProtocolBufferException((IOException) e11);
            }
            throw e11;
        } catch (IOException e12) {
            throw new InvalidProtocolBufferException(e12);
        }
    }

    public static GeneratedMessageLite x(GeneratedMessageLite generatedMessageLite, ByteString byteString, o oVar) throws InvalidProtocolBufferException {
        i iVarNewCodedInput = byteString.newCodedInput();
        GeneratedMessageLite generatedMessageLiteY = y(generatedMessageLite, iVarNewCodedInput, oVar);
        try {
            iVarNewCodedInput.checkLastTagWas(0);
            return generatedMessageLiteY;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(generatedMessageLiteY);
        }
    }

    public static GeneratedMessageLite y(GeneratedMessageLite generatedMessageLite, i iVar, o oVar) throws InvalidProtocolBufferException {
        GeneratedMessageLite generatedMessageLiteV = generatedMessageLite.v();
        try {
            i1 i1VarSchemaFor = e1.getInstance().schemaFor(generatedMessageLiteV);
            i1VarSchemaFor.mergeFrom(generatedMessageLiteV, j.forCodedInput(iVar), oVar);
            i1VarSchemaFor.makeImmutable(generatedMessageLiteV);
            return generatedMessageLiteV;
        } catch (InvalidProtocolBufferException e10) {
            e = e10;
            if (e.getThrownFromInputStream()) {
                e = new InvalidProtocolBufferException((IOException) e);
            }
            throw e.setUnfinishedMessage(generatedMessageLiteV);
        } catch (UninitializedMessageException e11) {
            throw e11.asInvalidProtocolBufferException().setUnfinishedMessage(generatedMessageLiteV);
        } catch (IOException e12) {
            if (e12.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e12.getCause());
            }
            throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(generatedMessageLiteV);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e13.getCause());
            }
            throw e13;
        }
    }

    public static GeneratedMessageLite z(GeneratedMessageLite generatedMessageLite, byte[] bArr, int i10, int i11, o oVar) throws InvalidProtocolBufferException {
        if (i11 == 0) {
            return generatedMessageLite;
        }
        GeneratedMessageLite generatedMessageLiteV = generatedMessageLite.v();
        try {
            i1 i1VarSchemaFor = e1.getInstance().schemaFor(generatedMessageLiteV);
            i1VarSchemaFor.mergeFrom(generatedMessageLiteV, bArr, i10, i10 + i11, new e.b(oVar));
            i1VarSchemaFor.makeImmutable(generatedMessageLiteV);
            return generatedMessageLiteV;
        } catch (InvalidProtocolBufferException e10) {
            InvalidProtocolBufferException invalidProtocolBufferException = e10;
            if (invalidProtocolBufferException.getThrownFromInputStream()) {
                invalidProtocolBufferException = new InvalidProtocolBufferException((IOException) invalidProtocolBufferException);
            }
            throw invalidProtocolBufferException.setUnfinishedMessage(generatedMessageLiteV);
        } catch (UninitializedMessageException e11) {
            throw e11.asInvalidProtocolBufferException().setUnfinishedMessage(generatedMessageLiteV);
        } catch (IOException e12) {
            if (e12.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e12.getCause());
            }
            throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(generatedMessageLiteV);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.truncatedMessage().setUnfinishedMessage(generatedMessageLiteV);
        }
    }

    public void A(int i10) {
        this.memoizedHashCode = i10;
    }

    @Override // androidx.datastore.preferences.protobuf.a
    public int a() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // androidx.datastore.preferences.protobuf.a
    public int b(i1 i1Var) {
        if (!t()) {
            if (a() != Integer.MAX_VALUE) {
                return a();
            }
            int iN = n(i1Var);
            e(iN);
            return iN;
        }
        int iN2 = n(i1Var);
        if (iN2 >= 0) {
            return iN2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iN2);
    }

    public final <MessageType extends GeneratedMessageLite, BuilderType extends b> BuilderType createBuilder() {
        return (BuilderType) dynamicMethod(MethodToInvoke.NEW_BUILDER);
    }

    public Object dynamicMethod(MethodToInvoke methodToInvoke, Object obj) {
        return dynamicMethod(methodToInvoke, obj, null);
    }

    public abstract Object dynamicMethod(MethodToInvoke methodToInvoke, Object obj, Object obj2);

    @Override // androidx.datastore.preferences.protobuf.a
    public void e(int i10) {
        if (i10 >= 0) {
            this.memoizedSerializedSize = (i10 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i10);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return e1.getInstance().schemaFor(this).equals(this, (GeneratedMessageLite) obj);
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.a, androidx.datastore.preferences.protobuf.t0
    public final c1 getParserForType() {
        return (c1) dynamicMethod(MethodToInvoke.GET_PARSER);
    }

    @Override // androidx.datastore.preferences.protobuf.a, androidx.datastore.preferences.protobuf.t0
    public int getSerializedSize() {
        return b(null);
    }

    public Object h() {
        return dynamicMethod(MethodToInvoke.BUILD_MESSAGE_INFO);
    }

    public int hashCode() {
        if (t()) {
            return m();
        }
        if (r()) {
            A(m());
        }
        return q();
    }

    @Override // androidx.datastore.preferences.protobuf.a, androidx.datastore.preferences.protobuf.t0, androidx.datastore.preferences.protobuf.u0
    public final boolean isInitialized() {
        return isInitialized(this, true);
    }

    public void k() {
        this.memoizedHashCode = 0;
    }

    public void l() {
        e(Integer.MAX_VALUE);
    }

    public int m() {
        return e1.getInstance().schemaFor(this).hashCode(this);
    }

    public void makeImmutable() {
        e1.getInstance().schemaFor(this).makeImmutable(this);
        u();
    }

    public void mergeLengthDelimitedField(int i10, ByteString byteString) {
        o();
        this.unknownFields.h(i10, byteString);
    }

    public final void mergeUnknownFields(p1 p1Var) {
        this.unknownFields = p1.j(this.unknownFields, p1Var);
    }

    public void mergeVarintField(int i10, int i11) {
        o();
        this.unknownFields.i(i10, i11);
    }

    public final int n(i1 i1Var) {
        return i1Var == null ? e1.getInstance().schemaFor(this).getSerializedSize(this) : i1Var.getSerializedSize(this);
    }

    public final void o() {
        if (this.unknownFields == p1.getDefaultInstance()) {
            this.unknownFields = p1.k();
        }
    }

    public boolean parseUnknownField(int i10, i iVar) throws IOException {
        if (WireFormat.getTagWireType(i10) == 4) {
            return false;
        }
        o();
        return this.unknownFields.e(i10, iVar);
    }

    public int q() {
        return this.memoizedHashCode;
    }

    public boolean r() {
        return q() == 0;
    }

    public boolean t() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public String toString() {
        return v0.f(this, super.toString());
    }

    public void u() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public GeneratedMessageLite v() {
        return (GeneratedMessageLite) dynamicMethod(MethodToInvoke.NEW_MUTABLE_INSTANCE);
    }

    @Override // androidx.datastore.preferences.protobuf.a, androidx.datastore.preferences.protobuf.t0
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        e1.getInstance().schemaFor(this).writeTo(this, k.forCodedOutput(codedOutputStream));
    }

    public static final <T extends GeneratedMessageLite> boolean isInitialized(T t10, boolean z10) {
        byte bByteValue = ((Byte) t10.dynamicMethod(MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zIsInitialized = e1.getInstance().schemaFor(t10).isInitialized(t10);
        if (z10) {
            t10.dynamicMethod(MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED, zIsInitialized ? t10 : null);
        }
        return zIsInitialized;
    }

    public final <MessageType extends GeneratedMessageLite, BuilderType extends b> BuilderType createBuilder(MessageType messagetype) {
        return (BuilderType) createBuilder().mergeFrom((GeneratedMessageLite) messagetype);
    }

    public Object dynamicMethod(MethodToInvoke methodToInvoke) {
        return dynamicMethod(methodToInvoke, null, null);
    }

    @Override // androidx.datastore.preferences.protobuf.a, androidx.datastore.preferences.protobuf.t0, androidx.datastore.preferences.protobuf.u0
    public final GeneratedMessageLite getDefaultInstanceForType() {
        return (GeneratedMessageLite) dynamicMethod(MethodToInvoke.GET_DEFAULT_INSTANCE);
    }

    @Override // androidx.datastore.preferences.protobuf.a, androidx.datastore.preferences.protobuf.t0
    public final b newBuilderForType() {
        return (b) dynamicMethod(MethodToInvoke.NEW_BUILDER);
    }

    @Override // androidx.datastore.preferences.protobuf.a, androidx.datastore.preferences.protobuf.t0
    public final b toBuilder() {
        return ((b) dynamicMethod(MethodToInvoke.NEW_BUILDER)).mergeFrom(this);
    }

    public static class c extends androidx.datastore.preferences.protobuf.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final GeneratedMessageLite f13297b;

        public c(GeneratedMessageLite generatedMessageLite) {
            this.f13297b = generatedMessageLite;
        }

        @Override // androidx.datastore.preferences.protobuf.b, androidx.datastore.preferences.protobuf.c1
        public GeneratedMessageLite parsePartialFrom(i iVar, o oVar) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.y(this.f13297b, iVar, oVar);
        }

        @Override // androidx.datastore.preferences.protobuf.b, androidx.datastore.preferences.protobuf.c1
        public GeneratedMessageLite parsePartialFrom(byte[] bArr, int i10, int i11, o oVar) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.z(this.f13297b, bArr, i10, i11, oVar);
        }
    }

    public static y.h mutableCopy(y.h hVar) {
        int size = hVar.size();
        return hVar.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    public static <T extends GeneratedMessageLite> T parseFrom(T t10, ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (T) parseFrom(t10, byteBuffer, o.getEmptyRegistry());
    }

    public static <T extends GeneratedMessageLite> T parseDelimitedFrom(T t10, InputStream inputStream, o oVar) throws InvalidProtocolBufferException {
        return (T) j(w(t10, inputStream, oVar));
    }

    public static <T extends GeneratedMessageLite> T parseFrom(T t10, ByteString byteString) throws InvalidProtocolBufferException {
        return (T) j(parseFrom(t10, byteString, o.getEmptyRegistry()));
    }

    public static abstract class d extends GeneratedMessageLite implements e {
        protected t extensions = t.emptySet();

        public class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Iterator f13298a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Map.Entry f13299b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final boolean f13300c;

            public /* synthetic */ a(d dVar, boolean z10, a aVar) {
                this(z10);
            }

            public void writeUntil(int i10, CodedOutputStream codedOutputStream) throws IOException {
                while (true) {
                    Map.Entry entry = this.f13299b;
                    if (entry == null || ((f) entry.getKey()).getNumber() >= i10) {
                        return;
                    }
                    f fVar = (f) this.f13299b.getKey();
                    if (this.f13300c && fVar.getLiteJavaType() == WireFormat.JavaType.MESSAGE && !fVar.isRepeated()) {
                        codedOutputStream.writeMessageSetExtension(fVar.getNumber(), (t0) this.f13299b.getValue());
                    } else {
                        t.writeField(fVar, this.f13299b.getValue(), codedOutputStream);
                    }
                    if (this.f13298a.hasNext()) {
                        this.f13299b = (Map.Entry) this.f13298a.next();
                    } else {
                        this.f13299b = null;
                    }
                }
            }

            public a(boolean z10) {
                Iterator<Map.Entry<t.c, Object>> it = d.this.extensions.iterator();
                this.f13298a = it;
                if (it.hasNext()) {
                    this.f13299b = it.next();
                }
                this.f13300c = z10;
            }
        }

        public final void B(i iVar, g gVar, o oVar, int i10) throws IOException {
            F(iVar, oVar, gVar, WireFormat.a(i10, 2), i10);
        }

        public t C() {
            if (this.extensions.isImmutable()) {
                this.extensions = this.extensions.m3807clone();
            }
            return this.extensions;
        }

        public final void D(ByteString byteString, o oVar, g gVar) throws InvalidProtocolBufferException {
            t0 t0Var = (t0) this.extensions.getField(gVar.f13310d);
            t0.a builder = t0Var != null ? t0Var.toBuilder() : null;
            if (builder == null) {
                builder = gVar.getMessageDefaultInstance().newBuilderForType();
            }
            builder.mergeFrom(byteString, oVar);
            C().setField(gVar.f13310d, gVar.d(builder.build()));
        }

        public final void E(t0 t0Var, i iVar, o oVar) throws IOException {
            int uInt32 = 0;
            ByteString bytes = null;
            g gVarFindLiteExtensionByNumber = null;
            while (true) {
                int tag = iVar.readTag();
                if (tag == 0) {
                    break;
                }
                if (tag == WireFormat.f13330c) {
                    uInt32 = iVar.readUInt32();
                    if (uInt32 != 0) {
                        gVarFindLiteExtensionByNumber = oVar.findLiteExtensionByNumber(t0Var, uInt32);
                    }
                } else if (tag == WireFormat.f13331d) {
                    if (uInt32 == 0 || gVarFindLiteExtensionByNumber == null) {
                        bytes = iVar.readBytes();
                    } else {
                        B(iVar, gVarFindLiteExtensionByNumber, oVar, uInt32);
                        bytes = null;
                    }
                } else if (!iVar.skipField(tag)) {
                    break;
                }
            }
            iVar.checkLastTagWas(WireFormat.f13329b);
            if (bytes == null || uInt32 == 0) {
                return;
            }
            if (gVarFindLiteExtensionByNumber != null) {
                D(bytes, oVar, gVarFindLiteExtensionByNumber);
            } else {
                mergeLengthDelimitedField(uInt32, bytes);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:4:0x0008  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean F(androidx.datastore.preferences.protobuf.i r6, androidx.datastore.preferences.protobuf.o r7, androidx.datastore.preferences.protobuf.GeneratedMessageLite.g r8, int r9, int r10) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 293
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.GeneratedMessageLite.d.F(androidx.datastore.preferences.protobuf.i, androidx.datastore.preferences.protobuf.o, androidx.datastore.preferences.protobuf.GeneratedMessageLite$g, int, int):boolean");
        }

        public final void G(g gVar) {
            if (gVar.getContainingTypeDefaultInstance() != getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        public boolean extensionsAreInitialized() {
            return this.extensions.isInitialized();
        }

        public int extensionsSerializedSize() {
            return this.extensions.getSerializedSize();
        }

        public int extensionsSerializedSizeAsMessageSet() {
            return this.extensions.getMessageSetSerializedSize();
        }

        @Override // androidx.datastore.preferences.protobuf.GeneratedMessageLite, androidx.datastore.preferences.protobuf.a, androidx.datastore.preferences.protobuf.t0, androidx.datastore.preferences.protobuf.u0
        public /* bridge */ /* synthetic */ t0 getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        @Override // androidx.datastore.preferences.protobuf.GeneratedMessageLite.e
        public final <Type> Type getExtension(m mVar) {
            g gVarI = GeneratedMessageLite.i(mVar);
            G(gVarI);
            Object field = this.extensions.getField(gVarI.f13310d);
            return field == null ? (Type) gVarI.f13308b : (Type) gVarI.b(field);
        }

        @Override // androidx.datastore.preferences.protobuf.GeneratedMessageLite.e
        public final <Type> int getExtensionCount(m mVar) {
            g gVarI = GeneratedMessageLite.i(mVar);
            G(gVarI);
            return this.extensions.getRepeatedFieldCount(gVarI.f13310d);
        }

        @Override // androidx.datastore.preferences.protobuf.GeneratedMessageLite.e
        public final <Type> boolean hasExtension(m mVar) {
            g gVarI = GeneratedMessageLite.i(mVar);
            G(gVarI);
            return this.extensions.hasField(gVarI.f13310d);
        }

        public final void mergeExtensionFields(d dVar) {
            if (this.extensions.isImmutable()) {
                this.extensions = this.extensions.m3807clone();
            }
            this.extensions.mergeFrom(dVar.extensions);
        }

        @Override // androidx.datastore.preferences.protobuf.GeneratedMessageLite, androidx.datastore.preferences.protobuf.a, androidx.datastore.preferences.protobuf.t0
        public /* bridge */ /* synthetic */ t0.a newBuilderForType() {
            return super.newBuilderForType();
        }

        public androidx.datastore.preferences.protobuf.GeneratedMessageLite$d.a newExtensionWriter() {
            return new a(this, false, null);
        }

        public androidx.datastore.preferences.protobuf.GeneratedMessageLite$d.a newMessageSetExtensionWriter() {
            return new a(this, true, null);
        }

        public <MessageType extends t0> boolean parseUnknownField(MessageType messagetype, i iVar, o oVar, int i10) throws IOException {
            int tagFieldNumber = WireFormat.getTagFieldNumber(i10);
            return F(iVar, oVar, oVar.findLiteExtensionByNumber(messagetype, tagFieldNumber), i10, tagFieldNumber);
        }

        public <MessageType extends t0> boolean parseUnknownFieldAsMessageSet(MessageType messagetype, i iVar, o oVar, int i10) throws IOException {
            if (i10 != WireFormat.f13328a) {
                return WireFormat.getTagWireType(i10) == 2 ? parseUnknownField(messagetype, iVar, oVar, i10) : iVar.skipField(i10);
            }
            E(messagetype, iVar, oVar);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.GeneratedMessageLite, androidx.datastore.preferences.protobuf.a, androidx.datastore.preferences.protobuf.t0
        public /* bridge */ /* synthetic */ t0.a toBuilder() {
            return super.toBuilder();
        }

        @Override // androidx.datastore.preferences.protobuf.GeneratedMessageLite.e
        public final <Type> Type getExtension(m mVar, int i10) {
            g gVarI = GeneratedMessageLite.i(mVar);
            G(gVarI);
            return (Type) gVarI.c(this.extensions.getRepeatedField(gVarI.f13310d, i10));
        }
    }

    public static y.f mutableCopy(y.f fVar) {
        int size = fVar.size();
        return fVar.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    public static <T extends GeneratedMessageLite> T parseFrom(T t10, ByteString byteString, o oVar) throws InvalidProtocolBufferException {
        return (T) j(x(t10, byteString, oVar));
    }

    public static y.b mutableCopy(y.b bVar) {
        int size = bVar.size();
        return bVar.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    public static <T extends GeneratedMessageLite> T parseFrom(T t10, byte[] bArr) throws InvalidProtocolBufferException {
        return (T) j(z(t10, bArr, 0, bArr.length, o.getEmptyRegistry()));
    }

    public static y.a mutableCopy(y.a aVar) {
        int size = aVar.size();
        return aVar.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    public static <T extends GeneratedMessageLite> T parseFrom(T t10, byte[] bArr, o oVar) throws InvalidProtocolBufferException {
        return (T) j(z(t10, bArr, 0, bArr.length, oVar));
    }

    public static <E> y.i mutableCopy(y.i iVar) {
        int size = iVar.size();
        return iVar.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    public static <T extends GeneratedMessageLite> T parseFrom(T t10, InputStream inputStream) throws InvalidProtocolBufferException {
        return (T) j(y(t10, i.newInstance(inputStream), o.getEmptyRegistry()));
    }

    public static <T extends GeneratedMessageLite> T parseFrom(T t10, InputStream inputStream, o oVar) throws InvalidProtocolBufferException {
        return (T) j(y(t10, i.newInstance(inputStream), oVar));
    }

    public static <T extends GeneratedMessageLite> T parseFrom(T t10, i iVar) throws InvalidProtocolBufferException {
        return (T) parseFrom(t10, iVar, o.getEmptyRegistry());
    }

    public static <T extends GeneratedMessageLite> T parseFrom(T t10, i iVar, o oVar) throws InvalidProtocolBufferException {
        return (T) j(y(t10, iVar, oVar));
    }
}
