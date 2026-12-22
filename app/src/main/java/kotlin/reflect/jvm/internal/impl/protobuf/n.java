package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface n extends o {

    public interface a extends Cloneable, o {
        n build();

        /* synthetic */ n getDefaultInstanceForType();

        /* synthetic */ boolean isInitialized();

        a mergeFrom(e eVar, f fVar) throws IOException;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* synthetic */ n getDefaultInstanceForType();

    p getParserForType();

    int getSerializedSize();

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* synthetic */ boolean isInitialized();

    a newBuilderForType();

    a toBuilder();

    void writeTo(CodedOutputStream codedOutputStream) throws IOException;
}
