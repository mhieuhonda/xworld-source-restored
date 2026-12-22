package w9;

import com.reown.android.internal.common.model.Expiry;
import com.reown.android.internal.common.model.type.SerializableJsonRpc;
import com.reown.android.internal.utils.Time;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import java.net.URI;
import kotlin.Pair;
import kotlin.collections.f0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.m;
import kotlin.text.e0;
import org.jetbrains.annotations.NotNull;
import org.koin.core.definition.Kind;
import rj.h;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e {
    @NotNull
    public static final pj.d addDeserializerEntry(@NotNull tj.a aVar, @NotNull final String key, @NotNull final kotlin.reflect.d value) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        h hVar = new h(new pj.b(wj.e.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(Pair.class), vj.b.named(key + "_" + bk.a.getFullName(value)), new Function2() { // from class: w9.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return e.d(key, value, (yj.b) obj, (uj.a) obj2);
            }
        }, Kind.Singleton, f0.emptyList()));
        aVar.indexPrimaryType(hVar);
        if (aVar.get_createdAtStart()) {
            aVar.prepareForCreationAtStart(hVar);
        }
        return new pj.d(aVar, hVar);
    }

    @NotNull
    public static final <T> pj.d addJsonAdapter(@NotNull tj.a aVar, @NotNull Class<T> type, @NotNull Function1<? super Moshi, ? extends JsonAdapter<T>> adapter) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        final a aVar2 = new a(type, adapter);
        vj.c cVarNamed = vj.b.named(String.valueOf(aVar2));
        Function2 function2 = new Function2() { // from class: w9.c
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return e.e(aVar2, (yj.b) obj, (uj.a) obj2);
            }
        };
        h hVar = new h(new pj.b(wj.e.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(a.class), cVarNamed, function2, Kind.Singleton, f0.emptyList()));
        aVar.indexPrimaryType(hVar);
        if (aVar.get_createdAtStart()) {
            aVar.prepareForCreationAtStart(hVar);
        }
        return new pj.d(aVar, hVar);
    }

    @NotNull
    public static final <T extends SerializableJsonRpc> pj.d addSerializerEntry(@NotNull tj.a aVar, @NotNull final kotlin.reflect.d value) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        h hVar = new h(new pj.b(wj.e.Companion.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(kotlin.reflect.d.class), vj.b.named("key_" + bk.a.getFullName(value)), new Function2() { // from class: w9.d
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return e.f(value, (yj.b) obj, (uj.a) obj2);
            }
        }, Kind.Singleton, f0.emptyList()));
        aVar.indexPrimaryType(hVar);
        if (aVar.get_createdAtStart()) {
            aVar.prepareForCreationAtStart(hVar);
        }
        return new pj.d(aVar, hVar);
    }

    public static final /* synthetic */ boolean compareDomains(String metadataUrl, String originUrl) {
        Intrinsics.checkNotNullParameter(metadataUrl, "metadataUrl");
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        try {
            String host = new URI(metadataUrl).getHost();
            Intrinsics.checkNotNullExpressionValue(host, "getHost(...)");
            String strRemovePrefix = e0.removePrefix(host, (CharSequence) "www.");
            String host2 = new URI(originUrl).getHost();
            Intrinsics.checkNotNullExpressionValue(host2, "getHost(...)");
            return Intrinsics.areEqual(strRemovePrefix, e0.removePrefix(host2, (CharSequence) "www."));
        } catch (Exception unused) {
            return false;
        }
    }

    public static final Pair d(String str, kotlin.reflect.d dVar, yj.b single, uj.a it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return m.to(str, dVar);
    }

    public static final a e(a aVar, yj.b single, uj.a it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return aVar;
    }

    public static final /* synthetic */ long extractTimestamp(long j10) {
        return j10 / ((long) 1000);
    }

    public static final kotlin.reflect.d f(kotlin.reflect.d dVar, yj.b single, uj.a it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return dVar;
    }

    public static final /* synthetic */ int getDefaultId(IntCompanionObject intCompanionObject) {
        Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
        return -1;
    }

    public static final /* synthetic */ String getEmpty(StringCompanionObject stringCompanionObject) {
        Intrinsics.checkNotNullParameter(stringCompanionObject, "<this>");
        return "";
    }

    public static final /* synthetic */ String getHexPrefix(StringCompanionObject stringCompanionObject) {
        Intrinsics.checkNotNullParameter(stringCompanionObject, "<this>");
        return "0x";
    }

    public static final /* synthetic */ boolean isSequenceValid(Expiry expiry) {
        Intrinsics.checkNotNullParameter(expiry, "<this>");
        return expiry.getSeconds() > Time.getCurrentTimeInSeconds();
    }
}
