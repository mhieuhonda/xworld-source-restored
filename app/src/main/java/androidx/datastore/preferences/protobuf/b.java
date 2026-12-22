package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f13336a = o.getEmptyRegistry();

    public final t0 a(t0 t0Var) throws InvalidProtocolBufferException {
        if (t0Var == null || t0Var.isInitialized()) {
            return t0Var;
        }
        throw b(t0Var).asInvalidProtocolBufferException().setUnfinishedMessage(t0Var);
    }

    public final UninitializedMessageException b(t0 t0Var) {
        return t0Var instanceof a ? ((a) t0Var).d() : new UninitializedMessageException(t0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public abstract /* synthetic */ Object parsePartialFrom(i iVar, o oVar) throws InvalidProtocolBufferException;

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parseDelimitedFrom(InputStream inputStream, o oVar) throws InvalidProtocolBufferException {
        return a(parsePartialDelimitedFrom(inputStream, oVar));
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parsePartialDelimitedFrom(InputStream inputStream, o oVar) throws InvalidProtocolBufferException {
        try {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return null;
            }
            return parsePartialFrom((InputStream) new a.AbstractC0196a.C0197a(inputStream, i.readRawVarint32(i10, inputStream)), oVar);
        } catch (IOException e10) {
            throw new InvalidProtocolBufferException(e10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parseDelimitedFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return parseDelimitedFrom(inputStream, f13336a);
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parsePartialDelimitedFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return parsePartialDelimitedFrom(inputStream, f13336a);
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parsePartialFrom(i iVar) throws InvalidProtocolBufferException {
        return (t0) parsePartialFrom(iVar, f13336a);
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parsePartialFrom(ByteString byteString, o oVar) throws InvalidProtocolBufferException {
        i iVarNewCodedInput = byteString.newCodedInput();
        t0 t0Var = (t0) parsePartialFrom(iVarNewCodedInput, oVar);
        try {
            iVarNewCodedInput.checkLastTagWas(0);
            return t0Var;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(t0Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parseFrom(i iVar, o oVar) throws InvalidProtocolBufferException {
        return a((t0) parsePartialFrom(iVar, oVar));
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parseFrom(i iVar) throws InvalidProtocolBufferException {
        return parseFrom(iVar, f13336a);
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parseFrom(ByteString byteString, o oVar) throws InvalidProtocolBufferException {
        return a(parsePartialFrom(byteString, oVar));
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parsePartialFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return parsePartialFrom(byteString, f13336a);
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return parseFrom(byteString, f13336a);
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parsePartialFrom(byte[] bArr, int i10, int i11, o oVar) throws InvalidProtocolBufferException {
        i iVarNewInstance = i.newInstance(bArr, i10, i11);
        t0 t0Var = (t0) parsePartialFrom(iVarNewInstance, oVar);
        try {
            iVarNewInstance.checkLastTagWas(0);
            return t0Var;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(t0Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parseFrom(ByteBuffer byteBuffer, o oVar) throws InvalidProtocolBufferException {
        i iVarNewInstance = i.newInstance(byteBuffer);
        t0 t0Var = (t0) parsePartialFrom(iVarNewInstance, oVar);
        try {
            iVarNewInstance.checkLastTagWas(0);
            return a(t0Var);
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(t0Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parsePartialFrom(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
        return parsePartialFrom(bArr, i10, i11, f13336a);
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parsePartialFrom(byte[] bArr, o oVar) throws InvalidProtocolBufferException {
        return parsePartialFrom(bArr, 0, bArr.length, oVar);
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return parseFrom(byteBuffer, f13336a);
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parsePartialFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return parsePartialFrom(bArr, 0, bArr.length, f13336a);
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parseFrom(byte[] bArr, int i10, int i11, o oVar) throws InvalidProtocolBufferException {
        return a(parsePartialFrom(bArr, i10, i11, oVar));
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parsePartialFrom(InputStream inputStream, o oVar) throws InvalidProtocolBufferException {
        i iVarNewInstance = i.newInstance(inputStream);
        t0 t0Var = (t0) parsePartialFrom(iVarNewInstance, oVar);
        try {
            iVarNewInstance.checkLastTagWas(0);
            return t0Var;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(t0Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parseFrom(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
        return parseFrom(bArr, i10, i11, f13336a);
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parseFrom(byte[] bArr, o oVar) throws InvalidProtocolBufferException {
        return parseFrom(bArr, 0, bArr.length, oVar);
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return parseFrom(bArr, f13336a);
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parseFrom(InputStream inputStream, o oVar) throws InvalidProtocolBufferException {
        return a(parsePartialFrom(inputStream, oVar));
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parsePartialFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return parsePartialFrom(inputStream, f13336a);
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public t0 parseFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return parseFrom(inputStream, f13336a);
    }
}
