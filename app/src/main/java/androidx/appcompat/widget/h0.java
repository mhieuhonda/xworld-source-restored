package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.core.content.ContextCompat;
import com.facebook.appevents.AppEventsConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class h0 extends androidx.cursoradapter.widget.c implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SearchView f1424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SearchableInfo f1425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f1426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final WeakHashMap f1427g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1428h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1429i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1430j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f1431k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1432l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1433m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1434n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1435o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1436p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1437q;

    public static final class a {
        public final ImageView mIcon1;
        public final ImageView mIcon2;
        public final ImageView mIconRefine;
        public final TextView mText1;
        public final TextView mText2;

        public a(View view) {
            this.mText1 = (TextView) view.findViewById(R.id.text1);
            this.mText2 = (TextView) view.findViewById(R.id.text2);
            this.mIcon1 = (ImageView) view.findViewById(R.id.icon1);
            this.mIcon2 = (ImageView) view.findViewById(R.id.icon2);
            this.mIconRefine = (ImageView) view.findViewById(R$id.edit_query);
        }
    }

    public h0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), (Cursor) null, true);
        this.f1429i = false;
        this.f1430j = 1;
        this.f1432l = -1;
        this.f1433m = -1;
        this.f1434n = -1;
        this.f1435o = -1;
        this.f1436p = -1;
        this.f1437q = -1;
        this.f1424d = searchView;
        this.f1425e = searchableInfo;
        this.f1428h = searchView.getSuggestionCommitIconResId();
        this.f1426f = context;
        this.f1427g = weakHashMap;
    }

    public static String getColumnString(Cursor cursor, String str) {
        return m(cursor, cursor.getColumnIndex(str));
    }

    public static String m(Cursor cursor, int i10) {
        if (i10 == -1) {
            return null;
        }
        try {
            return cursor.getString(i10);
        } catch (Exception e10) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e10);
            return null;
        }
    }

    public final Drawable b(String str) {
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.f1427g.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    @Override // androidx.cursoradapter.widget.a
    public void bindView(View view, Context context, Cursor cursor) {
        a aVar = (a) view.getTag();
        int i10 = this.f1437q;
        int i11 = i10 != -1 ? cursor.getInt(i10) : 0;
        if (aVar.mText1 != null) {
            o(aVar.mText1, m(cursor, this.f1432l));
        }
        if (aVar.mText2 != null) {
            String strM = m(cursor, this.f1434n);
            CharSequence charSequenceC = strM != null ? c(strM) : m(cursor, this.f1433m);
            if (TextUtils.isEmpty(charSequenceC)) {
                TextView textView = aVar.mText1;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.mText1.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.mText1;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.mText1.setMaxLines(1);
                }
            }
            o(aVar.mText2, charSequenceC);
        }
        ImageView imageView = aVar.mIcon1;
        if (imageView != null) {
            n(imageView, j(cursor), 4);
        }
        ImageView imageView2 = aVar.mIcon2;
        if (imageView2 != null) {
            n(imageView2, k(cursor), 8);
        }
        int i12 = this.f1430j;
        if (i12 != 2 && (i12 != 1 || (i11 & 1) == 0)) {
            aVar.mIconRefine.setVisibility(8);
            return;
        }
        aVar.mIconRefine.setVisibility(0);
        aVar.mIconRefine.setTag(aVar.mText1.getText());
        aVar.mIconRefine.setOnClickListener(this);
    }

    public final CharSequence c(CharSequence charSequence) {
        if (this.f1431k == null) {
            TypedValue typedValue = new TypedValue();
            this.f1426f.getTheme().resolveAttribute(R$attr.textColorSearchUrl, typedValue, true);
            this.f1431k = this.f1426f.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f1431k, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    @Override // androidx.cursoradapter.widget.a, androidx.cursoradapter.widget.b.a
    public void changeCursor(Cursor cursor) {
        if (this.f1429i) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.changeCursor(cursor);
            if (cursor != null) {
                this.f1432l = cursor.getColumnIndex("suggest_text_1");
                this.f1433m = cursor.getColumnIndex("suggest_text_2");
                this.f1434n = cursor.getColumnIndex("suggest_text_2_url");
                this.f1435o = cursor.getColumnIndex("suggest_icon_1");
                this.f1436p = cursor.getColumnIndex("suggest_icon_2");
                this.f1437q = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e10) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e10);
        }
    }

    public void close() {
        changeCursor(null);
        this.f1429i = true;
    }

    @Override // androidx.cursoradapter.widget.a, androidx.cursoradapter.widget.b.a
    public CharSequence convertToString(Cursor cursor) {
        String columnString;
        String columnString2;
        if (cursor == null) {
            return null;
        }
        String columnString3 = getColumnString(cursor, "suggest_intent_query");
        if (columnString3 != null) {
            return columnString3;
        }
        if (this.f1425e.shouldRewriteQueryFromData() && (columnString2 = getColumnString(cursor, "suggest_intent_data")) != null) {
            return columnString2;
        }
        if (!this.f1425e.shouldRewriteQueryFromText() || (columnString = getColumnString(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return columnString;
    }

    public final Drawable d(ComponentName componentName) {
        PackageManager packageManager = this.f1426f.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            Log.w("SuggestionsAdapter", e10.toString());
            return null;
        }
    }

    public final Drawable e(ComponentName componentName) {
        String strFlattenToShortString = componentName.flattenToShortString();
        if (!this.f1427g.containsKey(strFlattenToShortString)) {
            Drawable drawableD = d(componentName);
            this.f1427g.put(strFlattenToShortString, drawableD != null ? drawableD.getConstantState() : null);
            return drawableD;
        }
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.f1427g.get(strFlattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.f1426f.getResources());
    }

    public final Drawable f() {
        Drawable drawableE = e(this.f1425e.getSearchActivity());
        return drawableE != null ? drawableE : this.f1426f.getPackageManager().getDefaultActivityIcon();
    }

    public final Drawable g(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return h(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream inputStreamOpenInputStream = this.f1426f.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                try {
                    return drawableCreateFromStream;
                } catch (IOException e10) {
                    return drawableCreateFromStream;
                }
            } finally {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e102) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e102);
                }
            }
        } catch (FileNotFoundException e11) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e11.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e11.getMessage());
        return null;
    }

    @Override // androidx.cursoradapter.widget.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e10);
            View viewNewDropDownView = newDropDownView(this.f1426f, getCursor(), viewGroup);
            if (viewNewDropDownView != null) {
                ((a) viewNewDropDownView.getTag()).mText1.setText(e10.toString());
            }
            return viewNewDropDownView;
        }
    }

    public int getQueryRefinement() {
        return this.f1430j;
    }

    @Override // androidx.cursoradapter.widget.a, android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e10);
            View viewNewView = newView(this.f1426f, getCursor(), viewGroup);
            if (viewNewView != null) {
                ((a) viewNewView.getTag()).mText1.setText(e10.toString());
            }
            return viewNewView;
        }
    }

    public Drawable h(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f1426f.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    @Override // androidx.cursoradapter.widget.a, android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    public final Drawable i(String str) {
        if (str == null || str.isEmpty() || AppEventsConstants.EVENT_PARAM_VALUE_NO.equals(str)) {
            return null;
        }
        try {
            int i10 = Integer.parseInt(str);
            String str2 = xd.d.SCHEME + this.f1426f.getPackageName() + "/" + i10;
            Drawable drawableB = b(str2);
            if (drawableB != null) {
                return drawableB;
            }
            Drawable drawable = ContextCompat.getDrawable(this.f1426f, i10);
            p(str2, drawable);
            return drawable;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable drawableB2 = b(str);
            if (drawableB2 != null) {
                return drawableB2;
            }
            Drawable drawableG = g(Uri.parse(str));
            p(str, drawableG);
            return drawableG;
        }
    }

    public final Drawable j(Cursor cursor) {
        int i10 = this.f1435o;
        if (i10 == -1) {
            return null;
        }
        Drawable drawableI = i(cursor.getString(i10));
        return drawableI != null ? drawableI : f();
    }

    public final Drawable k(Cursor cursor) {
        int i10 = this.f1436p;
        if (i10 == -1) {
            return null;
        }
        return i(cursor.getString(i10));
    }

    public Cursor l(SearchableInfo searchableInfo, String str, int i10) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme(FirebaseAnalytics.Param.CONTENT).authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i10 > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i10));
        }
        return this.f1426f.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    public final void n(ImageView imageView, Drawable drawable, int i10) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i10);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    @Override // androidx.cursoradapter.widget.c, androidx.cursoradapter.widget.a
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewNewView = super.newView(context, cursor, viewGroup);
        viewNewView.setTag(new a(viewNewView));
        ((ImageView) viewNewView.findViewById(R$id.edit_query)).setImageResource(this.f1428h);
        return viewNewView;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        q(getCursor());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        q(getCursor());
    }

    public final void o(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f1424d.onQueryRefine((CharSequence) tag);
        }
    }

    public final void p(String str, Drawable drawable) {
        if (drawable != null) {
            this.f1427g.put(str, drawable.getConstantState());
        }
    }

    public final void q(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // androidx.cursoradapter.widget.a, androidx.cursoradapter.widget.b.a
    public Cursor runQueryOnBackgroundThread(CharSequence charSequence) {
        String string = charSequence == null ? "" : charSequence.toString();
        if (this.f1424d.getVisibility() == 0 && this.f1424d.getWindowVisibility() == 0) {
            try {
                Cursor cursorL = l(this.f1425e, string, 50);
                if (cursorL != null) {
                    cursorL.getCount();
                    return cursorL;
                }
            } catch (RuntimeException e10) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e10);
            }
        }
        return null;
    }

    public void setQueryRefinement(int i10) {
        this.f1430j = i10;
    }
}
