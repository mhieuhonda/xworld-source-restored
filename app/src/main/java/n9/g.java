package n9;

import app.cash.sqldelight.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull v6.d driver) {
        super(driver);
        Intrinsics.checkNotNullParameter(driver, "driver");
    }

    public static final Unit h(String str, v6.e execute) {
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.bindString(0, str);
        return Unit.INSTANCE;
    }

    public static final Unit i(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("AuthenticateResponseTopicDao");
        return Unit.INSTANCE;
    }

    public static final Object j(Function2 function2, v6.c cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.checkNotNull(string);
        String string2 = cursor.getString(1);
        Intrinsics.checkNotNull(string2);
        return function2.invoke(string, string2);
    }

    public static final h k(String pairingTopic, String responseTopic) {
        Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
        Intrinsics.checkNotNullParameter(responseTopic, "responseTopic");
        return new h(pairingTopic, responseTopic);
    }

    public static final Unit l(String str, String str2, v6.e execute) {
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.bindString(0, str);
        execute.bindString(1, str2);
        return Unit.INSTANCE;
    }

    public static final Unit m(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("AuthenticateResponseTopicDao");
        return Unit.INSTANCE;
    }

    public final void deleteByPairingTopic(@NotNull final String pairingTopic) {
        Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
        getDriver().execute(-477408843, "DELETE FROM AuthenticateResponseTopicDao\nWHERE pairingTopic = ?", 1, new Function1() { // from class: n9.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return g.h(pairingTopic, (v6.e) obj);
            }
        });
        notifyQueries(-477408843, new Function1() { // from class: n9.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return g.i((Function1) obj);
            }
        });
    }

    @NotNull
    public final <T> app.cash.sqldelight.c getListOfTopics(@NotNull final Function2<? super String, ? super String, ? extends T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return app.cash.sqldelight.d.Query(-812935773, new String[]{"AuthenticateResponseTopicDao"}, getDriver(), "AuthenticateResponseTopicDao.sq", "getListOfTopics", "SELECT ard.pairingTopic, ard.responseTopic\nFROM AuthenticateResponseTopicDao ard", new Function1() { // from class: n9.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return g.j(mapper, (v6.c) obj);
            }
        });
    }

    public final void insertOrAbort(@NotNull final String pairingTopic, @NotNull final String responseTopic) {
        Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
        Intrinsics.checkNotNullParameter(responseTopic, "responseTopic");
        getDriver().execute(1853327784, "INSERT OR ABORT INTO AuthenticateResponseTopicDao(pairingTopic, responseTopic)\nVALUES (?,?)", 2, new Function1() { // from class: n9.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return g.l(pairingTopic, responseTopic, (v6.e) obj);
            }
        });
        notifyQueries(1853327784, new Function1() { // from class: n9.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return g.m((Function1) obj);
            }
        });
    }

    @NotNull
    public final app.cash.sqldelight.c getListOfTopics() {
        return getListOfTopics(new Function2() { // from class: n9.f
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return g.k((String) obj, (String) obj2);
            }
        });
    }
}
