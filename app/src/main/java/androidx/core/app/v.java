package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.content.LocusId;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.core.R$color;
import androidx.core.R$dimen;
import androidx.core.R$drawable;
import androidx.core.R$id;
import androidx.core.R$layout;
import androidx.core.R$string;
import androidx.core.app.k0;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.bolts.AppLinks;
import com.facebook.share.internal.ShareConstants;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class v {
    public static final int BADGE_ICON_LARGE = 2;
    public static final int BADGE_ICON_NONE = 0;
    public static final int BADGE_ICON_SMALL = 1;
    public static final String CATEGORY_ALARM = "alarm";
    public static final String CATEGORY_CALL = "call";
    public static final String CATEGORY_EMAIL = "email";
    public static final String CATEGORY_ERROR = "err";
    public static final String CATEGORY_EVENT = "event";
    public static final String CATEGORY_LOCATION_SHARING = "location_sharing";
    public static final String CATEGORY_MESSAGE = "msg";
    public static final String CATEGORY_MISSED_CALL = "missed_call";
    public static final String CATEGORY_NAVIGATION = "navigation";
    public static final String CATEGORY_PROGRESS = "progress";
    public static final String CATEGORY_PROMO = "promo";
    public static final String CATEGORY_RECOMMENDATION = "recommendation";
    public static final String CATEGORY_REMINDER = "reminder";
    public static final String CATEGORY_SERVICE = "service";
    public static final String CATEGORY_SOCIAL = "social";
    public static final String CATEGORY_STATUS = "status";
    public static final String CATEGORY_STOPWATCH = "stopwatch";
    public static final String CATEGORY_SYSTEM = "sys";
    public static final String CATEGORY_TRANSPORT = "transport";
    public static final String CATEGORY_WORKOUT = "workout";
    public static final int COLOR_DEFAULT = 0;
    public static final int DEFAULT_ALL = -1;
    public static final int DEFAULT_LIGHTS = 4;
    public static final int DEFAULT_SOUND = 1;
    public static final int DEFAULT_VIBRATE = 2;

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_ANSWER_COLOR = "android.answerColor";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_ANSWER_INTENT = "android.answerIntent";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_AUDIO_CONTENTS_URI = "android.audioContents";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_BACKGROUND_IMAGE_URI = "android.backgroundImageUri";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_BIG_TEXT = "android.bigText";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_CALL_IS_VIDEO = "android.callIsVideo";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_CALL_PERSON = "android.callPerson";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_CALL_PERSON_COMPAT = "android.callPersonCompat";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_CALL_TYPE = "android.callType";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_CHANNEL_GROUP_ID = "android.intent.extra.CHANNEL_GROUP_ID";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_CHANNEL_ID = "android.intent.extra.CHANNEL_ID";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_CHRONOMETER_COUNT_DOWN = "android.chronometerCountDown";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_COLORIZED = "android.colorized";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_COMPACT_ACTIONS = "android.compactActions";
    public static final String EXTRA_COMPAT_TEMPLATE = "androidx.core.app.extra.COMPAT_TEMPLATE";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_CONVERSATION_TITLE = "android.conversationTitle";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_DECLINE_COLOR = "android.declineColor";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_DECLINE_INTENT = "android.declineIntent";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_HANG_UP_INTENT = "android.hangUpIntent";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_HIDDEN_CONVERSATION_TITLE = "android.hiddenConversationTitle";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_HISTORIC_MESSAGES = "android.messages.historic";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_INFO_TEXT = "android.infoText";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_IS_GROUP_CONVERSATION = "android.isGroupConversation";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_LARGE_ICON = "android.largeIcon";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_LARGE_ICON_BIG = "android.largeIcon.big";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_MEDIA_SESSION = "android.mediaSession";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_MESSAGES = "android.messages";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_MESSAGING_STYLE_USER = "android.messagingStyleUser";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_NOTIFICATION_ID = "android.intent.extra.NOTIFICATION_ID";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_NOTIFICATION_TAG = "android.intent.extra.NOTIFICATION_TAG";

    @SuppressLint({"ActionValue"})
    @Deprecated
    public static final String EXTRA_PEOPLE = "android.people";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_PEOPLE_LIST = "android.people.list";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_PICTURE = "android.picture";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_PICTURE_CONTENT_DESCRIPTION = "android.pictureContentDescription";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_PICTURE_ICON = "android.pictureIcon";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_PROGRESS = "android.progress";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_PROGRESS_INDETERMINATE = "android.progressIndeterminate";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_PROGRESS_MAX = "android.progressMax";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_REMOTE_INPUT_HISTORY = "android.remoteInputHistory";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_SELF_DISPLAY_NAME = "android.selfDisplayName";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_SHOW_BIG_PICTURE_WHEN_COLLAPSED = "android.showBigPictureWhenCollapsed";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_SHOW_CHRONOMETER = "android.showChronometer";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_SHOW_WHEN = "android.showWhen";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_SMALL_ICON = "android.icon";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_SUB_TEXT = "android.subText";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_SUMMARY_TEXT = "android.summaryText";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_TEMPLATE = "android.template";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_TEXT = "android.text";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_TEXT_LINES = "android.textLines";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_TITLE = "android.title";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_TITLE_BIG = "android.title.big";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_VERIFICATION_ICON = "android.verificationIcon";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_VERIFICATION_ICON_COMPAT = "android.verificationIconCompat";

    @SuppressLint({"ActionValue"})
    public static final String EXTRA_VERIFICATION_TEXT = "android.verificationText";
    public static final int FLAG_AUTO_CANCEL = 16;
    public static final int FLAG_BUBBLE = 4096;
    public static final int FLAG_FOREGROUND_SERVICE = 64;
    public static final int FLAG_GROUP_SUMMARY = 512;

    @Deprecated
    public static final int FLAG_HIGH_PRIORITY = 128;
    public static final int FLAG_INSISTENT = 4;
    public static final int FLAG_LOCAL_ONLY = 256;
    public static final int FLAG_NO_CLEAR = 32;
    public static final int FLAG_ONGOING_EVENT = 2;
    public static final int FLAG_ONLY_ALERT_ONCE = 8;
    public static final int FLAG_SHOW_LIGHTS = 1;
    public static final int FOREGROUND_SERVICE_DEFAULT = 0;
    public static final int FOREGROUND_SERVICE_DEFERRED = 2;
    public static final int FOREGROUND_SERVICE_IMMEDIATE = 1;
    public static final int GROUP_ALERT_ALL = 0;
    public static final int GROUP_ALERT_CHILDREN = 2;
    public static final int GROUP_ALERT_SUMMARY = 1;
    public static final String GROUP_KEY_SILENT = "silent";

    @SuppressLint({"ActionValue"})
    public static final String INTENT_CATEGORY_NOTIFICATION_PREFERENCES = "android.intent.category.NOTIFICATION_PREFERENCES";
    public static final int MAX_ACTION_BUTTONS = 3;
    public static final int PRIORITY_DEFAULT = 0;
    public static final int PRIORITY_HIGH = 1;
    public static final int PRIORITY_LOW = -1;
    public static final int PRIORITY_MAX = 2;
    public static final int PRIORITY_MIN = -2;
    public static final int STREAM_DEFAULT = -1;
    public static final int VISIBILITY_PRIVATE = 0;
    public static final int VISIBILITY_PUBLIC = 1;
    public static final int VISIBILITY_SECRET = -1;

    public static class b {
        public static final int SEMANTIC_ACTION_ARCHIVE = 5;
        public static final int SEMANTIC_ACTION_CALL = 10;
        public static final int SEMANTIC_ACTION_DELETE = 4;
        public static final int SEMANTIC_ACTION_MARK_AS_READ = 2;
        public static final int SEMANTIC_ACTION_MARK_AS_UNREAD = 3;
        public static final int SEMANTIC_ACTION_MUTE = 6;
        public static final int SEMANTIC_ACTION_NONE = 0;
        public static final int SEMANTIC_ACTION_REPLY = 1;
        public static final int SEMANTIC_ACTION_THUMBS_DOWN = 9;
        public static final int SEMANTIC_ACTION_THUMBS_UP = 8;
        public static final int SEMANTIC_ACTION_UNMUTE = 7;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bundle f12349a;
        public PendingIntent actionIntent;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public IconCompat f12350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final m0[] f12351c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final m0[] f12352d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f12353e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f12354f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f12355g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f12356h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f12357i;

        @Deprecated
        public int icon;
        public CharSequence title;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final IconCompat f12358a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final CharSequence f12359b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final PendingIntent f12360c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f12361d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final Bundle f12362e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public ArrayList f12363f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public int f12364g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public boolean f12365h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public boolean f12366i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public boolean f12367j;

            /* JADX INFO: renamed from: androidx.core.app.v$b$a$a, reason: collision with other inner class name */
            public static class C0172a {
                public static Bundle a(Notification.Action action) {
                    return action.getExtras();
                }

                public static RemoteInput[] b(Notification.Action action) {
                    return action.getRemoteInputs();
                }
            }

            /* JADX INFO: renamed from: androidx.core.app.v$b$a$b, reason: collision with other inner class name */
            public static class C0173b {
                public static Icon a(Notification.Action action) {
                    return action.getIcon();
                }
            }

            public static class c {
                public static boolean a(Notification.Action action) {
                    return action.getAllowGeneratedReplies();
                }
            }

            public static class d {
                public static int a(Notification.Action action) {
                    return action.getSemanticAction();
                }
            }

            public static class e {
                public static boolean a(Notification.Action action) {
                    return action.isContextual();
                }
            }

            public static class f {
                public static boolean a(Notification.Action action) {
                    return action.isAuthenticationRequired();
                }
            }

            public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
                this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            @NonNull
            public static a fromAndroidAction(@NonNull Notification.Action action) {
                a aVar = C0173b.a(action) != null ? new a(IconCompat.createFromIconOrNullIfZeroResId(C0173b.a(action)), action.title, action.actionIntent) : new a(action.icon, action.title, action.actionIntent);
                RemoteInput[] remoteInputArrB = C0172a.b(action);
                if (remoteInputArrB != null && remoteInputArrB.length != 0) {
                    for (RemoteInput remoteInput : remoteInputArrB) {
                        aVar.addRemoteInput(m0.c(remoteInput));
                    }
                }
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 24) {
                    aVar.f12361d = c.a(action);
                }
                if (i10 >= 28) {
                    aVar.setSemanticAction(d.a(action));
                }
                if (i10 >= 29) {
                    aVar.setContextual(e.a(action));
                }
                if (i10 >= 31) {
                    aVar.setAuthenticationRequired(f.a(action));
                }
                aVar.addExtras(C0172a.a(action));
                return aVar;
            }

            public final void a() {
                if (this.f12366i && this.f12360c == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            @NonNull
            public a addExtras(Bundle bundle) {
                if (bundle != null) {
                    this.f12362e.putAll(bundle);
                }
                return this;
            }

            @NonNull
            public a addRemoteInput(m0 m0Var) {
                if (this.f12363f == null) {
                    this.f12363f = new ArrayList();
                }
                if (m0Var != null) {
                    this.f12363f.add(m0Var);
                }
                return this;
            }

            @NonNull
            public b build() {
                a();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList<m0> arrayList3 = this.f12363f;
                if (arrayList3 != null) {
                    for (m0 m0Var : arrayList3) {
                        if (m0Var.isDataOnly()) {
                            arrayList.add(m0Var);
                        } else {
                            arrayList2.add(m0Var);
                        }
                    }
                }
                return new b(this.f12358a, this.f12359b, this.f12360c, this.f12362e, arrayList2.isEmpty() ? null : (m0[]) arrayList2.toArray(new m0[arrayList2.size()]), arrayList.isEmpty() ? null : (m0[]) arrayList.toArray(new m0[arrayList.size()]), this.f12361d, this.f12364g, this.f12365h, this.f12366i, this.f12367j);
            }

            @NonNull
            public a extend(@NonNull InterfaceC0174b interfaceC0174b) {
                interfaceC0174b.a(this);
                return this;
            }

            @NonNull
            public Bundle getExtras() {
                return this.f12362e;
            }

            @NonNull
            public a setAllowGeneratedReplies(boolean z10) {
                this.f12361d = z10;
                return this;
            }

            @NonNull
            public a setAuthenticationRequired(boolean z10) {
                this.f12367j = z10;
                return this;
            }

            @NonNull
            public a setContextual(boolean z10) {
                this.f12366i = z10;
                return this;
            }

            @NonNull
            public a setSemanticAction(int i10) {
                this.f12364g = i10;
                return this;
            }

            @NonNull
            public a setShowsUserInterface(boolean z10) {
                this.f12365h = z10;
                return this;
            }

            public a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
                this(i10 != 0 ? IconCompat.createWithResource(null, "", i10) : null, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            public a(@NonNull b bVar) {
                this(bVar.getIconCompat(), bVar.title, bVar.actionIntent, new Bundle(bVar.f12349a), bVar.getRemoteInputs(), bVar.getAllowGeneratedReplies(), bVar.getSemanticAction(), bVar.f12354f, bVar.isContextual(), bVar.isAuthenticationRequired());
            }

            public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, m0[] m0VarArr, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
                this.f12361d = true;
                this.f12365h = true;
                this.f12358a = iconCompat;
                this.f12359b = m.limitCharSequenceLength(charSequence);
                this.f12360c = pendingIntent;
                this.f12362e = bundle;
                this.f12363f = m0VarArr == null ? null : new ArrayList(Arrays.asList(m0VarArr));
                this.f12361d = z10;
                this.f12364g = i10;
                this.f12365h = z11;
                this.f12366i = z12;
                this.f12367j = z13;
            }
        }

        /* JADX INFO: renamed from: androidx.core.app.v$b$b, reason: collision with other inner class name */
        public interface InterfaceC0174b {
            a a(a aVar);
        }

        public b(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i10 != 0 ? IconCompat.createWithResource(null, "", i10) : null, charSequence, pendingIntent);
        }

        public PendingIntent getActionIntent() {
            return this.actionIntent;
        }

        public boolean getAllowGeneratedReplies() {
            return this.f12353e;
        }

        public m0[] getDataOnlyRemoteInputs() {
            return this.f12352d;
        }

        @NonNull
        public Bundle getExtras() {
            return this.f12349a;
        }

        @Deprecated
        public int getIcon() {
            return this.icon;
        }

        public IconCompat getIconCompat() {
            int i10;
            if (this.f12350b == null && (i10 = this.icon) != 0) {
                this.f12350b = IconCompat.createWithResource(null, "", i10);
            }
            return this.f12350b;
        }

        public m0[] getRemoteInputs() {
            return this.f12351c;
        }

        public int getSemanticAction() {
            return this.f12355g;
        }

        public boolean getShowsUserInterface() {
            return this.f12354f;
        }

        public CharSequence getTitle() {
            return this.title;
        }

        public boolean isAuthenticationRequired() {
            return this.f12357i;
        }

        public boolean isContextual() {
            return this.f12356h;
        }

        public b(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), (m0[]) null, (m0[]) null, true, 0, true, false, false);
        }

        public b(int i10, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, m0[] m0VarArr, m0[] m0VarArr2, boolean z10, int i11, boolean z11, boolean z12, boolean z13) {
            this(i10 != 0 ? IconCompat.createWithResource(null, "", i10) : null, charSequence, pendingIntent, bundle, m0VarArr, m0VarArr2, z10, i11, z11, z12, z13);
        }

        public b(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, m0[] m0VarArr, m0[] m0VarArr2, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
            this.f12354f = true;
            this.f12350b = iconCompat;
            if (iconCompat != null && iconCompat.getType() == 2) {
                this.icon = iconCompat.getResId();
            }
            this.title = m.limitCharSequenceLength(charSequence);
            this.actionIntent = pendingIntent;
            this.f12349a = bundle == null ? new Bundle() : bundle;
            this.f12351c = m0VarArr;
            this.f12352d = m0VarArr2;
            this.f12353e = z10;
            this.f12355g = i10;
            this.f12354f = z11;
            this.f12356h = z12;
            this.f12357i = z13;
        }
    }

    public static class c {
        public static boolean a(RemoteInput remoteInput) {
            return remoteInput.getAllowFreeFormInput();
        }

        public static CharSequence[] b(RemoteInput remoteInput) {
            return remoteInput.getChoices();
        }

        public static Bundle c(Notification.Action action) {
            return action.getExtras();
        }

        public static Bundle d(RemoteInput remoteInput) {
            return remoteInput.getExtras();
        }

        public static String e(Notification notification) {
            return notification.getGroup();
        }

        public static CharSequence f(RemoteInput remoteInput) {
            return remoteInput.getLabel();
        }

        public static RemoteInput[] g(Notification.Action action) {
            return action.getRemoteInputs();
        }

        public static String h(RemoteInput remoteInput) {
            return remoteInput.getResultKey();
        }

        public static String i(Notification notification) {
            return notification.getSortKey();
        }
    }

    public static class d {
        public static Icon a(Notification.Action action) {
            return action.getIcon();
        }
    }

    public static class e {
        public static boolean a(Notification.Action action) {
            return action.getAllowGeneratedReplies();
        }
    }

    public static class f {
        public static int a(Notification notification) {
            return notification.getBadgeIconType();
        }

        public static String b(Notification notification) {
            return notification.getChannelId();
        }

        public static int c(Notification notification) {
            return notification.getGroupAlertBehavior();
        }

        public static CharSequence d(Notification notification) {
            return notification.getSettingsText();
        }

        public static String e(Notification notification) {
            return notification.getShortcutId();
        }

        public static long f(Notification notification) {
            return notification.getTimeoutAfter();
        }
    }

    public static class g {
        public static int a(Notification.Action action) {
            return action.getSemanticAction();
        }
    }

    public static class h {
        public static boolean a(Notification notification) {
            return notification.getAllowSystemGeneratedContextualActions();
        }

        public static Notification.BubbleMetadata b(Notification notification) {
            return notification.getBubbleMetadata();
        }

        public static int c(RemoteInput remoteInput) {
            return remoteInput.getEditChoicesBeforeSending();
        }

        public static LocusId d(Notification notification) {
            return notification.getLocusId();
        }

        public static boolean e(Notification.Action action) {
            return action.isContextual();
        }
    }

    public static class i {
        public static boolean a(Notification.Action action) {
            return action.isAuthenticationRequired();
        }
    }

    public static class j extends s {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public IconCompat f12368d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public IconCompat f12369e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f12370f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public CharSequence f12371g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f12372h;

        public static class a {
            public static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        public static class b {
            public static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            public static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            public static void c(Notification.BigPictureStyle bigPictureStyle, boolean z10) {
                bigPictureStyle.showBigPictureWhenCollapsed(z10);
            }
        }

        public j() {
        }

        public static IconCompat getPictureIcon(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            Parcelable parcelable = bundle.getParcelable(v.EXTRA_PICTURE);
            return parcelable != null ? l(parcelable) : l(bundle.getParcelable(v.EXTRA_PICTURE_ICON));
        }

        public static IconCompat l(Parcelable parcelable) {
            if (parcelable == null) {
                return null;
            }
            if (parcelable instanceof Icon) {
                return IconCompat.createFromIcon((Icon) parcelable);
            }
            if (parcelable instanceof Bitmap) {
                return IconCompat.createWithBitmap((Bitmap) parcelable);
            }
            return null;
        }

        @Override // androidx.core.app.v.s
        public void apply(androidx.core.app.q qVar) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(qVar.getBuilder()).setBigContentTitle(this.f12440a);
            IconCompat iconCompat = this.f12368d;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    b.a(bigContentTitle, this.f12368d.toIcon(qVar instanceof a0 ? ((a0) qVar).c() : null));
                } else if (iconCompat.getType() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f12368d.getBitmap());
                }
            }
            if (this.f12370f) {
                if (this.f12369e == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else {
                    a.a(bigContentTitle, this.f12369e.toIcon(qVar instanceof a0 ? ((a0) qVar).c() : null));
                }
            }
            if (this.f12442c) {
                bigContentTitle.setSummaryText(this.f12441b);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                b.c(bigContentTitle, this.f12372h);
                b.b(bigContentTitle, this.f12371g);
            }
        }

        @NonNull
        public j bigLargeIcon(Bitmap bitmap) {
            this.f12369e = bitmap == null ? null : IconCompat.createWithBitmap(bitmap);
            this.f12370f = true;
            return this;
        }

        @NonNull
        public j bigPicture(Bitmap bitmap) {
            this.f12368d = bitmap == null ? null : IconCompat.createWithBitmap(bitmap);
            return this;
        }

        @Override // androidx.core.app.v.s
        public void clearCompatExtraKeys(@NonNull Bundle bundle) {
            super.clearCompatExtraKeys(bundle);
            bundle.remove(v.EXTRA_LARGE_ICON_BIG);
            bundle.remove(v.EXTRA_PICTURE);
            bundle.remove(v.EXTRA_PICTURE_ICON);
            bundle.remove(v.EXTRA_SHOW_BIG_PICTURE_WHEN_COLLAPSED);
        }

        @Override // androidx.core.app.v.s
        @NonNull
        public String getClassName() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        @Override // androidx.core.app.v.s
        public void restoreFromCompatExtras(@NonNull Bundle bundle) {
            super.restoreFromCompatExtras(bundle);
            if (bundle.containsKey(v.EXTRA_LARGE_ICON_BIG)) {
                this.f12369e = l(bundle.getParcelable(v.EXTRA_LARGE_ICON_BIG));
                this.f12370f = true;
            }
            this.f12368d = getPictureIcon(bundle);
            this.f12372h = bundle.getBoolean(v.EXTRA_SHOW_BIG_PICTURE_WHEN_COLLAPSED);
        }

        @NonNull
        public j setBigContentTitle(CharSequence charSequence) {
            this.f12440a = m.limitCharSequenceLength(charSequence);
            return this;
        }

        @NonNull
        public j setContentDescription(CharSequence charSequence) {
            this.f12371g = charSequence;
            return this;
        }

        @NonNull
        public j setSummaryText(CharSequence charSequence) {
            this.f12441b = m.limitCharSequenceLength(charSequence);
            this.f12442c = true;
            return this;
        }

        @NonNull
        public j showBigPictureWhenCollapsed(boolean z10) {
            this.f12372h = z10;
            return this;
        }

        public j(m mVar) {
            setBuilder(mVar);
        }

        @NonNull
        public j bigPicture(Icon icon) {
            this.f12368d = IconCompat.createFromIcon(icon);
            return this;
        }

        @NonNull
        public j bigLargeIcon(Icon icon) {
            this.f12369e = icon == null ? null : IconCompat.createFromIcon(icon);
            this.f12370f = true;
            return this;
        }
    }

    public static class k extends s {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CharSequence f12373d;

        public k() {
        }

        @Override // androidx.core.app.v.s
        public void addCompatExtras(@NonNull Bundle bundle) {
            super.addCompatExtras(bundle);
        }

        @Override // androidx.core.app.v.s
        public void apply(androidx.core.app.q qVar) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(qVar.getBuilder()).setBigContentTitle(this.f12440a).bigText(this.f12373d);
            if (this.f12442c) {
                bigTextStyleBigText.setSummaryText(this.f12441b);
            }
        }

        @NonNull
        public k bigText(CharSequence charSequence) {
            this.f12373d = m.limitCharSequenceLength(charSequence);
            return this;
        }

        @Override // androidx.core.app.v.s
        public void clearCompatExtraKeys(@NonNull Bundle bundle) {
            super.clearCompatExtraKeys(bundle);
            bundle.remove(v.EXTRA_BIG_TEXT);
        }

        @Override // androidx.core.app.v.s
        @NonNull
        public String getClassName() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        @Override // androidx.core.app.v.s
        public void restoreFromCompatExtras(@NonNull Bundle bundle) {
            super.restoreFromCompatExtras(bundle);
            this.f12373d = bundle.getCharSequence(v.EXTRA_BIG_TEXT);
        }

        @NonNull
        public k setBigContentTitle(CharSequence charSequence) {
            this.f12440a = m.limitCharSequenceLength(charSequence);
            return this;
        }

        @NonNull
        public k setSummaryText(CharSequence charSequence) {
            this.f12441b = m.limitCharSequenceLength(charSequence);
            this.f12442c = true;
            return this;
        }

        public k(m mVar) {
            setBuilder(mVar);
        }
    }

    public static final class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public PendingIntent f12374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public PendingIntent f12375b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public IconCompat f12376c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12377d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12378e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f12379f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f12380g;

        public static class a {
            public static l a(Notification.BubbleMetadata bubbleMetadata) {
                if (bubbleMetadata == null || bubbleMetadata.getIntent() == null) {
                    return null;
                }
                c suppressNotification = new c(bubbleMetadata.getIntent(), IconCompat.createFromIcon(bubbleMetadata.getIcon())).setAutoExpandBubble(bubbleMetadata.getAutoExpandBubble()).setDeleteIntent(bubbleMetadata.getDeleteIntent()).setSuppressNotification(bubbleMetadata.isNotificationSuppressed());
                if (bubbleMetadata.getDesiredHeight() != 0) {
                    suppressNotification.setDesiredHeight(bubbleMetadata.getDesiredHeight());
                }
                if (bubbleMetadata.getDesiredHeightResId() != 0) {
                    suppressNotification.setDesiredHeightResId(bubbleMetadata.getDesiredHeightResId());
                }
                return suppressNotification.build();
            }

            public static Notification.BubbleMetadata b(l lVar) {
                if (lVar == null || lVar.getIntent() == null) {
                    return null;
                }
                Notification.BubbleMetadata.Builder suppressNotification = new Notification.BubbleMetadata.Builder().setIcon(lVar.getIcon().toIcon()).setIntent(lVar.getIntent()).setDeleteIntent(lVar.getDeleteIntent()).setAutoExpandBubble(lVar.getAutoExpandBubble()).setSuppressNotification(lVar.isNotificationSuppressed());
                if (lVar.getDesiredHeight() != 0) {
                    suppressNotification.setDesiredHeight(lVar.getDesiredHeight());
                }
                if (lVar.getDesiredHeightResId() != 0) {
                    suppressNotification.setDesiredHeightResId(lVar.getDesiredHeightResId());
                }
                return suppressNotification.build();
            }
        }

        public static class b {
            public static l a(Notification.BubbleMetadata bubbleMetadata) {
                if (bubbleMetadata == null) {
                    return null;
                }
                c cVar = bubbleMetadata.getShortcutId() != null ? new c(bubbleMetadata.getShortcutId()) : new c(bubbleMetadata.getIntent(), IconCompat.createFromIcon(bubbleMetadata.getIcon()));
                cVar.setAutoExpandBubble(bubbleMetadata.getAutoExpandBubble()).setDeleteIntent(bubbleMetadata.getDeleteIntent()).setSuppressNotification(bubbleMetadata.isNotificationSuppressed());
                if (bubbleMetadata.getDesiredHeight() != 0) {
                    cVar.setDesiredHeight(bubbleMetadata.getDesiredHeight());
                }
                if (bubbleMetadata.getDesiredHeightResId() != 0) {
                    cVar.setDesiredHeightResId(bubbleMetadata.getDesiredHeightResId());
                }
                return cVar.build();
            }

            public static Notification.BubbleMetadata b(l lVar) {
                if (lVar == null) {
                    return null;
                }
                Notification.BubbleMetadata.Builder builder = lVar.getShortcutId() != null ? new Notification.BubbleMetadata.Builder(lVar.getShortcutId()) : new Notification.BubbleMetadata.Builder(lVar.getIntent(), lVar.getIcon().toIcon());
                builder.setDeleteIntent(lVar.getDeleteIntent()).setAutoExpandBubble(lVar.getAutoExpandBubble()).setSuppressNotification(lVar.isNotificationSuppressed());
                if (lVar.getDesiredHeight() != 0) {
                    builder.setDesiredHeight(lVar.getDesiredHeight());
                }
                if (lVar.getDesiredHeightResId() != 0) {
                    builder.setDesiredHeightResId(lVar.getDesiredHeightResId());
                }
                return builder.build();
            }
        }

        public static final class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public PendingIntent f12381a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public IconCompat f12382b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f12383c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f12384d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f12385e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public PendingIntent f12386f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public String f12387g;

            @Deprecated
            public c() {
            }

            public final c a(int i10, boolean z10) {
                if (z10) {
                    this.f12385e = i10 | this.f12385e;
                    return this;
                }
                this.f12385e = (~i10) & this.f12385e;
                return this;
            }

            @NonNull
            public l build() {
                String str = this.f12387g;
                if (str == null && this.f12381a == null) {
                    throw new NullPointerException("Must supply pending intent or shortcut to bubble");
                }
                if (str == null && this.f12382b == null) {
                    throw new NullPointerException("Must supply an icon or shortcut for the bubble");
                }
                l lVar = new l(this.f12381a, this.f12386f, this.f12382b, this.f12383c, this.f12384d, this.f12385e, str);
                lVar.setFlags(this.f12385e);
                return lVar;
            }

            @NonNull
            public c setAutoExpandBubble(boolean z10) {
                a(1, z10);
                return this;
            }

            @NonNull
            public c setDeleteIntent(PendingIntent pendingIntent) {
                this.f12386f = pendingIntent;
                return this;
            }

            @NonNull
            public c setDesiredHeight(int i10) {
                this.f12383c = Math.max(i10, 0);
                this.f12384d = 0;
                return this;
            }

            @NonNull
            public c setDesiredHeightResId(int i10) {
                this.f12384d = i10;
                this.f12383c = 0;
                return this;
            }

            @NonNull
            public c setIcon(@NonNull IconCompat iconCompat) {
                if (this.f12387g != null) {
                    throw new IllegalStateException("Created as a shortcut bubble, cannot set an Icon. Consider using BubbleMetadata.Builder(PendingIntent,Icon) instead.");
                }
                if (iconCompat == null) {
                    throw new NullPointerException("Bubbles require non-null icon");
                }
                this.f12382b = iconCompat;
                return this;
            }

            @NonNull
            public c setIntent(@NonNull PendingIntent pendingIntent) {
                if (this.f12387g != null) {
                    throw new IllegalStateException("Created as a shortcut bubble, cannot set a PendingIntent. Consider using BubbleMetadata.Builder(PendingIntent,Icon) instead.");
                }
                if (pendingIntent == null) {
                    throw new NullPointerException("Bubble requires non-null pending intent");
                }
                this.f12381a = pendingIntent;
                return this;
            }

            @NonNull
            public c setSuppressNotification(boolean z10) {
                a(2, z10);
                return this;
            }

            public c(@NonNull String str) {
                if (TextUtils.isEmpty(str)) {
                    throw new NullPointerException("Bubble requires a non-null shortcut id");
                }
                this.f12387g = str;
            }

            public c(@NonNull PendingIntent pendingIntent, @NonNull IconCompat iconCompat) {
                if (pendingIntent == null) {
                    throw new NullPointerException("Bubble requires non-null pending intent");
                }
                if (iconCompat != null) {
                    this.f12381a = pendingIntent;
                    this.f12382b = iconCompat;
                    return;
                }
                throw new NullPointerException("Bubbles require non-null icon");
            }
        }

        public static l fromPlatform(Notification.BubbleMetadata bubbleMetadata) {
            if (bubbleMetadata == null) {
                return null;
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                return b.a(bubbleMetadata);
            }
            if (i10 == 29) {
                return a.a(bubbleMetadata);
            }
            return null;
        }

        public static Notification.BubbleMetadata toPlatform(l lVar) {
            if (lVar == null) {
                return null;
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                return b.b(lVar);
            }
            if (i10 == 29) {
                return a.b(lVar);
            }
            return null;
        }

        public boolean getAutoExpandBubble() {
            return (this.f12379f & 1) != 0;
        }

        public PendingIntent getDeleteIntent() {
            return this.f12375b;
        }

        public int getDesiredHeight() {
            return this.f12377d;
        }

        public int getDesiredHeightResId() {
            return this.f12378e;
        }

        @SuppressLint({"InvalidNullConversion"})
        public IconCompat getIcon() {
            return this.f12376c;
        }

        @SuppressLint({"InvalidNullConversion"})
        public PendingIntent getIntent() {
            return this.f12374a;
        }

        public String getShortcutId() {
            return this.f12380g;
        }

        public boolean isNotificationSuppressed() {
            return (this.f12379f & 2) != 0;
        }

        public void setFlags(int i10) {
            this.f12379f = i10;
        }

        public l(PendingIntent pendingIntent, PendingIntent pendingIntent2, IconCompat iconCompat, int i10, int i11, int i12, String str) {
            this.f12374a = pendingIntent;
            this.f12376c = iconCompat;
            this.f12377d = i10;
            this.f12378e = i11;
            this.f12375b = pendingIntent2;
            this.f12379f = i12;
            this.f12380g = str;
        }
    }

    public static class m {
        public String A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public Bundle f12388B;
        public int C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public int f12389D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public Notification f12390E;
        public RemoteViews F;
        public RemoteViews G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public RemoteViews f12391H;
        public String I;
        public int J;
        public String K;
        public t4.a L;
        public long M;
        public int N;
        public int O;
        public boolean P;
        public l Q;
        public Notification R;
        public boolean S;
        public Object T;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList f12392a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public CharSequence f12393b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f12394c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public PendingIntent f12395d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public PendingIntent f12396e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public RemoteViews f12397f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public IconCompat f12398g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public CharSequence f12399h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f12400i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f12401j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f12402k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f12403l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f12404m;
        public ArrayList<b> mActions;
        public Context mContext;

        @Deprecated
        public ArrayList<String> mPeople;

        @NonNull
        public ArrayList<k0> mPersonList;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public s f12405n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public CharSequence f12406o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public CharSequence f12407p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public CharSequence[] f12408q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f12409r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f12410s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public boolean f12411t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public String f12412u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public boolean f12413v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public String f12414w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f12415x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public boolean f12416y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public boolean f12417z;

        public static class a {
            public static AudioAttributes a(AudioAttributes.Builder builder) {
                return builder.build();
            }

            public static AudioAttributes.Builder b() {
                return new AudioAttributes.Builder();
            }

            public static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i10) {
                return builder.setContentType(i10);
            }

            public static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i10) {
                return builder.setLegacyStreamType(i10);
            }

            public static AudioAttributes.Builder e(AudioAttributes.Builder builder, int i10) {
                return builder.setUsage(i10);
            }
        }

        public static class b {
            public static Icon a(Notification notification) {
                return notification.getLargeIcon();
            }

            public static Icon b(Notification notification) {
                return notification.getSmallIcon();
            }
        }

        public static class c {
            public static RemoteViews a(Notification.Builder builder) {
                return builder.createHeadsUpContentView();
            }

            public static RemoteViews b(Notification.Builder builder) {
                return builder.createContentView();
            }

            public static RemoteViews c(Notification.Builder builder) {
                return builder.createHeadsUpContentView();
            }

            public static Notification.Builder d(Context context, Notification notification) {
                return Notification.Builder.recoverBuilder(context, notification);
            }
        }

        public m(@NonNull Context context, @NonNull Notification notification) {
            ArrayList parcelableArrayList;
            this(context, v.getChannelId(notification));
            Bundle bundle = notification.extras;
            s sVarExtractStyleFromNotification = s.extractStyleFromNotification(notification);
            setContentTitle(v.getContentTitle(notification)).setContentText(v.getContentText(notification)).setContentInfo(v.getContentInfo(notification)).setSubText(v.getSubText(notification)).setSettingsText(v.getSettingsText(notification)).setStyle(sVarExtractStyleFromNotification).setGroup(v.getGroup(notification)).setGroupSummary(v.isGroupSummary(notification)).setLocusId(v.getLocusId(notification)).setWhen(notification.when).setShowWhen(v.getShowWhen(notification)).setUsesChronometer(v.getUsesChronometer(notification)).setAutoCancel(v.getAutoCancel(notification)).setOnlyAlertOnce(v.getOnlyAlertOnce(notification)).setOngoing(v.getOngoing(notification)).setLocalOnly(v.getLocalOnly(notification)).setLargeIcon(notification.largeIcon).setBadgeIconType(v.getBadgeIconType(notification)).setCategory(v.getCategory(notification)).setBubbleMetadata(v.getBubbleMetadata(notification)).setNumber(notification.number).setTicker(notification.tickerText).setContentIntent(notification.contentIntent).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(notification.fullScreenIntent, v.b(notification)).setSound(notification.sound, notification.audioStreamType).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setDefaults(notification.defaults).setPriority(notification.priority).setColor(v.getColor(notification)).setVisibility(v.getVisibility(notification)).setPublicVersion(v.getPublicVersion(notification)).setSortKey(v.getSortKey(notification)).setTimeoutAfter(v.getTimeoutAfter(notification)).setShortcutId(v.getShortcutId(notification)).setProgress(bundle.getInt(v.EXTRA_PROGRESS_MAX), bundle.getInt(v.EXTRA_PROGRESS), bundle.getBoolean(v.EXTRA_PROGRESS_INDETERMINATE)).setAllowSystemGeneratedContextualActions(v.getAllowSystemGeneratedContextualActions(notification)).setSmallIcon(notification.icon, notification.iconLevel).addExtras(a(notification, sVarExtractStyleFromNotification));
            this.T = b.b(notification);
            Icon iconA = b.a(notification);
            if (iconA != null) {
                this.f12398g = IconCompat.createFromIcon(iconA);
            }
            Notification.Action[] actionArr = notification.actions;
            if (actionArr != null && actionArr.length != 0) {
                for (Notification.Action action : actionArr) {
                    addAction(b.a.fromAndroidAction(action).build());
                }
            }
            List<b> invisibleActions = v.getInvisibleActions(notification);
            if (!invisibleActions.isEmpty()) {
                Iterator<b> it = invisibleActions.iterator();
                while (it.hasNext()) {
                    addInvisibleAction(it.next());
                }
            }
            String[] stringArray = notification.extras.getStringArray(v.EXTRA_PEOPLE);
            if (stringArray != null && stringArray.length != 0) {
                for (String str : stringArray) {
                    addPerson(str);
                }
            }
            if (Build.VERSION.SDK_INT >= 28 && (parcelableArrayList = notification.extras.getParcelableArrayList(v.EXTRA_PEOPLE_LIST)) != null && !parcelableArrayList.isEmpty()) {
                Iterator it2 = parcelableArrayList.iterator();
                while (it2.hasNext()) {
                    addPerson(k0.fromAndroidPerson(u.a(it2.next())));
                }
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 24 && bundle.containsKey(v.EXTRA_CHRONOMETER_COUNT_DOWN)) {
                setChronometerCountDown(bundle.getBoolean(v.EXTRA_CHRONOMETER_COUNT_DOWN));
            }
            if (i10 < 26 || !bundle.containsKey(v.EXTRA_COLORIZED)) {
                return;
            }
            setColorized(bundle.getBoolean(v.EXTRA_COLORIZED));
        }

        public static Bundle a(Notification notification, s sVar) {
            if (notification.extras == null) {
                return null;
            }
            Bundle bundle = new Bundle(notification.extras);
            bundle.remove(v.EXTRA_TITLE);
            bundle.remove(v.EXTRA_TEXT);
            bundle.remove(v.EXTRA_INFO_TEXT);
            bundle.remove(v.EXTRA_SUB_TEXT);
            bundle.remove(v.EXTRA_CHANNEL_ID);
            bundle.remove(v.EXTRA_CHANNEL_GROUP_ID);
            bundle.remove(v.EXTRA_SHOW_WHEN);
            bundle.remove(v.EXTRA_PROGRESS);
            bundle.remove(v.EXTRA_PROGRESS_MAX);
            bundle.remove(v.EXTRA_PROGRESS_INDETERMINATE);
            bundle.remove(v.EXTRA_CHRONOMETER_COUNT_DOWN);
            bundle.remove(v.EXTRA_COLORIZED);
            bundle.remove(v.EXTRA_PEOPLE_LIST);
            bundle.remove(v.EXTRA_PEOPLE);
            bundle.remove("android.support.sortKey");
            bundle.remove("android.support.groupKey");
            bundle.remove("android.support.isGroupSummary");
            bundle.remove("android.support.localOnly");
            bundle.remove("android.support.actionExtras");
            Bundle bundle2 = bundle.getBundle("android.car.EXTENSIONS");
            if (bundle2 != null) {
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.remove("invisible_actions");
                bundle.putBundle("android.car.EXTENSIONS", bundle3);
            }
            if (sVar != null) {
                sVar.clearCompatExtraKeys(bundle);
            }
            return bundle;
        }

        public static CharSequence limitCharSequenceLength(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        @NonNull
        public m addAction(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this.mActions.add(new b(i10, charSequence, pendingIntent));
            return this;
        }

        @NonNull
        public m addExtras(Bundle bundle) {
            if (bundle != null) {
                Bundle bundle2 = this.f12388B;
                if (bundle2 == null) {
                    this.f12388B = new Bundle(bundle);
                    return this;
                }
                bundle2.putAll(bundle);
            }
            return this;
        }

        @NonNull
        public m addInvisibleAction(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f12392a.add(new b(i10, charSequence, pendingIntent));
            return this;
        }

        @NonNull
        @Deprecated
        public m addPerson(String str) {
            if (str != null && !str.isEmpty()) {
                this.mPeople.add(str);
            }
            return this;
        }

        public final void b(int i10, boolean z10) {
            if (z10) {
                Notification notification = this.R;
                notification.flags = i10 | notification.flags;
            } else {
                Notification notification2 = this.R;
                notification2.flags = (~i10) & notification2.flags;
            }
        }

        @NonNull
        public Notification build() {
            return new a0(this).build();
        }

        public final boolean c() {
            s sVar = this.f12405n;
            return sVar == null || !sVar.displayCustomViewInline();
        }

        @NonNull
        public m clearActions() {
            this.mActions.clear();
            return this;
        }

        @NonNull
        public m clearInvisibleActions() {
            this.f12392a.clear();
            Bundle bundle = this.f12388B.getBundle("android.car.EXTENSIONS");
            if (bundle != null) {
                Bundle bundle2 = new Bundle(bundle);
                bundle2.remove("invisible_actions");
                this.f12388B.putBundle("android.car.EXTENSIONS", bundle2);
            }
            return this;
        }

        @NonNull
        public m clearPeople() {
            this.mPersonList.clear();
            this.mPeople.clear();
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public RemoteViews createBigContentView() {
            RemoteViews remoteViewsMakeBigContentView;
            if (this.G != null && c()) {
                return this.G;
            }
            a0 a0Var = new a0(this);
            s sVar = this.f12405n;
            if (sVar != null && (remoteViewsMakeBigContentView = sVar.makeBigContentView(a0Var)) != null) {
                return remoteViewsMakeBigContentView;
            }
            Notification notificationBuild = a0Var.build();
            return Build.VERSION.SDK_INT >= 24 ? c.a(c.d(this.mContext, notificationBuild)) : notificationBuild.bigContentView;
        }

        @SuppressLint({"BuilderSetStyle"})
        public RemoteViews createContentView() {
            RemoteViews remoteViewsMakeContentView;
            if (this.F != null && c()) {
                return this.F;
            }
            a0 a0Var = new a0(this);
            s sVar = this.f12405n;
            if (sVar != null && (remoteViewsMakeContentView = sVar.makeContentView(a0Var)) != null) {
                return remoteViewsMakeContentView;
            }
            Notification notificationBuild = a0Var.build();
            return Build.VERSION.SDK_INT >= 24 ? c.b(c.d(this.mContext, notificationBuild)) : notificationBuild.contentView;
        }

        @SuppressLint({"BuilderSetStyle"})
        public RemoteViews createHeadsUpContentView() {
            RemoteViews remoteViewsMakeHeadsUpContentView;
            int i10 = Build.VERSION.SDK_INT;
            if (this.f12391H != null && c()) {
                return this.f12391H;
            }
            a0 a0Var = new a0(this);
            s sVar = this.f12405n;
            if (sVar != null && (remoteViewsMakeHeadsUpContentView = sVar.makeHeadsUpContentView(a0Var)) != null) {
                return remoteViewsMakeHeadsUpContentView;
            }
            Notification notificationBuild = a0Var.build();
            return i10 >= 24 ? c.c(c.d(this.mContext, notificationBuild)) : notificationBuild.headsUpContentView;
        }

        @NonNull
        public m extend(@NonNull p pVar) {
            pVar.a(this);
            return this;
        }

        public RemoteViews getBigContentView() {
            return this.G;
        }

        public l getBubbleMetadata() {
            return this.Q;
        }

        public int getColor() {
            return this.C;
        }

        public RemoteViews getContentView() {
            return this.F;
        }

        @NonNull
        public Bundle getExtras() {
            if (this.f12388B == null) {
                this.f12388B = new Bundle();
            }
            return this.f12388B;
        }

        public int getForegroundServiceBehavior() {
            return this.O;
        }

        public RemoteViews getHeadsUpContentView() {
            return this.f12391H;
        }

        @NonNull
        @Deprecated
        public Notification getNotification() {
            return build();
        }

        public int getPriority() {
            return this.f12401j;
        }

        public long getWhenIfShowing() {
            if (this.f12402k) {
                return this.R.when;
            }
            return 0L;
        }

        @NonNull
        public m setAllowSystemGeneratedContextualActions(boolean z10) {
            this.P = z10;
            return this;
        }

        @NonNull
        public m setAutoCancel(boolean z10) {
            b(16, z10);
            return this;
        }

        @NonNull
        public m setBadgeIconType(int i10) {
            this.J = i10;
            return this;
        }

        @NonNull
        public m setBubbleMetadata(l lVar) {
            this.Q = lVar;
            return this;
        }

        @NonNull
        public m setCategory(String str) {
            this.A = str;
            return this;
        }

        @NonNull
        public m setChannelId(@NonNull String str) {
            this.I = str;
            return this;
        }

        @NonNull
        public m setChronometerCountDown(boolean z10) {
            this.f12404m = z10;
            getExtras().putBoolean(v.EXTRA_CHRONOMETER_COUNT_DOWN, z10);
            return this;
        }

        @NonNull
        public m setColor(int i10) {
            this.C = i10;
            return this;
        }

        @NonNull
        public m setColorized(boolean z10) {
            this.f12416y = z10;
            this.f12417z = true;
            return this;
        }

        @NonNull
        public m setContent(RemoteViews remoteViews) {
            this.R.contentView = remoteViews;
            return this;
        }

        @NonNull
        public m setContentInfo(CharSequence charSequence) {
            this.f12399h = limitCharSequenceLength(charSequence);
            return this;
        }

        @NonNull
        public m setContentIntent(PendingIntent pendingIntent) {
            this.f12395d = pendingIntent;
            return this;
        }

        @NonNull
        public m setContentText(CharSequence charSequence) {
            this.f12394c = limitCharSequenceLength(charSequence);
            return this;
        }

        @NonNull
        public m setContentTitle(CharSequence charSequence) {
            this.f12393b = limitCharSequenceLength(charSequence);
            return this;
        }

        @NonNull
        public m setCustomBigContentView(RemoteViews remoteViews) {
            this.G = remoteViews;
            return this;
        }

        @NonNull
        public m setCustomContentView(RemoteViews remoteViews) {
            this.F = remoteViews;
            return this;
        }

        @NonNull
        public m setCustomHeadsUpContentView(RemoteViews remoteViews) {
            this.f12391H = remoteViews;
            return this;
        }

        @NonNull
        public m setDefaults(int i10) {
            Notification notification = this.R;
            notification.defaults = i10;
            if ((i10 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        @NonNull
        public m setDeleteIntent(PendingIntent pendingIntent) {
            this.R.deleteIntent = pendingIntent;
            return this;
        }

        @NonNull
        public m setExtras(Bundle bundle) {
            this.f12388B = bundle;
            return this;
        }

        @NonNull
        public m setForegroundServiceBehavior(int i10) {
            this.O = i10;
            return this;
        }

        @NonNull
        public m setFullScreenIntent(PendingIntent pendingIntent, boolean z10) {
            this.f12396e = pendingIntent;
            b(128, z10);
            return this;
        }

        @NonNull
        public m setGroup(String str) {
            this.f12412u = str;
            return this;
        }

        @NonNull
        public m setGroupAlertBehavior(int i10) {
            this.N = i10;
            return this;
        }

        @NonNull
        public m setGroupSummary(boolean z10) {
            this.f12413v = z10;
            return this;
        }

        @NonNull
        public m setLargeIcon(Bitmap bitmap) {
            this.f12398g = bitmap == null ? null : IconCompat.createWithBitmap(v.reduceLargeIconSize(this.mContext, bitmap));
            return this;
        }

        @NonNull
        public m setLights(int i10, int i11, int i12) {
            Notification notification = this.R;
            notification.ledARGB = i10;
            notification.ledOnMS = i11;
            notification.ledOffMS = i12;
            notification.flags = ((i11 == 0 || i12 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        @NonNull
        public m setLocalOnly(boolean z10) {
            this.f12415x = z10;
            return this;
        }

        @NonNull
        public m setLocusId(t4.a aVar) {
            this.L = aVar;
            return this;
        }

        @NonNull
        @Deprecated
        public m setNotificationSilent() {
            this.S = true;
            return this;
        }

        @NonNull
        public m setNumber(int i10) {
            this.f12400i = i10;
            return this;
        }

        @NonNull
        public m setOngoing(boolean z10) {
            b(2, z10);
            return this;
        }

        @NonNull
        public m setOnlyAlertOnce(boolean z10) {
            b(8, z10);
            return this;
        }

        @NonNull
        public m setPriority(int i10) {
            this.f12401j = i10;
            return this;
        }

        @NonNull
        public m setProgress(int i10, int i11, boolean z10) {
            this.f12409r = i10;
            this.f12410s = i11;
            this.f12411t = z10;
            return this;
        }

        @NonNull
        public m setPublicVersion(Notification notification) {
            this.f12390E = notification;
            return this;
        }

        @NonNull
        public m setRemoteInputHistory(CharSequence[] charSequenceArr) {
            this.f12408q = charSequenceArr;
            return this;
        }

        @NonNull
        public m setSettingsText(CharSequence charSequence) {
            this.f12407p = limitCharSequenceLength(charSequence);
            return this;
        }

        @NonNull
        public m setShortcutId(String str) {
            this.K = str;
            return this;
        }

        @NonNull
        public m setShowWhen(boolean z10) {
            this.f12402k = z10;
            return this;
        }

        @NonNull
        public m setSilent(boolean z10) {
            this.S = z10;
            return this;
        }

        @NonNull
        public m setSmallIcon(@NonNull IconCompat iconCompat) {
            this.T = iconCompat.toIcon(this.mContext);
            return this;
        }

        @NonNull
        public m setSortKey(String str) {
            this.f12414w = str;
            return this;
        }

        @NonNull
        public m setSound(Uri uri) {
            Notification notification = this.R;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder builderE = a.e(a.c(a.b(), 4), 5);
            this.R.audioAttributes = a.a(builderE);
            return this;
        }

        @NonNull
        public m setStyle(s sVar) {
            if (this.f12405n != sVar) {
                this.f12405n = sVar;
                if (sVar != null) {
                    sVar.setBuilder(this);
                }
            }
            return this;
        }

        @NonNull
        public m setSubText(CharSequence charSequence) {
            this.f12406o = limitCharSequenceLength(charSequence);
            return this;
        }

        @NonNull
        public m setTicker(CharSequence charSequence) {
            this.R.tickerText = limitCharSequenceLength(charSequence);
            return this;
        }

        @NonNull
        public m setTimeoutAfter(long j10) {
            this.M = j10;
            return this;
        }

        @NonNull
        public m setUsesChronometer(boolean z10) {
            this.f12403l = z10;
            return this;
        }

        @NonNull
        public m setVibrate(long[] jArr) {
            this.R.vibrate = jArr;
            return this;
        }

        @NonNull
        public m setVisibility(int i10) {
            this.f12389D = i10;
            return this;
        }

        @NonNull
        public m setWhen(long j10) {
            this.R.when = j10;
            return this;
        }

        @NonNull
        public m addAction(b bVar) {
            if (bVar != null) {
                this.mActions.add(bVar);
            }
            return this;
        }

        @NonNull
        public m addInvisibleAction(b bVar) {
            if (bVar != null) {
                this.f12392a.add(bVar);
            }
            return this;
        }

        @NonNull
        public m setSmallIcon(int i10) {
            this.R.icon = i10;
            return this;
        }

        @NonNull
        @Deprecated
        public m setTicker(CharSequence charSequence, RemoteViews remoteViews) {
            this.R.tickerText = limitCharSequenceLength(charSequence);
            this.f12397f = remoteViews;
            return this;
        }

        @NonNull
        public m addPerson(k0 k0Var) {
            if (k0Var != null) {
                this.mPersonList.add(k0Var);
            }
            return this;
        }

        @NonNull
        public m setSmallIcon(int i10, int i11) {
            Notification notification = this.R;
            notification.icon = i10;
            notification.iconLevel = i11;
            return this;
        }

        @NonNull
        public m setLargeIcon(Icon icon) {
            this.f12398g = icon == null ? null : IconCompat.createFromIcon(icon);
            return this;
        }

        @NonNull
        public m setSound(Uri uri, int i10) {
            Notification notification = this.R;
            notification.sound = uri;
            notification.audioStreamType = i10;
            AudioAttributes.Builder builderD = a.d(a.c(a.b(), 4), i10);
            this.R.audioAttributes = a.a(builderD);
            return this;
        }

        @NonNull
        public m setShortcutInfo(u4.c cVar) {
            return this;
        }

        public m(@NonNull Context context, @NonNull String str) {
            this.mActions = new ArrayList<>();
            this.mPersonList = new ArrayList<>();
            this.f12392a = new ArrayList();
            this.f12402k = true;
            this.f12415x = false;
            this.C = 0;
            this.f12389D = 0;
            this.J = 0;
            this.N = 0;
            this.O = 0;
            Notification notification = new Notification();
            this.R = notification;
            this.mContext = context;
            this.I = str;
            notification.when = System.currentTimeMillis();
            this.R.audioStreamType = -1;
            this.f12401j = 0;
            this.mPeople = new ArrayList<>();
            this.P = true;
        }

        @Deprecated
        public m(@NonNull Context context) {
            this(context, (String) null);
        }
    }

    public static class n extends s {
        public static final int CALL_TYPE_INCOMING = 1;
        public static final int CALL_TYPE_ONGOING = 2;
        public static final int CALL_TYPE_SCREENING = 3;
        public static final int CALL_TYPE_UNKNOWN = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12418d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public k0 f12419e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public PendingIntent f12420f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public PendingIntent f12421g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public PendingIntent f12422h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f12423i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Integer f12424j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Integer f12425k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public IconCompat f12426l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public CharSequence f12427m;

        public static class a {
            public static Notification.Builder a(Notification.Builder builder, String str) {
                return builder.addPerson(str);
            }

            public static Notification.Builder b(Notification.Builder builder, String str) {
                return builder.setCategory(str);
            }
        }

        public static class b {
            public static Parcelable a(Icon icon) {
                return icon;
            }

            public static Notification.Action.Builder b(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
                return new Notification.Action.Builder(icon, charSequence, pendingIntent);
            }

            public static void c(Notification.Builder builder, Icon icon) {
                builder.setLargeIcon(icon);
            }
        }

        public static class c {
            public static Notification.Builder a(Notification.Builder builder, Person person) {
                return builder.addPerson(person);
            }

            public static Parcelable b(Person person) {
                return person;
            }
        }

        public static class d {
            public static Notification.CallStyle a(@NonNull Person person, @NonNull PendingIntent pendingIntent, @NonNull PendingIntent pendingIntent2) {
                return Notification.CallStyle.forIncomingCall(person, pendingIntent, pendingIntent2);
            }

            public static Notification.CallStyle b(@NonNull Person person, @NonNull PendingIntent pendingIntent) {
                return Notification.CallStyle.forOngoingCall(person, pendingIntent);
            }

            public static Notification.CallStyle c(@NonNull Person person, @NonNull PendingIntent pendingIntent, @NonNull PendingIntent pendingIntent2) {
                return Notification.CallStyle.forScreeningCall(person, pendingIntent, pendingIntent2);
            }

            public static Notification.CallStyle d(Notification.CallStyle callStyle, int i10) {
                return callStyle.setAnswerButtonColorHint(i10);
            }

            public static Notification.Action.Builder e(Notification.Action.Builder builder, boolean z10) {
                return builder.setAuthenticationRequired(z10);
            }

            public static Notification.CallStyle f(Notification.CallStyle callStyle, int i10) {
                return callStyle.setDeclineButtonColorHint(i10);
            }

            public static Notification.CallStyle g(Notification.CallStyle callStyle, boolean z10) {
                return callStyle.setIsVideo(z10);
            }

            public static Notification.CallStyle h(Notification.CallStyle callStyle, Icon icon) {
                return callStyle.setVerificationIcon(icon);
            }

            public static Notification.CallStyle i(Notification.CallStyle callStyle, CharSequence charSequence) {
                return callStyle.setVerificationText(charSequence);
            }
        }

        public n() {
        }

        @NonNull
        public static n forIncomingCall(@NonNull k0 k0Var, @NonNull PendingIntent pendingIntent, @NonNull PendingIntent pendingIntent2) {
            Objects.requireNonNull(pendingIntent, "declineIntent is required");
            Objects.requireNonNull(pendingIntent2, "answerIntent is required");
            return new n(1, k0Var, null, pendingIntent, pendingIntent2);
        }

        @NonNull
        public static n forOngoingCall(@NonNull k0 k0Var, @NonNull PendingIntent pendingIntent) {
            Objects.requireNonNull(pendingIntent, "hangUpIntent is required");
            return new n(2, k0Var, pendingIntent, null, null);
        }

        @NonNull
        public static n forScreeningCall(@NonNull k0 k0Var, @NonNull PendingIntent pendingIntent, @NonNull PendingIntent pendingIntent2) {
            Objects.requireNonNull(pendingIntent, "hangUpIntent is required");
            Objects.requireNonNull(pendingIntent2, "answerIntent is required");
            return new n(3, k0Var, pendingIntent, null, pendingIntent2);
        }

        @Override // androidx.core.app.v.s
        public void addCompatExtras(@NonNull Bundle bundle) {
            super.addCompatExtras(bundle);
            bundle.putInt(v.EXTRA_CALL_TYPE, this.f12418d);
            bundle.putBoolean(v.EXTRA_CALL_IS_VIDEO, this.f12423i);
            k0 k0Var = this.f12419e;
            if (k0Var != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    bundle.putParcelable(v.EXTRA_CALL_PERSON, c.b(k0Var.toAndroidPerson()));
                } else {
                    bundle.putParcelable(v.EXTRA_CALL_PERSON_COMPAT, k0Var.toBundle());
                }
            }
            IconCompat iconCompat = this.f12426l;
            if (iconCompat != null) {
                bundle.putParcelable(v.EXTRA_VERIFICATION_ICON, b.a(iconCompat.toIcon(this.mBuilder.mContext)));
            }
            bundle.putCharSequence(v.EXTRA_VERIFICATION_TEXT, this.f12427m);
            bundle.putParcelable(v.EXTRA_ANSWER_INTENT, this.f12420f);
            bundle.putParcelable(v.EXTRA_DECLINE_INTENT, this.f12421g);
            bundle.putParcelable(v.EXTRA_HANG_UP_INTENT, this.f12422h);
            Integer num = this.f12424j;
            if (num != null) {
                bundle.putInt(v.EXTRA_ANSWER_COLOR, num.intValue());
            }
            Integer num2 = this.f12425k;
            if (num2 != null) {
                bundle.putInt(v.EXTRA_DECLINE_COLOR, num2.intValue());
            }
        }

        @Override // androidx.core.app.v.s
        public void apply(androidx.core.app.q qVar) {
            int i10 = Build.VERSION.SDK_INT;
            CharSequence charSequenceL = null;
            callStyleA = null;
            Notification.CallStyle callStyleA = null;
            charSequenceL = null;
            if (i10 < 31) {
                Notification.Builder builder = qVar.getBuilder();
                k0 k0Var = this.f12419e;
                builder.setContentTitle(k0Var != null ? k0Var.getName() : null);
                Bundle bundle = this.mBuilder.f12388B;
                if (bundle != null && bundle.containsKey(v.EXTRA_TEXT)) {
                    charSequenceL = this.mBuilder.f12388B.getCharSequence(v.EXTRA_TEXT);
                }
                if (charSequenceL == null) {
                    charSequenceL = l();
                }
                builder.setContentText(charSequenceL);
                k0 k0Var2 = this.f12419e;
                if (k0Var2 != null) {
                    if (k0Var2.getIcon() != null) {
                        b.c(builder, this.f12419e.getIcon().toIcon(this.mBuilder.mContext));
                    }
                    if (i10 >= 28) {
                        c.a(builder, this.f12419e.toAndroidPerson());
                    } else {
                        a.a(builder, this.f12419e.getUri());
                    }
                }
                a.b(builder, v.CATEGORY_CALL);
                return;
            }
            int i11 = this.f12418d;
            if (i11 == 1) {
                callStyleA = d.a(this.f12419e.toAndroidPerson(), this.f12421g, this.f12420f);
            } else if (i11 == 2) {
                callStyleA = d.b(this.f12419e.toAndroidPerson(), this.f12422h);
            } else if (i11 == 3) {
                callStyleA = d.c(this.f12419e.toAndroidPerson(), this.f12422h, this.f12420f);
            } else if (Log.isLoggable("NotifCompat", 3)) {
                String.valueOf(this.f12418d);
            }
            if (callStyleA != null) {
                callStyleA.setBuilder(qVar.getBuilder());
                Integer num = this.f12424j;
                if (num != null) {
                    d.d(callStyleA, num.intValue());
                }
                Integer num2 = this.f12425k;
                if (num2 != null) {
                    d.f(callStyleA, num2.intValue());
                }
                d.i(callStyleA, this.f12427m);
                IconCompat iconCompat = this.f12426l;
                if (iconCompat != null) {
                    d.h(callStyleA, iconCompat.toIcon(this.mBuilder.mContext));
                }
                d.g(callStyleA, this.f12423i);
            }
        }

        @Override // androidx.core.app.v.s
        public boolean displayCustomViewInline() {
            return true;
        }

        @NonNull
        public ArrayList<b> getActionsListWithSystemActions() {
            b bVarP = p();
            b bVarO = o();
            ArrayList<b> arrayList = new ArrayList<>(3);
            arrayList.add(bVarP);
            ArrayList<b> arrayList2 = this.mBuilder.mActions;
            int i10 = 2;
            if (arrayList2 != null) {
                for (b bVar : arrayList2) {
                    if (bVar.isContextual()) {
                        arrayList.add(bVar);
                    } else if (!m(bVar) && i10 > 1) {
                        arrayList.add(bVar);
                        i10--;
                    }
                    if (bVarO != null && i10 == 1) {
                        arrayList.add(bVarO);
                        i10--;
                    }
                }
            }
            if (bVarO != null && i10 >= 1) {
                arrayList.add(bVarO);
            }
            return arrayList;
        }

        @Override // androidx.core.app.v.s
        @NonNull
        public String getClassName() {
            return "androidx.core.app.NotificationCompat$CallStyle";
        }

        public final String l() {
            int i10 = this.f12418d;
            if (i10 == 1) {
                return this.mBuilder.mContext.getResources().getString(R$string.call_notification_incoming_text);
            }
            if (i10 == 2) {
                return this.mBuilder.mContext.getResources().getString(R$string.call_notification_ongoing_text);
            }
            if (i10 != 3) {
                return null;
            }
            return this.mBuilder.mContext.getResources().getString(R$string.call_notification_screening_text);
        }

        public final boolean m(b bVar) {
            return bVar != null && bVar.getExtras().getBoolean("key_action_priority");
        }

        public final b n(int i10, int i11, Integer num, int i12, PendingIntent pendingIntent) {
            if (num == null) {
                num = Integer.valueOf(ContextCompat.getColor(this.mBuilder.mContext, i12));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.mBuilder.mContext.getResources().getString(i11));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
            b bVarBuild = new b.a(IconCompat.createWithResource(this.mBuilder.mContext, i10), spannableStringBuilder, pendingIntent).build();
            bVarBuild.getExtras().putBoolean("key_action_priority", true);
            return bVarBuild;
        }

        public final b o() {
            int i10 = R$drawable.ic_call_answer_video;
            int i11 = R$drawable.ic_call_answer;
            PendingIntent pendingIntent = this.f12420f;
            if (pendingIntent == null) {
                return null;
            }
            boolean z10 = this.f12423i;
            return n(z10 ? i10 : i11, z10 ? R$string.call_notification_answer_video_action : R$string.call_notification_answer_action, this.f12424j, R$color.call_notification_answer_color, pendingIntent);
        }

        public final b p() {
            int i10 = R$drawable.ic_call_decline;
            PendingIntent pendingIntent = this.f12421g;
            return pendingIntent == null ? n(i10, R$string.call_notification_hang_up_action, this.f12425k, R$color.call_notification_decline_color, this.f12422h) : n(i10, R$string.call_notification_decline_action, this.f12425k, R$color.call_notification_decline_color, pendingIntent);
        }

        @Override // androidx.core.app.v.s
        public void restoreFromCompatExtras(@NonNull Bundle bundle) {
            super.restoreFromCompatExtras(bundle);
            this.f12418d = bundle.getInt(v.EXTRA_CALL_TYPE);
            this.f12423i = bundle.getBoolean(v.EXTRA_CALL_IS_VIDEO);
            if (Build.VERSION.SDK_INT >= 28 && bundle.containsKey(v.EXTRA_CALL_PERSON)) {
                this.f12419e = k0.fromAndroidPerson(u.a(bundle.getParcelable(v.EXTRA_CALL_PERSON)));
            } else if (bundle.containsKey(v.EXTRA_CALL_PERSON_COMPAT)) {
                this.f12419e = k0.fromBundle(bundle.getBundle(v.EXTRA_CALL_PERSON_COMPAT));
            }
            if (bundle.containsKey(v.EXTRA_VERIFICATION_ICON)) {
                this.f12426l = IconCompat.createFromIcon((Icon) bundle.getParcelable(v.EXTRA_VERIFICATION_ICON));
            } else if (bundle.containsKey(v.EXTRA_VERIFICATION_ICON_COMPAT)) {
                this.f12426l = IconCompat.createFromBundle(bundle.getBundle(v.EXTRA_VERIFICATION_ICON_COMPAT));
            }
            this.f12427m = bundle.getCharSequence(v.EXTRA_VERIFICATION_TEXT);
            this.f12420f = (PendingIntent) bundle.getParcelable(v.EXTRA_ANSWER_INTENT);
            this.f12421g = (PendingIntent) bundle.getParcelable(v.EXTRA_DECLINE_INTENT);
            this.f12422h = (PendingIntent) bundle.getParcelable(v.EXTRA_HANG_UP_INTENT);
            this.f12424j = bundle.containsKey(v.EXTRA_ANSWER_COLOR) ? Integer.valueOf(bundle.getInt(v.EXTRA_ANSWER_COLOR)) : null;
            this.f12425k = bundle.containsKey(v.EXTRA_DECLINE_COLOR) ? Integer.valueOf(bundle.getInt(v.EXTRA_DECLINE_COLOR)) : null;
        }

        @NonNull
        public n setAnswerButtonColorHint(int i10) {
            this.f12424j = Integer.valueOf(i10);
            return this;
        }

        @NonNull
        public n setDeclineButtonColorHint(int i10) {
            this.f12425k = Integer.valueOf(i10);
            return this;
        }

        @NonNull
        public n setIsVideo(boolean z10) {
            this.f12423i = z10;
            return this;
        }

        @NonNull
        public n setVerificationIcon(Icon icon) {
            this.f12426l = icon == null ? null : IconCompat.createFromIcon(icon);
            return this;
        }

        @NonNull
        public n setVerificationText(CharSequence charSequence) {
            this.f12427m = charSequence;
            return this;
        }

        public n(m mVar) {
            setBuilder(mVar);
        }

        @NonNull
        public n setVerificationIcon(Bitmap bitmap) {
            this.f12426l = IconCompat.createWithBitmap(bitmap);
            return this;
        }

        public n(int i10, k0 k0Var, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3) {
            if (k0Var != null && !TextUtils.isEmpty(k0Var.getName())) {
                this.f12418d = i10;
                this.f12419e = k0Var;
                this.f12420f = pendingIntent3;
                this.f12421g = pendingIntent2;
                this.f12422h = pendingIntent;
                return;
            }
            throw new IllegalArgumentException("person must have a non-empty a name");
        }
    }

    public static class o extends s {

        public static class a {
            public static Notification.Style a() {
                return new Notification.DecoratedCustomViewStyle();
            }
        }

        public static List n(List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                if (!bVar.isContextual()) {
                    arrayList.add(bVar);
                }
            }
            return arrayList;
        }

        @Override // androidx.core.app.v.s
        public void apply(androidx.core.app.q qVar) {
            if (Build.VERSION.SDK_INT >= 24) {
                qVar.getBuilder().setStyle(a.a());
            }
        }

        @Override // androidx.core.app.v.s
        public boolean displayCustomViewInline() {
            return true;
        }

        @Override // androidx.core.app.v.s
        @NonNull
        public String getClassName() {
            return "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
        }

        public final RemoteViews l(RemoteViews remoteViews, boolean z10) {
            int iMin;
            int i10 = 0;
            RemoteViews remoteViewsApplyStandardTemplate = applyStandardTemplate(true, R$layout.notification_template_custom_big, false);
            remoteViewsApplyStandardTemplate.removeAllViews(R$id.actions);
            List listN = n(this.mBuilder.mActions);
            if (!z10 || listN == null || (iMin = Math.min(listN.size(), 3)) <= 0) {
                i10 = 8;
            } else {
                for (int i11 = 0; i11 < iMin; i11++) {
                    remoteViewsApplyStandardTemplate.addView(R$id.actions, m((b) listN.get(i11)));
                }
            }
            remoteViewsApplyStandardTemplate.setViewVisibility(R$id.actions, i10);
            remoteViewsApplyStandardTemplate.setViewVisibility(R$id.action_divider, i10);
            buildIntoRemoteViews(remoteViewsApplyStandardTemplate, remoteViews);
            return remoteViewsApplyStandardTemplate;
        }

        public final RemoteViews m(b bVar) {
            boolean z10 = bVar.actionIntent == null;
            RemoteViews remoteViews = new RemoteViews(this.mBuilder.mContext.getPackageName(), z10 ? R$layout.notification_action_tombstone : R$layout.notification_action);
            IconCompat iconCompat = bVar.getIconCompat();
            if (iconCompat != null) {
                remoteViews.setImageViewBitmap(R$id.action_image, h(iconCompat, R$color.notification_action_color_filter));
            }
            remoteViews.setTextViewText(R$id.action_text, bVar.title);
            if (!z10) {
                remoteViews.setOnClickPendingIntent(R$id.action_container, bVar.actionIntent);
            }
            remoteViews.setContentDescription(R$id.action_container, bVar.title);
            return remoteViews;
        }

        @Override // androidx.core.app.v.s
        public RemoteViews makeBigContentView(androidx.core.app.q qVar) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews bigContentView = this.mBuilder.getBigContentView();
            if (bigContentView == null) {
                bigContentView = this.mBuilder.getContentView();
            }
            if (bigContentView == null) {
                return null;
            }
            return l(bigContentView, true);
        }

        @Override // androidx.core.app.v.s
        public RemoteViews makeContentView(androidx.core.app.q qVar) {
            if (Build.VERSION.SDK_INT < 24 && this.mBuilder.getContentView() != null) {
                return l(this.mBuilder.getContentView(), false);
            }
            return null;
        }

        @Override // androidx.core.app.v.s
        public RemoteViews makeHeadsUpContentView(androidx.core.app.q qVar) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews headsUpContentView = this.mBuilder.getHeadsUpContentView();
            RemoteViews contentView = headsUpContentView != null ? headsUpContentView : this.mBuilder.getContentView();
            if (headsUpContentView == null) {
                return null;
            }
            return l(contentView, true);
        }
    }

    public interface p {
        m a(m mVar);
    }

    public static abstract class s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CharSequence f12440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public CharSequence f12441b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f12442c = false;
        protected m mBuilder;

        public static class a {
            public static void a(RemoteViews remoteViews, int i10, boolean z10) {
                remoteViews.setChronometerCountDown(i10, z10);
            }
        }

        public static float b(float f10, float f11, float f12) {
            return f10 < f11 ? f11 : f10 > f12 ? f12 : f10;
        }

        public static s c(String str) {
            if (str == null) {
                return null;
            }
            switch (str) {
                case "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle":
                    return new o();
                case "androidx.core.app.NotificationCompat$BigPictureStyle":
                    return new j();
                case "androidx.core.app.NotificationCompat$CallStyle":
                    return new n();
                case "androidx.core.app.NotificationCompat$InboxStyle":
                    return new q();
                case "androidx.core.app.NotificationCompat$BigTextStyle":
                    return new k();
                case "androidx.core.app.NotificationCompat$MessagingStyle":
                    return new r();
                default:
                    return null;
            }
        }

        public static s d(String str) {
            if (str == null) {
                return null;
            }
            if (str.equals(Notification.BigPictureStyle.class.getName())) {
                return new j();
            }
            if (str.equals(Notification.BigTextStyle.class.getName())) {
                return new k();
            }
            if (str.equals(Notification.InboxStyle.class.getName())) {
                return new q();
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (str.equals(y.a().getName())) {
                    return new r();
                }
                if (str.equals(z.a().getName())) {
                    return new o();
                }
            }
            return null;
        }

        public static s e(Bundle bundle) {
            s sVarC = c(bundle.getString(v.EXTRA_COMPAT_TEMPLATE));
            return sVarC != null ? sVarC : (bundle.containsKey(v.EXTRA_SELF_DISPLAY_NAME) || bundle.containsKey(v.EXTRA_MESSAGING_STYLE_USER)) ? new r() : (bundle.containsKey(v.EXTRA_PICTURE) || bundle.containsKey(v.EXTRA_PICTURE_ICON)) ? new j() : bundle.containsKey(v.EXTRA_BIG_TEXT) ? new k() : bundle.containsKey(v.EXTRA_TEXT_LINES) ? new q() : bundle.containsKey(v.EXTRA_CALL_TYPE) ? new n() : d(bundle.getString(v.EXTRA_TEMPLATE));
        }

        public static s extractStyleFromNotification(@NonNull Notification notification) {
            Bundle extras = v.getExtras(notification);
            if (extras == null) {
                return null;
            }
            return f(extras);
        }

        public static s f(Bundle bundle) {
            s sVarE = e(bundle);
            if (sVarE == null) {
                return null;
            }
            try {
                sVarE.restoreFromCompatExtras(bundle);
                return sVarE;
            } catch (ClassCastException unused) {
                return null;
            }
        }

        public final int a() {
            Resources resources = this.mBuilder.mContext.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.notification_top_pad);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.notification_top_pad_large_text);
            float fB = (b(resources.getConfiguration().fontScale, 1.0f, 1.3f) - 1.0f) / 0.29999995f;
            return Math.round(((1.0f - fB) * dimensionPixelSize) + (fB * dimensionPixelSize2));
        }

        public void addCompatExtras(@NonNull Bundle bundle) {
            if (this.f12442c) {
                bundle.putCharSequence(v.EXTRA_SUMMARY_TEXT, this.f12441b);
            }
            CharSequence charSequence = this.f12440a;
            if (charSequence != null) {
                bundle.putCharSequence(v.EXTRA_TITLE_BIG, charSequence);
            }
            String className = getClassName();
            if (className != null) {
                bundle.putString(v.EXTRA_COMPAT_TEMPLATE, className);
            }
        }

        public void apply(androidx.core.app.q qVar) {
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x010a  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0148  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0194  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0199  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x019b  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x01a4  */
        @androidx.annotation.NonNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public android.widget.RemoteViews applyStandardTemplate(boolean r13, int r14, boolean r15) {
            /*
                Method dump skipped, instruction units count: 425
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.v.s.applyStandardTemplate(boolean, int, boolean):android.widget.RemoteViews");
        }

        public Notification build() {
            m mVar = this.mBuilder;
            if (mVar != null) {
                return mVar.build();
            }
            return null;
        }

        public void buildIntoRemoteViews(RemoteViews remoteViews, RemoteViews remoteViews2) {
            k(remoteViews);
            remoteViews.removeAllViews(R$id.notification_main_column);
            remoteViews.addView(R$id.notification_main_column, remoteViews2.clone());
            remoteViews.setViewVisibility(R$id.notification_main_column, 0);
            remoteViews.setViewPadding(R$id.notification_main_column_container, 0, a(), 0, 0);
        }

        public void clearCompatExtraKeys(@NonNull Bundle bundle) {
            bundle.remove(v.EXTRA_SUMMARY_TEXT);
            bundle.remove(v.EXTRA_TITLE_BIG);
            bundle.remove(v.EXTRA_COMPAT_TEMPLATE);
        }

        public Bitmap createColoredBitmap(int i10, int i11) {
            return g(i10, i11, 0);
        }

        public boolean displayCustomViewInline() {
            return false;
        }

        public final Bitmap g(int i10, int i11, int i12) {
            return i(IconCompat.createWithResource(this.mBuilder.mContext, i10), i11, i12);
        }

        public String getClassName() {
            return null;
        }

        public Bitmap h(IconCompat iconCompat, int i10) {
            return i(iconCompat, i10, 0);
        }

        public final Bitmap i(IconCompat iconCompat, int i10, int i11) {
            Drawable drawableLoadDrawable = iconCompat.loadDrawable(this.mBuilder.mContext);
            int intrinsicWidth = i11 == 0 ? drawableLoadDrawable.getIntrinsicWidth() : i11;
            if (i11 == 0) {
                i11 = drawableLoadDrawable.getIntrinsicHeight();
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, i11, Bitmap.Config.ARGB_8888);
            drawableLoadDrawable.setBounds(0, 0, intrinsicWidth, i11);
            if (i10 != 0) {
                drawableLoadDrawable.mutate().setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.SRC_IN));
            }
            drawableLoadDrawable.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        }

        public final Bitmap j(int i10, int i11, int i12, int i13) {
            int i14 = R$drawable.notification_icon_background;
            if (i13 == 0) {
                i13 = 0;
            }
            Bitmap bitmapG = g(i14, i13, i11);
            Canvas canvas = new Canvas(bitmapG);
            Drawable drawableMutate = this.mBuilder.mContext.getResources().getDrawable(i10).mutate();
            drawableMutate.setFilterBitmap(true);
            int i15 = (i11 - i12) / 2;
            int i16 = i12 + i15;
            drawableMutate.setBounds(i15, i15, i16, i16);
            drawableMutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
            drawableMutate.draw(canvas);
            return bitmapG;
        }

        public final void k(RemoteViews remoteViews) {
            remoteViews.setViewVisibility(R$id.title, 8);
            remoteViews.setViewVisibility(R$id.text2, 8);
            remoteViews.setViewVisibility(R$id.text, 8);
        }

        public RemoteViews makeBigContentView(androidx.core.app.q qVar) {
            return null;
        }

        public RemoteViews makeContentView(androidx.core.app.q qVar) {
            return null;
        }

        public RemoteViews makeHeadsUpContentView(androidx.core.app.q qVar) {
            return null;
        }

        public void restoreFromCompatExtras(@NonNull Bundle bundle) {
            if (bundle.containsKey(v.EXTRA_SUMMARY_TEXT)) {
                this.f12441b = bundle.getCharSequence(v.EXTRA_SUMMARY_TEXT);
                this.f12442c = true;
            }
            this.f12440a = bundle.getCharSequence(v.EXTRA_TITLE_BIG);
        }

        public void setBuilder(m mVar) {
            if (this.mBuilder != mVar) {
                this.mBuilder = mVar;
                if (mVar != null) {
                    mVar.setStyle(this);
                }
            }
        }
    }

    @Deprecated
    public v() {
    }

    public static b a(Notification.Action action) {
        m0[] m0VarArr;
        int i10;
        RemoteInput[] remoteInputArrG = c.g(action);
        if (remoteInputArrG == null) {
            m0VarArr = null;
        } else {
            m0[] m0VarArr2 = new m0[remoteInputArrG.length];
            for (int i11 = 0; i11 < remoteInputArrG.length; i11++) {
                RemoteInput remoteInput = remoteInputArrG[i11];
                m0VarArr2[i11] = new m0(c.h(remoteInput), c.f(remoteInput), c.b(remoteInput), c.a(remoteInput), Build.VERSION.SDK_INT >= 29 ? h.c(remoteInput) : 0, c.d(remoteInput), null);
            }
            m0VarArr = m0VarArr2;
        }
        int i12 = Build.VERSION.SDK_INT;
        boolean z10 = i12 >= 24 ? c.c(action).getBoolean("android.support.allowGeneratedReplies") || e.a(action) : c.c(action).getBoolean("android.support.allowGeneratedReplies");
        boolean z11 = c.c(action).getBoolean("android.support.action.showsUserInterface", true);
        int iA = i12 >= 28 ? g.a(action) : c.c(action).getInt("android.support.action.semanticAction", 0);
        boolean zE = i12 >= 29 ? h.e(action) : false;
        boolean zA = i12 >= 31 ? i.a(action) : false;
        if (d.a(action) != null || (i10 = action.icon) == 0) {
            return new b(d.a(action) != null ? IconCompat.createFromIconOrNullIfZeroResId(d.a(action)) : null, action.title, action.actionIntent, c.c(action), m0VarArr, (m0[]) null, z10, iA, z11, zE, zA);
        }
        return new b(i10, action.title, action.actionIntent, c.c(action), m0VarArr, (m0[]) null, z10, iA, z11, zE, zA);
    }

    public static boolean b(Notification notification) {
        return (notification.flags & 128) != 0;
    }

    public static b getAction(@NonNull Notification notification, int i10) {
        return a(notification.actions[i10]);
    }

    public static int getActionCount(@NonNull Notification notification) {
        Notification.Action[] actionArr = notification.actions;
        if (actionArr != null) {
            return actionArr.length;
        }
        return 0;
    }

    public static boolean getAllowSystemGeneratedContextualActions(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 29) {
            return h.a(notification);
        }
        return false;
    }

    public static boolean getAutoCancel(@NonNull Notification notification) {
        return (notification.flags & 16) != 0;
    }

    public static int getBadgeIconType(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return f.a(notification);
        }
        return 0;
    }

    public static l getBubbleMetadata(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 29) {
            return l.fromPlatform(h.b(notification));
        }
        return null;
    }

    public static String getCategory(@NonNull Notification notification) {
        return notification.category;
    }

    public static String getChannelId(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return f.b(notification);
        }
        return null;
    }

    public static int getColor(@NonNull Notification notification) {
        return notification.color;
    }

    public static CharSequence getContentInfo(@NonNull Notification notification) {
        return notification.extras.getCharSequence(EXTRA_INFO_TEXT);
    }

    public static CharSequence getContentText(@NonNull Notification notification) {
        return notification.extras.getCharSequence(EXTRA_TEXT);
    }

    public static CharSequence getContentTitle(@NonNull Notification notification) {
        return notification.extras.getCharSequence(EXTRA_TITLE);
    }

    public static Bundle getExtras(@NonNull Notification notification) {
        return notification.extras;
    }

    public static String getGroup(@NonNull Notification notification) {
        return c.e(notification);
    }

    public static int getGroupAlertBehavior(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return f.c(notification);
        }
        return 0;
    }

    @NonNull
    public static List<b> getInvisibleActions(@NonNull Notification notification) {
        Bundle bundle;
        ArrayList arrayList = new ArrayList();
        Bundle bundle2 = notification.extras.getBundle("android.car.EXTENSIONS");
        if (bundle2 != null && (bundle = bundle2.getBundle("invisible_actions")) != null) {
            for (int i10 = 0; i10 < bundle.size(); i10++) {
                arrayList.add(b0.d(bundle.getBundle(Integer.toString(i10))));
            }
        }
        return arrayList;
    }

    public static boolean getLocalOnly(@NonNull Notification notification) {
        return (notification.flags & 256) != 0;
    }

    public static t4.a getLocusId(@NonNull Notification notification) {
        LocusId locusIdD;
        if (Build.VERSION.SDK_INT < 29 || (locusIdD = h.d(notification)) == null) {
            return null;
        }
        return t4.a.toLocusIdCompat(locusIdD);
    }

    public static boolean getOngoing(@NonNull Notification notification) {
        return (notification.flags & 2) != 0;
    }

    public static boolean getOnlyAlertOnce(@NonNull Notification notification) {
        return (notification.flags & 8) != 0;
    }

    @NonNull
    public static List<k0> getPeople(@NonNull Notification notification) {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 28) {
            ArrayList parcelableArrayList = notification.extras.getParcelableArrayList(EXTRA_PEOPLE_LIST);
            if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    arrayList.add(k0.fromAndroidPerson(u.a(it.next())));
                }
            }
        } else {
            String[] stringArray = notification.extras.getStringArray(EXTRA_PEOPLE);
            if (stringArray != null && stringArray.length != 0) {
                for (String str : stringArray) {
                    arrayList.add(new k0.c().setUri(str).build());
                }
            }
        }
        return arrayList;
    }

    public static Notification getPublicVersion(@NonNull Notification notification) {
        return notification.publicVersion;
    }

    public static CharSequence getSettingsText(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return f.d(notification);
        }
        return null;
    }

    public static String getShortcutId(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return f.e(notification);
        }
        return null;
    }

    public static boolean getShowWhen(@NonNull Notification notification) {
        return notification.extras.getBoolean(EXTRA_SHOW_WHEN);
    }

    public static String getSortKey(@NonNull Notification notification) {
        return c.i(notification);
    }

    public static CharSequence getSubText(@NonNull Notification notification) {
        return notification.extras.getCharSequence(EXTRA_SUB_TEXT);
    }

    public static long getTimeoutAfter(@NonNull Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return f.f(notification);
        }
        return 0L;
    }

    public static boolean getUsesChronometer(@NonNull Notification notification) {
        return notification.extras.getBoolean(EXTRA_SHOW_CHRONOMETER);
    }

    public static int getVisibility(@NonNull Notification notification) {
        return notification.visibility;
    }

    public static boolean isGroupSummary(@NonNull Notification notification) {
        return (notification.flags & 512) != 0;
    }

    public static Bitmap reduceLargeIconSize(@NonNull Context context, Bitmap bitmap) {
        if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.compat_notification_large_icon_max_width);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.compat_notification_large_icon_max_height);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
            return bitmap;
        }
        double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
        return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
    }

    public static class q extends s {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ArrayList f12428d = new ArrayList();

        public q() {
        }

        @NonNull
        public q addLine(CharSequence charSequence) {
            if (charSequence != null) {
                this.f12428d.add(m.limitCharSequenceLength(charSequence));
            }
            return this;
        }

        @Override // androidx.core.app.v.s
        public void apply(androidx.core.app.q qVar) {
            Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(qVar.getBuilder()).setBigContentTitle(this.f12440a);
            if (this.f12442c) {
                bigContentTitle.setSummaryText(this.f12441b);
            }
            Iterator it = this.f12428d.iterator();
            while (it.hasNext()) {
                bigContentTitle.addLine((CharSequence) it.next());
            }
        }

        @Override // androidx.core.app.v.s
        public void clearCompatExtraKeys(@NonNull Bundle bundle) {
            super.clearCompatExtraKeys(bundle);
            bundle.remove(v.EXTRA_TEXT_LINES);
        }

        @Override // androidx.core.app.v.s
        @NonNull
        public String getClassName() {
            return "androidx.core.app.NotificationCompat$InboxStyle";
        }

        @Override // androidx.core.app.v.s
        public void restoreFromCompatExtras(@NonNull Bundle bundle) {
            super.restoreFromCompatExtras(bundle);
            this.f12428d.clear();
            if (bundle.containsKey(v.EXTRA_TEXT_LINES)) {
                Collections.addAll(this.f12428d, bundle.getCharSequenceArray(v.EXTRA_TEXT_LINES));
            }
        }

        @NonNull
        public q setBigContentTitle(CharSequence charSequence) {
            this.f12440a = m.limitCharSequenceLength(charSequence);
            return this;
        }

        @NonNull
        public q setSummaryText(CharSequence charSequence) {
            this.f12441b = m.limitCharSequenceLength(charSequence);
            this.f12442c = true;
            return this;
        }

        public q(m mVar) {
            setBuilder(mVar);
        }
    }

    public static class r extends s {
        public static final int MAXIMUM_RETAINED_MESSAGES = 25;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f12429d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List f12430e = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public k0 f12431f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public CharSequence f12432g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Boolean f12433h;

        public static class a {
            public static Notification.MessagingStyle a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addMessage(message);
            }

            public static Notification.MessagingStyle b(CharSequence charSequence) {
                return new Notification.MessagingStyle(charSequence);
            }

            public static Notification.MessagingStyle c(Notification.MessagingStyle messagingStyle, CharSequence charSequence) {
                return messagingStyle.setConversationTitle(charSequence);
            }
        }

        public static class b {
            public static Notification.MessagingStyle a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addHistoricMessage(message);
            }
        }

        public static class c {
            public static Notification.MessagingStyle a(Person person) {
                return new Notification.MessagingStyle(person);
            }

            public static Notification.MessagingStyle b(Notification.MessagingStyle messagingStyle, boolean z10) {
                return messagingStyle.setGroupConversation(z10);
            }
        }

        public r() {
        }

        public static r extractMessagingStyleFromNotification(@NonNull Notification notification) {
            s sVarExtractStyleFromNotification = s.extractStyleFromNotification(notification);
            if (sVarExtractStyleFromNotification instanceof r) {
                return (r) sVarExtractStyleFromNotification;
            }
            return null;
        }

        @Override // androidx.core.app.v.s
        public void addCompatExtras(@NonNull Bundle bundle) {
            super.addCompatExtras(bundle);
            bundle.putCharSequence(v.EXTRA_SELF_DISPLAY_NAME, this.f12431f.getName());
            bundle.putBundle(v.EXTRA_MESSAGING_STYLE_USER, this.f12431f.toBundle());
            bundle.putCharSequence(v.EXTRA_HIDDEN_CONVERSATION_TITLE, this.f12432g);
            if (this.f12432g != null && this.f12433h.booleanValue()) {
                bundle.putCharSequence(v.EXTRA_CONVERSATION_TITLE, this.f12432g);
            }
            if (!this.f12429d.isEmpty()) {
                bundle.putParcelableArray(v.EXTRA_MESSAGES, d.a(this.f12429d));
            }
            if (!this.f12430e.isEmpty()) {
                bundle.putParcelableArray(v.EXTRA_HISTORIC_MESSAGES, d.a(this.f12430e));
            }
            Boolean bool = this.f12433h;
            if (bool != null) {
                bundle.putBoolean(v.EXTRA_IS_GROUP_CONVERSATION, bool.booleanValue());
            }
        }

        @NonNull
        public r addHistoricMessage(d dVar) {
            if (dVar != null) {
                this.f12430e.add(dVar);
                if (this.f12430e.size() > 25) {
                    this.f12430e.remove(0);
                }
            }
            return this;
        }

        @NonNull
        @Deprecated
        public r addMessage(CharSequence charSequence, long j10, CharSequence charSequence2) {
            this.f12429d.add(new d(charSequence, j10, new k0.c().setName(charSequence2).build()));
            if (this.f12429d.size() > 25) {
                this.f12429d.remove(0);
            }
            return this;
        }

        @Override // androidx.core.app.v.s
        public void apply(androidx.core.app.q qVar) {
            setGroupConversation(isGroupConversation());
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 24) {
                Notification.MessagingStyle messagingStyleA = i10 >= 28 ? c.a(this.f12431f.toAndroidPerson()) : a.b(this.f12431f.getName());
                Iterator it = this.f12429d.iterator();
                while (it.hasNext()) {
                    a.a(x.a(messagingStyleA), ((d) it.next()).d());
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    Iterator it2 = this.f12430e.iterator();
                    while (it2.hasNext()) {
                        b.a(x.a(messagingStyleA), ((d) it2.next()).d());
                    }
                }
                if (this.f12433h.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                    a.c(x.a(messagingStyleA), this.f12432g);
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    c.b(x.a(messagingStyleA), this.f12433h.booleanValue());
                }
                messagingStyleA.setBuilder(qVar.getBuilder());
                return;
            }
            d dVarL = l();
            if (this.f12432g != null && this.f12433h.booleanValue()) {
                qVar.getBuilder().setContentTitle(this.f12432g);
            } else if (dVarL != null) {
                qVar.getBuilder().setContentTitle("");
                if (dVarL.getPerson() != null) {
                    qVar.getBuilder().setContentTitle(dVarL.getPerson().getName());
                }
            }
            if (dVarL != null) {
                qVar.getBuilder().setContentText(this.f12432g != null ? o(dVarL) : dVarL.getText());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            boolean z10 = this.f12432g != null || m();
            for (int size = this.f12429d.size() - 1; size >= 0; size--) {
                d dVar = (d) this.f12429d.get(size);
                CharSequence charSequenceO = z10 ? o(dVar) : dVar.getText();
                if (size != this.f12429d.size() - 1) {
                    spannableStringBuilder.insert(0, (CharSequence) he.f.LINE_SEPARATOR_UNIX);
                }
                spannableStringBuilder.insert(0, charSequenceO);
            }
            new Notification.BigTextStyle(qVar.getBuilder()).setBigContentTitle(null).bigText(spannableStringBuilder);
        }

        @Override // androidx.core.app.v.s
        public void clearCompatExtraKeys(@NonNull Bundle bundle) {
            super.clearCompatExtraKeys(bundle);
            bundle.remove(v.EXTRA_MESSAGING_STYLE_USER);
            bundle.remove(v.EXTRA_SELF_DISPLAY_NAME);
            bundle.remove(v.EXTRA_CONVERSATION_TITLE);
            bundle.remove(v.EXTRA_HIDDEN_CONVERSATION_TITLE);
            bundle.remove(v.EXTRA_MESSAGES);
            bundle.remove(v.EXTRA_HISTORIC_MESSAGES);
            bundle.remove(v.EXTRA_IS_GROUP_CONVERSATION);
        }

        @Override // androidx.core.app.v.s
        @NonNull
        public String getClassName() {
            return "androidx.core.app.NotificationCompat$MessagingStyle";
        }

        public CharSequence getConversationTitle() {
            return this.f12432g;
        }

        @NonNull
        public List<d> getHistoricMessages() {
            return this.f12430e;
        }

        @NonNull
        public List<d> getMessages() {
            return this.f12429d;
        }

        @NonNull
        public k0 getUser() {
            return this.f12431f;
        }

        @Deprecated
        public CharSequence getUserDisplayName() {
            return this.f12431f.getName();
        }

        public boolean isGroupConversation() {
            m mVar = this.mBuilder;
            if (mVar != null && mVar.mContext.getApplicationInfo().targetSdkVersion < 28 && this.f12433h == null) {
                return this.f12432g != null;
            }
            Boolean bool = this.f12433h;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public final d l() {
            for (int size = this.f12429d.size() - 1; size >= 0; size--) {
                d dVar = (d) this.f12429d.get(size);
                if (dVar.getPerson() != null && !TextUtils.isEmpty(dVar.getPerson().getName())) {
                    return dVar;
                }
            }
            if (this.f12429d.isEmpty()) {
                return null;
            }
            return (d) this.f12429d.get(r0.size() - 1);
        }

        public final boolean m() {
            for (int size = this.f12429d.size() - 1; size >= 0; size--) {
                d dVar = (d) this.f12429d.get(size);
                if (dVar.getPerson() != null && dVar.getPerson().getName() == null) {
                    return true;
                }
            }
            return false;
        }

        public final TextAppearanceSpan n(int i10) {
            return new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i10), null);
        }

        public final CharSequence o(d dVar) {
            c5.a aVar = c5.a.getInstance();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            CharSequence name = dVar.getPerson() == null ? "" : dVar.getPerson().getName();
            int color = -16777216;
            if (TextUtils.isEmpty(name)) {
                name = this.f12431f.getName();
                if (this.mBuilder.getColor() != 0) {
                    color = this.mBuilder.getColor();
                }
            }
            CharSequence charSequenceUnicodeWrap = aVar.unicodeWrap(name);
            spannableStringBuilder.append(charSequenceUnicodeWrap);
            spannableStringBuilder.setSpan(n(color), spannableStringBuilder.length() - charSequenceUnicodeWrap.length(), spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append(aVar.unicodeWrap(dVar.getText() != null ? dVar.getText() : ""));
            return spannableStringBuilder;
        }

        @Override // androidx.core.app.v.s
        public void restoreFromCompatExtras(@NonNull Bundle bundle) {
            super.restoreFromCompatExtras(bundle);
            this.f12429d.clear();
            if (bundle.containsKey(v.EXTRA_MESSAGING_STYLE_USER)) {
                this.f12431f = k0.fromBundle(bundle.getBundle(v.EXTRA_MESSAGING_STYLE_USER));
            } else {
                this.f12431f = new k0.c().setName(bundle.getString(v.EXTRA_SELF_DISPLAY_NAME)).build();
            }
            CharSequence charSequence = bundle.getCharSequence(v.EXTRA_CONVERSATION_TITLE);
            this.f12432g = charSequence;
            if (charSequence == null) {
                this.f12432g = bundle.getCharSequence(v.EXTRA_HIDDEN_CONVERSATION_TITLE);
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray(v.EXTRA_MESSAGES);
            if (parcelableArray != null) {
                this.f12429d.addAll(d.c(parcelableArray));
            }
            Parcelable[] parcelableArray2 = bundle.getParcelableArray(v.EXTRA_HISTORIC_MESSAGES);
            if (parcelableArray2 != null) {
                this.f12430e.addAll(d.c(parcelableArray2));
            }
            if (bundle.containsKey(v.EXTRA_IS_GROUP_CONVERSATION)) {
                this.f12433h = Boolean.valueOf(bundle.getBoolean(v.EXTRA_IS_GROUP_CONVERSATION));
            }
        }

        @NonNull
        public r setConversationTitle(CharSequence charSequence) {
            this.f12432g = charSequence;
            return this;
        }

        @NonNull
        public r setGroupConversation(boolean z10) {
            this.f12433h = Boolean.valueOf(z10);
            return this;
        }

        @Deprecated
        public r(@NonNull CharSequence charSequence) {
            this.f12431f = new k0.c().setName(charSequence).build();
        }

        public static final class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final CharSequence f12434a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final long f12435b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final k0 f12436c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public Bundle f12437d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public String f12438e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public Uri f12439f;

            public static class a {
                public static Notification.MessagingStyle.Message a(CharSequence charSequence, long j10, CharSequence charSequence2) {
                    return new Notification.MessagingStyle.Message(charSequence, j10, charSequence2);
                }

                public static Notification.MessagingStyle.Message b(Notification.MessagingStyle.Message message, String str, Uri uri) {
                    return message.setData(str, uri);
                }
            }

            public static class b {
                public static Parcelable a(Person person) {
                    return person;
                }

                public static Notification.MessagingStyle.Message b(CharSequence charSequence, long j10, Person person) {
                    return new Notification.MessagingStyle.Message(charSequence, j10, person);
                }
            }

            public d(CharSequence charSequence, long j10, k0 k0Var) {
                this.f12437d = new Bundle();
                this.f12434a = charSequence;
                this.f12435b = j10;
                this.f12436c = k0Var;
            }

            public static Bundle[] a(List list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    bundleArr[i10] = ((d) list.get(i10)).e();
                }
                return bundleArr;
            }

            public static d b(Bundle bundle) {
                try {
                    if (bundle.containsKey("text") && bundle.containsKey("time")) {
                        d dVar = new d(bundle.getCharSequence("text"), bundle.getLong("time"), bundle.containsKey("person") ? k0.fromBundle(bundle.getBundle("person")) : (!bundle.containsKey("sender_person") || Build.VERSION.SDK_INT < 28) ? bundle.containsKey("sender") ? new k0.c().setName(bundle.getCharSequence("sender")).build() : null : k0.fromAndroidPerson(u.a(bundle.getParcelable("sender_person"))));
                        if (bundle.containsKey("type") && bundle.containsKey(ShareConstants.MEDIA_URI)) {
                            dVar.setData(bundle.getString("type"), (Uri) bundle.getParcelable(ShareConstants.MEDIA_URI));
                        }
                        if (bundle.containsKey(AppLinks.KEY_NAME_EXTRAS)) {
                            dVar.getExtras().putAll(bundle.getBundle(AppLinks.KEY_NAME_EXTRAS));
                        }
                        return dVar;
                    }
                } catch (ClassCastException unused) {
                }
                return null;
            }

            public static List c(Parcelable[] parcelableArr) {
                d dVarB;
                ArrayList arrayList = new ArrayList(parcelableArr.length);
                for (Parcelable parcelable : parcelableArr) {
                    if ((parcelable instanceof Bundle) && (dVarB = b((Bundle) parcelable)) != null) {
                        arrayList.add(dVarB);
                    }
                }
                return arrayList;
            }

            public Notification.MessagingStyle.Message d() {
                Notification.MessagingStyle.Message messageA;
                k0 person = getPerson();
                if (Build.VERSION.SDK_INT >= 28) {
                    messageA = b.b(getText(), getTimestamp(), person != null ? person.toAndroidPerson() : null);
                } else {
                    messageA = a.a(getText(), getTimestamp(), person != null ? person.getName() : null);
                }
                if (getDataMimeType() != null) {
                    a.b(messageA, getDataMimeType(), getDataUri());
                }
                return messageA;
            }

            public final Bundle e() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.f12434a;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong("time", this.f12435b);
                k0 k0Var = this.f12436c;
                if (k0Var != null) {
                    bundle.putCharSequence("sender", k0Var.getName());
                    if (Build.VERSION.SDK_INT >= 28) {
                        bundle.putParcelable("sender_person", b.a(this.f12436c.toAndroidPerson()));
                    } else {
                        bundle.putBundle("person", this.f12436c.toBundle());
                    }
                }
                String str = this.f12438e;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.f12439f;
                if (uri != null) {
                    bundle.putParcelable(ShareConstants.MEDIA_URI, uri);
                }
                Bundle bundle2 = this.f12437d;
                if (bundle2 != null) {
                    bundle.putBundle(AppLinks.KEY_NAME_EXTRAS, bundle2);
                }
                return bundle;
            }

            public String getDataMimeType() {
                return this.f12438e;
            }

            public Uri getDataUri() {
                return this.f12439f;
            }

            @NonNull
            public Bundle getExtras() {
                return this.f12437d;
            }

            public k0 getPerson() {
                return this.f12436c;
            }

            @Deprecated
            public CharSequence getSender() {
                k0 k0Var = this.f12436c;
                if (k0Var == null) {
                    return null;
                }
                return k0Var.getName();
            }

            public CharSequence getText() {
                return this.f12434a;
            }

            public long getTimestamp() {
                return this.f12435b;
            }

            @NonNull
            public d setData(String str, Uri uri) {
                this.f12438e = str;
                this.f12439f = uri;
                return this;
            }

            @Deprecated
            public d(CharSequence charSequence, long j10, CharSequence charSequence2) {
                this(charSequence, j10, new k0.c().setName(charSequence2).build());
            }
        }

        @NonNull
        public r addMessage(CharSequence charSequence, long j10, k0 k0Var) {
            addMessage(new d(charSequence, j10, k0Var));
            return this;
        }

        @NonNull
        public r addMessage(d dVar) {
            if (dVar != null) {
                this.f12429d.add(dVar);
                if (this.f12429d.size() > 25) {
                    this.f12429d.remove(0);
                }
            }
            return this;
        }

        public r(@NonNull k0 k0Var) {
            if (!TextUtils.isEmpty(k0Var.getName())) {
                this.f12431f = k0Var;
                return;
            }
            throw new IllegalArgumentException("User's name must not be empty.");
        }
    }
}
