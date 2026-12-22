package io.adjoe.core.net;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class ae extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fe f25859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f25860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f25861c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae(fe feVar, String str, String str2) {
        super(0);
        this.f25859a = feVar;
        this.f25860b = str;
        this.f25861c = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SQLiteDatabase writableDatabase = ((sd) this.f25859a.f26098a.getValue()).getWritableDatabase();
        ContentValues contentValues = new ContentValues(2);
        contentValues.put("package_name", this.f25860b);
        contentValues.put("signature", this.f25861c);
        Intrinsics.checkNotNull(writableDatabase);
        String str = this.f25860b;
        writableDatabase.beginTransaction();
        try {
            if (writableDatabase.insertWithOnConflict("AppSignature", null, contentValues, 4) == -1) {
                writableDatabase.update("AppSignature", contentValues, "package_name = ?", new String[]{str});
            }
            Unit unit = Unit.INSTANCE;
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
            return unit;
        } catch (Throwable th2) {
            writableDatabase.endTransaction();
            throw th2;
        }
    }
}
