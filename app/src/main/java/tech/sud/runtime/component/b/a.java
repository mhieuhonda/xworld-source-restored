package tech.sud.runtime.component.b;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f46127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<String> f46128b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AlertDialog f46129c = null;

    public a(Context context) {
        this.f46127a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.f46128b.isEmpty() || this.f46127a == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f46127a);
        builder.setMessage(this.f46128b.get(0));
        this.f46128b.remove(0);
        builder.setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: tech.sud.runtime.component.b.a.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.dismiss();
            }
        });
        AlertDialog alertDialogShow = builder.show();
        this.f46129c = alertDialogShow;
        alertDialogShow.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: tech.sud.runtime.component.b.a.2
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                a.this.f46129c = null;
                a.this.b();
            }
        });
    }

    public void a(String str) {
        this.f46128b.add(str);
        if (this.f46129c == null) {
            b();
        }
    }

    public void a() {
        this.f46128b.clear();
        AlertDialog alertDialog = this.f46129c;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }
}
