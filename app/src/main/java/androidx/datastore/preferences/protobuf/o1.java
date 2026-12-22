package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile int f13490a = 100;

    public abstract void a(Object obj, int i10, int i11);

    public abstract void b(Object obj, int i10, long j10);

    public abstract void c(Object obj, int i10, Object obj2);

    public abstract void d(Object obj, int i10, ByteString byteString);

    public abstract void e(Object obj, int i10, long j10);

    public abstract Object f(Object obj);

    public abstract Object g(Object obj);

    public abstract int h(Object obj);

    public abstract int i(Object obj);

    public abstract void j(Object obj);

    public abstract Object k(Object obj, Object obj2);

    public final void l(Object obj, h1 h1Var, int i10) {
        while (h1Var.getFieldNumber() != Integer.MAX_VALUE && m(obj, h1Var, i10)) {
        }
    }

    public final boolean m(Object obj, h1 h1Var, int i10) throws InvalidProtocolBufferException {
        int tag = h1Var.getTag();
        int tagFieldNumber = WireFormat.getTagFieldNumber(tag);
        int tagWireType = WireFormat.getTagWireType(tag);
        if (tagWireType == 0) {
            e(obj, tagFieldNumber, h1Var.readInt64());
            return true;
        }
        if (tagWireType == 1) {
            b(obj, tagFieldNumber, h1Var.readFixed64());
            return true;
        }
        if (tagWireType == 2) {
            d(obj, tagFieldNumber, h1Var.readBytes());
            return true;
        }
        if (tagWireType != 3) {
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            a(obj, tagFieldNumber, h1Var.readFixed32());
            return true;
        }
        Object objN = n();
        int iA = WireFormat.a(tagFieldNumber, 4);
        int i11 = i10 + 1;
        if (i11 >= f13490a) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        l(objN, h1Var, i11);
        if (iA != h1Var.getTag()) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        c(obj, tagFieldNumber, r(objN));
        return true;
    }

    public abstract Object n();

    public abstract void o(Object obj, Object obj2);

    public abstract void p(Object obj, Object obj2);

    public abstract boolean q(h1 h1Var);

    public abstract Object r(Object obj);

    public abstract void s(Object obj, Writer writer);

    public void setRecursionLimit(int i10) {
        f13490a = i10;
    }

    public abstract void t(Object obj, Writer writer);
}
