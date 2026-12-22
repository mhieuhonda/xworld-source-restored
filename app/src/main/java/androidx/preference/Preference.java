package androidx.preference;

import android.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.core.view.accessibility.m0;
import androidx.core.view.q1;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.apache.http.message.r;
import v4.k;

/* JADX INFO: loaded from: classes3.dex */
public class Preference implements Comparable<Preference> {
    public static final int DEFAULT_ORDER = Integer.MAX_VALUE;
    public boolean A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f14416B;
    public boolean C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f14417D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f14418E;
    public int F;
    public int G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public List f14419H;
    public PreferenceGroup I;
    public boolean J;
    public boolean K;
    public d L;
    public e M;
    public final View.OnClickListener N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.preference.d f14421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.preference.b f14422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f14423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f14427h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f14428i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14429j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f14430k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f14431l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Intent f14432m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f14433n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Bundle f14434o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f14435p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f14436q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f14437r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f14438s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f14439t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f14440u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f14441v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f14442w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f14443x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f14444y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f14445z;

    public static class BaseSavedState extends AbsSavedState {

        @NonNull
        public static final Parcelable.Creator<BaseSavedState> CREATOR = new a();

        public class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public BaseSavedState createFromParcel(Parcel parcel) {
                return new BaseSavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public BaseSavedState[] newArray(int i10) {
                return new BaseSavedState[i10];
            }
        }

        public BaseSavedState(Parcel parcel) {
            super(parcel);
        }

        public BaseSavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Preference.this.performClick(view);
        }
    }

    public interface b {
    }

    public interface c {
    }

    public static class d implements View.OnCreateContextMenuListener, MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Preference f14447a;

        public d(Preference preference) {
            this.f14447a = preference;
        }

        @Override // android.view.View.OnCreateContextMenuListener
        public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            CharSequence summary = this.f14447a.getSummary();
            if (!this.f14447a.isCopyingEnabled() || TextUtils.isEmpty(summary)) {
                return;
            }
            contextMenu.setHeaderTitle(summary);
            contextMenu.add(0, 0, 0, R$string.copy).setOnMenuItemClickListener(this);
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            ClipboardManager clipboardManager = (ClipboardManager) this.f14447a.getContext().getSystemService("clipboard");
            CharSequence summary = this.f14447a.getSummary();
            clipboardManager.setPrimaryClip(ClipData.newPlainText("Preference", summary));
            Toast.makeText(this.f14447a.getContext(), this.f14447a.getContext().getString(R$string.preference_copied, summary), 0).show();
            return true;
        }
    }

    public interface e {
        CharSequence provideSummary(@NonNull Preference preference);
    }

    public Preference(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f14425f = Integer.MAX_VALUE;
        this.f14426g = 0;
        this.f14435p = true;
        this.f14436q = true;
        this.f14438s = true;
        this.f14441v = true;
        this.f14442w = true;
        this.f14443x = true;
        this.f14444y = true;
        this.f14445z = true;
        this.f14416B = true;
        this.f14418E = true;
        this.F = R$layout.preference;
        this.N = new a();
        this.f14420a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Preference, i10, i11);
        this.f14429j = k.getResourceId(typedArrayObtainStyledAttributes, R$styleable.Preference_icon, R$styleable.Preference_android_icon, 0);
        this.f14431l = k.getString(typedArrayObtainStyledAttributes, R$styleable.Preference_key, R$styleable.Preference_android_key);
        this.f14427h = k.getText(typedArrayObtainStyledAttributes, R$styleable.Preference_title, R$styleable.Preference_android_title);
        this.f14428i = k.getText(typedArrayObtainStyledAttributes, R$styleable.Preference_summary, R$styleable.Preference_android_summary);
        this.f14425f = k.getInt(typedArrayObtainStyledAttributes, R$styleable.Preference_order, R$styleable.Preference_android_order, Integer.MAX_VALUE);
        this.f14433n = k.getString(typedArrayObtainStyledAttributes, R$styleable.Preference_fragment, R$styleable.Preference_android_fragment);
        this.F = k.getResourceId(typedArrayObtainStyledAttributes, R$styleable.Preference_layout, R$styleable.Preference_android_layout, R$layout.preference);
        this.G = k.getResourceId(typedArrayObtainStyledAttributes, R$styleable.Preference_widgetLayout, R$styleable.Preference_android_widgetLayout, 0);
        this.f14435p = k.getBoolean(typedArrayObtainStyledAttributes, R$styleable.Preference_enabled, R$styleable.Preference_android_enabled, true);
        this.f14436q = k.getBoolean(typedArrayObtainStyledAttributes, R$styleable.Preference_selectable, R$styleable.Preference_android_selectable, true);
        this.f14438s = k.getBoolean(typedArrayObtainStyledAttributes, R$styleable.Preference_persistent, R$styleable.Preference_android_persistent, true);
        this.f14439t = k.getString(typedArrayObtainStyledAttributes, R$styleable.Preference_dependency, R$styleable.Preference_android_dependency);
        int i12 = R$styleable.Preference_allowDividerAbove;
        this.f14444y = k.getBoolean(typedArrayObtainStyledAttributes, i12, i12, this.f14436q);
        int i13 = R$styleable.Preference_allowDividerBelow;
        this.f14445z = k.getBoolean(typedArrayObtainStyledAttributes, i13, i13, this.f14436q);
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.Preference_defaultValue)) {
            this.f14440u = onGetDefaultValue(typedArrayObtainStyledAttributes, R$styleable.Preference_defaultValue);
        } else if (typedArrayObtainStyledAttributes.hasValue(R$styleable.Preference_android_defaultValue)) {
            this.f14440u = onGetDefaultValue(typedArrayObtainStyledAttributes, R$styleable.Preference_android_defaultValue);
        }
        this.f14418E = k.getBoolean(typedArrayObtainStyledAttributes, R$styleable.Preference_shouldDisableView, R$styleable.Preference_android_shouldDisableView, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R$styleable.Preference_singleLineTitle);
        this.A = zHasValue;
        if (zHasValue) {
            this.f14416B = k.getBoolean(typedArrayObtainStyledAttributes, R$styleable.Preference_singleLineTitle, R$styleable.Preference_android_singleLineTitle, true);
        }
        this.C = k.getBoolean(typedArrayObtainStyledAttributes, R$styleable.Preference_iconSpaceReserved, R$styleable.Preference_android_iconSpaceReserved, false);
        int i14 = R$styleable.Preference_isPreferenceVisible;
        this.f14443x = k.getBoolean(typedArrayObtainStyledAttributes, i14, i14, true);
        int i15 = R$styleable.Preference_enableCopying;
        this.f14417D = k.getBoolean(typedArrayObtainStyledAttributes, i15, i15, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void a(PreferenceGroup preferenceGroup) {
        if (preferenceGroup != null && this.I != null) {
            throw new IllegalStateException("This preference already has a parent. You must remove the existing parent before assigning a new one.");
        }
        this.I = preferenceGroup;
    }

    public final void b() {
        if (getPreferenceDataStore() != null) {
            onSetInitialValue(true, this.f14440u);
            return;
        }
        if (shouldPersist() && getSharedPreferences().contains(this.f14431l)) {
            onSetInitialValue(true, null);
            return;
        }
        Object obj = this.f14440u;
        if (obj != null) {
            onSetInitialValue(false, obj);
        }
    }

    public StringBuilder c() {
        StringBuilder sb2 = new StringBuilder();
        CharSequence title = getTitle();
        if (!TextUtils.isEmpty(title)) {
            sb2.append(title);
            sb2.append(r.SP);
        }
        CharSequence summary = getSummary();
        if (!TextUtils.isEmpty(summary)) {
            sb2.append(summary);
            sb2.append(r.SP);
        }
        if (sb2.length() > 0) {
            sb2.setLength(sb2.length() - 1);
        }
        return sb2;
    }

    public boolean callChangeListener(Object obj) {
        return true;
    }

    public long d() {
        return this.f14423d;
    }

    public void dispatchRestoreInstanceState(Bundle bundle) {
        Parcelable parcelable;
        if (!hasKey() || (parcelable = bundle.getParcelable(this.f14431l)) == null) {
            return;
        }
        this.K = false;
        onRestoreInstanceState(parcelable);
        if (!this.K) {
            throw new IllegalStateException("Derived class did not call super.onRestoreInstanceState()");
        }
    }

    public void dispatchSaveInstanceState(Bundle bundle) {
        if (hasKey()) {
            this.K = false;
            Parcelable parcelableOnSaveInstanceState = onSaveInstanceState();
            if (!this.K) {
                throw new IllegalStateException("Derived class did not call super.onSaveInstanceState()");
            }
            if (parcelableOnSaveInstanceState != null) {
                bundle.putParcelable(this.f14431l, parcelableOnSaveInstanceState);
            }
        }
    }

    public final void e() {
        if (TextUtils.isEmpty(this.f14439t)) {
            return;
        }
        Preference preferenceFindPreferenceInHierarchy = findPreferenceInHierarchy(this.f14439t);
        if (preferenceFindPreferenceInHierarchy != null) {
            preferenceFindPreferenceInHierarchy.f(this);
            return;
        }
        throw new IllegalStateException("Dependency \"" + this.f14439t + "\" not found for preference \"" + this.f14431l + "\" (title: \"" + ((Object) this.f14427h) + "\"");
    }

    public final void f(Preference preference) {
        if (this.f14419H == null) {
            this.f14419H = new ArrayList();
        }
        this.f14419H.add(preference);
        preference.onDependencyChanged(this, shouldDisableDependents());
    }

    public <T extends Preference> T findPreferenceInHierarchy(@NonNull String str) {
        androidx.preference.d dVar = this.f14421b;
        if (dVar == null) {
            return null;
        }
        return (T) dVar.findPreference(str);
    }

    public void g() {
        if (TextUtils.isEmpty(this.f14431l)) {
            throw new IllegalStateException("Preference does not have a key assigned.");
        }
        this.f14437r = true;
    }

    @NonNull
    public Context getContext() {
        return this.f14420a;
    }

    public String getDependency() {
        return this.f14439t;
    }

    @NonNull
    public Bundle getExtras() {
        if (this.f14434o == null) {
            this.f14434o = new Bundle();
        }
        return this.f14434o;
    }

    public String getFragment() {
        return this.f14433n;
    }

    public Drawable getIcon() {
        int i10;
        if (this.f14430k == null && (i10 = this.f14429j) != 0) {
            this.f14430k = o1.a.getDrawable(this.f14420a, i10);
        }
        return this.f14430k;
    }

    public Intent getIntent() {
        return this.f14432m;
    }

    public String getKey() {
        return this.f14431l;
    }

    public final int getLayoutResource() {
        return this.F;
    }

    public b getOnPreferenceChangeListener() {
        return null;
    }

    public c getOnPreferenceClickListener() {
        return null;
    }

    public int getOrder() {
        return this.f14425f;
    }

    public PreferenceGroup getParent() {
        return this.I;
    }

    public boolean getPersistedBoolean(boolean z10) {
        if (!shouldPersist()) {
            return z10;
        }
        androidx.preference.b preferenceDataStore = getPreferenceDataStore();
        return preferenceDataStore != null ? preferenceDataStore.getBoolean(this.f14431l, z10) : this.f14421b.getSharedPreferences().getBoolean(this.f14431l, z10);
    }

    public float getPersistedFloat(float f10) {
        if (!shouldPersist()) {
            return f10;
        }
        androidx.preference.b preferenceDataStore = getPreferenceDataStore();
        return preferenceDataStore != null ? preferenceDataStore.getFloat(this.f14431l, f10) : this.f14421b.getSharedPreferences().getFloat(this.f14431l, f10);
    }

    public int getPersistedInt(int i10) {
        if (!shouldPersist()) {
            return i10;
        }
        androidx.preference.b preferenceDataStore = getPreferenceDataStore();
        return preferenceDataStore != null ? preferenceDataStore.getInt(this.f14431l, i10) : this.f14421b.getSharedPreferences().getInt(this.f14431l, i10);
    }

    public long getPersistedLong(long j10) {
        if (!shouldPersist()) {
            return j10;
        }
        androidx.preference.b preferenceDataStore = getPreferenceDataStore();
        return preferenceDataStore != null ? preferenceDataStore.getLong(this.f14431l, j10) : this.f14421b.getSharedPreferences().getLong(this.f14431l, j10);
    }

    public String getPersistedString(String str) {
        if (!shouldPersist()) {
            return str;
        }
        androidx.preference.b preferenceDataStore = getPreferenceDataStore();
        return preferenceDataStore != null ? preferenceDataStore.getString(this.f14431l, str) : this.f14421b.getSharedPreferences().getString(this.f14431l, str);
    }

    public Set<String> getPersistedStringSet(Set<String> set) {
        if (!shouldPersist()) {
            return set;
        }
        androidx.preference.b preferenceDataStore = getPreferenceDataStore();
        return preferenceDataStore != null ? preferenceDataStore.getStringSet(this.f14431l, set) : this.f14421b.getSharedPreferences().getStringSet(this.f14431l, set);
    }

    public androidx.preference.b getPreferenceDataStore() {
        androidx.preference.b bVar = this.f14422c;
        if (bVar != null) {
            return bVar;
        }
        androidx.preference.d dVar = this.f14421b;
        if (dVar != null) {
            return dVar.getPreferenceDataStore();
        }
        return null;
    }

    public androidx.preference.d getPreferenceManager() {
        return this.f14421b;
    }

    public SharedPreferences getSharedPreferences() {
        if (this.f14421b == null || getPreferenceDataStore() != null) {
            return null;
        }
        return this.f14421b.getSharedPreferences();
    }

    public boolean getShouldDisableView() {
        return this.f14418E;
    }

    public CharSequence getSummary() {
        return getSummaryProvider() != null ? getSummaryProvider().provideSummary(this) : this.f14428i;
    }

    public final e getSummaryProvider() {
        return this.M;
    }

    public CharSequence getTitle() {
        return this.f14427h;
    }

    public final int getWidgetLayoutResource() {
        return this.G;
    }

    public final void h(View view, boolean z10) {
        view.setEnabled(z10);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                h(viewGroup.getChildAt(childCount), z10);
            }
        }
    }

    public boolean hasKey() {
        return !TextUtils.isEmpty(this.f14431l);
    }

    public final void i(SharedPreferences.Editor editor) {
        if (this.f14421b.f()) {
            editor.apply();
        }
    }

    public boolean isCopyingEnabled() {
        return this.f14417D;
    }

    public boolean isEnabled() {
        return this.f14435p && this.f14441v && this.f14442w;
    }

    public boolean isIconSpaceReserved() {
        return this.C;
    }

    public boolean isPersistent() {
        return this.f14438s;
    }

    public boolean isSelectable() {
        return this.f14436q;
    }

    public final boolean isShown() {
        if (!isVisible() || getPreferenceManager() == null) {
            return false;
        }
        if (this == getPreferenceManager().getPreferenceScreen()) {
            return true;
        }
        PreferenceGroup parent = getParent();
        if (parent == null) {
            return false;
        }
        return parent.isShown();
    }

    public boolean isSingleLineTitle() {
        return this.f14416B;
    }

    public final boolean isVisible() {
        return this.f14443x;
    }

    public final void j() {
        Preference preferenceFindPreferenceInHierarchy;
        String str = this.f14439t;
        if (str == null || (preferenceFindPreferenceInHierarchy = findPreferenceInHierarchy(str)) == null) {
            return;
        }
        preferenceFindPreferenceInHierarchy.k(this);
    }

    public final void k(Preference preference) {
        List list = this.f14419H;
        if (list != null) {
            list.remove(preference);
        }
    }

    public void notifyChanged() {
    }

    public void notifyDependencyChange(boolean z10) {
        List list = this.f14419H;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((Preference) list.get(i10)).onDependencyChanged(this, z10);
        }
    }

    public void notifyHierarchyChanged() {
    }

    public void onAttached() {
        e();
    }

    public void onAttachedToHierarchy(@NonNull androidx.preference.d dVar) {
        this.f14421b = dVar;
        if (!this.f14424e) {
            this.f14423d = dVar.d();
        }
        b();
    }

    public void onBindViewHolder(@NonNull androidx.preference.e eVar) {
        Integer numValueOf;
        View view = eVar.itemView;
        view.setOnClickListener(this.N);
        view.setId(this.f14426g);
        TextView textView = (TextView) eVar.findViewById(R.id.summary);
        if (textView != null) {
            CharSequence summary = getSummary();
            if (TextUtils.isEmpty(summary)) {
                textView.setVisibility(8);
                numValueOf = null;
            } else {
                textView.setText(summary);
                textView.setVisibility(0);
                numValueOf = Integer.valueOf(textView.getCurrentTextColor());
            }
        } else {
            numValueOf = null;
        }
        TextView textView2 = (TextView) eVar.findViewById(R.id.title);
        if (textView2 != null) {
            CharSequence title = getTitle();
            if (TextUtils.isEmpty(title)) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(title);
                textView2.setVisibility(0);
                if (this.A) {
                    textView2.setSingleLine(this.f14416B);
                }
                if (!isSelectable() && isEnabled() && numValueOf != null) {
                    textView2.setTextColor(numValueOf.intValue());
                }
            }
        }
        ImageView imageView = (ImageView) eVar.findViewById(R.id.icon);
        if (imageView != null) {
            int i10 = this.f14429j;
            if (i10 != 0 || this.f14430k != null) {
                if (this.f14430k == null) {
                    this.f14430k = o1.a.getDrawable(this.f14420a, i10);
                }
                Drawable drawable = this.f14430k;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                }
            }
            if (this.f14430k != null) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(this.C ? 4 : 8);
            }
        }
        View viewFindViewById = eVar.findViewById(R$id.icon_frame);
        if (viewFindViewById == null) {
            viewFindViewById = eVar.findViewById(R.id.icon_frame);
        }
        if (viewFindViewById != null) {
            if (this.f14430k != null) {
                viewFindViewById.setVisibility(0);
            } else {
                viewFindViewById.setVisibility(this.C ? 4 : 8);
            }
        }
        if (this.f14418E) {
            h(view, isEnabled());
        } else {
            h(view, true);
        }
        boolean zIsSelectable = isSelectable();
        view.setFocusable(zIsSelectable);
        view.setClickable(zIsSelectable);
        eVar.setDividerAllowedAbove(this.f14444y);
        eVar.setDividerAllowedBelow(this.f14445z);
        boolean zIsCopyingEnabled = isCopyingEnabled();
        if (zIsCopyingEnabled && this.L == null) {
            this.L = new d(this);
        }
        view.setOnCreateContextMenuListener(zIsCopyingEnabled ? this.L : null);
        view.setLongClickable(zIsCopyingEnabled);
        if (!zIsCopyingEnabled || zIsSelectable) {
            return;
        }
        q1.setBackground(view, null);
    }

    public void onClick() {
    }

    public void onDependencyChanged(@NonNull Preference preference, boolean z10) {
        if (this.f14441v == z10) {
            this.f14441v = !z10;
            notifyDependencyChange(shouldDisableDependents());
            notifyChanged();
        }
    }

    public void onDetached() {
        j();
        this.J = true;
    }

    public Object onGetDefaultValue(@NonNull TypedArray typedArray, int i10) {
        return null;
    }

    @Deprecated
    public void onInitializeAccessibilityNodeInfo(m0 m0Var) {
    }

    public void onParentChanged(@NonNull Preference preference, boolean z10) {
        if (this.f14442w == z10) {
            this.f14442w = !z10;
            notifyDependencyChange(shouldDisableDependents());
            notifyChanged();
        }
    }

    public void onPrepareForRemoval() {
        j();
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        this.K = true;
        if (parcelable != AbsSavedState.EMPTY_STATE && parcelable != null) {
            throw new IllegalArgumentException("Wrong state class -- expecting Preference State");
        }
    }

    public Parcelable onSaveInstanceState() {
        this.K = true;
        return AbsSavedState.EMPTY_STATE;
    }

    public void onSetInitialValue(Object obj) {
    }

    public Bundle peekExtras() {
        return this.f14434o;
    }

    public void performClick(@NonNull View view) {
        performClick();
    }

    public boolean persistBoolean(boolean z10) {
        if (!shouldPersist()) {
            return false;
        }
        if (z10 == getPersistedBoolean(!z10)) {
            return true;
        }
        androidx.preference.b preferenceDataStore = getPreferenceDataStore();
        if (preferenceDataStore != null) {
            preferenceDataStore.putBoolean(this.f14431l, z10);
        } else {
            SharedPreferences.Editor editorC = this.f14421b.c();
            editorC.putBoolean(this.f14431l, z10);
            i(editorC);
        }
        return true;
    }

    public boolean persistFloat(float f10) {
        if (!shouldPersist()) {
            return false;
        }
        if (f10 == getPersistedFloat(Float.NaN)) {
            return true;
        }
        androidx.preference.b preferenceDataStore = getPreferenceDataStore();
        if (preferenceDataStore != null) {
            preferenceDataStore.putFloat(this.f14431l, f10);
        } else {
            SharedPreferences.Editor editorC = this.f14421b.c();
            editorC.putFloat(this.f14431l, f10);
            i(editorC);
        }
        return true;
    }

    public boolean persistInt(int i10) {
        if (!shouldPersist()) {
            return false;
        }
        if (i10 == getPersistedInt(~i10)) {
            return true;
        }
        androidx.preference.b preferenceDataStore = getPreferenceDataStore();
        if (preferenceDataStore != null) {
            preferenceDataStore.putInt(this.f14431l, i10);
        } else {
            SharedPreferences.Editor editorC = this.f14421b.c();
            editorC.putInt(this.f14431l, i10);
            i(editorC);
        }
        return true;
    }

    public boolean persistLong(long j10) {
        if (!shouldPersist()) {
            return false;
        }
        if (j10 == getPersistedLong(~j10)) {
            return true;
        }
        androidx.preference.b preferenceDataStore = getPreferenceDataStore();
        if (preferenceDataStore != null) {
            preferenceDataStore.putLong(this.f14431l, j10);
        } else {
            SharedPreferences.Editor editorC = this.f14421b.c();
            editorC.putLong(this.f14431l, j10);
            i(editorC);
        }
        return true;
    }

    public boolean persistString(String str) {
        if (!shouldPersist()) {
            return false;
        }
        if (TextUtils.equals(str, getPersistedString(null))) {
            return true;
        }
        androidx.preference.b preferenceDataStore = getPreferenceDataStore();
        if (preferenceDataStore != null) {
            preferenceDataStore.putString(this.f14431l, str);
        } else {
            SharedPreferences.Editor editorC = this.f14421b.c();
            editorC.putString(this.f14431l, str);
            i(editorC);
        }
        return true;
    }

    public boolean persistStringSet(Set<String> set) {
        if (!shouldPersist()) {
            return false;
        }
        if (set.equals(getPersistedStringSet(null))) {
            return true;
        }
        androidx.preference.b preferenceDataStore = getPreferenceDataStore();
        if (preferenceDataStore != null) {
            preferenceDataStore.putStringSet(this.f14431l, set);
        } else {
            SharedPreferences.Editor editorC = this.f14421b.c();
            editorC.putStringSet(this.f14431l, set);
            i(editorC);
        }
        return true;
    }

    public void restoreHierarchyState(@NonNull Bundle bundle) {
        dispatchRestoreInstanceState(bundle);
    }

    public void saveHierarchyState(@NonNull Bundle bundle) {
        dispatchSaveInstanceState(bundle);
    }

    public void setCopyingEnabled(boolean z10) {
        if (this.f14417D != z10) {
            this.f14417D = z10;
            notifyChanged();
        }
    }

    public void setDefaultValue(Object obj) {
        this.f14440u = obj;
    }

    public void setDependency(String str) {
        j();
        this.f14439t = str;
        e();
    }

    public void setEnabled(boolean z10) {
        if (this.f14435p != z10) {
            this.f14435p = z10;
            notifyDependencyChange(shouldDisableDependents());
            notifyChanged();
        }
    }

    public void setFragment(String str) {
        this.f14433n = str;
    }

    public void setIcon(Drawable drawable) {
        if (this.f14430k != drawable) {
            this.f14430k = drawable;
            this.f14429j = 0;
            notifyChanged();
        }
    }

    public void setIconSpaceReserved(boolean z10) {
        if (this.C != z10) {
            this.C = z10;
            notifyChanged();
        }
    }

    public void setIntent(Intent intent) {
        this.f14432m = intent;
    }

    public void setKey(String str) {
        this.f14431l = str;
        if (!this.f14437r || hasKey()) {
            return;
        }
        g();
    }

    public void setLayoutResource(int i10) {
        this.F = i10;
    }

    public void setOnPreferenceChangeListener(b bVar) {
    }

    public void setOnPreferenceClickListener(c cVar) {
    }

    public void setOrder(int i10) {
        if (i10 != this.f14425f) {
            this.f14425f = i10;
            notifyHierarchyChanged();
        }
    }

    public void setPersistent(boolean z10) {
        this.f14438s = z10;
    }

    public void setPreferenceDataStore(androidx.preference.b bVar) {
        this.f14422c = bVar;
    }

    public void setSelectable(boolean z10) {
        if (this.f14436q != z10) {
            this.f14436q = z10;
            notifyChanged();
        }
    }

    public void setShouldDisableView(boolean z10) {
        if (this.f14418E != z10) {
            this.f14418E = z10;
            notifyChanged();
        }
    }

    public void setSingleLineTitle(boolean z10) {
        this.A = true;
        this.f14416B = z10;
    }

    public void setSummary(CharSequence charSequence) {
        if (getSummaryProvider() != null) {
            throw new IllegalStateException("Preference already has a SummaryProvider set.");
        }
        if (TextUtils.equals(this.f14428i, charSequence)) {
            return;
        }
        this.f14428i = charSequence;
        notifyChanged();
    }

    public final void setSummaryProvider(e eVar) {
        this.M = eVar;
        notifyChanged();
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f14427h)) {
            return;
        }
        this.f14427h = charSequence;
        notifyChanged();
    }

    public void setViewId(int i10) {
        this.f14426g = i10;
    }

    public final void setVisible(boolean z10) {
        if (this.f14443x != z10) {
            this.f14443x = z10;
        }
    }

    public void setWidgetLayoutResource(int i10) {
        this.G = i10;
    }

    public boolean shouldDisableDependents() {
        return !isEnabled();
    }

    public boolean shouldPersist() {
        return this.f14421b != null && isPersistent() && hasKey();
    }

    @NonNull
    public String toString() {
        return c().toString();
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull Preference preference) {
        int i10 = this.f14425f;
        int i11 = preference.f14425f;
        if (i10 != i11) {
            return i10 - i11;
        }
        CharSequence charSequence = this.f14427h;
        CharSequence charSequence2 = preference.f14427h;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference.f14427h.toString());
    }

    @Deprecated
    public void onSetInitialValue(boolean z10, Object obj) {
        onSetInitialValue(obj);
    }

    public void performClick() {
        if (isEnabled() && isSelectable()) {
            onClick();
            androidx.preference.d preferenceManager = getPreferenceManager();
            if (preferenceManager != null) {
                preferenceManager.getOnPreferenceTreeClickListener();
            }
            if (this.f14432m != null) {
                getContext().startActivity(this.f14432m);
            }
        }
    }

    public void setTitle(int i10) {
        setTitle(this.f14420a.getString(i10));
    }

    public void onAttachedToHierarchy(@NonNull androidx.preference.d dVar, long j10) {
        this.f14423d = j10;
        this.f14424e = true;
        try {
            onAttachedToHierarchy(dVar);
        } finally {
            this.f14424e = false;
        }
    }

    public void setIcon(int i10) {
        setIcon(o1.a.getDrawable(this.f14420a, i10));
        this.f14429j = i10;
    }

    public void setSummary(int i10) {
        setSummary(this.f14420a.getString(i10));
    }

    public Preference(@NonNull Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public Preference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k.getAttr(context, R$attr.preferenceStyle, R.attr.preferenceStyle));
    }

    public Preference(@NonNull Context context) {
        this(context, null);
    }
}
