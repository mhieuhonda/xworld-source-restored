package g5;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f25094a;

    public interface c {
        @NonNull
        Uri getContentUri();

        @NonNull
        ClipDescription getDescription();

        Object getInputContentInfo();

        Uri getLinkUri();

        void releasePermission();

        void requestPermission();
    }

    public g(@NonNull Uri uri, @NonNull ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f25094a = new a(uri, clipDescription, uri2);
        } else {
            this.f25094a = new b(uri, clipDescription, uri2);
        }
    }

    public static g wrap(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new g(new a(obj));
        }
        return null;
    }

    @NonNull
    public Uri getContentUri() {
        return this.f25094a.getContentUri();
    }

    @NonNull
    public ClipDescription getDescription() {
        return this.f25094a.getDescription();
    }

    public Uri getLinkUri() {
        return this.f25094a.getLinkUri();
    }

    public void releasePermission() {
        this.f25094a.releasePermission();
    }

    public void requestPermission() {
        this.f25094a.requestPermission();
    }

    public Object unwrap() {
        return this.f25094a.getInputContentInfo();
    }

    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InputContentInfo f25095a;

        public a(Object obj) {
            this.f25095a = (InputContentInfo) obj;
        }

        @Override // g5.g.c
        @NonNull
        public Uri getContentUri() {
            return this.f25095a.getContentUri();
        }

        @Override // g5.g.c
        @NonNull
        public ClipDescription getDescription() {
            return this.f25095a.getDescription();
        }

        @Override // g5.g.c
        @NonNull
        public Object getInputContentInfo() {
            return this.f25095a;
        }

        @Override // g5.g.c
        public Uri getLinkUri() {
            return this.f25095a.getLinkUri();
        }

        @Override // g5.g.c
        public void releasePermission() {
            this.f25095a.releasePermission();
        }

        @Override // g5.g.c
        public void requestPermission() {
            this.f25095a.requestPermission();
        }

        public a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f25095a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    public g(c cVar) {
        this.f25094a = cVar;
    }

    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f25096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ClipDescription f25097b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uri f25098c;

        public b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f25096a = uri;
            this.f25097b = clipDescription;
            this.f25098c = uri2;
        }

        @Override // g5.g.c
        @NonNull
        public Uri getContentUri() {
            return this.f25096a;
        }

        @Override // g5.g.c
        @NonNull
        public ClipDescription getDescription() {
            return this.f25097b;
        }

        @Override // g5.g.c
        public Object getInputContentInfo() {
            return null;
        }

        @Override // g5.g.c
        public Uri getLinkUri() {
            return this.f25098c;
        }

        @Override // g5.g.c
        public void releasePermission() {
        }

        @Override // g5.g.c
        public void requestPermission() {
        }
    }
}
