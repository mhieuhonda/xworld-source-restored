package androidx.core.view.accessibility;

import android.annotation.SuppressLint;
import android.os.Parcelable;
import android.view.View;
import android.view.accessibility.AccessibilityRecord;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AccessibilityRecord f12617a;

    @Deprecated
    public u0(Object obj) {
        this.f12617a = (AccessibilityRecord) obj;
    }

    @Deprecated
    public static u0 obtain(u0 u0Var) {
        return new u0(AccessibilityRecord.obtain(u0Var.f12617a));
    }

    @Deprecated
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        AccessibilityRecord accessibilityRecord = this.f12617a;
        return accessibilityRecord == null ? u0Var.f12617a == null : accessibilityRecord.equals(u0Var.f12617a);
    }

    @Deprecated
    public int getAddedCount() {
        return this.f12617a.getAddedCount();
    }

    @Deprecated
    public CharSequence getBeforeText() {
        return this.f12617a.getBeforeText();
    }

    @Deprecated
    public CharSequence getClassName() {
        return this.f12617a.getClassName();
    }

    @Deprecated
    public CharSequence getContentDescription() {
        return this.f12617a.getContentDescription();
    }

    @Deprecated
    public int getCurrentItemIndex() {
        return this.f12617a.getCurrentItemIndex();
    }

    @Deprecated
    public int getFromIndex() {
        return this.f12617a.getFromIndex();
    }

    @Deprecated
    public Object getImpl() {
        return this.f12617a;
    }

    @Deprecated
    public int getItemCount() {
        return this.f12617a.getItemCount();
    }

    @Deprecated
    public int getMaxScrollX() {
        return getMaxScrollX(this.f12617a);
    }

    @Deprecated
    public int getMaxScrollY() {
        return getMaxScrollY(this.f12617a);
    }

    @Deprecated
    public Parcelable getParcelableData() {
        return this.f12617a.getParcelableData();
    }

    @Deprecated
    public int getRemovedCount() {
        return this.f12617a.getRemovedCount();
    }

    @Deprecated
    public int getScrollX() {
        return this.f12617a.getScrollX();
    }

    @Deprecated
    public int getScrollY() {
        return this.f12617a.getScrollY();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    @Deprecated
    public m0 getSource() {
        return m0.l(this.f12617a.getSource());
    }

    @Deprecated
    public List<CharSequence> getText() {
        return this.f12617a.getText();
    }

    @Deprecated
    public int getToIndex() {
        return this.f12617a.getToIndex();
    }

    @Deprecated
    public int getWindowId() {
        return this.f12617a.getWindowId();
    }

    @Deprecated
    public int hashCode() {
        AccessibilityRecord accessibilityRecord = this.f12617a;
        if (accessibilityRecord == null) {
            return 0;
        }
        return accessibilityRecord.hashCode();
    }

    @Deprecated
    public boolean isChecked() {
        return this.f12617a.isChecked();
    }

    @Deprecated
    public boolean isEnabled() {
        return this.f12617a.isEnabled();
    }

    @Deprecated
    public boolean isFullScreen() {
        return this.f12617a.isFullScreen();
    }

    @Deprecated
    public boolean isPassword() {
        return this.f12617a.isPassword();
    }

    @Deprecated
    public boolean isScrollable() {
        return this.f12617a.isScrollable();
    }

    @Deprecated
    public void recycle() {
        this.f12617a.recycle();
    }

    @Deprecated
    public void setAddedCount(int i10) {
        this.f12617a.setAddedCount(i10);
    }

    @Deprecated
    public void setBeforeText(CharSequence charSequence) {
        this.f12617a.setBeforeText(charSequence);
    }

    @Deprecated
    public void setChecked(boolean z10) {
        this.f12617a.setChecked(z10);
    }

    @Deprecated
    public void setClassName(CharSequence charSequence) {
        this.f12617a.setClassName(charSequence);
    }

    @Deprecated
    public void setContentDescription(CharSequence charSequence) {
        this.f12617a.setContentDescription(charSequence);
    }

    @Deprecated
    public void setCurrentItemIndex(int i10) {
        this.f12617a.setCurrentItemIndex(i10);
    }

    @Deprecated
    public void setEnabled(boolean z10) {
        this.f12617a.setEnabled(z10);
    }

    @Deprecated
    public void setFromIndex(int i10) {
        this.f12617a.setFromIndex(i10);
    }

    @Deprecated
    public void setFullScreen(boolean z10) {
        this.f12617a.setFullScreen(z10);
    }

    @Deprecated
    public void setItemCount(int i10) {
        this.f12617a.setItemCount(i10);
    }

    @Deprecated
    public void setMaxScrollX(int i10) {
        setMaxScrollX(this.f12617a, i10);
    }

    @Deprecated
    public void setMaxScrollY(int i10) {
        setMaxScrollY(this.f12617a, i10);
    }

    @Deprecated
    public void setParcelableData(Parcelable parcelable) {
        this.f12617a.setParcelableData(parcelable);
    }

    @Deprecated
    public void setPassword(boolean z10) {
        this.f12617a.setPassword(z10);
    }

    @Deprecated
    public void setRemovedCount(int i10) {
        this.f12617a.setRemovedCount(i10);
    }

    @Deprecated
    public void setScrollX(int i10) {
        this.f12617a.setScrollX(i10);
    }

    @Deprecated
    public void setScrollY(int i10) {
        this.f12617a.setScrollY(i10);
    }

    @Deprecated
    public void setScrollable(boolean z10) {
        this.f12617a.setScrollable(z10);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    @Deprecated
    public void setSource(View view) {
        this.f12617a.setSource(view);
    }

    @Deprecated
    public void setToIndex(int i10) {
        this.f12617a.setToIndex(i10);
    }

    public static int getMaxScrollX(@NonNull AccessibilityRecord accessibilityRecord) {
        return accessibilityRecord.getMaxScrollX();
    }

    public static int getMaxScrollY(@NonNull AccessibilityRecord accessibilityRecord) {
        return accessibilityRecord.getMaxScrollY();
    }

    @Deprecated
    public static u0 obtain() {
        return new u0(AccessibilityRecord.obtain());
    }

    public static void setMaxScrollX(@NonNull AccessibilityRecord accessibilityRecord, int i10) {
        accessibilityRecord.setMaxScrollX(i10);
    }

    public static void setMaxScrollY(@NonNull AccessibilityRecord accessibilityRecord, int i10) {
        accessibilityRecord.setMaxScrollY(i10);
    }

    @Deprecated
    public void setSource(View view, int i10) {
        setSource(this.f12617a, view, i10);
    }

    public static void setSource(@NonNull AccessibilityRecord accessibilityRecord, View view, int i10) {
        accessibilityRecord.setSource(view, i10);
    }
}
