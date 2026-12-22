package b0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s0 extends k0 {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final Context f16062Suddo;

    public s0(Context context) {
        this.f16062Suddo = context;
    }

    @Override // b0.k0
    public final boolean Suddo(f0 f0Var) {
        return "android.resource".equals(f0Var.f16038Suddo.getScheme());
    }

    @Override // b0.k0
    public final j Suddo(f0 f0Var, int i10) throws FileNotFoundException {
        Resources resourcesForApplication;
        int identifier;
        Context context = this.f16062Suddo;
        StringBuilder sb2 = u0.f16066Suddo;
        f0Var.getClass();
        Uri uri = f0Var.f16038Suddo;
        if (uri == null) {
            resourcesForApplication = context.getResources();
        } else {
            String authority = uri.getAuthority();
            if (authority == null) {
                throw new FileNotFoundException("No package provided: " + f0Var.f16038Suddo);
            }
            try {
                resourcesForApplication = context.getPackageManager().getResourcesForApplication(authority);
            } catch (PackageManager.NameNotFoundException unused) {
                throw new FileNotFoundException("Unable to obtain resources for package: " + f0Var.f16038Suddo);
            }
        }
        Uri uri2 = f0Var.f16038Suddo;
        if (uri2 == null) {
            identifier = 0;
        } else {
            String authority2 = uri2.getAuthority();
            if (authority2 == null) {
                throw new FileNotFoundException("No package provided: " + f0Var.f16038Suddo);
            }
            List<String> pathSegments = f0Var.f16038Suddo.getPathSegments();
            if (pathSegments == null || pathSegments.isEmpty()) {
                throw new FileNotFoundException("No path segments: " + f0Var.f16038Suddo);
            }
            if (pathSegments.size() == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused2) {
                    throw new FileNotFoundException("Last path segment is not a resource ID: " + f0Var.f16038Suddo);
                }
            } else {
                if (pathSegments.size() != 2) {
                    throw new FileNotFoundException("More than two path segments: " + f0Var.f16038Suddo);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority2);
            }
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resourcesForApplication, identifier, null);
        if (bitmapDecodeResource != null) {
            return new j(bitmapDecodeResource, null, 2, 0);
        }
        throw new NullPointerException("bitmap == null");
    }
}
