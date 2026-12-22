package g;

import android.content.SharedPreferences;
import tech.sud.base.utils.Utils;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public static a f24921Sudif;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final SharedPreferences f24922Suddo = Utils.getApp().getSharedPreferences("sudmgp_local_file_encrypt_key", 0);

    public static a Suddo() {
        if (f24921Sudif == null) {
            synchronized (a.class) {
                try {
                    if (f24921Sudif == null) {
                        f24921Sudif = new a();
                    }
                } finally {
                }
            }
        }
        return f24921Sudif;
    }
}
