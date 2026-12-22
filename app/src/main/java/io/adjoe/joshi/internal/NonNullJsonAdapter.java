package io.adjoe.joshi.internal;

import io.adjoe.joshi.JsonAdapter;
import io.adjoe.joshi.JsonDataException;
import io.adjoe.joshi.JsonReader;
import io.adjoe.joshi.JsonWriter;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o5.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0002\u0010\u0004J\u0015\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\bJ\u001f\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lio/adjoe/joshi/internal/NonNullJsonAdapter;", a.GPS_DIRECTION_TRUE, "Lio/adjoe/joshi/JsonAdapter;", "delegate", "(Lio/adjoe/joshi/JsonAdapter;)V", "fromJson", "reader", "Lio/adjoe/joshi/JsonReader;", "(Lio/adjoe/joshi/JsonReader;)Ljava/lang/Object;", "toJson", "", "writer", "Lio/adjoe/joshi/JsonWriter;", "value", "(Lio/adjoe/joshi/JsonWriter;Ljava/lang/Object;)V", "toString", "", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNonNullJsonAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NonNullJsonAdapter.kt\nio/adjoe/joshi/internal/NonNullJsonAdapter\n+ 2 Util.kt\nio/adjoe/joshi/internal/Util\n*L\n1#1,44:1\n484#2:45\n477#2,9:46\n*S KotlinDebug\n*F\n+ 1 NonNullJsonAdapter.kt\nio/adjoe/joshi/internal/NonNullJsonAdapter\n*L\n30#1:45\n30#1:46,9\n*E\n"})
public final class NonNullJsonAdapter<T> extends JsonAdapter<T> {

    @NotNull
    private final JsonAdapter<T> delegate;

    public NonNullJsonAdapter(@NotNull JsonAdapter<T> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public T fromJson(@NotNull JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        if (reader.peek() != JsonReader.Token.NULL) {
            return this.delegate.fromJson(reader);
        }
        throw new JsonDataException("Unexpected null at " + reader.getPath());
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, T value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value != null) {
            this.delegate.toJson(writer, value);
            return;
        }
        throw new JsonDataException("Unexpected null at " + writer.getPath());
    }

    @NotNull
    public String toString() {
        return this.delegate + ".nonNull()";
    }
}
