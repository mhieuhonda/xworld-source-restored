package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteStatement;
import f6.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends e implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SQLiteStatement f15177b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@NotNull SQLiteStatement delegate) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f15177b = delegate;
    }

    @Override // f6.i
    public void execute() {
        this.f15177b.execute();
    }

    @Override // f6.i
    public long executeInsert() {
        return this.f15177b.executeInsert();
    }

    @Override // f6.i
    public int executeUpdateDelete() {
        return this.f15177b.executeUpdateDelete();
    }

    @Override // f6.i
    public long simpleQueryForLong() {
        return this.f15177b.simpleQueryForLong();
    }

    @Override // f6.i
    public String simpleQueryForString() {
        return this.f15177b.simpleQueryForString();
    }
}
