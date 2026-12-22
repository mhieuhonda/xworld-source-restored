package io.adjoe.joshi;

import io.adjoe.joshi.JsonReader;
import io.adjoe.joshi.internal.NonNullJsonAdapter;
import io.adjoe.joshi.internal.NullSafeJsonAdapter;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.web3j.abi.datatypes.v;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\"B\u0005¢\u0006\u0002\u0010\u0003J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\u0017\u0010\b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\nH&¢\u0006\u0002\u0010\u000bJ\u0015\u0010\b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0017\u0010\b\u001a\u0004\u0018\u00018\u00002\b\b\u0001\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u0017\u0010\u0011\u001a\u0004\u0018\u00018\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0014\u001a\u00020\u000fJ\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\u0015\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u001aJ\u001f\u0010\u0019\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0012\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u001eJ\u001d\u0010\u0019\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001f2\b\u0010\u0012\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010 J\u0017\u0010!\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006¨\u0006#"}, d2 = {"Lio/adjoe/joshi/JsonAdapter;", o5.a.GPS_DIRECTION_TRUE, "", "()V", "isLenient", "", "()Z", "failOnUnknown", "fromJson", "reader", "Lio/adjoe/joshi/JsonReader;", "(Lio/adjoe/joshi/JsonReader;)Ljava/lang/Object;", "Ljava/io/Reader;", "(Ljava/io/Reader;)Ljava/lang/Object;", v.TYPE_NAME, "", "(Ljava/lang/String;)Ljava/lang/Object;", "fromJsonValue", "value", "(Ljava/lang/Object;)Ljava/lang/Object;", "indent", "lenient", "nonNull", "nullSafe", "serializeNulls", "toJson", "(Ljava/lang/Object;)Ljava/lang/String;", "", "writer", "Lio/adjoe/joshi/JsonWriter;", "(Lio/adjoe/joshi/JsonWriter;Ljava/lang/Object;)V", "Ljava/io/Writer;", "(Ljava/io/Writer;Ljava/lang/Object;)V", "toJsonValue", "Factory", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class JsonAdapter<T> {

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lio/adjoe/joshi/JsonAdapter$Factory;", "", "create", "Lio/adjoe/joshi/JsonAdapter;", "type", "Ljava/lang/reflect/Type;", "joshi", "Lio/adjoe/joshi/Joshi;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface Factory {
        JsonAdapter<?> create(@NotNull Type type, @NotNull Joshi joshi);
    }

    @NotNull
    public final JsonAdapter<T> failOnUnknown() {
        return new JsonAdapter<T>(this) { // from class: io.adjoe.joshi.JsonAdapter.failOnUnknown.1
            final /* synthetic */ JsonAdapter<T> $delegate;

            {
                this.$delegate = this;
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public T fromJson(@NotNull JsonReader reader) {
                Intrinsics.checkNotNullParameter(reader, "reader");
                boolean zFailOnUnknown = reader.getFailOnUnknown();
                reader.setFailOnUnknown(true);
                try {
                    return this.$delegate.fromJson(reader);
                } finally {
                    reader.setFailOnUnknown(zFailOnUnknown);
                }
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public boolean isLenient() {
                return this.$delegate.isLenient();
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public void toJson(@NotNull JsonWriter writer, T value) throws IOException {
                Intrinsics.checkNotNullParameter(writer, "writer");
                this.$delegate.toJson(writer, value);
            }

            @NotNull
            public String toString() {
                return this.$delegate + ".failOnUnknown()";
            }
        };
    }

    public abstract T fromJson(@NotNull JsonReader reader) throws IOException;

    public final T fromJson(@NotNull Reader reader) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        return fromJson(JsonReader.INSTANCE.of(reader));
    }

    public final T fromJsonValue(Object value) {
        try {
            return fromJson(new JsonValueReader(value));
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    @NotNull
    public final JsonAdapter<T> indent(@NotNull final String indent) {
        Intrinsics.checkNotNullParameter(indent, "indent");
        return new JsonAdapter<T>(this) { // from class: io.adjoe.joshi.JsonAdapter.indent.1
            final /* synthetic */ JsonAdapter<T> $delegate;

            {
                this.$delegate = this;
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public T fromJson(@NotNull JsonReader reader) {
                Intrinsics.checkNotNullParameter(reader, "reader");
                return this.$delegate.fromJson(reader);
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public boolean isLenient() {
                return this.$delegate.isLenient();
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public void toJson(@NotNull JsonWriter writer, T value) {
                Intrinsics.checkNotNullParameter(writer, "writer");
                String indent2 = writer.getIndent();
                writer.setIndent(indent);
                try {
                    this.$delegate.toJson(writer, value);
                } finally {
                    writer.setIndent(indent2);
                }
            }

            @NotNull
            public String toString() {
                return this.$delegate + ".indent(\"" + indent + "\")";
            }
        };
    }

    public boolean isLenient() {
        return false;
    }

    @NotNull
    public final JsonAdapter<T> lenient() {
        return new JsonAdapter<T>(this) { // from class: io.adjoe.joshi.JsonAdapter.lenient.1
            final /* synthetic */ JsonAdapter<T> $delegate;

            {
                this.$delegate = this;
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public T fromJson(@NotNull JsonReader reader) {
                Intrinsics.checkNotNullParameter(reader, "reader");
                boolean zIsLenient = reader.getLenient();
                reader.setLenient(true);
                try {
                    return this.$delegate.fromJson(reader);
                } finally {
                    reader.setLenient(zIsLenient);
                }
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public boolean isLenient() {
                return true;
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public void toJson(@NotNull JsonWriter writer, T value) {
                Intrinsics.checkNotNullParameter(writer, "writer");
                boolean zIsLenient = writer.getIsLenient();
                writer.setLenient(true);
                try {
                    this.$delegate.toJson(writer, value);
                } finally {
                    writer.setLenient(zIsLenient);
                }
            }

            @NotNull
            public String toString() {
                return this.$delegate + ".lenient()";
            }
        };
    }

    @NotNull
    public final JsonAdapter<T> nonNull() {
        return this instanceof NonNullJsonAdapter ? this : new NonNullJsonAdapter(this);
    }

    @NotNull
    public final JsonAdapter<T> nullSafe() {
        return this instanceof NullSafeJsonAdapter ? this : new NullSafeJsonAdapter(this);
    }

    @NotNull
    public final JsonAdapter<T> serializeNulls() {
        return new JsonAdapter<T>(this) { // from class: io.adjoe.joshi.JsonAdapter.serializeNulls.1
            final /* synthetic */ JsonAdapter<T> $delegate;

            {
                this.$delegate = this;
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public T fromJson(@NotNull JsonReader reader) {
                Intrinsics.checkNotNullParameter(reader, "reader");
                return this.$delegate.fromJson(reader);
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public boolean isLenient() {
                return this.$delegate.isLenient();
            }

            @Override // io.adjoe.joshi.JsonAdapter
            public void toJson(@NotNull JsonWriter writer, T value) {
                Intrinsics.checkNotNullParameter(writer, "writer");
                boolean serializeNulls = writer.getSerializeNulls();
                writer.setSerializeNulls(true);
                try {
                    this.$delegate.toJson(writer, value);
                } finally {
                    writer.setSerializeNulls(serializeNulls);
                }
            }

            @NotNull
            public String toString() {
                return this.$delegate + ".serializeNulls()";
            }
        };
    }

    public abstract void toJson(@NotNull JsonWriter writer, T value) throws IOException;

    public final void toJson(@NotNull Writer writer, T value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        toJson(JsonWriter.INSTANCE.of(writer), value);
    }

    public final Object toJsonValue(T value) {
        JsonValueWriter jsonValueWriter = new JsonValueWriter();
        try {
            toJson(jsonValueWriter, value);
            return jsonValueWriter.root();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public final T fromJson(@NotNull String string) throws IOException {
        Intrinsics.checkNotNullParameter(string, "string");
        JsonReader jsonReaderOf = JsonReader.INSTANCE.of(new StringReader(string));
        T tFromJson = fromJson(jsonReaderOf);
        if (isLenient() || jsonReaderOf.peek() == JsonReader.Token.END_DOCUMENT) {
            return tFromJson;
        }
        throw new JsonDataException("JSON document was not fully consumed.");
    }

    @NotNull
    public final String toJson(T value) {
        StringWriter stringWriter = new StringWriter();
        try {
            toJson(stringWriter, value);
            String string = stringWriter.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }
}
