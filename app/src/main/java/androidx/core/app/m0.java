package androidx.core.app;

import android.app.RemoteInput;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class m0 {
    public static final int EDIT_CHOICES_BEFORE_SENDING_AUTO = 0;
    public static final int EDIT_CHOICES_BEFORE_SENDING_DISABLED = 1;
    public static final int EDIT_CHOICES_BEFORE_SENDING_ENABLED = 2;
    public static final String EXTRA_RESULTS_DATA = "android.remoteinput.resultsData";
    public static final String RESULTS_CLIP_LABEL = "android.remoteinput.results";
    public static final int SOURCE_CHOICE = 1;
    public static final int SOURCE_FREE_FORM_INPUT = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f12306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence[] f12307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f12310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Set f12311g;

    public static class a {
        public static void a(Object obj, Intent intent, Bundle bundle) {
            RemoteInput.addResultsToIntent((RemoteInput[]) obj, intent, bundle);
        }

        public static m0 b(Object obj) {
            Set<String> setB;
            RemoteInput remoteInput = (RemoteInput) obj;
            e eVarAddExtras = new e(remoteInput.getResultKey()).setLabel(remoteInput.getLabel()).setChoices(remoteInput.getChoices()).setAllowFreeFormInput(remoteInput.getAllowFreeFormInput()).addExtras(remoteInput.getExtras());
            if (Build.VERSION.SDK_INT >= 26 && (setB = b.b(remoteInput)) != null) {
                Iterator<String> it = setB.iterator();
                while (it.hasNext()) {
                    eVarAddExtras.setAllowDataType(it.next(), true);
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                eVarAddExtras.setEditChoicesBeforeSending(d.a(remoteInput));
            }
            return eVarAddExtras.build();
        }

        public static Bundle c(Intent intent) {
            return RemoteInput.getResultsFromIntent(intent);
        }

        public static RemoteInput fromCompat(m0 m0Var) {
            Set<String> allowedDataTypes;
            RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(m0Var.getResultKey()).setLabel(m0Var.getLabel()).setChoices(m0Var.getChoices()).setAllowFreeFormInput(m0Var.getAllowFreeFormInput()).addExtras(m0Var.getExtras());
            if (Build.VERSION.SDK_INT >= 26 && (allowedDataTypes = m0Var.getAllowedDataTypes()) != null) {
                Iterator<String> it = allowedDataTypes.iterator();
                while (it.hasNext()) {
                    b.d(builderAddExtras, it.next(), true);
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                d.b(builderAddExtras, m0Var.getEditChoicesBeforeSending());
            }
            return builderAddExtras.build();
        }
    }

    public static class b {
        public static void a(m0 m0Var, Intent intent, Map<String, Uri> map) {
            RemoteInput.addDataResultToIntent(m0.a(m0Var), intent, map);
        }

        public static Set<String> b(Object obj) {
            return ((RemoteInput) obj).getAllowedDataTypes();
        }

        public static Map<String, Uri> c(Intent intent, String str) {
            return RemoteInput.getDataResultsFromIntent(intent, str);
        }

        public static RemoteInput.Builder d(RemoteInput.Builder builder, String str, boolean z10) {
            return builder.setAllowDataType(str, z10);
        }
    }

    public static class c {
        public static int a(Intent intent) {
            return RemoteInput.getResultsSource(intent);
        }

        public static void b(Intent intent, int i10) {
            RemoteInput.setResultsSource(intent, i10);
        }
    }

    public static class d {
        public static int a(Object obj) {
            return ((RemoteInput) obj).getEditChoicesBeforeSending();
        }

        public static RemoteInput.Builder b(RemoteInput.Builder builder, int i10) {
            return builder.setEditChoicesBeforeSending(i10);
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12312a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CharSequence f12315d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public CharSequence[] f12316e;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Set f12313b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bundle f12314c = new Bundle();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f12317f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f12318g = 0;

        public e(@NonNull String str) {
            if (str == null) {
                throw new IllegalArgumentException("Result key can't be null");
            }
            this.f12312a = str;
        }

        @NonNull
        public e addExtras(@NonNull Bundle bundle) {
            if (bundle != null) {
                this.f12314c.putAll(bundle);
            }
            return this;
        }

        @NonNull
        public m0 build() {
            return new m0(this.f12312a, this.f12315d, this.f12316e, this.f12317f, this.f12318g, this.f12314c, this.f12313b);
        }

        @NonNull
        public Bundle getExtras() {
            return this.f12314c;
        }

        @NonNull
        public e setAllowDataType(@NonNull String str, boolean z10) {
            if (z10) {
                this.f12313b.add(str);
                return this;
            }
            this.f12313b.remove(str);
            return this;
        }

        @NonNull
        public e setAllowFreeFormInput(boolean z10) {
            this.f12317f = z10;
            return this;
        }

        @NonNull
        public e setChoices(CharSequence[] charSequenceArr) {
            this.f12316e = charSequenceArr;
            return this;
        }

        @NonNull
        public e setEditChoicesBeforeSending(int i10) {
            this.f12318g = i10;
            return this;
        }

        @NonNull
        public e setLabel(CharSequence charSequence) {
            this.f12315d = charSequence;
            return this;
        }
    }

    public m0(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z10, int i10, Bundle bundle, Set set) {
        this.f12305a = str;
        this.f12306b = charSequence;
        this.f12307c = charSequenceArr;
        this.f12308d = z10;
        this.f12309e = i10;
        this.f12310f = bundle;
        this.f12311g = set;
        if (getEditChoicesBeforeSending() == 2 && !getAllowFreeFormInput()) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    public static RemoteInput a(m0 m0Var) {
        return a.fromCompat(m0Var);
    }

    public static void addDataResultToIntent(@NonNull m0 m0Var, @NonNull Intent intent, @NonNull Map<String, Uri> map) {
        if (Build.VERSION.SDK_INT >= 26) {
            b.a(m0Var, intent, map);
            return;
        }
        Intent intentD = d(intent);
        if (intentD == null) {
            intentD = new Intent();
        }
        for (Map.Entry<String, Uri> entry : map.entrySet()) {
            String key = entry.getKey();
            Uri value = entry.getValue();
            if (key != null) {
                Bundle bundleExtra = intentD.getBundleExtra(e(key));
                if (bundleExtra == null) {
                    bundleExtra = new Bundle();
                }
                bundleExtra.putString(m0Var.getResultKey(), value.toString());
                intentD.putExtra(e(key), bundleExtra);
            }
        }
        intent.setClipData(ClipData.newIntent(RESULTS_CLIP_LABEL, intentD));
    }

    public static void addResultsToIntent(@NonNull m0[] m0VarArr, @NonNull Intent intent, @NonNull Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 26) {
            a.a(b(m0VarArr), intent, bundle);
            return;
        }
        Bundle resultsFromIntent = getResultsFromIntent(intent);
        int resultsSource = getResultsSource(intent);
        if (resultsFromIntent != null) {
            resultsFromIntent.putAll(bundle);
            bundle = resultsFromIntent;
        }
        for (m0 m0Var : m0VarArr) {
            Map<String, Uri> dataResultsFromIntent = getDataResultsFromIntent(intent, m0Var.getResultKey());
            a.a(b(new m0[]{m0Var}), intent, bundle);
            if (dataResultsFromIntent != null) {
                addDataResultToIntent(m0Var, intent, dataResultsFromIntent);
            }
        }
        setResultsSource(intent, resultsSource);
    }

    public static RemoteInput[] b(m0[] m0VarArr) {
        if (m0VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[m0VarArr.length];
        for (int i10 = 0; i10 < m0VarArr.length; i10++) {
            remoteInputArr[i10] = a(m0VarArr[i10]);
        }
        return remoteInputArr;
    }

    public static m0 c(RemoteInput remoteInput) {
        return a.b(remoteInput);
    }

    public static Intent d(Intent intent) {
        ClipData clipData = intent.getClipData();
        if (clipData == null) {
            return null;
        }
        ClipDescription description = clipData.getDescription();
        if (description.hasMimeType("text/vnd.android.intent") && description.getLabel().toString().contentEquals(RESULTS_CLIP_LABEL)) {
            return clipData.getItemAt(0).getIntent();
        }
        return null;
    }

    public static String e(String str) {
        return "android.remoteinput.dataTypeResultsData" + str;
    }

    public static Map<String, Uri> getDataResultsFromIntent(@NonNull Intent intent, @NonNull String str) {
        String string;
        if (Build.VERSION.SDK_INT >= 26) {
            return b.c(intent, str);
        }
        Intent intentD = d(intent);
        if (intentD == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str2 : intentD.getExtras().keySet()) {
            if (str2.startsWith("android.remoteinput.dataTypeResultsData")) {
                String strSubstring = str2.substring(39);
                if (!strSubstring.isEmpty() && (string = intentD.getBundleExtra(str2).getString(str)) != null && !string.isEmpty()) {
                    map.put(strSubstring, Uri.parse(string));
                }
            }
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    public static Bundle getResultsFromIntent(@NonNull Intent intent) {
        return a.c(intent);
    }

    public static int getResultsSource(@NonNull Intent intent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return c.a(intent);
        }
        Intent intentD = d(intent);
        if (intentD == null) {
            return 0;
        }
        return intentD.getExtras().getInt("android.remoteinput.resultsSource", 0);
    }

    public static void setResultsSource(@NonNull Intent intent, int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            c.b(intent, i10);
            return;
        }
        Intent intentD = d(intent);
        if (intentD == null) {
            intentD = new Intent();
        }
        intentD.putExtra("android.remoteinput.resultsSource", i10);
        intent.setClipData(ClipData.newIntent(RESULTS_CLIP_LABEL, intentD));
    }

    public boolean getAllowFreeFormInput() {
        return this.f12308d;
    }

    public Set<String> getAllowedDataTypes() {
        return this.f12311g;
    }

    public CharSequence[] getChoices() {
        return this.f12307c;
    }

    public int getEditChoicesBeforeSending() {
        return this.f12309e;
    }

    @NonNull
    public Bundle getExtras() {
        return this.f12310f;
    }

    public CharSequence getLabel() {
        return this.f12306b;
    }

    @NonNull
    public String getResultKey() {
        return this.f12305a;
    }

    public boolean isDataOnly() {
        if (getAllowFreeFormInput()) {
            return false;
        }
        return ((getChoices() != null && getChoices().length != 0) || getAllowedDataTypes() == null || getAllowedDataTypes().isEmpty()) ? false : true;
    }
}
