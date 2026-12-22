package io.adjoe.core.net;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class be extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fe f25912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap f25913b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be(fe feVar, HashMap map) {
        super(0);
        this.f25912a = feVar;
        this.f25913b = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SQLiteDatabase writableDatabase = ((sd) this.f25912a.f26098a.getValue()).getWritableDatabase();
        for (Map.Entry entry : this.f25913b.entrySet()) {
            ContentValues contentValues = new ContentValues(2);
            contentValues.put("package_name", (String) entry.getKey());
            contentValues.put("image_data", (byte[]) entry.getValue());
            writableDatabase.beginTransaction();
            if (writableDatabase.insertWithOnConflict("PartnerAppIcon", null, contentValues, 4) == -1) {
                writableDatabase.update("PartnerAppIcon", contentValues, "package_name = ?", new String[]{entry.getKey()});
            }
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
        }
        return Unit.INSTANCE;
    }
}
