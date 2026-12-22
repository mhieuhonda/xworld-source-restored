package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public interface t0 extends u0 {

    public interface a extends u0, Cloneable {
        t0 build();

        t0 buildPartial();

        a clear();

        a clone();

        @Override // androidx.datastore.preferences.protobuf.u0
        /* synthetic */ t0 getDefaultInstanceForType();

        @Override // androidx.datastore.preferences.protobuf.u0
        /* synthetic */ boolean isInitialized();

        boolean mergeDelimitedFrom(InputStream inputStream) throws IOException;

        boolean mergeDelimitedFrom(InputStream inputStream, o oVar) throws IOException;

        a mergeFrom(ByteString byteString) throws InvalidProtocolBufferException;

        a mergeFrom(ByteString byteString, o oVar) throws InvalidProtocolBufferException;

        a mergeFrom(i iVar) throws IOException;

        a mergeFrom(i iVar, o oVar) throws IOException;

        a mergeFrom(t0 t0Var);

        a mergeFrom(InputStream inputStream) throws IOException;

        a mergeFrom(InputStream inputStream, o oVar) throws IOException;

        a mergeFrom(byte[] bArr) throws InvalidProtocolBufferException;

        a mergeFrom(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException;

        a mergeFrom(byte[] bArr, int i10, int i11, o oVar) throws InvalidProtocolBufferException;

        a mergeFrom(byte[] bArr, o oVar) throws InvalidProtocolBufferException;
    }

    @Override // androidx.datastore.preferences.protobuf.u0
    /* synthetic */ t0 getDefaultInstanceForType();

    c1 getParserForType();

    int getSerializedSize();

    @Override // androidx.datastore.preferences.protobuf.u0
    /* synthetic */ boolean isInitialized();

    a newBuilderForType();

    a toBuilder();

    byte[] toByteArray();

    ByteString toByteString();

    void writeDelimitedTo(OutputStream outputStream) throws IOException;

    void writeTo(CodedOutputStream codedOutputStream) throws IOException;

    void writeTo(OutputStream outputStream) throws IOException;
}
