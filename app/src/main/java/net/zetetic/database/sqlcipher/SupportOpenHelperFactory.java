package net.zetetic.database.sqlcipher;

import androidx.annotation.NonNull;
import f6.f;

/* JADX INFO: loaded from: classes7.dex */
public class SupportOpenHelperFactory implements f.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f33913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SQLiteDatabaseHook f33914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f33915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33916d;

    public SupportOpenHelperFactory(byte[] bArr) {
        this(bArr, null, false);
    }

    @Override // f6.f.c
    @NonNull
    public f create(@NonNull f.b bVar) {
        int i10 = this.f33916d;
        return i10 == -1 ? new SupportHelper(bVar, this.f33913a, this.f33914b, this.f33915c) : new SupportHelper(bVar, this.f33913a, this.f33914b, this.f33915c, i10);
    }

    public SupportOpenHelperFactory(byte[] bArr, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z10) {
        this(bArr, sQLiteDatabaseHook, z10, -1);
    }

    public SupportOpenHelperFactory(byte[] bArr, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z10, int i10) {
        this.f33913a = bArr;
        this.f33914b = sQLiteDatabaseHook;
        this.f33915c = z10;
        this.f33916d = i10;
    }
}
