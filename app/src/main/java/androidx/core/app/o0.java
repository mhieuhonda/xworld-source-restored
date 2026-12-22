package androidx.core.app;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Iterator;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f12322a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f12323b;

    public interface a {
        Intent getSupportParentActivityIntent();
    }

    public o0(Context context) {
        this.f12323b = context;
    }

    @NonNull
    public static o0 create(@NonNull Context context) {
        return new o0(context);
    }

    @Deprecated
    public static o0 from(Context context) {
        return create(context);
    }

    @NonNull
    public o0 addNextIntent(@NonNull Intent intent) {
        this.f12322a.add(intent);
        return this;
    }

    @NonNull
    public o0 addNextIntentWithParentStack(@NonNull Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.f12323b.getPackageManager());
        }
        if (component != null) {
            addParentStack(component);
        }
        addNextIntent(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public o0 addParentStack(@NonNull Activity activity) {
        Intent supportParentActivityIntent = activity instanceof a ? ((a) activity).getSupportParentActivityIntent() : null;
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = p.getParentActivityIntent(activity);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(this.f12323b.getPackageManager());
            }
            addParentStack(component);
            addNextIntent(supportParentActivityIntent);
        }
        return this;
    }

    public Intent editIntentAt(int i10) {
        return (Intent) this.f12322a.get(i10);
    }

    @Deprecated
    public Intent getIntent(int i10) {
        return editIntentAt(i10);
    }

    public int getIntentCount() {
        return this.f12322a.size();
    }

    @NonNull
    public Intent[] getIntents() {
        int size = this.f12322a.size();
        Intent[] intentArr = new Intent[size];
        if (size != 0) {
            intentArr[0] = new Intent((Intent) this.f12322a.get(0)).addFlags(268484608);
            for (int i10 = 1; i10 < size; i10++) {
                intentArr[i10] = new Intent((Intent) this.f12322a.get(i10));
            }
        }
        return intentArr;
    }

    public PendingIntent getPendingIntent(int i10, int i11) {
        return getPendingIntent(i10, i11, null);
    }

    @Override // java.lang.Iterable
    @NonNull
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f12322a.iterator();
    }

    public void startActivities() {
        startActivities(null);
    }

    public PendingIntent getPendingIntent(int i10, int i11, Bundle bundle) {
        if (this.f12322a.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot getPendingIntent");
        }
        Intent[] intentArr = (Intent[]) this.f12322a.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        return PendingIntent.getActivities(this.f12323b, i10, intentArr, i11, bundle);
    }

    public void startActivities(Bundle bundle) {
        if (this.f12322a.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f12322a.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (ContextCompat.startActivities(this.f12323b, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
        this.f12323b.startActivity(intent);
    }

    @NonNull
    public o0 addParentStack(@NonNull Class<?> cls) {
        return addParentStack(new ComponentName(this.f12323b, cls));
    }

    @NonNull
    public o0 addParentStack(@NonNull ComponentName componentName) {
        int size = this.f12322a.size();
        try {
            Intent parentActivityIntent = p.getParentActivityIntent(this.f12323b, componentName);
            while (parentActivityIntent != null) {
                this.f12322a.add(size, parentActivityIntent);
                parentActivityIntent = p.getParentActivityIntent(this.f12323b, parentActivityIntent.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e10);
        }
    }
}
