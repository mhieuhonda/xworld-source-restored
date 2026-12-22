package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.InputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.a;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f31770a = f.getEmptyRegistry();

    public final n a(n nVar) throws InvalidProtocolBufferException {
        if (nVar == null || nVar.isInitialized()) {
            return nVar;
        }
        throw b(nVar).asInvalidProtocolBufferException().setUnfinishedMessage(nVar);
    }

    public final UninitializedMessageException b(n nVar) {
        return nVar instanceof a ? ((a) nVar).newUninitializedMessageException() : new UninitializedMessageException(nVar);
    }

    public n parsePartialDelimitedFrom(InputStream inputStream, f fVar) throws InvalidProtocolBufferException {
        try {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return null;
            }
            return parsePartialFrom(new a.AbstractC0448a.C0449a(inputStream, e.readRawVarint32(i10, inputStream)), fVar);
        } catch (IOException e10) {
            throw new InvalidProtocolBufferException(e10.getMessage());
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public abstract /* synthetic */ Object parsePartialFrom(e eVar, f fVar) throws InvalidProtocolBufferException;

    public n parsePartialFrom(d dVar, f fVar) throws InvalidProtocolBufferException {
        e eVarNewCodedInput = dVar.newCodedInput();
        n nVar = (n) parsePartialFrom(eVarNewCodedInput, fVar);
        try {
            eVarNewCodedInput.checkLastTagWas(0);
            return nVar;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(nVar);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public n parseDelimitedFrom(InputStream inputStream, f fVar) throws InvalidProtocolBufferException {
        return a(parsePartialDelimitedFrom(inputStream, fVar));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public n parseFrom(d dVar, f fVar) throws InvalidProtocolBufferException {
        return a(parsePartialFrom(dVar, fVar));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public n parseFrom(InputStream inputStream, f fVar) throws InvalidProtocolBufferException {
        return a(parsePartialFrom(inputStream, fVar));
    }

    public n parsePartialFrom(InputStream inputStream, f fVar) throws InvalidProtocolBufferException {
        e eVarNewInstance = e.newInstance(inputStream);
        n nVar = (n) parsePartialFrom(eVarNewInstance, fVar);
        try {
            eVarNewInstance.checkLastTagWas(0);
            return nVar;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.setUnfinishedMessage(nVar);
        }
    }
}
