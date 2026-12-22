package io.adjoe.core.net;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.reown.android.push.notifications.PushMessagingService;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class yd extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fe f26760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Collection f26761b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd(fe feVar, Collection collection) {
        super(0);
        this.f26760a = feVar;
        this.f26761b = collection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SQLiteDatabase writableDatabase = ((sd) this.f26760a.f26098a.getValue()).getWritableDatabase();
        writableDatabase.beginTransaction();
        for (h0 h0Var : this.f26761b) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("package_name", h0Var.f26153a);
            contentValues.put("installed_at", Long.valueOf(h0Var.f26154b));
            contentValues.put(PushMessagingService.KEY_FLAGS, Integer.valueOf(h0Var.f26155c));
            contentValues.put("seconds_sum", Long.valueOf(h0Var.f26156d));
            if (writableDatabase.insertWithOnConflict("AppList", null, contentValues, 4) == -1) {
                writableDatabase.update("AppList", contentValues, "package_name = ?", new String[]{h0Var.f26153a});
            }
        }
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
        return Unit.INSTANCE;
    }
}
