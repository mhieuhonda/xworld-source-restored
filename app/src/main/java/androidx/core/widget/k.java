package androidx.core.widget;

import android.widget.ListView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class k extends a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ListView f12837s;

    public k(@NonNull ListView listView) {
        super(listView);
        this.f12837s = listView;
    }

    @Override // androidx.core.widget.a
    public boolean canTargetScrollHorizontally(int i10) {
        return false;
    }

    @Override // androidx.core.widget.a
    public boolean canTargetScrollVertically(int i10) {
        ListView listView = this.f12837s;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i11 = firstVisiblePosition + childCount;
        if (i10 > 0) {
            if (i11 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (i10 >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.core.widget.a
    public void scrollTargetBy(int i10, int i11) {
        this.f12837s.scrollListBy(i11);
    }
}
