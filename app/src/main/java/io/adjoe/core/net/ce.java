package io.adjoe.core.net;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.internal.NativeProtocol;
import com.tapjoy.TapjoyConstants;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class ce extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fe f25966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Collection f25967b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce(fe feVar, Collection collection) {
        super(0);
        this.f25966a = feVar;
        this.f25967b = collection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SQLiteDatabase writableDatabase = ((sd) this.f25966a.f26098a.getValue()).getWritableDatabase();
        writableDatabase.beginTransaction();
        for (g7 g7Var : this.f25967b) {
            ContentValues contentValues = new ContentValues(14);
            contentValues.put("package_name", g7Var.f26121a);
            contentValues.put("install_clicked", Long.valueOf(g7Var.f26124d));
            contentValues.put(TapjoyConstants.TJC_INSTALLED, Boolean.valueOf(g7Var.f26125e));
            contentValues.put("click_uuid", g7Var.f26126f);
            contentValues.put("view_uuid", g7Var.f26127g);
            contentValues.put("creative_set_uuid", g7Var.f26128h);
            contentValues.put("targeting_group_uuid", g7Var.f26129i);
            contentValues.put("click_url", g7Var.f26130j);
            contentValues.put("view_url", g7Var.f26131k);
            contentValues.put("campaign_uuid", g7Var.f26132l);
            contentValues.put("usage", Long.valueOf(g7Var.f26133m));
            contentValues.put("last_reward_time", Long.valueOf(g7Var.f26134n));
            contentValues.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, g7Var.f26122b);
            contentValues.put("installed_at", Long.valueOf(g7Var.f26135o));
            contentValues.put("post_install_reward_coins", Integer.valueOf(g7Var.f26136p));
            contentValues.put("hide_engagement_notif", Boolean.valueOf(g7Var.f26137q));
            contentValues.put("campaign_type", g7Var.f26123c);
            if (writableDatabase.insertWithOnConflict("PartnerApp", null, contentValues, 4) == -1) {
                writableDatabase.update("PartnerApp", contentValues, "package_name = ?", new String[]{g7Var.f26121a});
            }
        }
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
        return Unit.INSTANCE;
    }
}
