package io.adjoe.core.net;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class sd extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LogTag f26565a = f7.f26062d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd(Context context) {
        super(context, "adjoe.db", (SQLiteDatabase.CursorFactory) null, 23);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        db2.execSQL("CREATE TABLE IF NOT EXISTS AppActivityLog (package_name VARCHAR(255), start BIGINT, stop BIGINT, is_partner_app INTEGER, is_sending INTEGER DEFAULT 0, transaction_id VARCHAR(36), updated_at BIGINT DEFAULT 0, CONSTRAINT app_activity_log_primary_key PRIMARY KEY (package_name, start))");
        db2.execSQL("CREATE TABLE IF NOT EXISTS PartnerApp (package_name VARCHAR(255) PRIMARY KEY, install_clicked BIGINT, installed INTEGER, hide_engagement_notif INTEGER DEFAULT 0 NOT NULL, click_uuid VARCHAR(255), view_uuid VARCHAR(255), creative_set_uuid VARCHAR(255), targeting_group_uuid VARCHAR(255), click_url VARCHAR(255), view_url VARCHAR(255), campaign_uuid VARCHAR(255), usage BIGINT DEFAULT 0, last_reward_time BIGINT DEFAULT 0,app_name VARCHAR(255),installed_at BIGINT,campaign_type VARCHAR(255), post_install_reward_coins INTEGER DEFAULT 0 NOT NULL)");
        db2.execSQL("CREATE TABLE IF NOT EXISTS RewardLevel (level INTEGER, package_name VARCHAR(255), seconds BIGINT, value BIGINT, currency VARCHAR(255), CONSTRAINT reward_level_primary_key PRIMARY KEY (level, package_name), FOREIGN KEY (package_name) REFERENCES PartnerApp)");
        db2.execSQL("CREATE TABLE IF NOT EXISTS AppList (package_name VARCHAR(255) PRIMARY KEY, installed_at BIGINT, flags INTEGER, seconds_sum BIGINT)");
        db2.execSQL("CREATE TABLE IF NOT EXISTS PartnerAppIcon (package_name VARCHAR(255) PRIMARY KEY, image_data BLOB )");
        db2.execSQL("CREATE TABLE IF NOT EXISTS AppLaunchActivity (package_name VARCHAR(255) NOT NULL,activity_name VARCHAR(512) NOT NULL,PRIMARY KEY (package_name, activity_name))");
        db2.execSQL("CREATE TABLE IF NOT EXISTS AppSignature (package_name VARCHAR(255) PRIMARY KEY, signature VARCHAR(255))");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase db2, int i10, int i11) {
        Intrinsics.checkNotNullParameter(db2, "db");
        try {
            db2.execSQL("DROP TABLE IF EXISTS AppActivityLog");
            db2.execSQL("DROP TABLE IF EXISTS PartnerApp");
            db2.execSQL("DROP TABLE IF EXISTS RewardLevel");
            db2.execSQL("DROP TABLE IF EXISTS UsageStatsHistory");
            db2.execSQL("DROP TABLE IF EXISTS AppList");
            db2.execSQL("DROP TABLE IF EXISTS PartnerAppIcon");
            db2.execSQL("DROP TABLE IF EXISTS AppLaunchActivity");
            db2.execSQL("CREATE TABLE IF NOT EXISTS AppActivityLog (package_name VARCHAR(255), start BIGINT, stop BIGINT, is_partner_app INTEGER, is_sending INTEGER DEFAULT 0, transaction_id VARCHAR(36), updated_at BIGINT DEFAULT 0, CONSTRAINT app_activity_log_primary_key PRIMARY KEY (package_name, start))");
            db2.execSQL("CREATE TABLE IF NOT EXISTS PartnerApp (package_name VARCHAR(255) PRIMARY KEY, install_clicked BIGINT, installed INTEGER, hide_engagement_notif INTEGER DEFAULT 0 NOT NULL, click_uuid VARCHAR(255), view_uuid VARCHAR(255), creative_set_uuid VARCHAR(255), targeting_group_uuid VARCHAR(255), click_url VARCHAR(255), view_url VARCHAR(255), campaign_uuid VARCHAR(255), usage BIGINT DEFAULT 0, last_reward_time BIGINT DEFAULT 0,app_name VARCHAR(255),installed_at BIGINT,campaign_type VARCHAR(255), post_install_reward_coins INTEGER DEFAULT 0 NOT NULL)");
            db2.execSQL("CREATE TABLE IF NOT EXISTS RewardLevel (level INTEGER, package_name VARCHAR(255), seconds BIGINT, value BIGINT, currency VARCHAR(255), CONSTRAINT reward_level_primary_key PRIMARY KEY (level, package_name), FOREIGN KEY (package_name) REFERENCES PartnerApp)");
            db2.execSQL("CREATE TABLE IF NOT EXISTS AppList (package_name VARCHAR(255) PRIMARY KEY, installed_at BIGINT, flags INTEGER, seconds_sum BIGINT)");
            db2.execSQL("CREATE TABLE IF NOT EXISTS PartnerAppIcon (package_name VARCHAR(255) PRIMARY KEY, image_data BLOB )");
            db2.execSQL("CREATE TABLE IF NOT EXISTS AppLaunchActivity (package_name VARCHAR(255) NOT NULL,activity_name VARCHAR(512) NOT NULL,PRIMARY KEY (package_name, activity_name))");
            db2.execSQL("CREATE TABLE IF NOT EXISTS AppSignature (package_name VARCHAR(255) PRIMARY KEY, signature VARCHAR(255))");
            ((JoeLogger) e7.f26033a.getValue()).trace("Successfully Downgraded DB from " + i10 + " to " + i11).withTag(f26565a).log();
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Exception in DB downgrade"), new LogTag[]{f26565a}, e10);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase db2, int i10, int i11) {
        int i12;
        Intrinsics.checkNotNullParameter(db2, "db");
        if (i10 < 2) {
            db2.execSQL("DROP TABLE IF EXISTS RewardLevel");
            db2.execSQL("CREATE TABLE IF NOT EXISTS RewardLevel (level INTEGER, package_name VARCHAR(255), seconds BIGINT, value BIGINT, currency VARCHAR(255), CONSTRAINT reward_level_primary_key PRIMARY KEY (level, package_name), FOREIGN KEY (package_name) REFERENCES AppActivityLog)");
        }
        if (i10 < 3) {
            db2.execSQL("ALTER TABLE PartnerApp ADD COLUMN ad_format VARCHAR(255) DEFAULT 'offerwall'");
        }
        if (i10 < 4) {
            db2.execSQL("DROP TABLE IF EXISTS RewardLevel");
            db2.execSQL("CREATE TABLE IF NOT EXISTS RewardLevel (level INTEGER, package_name VARCHAR(255), seconds BIGINT, value BIGINT, currency VARCHAR(255), ad_format VARCHAR(100), CONSTRAINT reward_level_primary_key PRIMARY KEY (level, package_name, ad_format), FOREIGN KEY (package_name) REFERENCES AppActivityLog)");
        }
        if (i10 < 5) {
            db2.execSQL("ALTER TABLE PartnerApp ADD COLUMN creative_set_uuid VARCHAR(255)");
            db2.execSQL("ALTER TABLE PartnerApp ADD COLUMN targeting_group_uuid VARCHAR(255)");
            db2.execSQL("ALTER TABLE PartnerApp ADD COLUMN click_url VARCHAR(255)");
            db2.execSQL("ALTER TABLE PartnerApp ADD COLUMN view_url VARCHAR(255)");
            db2.execSQL("ALTER TABLE PartnerApp ADD COLUMN campaign_uuid VARCHAR(255)");
        }
        if (i10 < 6) {
            db2.execSQL("ALTER TABLE AppActivityLog ADD COLUMN is_sending INTEGER DEFAULT 0");
        }
        if (i10 >= 7) {
            i12 = 0;
        } else if (db2.inTransaction()) {
            ((JoeLogger) e7.f26033a.getValue()).warn("migrateSchema called with pending transaction").withTag(f26565a).log();
            i12 = 0;
        } else {
            String str = "_RewardLevel_" + i10 + "_old";
            String str2 = "_RewardLevel_" + i10 + "_old";
            kotlin.i iVar = e7.f26033a;
            JoeLogger.Log logDebug = ((JoeLogger) iVar.getValue()).debug("migrating table RewardLevel with columns *");
            LogTag logTag = f26565a;
            logDebug.withTag(logTag).log();
            ((JoeLogger) iVar.getValue()).debug("using migration table " + str2).withTag(logTag).log();
            ((JoeLogger) iVar.getValue()).debug("disabling FK constraints").withTag(logTag).log();
            db2.setForeignKeyConstraintsEnabled(false);
            try {
                try {
                    ((JoeLogger) iVar.getValue()).debug("starting transaction").withTag(logTag).log();
                    db2.beginTransaction();
                    ((JoeLogger) iVar.getValue()).debug("backing up old table").withTag(logTag).log();
                    db2.execSQL("CREATE TABLE " + str + " AS SELECT * FROM RewardLevel");
                    ((JoeLogger) iVar.getValue()).debug("creating migration table with new schema").withTag(logTag).log();
                    db2.execSQL("CREATE TABLE " + str2 + " (level INTEGER, package_name VARCHAR(255), seconds BIGINT, value BIGINT, currency VARCHAR(255), ad_format VARCHAR(100), CONSTRAINT reward_level_primary_key PRIMARY KEY (level, package_name, ad_format), FOREIGN KEY (package_name) REFERENCES PartnerApp)");
                    ((JoeLogger) iVar.getValue()).debug("inserting data into migration table").withTag(logTag).log();
                    db2.execSQL("INSERT INTO " + str2 + " SELECT * FROM RewardLevel;");
                    ((JoeLogger) iVar.getValue()).debug("dropping old table").withTag(logTag).log();
                    db2.execSQL("DROP TABLE RewardLevel");
                    ((JoeLogger) iVar.getValue()).debug("renaming migration table").withTag(logTag).log();
                    db2.execSQL("ALTER TABLE " + str2 + " RENAME TO RewardLevel;");
                    db2.setTransactionSuccessful();
                    ((JoeLogger) iVar.getValue()).debug("ending transaction").withTag(logTag).log();
                    db2.endTransaction();
                    db2.setForeignKeyConstraintsEnabled(true);
                    ((JoeLogger) iVar.getValue()).debug("enabled FK constraints").withTag(logTag).log();
                } catch (SQLException e10) {
                    kotlin.i iVar2 = e7.f26033a;
                    JoeLogger.Log logError = ((JoeLogger) iVar2.getValue()).error("migration failed: " + e10);
                    LogTag logTag2 = f26565a;
                    logError.withTag(logTag2).withError(e10).log();
                    ((JoeLogger) iVar2.getValue()).debug("ending transaction").withTag(logTag2).log();
                    db2.endTransaction();
                    db2.setForeignKeyConstraintsEnabled(true);
                    ((JoeLogger) iVar2.getValue()).debug("enabled FK constraints").withTag(logTag2).log();
                }
                i12 = 0;
            } catch (Throwable th2) {
                kotlin.i iVar3 = e7.f26033a;
                JoeLogger.Log logDebug2 = ((JoeLogger) iVar3.getValue()).debug("ending transaction");
                LogTag logTag3 = f26565a;
                logDebug2.withTag(logTag3).log();
                db2.endTransaction();
                db2.setForeignKeyConstraintsEnabled(true);
                ((JoeLogger) iVar3.getValue()).debug("enabled FK constraints").withTag(logTag3).log();
                throw th2;
            }
        }
        if (i10 < 8) {
            db2.delete("RewardLevel", "ad_format != 'offerwall'", new String[i12]);
            db2.delete("PartnerApp", "ad_format != 'offerwall'", new String[i12]);
        }
        if (i10 < 9) {
            db2.execSQL("ALTER TABLE PartnerApp ADD COLUMN app_name VARCHAR(255)");
            db2.execSQL("ALTER TABLE PartnerApp ADD COLUMN installed_at BIGINT");
        }
        if (i10 < 10) {
            db2.execSQL("DROP TABLE RewardLevel");
            db2.execSQL("CREATE TABLE IF NOT EXISTS RewardLevel (level INTEGER, package_name VARCHAR(255), seconds BIGINT, value BIGINT, currency VARCHAR(255), CONSTRAINT reward_level_primary_key PRIMARY KEY (level, package_name), FOREIGN KEY (package_name) REFERENCES PartnerApp)");
        }
        if (i10 < 11) {
            try {
                db2.execSQL("ALTER TABLE PartnerApp ADD COLUMN app_name VARCHAR(255)");
                db2.execSQL("ALTER TABLE PartnerApp ADD COLUMN installed_at BIGINT");
            } catch (SQLiteException e11) {
                String message = e11.getMessage();
                Intrinsics.checkNotNull(message);
                if (!kotlin.text.z.startsWith$default(message, "duplicate column name: app_name", false, 2, null)) {
                    throw e11;
                }
            }
        }
        if (i10 < 14) {
            db2.execSQL("CREATE TABLE IF NOT EXISTS PartnerAppIcon (package_name VARCHAR(255) PRIMARY KEY, image_data BLOB )");
        }
        if (i10 < 15) {
            db2.execSQL("DROP TABLE IF EXISTS UsageStatsHistory");
            db2.execSQL("CREATE TABLE IF NOT EXISTS AppList (package_name VARCHAR(255) PRIMARY KEY, installed_at BIGINT, flags INTEGER, seconds_sum BIGINT)");
        }
        if (i10 < 16) {
            db2.execSQL("CREATE TABLE IF NOT EXISTS PartnerAppIcon (package_name VARCHAR(255) PRIMARY KEY, image_data BLOB )");
            db2.execSQL("DROP TABLE IF EXISTS UsageStatsHistory");
            db2.execSQL("CREATE TABLE IF NOT EXISTS AppList (package_name VARCHAR(255) PRIMARY KEY, installed_at BIGINT, flags INTEGER, seconds_sum BIGINT)");
        }
        if (i10 < 17) {
            db2.execSQL("CREATE TABLE IF NOT EXISTS AppLaunchActivity (package_name VARCHAR(255) NOT NULL,activity_name VARCHAR(512) NOT NULL,PRIMARY KEY (package_name, activity_name))");
        }
        if (i10 < 18) {
            db2.execSQL("ALTER TABLE AppActivityLog ADD COLUMN transaction_id VARCHAR(36)");
            db2.execSQL("ALTER TABLE AppActivityLog ADD COLUMN updated_at BIGINT DEFAULT 0");
            db2.execSQL("ALTER TABLE PartnerApp ADD COLUMN post_install_reward_coins INTEGER DEFAULT 0 NOT NULL");
        }
        if (i10 < 19) {
            db2.execSQL("DROP TABLE IF EXISTS AppActivityLog");
            db2.execSQL("CREATE TABLE IF NOT EXISTS AppActivityLog (package_name VARCHAR(255), start BIGINT, stop BIGINT, is_partner_app INTEGER, is_sending INTEGER DEFAULT 0, transaction_id VARCHAR(36), updated_at BIGINT DEFAULT 0, CONSTRAINT app_activity_log_primary_key PRIMARY KEY (package_name, start))");
            db2.execSQL("CREATE TABLE IF NOT EXISTS AppLaunchActivity (package_name VARCHAR(255) NOT NULL,activity_name VARCHAR(512) NOT NULL,PRIMARY KEY (package_name, activity_name))");
        }
        if (i10 < 20) {
            try {
                db2.execSQL("ALTER TABLE PartnerApp ADD COLUMN post_install_reward_coins INTEGER DEFAULT 0 NOT NULL");
            } catch (Exception unused) {
                ((JoeLogger) e7.f26033a.getValue()).warn("Column already exists").withTag(f26565a).log();
            }
        }
        if (i10 < 21) {
            db2.execSQL("ALTER TABLE PartnerApp ADD COLUMN hide_engagement_notif INTEGER DEFAULT 0 NOT NULL");
        }
        if (i10 < 22) {
            db2.execSQL("ALTER TABLE PartnerApp ADD COLUMN campaign_type VARCHAR(255)");
        }
        if (i10 < 23) {
            db2.execSQL("CREATE TABLE IF NOT EXISTS AppSignature (package_name VARCHAR(255) PRIMARY KEY, signature VARCHAR(255))");
        }
    }
}
