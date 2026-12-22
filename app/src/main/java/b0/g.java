package b0;

import android.content.ContentResolver;
import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class g extends k0 {

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public static final UriMatcher f16040Sudif;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final Context f16041Suddo;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f16040Sudif = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "display_photo/#", 4);
    }

    public g(Context context) {
        this.f16041Suddo = context;
    }

    @Override // b0.k0
    public final boolean Suddo(f0 f0Var) {
        Uri uri = f0Var.f16038Suddo;
        return FirebaseAnalytics.Param.CONTENT.equals(uri.getScheme()) && ContactsContract.Contacts.CONTENT_URI.getHost().equals(uri.getHost()) && f16040Sudif.match(f0Var.f16038Suddo) != -1;
    }

    @Override // b0.k0
    public final j Suddo(f0 f0Var, int i10) throws FileNotFoundException {
        InputStream inputStreamOpenContactPhotoInputStream;
        ContentResolver contentResolver = this.f16041Suddo.getContentResolver();
        Uri uriLookupContact = f0Var.f16038Suddo;
        int iMatch = f16040Sudif.match(uriLookupContact);
        if (iMatch != 1) {
            if (iMatch != 2) {
                if (iMatch != 3) {
                    if (iMatch != 4) {
                        throw new IllegalStateException("Invalid uri: " + uriLookupContact);
                    }
                }
            }
            inputStreamOpenContactPhotoInputStream = contentResolver.openInputStream(uriLookupContact);
        } else {
            uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uriLookupContact);
            inputStreamOpenContactPhotoInputStream = uriLookupContact == null ? null : ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uriLookupContact, true);
        }
        if (inputStreamOpenContactPhotoInputStream == null) {
            return null;
        }
        return new j(fe.p0.source(inputStreamOpenContactPhotoInputStream), 2);
    }
}
