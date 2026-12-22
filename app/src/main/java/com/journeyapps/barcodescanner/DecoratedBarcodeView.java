package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.ResultPoint;
import com.google.zxing.client.android.DecodeFormatManager;
import com.google.zxing.client.android.DecodeHintManager;
import com.google.zxing.client.android.Intents;
import com.google.zxing.client.android.R;
import com.journeyapps.barcodescanner.camera.CameraSettings;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class DecoratedBarcodeView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BarcodeView f19531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewfinderView f19532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f19533c;

    public interface a {
    }

    public class b implements com.journeyapps.barcodescanner.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.journeyapps.barcodescanner.b f19534a;

        public b(com.journeyapps.barcodescanner.b bVar) {
            this.f19534a = bVar;
        }

        @Override // com.journeyapps.barcodescanner.b
        public void barcodeResult(c cVar) {
            this.f19534a.barcodeResult(cVar);
        }

        @Override // com.journeyapps.barcodescanner.b
        public void possibleResultPoints(List<ResultPoint> list) {
            Iterator<ResultPoint> it = list.iterator();
            while (it.hasNext()) {
                DecoratedBarcodeView.this.f19532b.addPossibleResultPoint(it.next());
            }
            this.f19534a.possibleResultPoints(list);
        }
    }

    public DecoratedBarcodeView(Context context) {
        super(context);
        b();
    }

    public final void b() {
        c(null);
    }

    public final void c(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.zxing_view);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.zxing_view_zxing_scanner_layout, R.layout.zxing_barcode_scanner);
        typedArrayObtainStyledAttributes.recycle();
        View.inflate(getContext(), resourceId, this);
        BarcodeView barcodeView = (BarcodeView) findViewById(R.id.zxing_barcode_surface);
        this.f19531a = barcodeView;
        if (barcodeView == null) {
            throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.BarcodeView on provided layout with the id \"zxing_barcode_surface\".");
        }
        barcodeView.initializeAttributes(attributeSet);
        ViewfinderView viewfinderView = (ViewfinderView) findViewById(R.id.zxing_viewfinder_view);
        this.f19532b = viewfinderView;
        if (viewfinderView == null) {
            throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.ViewfinderView on provided layout with the id \"zxing_viewfinder_view\".");
        }
        viewfinderView.setCameraPreview(this.f19531a);
        this.f19533c = (TextView) findViewById(R.id.zxing_status_view);
    }

    public void changeCameraParameters(c8.h hVar) {
        this.f19531a.changeCameraParameters(hVar);
    }

    public void decodeContinuous(com.journeyapps.barcodescanner.b bVar) {
        this.f19531a.decodeContinuous(new b(bVar));
    }

    public void decodeSingle(com.journeyapps.barcodescanner.b bVar) {
        this.f19531a.decodeSingle(new b(bVar));
    }

    public BarcodeView getBarcodeView() {
        return (BarcodeView) findViewById(R.id.zxing_barcode_surface);
    }

    public CameraSettings getCameraSettings() {
        return this.f19531a.getCameraSettings();
    }

    public l getDecoderFactory() {
        return this.f19531a.getDecoderFactory();
    }

    public TextView getStatusView() {
        return this.f19533c;
    }

    public ViewfinderView getViewFinder() {
        return this.f19532b;
    }

    public void initializeFromIntent(Intent intent) {
        int intExtra;
        Set<BarcodeFormat> decodeFormats = DecodeFormatManager.parseDecodeFormats(intent);
        Map<DecodeHintType, ?> decodeHints = DecodeHintManager.parseDecodeHints(intent);
        CameraSettings cameraSettings = new CameraSettings();
        if (intent.hasExtra(Intents.Scan.CAMERA_ID) && (intExtra = intent.getIntExtra(Intents.Scan.CAMERA_ID, -1)) >= 0) {
            cameraSettings.setRequestedCameraId(intExtra);
        }
        if (intent.hasExtra(Intents.Scan.TORCH_ENABLED) && intent.getBooleanExtra(Intents.Scan.TORCH_ENABLED, false)) {
            setTorchOn();
        }
        String stringExtra = intent.getStringExtra(Intents.Scan.PROMPT_MESSAGE);
        if (stringExtra != null) {
            setStatusText(stringExtra);
        }
        int intExtra2 = intent.getIntExtra(Intents.Scan.SCAN_TYPE, 0);
        String stringExtra2 = intent.getStringExtra(Intents.Scan.CHARACTER_SET);
        new MultiFormatReader().setHints(decodeHints);
        this.f19531a.setCameraSettings(cameraSettings);
        this.f19531a.setDecoderFactory(new o(decodeFormats, decodeHints, stringExtra2, intExtra2));
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 == 24) {
            setTorchOn();
            return true;
        }
        if (i10 == 25) {
            setTorchOff();
            return true;
        }
        if (i10 == 27 || i10 == 80) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    public void pause() {
        this.f19531a.pause();
    }

    public void pauseAndWait() {
        this.f19531a.pauseAndWait();
    }

    public void resume() {
        this.f19531a.resume();
    }

    public void setCameraSettings(CameraSettings cameraSettings) {
        this.f19531a.setCameraSettings(cameraSettings);
    }

    public void setDecoderFactory(l lVar) {
        this.f19531a.setDecoderFactory(lVar);
    }

    public void setStatusText(String str) {
        TextView textView = this.f19533c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setTorchListener(a aVar) {
    }

    public void setTorchOff() {
        this.f19531a.setTorch(false);
    }

    public void setTorchOn() {
        this.f19531a.setTorch(true);
    }

    public DecoratedBarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c(attributeSet);
    }

    public DecoratedBarcodeView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        c(attributeSet);
    }
}
