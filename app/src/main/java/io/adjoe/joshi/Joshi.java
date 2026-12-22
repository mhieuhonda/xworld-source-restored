package io.adjoe.joshi;

import com.reown.android.push.notifications.PushMessagingService;
import io.adjoe.joshi.Joshi;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.joshi.internal.Util;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.e0;
import kotlin.collections.l0;
import kotlin.collections.m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.http.message.r;
import org.jetbrains.annotations.NotNull;
import r7.e;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0004\u001b\u001c\u001d\u001eB\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0007\"\u0004\b\u0000\u0010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0014J\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0007\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u0013\u001a\u00020\u0015J$\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0007\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u0013\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0006\u0010\u0018\u001a\u00020\u0003J\"\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0007\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0015R:\u0010\u0005\u001a.\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00070\u0006j\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000e\u001a\f\u0012\b\u0012\u00060\u0010R\u00020\u00000\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lio/adjoe/joshi/Joshi;", "", "builder", "Lio/adjoe/joshi/Joshi$Builder;", "(Lio/adjoe/joshi/Joshi$Builder;)V", "adapterCache", "Ljava/util/LinkedHashMap;", "Lio/adjoe/joshi/JsonAdapter;", "Lkotlin/collections/LinkedHashMap;", "factories", "", "Lio/adjoe/joshi/JsonAdapter$Factory;", "lastOffset", "", "lookupChainThreadLocal", "Ljava/lang/ThreadLocal;", "Lio/adjoe/joshi/Joshi$LookupChain;", "adapter", o5.a.GPS_DIRECTION_TRUE, "type", "Ljava/lang/Class;", "Ljava/lang/reflect/Type;", "fieldName", "", "newBuilder", "nextAdapter", "skipPast", "Builder", "Companion", "Lookup", "LookupChain", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJoshi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Joshi.kt\nio/adjoe/joshi/Joshi\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,258:1\n1#2:259\n*E\n"})
public final class Joshi {

    @NotNull
    public static final List<JsonAdapter.Factory> BUILT_IN_FACTORIES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final LinkedHashMap<Object, JsonAdapter<?>> adapterCache;

    @NotNull
    private final List<JsonAdapter.Factory> factories;
    private final int lastOffset;

    @NotNull
    private final ThreadLocal<LookupChain> lookupChainThreadLocal;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0005J\"\u0010\u000e\u001a\u00020\u0000\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0014J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0001J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0005J\"\u0010\u0016\u001a\u00020\u0000\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0014J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0001J\u0006\u0010\u0017\u001a\u00020\u0018R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lio/adjoe/joshi/Joshi$Builder;", "", "()V", "factories", "", "Lio/adjoe/joshi/JsonAdapter$Factory;", "getFactories$core", "()Ljava/util/List;", "lastOffset", "", "getLastOffset$core", "()I", "setLastOffset$core", "(I)V", "add", "factory", o5.a.GPS_DIRECTION_TRUE, "type", "Ljava/lang/reflect/Type;", "jsonAdapter", "Lio/adjoe/joshi/JsonAdapter;", "adapter", "addLast", e.DEFAULT_BUILD_METHOD, "Lio/adjoe/joshi/Joshi;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {

        @NotNull
        private final List<JsonAdapter.Factory> factories = new ArrayList();
        private int lastOffset;

        @NotNull
        public final <T> Builder add(@NotNull Type type, @NotNull JsonAdapter<T> jsonAdapter) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(jsonAdapter, "jsonAdapter");
            add(Joshi.INSTANCE.newAdapterFactory(type, jsonAdapter));
            return this;
        }

        @NotNull
        public final <T> Builder addLast(@NotNull Type type, @NotNull JsonAdapter<T> jsonAdapter) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(jsonAdapter, "jsonAdapter");
            addLast(Joshi.INSTANCE.newAdapterFactory(type, jsonAdapter));
            return this;
        }

        @NotNull
        public final Joshi build() {
            return new Joshi(this);
        }

        @NotNull
        public final List<JsonAdapter.Factory> getFactories$core() {
            return this.factories;
        }

        /* JADX INFO: renamed from: getLastOffset$core, reason: from getter */
        public final int getLastOffset() {
            return this.lastOffset;
        }

        public final void setLastOffset$core(int i10) {
            this.lastOffset = i10;
        }

        @NotNull
        public final Builder add(@NotNull JsonAdapter.Factory factory) {
            Intrinsics.checkNotNullParameter(factory, "factory");
            List<JsonAdapter.Factory> list = this.factories;
            int i10 = this.lastOffset;
            this.lastOffset = i10 + 1;
            list.add(i10, factory);
            return this;
        }

        @NotNull
        public final Builder addLast(@NotNull JsonAdapter.Factory factory) {
            Intrinsics.checkNotNullParameter(factory, "factory");
            this.factories.add(factory);
            return this;
        }

        @NotNull
        public final Builder add(@NotNull Object adapter) {
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            add((JsonAdapter.Factory) AdapterMethodsFactory.INSTANCE.invoke(adapter));
            return this;
        }

        @NotNull
        public final Builder addLast(@NotNull Object adapter) {
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            addLast((JsonAdapter.Factory) AdapterMethodsFactory.INSTANCE.invoke(adapter));
            return this;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00070\u000bR\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lio/adjoe/joshi/Joshi$Companion;", "", "()V", "BUILT_IN_FACTORIES", "", "Lio/adjoe/joshi/JsonAdapter$Factory;", "newAdapterFactory", o5.a.GPS_DIRECTION_TRUE, "type", "Ljava/lang/reflect/Type;", "jsonAdapter", "Lio/adjoe/joshi/JsonAdapter;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final JsonAdapter newAdapterFactory$lambda$0(Type type, JsonAdapter jsonAdapter, Type targetType, Joshi joshi) {
            Intrinsics.checkNotNullParameter(type, "$type");
            Intrinsics.checkNotNullParameter(jsonAdapter, "$jsonAdapter");
            Intrinsics.checkNotNullParameter(targetType, "targetType");
            Intrinsics.checkNotNullParameter(joshi, "<anonymous parameter 1>");
            if (Util.typesMatch(type, targetType)) {
                return jsonAdapter;
            }
            return null;
        }

        @NotNull
        public final <T> JsonAdapter.Factory newAdapterFactory(@NotNull final Type type, @NotNull final JsonAdapter<T> jsonAdapter) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(jsonAdapter, "jsonAdapter");
            return new JsonAdapter.Factory() { // from class: io.adjoe.joshi.a
                @Override // io.adjoe.joshi.JsonAdapter.Factory
                public final JsonAdapter create(Type type2, Joshi joshi) {
                    return Joshi.Companion.newAdapterFactory$lambda$0(type, jsonAdapter, type2, joshi);
                }
            };
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ0\u0010\u000e\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u000b2\u0018\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00028\u00010\fH\u0082\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010#R*\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lio/adjoe/joshi/Joshi$Lookup;", o5.a.GPS_DIRECTION_TRUE, "Lio/adjoe/joshi/JsonAdapter;", "Ljava/lang/reflect/Type;", "type", "", "fieldName", "", "cacheKey", "<init>", "(Ljava/lang/reflect/Type;Ljava/lang/String;Ljava/lang/Object;)V", "R", "Lkotlin/Function1;", PushMessagingService.KEY_BODY, "withAdapter", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lio/adjoe/joshi/JsonReader;", "reader", "fromJson", "(Lio/adjoe/joshi/JsonReader;)Ljava/lang/Object;", "Lio/adjoe/joshi/JsonWriter;", "writer", "value", "", "toJson", "(Lio/adjoe/joshi/JsonWriter;Ljava/lang/Object;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/reflect/Type;", "getType", "()Ljava/lang/reflect/Type;", "Ljava/lang/String;", "getFieldName", "Ljava/lang/Object;", "getCacheKey", "()Ljava/lang/Object;", "adapter", "Lio/adjoe/joshi/JsonAdapter;", "getAdapter", "()Lio/adjoe/joshi/JsonAdapter;", "setAdapter", "(Lio/adjoe/joshi/JsonAdapter;)V", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nJoshi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Joshi.kt\nio/adjoe/joshi/Joshi$Lookup\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,258:1\n234#1:259\n234#1:261\n1#2:260\n1#2:262\n1#2:263\n*S KotlinDebug\n*F\n+ 1 Joshi.kt\nio/adjoe/joshi/Joshi$Lookup\n*L\n229#1:259\n231#1:261\n229#1:260\n231#1:262\n*E\n"})
    public static final class Lookup<T> extends JsonAdapter<T> {
        private JsonAdapter<T> adapter;

        @NotNull
        private final Object cacheKey;
        private final String fieldName;

        @NotNull
        private final Type type;

        public Lookup(@NotNull Type type, String str, @NotNull Object cacheKey) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
            this.type = type;
            this.fieldName = str;
            this.cacheKey = cacheKey;
        }

        private final <R> R withAdapter(Function1<? super JsonAdapter<T>, ? extends R> body) {
            JsonAdapter<T> jsonAdapter = this.adapter;
            if (jsonAdapter != null) {
                return body.invoke(jsonAdapter);
            }
            throw new IllegalStateException("JsonAdapter isn't ready");
        }

        @Override // io.adjoe.joshi.JsonAdapter
        public T fromJson(@NotNull JsonReader reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            JsonAdapter<T> jsonAdapter = this.adapter;
            if (jsonAdapter != null) {
                return jsonAdapter.fromJson(reader);
            }
            throw new IllegalStateException("JsonAdapter isn't ready");
        }

        public final JsonAdapter<T> getAdapter() {
            return this.adapter;
        }

        @NotNull
        public final Object getCacheKey() {
            return this.cacheKey;
        }

        public final String getFieldName() {
            return this.fieldName;
        }

        @NotNull
        public final Type getType() {
            return this.type;
        }

        public final void setAdapter(JsonAdapter<T> jsonAdapter) {
            this.adapter = jsonAdapter;
        }

        @Override // io.adjoe.joshi.JsonAdapter
        public void toJson(@NotNull JsonWriter writer, T value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            JsonAdapter<T> jsonAdapter = this.adapter;
            if (jsonAdapter == null) {
                throw new IllegalStateException("JsonAdapter isn't ready");
            }
            jsonAdapter.toJson(writer, value);
        }

        @NotNull
        public String toString() {
            String string;
            JsonAdapter<T> jsonAdapter = this.adapter;
            return (jsonAdapter == null || (string = jsonAdapter.toString()) == null) ? super.toString() : string;
        }
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00060\u0015j\u0002`\u00162\n\u0010\u0017\u001a\u00060\u0015j\u0002`\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lio/adjoe/joshi/Joshi$LookupChain;", "", "<init>", "(Lio/adjoe/joshi/Joshi;)V", o5.a.GPS_DIRECTION_TRUE, "Ljava/lang/reflect/Type;", "type", "", "fieldName", "cacheKey", "Lio/adjoe/joshi/JsonAdapter;", "push", "(Ljava/lang/reflect/Type;Ljava/lang/String;Ljava/lang/Object;)Lio/adjoe/joshi/JsonAdapter;", "result", "", "adapterFound", "(Lio/adjoe/joshi/JsonAdapter;)V", "", "success", "pop", "(Z)V", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "e", "exceptionWithLookupStack", "(Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;", "", "Lio/adjoe/joshi/Joshi$Lookup;", "callLookups", "Ljava/util/List;", "Lkotlin/collections/m;", "stack", "Lkotlin/collections/m;", "exceptionAnnotated", "Z", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class LookupChain {
        private boolean exceptionAnnotated;

        @NotNull
        private final List<Lookup<?>> callLookups = new ArrayList();

        @NotNull
        private final m<Lookup<?>> stack = new m<>();

        public LookupChain() {
        }

        public final <T> void adapterFound(@NotNull JsonAdapter<T> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            Lookup<?> lookupLast = this.stack.last();
            Intrinsics.checkNotNull(lookupLast, "null cannot be cast to non-null type io.adjoe.joshi.Joshi.Lookup<T of io.adjoe.joshi.Joshi.LookupChain.adapterFound>");
            lookupLast.setAdapter(result);
        }

        @NotNull
        public final IllegalArgumentException exceptionWithLookupStack(@NotNull IllegalArgumentException e10) {
            Intrinsics.checkNotNullParameter(e10, "e");
            if (!this.exceptionAnnotated) {
                this.exceptionAnnotated = true;
                if (this.stack.size() != 1 || this.stack.first().getFieldName() != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(e10.getMessage());
                    for (Lookup lookup : l0.asReversedMutable(this.stack)) {
                        sb2.append("\nfor ");
                        sb2.append(lookup.getType());
                        if (lookup.getFieldName() != null) {
                            sb2.append(r.SP);
                            sb2.append(lookup.getFieldName());
                        }
                    }
                    String string = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return new IllegalArgumentException(string, e10);
                }
            }
            return e10;
        }

        public final void pop(boolean success) {
            this.stack.removeLast();
            if (this.stack.isEmpty()) {
                Joshi.this.lookupChainThreadLocal.remove();
                if (success) {
                    LinkedHashMap linkedHashMap = Joshi.this.adapterCache;
                    Joshi joshi = Joshi.this;
                    synchronized (linkedHashMap) {
                        try {
                            int size = this.callLookups.size();
                            for (int i10 = 0; i10 < size; i10++) {
                                Lookup<?> lookup = this.callLookups.get(i10);
                                JsonAdapter<?> jsonAdapter = (JsonAdapter) joshi.adapterCache.put(lookup.getCacheKey(), lookup.getAdapter());
                                if (jsonAdapter != null) {
                                    Intrinsics.checkNotNull(lookup, "null cannot be cast to non-null type io.adjoe.joshi.Joshi.Lookup<kotlin.Any>");
                                    lookup.setAdapter(jsonAdapter);
                                    joshi.adapterCache.put(lookup.getCacheKey(), jsonAdapter);
                                }
                            }
                            Unit unit = Unit.INSTANCE;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
        }

        public final <T> JsonAdapter<T> push(@NotNull Type type, String fieldName, @NotNull Object cacheKey) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
            int size = this.callLookups.size();
            for (int i10 = 0; i10 < size; i10++) {
                Lookup<?> lookup = this.callLookups.get(i10);
                if (Intrinsics.areEqual(lookup.getCacheKey(), cacheKey)) {
                    Intrinsics.checkNotNull(lookup, "null cannot be cast to non-null type io.adjoe.joshi.Joshi.Lookup<T of io.adjoe.joshi.Joshi.LookupChain.push>");
                    this.stack.add(lookup);
                    return lookup.getAdapter() != null ? (JsonAdapter<T>) lookup.getAdapter() : lookup;
                }
            }
            Lookup<?> lookup2 = new Lookup<>(type, fieldName, cacheKey);
            this.callLookups.add(lookup2);
            this.stack.add(lookup2);
            return null;
        }
    }

    static {
        List listCreateListBuilder = e0.createListBuilder(6);
        listCreateListBuilder.add(StandardJsonAdapters.INSTANCE);
        listCreateListBuilder.add(CollectionJsonAdapter.INSTANCE);
        listCreateListBuilder.add(MapJsonAdapter.INSTANCE);
        listCreateListBuilder.add(ArrayJsonAdapter.INSTANCE);
        listCreateListBuilder.add(JsonAdapter.INSTANCE);
        BUILT_IN_FACTORIES = e0.build(listCreateListBuilder);
    }

    public Joshi(@NotNull Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        List listCreateListBuilder = e0.createListBuilder();
        listCreateListBuilder.addAll(builder.getFactories$core());
        listCreateListBuilder.addAll(BUILT_IN_FACTORIES);
        this.factories = e0.build(listCreateListBuilder);
        this.lastOffset = builder.getLastOffset();
        this.lookupChainThreadLocal = new ThreadLocal<>();
        this.adapterCache = new LinkedHashMap<>(16, 0.75f, true);
    }

    @NotNull
    public final <T> JsonAdapter<T> adapter(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return adapter(type, null);
    }

    @NotNull
    public final Builder newBuilder() {
        Builder builder = new Builder();
        int i10 = this.lastOffset;
        for (int i11 = 0; i11 < i10; i11++) {
            builder.add(this.factories.get(i11));
        }
        int size = this.factories.size() - BUILT_IN_FACTORIES.size();
        for (int i12 = this.lastOffset; i12 < size; i12++) {
            builder.addLast(this.factories.get(i12));
        }
        return builder;
    }

    @NotNull
    public final <T> JsonAdapter<T> nextAdapter(@NotNull JsonAdapter.Factory skipPast, @NotNull Type type) {
        Intrinsics.checkNotNullParameter(skipPast, "skipPast");
        Intrinsics.checkNotNullParameter(type, "type");
        Type typeRemoveSubtypeWildcard = Util.removeSubtypeWildcard(Util.canonicalize(type));
        int iIndexOf = this.factories.indexOf(skipPast);
        if (iIndexOf == -1) {
            throw new IllegalArgumentException(("Unable to skip past unknown factory " + skipPast).toString());
        }
        int size = this.factories.size();
        for (int i10 = iIndexOf + 1; i10 < size; i10++) {
            JsonAdapter<T> jsonAdapter = (JsonAdapter<T>) this.factories.get(i10).create(typeRemoveSubtypeWildcard, this);
            if (jsonAdapter != null) {
                return jsonAdapter;
            }
        }
        throw new IllegalArgumentException("No next JsonAdapter for " + typeRemoveSubtypeWildcard);
    }

    @NotNull
    public final <T> JsonAdapter<T> adapter(@NotNull Class<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return adapter(type, null);
    }

    @NotNull
    public final <T> JsonAdapter<T> adapter(@NotNull Type type, String fieldName) {
        Intrinsics.checkNotNullParameter(type, "type");
        Type typeRemoveSubtypeWildcard = Util.removeSubtypeWildcard(Util.canonicalize(type));
        synchronized (this.adapterCache) {
            JsonAdapter<T> jsonAdapter = (JsonAdapter) this.adapterCache.get(typeRemoveSubtypeWildcard);
            if (jsonAdapter != null) {
                return jsonAdapter;
            }
            Unit unit = Unit.INSTANCE;
            LookupChain lookupChain = this.lookupChainThreadLocal.get();
            if (lookupChain == null) {
                lookupChain = new LookupChain();
                this.lookupChainThreadLocal.set(lookupChain);
            }
            JsonAdapter<T> jsonAdapterPush = lookupChain.push(typeRemoveSubtypeWildcard, fieldName, typeRemoveSubtypeWildcard);
            try {
                if (jsonAdapterPush != null) {
                    return jsonAdapterPush;
                }
                try {
                    int size = this.factories.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        JsonAdapter<T> jsonAdapter2 = (JsonAdapter<T>) this.factories.get(i10).create(typeRemoveSubtypeWildcard, this);
                        if (jsonAdapter2 != null) {
                            lookupChain.adapterFound(jsonAdapter2);
                            lookupChain.pop(true);
                            return jsonAdapter2;
                        }
                    }
                    throw new IllegalArgumentException("No JsonAdapter for " + typeRemoveSubtypeWildcard);
                } catch (IllegalArgumentException e10) {
                    throw lookupChain.exceptionWithLookupStack(e10);
                }
            } finally {
                lookupChain.pop(false);
            }
        }
    }
}
