package io.adjoe.johttp;

import com.reown.android.push.notifications.PushMessagingService;
import io.adjoe.johttp.Request;
import io.adjoe.utils.Time;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.c1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u001c2\u00020\u0001:\r\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&B\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\nR\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\u0082\u0001\u0003'()¨\u0006*"}, d2 = {"Lio/adjoe/johttp/Request;", "", "()V", "charset", "Ljava/nio/charset/Charset;", "getCharset", "()Ljava/nio/charset/Charset;", "connectTimeout", "Lio/adjoe/utils/Time;", "getConnectTimeout", "()Lio/adjoe/utils/Time;", "headers", "", "", "getHeaders", "()Ljava/util/Map;", "method", "Lio/adjoe/johttp/Request$Method;", "getMethod", "()Lio/adjoe/johttp/Request$Method;", "readTimeout", "getReadTimeout", "url", "Lio/adjoe/johttp/Url;", "getUrl", "()Lio/adjoe/johttp/Url;", "Body", "BodyBuilder", "Companion", "Delete", "DeleteBuilder", "Get", "GetBuilder", "Method", "Post", "PostBuilder", "Put", "PutBuilder", "WithBody", "Lio/adjoe/johttp/Request$Delete;", "Lio/adjoe/johttp/Request$Get;", "Lio/adjoe/johttp/Request$WithBody;", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class Request {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lio/adjoe/johttp/Request$Body;", "", "Bytes", "Empty", "Json", "Lio/adjoe/johttp/Request$Body$Bytes;", "Lio/adjoe/johttp/Request$Body$Empty;", "Lio/adjoe/johttp/Request$Body$Json;", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface Body {

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lio/adjoe/johttp/Request$Body$Bytes;", "Lio/adjoe/johttp/Request$Body;", "bytes", "", "contentType", "", "([BLjava/lang/String;)V", "getBytes", "()[B", "getContentType", "()Ljava/lang/String;", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Bytes implements Body {
            private final byte[] bytes;
            private final String contentType;

            public Bytes(byte[] bytes, String str) {
                Intrinsics.checkNotNullParameter(bytes, "bytes");
                this.bytes = bytes;
                this.contentType = str;
            }

            public final byte[] getBytes() {
                return this.bytes;
            }

            public final String getContentType() {
                return this.contentType;
            }

            public /* synthetic */ Bytes(byte[] bArr, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(bArr, (i10 & 2) != 0 ? null : str);
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lio/adjoe/johttp/Request$Body$Empty;", "Lio/adjoe/johttp/Request$Body;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class Empty implements Body {
            public static final Empty INSTANCE = new Empty();

            private Empty() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Empty);
            }

            public int hashCode() {
                return -200780696;
            }

            public String toString() {
                return "Empty";
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u001b\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\r\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006HÆ\u0003J.\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lio/adjoe/johttp/Request$Body$Json;", "B", "", "Lio/adjoe/johttp/Request$Body;", "value", "type", "Ljava/lang/Class;", "(Ljava/lang/Object;Ljava/lang/Class;)V", "getType", "()Ljava/lang/Class;", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/Class;)Lio/adjoe/johttp/Request$Body$Json;", "equals", "", "other", "hashCode", "", "toString", "", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class Json<B> implements Body {
            private final Class<B> type;
            private final B value;

            public Json(B value, Class<B> type) {
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(type, "type");
                this.value = value;
                this.type = type;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Json copy$default(Json json, Object obj, Class cls, int i10, Object obj2) {
                if ((i10 & 1) != 0) {
                    obj = json.value;
                }
                if ((i10 & 2) != 0) {
                    cls = json.type;
                }
                return json.copy(obj, cls);
            }

            public final B component1() {
                return this.value;
            }

            public final Class<B> component2() {
                return this.type;
            }

            public final Json<B> copy(B value, Class<B> type) {
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(type, "type");
                return new Json<>(value, type);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Json)) {
                    return false;
                }
                Json json = (Json) other;
                return Intrinsics.areEqual(this.value, json.value) && Intrinsics.areEqual(this.type, json.type);
            }

            public final Class<B> getType() {
                return this.type;
            }

            public final B getValue() {
                return this.value;
            }

            public int hashCode() {
                return this.type.hashCode() + (this.value.hashCode() * 31);
            }

            public String toString() {
                return "Json(value=" + this.value + ", type=" + this.type + ')';
            }
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\r\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0006J\u001a\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nJ\u0006\u0010\u000b\u001a\u00020\u0000J\"\u0010\f\u001a\u00020\u0000\"\n\b\u0000\u0010\r\u0018\u0001*\u00020\u00012\u0006\u0010\u000e\u001a\u0002H\rH\u0086\b¢\u0006\u0002\u0010\u000fJ+\u0010\f\u001a\u00020\u0000\"\b\b\u0000\u0010\r*\u00020\u00012\u0006\u0010\u000e\u001a\u0002H\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\r0\u0011¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lio/adjoe/johttp/Request$BodyBuilder;", "", "()V", PushMessagingService.KEY_BODY, "Lio/adjoe/johttp/Request$Body;", r7.e.DEFAULT_BUILD_METHOD, "build$johttp_productionRelease", "bytes", "", "contentType", "", "empty", "json", "B", "value", "(Ljava/lang/Object;)Lio/adjoe/johttp/Request$BodyBuilder;", "type", "Ljava/lang/Class;", "(Ljava/lang/Object;Ljava/lang/Class;)Lio/adjoe/johttp/Request$BodyBuilder;", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class BodyBuilder {
        private Body body = Body.Empty.INSTANCE;

        public static /* synthetic */ BodyBuilder bytes$default(BodyBuilder bodyBuilder, byte[] bArr, String str, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str = null;
            }
            return bodyBuilder.bytes(bArr, str);
        }

        /* JADX INFO: renamed from: build$johttp_productionRelease, reason: from getter */
        public final Body getBody() {
            return this.body;
        }

        public final BodyBuilder bytes(byte[] bytes, String contentType) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            this.body = new Body.Bytes(bytes, contentType);
            return this;
        }

        public final BodyBuilder empty() {
            this.body = Body.Empty.INSTANCE;
            return this;
        }

        public final <B> BodyBuilder json(B value, Class<B> type) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(type, "type");
            this.body = new Body.Json(value, type);
            return this;
        }

        public final /* synthetic */ <B> BodyBuilder json(B value) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.reifiedOperationMarker(4, "B");
            return json(value, Object.class);
        }
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u0017\u0010\u0018JE\u0010\u001b\u001a\u00020\u0012\"\n\b\u0000\u0010\u0019\u0018\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0014\b\n\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJE\u0010\u001d\u001a\u00020\u0016\"\n\b\u0000\u0010\u0019\u0018\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0014\b\n\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u001f2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000b\u0010 J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u001f2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000f\u0010!J+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u001f2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u0013\u0010\"J+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u001f2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u0017\u0010#JE\u0010\u001b\u001a\u00020\u0012\"\n\b\u0000\u0010\u0019\u0018\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00028\u00002\u0014\b\n\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001b\u0010$JE\u0010\u001d\u001a\u00020\u0016\"\n\b\u0000\u0010\u0019\u0018\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00028\u00002\u0014\b\n\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010%J\u0015\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u001f¢\u0006\u0004\b'\u0010(\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006)"}, d2 = {"Lio/adjoe/johttp/Request$Companion;", "", "<init>", "()V", "Lio/adjoe/johttp/Url;", "url", "Lkotlin/Function1;", "Lio/adjoe/johttp/Request$GetBuilder;", "", "block", "Lio/adjoe/johttp/Request$Get;", "get", "(Lio/adjoe/johttp/Url;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Get;", "Lio/adjoe/johttp/Request$DeleteBuilder;", "Lio/adjoe/johttp/Request$Delete;", "delete", "(Lio/adjoe/johttp/Url;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Delete;", "Lio/adjoe/johttp/Request$PostBuilder;", "Lio/adjoe/johttp/Request$Post;", "post", "(Lio/adjoe/johttp/Url;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Post;", "Lio/adjoe/johttp/Request$PutBuilder;", "Lio/adjoe/johttp/Request$Put;", "put", "(Lio/adjoe/johttp/Url;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Put;", "B", PushMessagingService.KEY_BODY, "postJson", "(Lio/adjoe/johttp/Url;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Post;", "putJson", "(Lio/adjoe/johttp/Url;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Put;", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Get;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Delete;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Post;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Put;", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Post;", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$Put;", "s", "stringToUrl", "(Ljava/lang/String;)Lio/adjoe/johttp/Url;", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Delete delete$default(Companion companion, Url url, Function1 function1, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                function1 = new Function1<DeleteBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$delete$1
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Request.DeleteBuilder deleteBuilder) {
                        Intrinsics.checkNotNullParameter(deleteBuilder, "$this$null");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Request.DeleteBuilder deleteBuilder) {
                        invoke2(deleteBuilder);
                        return Unit.INSTANCE;
                    }
                };
            }
            return companion.delete(url, (Function1<? super DeleteBuilder, Unit>) function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Get get$default(Companion companion, Url url, Function1 function1, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                function1 = new Function1<GetBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$get$1
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Request.GetBuilder getBuilder) {
                        Intrinsics.checkNotNullParameter(getBuilder, "$this$null");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Request.GetBuilder getBuilder) {
                        invoke2(getBuilder);
                        return Unit.INSTANCE;
                    }
                };
            }
            return companion.get(url, (Function1<? super GetBuilder, Unit>) function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Post post$default(Companion companion, Url url, Function1 function1, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                function1 = new Function1<PostBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$post$1
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Request.PostBuilder postBuilder) {
                        Intrinsics.checkNotNullParameter(postBuilder, "$this$null");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Request.PostBuilder postBuilder) {
                        invoke2(postBuilder);
                        return Unit.INSTANCE;
                    }
                };
            }
            return companion.post(url, (Function1<? super PostBuilder, Unit>) function1);
        }

        public static /* synthetic */ Post postJson$default(Companion companion, Url url, Object body, Function1 block, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                block = new Function1<PostBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$postJson$1
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Request.PostBuilder postBuilder) {
                        Intrinsics.checkNotNullParameter(postBuilder, "$this$null");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Request.PostBuilder postBuilder) {
                        invoke2(postBuilder);
                        return Unit.INSTANCE;
                    }
                };
            }
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(block, "block");
            Intrinsics.needClassReification();
            return companion.post(url, new Request$Companion$postJson$2(block, body));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Put put$default(Companion companion, Url url, Function1 function1, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                function1 = new Function1<PutBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$put$1
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Request.PutBuilder putBuilder) {
                        Intrinsics.checkNotNullParameter(putBuilder, "$this$null");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Request.PutBuilder putBuilder) {
                        invoke2(putBuilder);
                        return Unit.INSTANCE;
                    }
                };
            }
            return companion.put(url, (Function1<? super PutBuilder, Unit>) function1);
        }

        public static /* synthetic */ Put putJson$default(Companion companion, Url url, Object body, Function1 block, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                block = new Function1<PutBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$putJson$1
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Request.PutBuilder putBuilder) {
                        Intrinsics.checkNotNullParameter(putBuilder, "$this$null");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Request.PutBuilder putBuilder) {
                        invoke2(putBuilder);
                        return Unit.INSTANCE;
                    }
                };
            }
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(block, "block");
            Intrinsics.needClassReification();
            return companion.put(url, new Request$Companion$putJson$2(block, body));
        }

        public final Delete delete(Url url, Function1<? super DeleteBuilder, Unit> block) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(block, "block");
            DeleteBuilder deleteBuilder = new DeleteBuilder(url);
            block.invoke(deleteBuilder);
            return deleteBuilder.build();
        }

        public final Get get(Url url, Function1<? super GetBuilder, Unit> block) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(block, "block");
            GetBuilder getBuilder = new GetBuilder(url);
            block.invoke(getBuilder);
            return getBuilder.build();
        }

        public final Post post(Url url, Function1<? super PostBuilder, Unit> block) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(block, "block");
            PostBuilder postBuilder = new PostBuilder(url);
            block.invoke(postBuilder);
            return postBuilder.build();
        }

        public final /* synthetic */ <B> Post postJson(Url url, B body, Function1<? super PostBuilder, Unit> block) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(block, "block");
            Intrinsics.needClassReification();
            return post(url, new Request$Companion$postJson$2(block, body));
        }

        public final Put put(Url url, Function1<? super PutBuilder, Unit> block) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(block, "block");
            PutBuilder putBuilder = new PutBuilder(url);
            block.invoke(putBuilder);
            return putBuilder.build();
        }

        public final /* synthetic */ <B> Put putJson(Url url, B body, Function1<? super PutBuilder, Unit> block) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(block, "block");
            Intrinsics.needClassReification();
            return put(url, new Request$Companion$putJson$2(block, body));
        }

        public final Url stringToUrl(String s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            return (kotlin.text.z.startsWith$default(s10, xd.n.SCHEME, false, 2, null) || kotlin.text.z.startsWith$default(s10, "https://", false, 2, null)) ? Url.INSTANCE.builder().withBase(s10).build() : Url.INSTANCE.builder().withPath(s10).build();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Delete delete$default(Companion companion, String str, Function1 function1, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                function1 = new Function1<DeleteBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$delete$2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Request.DeleteBuilder deleteBuilder) {
                        Intrinsics.checkNotNullParameter(deleteBuilder, "$this$null");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Request.DeleteBuilder deleteBuilder) {
                        invoke2(deleteBuilder);
                        return Unit.INSTANCE;
                    }
                };
            }
            return companion.delete(str, (Function1<? super DeleteBuilder, Unit>) function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Get get$default(Companion companion, String str, Function1 function1, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                function1 = new Function1<GetBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$get$2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Request.GetBuilder getBuilder) {
                        Intrinsics.checkNotNullParameter(getBuilder, "$this$null");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Request.GetBuilder getBuilder) {
                        invoke2(getBuilder);
                        return Unit.INSTANCE;
                    }
                };
            }
            return companion.get(str, (Function1<? super GetBuilder, Unit>) function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Post post$default(Companion companion, String str, Function1 function1, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                function1 = new Function1<PostBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$post$2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Request.PostBuilder postBuilder) {
                        Intrinsics.checkNotNullParameter(postBuilder, "$this$null");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Request.PostBuilder postBuilder) {
                        invoke2(postBuilder);
                        return Unit.INSTANCE;
                    }
                };
            }
            return companion.post(str, (Function1<? super PostBuilder, Unit>) function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Put put$default(Companion companion, String str, Function1 function1, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                function1 = new Function1<PutBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$put$2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Request.PutBuilder putBuilder) {
                        Intrinsics.checkNotNullParameter(putBuilder, "$this$null");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Request.PutBuilder putBuilder) {
                        invoke2(putBuilder);
                        return Unit.INSTANCE;
                    }
                };
            }
            return companion.put(str, (Function1<? super PutBuilder, Unit>) function1);
        }

        public final Delete delete(String url, Function1<? super DeleteBuilder, Unit> block) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(block, "block");
            return delete(stringToUrl(url), block);
        }

        public final Get get(String url, Function1<? super GetBuilder, Unit> block) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(block, "block");
            return get(stringToUrl(url), block);
        }

        public final Post post(String url, Function1<? super PostBuilder, Unit> block) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(block, "block");
            return post(stringToUrl(url), block);
        }

        public final /* synthetic */ <B> Post postJson(String url, B body, Function1<? super PostBuilder, Unit> block) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(block, "block");
            Url urlStringToUrl = stringToUrl(url);
            Intrinsics.needClassReification();
            return post(urlStringToUrl, new Request$Companion$postJson$$inlined$postJson$1(block, body));
        }

        public final Put put(String url, Function1<? super PutBuilder, Unit> block) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(block, "block");
            return put(stringToUrl(url), block);
        }

        public final /* synthetic */ <B> Put putJson(String url, B body, Function1<? super PutBuilder, Unit> block) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(block, "block");
            Url urlStringToUrl = stringToUrl(url);
            Intrinsics.needClassReification();
            return put(urlStringToUrl, new Request$Companion$putJson$$inlined$putJson$1(block, body));
        }

        public static /* synthetic */ Post postJson$default(Companion companion, String url, Object body, Function1 block, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                block = new Function1<PostBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$postJson$3
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Request.PostBuilder postBuilder) {
                        Intrinsics.checkNotNullParameter(postBuilder, "$this$null");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Request.PostBuilder postBuilder) {
                        invoke2(postBuilder);
                        return Unit.INSTANCE;
                    }
                };
            }
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(block, "block");
            Url urlStringToUrl = companion.stringToUrl(url);
            Intrinsics.needClassReification();
            return companion.post(urlStringToUrl, new Request$Companion$postJson$$inlined$postJson$1(block, body));
        }

        public static /* synthetic */ Put putJson$default(Companion companion, String url, Object body, Function1 block, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                block = new Function1<PutBuilder, Unit>() { // from class: io.adjoe.johttp.Request$Companion$putJson$3
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Request.PutBuilder putBuilder) {
                        Intrinsics.checkNotNullParameter(putBuilder, "$this$null");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Request.PutBuilder putBuilder) {
                        invoke2(putBuilder);
                        return Unit.INSTANCE;
                    }
                };
            }
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(block, "block");
            Url urlStringToUrl = companion.stringToUrl(url);
            Intrinsics.needClassReification();
            return companion.put(urlStringToUrl, new Request$Companion$putJson$$inlined$putJson$1(block, body));
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JK\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0006HÖ\u0001R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lio/adjoe/johttp/Request$Delete;", "Lio/adjoe/johttp/Request;", "url", "Lio/adjoe/johttp/Url;", "headers", "", "", "connectTimeout", "Lio/adjoe/utils/Time;", "readTimeout", "charset", "Ljava/nio/charset/Charset;", "(Lio/adjoe/johttp/Url;Ljava/util/Map;Lio/adjoe/utils/Time;Lio/adjoe/utils/Time;Ljava/nio/charset/Charset;)V", "getCharset", "()Ljava/nio/charset/Charset;", "getConnectTimeout", "()Lio/adjoe/utils/Time;", "getHeaders", "()Ljava/util/Map;", "method", "Lio/adjoe/johttp/Request$Method;", "getMethod", "()Lio/adjoe/johttp/Request$Method;", "getReadTimeout", "getUrl", "()Lio/adjoe/johttp/Url;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Delete extends Request {
        private final Charset charset;
        private final Time connectTimeout;
        private final Map<String, String> headers;
        private final Method method;
        private final Time readTimeout;
        private final Url url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Delete(Url url, Map<String, String> headers, Time time, Time time2, Charset charset) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(charset, "charset");
            this.url = url;
            this.headers = headers;
            this.connectTimeout = time;
            this.readTimeout = time2;
            this.charset = charset;
            this.method = Method.DELETE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Delete copy$default(Delete delete, Url url, Map map, Time time, Time time2, Charset charset, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                url = delete.url;
            }
            if ((i10 & 2) != 0) {
                map = delete.headers;
            }
            if ((i10 & 4) != 0) {
                time = delete.connectTimeout;
            }
            if ((i10 & 8) != 0) {
                time2 = delete.readTimeout;
            }
            if ((i10 & 16) != 0) {
                charset = delete.charset;
            }
            Charset charset2 = charset;
            Time time3 = time;
            return delete.copy(url, map, time3, time2, charset2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Url getUrl() {
            return this.url;
        }

        public final Map<String, String> component2() {
            return this.headers;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Time getConnectTimeout() {
            return this.connectTimeout;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Time getReadTimeout() {
            return this.readTimeout;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Charset getCharset() {
            return this.charset;
        }

        public final Delete copy(Url url, Map<String, String> headers, Time connectTimeout, Time readTimeout, Charset charset) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(charset, "charset");
            return new Delete(url, headers, connectTimeout, readTimeout, charset);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Delete)) {
                return false;
            }
            Delete delete = (Delete) other;
            return Intrinsics.areEqual(this.url, delete.url) && Intrinsics.areEqual(this.headers, delete.headers) && Intrinsics.areEqual(this.connectTimeout, delete.connectTimeout) && Intrinsics.areEqual(this.readTimeout, delete.readTimeout) && Intrinsics.areEqual(this.charset, delete.charset);
        }

        @Override // io.adjoe.johttp.Request
        public Charset getCharset() {
            return this.charset;
        }

        @Override // io.adjoe.johttp.Request
        public Time getConnectTimeout() {
            return this.connectTimeout;
        }

        @Override // io.adjoe.johttp.Request
        public Map<String, String> getHeaders() {
            return this.headers;
        }

        @Override // io.adjoe.johttp.Request
        public Method getMethod() {
            return this.method;
        }

        @Override // io.adjoe.johttp.Request
        public Time getReadTimeout() {
            return this.readTimeout;
        }

        @Override // io.adjoe.johttp.Request
        public Url getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = (this.headers.hashCode() + (this.url.hashCode() * 31)) * 31;
            Time time = this.connectTimeout;
            int iHashCode2 = (iHashCode + (time == null ? 0 : time.hashCode())) * 31;
            Time time2 = this.readTimeout;
            return this.charset.hashCode() + ((iHashCode2 + (time2 != null ? time2.hashCode() : 0)) * 31);
        }

        public String toString() {
            return "Delete(url=" + this.url + ", headers=" + this.headers + ", connectTimeout=" + this.connectTimeout + ", readTimeout=" + this.readTimeout + ", charset=" + this.charset + ')';
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013J\u001a\u0010\u0011\u001a\u00020\u00002\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u001eR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R*\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lio/adjoe/johttp/Request$DeleteBuilder;", "", "url", "Lio/adjoe/johttp/Url;", "(Lio/adjoe/johttp/Url;)V", "charset", "Ljava/nio/charset/Charset;", "getCharset", "()Ljava/nio/charset/Charset;", "setCharset", "(Ljava/nio/charset/Charset;)V", "connectTimeout", "Lio/adjoe/utils/Time;", "getConnectTimeout", "()Lio/adjoe/utils/Time;", "setConnectTimeout", "(Lio/adjoe/utils/Time;)V", "headers", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "readTimeout", "getReadTimeout", "setReadTimeout", r7.e.DEFAULT_BUILD_METHOD, "Lio/adjoe/johttp/Request$Delete;", "header", "name", "value", "map", "", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class DeleteBuilder {
        private Charset charset;
        private Time connectTimeout;
        private final LinkedHashMap<String, String> headers;
        private Time readTimeout;
        private final Url url;

        public DeleteBuilder(Url url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.headers = new LinkedHashMap<>();
            this.charset = Charsets.UTF_8;
        }

        public final Delete build() {
            return new Delete(this.url, c1.toMap(this.headers), this.connectTimeout, this.readTimeout, this.charset);
        }

        public final Charset getCharset() {
            return this.charset;
        }

        public final Time getConnectTimeout() {
            return this.connectTimeout;
        }

        public final Time getReadTimeout() {
            return this.readTimeout;
        }

        public final DeleteBuilder header(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.headers.put(name, value);
            return this;
        }

        public final DeleteBuilder headers(Map<String, String> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.headers.putAll(map);
            return this;
        }

        public final void setCharset(Charset charset) {
            Intrinsics.checkNotNullParameter(charset, "<set-?>");
            this.charset = charset;
        }

        public final void setConnectTimeout(Time time) {
            this.connectTimeout = time;
        }

        public final void setReadTimeout(Time time) {
            this.readTimeout = time;
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JK\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0006HÖ\u0001R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lio/adjoe/johttp/Request$Get;", "Lio/adjoe/johttp/Request;", "url", "Lio/adjoe/johttp/Url;", "headers", "", "", "connectTimeout", "Lio/adjoe/utils/Time;", "readTimeout", "charset", "Ljava/nio/charset/Charset;", "(Lio/adjoe/johttp/Url;Ljava/util/Map;Lio/adjoe/utils/Time;Lio/adjoe/utils/Time;Ljava/nio/charset/Charset;)V", "getCharset", "()Ljava/nio/charset/Charset;", "getConnectTimeout", "()Lio/adjoe/utils/Time;", "getHeaders", "()Ljava/util/Map;", "method", "Lio/adjoe/johttp/Request$Method;", "getMethod", "()Lio/adjoe/johttp/Request$Method;", "getReadTimeout", "getUrl", "()Lio/adjoe/johttp/Url;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Get extends Request {
        private final Charset charset;
        private final Time connectTimeout;
        private final Map<String, String> headers;
        private final Method method;
        private final Time readTimeout;
        private final Url url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Get(Url url, Map<String, String> headers, Time time, Time time2, Charset charset) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(charset, "charset");
            this.url = url;
            this.headers = headers;
            this.connectTimeout = time;
            this.readTimeout = time2;
            this.charset = charset;
            this.method = Method.GET;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Get copy$default(Get get, Url url, Map map, Time time, Time time2, Charset charset, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                url = get.url;
            }
            if ((i10 & 2) != 0) {
                map = get.headers;
            }
            if ((i10 & 4) != 0) {
                time = get.connectTimeout;
            }
            if ((i10 & 8) != 0) {
                time2 = get.readTimeout;
            }
            if ((i10 & 16) != 0) {
                charset = get.charset;
            }
            Charset charset2 = charset;
            Time time3 = time;
            return get.copy(url, map, time3, time2, charset2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Url getUrl() {
            return this.url;
        }

        public final Map<String, String> component2() {
            return this.headers;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Time getConnectTimeout() {
            return this.connectTimeout;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Time getReadTimeout() {
            return this.readTimeout;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Charset getCharset() {
            return this.charset;
        }

        public final Get copy(Url url, Map<String, String> headers, Time connectTimeout, Time readTimeout, Charset charset) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(charset, "charset");
            return new Get(url, headers, connectTimeout, readTimeout, charset);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Get)) {
                return false;
            }
            Get get = (Get) other;
            return Intrinsics.areEqual(this.url, get.url) && Intrinsics.areEqual(this.headers, get.headers) && Intrinsics.areEqual(this.connectTimeout, get.connectTimeout) && Intrinsics.areEqual(this.readTimeout, get.readTimeout) && Intrinsics.areEqual(this.charset, get.charset);
        }

        @Override // io.adjoe.johttp.Request
        public Charset getCharset() {
            return this.charset;
        }

        @Override // io.adjoe.johttp.Request
        public Time getConnectTimeout() {
            return this.connectTimeout;
        }

        @Override // io.adjoe.johttp.Request
        public Map<String, String> getHeaders() {
            return this.headers;
        }

        @Override // io.adjoe.johttp.Request
        public Method getMethod() {
            return this.method;
        }

        @Override // io.adjoe.johttp.Request
        public Time getReadTimeout() {
            return this.readTimeout;
        }

        @Override // io.adjoe.johttp.Request
        public Url getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = (this.headers.hashCode() + (this.url.hashCode() * 31)) * 31;
            Time time = this.connectTimeout;
            int iHashCode2 = (iHashCode + (time == null ? 0 : time.hashCode())) * 31;
            Time time2 = this.readTimeout;
            return this.charset.hashCode() + ((iHashCode2 + (time2 != null ? time2.hashCode() : 0)) * 31);
        }

        public String toString() {
            return "Get(url=" + this.url + ", headers=" + this.headers + ", connectTimeout=" + this.connectTimeout + ", readTimeout=" + this.readTimeout + ", charset=" + this.charset + ')';
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013J\u001a\u0010\u0011\u001a\u00020\u00002\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u001eR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R*\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lio/adjoe/johttp/Request$GetBuilder;", "", "url", "Lio/adjoe/johttp/Url;", "(Lio/adjoe/johttp/Url;)V", "charset", "Ljava/nio/charset/Charset;", "getCharset", "()Ljava/nio/charset/Charset;", "setCharset", "(Ljava/nio/charset/Charset;)V", "connectTimeout", "Lio/adjoe/utils/Time;", "getConnectTimeout", "()Lio/adjoe/utils/Time;", "setConnectTimeout", "(Lio/adjoe/utils/Time;)V", "headers", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "readTimeout", "getReadTimeout", "setReadTimeout", r7.e.DEFAULT_BUILD_METHOD, "Lio/adjoe/johttp/Request$Get;", "header", "name", "value", "map", "", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class GetBuilder {
        private Charset charset;
        private Time connectTimeout;
        private final LinkedHashMap<String, String> headers;
        private Time readTimeout;
        private final Url url;

        public GetBuilder(Url url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.headers = new LinkedHashMap<>();
            this.charset = Charsets.UTF_8;
        }

        public final Get build() {
            return new Get(this.url, c1.toMap(this.headers), this.connectTimeout, this.readTimeout, this.charset);
        }

        public final Charset getCharset() {
            return this.charset;
        }

        public final Time getConnectTimeout() {
            return this.connectTimeout;
        }

        public final Time getReadTimeout() {
            return this.readTimeout;
        }

        public final GetBuilder header(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.headers.put(name, value);
            return this;
        }

        public final GetBuilder headers(Map<String, String> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.headers.putAll(map);
            return this;
        }

        public final void setCharset(Charset charset) {
            Intrinsics.checkNotNullParameter(charset, "<set-?>");
            this.charset = charset;
        }

        public final void setConnectTimeout(Time time) {
            this.connectTimeout = time;
        }

        public final void setReadTimeout(Time time) {
            this.readTimeout = time;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/johttp/Request$Method;", "", "(Ljava/lang/String;I)V", "GET", "POST", "PUT", "DELETE", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Method {
        private static final /* synthetic */ kotlin.enums.a $ENTRIES;
        private static final /* synthetic */ Method[] $VALUES;
        public static final Method GET = new Method("GET", 0);
        public static final Method POST = new Method("POST", 1);
        public static final Method PUT = new Method("PUT", 2);
        public static final Method DELETE = new Method("DELETE", 3);

        private static final /* synthetic */ Method[] $values() {
            return new Method[]{GET, POST, PUT, DELETE};
        }

        static {
            Method[] methodArr$values = $values();
            $VALUES = methodArr$values;
            $ENTRIES = kotlin.enums.b.enumEntries(methodArr$values);
        }

        private Method(String str, int i10) {
        }

        public static kotlin.enums.a getEntries() {
            return $ENTRIES;
        }

        public static Method valueOf(String str) {
            return (Method) Enum.valueOf(Method.class, str);
        }

        public static Method[] values() {
            return (Method[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003JU\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0006HÖ\u0001R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\t\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lio/adjoe/johttp/Request$Post;", "Lio/adjoe/johttp/Request$WithBody;", "url", "Lio/adjoe/johttp/Url;", "headers", "", "", "connectTimeout", "Lio/adjoe/utils/Time;", "readTimeout", "charset", "Ljava/nio/charset/Charset;", PushMessagingService.KEY_BODY, "Lio/adjoe/johttp/Request$Body;", "(Lio/adjoe/johttp/Url;Ljava/util/Map;Lio/adjoe/utils/Time;Lio/adjoe/utils/Time;Ljava/nio/charset/Charset;Lio/adjoe/johttp/Request$Body;)V", "getBody", "()Lio/adjoe/johttp/Request$Body;", "getCharset", "()Ljava/nio/charset/Charset;", "getConnectTimeout", "()Lio/adjoe/utils/Time;", "getHeaders", "()Ljava/util/Map;", "method", "Lio/adjoe/johttp/Request$Method;", "getMethod", "()Lio/adjoe/johttp/Request$Method;", "getReadTimeout", "getUrl", "()Lio/adjoe/johttp/Url;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Post extends WithBody {
        private final Body body;
        private final Charset charset;
        private final Time connectTimeout;
        private final Map<String, String> headers;
        private final Method method;
        private final Time readTimeout;
        private final Url url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Post(Url url, Map<String, String> headers, Time time, Time time2, Charset charset, Body body) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(charset, "charset");
            Intrinsics.checkNotNullParameter(body, "body");
            this.url = url;
            this.headers = headers;
            this.connectTimeout = time;
            this.readTimeout = time2;
            this.charset = charset;
            this.body = body;
            this.method = Method.POST;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Post copy$default(Post post, Url url, Map map, Time time, Time time2, Charset charset, Body body, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                url = post.url;
            }
            if ((i10 & 2) != 0) {
                map = post.headers;
            }
            if ((i10 & 4) != 0) {
                time = post.connectTimeout;
            }
            if ((i10 & 8) != 0) {
                time2 = post.readTimeout;
            }
            if ((i10 & 16) != 0) {
                charset = post.charset;
            }
            if ((i10 & 32) != 0) {
                body = post.body;
            }
            Charset charset2 = charset;
            Body body2 = body;
            return post.copy(url, map, time, time2, charset2, body2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Url getUrl() {
            return this.url;
        }

        public final Map<String, String> component2() {
            return this.headers;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Time getConnectTimeout() {
            return this.connectTimeout;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Time getReadTimeout() {
            return this.readTimeout;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Charset getCharset() {
            return this.charset;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Body getBody() {
            return this.body;
        }

        public final Post copy(Url url, Map<String, String> headers, Time connectTimeout, Time readTimeout, Charset charset, Body body) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(charset, "charset");
            Intrinsics.checkNotNullParameter(body, "body");
            return new Post(url, headers, connectTimeout, readTimeout, charset, body);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Post)) {
                return false;
            }
            Post post = (Post) other;
            return Intrinsics.areEqual(this.url, post.url) && Intrinsics.areEqual(this.headers, post.headers) && Intrinsics.areEqual(this.connectTimeout, post.connectTimeout) && Intrinsics.areEqual(this.readTimeout, post.readTimeout) && Intrinsics.areEqual(this.charset, post.charset) && Intrinsics.areEqual(this.body, post.body);
        }

        @Override // io.adjoe.johttp.Request.WithBody
        public Body getBody() {
            return this.body;
        }

        @Override // io.adjoe.johttp.Request
        public Charset getCharset() {
            return this.charset;
        }

        @Override // io.adjoe.johttp.Request
        public Time getConnectTimeout() {
            return this.connectTimeout;
        }

        @Override // io.adjoe.johttp.Request
        public Map<String, String> getHeaders() {
            return this.headers;
        }

        @Override // io.adjoe.johttp.Request
        public Method getMethod() {
            return this.method;
        }

        @Override // io.adjoe.johttp.Request
        public Time getReadTimeout() {
            return this.readTimeout;
        }

        @Override // io.adjoe.johttp.Request
        public Url getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = (this.headers.hashCode() + (this.url.hashCode() * 31)) * 31;
            Time time = this.connectTimeout;
            int iHashCode2 = (iHashCode + (time == null ? 0 : time.hashCode())) * 31;
            Time time2 = this.readTimeout;
            return this.body.hashCode() + ((this.charset.hashCode() + ((iHashCode2 + (time2 != null ? time2.hashCode() : 0)) * 31)) * 31);
        }

        public String toString() {
            return "Post(url=" + this.url + ", headers=" + this.headers + ", connectTimeout=" + this.connectTimeout + ", readTimeout=" + this.readTimeout + ", charset=" + this.charset + ", body=" + this.body + ')';
        }
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\u00002\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00002\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R0\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0019j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lio/adjoe/johttp/Request$PostBuilder;", "", "Lio/adjoe/johttp/Url;", "url", "<init>", "(Lio/adjoe/johttp/Url;)V", "", "name", "value", "header", "(Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/johttp/Request$PostBuilder;", "", "map", "headers", "(Ljava/util/Map;)Lio/adjoe/johttp/Request$PostBuilder;", "Lkotlin/Function1;", "Lio/adjoe/johttp/Request$BodyBuilder;", "", "block", PushMessagingService.KEY_BODY, "(Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$PostBuilder;", "Lio/adjoe/johttp/Request$Post;", r7.e.DEFAULT_BUILD_METHOD, "()Lio/adjoe/johttp/Request$Post;", "Lio/adjoe/johttp/Url;", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "bodyBuilder", "Lio/adjoe/johttp/Request$BodyBuilder;", "Lio/adjoe/utils/Time;", "connectTimeout", "Lio/adjoe/utils/Time;", "getConnectTimeout", "()Lio/adjoe/utils/Time;", "setConnectTimeout", "(Lio/adjoe/utils/Time;)V", "readTimeout", "getReadTimeout", "setReadTimeout", "Ljava/nio/charset/Charset;", "charset", "Ljava/nio/charset/Charset;", "getCharset", "()Ljava/nio/charset/Charset;", "setCharset", "(Ljava/nio/charset/Charset;)V", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class PostBuilder {
        private final BodyBuilder bodyBuilder;
        private Charset charset;
        private Time connectTimeout;
        private final LinkedHashMap<String, String> headers;
        private Time readTimeout;
        private final Url url;

        public PostBuilder(Url url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.headers = new LinkedHashMap<>();
            this.bodyBuilder = new BodyBuilder();
            this.charset = Charsets.UTF_8;
        }

        public final PostBuilder body(Function1<? super BodyBuilder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            block.invoke(this.bodyBuilder);
            return this;
        }

        public final Post build() {
            return new Post(this.url, c1.toMap(this.headers), this.connectTimeout, this.readTimeout, this.charset, this.bodyBuilder.getBody());
        }

        public final Charset getCharset() {
            return this.charset;
        }

        public final Time getConnectTimeout() {
            return this.connectTimeout;
        }

        public final Time getReadTimeout() {
            return this.readTimeout;
        }

        public final PostBuilder header(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.headers.put(name, value);
            return this;
        }

        public final PostBuilder headers(Map<String, String> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.headers.putAll(map);
            return this;
        }

        public final void setCharset(Charset charset) {
            Intrinsics.checkNotNullParameter(charset, "<set-?>");
            this.charset = charset;
        }

        public final void setConnectTimeout(Time time) {
            this.connectTimeout = time;
        }

        public final void setReadTimeout(Time time) {
            this.readTimeout = time;
        }
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003JU\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0006HÖ\u0001R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\t\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lio/adjoe/johttp/Request$Put;", "Lio/adjoe/johttp/Request$WithBody;", "url", "Lio/adjoe/johttp/Url;", "headers", "", "", "connectTimeout", "Lio/adjoe/utils/Time;", "readTimeout", "charset", "Ljava/nio/charset/Charset;", PushMessagingService.KEY_BODY, "Lio/adjoe/johttp/Request$Body;", "(Lio/adjoe/johttp/Url;Ljava/util/Map;Lio/adjoe/utils/Time;Lio/adjoe/utils/Time;Ljava/nio/charset/Charset;Lio/adjoe/johttp/Request$Body;)V", "getBody", "()Lio/adjoe/johttp/Request$Body;", "getCharset", "()Ljava/nio/charset/Charset;", "getConnectTimeout", "()Lio/adjoe/utils/Time;", "getHeaders", "()Ljava/util/Map;", "method", "Lio/adjoe/johttp/Request$Method;", "getMethod", "()Lio/adjoe/johttp/Request$Method;", "getReadTimeout", "getUrl", "()Lio/adjoe/johttp/Url;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Put extends WithBody {
        private final Body body;
        private final Charset charset;
        private final Time connectTimeout;
        private final Map<String, String> headers;
        private final Method method;
        private final Time readTimeout;
        private final Url url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Put(Url url, Map<String, String> headers, Time time, Time time2, Charset charset, Body body) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(charset, "charset");
            Intrinsics.checkNotNullParameter(body, "body");
            this.url = url;
            this.headers = headers;
            this.connectTimeout = time;
            this.readTimeout = time2;
            this.charset = charset;
            this.body = body;
            this.method = Method.PUT;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Put copy$default(Put put, Url url, Map map, Time time, Time time2, Charset charset, Body body, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                url = put.url;
            }
            if ((i10 & 2) != 0) {
                map = put.headers;
            }
            if ((i10 & 4) != 0) {
                time = put.connectTimeout;
            }
            if ((i10 & 8) != 0) {
                time2 = put.readTimeout;
            }
            if ((i10 & 16) != 0) {
                charset = put.charset;
            }
            if ((i10 & 32) != 0) {
                body = put.body;
            }
            Charset charset2 = charset;
            Body body2 = body;
            return put.copy(url, map, time, time2, charset2, body2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Url getUrl() {
            return this.url;
        }

        public final Map<String, String> component2() {
            return this.headers;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Time getConnectTimeout() {
            return this.connectTimeout;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Time getReadTimeout() {
            return this.readTimeout;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Charset getCharset() {
            return this.charset;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Body getBody() {
            return this.body;
        }

        public final Put copy(Url url, Map<String, String> headers, Time connectTimeout, Time readTimeout, Charset charset, Body body) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(charset, "charset");
            Intrinsics.checkNotNullParameter(body, "body");
            return new Put(url, headers, connectTimeout, readTimeout, charset, body);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Put)) {
                return false;
            }
            Put put = (Put) other;
            return Intrinsics.areEqual(this.url, put.url) && Intrinsics.areEqual(this.headers, put.headers) && Intrinsics.areEqual(this.connectTimeout, put.connectTimeout) && Intrinsics.areEqual(this.readTimeout, put.readTimeout) && Intrinsics.areEqual(this.charset, put.charset) && Intrinsics.areEqual(this.body, put.body);
        }

        @Override // io.adjoe.johttp.Request.WithBody
        public Body getBody() {
            return this.body;
        }

        @Override // io.adjoe.johttp.Request
        public Charset getCharset() {
            return this.charset;
        }

        @Override // io.adjoe.johttp.Request
        public Time getConnectTimeout() {
            return this.connectTimeout;
        }

        @Override // io.adjoe.johttp.Request
        public Map<String, String> getHeaders() {
            return this.headers;
        }

        @Override // io.adjoe.johttp.Request
        public Method getMethod() {
            return this.method;
        }

        @Override // io.adjoe.johttp.Request
        public Time getReadTimeout() {
            return this.readTimeout;
        }

        @Override // io.adjoe.johttp.Request
        public Url getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = (this.headers.hashCode() + (this.url.hashCode() * 31)) * 31;
            Time time = this.connectTimeout;
            int iHashCode2 = (iHashCode + (time == null ? 0 : time.hashCode())) * 31;
            Time time2 = this.readTimeout;
            return this.body.hashCode() + ((this.charset.hashCode() + ((iHashCode2 + (time2 != null ? time2.hashCode() : 0)) * 31)) * 31);
        }

        public String toString() {
            return "Put(url=" + this.url + ", headers=" + this.headers + ", connectTimeout=" + this.connectTimeout + ", readTimeout=" + this.readTimeout + ", charset=" + this.charset + ", body=" + this.body + ')';
        }
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\u00002\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00002\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R0\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0019j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lio/adjoe/johttp/Request$PutBuilder;", "", "Lio/adjoe/johttp/Url;", "url", "<init>", "(Lio/adjoe/johttp/Url;)V", "", "name", "value", "header", "(Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/johttp/Request$PutBuilder;", "", "map", "headers", "(Ljava/util/Map;)Lio/adjoe/johttp/Request$PutBuilder;", "Lkotlin/Function1;", "Lio/adjoe/johttp/Request$BodyBuilder;", "", "block", PushMessagingService.KEY_BODY, "(Lkotlin/jvm/functions/Function1;)Lio/adjoe/johttp/Request$PutBuilder;", "Lio/adjoe/johttp/Request$Put;", r7.e.DEFAULT_BUILD_METHOD, "()Lio/adjoe/johttp/Request$Put;", "Lio/adjoe/johttp/Url;", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "bodyBuilder", "Lio/adjoe/johttp/Request$BodyBuilder;", "Lio/adjoe/utils/Time;", "connectTimeout", "Lio/adjoe/utils/Time;", "getConnectTimeout", "()Lio/adjoe/utils/Time;", "setConnectTimeout", "(Lio/adjoe/utils/Time;)V", "readTimeout", "getReadTimeout", "setReadTimeout", "Ljava/nio/charset/Charset;", "charset", "Ljava/nio/charset/Charset;", "getCharset", "()Ljava/nio/charset/Charset;", "setCharset", "(Ljava/nio/charset/Charset;)V", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class PutBuilder {
        private final BodyBuilder bodyBuilder;
        private Charset charset;
        private Time connectTimeout;
        private final LinkedHashMap<String, String> headers;
        private Time readTimeout;
        private final Url url;

        public PutBuilder(Url url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.headers = new LinkedHashMap<>();
            this.bodyBuilder = new BodyBuilder();
            this.charset = Charsets.UTF_8;
        }

        public final PutBuilder body(Function1<? super BodyBuilder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            block.invoke(this.bodyBuilder);
            return this;
        }

        public final Put build() {
            return new Put(this.url, c1.toMap(this.headers), this.connectTimeout, this.readTimeout, this.charset, this.bodyBuilder.getBody());
        }

        public final Charset getCharset() {
            return this.charset;
        }

        public final Time getConnectTimeout() {
            return this.connectTimeout;
        }

        public final Time getReadTimeout() {
            return this.readTimeout;
        }

        public final PutBuilder header(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.headers.put(name, value);
            return this;
        }

        public final PutBuilder headers(Map<String, String> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.headers.putAll(map);
            return this;
        }

        public final void setCharset(Charset charset) {
            Intrinsics.checkNotNullParameter(charset, "<set-?>");
            this.charset = charset;
        }

        public final void setConnectTimeout(Time time) {
            this.connectTimeout = time;
        }

        public final void setReadTimeout(Time time) {
            this.readTimeout = time;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lio/adjoe/johttp/Request$WithBody;", "Lio/adjoe/johttp/Request;", "()V", PushMessagingService.KEY_BODY, "Lio/adjoe/johttp/Request$Body;", "getBody", "()Lio/adjoe/johttp/Request$Body;", "Lio/adjoe/johttp/Request$Post;", "Lio/adjoe/johttp/Request$Put;", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static abstract class WithBody extends Request {
        public /* synthetic */ WithBody(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract Body getBody();

        private WithBody() {
            super(null);
        }
    }

    public /* synthetic */ Request(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract Charset getCharset();

    public abstract Time getConnectTimeout();

    public abstract Map<String, String> getHeaders();

    public abstract Method getMethod();

    public abstract Time getReadTimeout();

    public abstract Url getUrl();

    private Request() {
    }
}
