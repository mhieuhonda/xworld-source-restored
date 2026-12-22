package pro.xworld.app;

import android.content.Context;
import android.text.TextUtils;
import java.util.UUID;
import pro.xworld.app.utils.v2;
import pro.xworld.app.utils.w1;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static b f38014d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f38015a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile long f38016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f38017c;

    public b(Context context) {
        this.f38017c = context.getApplicationContext();
    }

    public static b getInstance(Context context) {
        synchronized (b.class) {
            try {
                if (f38014d == null) {
                    f38014d = new b(context.getApplicationContext());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f38014d;
    }

    public boolean checkNeedBackupWallet() {
        v2 v2Var = v2.INSTANCE;
        return ((v2Var.getNormalInstance().contains(v2.WALLET_BACKUP2GOOGLE) && v2Var.getNormalInstance().getBoolean(v2.WALLET_BACKUP2GOOGLE)) || getLocalBackup()) ? false : true;
    }

    public boolean checkNeedRecoveryWallet() {
        String userFingerData = getUserFingerData();
        String userCipherIvData = getUserCipherIvData();
        if (!TextUtils.isEmpty(userFingerData) && !TextUtils.isEmpty(userCipherIvData)) {
            return false;
        }
        String str = "store_local_password_" + getUserId();
        v2 v2Var = v2.INSTANCE;
        if (v2Var.getH5Instance().contains(str)) {
            return TextUtils.isEmpty(v2Var.getH5Instance().getString(str, ""));
        }
        return true;
    }

    public void clearUserData() {
        if (w1.contains(this.f38017c, "user_id")) {
            w1.remove(this.f38017c, "user_id");
        }
        if (w1.contains(this.f38017c, v2.USER_SECRET)) {
            w1.remove(this.f38017c, v2.USER_SECRET);
        }
        if (w1.contains(this.f38017c, v2.USER_LOGIN)) {
            w1.remove(this.f38017c, v2.USER_LOGIN);
        }
        if (w1.contains(this.f38017c, v2.USER_ICON)) {
            w1.remove(this.f38017c, v2.USER_ICON);
        }
        if (w1.contains(this.f38017c, v2.USER_NAME)) {
            w1.remove(this.f38017c, v2.USER_NAME);
        }
        this.f38016b = 0L;
        v2 v2Var = v2.INSTANCE;
        v2Var.getUserInstance().remove("user_id");
        v2Var.getUserInstance().remove(v2.USER_SECRET);
        v2Var.getUserInstance().remove(v2.USER_LOGIN);
        v2Var.getUserInstance().remove(v2.USER_ICON);
        v2Var.getUserInstance().remove(v2.USER_NAME);
    }

    public String getAdvertiserId() {
        return w1.getString(this.f38017c, "advertiser_id", "");
    }

    public String getAfStatus() {
        return w1.getString(this.f38017c, "deep_link_af_status", "");
    }

    public String getDeeplinkId() {
        return w1.getString(this.f38017c, "deep_link_offer_id", "");
    }

    public String getDeeplinkProId() {
        return w1.getString(this.f38017c, "deep_link_product_id", "");
    }

    public String getDid() {
        String string;
        String string2 = w1.getString(this.f38017c, v8.a.DID_PREFIX, null);
        if (!TextUtils.isEmpty(string2)) {
            return string2;
        }
        synchronized (this.f38015a) {
            string = UUID.randomUUID().toString();
            setDid(string);
        }
        return string;
    }

    public boolean getLocalBackup() {
        String str = "local_backup_" + getUserId();
        v2 v2Var = v2.INSTANCE;
        if (v2Var.getH5Instance().contains(str)) {
            return v2Var.getH5Instance().getBoolean(str, false);
        }
        return false;
    }

    public String getUserCipherIvData() {
        return w1.getString(this.f38017c, "key_cipher_iv_" + getUserId(), null);
    }

    public int getUserCreateAtUtc() {
        return w1.getInt(this.f38017c, "user_create_at_utc", 0);
    }

    public String getUserFingerData() {
        return w1.getString(this.f38017c, "key_fingerprint_" + getUserId(), null);
    }

    public String getUserIcon() {
        return v2.INSTANCE.getUserInstance().getString(v2.USER_ICON, null);
    }

    public long getUserId() {
        if (this.f38016b > 0) {
            return this.f38016b;
        }
        this.f38016b = v2.INSTANCE.getUserInstance().getLong("user_id", 0L);
        return this.f38016b;
    }

    public String getUserLogin() {
        return v2.INSTANCE.getUserInstance().getString(v2.USER_LOGIN, null);
    }

    public String getUserName() {
        return v2.INSTANCE.getUserInstance().getString(v2.USER_NAME, null);
    }

    public String getUserSecret() {
        return v2.INSTANCE.getUserInstance().getString(v2.USER_SECRET, null);
    }

    public String getUserWalletAddress() {
        return w1.getString(this.f38017c, "user_address", null);
    }

    public int getWalletCreateGuideUtc(long j10) {
        return w1.getInt(this.f38017c, "wallet_create_guide_utc_" + j10, 0);
    }

    public boolean isLogined() {
        return getUserId() > 0;
    }

    public void migrateUserData() {
        if (w1.contains(this.f38017c, "user_id")) {
            long j10 = w1.getLong(this.f38017c, "user_id", 0L);
            if (j10 > 0) {
                v2.INSTANCE.getUserInstance().put("user_id", j10);
            }
            w1.remove(this.f38017c, "user_id");
        }
        if (w1.contains(this.f38017c, v2.USER_SECRET)) {
            String string = w1.getString(this.f38017c, v2.USER_SECRET, null);
            if (!TextUtils.isEmpty(string)) {
                v2.INSTANCE.getUserInstance().put(v2.USER_SECRET, string);
            }
            w1.remove(this.f38017c, v2.USER_SECRET);
        }
        if (w1.contains(this.f38017c, v2.USER_LOGIN)) {
            String string2 = w1.getString(this.f38017c, v2.USER_LOGIN, null);
            if (!TextUtils.isEmpty(string2)) {
                v2.INSTANCE.getUserInstance().put(v2.USER_LOGIN, string2);
            }
            w1.remove(this.f38017c, v2.USER_LOGIN);
        }
        if (w1.contains(this.f38017c, v2.USER_ICON)) {
            String string3 = w1.getString(this.f38017c, v2.USER_ICON, null);
            if (!TextUtils.isEmpty(string3)) {
                v2.INSTANCE.getUserInstance().put(v2.USER_ICON, string3);
            }
            w1.remove(this.f38017c, v2.USER_ICON);
        }
        if (w1.contains(this.f38017c, v2.USER_NAME)) {
            String string4 = w1.getString(this.f38017c, v2.USER_NAME, null);
            if (!TextUtils.isEmpty(string4)) {
                v2.INSTANCE.getUserInstance().put(v2.USER_NAME, string4);
            }
            w1.remove(this.f38017c, v2.USER_NAME);
        }
    }

    public void setAdvertiserId(String str) {
        w1.putString(this.f38017c, "advertiser_id", str);
    }

    public void setAfStatus(String str) {
        w1.putString(this.f38017c, "deep_link_af_status", str);
    }

    public void setDeeplinkId(String str) {
        w1.putString(this.f38017c, "deep_link_offer_id", str);
    }

    public void setDeeplinkProId(String str) {
        w1.putString(this.f38017c, "deep_link_product_id", str);
    }

    public void setDid(String str) {
        w1.putString(this.f38017c, v8.a.DID_PREFIX, str);
    }

    public void setUserCipherIvData(String str) {
        w1.putString(this.f38017c, "key_cipher_iv_" + getUserId(), str);
    }

    public void setUserCreateAtUtc(int i10) {
        w1.putInt(this.f38017c, "user_create_at_utc", i10);
    }

    public void setUserFingerData(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        w1.putString(this.f38017c, "key_fingerprint_" + getUserId(), str);
    }

    public void setUserIcon(String str) {
        v2.INSTANCE.getUserInstance().put(v2.USER_ICON, str);
    }

    public void setUserId(long j10) {
        this.f38016b = j10;
        v2.INSTANCE.getUserInstance().put("user_id", j10);
        ln.a.getInstance().setUserIdentifier(j10 + "");
    }

    public void setUserLogin(String str) {
        v2.INSTANCE.getUserInstance().put(v2.USER_LOGIN, str);
    }

    public void setUserName(String str) {
        v2.INSTANCE.getUserInstance().put(v2.USER_NAME, str);
    }

    public void setUserSecret(String str) {
        v2.INSTANCE.getUserInstance().put(v2.USER_SECRET, str);
    }

    public void setUserWalletAddress(String str) {
        if (TextUtils.isEmpty(str) || !str.equalsIgnoreCase(getUserWalletAddress())) {
            w1.putString(this.f38017c, "user_address", str);
        }
    }

    public void setWalletCreateGuideShow(long j10) {
        w1.putInt(this.f38017c, "wallet_create_guide_utc_" + j10, (int) (System.currentTimeMillis() / 1000));
    }
}
