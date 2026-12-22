package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.protobuf.WireFormat;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.n;

/* JADX INFO: loaded from: classes6.dex */
public abstract class GeneratedMessageLite extends kotlin.reflect.jvm.internal.impl.protobuf.a implements Serializable {

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31750a;

        static {
            int[] iArr = new int[WireFormat.JavaType.values().length];
            f31750a = iArr;
            try {
                iArr[WireFormat.JavaType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31750a[WireFormat.JavaType.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface d extends o {
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        /* synthetic */ n getDefaultInstanceForType();

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        /* synthetic */ boolean isInitialized();
    }

    public static final class e implements g.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h.b f31754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f31755b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WireFormat.FieldType f31756c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f31757d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f31758e;

        public e(h.b bVar, int i10, WireFormat.FieldType fieldType, boolean z10, boolean z11) {
            this.f31754a = bVar;
            this.f31755b = i10;
            this.f31756c = fieldType;
            this.f31757d = z10;
            this.f31758e = z11;
        }

        public h.b getEnumType() {
            return this.f31754a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public WireFormat.JavaType getLiteJavaType() {
            return this.f31756c.getJavaType();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public WireFormat.FieldType getLiteType() {
            return this.f31756c;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public int getNumber() {
            return this.f31755b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public n.a internalMergeFrom(n.a aVar, n nVar) {
            return ((b) aVar).mergeFrom((GeneratedMessageLite) nVar);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public boolean isPacked() {
            return this.f31758e;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public boolean isRepeated() {
            return this.f31757d;
        }

        @Override // java.lang.Comparable
        public int compareTo(e eVar) {
            return this.f31755b - eVar.f31755b;
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n f31759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f31760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final n f31761c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final e f31762d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Class f31763e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Method f31764f;

        public f(n nVar, Object obj, n nVar2, e eVar, Class cls) {
            if (nVar == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (eVar.getLiteType() == WireFormat.FieldType.MESSAGE && nVar2 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f31759a = nVar;
            this.f31760b = obj;
            this.f31761c = nVar2;
            this.f31762d = eVar;
            this.f31763e = cls;
            if (h.a.class.isAssignableFrom(cls)) {
                this.f31764f = GeneratedMessageLite.getMethodOrDie(cls, "valueOf", Integer.TYPE);
            } else {
                this.f31764f = null;
            }
        }

        public Object a(Object obj) {
            if (!this.f31762d.isRepeated()) {
                return b(obj);
            }
            if (this.f31762d.getLiteJavaType() != WireFormat.JavaType.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(b(it.next()));
            }
            return arrayList;
        }

        public Object b(Object obj) {
            return this.f31762d.getLiteJavaType() == WireFormat.JavaType.ENUM ? GeneratedMessageLite.invokeOrDie(this.f31764f, null, (Integer) obj) : obj;
        }

        public Object c(Object obj) {
            return this.f31762d.getLiteJavaType() == WireFormat.JavaType.ENUM ? Integer.valueOf(((h.a) obj).getNumber()) : obj;
        }

        public n getContainingTypeDefaultInstance() {
            return this.f31759a;
        }

        public n getMessageDefaultInstance() {
            return this.f31761c;
        }

        public int getNumber() {
            return this.f31762d.getNumber();
        }
    }

    public GeneratedMessageLite() {
    }

    public static Method getMethodOrDie(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e10) {
            String name = cls.getName();
            String strValueOf = String.valueOf(str);
            StringBuilder sb2 = new StringBuilder(name.length() + 45 + strValueOf.length());
            sb2.append("Generated message class \"");
            sb2.append(name);
            sb2.append("\" missing method \"");
            sb2.append(strValueOf);
            sb2.append("\".");
            throw new RuntimeException(sb2.toString(), e10);
        }
    }

    public static Object invokeOrDie(Method method, Object obj, Object... objArr) {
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

    public static <ContainingType extends n, Type> f newRepeatedGeneratedExtension(ContainingType containingtype, n nVar, h.b bVar, int i10, WireFormat.FieldType fieldType, boolean z10, Class cls) {
        return new f(containingtype, Collections.EMPTY_LIST, nVar, new e(bVar, i10, fieldType, true, z10), cls);
    }

    public static <ContainingType extends n, Type> f newSingularGeneratedExtension(ContainingType containingtype, Type type, n nVar, h.b bVar, int i10, WireFormat.FieldType fieldType, Class cls) {
        return new f(containingtype, type, nVar, new e(bVar, i10, fieldType, false, false), cls);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.a, kotlin.reflect.jvm.internal.impl.protobuf.n, kotlin.reflect.jvm.internal.impl.protobuf.o
    public abstract /* synthetic */ n getDefaultInstanceForType();

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.a, kotlin.reflect.jvm.internal.impl.protobuf.n
    public p getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.a, kotlin.reflect.jvm.internal.impl.protobuf.n
    public abstract /* synthetic */ int getSerializedSize();

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.a, kotlin.reflect.jvm.internal.impl.protobuf.n, kotlin.reflect.jvm.internal.impl.protobuf.o
    public abstract /* synthetic */ boolean isInitialized();

    public void makeExtensionsImmutable() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.a, kotlin.reflect.jvm.internal.impl.protobuf.n
    public abstract /* synthetic */ n.a newBuilderForType();

    public boolean parseUnknownField(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, CodedOutputStream codedOutputStream, kotlin.reflect.jvm.internal.impl.protobuf.f fVar, int i10) throws IOException {
        return eVar.skipField(i10, codedOutputStream);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.a, kotlin.reflect.jvm.internal.impl.protobuf.n
    public abstract /* synthetic */ n.a toBuilder();

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.a, kotlin.reflect.jvm.internal.impl.protobuf.n
    public abstract /* synthetic */ void writeTo(CodedOutputStream codedOutputStream) throws IOException;

    public static abstract class ExtendableMessage<MessageType extends ExtendableMessage<MessageType>> extends GeneratedMessageLite implements d {
        private final g extensions;

        public class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Iterator f31746a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Map.Entry f31747b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final boolean f31748c;

            public /* synthetic */ a(ExtendableMessage extendableMessage, boolean z10, a aVar) {
                this(z10);
            }

            public void writeUntil(int i10, CodedOutputStream codedOutputStream) throws IOException {
                while (true) {
                    Map.Entry entry = this.f31747b;
                    if (entry == null || ((e) entry.getKey()).getNumber() >= i10) {
                        return;
                    }
                    e eVar = (e) this.f31747b.getKey();
                    if (this.f31748c && eVar.getLiteJavaType() == WireFormat.JavaType.MESSAGE && !eVar.isRepeated()) {
                        codedOutputStream.writeMessageSetExtension(eVar.getNumber(), (n) this.f31747b.getValue());
                    } else {
                        g.writeField(eVar, this.f31747b.getValue(), codedOutputStream);
                    }
                    if (this.f31746a.hasNext()) {
                        this.f31747b = (Map.Entry) this.f31746a.next();
                    } else {
                        this.f31747b = null;
                    }
                }
            }

            public a(boolean z10) {
                Iterator<Map.Entry<g.b, Object>> it = ExtendableMessage.this.extensions.iterator();
                this.f31746a = it;
                if (it.hasNext()) {
                    this.f31747b = it.next();
                }
                this.f31748c = z10;
            }
        }

        public ExtendableMessage() {
            this.extensions = g.newFieldSet();
        }

        private void verifyExtensionContainingType(f fVar) {
            if (fVar.getContainingTypeDefaultInstance() != getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        public boolean extensionsAreInitialized() {
            return this.extensions.isInitialized();
        }

        public int extensionsSerializedSize() {
            return this.extensions.getSerializedSize();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.a, kotlin.reflect.jvm.internal.impl.protobuf.n, kotlin.reflect.jvm.internal.impl.protobuf.o
        public abstract /* synthetic */ n getDefaultInstanceForType();

        public final <Type> Type getExtension(f fVar) {
            verifyExtensionContainingType(fVar);
            Object field = this.extensions.getField(fVar.f31762d);
            return field == null ? (Type) fVar.f31760b : (Type) fVar.a(field);
        }

        public final <Type> int getExtensionCount(f fVar) {
            verifyExtensionContainingType(fVar);
            return this.extensions.getRepeatedFieldCount(fVar.f31762d);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.a, kotlin.reflect.jvm.internal.impl.protobuf.n
        public abstract /* synthetic */ int getSerializedSize();

        public final <Type> boolean hasExtension(f fVar) {
            verifyExtensionContainingType(fVar);
            return this.extensions.hasField(fVar.f31762d);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.a, kotlin.reflect.jvm.internal.impl.protobuf.n, kotlin.reflect.jvm.internal.impl.protobuf.o
        public abstract /* synthetic */ boolean isInitialized();

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public void makeExtensionsImmutable() {
            this.extensions.makeImmutable();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.a, kotlin.reflect.jvm.internal.impl.protobuf.n
        public abstract /* synthetic */ n.a newBuilderForType();

        public ExtendableMessage<MessageType>.a newExtensionWriter() {
            return new a(this, false, null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
        public boolean parseUnknownField(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, CodedOutputStream codedOutputStream, kotlin.reflect.jvm.internal.impl.protobuf.f fVar, int i10) throws IOException {
            return GeneratedMessageLite.parseUnknownField(this.extensions, getDefaultInstanceForType(), eVar, codedOutputStream, fVar, i10);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.a, kotlin.reflect.jvm.internal.impl.protobuf.n
        public abstract /* synthetic */ n.a toBuilder();

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.a, kotlin.reflect.jvm.internal.impl.protobuf.n
        public abstract /* synthetic */ void writeTo(CodedOutputStream codedOutputStream) throws IOException;

        public ExtendableMessage(c cVar) {
            this.extensions = cVar.b();
        }

        public final <Type> Type getExtension(f fVar, int i10) {
            verifyExtensionContainingType(fVar);
            return (Type) fVar.b(this.extensions.getRepeatedField(fVar.f31762d, i10));
        }
    }

    public static abstract class b extends a.AbstractC0448a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlin.reflect.jvm.internal.impl.protobuf.d f31751a = kotlin.reflect.jvm.internal.impl.protobuf.d.EMPTY;

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0448a, kotlin.reflect.jvm.internal.impl.protobuf.n.a
        public abstract /* synthetic */ n build();

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0448a, kotlin.reflect.jvm.internal.impl.protobuf.n.a, kotlin.reflect.jvm.internal.impl.protobuf.o
        public abstract GeneratedMessageLite getDefaultInstanceForType();

        public final kotlin.reflect.jvm.internal.impl.protobuf.d getUnknownFields() {
            return this.f31751a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0448a, kotlin.reflect.jvm.internal.impl.protobuf.n.a, kotlin.reflect.jvm.internal.impl.protobuf.o
        public abstract /* synthetic */ boolean isInitialized();

        public abstract b mergeFrom(GeneratedMessageLite generatedMessageLite);

        public final b setUnknownFields(kotlin.reflect.jvm.internal.impl.protobuf.d dVar) {
            this.f31751a = dVar;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0448a
        /* JADX INFO: renamed from: clone */
        public b mo5010clone() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }
    }

    public GeneratedMessageLite(b bVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <MessageType extends kotlin.reflect.jvm.internal.impl.protobuf.n> boolean parseUnknownField(kotlin.reflect.jvm.internal.impl.protobuf.g r5, MessageType r6, kotlin.reflect.jvm.internal.impl.protobuf.e r7, kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream r8, kotlin.reflect.jvm.internal.impl.protobuf.f r9, int r10) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.parseUnknownField(kotlin.reflect.jvm.internal.impl.protobuf.g, kotlin.reflect.jvm.internal.impl.protobuf.n, kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream, kotlin.reflect.jvm.internal.impl.protobuf.f, int):boolean");
    }

    public static abstract class c extends b implements d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public g f31752b = g.emptySet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f31753c;

        public final g b() {
            this.f31752b.makeImmutable();
            this.f31753c = false;
            return this.f31752b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.b, kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0448a, kotlin.reflect.jvm.internal.impl.protobuf.n.a
        public abstract /* synthetic */ n build();

        public final void c() {
            if (this.f31753c) {
                return;
            }
            this.f31752b = this.f31752b.clone();
            this.f31753c = true;
        }

        public boolean extensionsAreInitialized() {
            return this.f31752b.isInitialized();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.b, kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0448a, kotlin.reflect.jvm.internal.impl.protobuf.n.a, kotlin.reflect.jvm.internal.impl.protobuf.o
        public abstract /* synthetic */ boolean isInitialized();

        public final void mergeExtensionFields(ExtendableMessage<Object> extendableMessage) {
            c();
            this.f31752b.mergeFrom(((ExtendableMessage) extendableMessage).extensions);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.b, kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0448a
        /* JADX INFO: renamed from: clone */
        public c mo5010clone() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }
    }
}
