package f6;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface i extends g {
    @Override // f6.g
    /* synthetic */ void bindBlob(int i10, @NotNull byte[] bArr);

    @Override // f6.g
    /* synthetic */ void bindDouble(int i10, double d10);

    @Override // f6.g
    /* synthetic */ void bindLong(int i10, long j10);

    @Override // f6.g
    /* synthetic */ void bindNull(int i10);

    @Override // f6.g
    /* synthetic */ void bindString(int i10, @NotNull String str);

    @Override // f6.g
    /* synthetic */ void clearBindings();

    void execute();

    long executeInsert();

    int executeUpdateDelete();

    long simpleQueryForLong();

    String simpleQueryForString();
}
