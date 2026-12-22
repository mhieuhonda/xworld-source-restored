package com.vk.id.internal.auth;

import android.R;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.facebook.internal.ServerProtocol;
import com.facebook.login.CustomTabLoginMethodHandler;
import com.facebook.share.internal.ShareConstants;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import com.vk.id.internal.auth.g;
import com.vk.silentauth.SilentAuthInfo;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ*\u0010\u001f\u001a\u00020\u001e2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002\u0082\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0000\u001a\u0004\b\u0003\u0010\u0001¢\u0006\u0004\b\u001f\u0010 J*\u0010!\u001a\u00020\u001e2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002\u0082\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0000\u001a\u0004\b\u0003\u0010\u0001¢\u0006\u0004\b!\u0010 J\u0017\u0010\"\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010 R\u0016\u0010$\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010#R\u0016\u0010%\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010&R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010)¨\u0006,"}, d2 = {"Lcom/vk/id/internal/auth/AuthActivity;", "Landroid/app/Activity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onResume", "onPause", "outState", "onSaveInstanceState", "finish", "g", "data", "e", "Landroid/net/Uri;", ShareConstants.MEDIA_URI, "Lcom/vk/id/internal/auth/g;", "f", "(Landroid/net/Uri;)Lcom/vk/id/internal/auth/g;", "Lorg/json/JSONObject;", "payloadJson", "a", "(Lorg/json/JSONObject;)Lcom/vk/id/internal/auth/g;", "", "c", "(Landroid/content/Intent;)Z", "d", "b", "Z", "authWasStarted", "isWaitingForAuthResult", "Landroid/content/Intent;", "authIntent", "Lta/a;", "Lta/a;", "logger", "Companion", "vkid_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAuthActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthActivity.kt\ncom/vk/id/internal/auth/AuthActivity\n+ 2 VKIDLog.kt\ncom/vk/id/internal/log/VKIDLogKt\n+ 3 VKIDTokenPayload.kt\ncom/vk/id/internal/auth/VKIDTokenPayloadKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,220:1\n34#2:221\n20#3,5:222\n1#4:227\n*S KotlinDebug\n*F\n+ 1 AuthActivity.kt\ncom/vk/id/internal/auth/AuthActivity\n*L\n35#1:221\n118#1:222,5\n*E\n"})
public final class AuthActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public boolean authWasStarted;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public boolean isWaitingForAuthResult;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public Intent authIntent;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final ta.a logger;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.vk.id.internal.auth.AuthActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startForAuth$vkid_release(@NotNull Context context, @NotNull Intent authIntent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(authIntent, "authIntent");
            Intent intentPutExtra = new Intent(context, (Class<?>) AuthActivity.class).putExtra("KEY_AUTH_INTENT", authIntent).putExtra("KEY_START_AUTH", true);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            ra.g.INSTANCE.addNewTaskFlag(intentPutExtra, context);
            intentPutExtra.addFlags(65536);
            context.startActivity(intentPutExtra);
        }

        public Companion() {
        }
    }

    public AuthActivity() {
        com.vk.id.internal.log.d dVar = com.vk.id.internal.log.d.INSTANCE;
        String simpleName = AuthActivity.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.logger = dVar.createLoggerForTag$vkid_release(simpleName);
    }

    public final g a(JSONObject payloadJson) {
        String strOptString = payloadJson.optString(SilentAuthInfo.KEY_UUID);
        long jOptLong = payloadJson.optLong(SilentAuthInfo.KEY_TTL, 0L);
        long jCurrentTimeMillis = jOptLong > 0 ? System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(jOptLong) : -1L;
        JSONObject jSONObjectOptJSONObject = payloadJson.optJSONObject(SilentAuthInfo.KEY_USER);
        JSONObject jSONObjectOptJSONObject2 = payloadJson.optJSONObject(CustomTabLoginMethodHandler.OAUTH_DIALOG);
        String strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString(ru.ok.android.sdk.d.PARAM_CODE) : null;
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        String strOptString3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString(ServerProtocol.DIALOG_PARAM_STATE) : null;
        if (strOptString3 == null) {
            strOptString3 = "";
        }
        Intrinsics.checkNotNull(strOptString);
        long jOptLong2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optLong("id") : 0L;
        String strOptString4 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(SilentAuthInfo.KEY_FIRST_NAME) : null;
        if (strOptString4 == null) {
            strOptString4 = "";
        }
        String strOptString5 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(SilentAuthInfo.KEY_LAST_NAME) : null;
        if (strOptString5 == null) {
            strOptString5 = "";
        }
        return new g.e(strOptString, jCurrentTimeMillis, jOptLong2, strOptString4, strOptString5, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(SilentAuthInfo.KEY_AVATAR) : null, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("phone") : null, jSONObjectOptJSONObject2 != null ? new g.d(strOptString2, strOptString3, "") : null);
    }

    public final boolean b(Intent intent) {
        Intent intent2 = Build.VERSION.SDK_INT >= 33 ? (Intent) intent.getParcelableExtra("KEY_AUTH_INTENT", Intent.class) : (Intent) intent.getParcelableExtra("KEY_AUTH_INTENT");
        this.authIntent = intent2;
        try {
            startActivity(intent2, androidx.core.app.c.makeCustomAnimation(this, R.anim.fade_in, R.anim.fade_out).toBundle());
            return true;
        } catch (ActivityNotFoundException e10) {
            this.logger.error("Can't start auth", e10);
            return false;
        }
    }

    public final boolean c(Intent intent) {
        return intent != null && intent.getBooleanExtra("KEY_START_AUTH", false);
    }

    public final boolean d(Intent intent) {
        Uri data;
        return ((intent == null || (data = intent.getData()) == null) ? null : data.getScheme()) != null;
    }

    public final void e(Intent data) {
        if (data == null) {
            return;
        }
        c.INSTANCE.onAuthResult$vkid_release(f(data.getData()));
    }

    public final g f(Uri uri) {
        if (uri == null) {
            return new g.a("AuthActivity opened with null uri", null);
        }
        try {
            String queryParameter = uri.getQueryParameter("payload");
            if (queryParameter == null) {
                queryParameter = "";
            }
            return a(new JSONObject(queryParameter));
        } catch (UnsupportedOperationException e10) {
            return new g.a("AuthActivity opened with invalid url: " + uri, e10);
        } catch (JSONException e11) {
            return new g.a("AuthActivity opened with invalid payload json: " + uri, e11);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        setResult(-1);
        overridePendingTransition(0, 0);
    }

    public final void g(Intent intent) {
        if (this.isWaitingForAuthResult || !c(intent)) {
            if (d(intent)) {
                e(intent);
                finish();
                this.isWaitingForAuthResult = false;
                return;
            }
            return;
        }
        if (!b(intent)) {
            finish();
        } else {
            this.isWaitingForAuthResult = true;
            this.authWasStarted = true;
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        overridePendingTransition(0, 0);
        super.onCreate(savedInstanceState);
        Intent intent = null;
        if (Build.VERSION.SDK_INT >= 33) {
            if (savedInstanceState != null) {
                intent = (Intent) savedInstanceState.getParcelable("KEY_AUTH_INTENT", Intent.class);
            }
        } else if (savedInstanceState != null) {
            intent = (Intent) savedInstanceState.getParcelable("KEY_AUTH_INTENT");
        }
        this.authIntent = intent;
        this.isWaitingForAuthResult = savedInstanceState != null ? savedInstanceState.getBoolean("KEY_WAITING_FOR_AUTH_RESULT", false) : false;
        g(getIntent());
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        PushAutoTrackHelper.onNewIntent(this, intent);
        super.onNewIntent(intent);
        g(intent);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.authWasStarted = false;
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (!this.isWaitingForAuthResult || this.authWasStarted) {
            return;
        }
        c.INSTANCE.onAuthResult$vkid_release(new g.b("User returns to auth activity without auth"));
        finish();
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("KEY_WAITING_FOR_AUTH_RESULT", this.isWaitingForAuthResult);
        outState.putParcelable("KEY_AUTH_INTENT", this.authIntent);
    }
}
