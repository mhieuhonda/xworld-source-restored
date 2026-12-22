package io.adjoe.core.net;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class m7 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f26320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n7 f26321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f26322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f26323d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7(String str, n7 n7Var, Function1 function1, String str2) {
        super(1);
        this.f26320a = str;
        this.f26321b = n7Var;
        this.f26322c = function1;
        this.f26323d = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Activity activity = (Activity) obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setPackage("com.android.vending");
        Uri uri = Uri.parse(this.f26320a);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        intent.setData(uri);
        try {
            if (intent.resolveActivity(this.f26321b.f26358a.getPackageManager()) != null) {
                activity.startActivityForResult(intent, 0);
                this.f26322c.invoke(Boolean.TRUE);
            } else {
                n7 n7Var = this.f26321b;
                this.f26322c.invoke(Boolean.valueOf(yf.b(n7Var.f26358a, this.f26323d)));
            }
        } catch (ActivityNotFoundException unused) {
            n7 n7Var2 = this.f26321b;
            this.f26322c.invoke(Boolean.valueOf(yf.b(n7Var2.f26358a, this.f26323d)));
        }
        return Unit.INSTANCE;
    }
}
