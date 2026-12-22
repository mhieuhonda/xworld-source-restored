package z9;

import android.annotation.TargetApi;
import android.app.Fragment;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.util.Log;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class c extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f48164a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f48165b;

    public boolean a(String str) {
        return getActivity().checkSelfPermission(str) == 0;
    }

    public boolean b(String str) {
        return getActivity().getPackageManager().isPermissionRevokedByPolicy(str, getActivity().getPackageName());
    }

    public boolean containsByPermission(@NonNull String str) {
        return this.f48164a.containsKey(str);
    }

    public void d(String[] strArr, int[] iArr, boolean[] zArr) {
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            c("onRequestPermissionsResult  " + strArr[i10]);
            PublishSubject publishSubject = (PublishSubject) this.f48164a.get(strArr[i10]);
            if (publishSubject == null) {
                Log.e("RxPermissions", "RxPermissions.onRequestPermissionsResult invoked but didn't find the corresponding permission request.");
                return;
            }
            this.f48164a.remove(strArr[i10]);
            publishSubject.onNext(new a(strArr[i10], iArr[i10] == 0, zArr[i10]));
            publishSubject.onComplete();
        }
    }

    public void e(String[] strArr) {
        requestPermissions(strArr, 42);
    }

    public PublishSubject<a> getSubjectByPermission(@NonNull String str) {
        return (PublishSubject) this.f48164a.get(str);
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    @Override // android.app.Fragment
    @TargetApi(23)
    public void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 != 42) {
            return;
        }
        boolean[] zArr = new boolean[strArr.length];
        for (int i11 = 0; i11 < strArr.length; i11++) {
            zArr[i11] = shouldShowRequestPermissionRationale(strArr[i11]);
        }
        d(strArr, iArr, zArr);
    }

    public void setLogging(boolean z10) {
        this.f48165b = z10;
    }

    public PublishSubject<a> setSubjectForPermission(@NonNull String str, @NonNull PublishSubject<a> publishSubject) {
        return (PublishSubject) this.f48164a.put(str, publishSubject);
    }

    public void c(String str) {
    }
}
