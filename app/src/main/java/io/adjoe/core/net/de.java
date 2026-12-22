package io.adjoe.core.net;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class de extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fe f26003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f26004b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de(fe feVar, ArrayList arrayList) {
        super(0);
        this.f26003a = feVar;
        this.f26004b = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SQLiteDatabase writableDatabase = ((sd) this.f26003a.f26098a.getValue()).getWritableDatabase();
        writableDatabase.beginTransaction();
        for (gd gdVar : this.f26004b) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(FirebaseAnalytics.Param.LEVEL, Integer.valueOf(gdVar.f26142a));
            contentValues.put("package_name", gdVar.f26143b);
            contentValues.put("seconds", Long.valueOf(gdVar.f26144c));
            contentValues.put("value", Long.valueOf(gdVar.f26145d));
            contentValues.put(FirebaseAnalytics.Param.CURRENCY, gdVar.f26146e);
            if (writableDatabase.insertWithOnConflict("RewardLevel", null, contentValues, 4) == -1) {
                String str = gdVar.f26143b;
                Intrinsics.checkNotNullExpressionValue(str, "getPackageName(...)");
                writableDatabase.update("RewardLevel", contentValues, "package_name = ? AND level = ?", new String[]{str, String.valueOf(gdVar.f26142a)});
            }
        }
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
        return Unit.INSTANCE;
    }
}
