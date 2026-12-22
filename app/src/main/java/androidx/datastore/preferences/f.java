package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.c1;
import androidx.datastore.preferences.protobuf.i;
import androidx.datastore.preferences.protobuf.o;
import androidx.datastore.preferences.protobuf.y;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends GeneratedMessageLite implements g {
    private static final f DEFAULT_INSTANCE;
    private static volatile c1 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private y.i strings_ = GeneratedMessageLite.emptyProtobufList();

    public static final class a extends GeneratedMessageLite.b implements g {
        public /* synthetic */ a(c cVar) {
            this();
        }

        public a addAllStrings(Iterable<String> iterable) {
            copyOnWrite();
            ((f) this.instance).H(iterable);
            return this;
        }

        public a addStrings(String str) {
            copyOnWrite();
            ((f) this.instance).I(str);
            return this;
        }

        public a addStringsBytes(ByteString byteString) {
            copyOnWrite();
            ((f) this.instance).J(byteString);
            return this;
        }

        public a clearStrings() {
            copyOnWrite();
            ((f) this.instance).K();
            return this;
        }

        @Override // androidx.datastore.preferences.g
        public String getStrings(int i10) {
            return ((f) this.instance).getStrings(i10);
        }

        @Override // androidx.datastore.preferences.g
        public ByteString getStringsBytes(int i10) {
            return ((f) this.instance).getStringsBytes(i10);
        }

        @Override // androidx.datastore.preferences.g
        public int getStringsCount() {
            return ((f) this.instance).getStringsCount();
        }

        @Override // androidx.datastore.preferences.g
        public List<String> getStringsList() {
            return DesugarCollections.unmodifiableList(((f) this.instance).getStringsList());
        }

        public a setStrings(int i10, String str) {
            copyOnWrite();
            ((f) this.instance).M(i10, str);
            return this;
        }

        public a() {
            super(f.DEFAULT_INSTANCE);
        }
    }

    static {
        f fVar = new f();
        DEFAULT_INSTANCE = fVar;
        GeneratedMessageLite.registerDefaultInstance(f.class, fVar);
    }

    public static f getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static f parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (f) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static f parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (f) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static c1 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public final void H(Iterable iterable) {
        L();
        androidx.datastore.preferences.protobuf.a.addAll(iterable, this.strings_);
    }

    public final void I(String str) {
        str.getClass();
        L();
        this.strings_.add(str);
    }

    public final void J(ByteString byteString) {
        L();
        this.strings_.add(byteString.toStringUtf8());
    }

    public final void K() {
        this.strings_ = GeneratedMessageLite.emptyProtobufList();
    }

    public final void L() {
        y.i iVar = this.strings_;
        if (iVar.isModifiable()) {
            return;
        }
        this.strings_ = GeneratedMessageLite.mutableCopy(iVar);
    }

    public final void M(int i10, String str) {
        str.getClass();
        L();
        this.strings_.set(i10, str);
    }

    @Override // androidx.datastore.preferences.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        c1 cVar;
        c cVar2 = null;
        switch (c.f13226a[methodToInvoke.ordinal()]) {
            case 1:
                return new f();
            case 2:
                return new a(cVar2);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                c1 c1Var = PARSER;
                if (c1Var != null) {
                    return c1Var;
                }
                synchronized (f.class) {
                    try {
                        cVar = PARSER;
                        if (cVar == null) {
                            cVar = new GeneratedMessageLite.c(DEFAULT_INSTANCE);
                            PARSER = cVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return cVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // androidx.datastore.preferences.g
    public String getStrings(int i10) {
        return (String) this.strings_.get(i10);
    }

    @Override // androidx.datastore.preferences.g
    public ByteString getStringsBytes(int i10) {
        return ByteString.copyFromUtf8((String) this.strings_.get(i10));
    }

    @Override // androidx.datastore.preferences.g
    public int getStringsCount() {
        return this.strings_.size();
    }

    @Override // androidx.datastore.preferences.g
    public List<String> getStringsList() {
        return this.strings_;
    }

    public static a newBuilder(f fVar) {
        return (a) DEFAULT_INSTANCE.createBuilder(fVar);
    }

    public static f parseDelimitedFrom(InputStream inputStream, o oVar) throws IOException {
        return (f) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, oVar);
    }

    public static f parseFrom(ByteBuffer byteBuffer, o oVar) throws InvalidProtocolBufferException {
        return (f) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, oVar);
    }

    public static f parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (f) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static f parseFrom(ByteString byteString, o oVar) throws InvalidProtocolBufferException {
        return (f) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, oVar);
    }

    public static f parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (f) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static f parseFrom(byte[] bArr, o oVar) throws InvalidProtocolBufferException {
        return (f) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, oVar);
    }

    public static f parseFrom(InputStream inputStream) throws IOException {
        return (f) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static f parseFrom(InputStream inputStream, o oVar) throws IOException {
        return (f) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, oVar);
    }

    public static f parseFrom(i iVar) throws IOException {
        return (f) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, iVar);
    }

    public static f parseFrom(i iVar, o oVar) throws IOException {
        return (f) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, iVar, oVar);
    }
}
