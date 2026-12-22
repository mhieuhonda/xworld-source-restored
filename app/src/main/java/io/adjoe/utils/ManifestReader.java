package io.adjoe.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v8.a;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/adjoe/utils/ManifestReader;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", a.DID_METHOD_KEY, "default", "readString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "readBoolean", "(Ljava/lang/String;Z)Z", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ManifestReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f28016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f28017b;

    public ManifestReader(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f28016a = context;
        this.f28017b = j.lazy(new Function0<Bundle>() { // from class: io.adjoe.utils.ManifestReader$bundle$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Bundle invoke() {
                return ManifestReader.access$getManifestMetaData(this.f28018a);
            }
        });
    }

    public static final Bundle access$getManifestMetaData(ManifestReader manifestReader) {
        manifestReader.getClass();
        try {
            return (Build.VERSION.SDK_INT >= 33 ? manifestReader.f28016a.getPackageManager().getApplicationInfo(manifestReader.f28016a.getPackageName(), PackageManager.ApplicationInfoFlags.of(128L)) : manifestReader.f28016a.getPackageManager().getApplicationInfo(manifestReader.f28016a.getPackageName(), 128)).metaData;
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* synthetic */ boolean readBoolean$default(ManifestReader manifestReader, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return manifestReader.readBoolean(str, z10);
    }

    public static /* synthetic */ String readString$default(ManifestReader manifestReader, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return manifestReader.readString(str, str2);
    }

    public final boolean readBoolean(@NotNull String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundle = (Bundle) this.f28017b.getValue();
        return bundle != null ? bundle.getBoolean(key, z10) : z10;
    }

    public final String readString(@NotNull String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundle = (Bundle) this.f28017b.getValue();
        if (bundle != null) {
            return bundle.getString(key, str);
        }
        return null;
    }
}
