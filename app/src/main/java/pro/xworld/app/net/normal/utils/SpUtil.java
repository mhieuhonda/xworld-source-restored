package pro.xworld.app.net.normal.utils;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.i;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.m;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.net.normal.NetHelper;
import wb.e;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00028\u00000\u0002B+\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00028\u0000H\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ&\u0010\u0015\u001a\u00028\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0018\u001a\u00020\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0006\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lpro/xworld/app/net/normal/utils/SpUtil;", o5.a.GPS_DIRECTION_TRUE, "Lwb/e;", "", "", v8.a.DID_METHOD_KEY, "defaultValue", "pref", "", "useCommit", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Z)V", "name", "value", "putSharePreferences", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "default", "getSharePreferences", "thisRef", "Lkotlin/reflect/m;", "property", "getValue", "(Ljava/lang/Object;Lkotlin/reflect/m;)Ljava/lang/Object;", "", "setValue", "(Ljava/lang/Object;Lkotlin/reflect/m;Ljava/lang/Object;)V", "Ljava/lang/String;", "Ljava/lang/Object;", "Z", "Landroid/content/SharedPreferences;", "prefs$delegate", "Lkotlin/i;", "getPrefs", "()Landroid/content/SharedPreferences;", "prefs", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SpUtil<T> implements e {
    private final T defaultValue;

    @NotNull
    private final String key;

    @NotNull
    private final String pref;

    /* JADX INFO: renamed from: prefs$delegate, reason: from kotlin metadata */
    @NotNull
    private final i prefs;
    private final boolean useCommit;

    public SpUtil(@NotNull String key, T t10, @NotNull String pref, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(pref, "pref");
        this.key = key;
        this.defaultValue = t10;
        this.pref = pref;
        this.useCommit = z10;
        this.prefs = j.lazy(new Function0() { // from class: pro.xworld.app.net.normal.utils.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SpUtil.prefs_delegate$lambda$0(this.f38109a);
            }
        });
    }

    private final SharedPreferences getPrefs() {
        Object value = this.prefs.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SharedPreferences) value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final T getSharePreferences(String name, T t10) {
        SharedPreferences prefs = getPrefs();
        if (t10 instanceof Long) {
            return (T) Long.valueOf(prefs.getLong(name, ((Number) t10).longValue()));
        }
        if (t10 instanceof String) {
            return (T) prefs.getString(name, (String) t10);
        }
        if (t10 instanceof Integer) {
            return (T) Integer.valueOf(prefs.getInt(name, ((Number) t10).intValue()));
        }
        if (t10 instanceof Boolean) {
            return (T) Boolean.valueOf(prefs.getBoolean(name, ((Boolean) t10).booleanValue()));
        }
        if (t10 instanceof Float) {
            return (T) Float.valueOf(prefs.getFloat(name, ((Number) t10).floatValue()));
        }
        throw new IllegalArgumentException("Type Error, cannot be got!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences prefs_delegate$lambda$0(SpUtil spUtil) {
        return NetHelper.Companion.getInstance().getContext().getSharedPreferences(spUtil.pref, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ApplySharedPref"})
    private final Object putSharePreferences(String name, T value) {
        SharedPreferences.Editor editorPutFloat;
        SharedPreferences.Editor editorEdit = getPrefs().edit();
        if (value instanceof Long) {
            editorPutFloat = editorEdit.putLong(name, ((Number) value).longValue());
        } else if (value instanceof String) {
            editorPutFloat = editorEdit.putString(name, (String) value);
        } else if (value instanceof Integer) {
            editorPutFloat = editorEdit.putInt(name, ((Number) value).intValue());
        } else if (value instanceof Boolean) {
            editorPutFloat = editorEdit.putBoolean(name, ((Boolean) value).booleanValue());
        } else {
            if (!(value instanceof Float)) {
                throw new IllegalArgumentException("Type Error, cannot be saved!");
            }
            editorPutFloat = editorEdit.putFloat(name, ((Number) value).floatValue());
        }
        if (this.useCommit) {
            return Boolean.valueOf(editorPutFloat.commit());
        }
        editorPutFloat.apply();
        return Unit.INSTANCE;
    }

    @Override // wb.e, wb.d
    public T getValue(Object thisRef, @NotNull m property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return getSharePreferences(this.key, this.defaultValue);
    }

    @Override // wb.e
    public void setValue(Object thisRef, @NotNull m property, T value) {
        Intrinsics.checkNotNullParameter(property, "property");
        putSharePreferences(this.key, value);
    }

    public /* synthetic */ SpUtil(String str, Object obj, String str2, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, obj, (i10 & 4) != 0 ? "default" : str2, (i10 & 8) != 0 ? false : z10);
    }
}
