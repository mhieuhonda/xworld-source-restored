package o9;

import app.cash.sqldelight.c;
import app.cash.sqldelight.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import o9.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends m {

    public final class a extends app.cash.sqldelight.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f34133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ e f34134b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull e eVar, @NotNull String app_link, Function1<? super v6.c, Object> mapper) {
            super(mapper);
            Intrinsics.checkNotNullParameter(app_link, "app_link");
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            this.f34134b = eVar;
            this.f34133a = app_link;
        }

        public static final Unit b(a aVar, v6.e executeQuery) {
            Intrinsics.checkNotNullParameter(executeQuery, "$this$executeQuery");
            executeQuery.bindString(0, aVar.f34133a);
            return Unit.INSTANCE;
        }

        @Override // app.cash.sqldelight.c
        public void addListener(@NotNull c.a listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.f34134b.getDriver().addListener(new String[]{"LinkModeDao"}, listener);
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        @NotNull
        public <R> v6.b execute(@NotNull Function1<? super v6.c, ? extends v6.b> mapper) {
            Intrinsics.checkNotNullParameter(mapper, "mapper");
            return this.f34134b.getDriver().executeQuery(1708459789, "SELECT app_link\nFROM LinkModeDao\nWHERE ? = app_link", mapper, 1, new Function1() { // from class: o9.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return e.a.b(this.f34132a, (v6.e) obj);
                }
            });
        }

        @NotNull
        public final String getApp_link() {
            return this.f34133a;
        }

        @Override // app.cash.sqldelight.c
        public void removeListener(@NotNull c.a listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.f34134b.getDriver().removeListener(new String[]{"LinkModeDao"}, listener);
        }

        @NotNull
        public String toString() {
            return "LinkModeDao.sq:isEnabled";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull v6.d driver) {
        super(driver);
        Intrinsics.checkNotNullParameter(driver, "driver");
    }

    public static final Unit e(String str, v6.e execute) {
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.bindString(0, str);
        return Unit.INSTANCE;
    }

    public static final Unit f(Function1 emit) {
        Intrinsics.checkNotNullParameter(emit, "emit");
        emit.invoke("LinkModeDao");
        return Unit.INSTANCE;
    }

    public static final String g(v6.c cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.checkNotNull(string);
        return string;
    }

    public final void insertOrIgnore(@NotNull final String app_link) {
        Intrinsics.checkNotNullParameter(app_link, "app_link");
        getDriver().execute(-446418728, "INSERT OR IGNORE INTO LinkModeDao (app_link)\nVALUES (?)", 1, new Function1() { // from class: o9.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e.e(app_link, (v6.e) obj);
            }
        });
        notifyQueries(-446418728, new Function1() { // from class: o9.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e.f((Function1) obj);
            }
        });
    }

    @NotNull
    public final app.cash.sqldelight.c isEnabled(@NotNull String app_link) {
        Intrinsics.checkNotNullParameter(app_link, "app_link");
        return new a(this, app_link, new Function1() { // from class: o9.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e.g((v6.c) obj);
            }
        });
    }
}
