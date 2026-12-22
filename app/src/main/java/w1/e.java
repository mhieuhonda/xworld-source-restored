package w1;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.google.common.net.HttpHeaders;
import java.util.ArrayList;
import java.util.Locale;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import w1.b;
import w1.k;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final int ACTIVITY_HEIGHT_ADJUSTABLE = 1;
    public static final int ACTIVITY_HEIGHT_DEFAULT = 0;
    public static final int ACTIVITY_HEIGHT_FIXED = 2;
    public static final int CLOSE_BUTTON_POSITION_DEFAULT = 0;
    public static final int CLOSE_BUTTON_POSITION_END = 2;
    public static final int CLOSE_BUTTON_POSITION_START = 1;
    public static final int COLOR_SCHEME_DARK = 2;
    public static final int COLOR_SCHEME_LIGHT = 1;
    public static final int COLOR_SCHEME_SYSTEM = 0;
    public static final String EXTRA_ACTION_BUTTON_BUNDLE = "android.support.customtabs.extra.ACTION_BUTTON_BUNDLE";
    public static final String EXTRA_ACTIVITY_HEIGHT_RESIZE_BEHAVIOR = "androidx.browser.customtabs.extra.ACTIVITY_HEIGHT_RESIZE_BEHAVIOR";
    public static final String EXTRA_CLOSE_BUTTON_ICON = "android.support.customtabs.extra.CLOSE_BUTTON_ICON";
    public static final String EXTRA_CLOSE_BUTTON_POSITION = "androidx.browser.customtabs.extra.CLOSE_BUTTON_POSITION";
    public static final String EXTRA_COLOR_SCHEME = "androidx.browser.customtabs.extra.COLOR_SCHEME";
    public static final String EXTRA_COLOR_SCHEME_PARAMS = "androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS";

    @Deprecated
    public static final String EXTRA_DEFAULT_SHARE_MENU_ITEM = "android.support.customtabs.extra.SHARE_MENU_ITEM";
    public static final String EXTRA_DISABLE_BACKGROUND_INTERACTION = "androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION";
    public static final String EXTRA_DISABLE_BOOKMARKS_BUTTON = "org.chromium.chrome.browser.customtabs.EXTRA_DISABLE_STAR_BUTTON";
    public static final String EXTRA_DISABLE_DOWNLOAD_BUTTON = "org.chromium.chrome.browser.customtabs.EXTRA_DISABLE_DOWNLOAD_BUTTON";
    public static final String EXTRA_ENABLE_INSTANT_APPS = "android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS";
    public static final String EXTRA_ENABLE_URLBAR_HIDING = "android.support.customtabs.extra.ENABLE_URLBAR_HIDING";
    public static final String EXTRA_EXIT_ANIMATION_BUNDLE = "android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE";
    public static final String EXTRA_INITIAL_ACTIVITY_HEIGHT_PX = "androidx.browser.customtabs.extra.INITIAL_ACTIVITY_HEIGHT_PX";
    public static final String EXTRA_MENU_ITEMS = "android.support.customtabs.extra.MENU_ITEMS";
    public static final String EXTRA_NAVIGATION_BAR_COLOR = "androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR";
    public static final String EXTRA_NAVIGATION_BAR_DIVIDER_COLOR = "androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR";
    public static final String EXTRA_REMOTEVIEWS = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS";
    public static final String EXTRA_REMOTEVIEWS_CLICKED_ID = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_CLICKED_ID";
    public static final String EXTRA_REMOTEVIEWS_PENDINGINTENT = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_PENDINGINTENT";
    public static final String EXTRA_REMOTEVIEWS_VIEW_IDS = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_VIEW_IDS";
    public static final String EXTRA_SECONDARY_TOOLBAR_COLOR = "android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR";
    public static final String EXTRA_SECONDARY_TOOLBAR_SWIPE_UP_GESTURE = "androidx.browser.customtabs.extra.SECONDARY_TOOLBAR_SWIPE_UP_GESTURE";
    public static final String EXTRA_SEND_TO_EXTERNAL_DEFAULT_HANDLER = "android.support.customtabs.extra.SEND_TO_EXTERNAL_HANDLER";
    public static final String EXTRA_SESSION = "android.support.customtabs.extra.SESSION";
    public static final String EXTRA_SESSION_ID = "android.support.customtabs.extra.SESSION_ID";
    public static final String EXTRA_SHARE_STATE = "androidx.browser.customtabs.extra.SHARE_STATE";
    public static final String EXTRA_TINT_ACTION_BUTTON = "android.support.customtabs.extra.TINT_ACTION_BUTTON";
    public static final String EXTRA_TITLE_VISIBILITY_STATE = "android.support.customtabs.extra.TITLE_VISIBILITY";
    public static final String EXTRA_TOOLBAR_COLOR = "android.support.customtabs.extra.TOOLBAR_COLOR";
    public static final String EXTRA_TOOLBAR_CORNER_RADIUS_DP = "androidx.browser.customtabs.extra.TOOLBAR_CORNER_RADIUS_DP";
    public static final String EXTRA_TOOLBAR_ITEMS = "android.support.customtabs.extra.TOOLBAR_ITEMS";
    public static final String EXTRA_TRANSLATE_LANGUAGE_TAG = "androidx.browser.customtabs.extra.TRANSLATE_LANGUAGE_TAG";
    public static final String KEY_DESCRIPTION = "android.support.customtabs.customaction.DESCRIPTION";
    public static final String KEY_ICON = "android.support.customtabs.customaction.ICON";
    public static final String KEY_ID = "android.support.customtabs.customaction.ID";
    public static final String KEY_MENU_ITEM_TITLE = "android.support.customtabs.customaction.MENU_ITEM_TITLE";
    public static final String KEY_PENDING_INTENT = "android.support.customtabs.customaction.PENDING_INTENT";
    public static final int NO_TITLE = 0;
    public static final int SHARE_STATE_DEFAULT = 0;
    public static final int SHARE_STATE_OFF = 2;
    public static final int SHARE_STATE_ON = 1;
    public static final int SHOW_PAGE_TITLE = 1;
    public static final int TOOLBAR_ACTION_BUTTON_ID = 0;

    @NonNull
    public final Intent intent;
    public final Bundle startAnimationBundle;

    public static class a {
        public static Locale a(Intent intent) {
            String stringExtra = intent.getStringExtra(e.EXTRA_TRANSLATE_LANGUAGE_TAG);
            if (stringExtra != null) {
                return Locale.forLanguageTag(stringExtra);
            }
            return null;
        }

        public static void b(Intent intent, Locale locale) {
            intent.putExtra(e.EXTRA_TRANSLATE_LANGUAGE_TAG, locale.toLanguageTag());
        }
    }

    public static class b {
        public static ActivityOptions a() {
            return ActivityOptions.makeBasic();
        }
    }

    public static class c {
        public static String a() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    public static class d {
        public static void a(ActivityOptions activityOptions, boolean z10) {
            activityOptions.setShareIdentityEnabled(z10);
        }
    }

    public e(Intent intent, Bundle bundle) {
        this.intent = intent;
        this.startAnimationBundle = bundle;
    }

    public static Locale a(Intent intent) {
        return a.a(intent);
    }

    public static int getActivityResizeBehavior(@NonNull Intent intent) {
        return intent.getIntExtra(EXTRA_ACTIVITY_HEIGHT_RESIZE_BEHAVIOR, 0);
    }

    public static int getCloseButtonPosition(@NonNull Intent intent) {
        return intent.getIntExtra(EXTRA_CLOSE_BUTTON_POSITION, 0);
    }

    @NonNull
    public static w1.b getColorSchemeParams(@NonNull Intent intent, int i10) {
        Bundle bundle;
        if (i10 < 0 || i10 > 2 || i10 == 0) {
            throw new IllegalArgumentException("Invalid colorScheme: " + i10);
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return w1.b.a(null);
        }
        w1.b bVarA = w1.b.a(extras);
        SparseArray sparseParcelableArray = extras.getSparseParcelableArray(EXTRA_COLOR_SCHEME_PARAMS);
        return (sparseParcelableArray == null || (bundle = (Bundle) sparseParcelableArray.get(i10)) == null) ? bVarA : w1.b.a(bundle).c(bVarA);
    }

    public static int getInitialActivityHeightPx(@NonNull Intent intent) {
        return intent.getIntExtra(EXTRA_INITIAL_ACTIVITY_HEIGHT_PX, 0);
    }

    public static int getMaxToolbarItems() {
        return 5;
    }

    public static PendingIntent getSecondaryToolbarSwipeUpGesture(@NonNull Intent intent) {
        return (PendingIntent) intent.getParcelableExtra(EXTRA_SECONDARY_TOOLBAR_SWIPE_UP_GESTURE);
    }

    public static int getToolbarCornerRadiusDp(@NonNull Intent intent) {
        return intent.getIntExtra(EXTRA_TOOLBAR_CORNER_RADIUS_DP, 16);
    }

    public static Locale getTranslateLocale(@NonNull Intent intent) {
        if (Build.VERSION.SDK_INT >= 24) {
            return a(intent);
        }
        return null;
    }

    public static boolean isBackgroundInteractionEnabled(@NonNull Intent intent) {
        return !intent.getBooleanExtra(EXTRA_DISABLE_BACKGROUND_INTERACTION, false);
    }

    public static boolean isBookmarksButtonEnabled(@NonNull Intent intent) {
        return !intent.getBooleanExtra(EXTRA_DISABLE_BOOKMARKS_BUTTON, false);
    }

    public static boolean isDownloadButtonEnabled(@NonNull Intent intent) {
        return !intent.getBooleanExtra(EXTRA_DISABLE_DOWNLOAD_BUTTON, false);
    }

    public static boolean isSendToExternalDefaultHandlerEnabled(@NonNull Intent intent) {
        return intent.getBooleanExtra(EXTRA_SEND_TO_EXTERNAL_DEFAULT_HANDLER, false);
    }

    @NonNull
    public static Intent setAlwaysUseBrowserUI(Intent intent) {
        if (intent == null) {
            intent = new Intent("android.intent.action.VIEW");
        }
        intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
        intent.putExtra("android.support.customtabs.extra.user_opt_out", true);
        return intent;
    }

    public static boolean shouldAlwaysUseBrowserUI(@NonNull Intent intent) {
        return intent.getBooleanExtra("android.support.customtabs.extra.user_opt_out", false) && (intent.getFlags() & SQLiteDatabase.CREATE_IF_NECESSARY) != 0;
    }

    public void launchUrl(@NonNull Context context, @NonNull Uri uri) {
        this.intent.setData(uri);
        ContextCompat.startActivity(context, this.intent, this.startAnimationBundle);
    }

    /* JADX INFO: renamed from: w1.e$e, reason: collision with other inner class name */
    public static final class C0699e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList f47269c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ActivityOptions f47270d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ArrayList f47271e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SparseArray f47272f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Bundle f47273g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f47276j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Intent f47267a = new Intent("android.intent.action.VIEW");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b.a f47268b = new b.a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f47274h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f47275i = true;

        public C0699e() {
        }

        public final void a() {
            String strA = c.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            Bundle bundleExtra = this.f47267a.hasExtra("com.android.browser.headers") ? this.f47267a.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (bundleExtra.containsKey(HttpHeaders.ACCEPT_LANGUAGE)) {
                return;
            }
            bundleExtra.putString(HttpHeaders.ACCEPT_LANGUAGE, strA);
            this.f47267a.putExtra("com.android.browser.headers", bundleExtra);
        }

        @NonNull
        @Deprecated
        public C0699e addDefaultShareMenuItem() {
            setShareState(1);
            return this;
        }

        @NonNull
        public C0699e addMenuItem(@NonNull String str, @NonNull PendingIntent pendingIntent) {
            if (this.f47269c == null) {
                this.f47269c = new ArrayList();
            }
            Bundle bundle = new Bundle();
            bundle.putString(e.KEY_MENU_ITEM_TITLE, str);
            bundle.putParcelable(e.KEY_PENDING_INTENT, pendingIntent);
            this.f47269c.add(bundle);
            return this;
        }

        @NonNull
        @Deprecated
        public C0699e addToolbarItem(int i10, @NonNull Bitmap bitmap, @NonNull String str, @NonNull PendingIntent pendingIntent) throws IllegalStateException {
            if (this.f47271e == null) {
                this.f47271e = new ArrayList();
            }
            if (this.f47271e.size() >= 5) {
                throw new IllegalStateException("Exceeded maximum toolbar item count of 5");
            }
            Bundle bundle = new Bundle();
            bundle.putInt(e.KEY_ID, i10);
            bundle.putParcelable(e.KEY_ICON, bitmap);
            bundle.putString(e.KEY_DESCRIPTION, str);
            bundle.putParcelable(e.KEY_PENDING_INTENT, pendingIntent);
            this.f47271e.add(bundle);
            return this;
        }

        public final void b(Locale locale) {
            a.b(this.f47267a, locale);
        }

        @NonNull
        public e build() {
            if (!this.f47267a.hasExtra(e.EXTRA_SESSION)) {
                c(null, null);
            }
            ArrayList<? extends Parcelable> arrayList = this.f47269c;
            if (arrayList != null) {
                this.f47267a.putParcelableArrayListExtra(e.EXTRA_MENU_ITEMS, arrayList);
            }
            ArrayList<? extends Parcelable> arrayList2 = this.f47271e;
            if (arrayList2 != null) {
                this.f47267a.putParcelableArrayListExtra(e.EXTRA_TOOLBAR_ITEMS, arrayList2);
            }
            this.f47267a.putExtra(e.EXTRA_ENABLE_INSTANT_APPS, this.f47275i);
            this.f47267a.putExtras(this.f47268b.build().b());
            Bundle bundle = this.f47273g;
            if (bundle != null) {
                this.f47267a.putExtras(bundle);
            }
            if (this.f47272f != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray(e.EXTRA_COLOR_SCHEME_PARAMS, this.f47272f);
                this.f47267a.putExtras(bundle2);
            }
            this.f47267a.putExtra(e.EXTRA_SHARE_STATE, this.f47274h);
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 24) {
                a();
            }
            if (i10 >= 34) {
                d();
            }
            ActivityOptions activityOptions = this.f47270d;
            return new e(this.f47267a, activityOptions != null ? activityOptions.toBundle() : null);
        }

        public final void c(IBinder iBinder, PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            androidx.core.app.g.putBinder(bundle, e.EXTRA_SESSION, iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable(e.EXTRA_SESSION_ID, pendingIntent);
            }
            this.f47267a.putExtras(bundle);
        }

        public final void d() {
            if (this.f47270d == null) {
                this.f47270d = b.a();
            }
            d.a(this.f47270d, this.f47276j);
        }

        @NonNull
        @Deprecated
        public C0699e enableUrlBarHiding() {
            this.f47267a.putExtra(e.EXTRA_ENABLE_URLBAR_HIDING, true);
            return this;
        }

        @NonNull
        public C0699e setActionButton(@NonNull Bitmap bitmap, @NonNull String str, @NonNull PendingIntent pendingIntent, boolean z10) {
            Bundle bundle = new Bundle();
            bundle.putInt(e.KEY_ID, 0);
            bundle.putParcelable(e.KEY_ICON, bitmap);
            bundle.putString(e.KEY_DESCRIPTION, str);
            bundle.putParcelable(e.KEY_PENDING_INTENT, pendingIntent);
            this.f47267a.putExtra(e.EXTRA_ACTION_BUTTON_BUNDLE, bundle);
            this.f47267a.putExtra(e.EXTRA_TINT_ACTION_BUTTON, z10);
            return this;
        }

        @NonNull
        public C0699e setBackgroundInteractionEnabled(boolean z10) {
            this.f47267a.putExtra(e.EXTRA_DISABLE_BACKGROUND_INTERACTION, !z10);
            return this;
        }

        @NonNull
        public C0699e setBookmarksButtonEnabled(boolean z10) {
            this.f47267a.putExtra(e.EXTRA_DISABLE_BOOKMARKS_BUTTON, !z10);
            return this;
        }

        @NonNull
        public C0699e setCloseButtonIcon(@NonNull Bitmap bitmap) {
            this.f47267a.putExtra(e.EXTRA_CLOSE_BUTTON_ICON, bitmap);
            return this;
        }

        @NonNull
        public C0699e setCloseButtonPosition(int i10) {
            if (i10 < 0 || i10 > 2) {
                throw new IllegalArgumentException("Invalid value for the position argument");
            }
            this.f47267a.putExtra(e.EXTRA_CLOSE_BUTTON_POSITION, i10);
            return this;
        }

        @NonNull
        public C0699e setColorScheme(int i10) {
            if (i10 < 0 || i10 > 2) {
                throw new IllegalArgumentException("Invalid value for the colorScheme argument");
            }
            this.f47267a.putExtra(e.EXTRA_COLOR_SCHEME, i10);
            return this;
        }

        @NonNull
        public C0699e setColorSchemeParams(int i10, @NonNull w1.b bVar) {
            if (i10 < 0 || i10 > 2 || i10 == 0) {
                throw new IllegalArgumentException("Invalid colorScheme: " + i10);
            }
            if (this.f47272f == null) {
                this.f47272f = new SparseArray();
            }
            this.f47272f.put(i10, bVar.b());
            return this;
        }

        @NonNull
        public C0699e setDefaultColorSchemeParams(@NonNull w1.b bVar) {
            this.f47273g = bVar.b();
            return this;
        }

        @NonNull
        @Deprecated
        public C0699e setDefaultShareMenuItemEnabled(boolean z10) {
            if (z10) {
                setShareState(1);
                return this;
            }
            setShareState(2);
            return this;
        }

        @NonNull
        public C0699e setDownloadButtonEnabled(boolean z10) {
            this.f47267a.putExtra(e.EXTRA_DISABLE_DOWNLOAD_BUTTON, !z10);
            return this;
        }

        @NonNull
        public C0699e setExitAnimations(@NonNull Context context, int i10, int i11) {
            this.f47267a.putExtra(e.EXTRA_EXIT_ANIMATION_BUNDLE, androidx.core.app.c.makeCustomAnimation(context, i10, i11).toBundle());
            return this;
        }

        @NonNull
        public C0699e setInitialActivityHeightPx(int i10, int i11) {
            if (i10 <= 0) {
                throw new IllegalArgumentException("Invalid value for the initialHeightPx argument");
            }
            if (i11 < 0 || i11 > 2) {
                throw new IllegalArgumentException("Invalid value for the activityHeightResizeBehavior argument");
            }
            this.f47267a.putExtra(e.EXTRA_INITIAL_ACTIVITY_HEIGHT_PX, i10);
            this.f47267a.putExtra(e.EXTRA_ACTIVITY_HEIGHT_RESIZE_BEHAVIOR, i11);
            return this;
        }

        @NonNull
        public C0699e setInstantAppsEnabled(boolean z10) {
            this.f47275i = z10;
            return this;
        }

        @NonNull
        @Deprecated
        public C0699e setNavigationBarColor(int i10) {
            this.f47268b.setNavigationBarColor(i10);
            return this;
        }

        @NonNull
        @Deprecated
        public C0699e setNavigationBarDividerColor(int i10) {
            this.f47268b.setNavigationBarDividerColor(i10);
            return this;
        }

        @NonNull
        public C0699e setPendingSession(@NonNull k.d dVar) {
            c(null, dVar.b());
            return this;
        }

        @NonNull
        @Deprecated
        public C0699e setSecondaryToolbarColor(int i10) {
            this.f47268b.setSecondaryToolbarColor(i10);
            return this;
        }

        @NonNull
        public C0699e setSecondaryToolbarSwipeUpGesture(PendingIntent pendingIntent) {
            this.f47267a.putExtra(e.EXTRA_SECONDARY_TOOLBAR_SWIPE_UP_GESTURE, pendingIntent);
            return this;
        }

        @NonNull
        public C0699e setSecondaryToolbarViews(@NonNull RemoteViews remoteViews, int[] iArr, PendingIntent pendingIntent) {
            this.f47267a.putExtra(e.EXTRA_REMOTEVIEWS, remoteViews);
            this.f47267a.putExtra(e.EXTRA_REMOTEVIEWS_VIEW_IDS, iArr);
            this.f47267a.putExtra(e.EXTRA_REMOTEVIEWS_PENDINGINTENT, pendingIntent);
            return this;
        }

        @NonNull
        public C0699e setSendToExternalDefaultHandlerEnabled(boolean z10) {
            this.f47267a.putExtra(e.EXTRA_SEND_TO_EXTERNAL_DEFAULT_HANDLER, z10);
            return this;
        }

        @NonNull
        public C0699e setSession(@NonNull k kVar) {
            this.f47267a.setPackage(kVar.g().getPackageName());
            c(kVar.f(), kVar.h());
            return this;
        }

        @NonNull
        public C0699e setShareIdentityEnabled(boolean z10) {
            this.f47276j = z10;
            return this;
        }

        @NonNull
        public C0699e setShareState(int i10) {
            if (i10 < 0 || i10 > 2) {
                throw new IllegalArgumentException("Invalid value for the shareState argument");
            }
            this.f47274h = i10;
            if (i10 == 1) {
                this.f47267a.putExtra(e.EXTRA_DEFAULT_SHARE_MENU_ITEM, true);
                return this;
            }
            if (i10 == 2) {
                this.f47267a.putExtra(e.EXTRA_DEFAULT_SHARE_MENU_ITEM, false);
                return this;
            }
            this.f47267a.removeExtra(e.EXTRA_DEFAULT_SHARE_MENU_ITEM);
            return this;
        }

        @NonNull
        public C0699e setShowTitle(boolean z10) {
            this.f47267a.putExtra(e.EXTRA_TITLE_VISIBILITY_STATE, z10 ? 1 : 0);
            return this;
        }

        @NonNull
        public C0699e setStartAnimations(@NonNull Context context, int i10, int i11) {
            this.f47270d = ActivityOptions.makeCustomAnimation(context, i10, i11);
            return this;
        }

        @NonNull
        @Deprecated
        public C0699e setToolbarColor(int i10) {
            this.f47268b.setToolbarColor(i10);
            return this;
        }

        @NonNull
        public C0699e setToolbarCornerRadiusDp(int i10) {
            if (i10 < 0 || i10 > 16) {
                throw new IllegalArgumentException("Invalid value for the cornerRadiusDp argument");
            }
            this.f47267a.putExtra(e.EXTRA_TOOLBAR_CORNER_RADIUS_DP, i10);
            return this;
        }

        @NonNull
        public C0699e setTranslateLocale(@NonNull Locale locale) {
            if (Build.VERSION.SDK_INT >= 24) {
                b(locale);
            }
            return this;
        }

        @NonNull
        public C0699e setUrlBarHidingEnabled(boolean z10) {
            this.f47267a.putExtra(e.EXTRA_ENABLE_URLBAR_HIDING, z10);
            return this;
        }

        @NonNull
        public C0699e setInitialActivityHeightPx(int i10) {
            return setInitialActivityHeightPx(i10, 0);
        }

        public C0699e(k kVar) {
            if (kVar != null) {
                setSession(kVar);
            }
        }

        @NonNull
        public C0699e setActionButton(@NonNull Bitmap bitmap, @NonNull String str, @NonNull PendingIntent pendingIntent) {
            return setActionButton(bitmap, str, pendingIntent, false);
        }
    }
}
