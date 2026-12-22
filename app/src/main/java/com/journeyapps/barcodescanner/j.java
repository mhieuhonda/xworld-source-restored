package com.journeyapps.barcodescanner;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.client.android.BeepManager;
import com.google.zxing.client.android.InactivityTimer;
import com.google.zxing.client.android.Intents;
import com.google.zxing.client.android.R;
import com.journeyapps.barcodescanner.CameraPreview;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class j {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f19572o = "j";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f19573p = 250;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f19574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DecoratedBarcodeView f19575b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InactivityTimer f19581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BeepManager f19582i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Handler f19583j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CameraPreview.f f19586m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f19587n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19576c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19577d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19578e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f19579f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f19580g = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f19584k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.journeyapps.barcodescanner.b f19585l = new a();

    public class a implements com.journeyapps.barcodescanner.b {
        public a() {
        }

        @Override // com.journeyapps.barcodescanner.b
        public void barcodeResult(final c cVar) {
            j.this.f19575b.pause();
            j.this.f19582i.playBeepSoundAndVibrate();
            j.this.f19583j.post(new Runnable() { // from class: com.journeyapps.barcodescanner.i
                @Override // java.lang.Runnable
                public final void run() {
                    j.this.returnResult(cVar);
                }
            });
        }

        @Override // com.journeyapps.barcodescanner.b
        public void possibleResultPoints(List<ResultPoint> list) {
        }
    }

    public class b implements CameraPreview.f {
        public b() {
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void cameraClosed() {
            if (j.this.f19584k) {
                String unused = j.f19572o;
                j.this.k();
            }
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void cameraError(Exception exc) {
            j jVar = j.this;
            jVar.displayFrameworkBugMessageAndExit(jVar.f19574a.getString(R.string.zxing_msg_camera_framework_bug));
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void previewSized() {
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void previewStarted() {
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void previewStopped() {
        }
    }

    public j(Activity activity, DecoratedBarcodeView decoratedBarcodeView) {
        b bVar = new b();
        this.f19586m = bVar;
        this.f19587n = false;
        this.f19574a = activity;
        this.f19575b = decoratedBarcodeView;
        decoratedBarcodeView.getBarcodeView().addStateListener(bVar);
        this.f19583j = new Handler();
        this.f19581h = new InactivityTimer(activity, new Runnable() { // from class: com.journeyapps.barcodescanner.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f19566a.k();
            }
        });
        this.f19582i = new BeepManager(activity);
    }

    public static int getCameraPermissionReqCode() {
        return f19573p;
    }

    public static Intent resultIntent(c cVar, String str) {
        Intent intent = new Intent(Intents.Scan.ACTION);
        intent.addFlags(524288);
        intent.putExtra(Intents.Scan.RESULT, cVar.toString());
        intent.putExtra(Intents.Scan.RESULT_FORMAT, cVar.getBarcodeFormat().toString());
        byte[] rawBytes = cVar.getRawBytes();
        if (rawBytes != null && rawBytes.length > 0) {
            intent.putExtra(Intents.Scan.RESULT_BYTES, rawBytes);
        }
        Map<ResultMetadataType, Object> resultMetadata = cVar.getResultMetadata();
        if (resultMetadata != null) {
            ResultMetadataType resultMetadataType = ResultMetadataType.UPC_EAN_EXTENSION;
            if (resultMetadata.containsKey(resultMetadataType)) {
                intent.putExtra(Intents.Scan.RESULT_UPC_EAN_EXTENSION, resultMetadata.get(resultMetadataType).toString());
            }
            Number number = (Number) resultMetadata.get(ResultMetadataType.ORIENTATION);
            if (number != null) {
                intent.putExtra(Intents.Scan.RESULT_ORIENTATION, number.intValue());
            }
            String str2 = (String) resultMetadata.get(ResultMetadataType.ERROR_CORRECTION_LEVEL);
            if (str2 != null) {
                intent.putExtra(Intents.Scan.RESULT_ERROR_CORRECTION_LEVEL, str2);
            }
            Iterable iterable = (Iterable) resultMetadata.get(ResultMetadataType.BYTE_SEGMENTS);
            if (iterable != null) {
                Iterator it = iterable.iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    intent.putExtra(Intents.Scan.RESULT_BYTE_SEGMENTS_PREFIX + i10, (byte[]) it.next());
                    i10++;
                }
            }
        }
        if (str != null) {
            intent.putExtra(Intents.Scan.RESULT_BARCODE_IMAGE_PATH, str);
        }
        return intent;
    }

    public static void setCameraPermissionReqCode(int i10) {
        f19573p = i10;
    }

    public void closeAndFinish() {
        if (this.f19575b.getBarcodeView().isCameraClosed()) {
            k();
        } else {
            this.f19584k = true;
        }
        this.f19575b.pause();
        this.f19581h.cancel();
    }

    public void decode() {
        this.f19575b.decodeSingle(this.f19585l);
    }

    public void displayFrameworkBugMessageAndExit(String str) {
        if (this.f19574a.isFinishing() || this.f19580g || this.f19584k) {
            return;
        }
        if (str.isEmpty()) {
            str = this.f19574a.getString(R.string.zxing_msg_camera_framework_bug);
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f19574a);
        builder.setTitle(this.f19574a.getString(R.string.zxing_app_name));
        builder.setMessage(str);
        builder.setPositiveButton(R.string.zxing_button_ok, new DialogInterface.OnClickListener() { // from class: com.journeyapps.barcodescanner.g
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.f19568a.k();
            }
        });
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.journeyapps.barcodescanner.h
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f19569a.k();
            }
        });
        builder.show();
    }

    public void initializeFromIntent(Intent intent, Bundle bundle) {
        this.f19574a.getWindow().addFlags(128);
        if (bundle != null) {
            this.f19576c = bundle.getInt("SAVED_ORIENTATION_LOCK", -1);
        }
        if (intent != null) {
            if (intent.getBooleanExtra(Intents.Scan.ORIENTATION_LOCKED, true)) {
                lockOrientation();
            }
            if (Intents.Scan.ACTION.equals(intent.getAction())) {
                this.f19575b.initializeFromIntent(intent);
            }
            if (!intent.getBooleanExtra(Intents.Scan.BEEP_ENABLED, true)) {
                this.f19582i.setBeepEnabled(false);
            }
            if (intent.hasExtra(Intents.Scan.SHOW_MISSING_CAMERA_PERMISSION_DIALOG)) {
                setShowMissingCameraPermissionDialog(intent.getBooleanExtra(Intents.Scan.SHOW_MISSING_CAMERA_PERMISSION_DIALOG, true), intent.getStringExtra(Intents.Scan.MISSING_CAMERA_PERMISSION_DIALOG_MESSAGE));
            }
            if (intent.hasExtra(Intents.Scan.TIMEOUT)) {
                this.f19583j.postDelayed(new Runnable() { // from class: com.journeyapps.barcodescanner.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f19567a.returnResultTimeout();
                    }
                }, intent.getLongExtra(Intents.Scan.TIMEOUT, 0L));
            }
            if (intent.getBooleanExtra(Intents.Scan.BARCODE_IMAGE_ENABLED, false)) {
                this.f19577d = true;
            }
        }
    }

    public final void k() {
        this.f19574a.finish();
    }

    public final String l(c cVar) {
        if (!this.f19577d) {
            return null;
        }
        Bitmap bitmap = cVar.getBitmap();
        try {
            File fileCreateTempFile = File.createTempFile("barcodeimage", ".jpg", this.f19574a.getCacheDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.close();
            return fileCreateTempFile.getAbsolutePath();
        } catch (IOException e10) {
            Log.w(f19572o, "Unable to create temporary file and store bitmap! " + e10);
            return null;
        }
    }

    public void lockOrientation() {
        if (this.f19576c == -1) {
            int rotation = this.f19574a.getWindowManager().getDefaultDisplay().getRotation();
            int i10 = this.f19574a.getResources().getConfiguration().orientation;
            int i11 = 0;
            if (i10 == 2) {
                if (rotation != 0 && rotation != 1) {
                    i11 = 8;
                }
            } else if (i10 == 1) {
                i11 = (rotation == 0 || rotation == 3) ? 1 : 9;
            }
            this.f19576c = i11;
        }
        this.f19574a.setRequestedOrientation(this.f19576c);
    }

    public final void m() {
        if (ContextCompat.checkSelfPermission(this.f19574a, "android.permission.CAMERA") == 0) {
            this.f19575b.resume();
        } else {
            if (this.f19587n) {
                return;
            }
            ActivityCompat.requestPermissions(this.f19574a, new String[]{"android.permission.CAMERA"}, f19573p);
            this.f19587n = true;
        }
    }

    public final void n() {
        Intent intent = new Intent(Intents.Scan.ACTION);
        intent.putExtra(Intents.Scan.MISSING_CAMERA_PERMISSION, true);
        this.f19574a.setResult(0, intent);
    }

    public void onDestroy() {
        this.f19580g = true;
        this.f19581h.cancel();
        this.f19583j.removeCallbacksAndMessages(null);
    }

    public void onPause() {
        this.f19581h.cancel();
        this.f19575b.pauseAndWait();
    }

    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        if (i10 == f19573p) {
            if (iArr.length > 0 && iArr[0] == 0) {
                this.f19575b.resume();
                return;
            }
            n();
            if (this.f19578e) {
                displayFrameworkBugMessageAndExit(this.f19579f);
            } else {
                closeAndFinish();
            }
        }
    }

    public void onResume() {
        m();
        this.f19581h.start();
    }

    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("SAVED_ORIENTATION_LOCK", this.f19576c);
    }

    public void returnResult(c cVar) {
        this.f19574a.setResult(-1, resultIntent(cVar, l(cVar)));
        closeAndFinish();
    }

    public void returnResultTimeout() {
        Intent intent = new Intent(Intents.Scan.ACTION);
        intent.putExtra(Intents.Scan.TIMEOUT, true);
        this.f19574a.setResult(0, intent);
        closeAndFinish();
    }

    public void setShowMissingCameraPermissionDialog(boolean z10) {
        setShowMissingCameraPermissionDialog(z10, "");
    }

    public void setShowMissingCameraPermissionDialog(boolean z10, String str) {
        this.f19578e = z10;
        if (str == null) {
            str = "";
        }
        this.f19579f = str;
    }
}
