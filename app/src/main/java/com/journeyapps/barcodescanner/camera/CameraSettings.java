package com.journeyapps.barcodescanner.camera;

/* JADX INFO: loaded from: classes5.dex */
public class CameraSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19538a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f19539b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19540c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19541d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19542e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19543f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f19544g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f19545h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FocusMode f19546i = FocusMode.AUTO;

    public enum FocusMode {
        AUTO,
        CONTINUOUS,
        INFINITY,
        MACRO
    }

    public FocusMode getFocusMode() {
        return this.f19546i;
    }

    public int getRequestedCameraId() {
        return this.f19538a;
    }

    public boolean isAutoFocusEnabled() {
        return this.f19542e;
    }

    public boolean isAutoTorchEnabled() {
        return this.f19545h;
    }

    public boolean isBarcodeSceneModeEnabled() {
        return this.f19540c;
    }

    public boolean isContinuousFocusEnabled() {
        return this.f19543f;
    }

    public boolean isExposureEnabled() {
        return this.f19544g;
    }

    public boolean isMeteringEnabled() {
        return this.f19541d;
    }

    public boolean isScanInverted() {
        return this.f19539b;
    }

    public void setAutoFocusEnabled(boolean z10) {
        this.f19542e = z10;
        if (z10 && this.f19543f) {
            this.f19546i = FocusMode.CONTINUOUS;
        } else if (z10) {
            this.f19546i = FocusMode.AUTO;
        } else {
            this.f19546i = null;
        }
    }

    public void setAutoTorchEnabled(boolean z10) {
        this.f19545h = z10;
    }

    public void setBarcodeSceneModeEnabled(boolean z10) {
        this.f19540c = z10;
    }

    public void setContinuousFocusEnabled(boolean z10) {
        this.f19543f = z10;
        if (z10) {
            this.f19546i = FocusMode.CONTINUOUS;
        } else if (this.f19542e) {
            this.f19546i = FocusMode.AUTO;
        } else {
            this.f19546i = null;
        }
    }

    public void setExposureEnabled(boolean z10) {
        this.f19544g = z10;
    }

    public void setFocusMode(FocusMode focusMode) {
        this.f19546i = focusMode;
    }

    public void setMeteringEnabled(boolean z10) {
        this.f19541d = z10;
    }

    public void setRequestedCameraId(int i10) {
        this.f19538a = i10;
    }

    public void setScanInverted(boolean z10) {
        this.f19539b = z10;
    }
}
