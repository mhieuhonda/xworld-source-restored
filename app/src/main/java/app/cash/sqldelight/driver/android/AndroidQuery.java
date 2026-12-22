package app.cash.sqldelight.driver.android;

import android.database.Cursor;
import f6.g;
import f6.h;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AndroidQuery implements h, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f6.e f15976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f15978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f15979e;

    public AndroidQuery(@NotNull String sql, @NotNull f6.e database, int i10, Long l10) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        Intrinsics.checkNotNullParameter(database, "database");
        this.f15975a = sql;
        this.f15976b = database;
        this.f15977c = i10;
        this.f15978d = l10;
        int argCount = getArgCount();
        ArrayList arrayList = new ArrayList(argCount);
        for (int i11 = 0; i11 < argCount; i11++) {
            arrayList.add(null);
        }
        this.f15979e = arrayList;
    }

    @Override // app.cash.sqldelight.driver.android.c, v6.e
    public void bindBoolean(final int i10, final Boolean bool) {
        this.f15979e.set(i10, new Function1<g, Unit>() { // from class: app.cash.sqldelight.driver.android.AndroidQuery.bindBoolean.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(g gVar) {
                invoke2(gVar);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull g it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Boolean bool2 = bool;
                if (bool2 == null) {
                    it.bindNull(i10 + 1);
                } else {
                    it.bindLong(i10 + 1, bool2.booleanValue() ? 1L : 0L);
                }
            }
        });
    }

    @Override // app.cash.sqldelight.driver.android.c, v6.e
    public void bindBytes(final int i10, final byte[] bArr) {
        this.f15979e.set(i10, new Function1<g, Unit>() { // from class: app.cash.sqldelight.driver.android.AndroidQuery.bindBytes.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(g gVar) {
                invoke2(gVar);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull g it) {
                Intrinsics.checkNotNullParameter(it, "it");
                byte[] bArr2 = bArr;
                if (bArr2 == null) {
                    it.bindNull(i10 + 1);
                } else {
                    it.bindBlob(i10 + 1, bArr2);
                }
            }
        });
    }

    @Override // app.cash.sqldelight.driver.android.c, v6.e
    public void bindDouble(final int i10, final Double d10) {
        this.f15979e.set(i10, new Function1<g, Unit>() { // from class: app.cash.sqldelight.driver.android.AndroidQuery.bindDouble.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(g gVar) {
                invoke2(gVar);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull g it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Double d11 = d10;
                if (d11 == null) {
                    it.bindNull(i10 + 1);
                } else {
                    it.bindDouble(i10 + 1, d11.doubleValue());
                }
            }
        });
    }

    @Override // app.cash.sqldelight.driver.android.c, v6.e
    public void bindLong(final int i10, final Long l10) {
        this.f15979e.set(i10, new Function1<g, Unit>() { // from class: app.cash.sqldelight.driver.android.AndroidQuery.bindLong.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(g gVar) {
                invoke2(gVar);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull g it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Long l11 = l10;
                if (l11 == null) {
                    it.bindNull(i10 + 1);
                } else {
                    it.bindLong(i10 + 1, l11.longValue());
                }
            }
        });
    }

    @Override // app.cash.sqldelight.driver.android.c, v6.e
    public void bindString(final int i10, final String str) {
        this.f15979e.set(i10, new Function1<g, Unit>() { // from class: app.cash.sqldelight.driver.android.AndroidQuery.bindString.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(g gVar) {
                invoke2(gVar);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull g it) {
                Intrinsics.checkNotNullParameter(it, "it");
                String str2 = str;
                if (str2 == null) {
                    it.bindNull(i10 + 1);
                } else {
                    it.bindString(i10 + 1, str2);
                }
            }
        });
    }

    @Override // f6.h
    public void bindTo(@NotNull g statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        for (Function1 function1 : this.f15979e) {
            Intrinsics.checkNotNull(function1);
            function1.invoke(statement);
        }
    }

    @Override // app.cash.sqldelight.driver.android.c
    public void close() {
    }

    @Override // app.cash.sqldelight.driver.android.c
    public /* bridge */ /* synthetic */ long execute() {
        return ((Number) m3813execute()).longValue();
    }

    @Override // app.cash.sqldelight.driver.android.c
    public <R> R executeQuery(@NotNull Function1<? super v6.c, ? extends v6.b> mapper) throws IllegalAccessException, IOException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Cursor cursorQuery = this.f15976b.query(this);
        try {
            R r10 = (R) mapper.invoke(new a(cursorQuery, this.f15978d)).getValue();
            kotlin.io.b.closeFinally(cursorQuery, null);
            return r10;
        } finally {
        }
    }

    @Override // f6.h
    public int getArgCount() {
        return this.f15977c;
    }

    @Override // f6.h
    @NotNull
    public String getSql() {
        return this.f15975a;
    }

    @NotNull
    public String toString() {
        return getSql();
    }

    @NotNull
    /* JADX INFO: renamed from: execute, reason: collision with other method in class */
    public Void m3813execute() {
        throw new UnsupportedOperationException();
    }
}
