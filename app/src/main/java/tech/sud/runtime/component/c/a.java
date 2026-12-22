package tech.sud.runtime.component.c;

import android.content.Context;
import android.media.AudioManager;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AudioManager f46132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final tech.sud.runtime.core.g f46133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AudioManager.OnAudioFocusChangeListener f46134c = new AudioManager.OnAudioFocusChangeListener() { // from class: tech.sud.runtime.component.c.a.1
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i10) {
            if (i10 == -2 || i10 == -1) {
                a.this.f46133b.b(13, 1);
            } else {
                if (i10 != 1) {
                    return;
                }
                a.this.f46133b.b(13, 0);
            }
        }
    };

    public a(tech.sud.runtime.core.g gVar, Context context) {
        this.f46132a = null;
        this.f46133b = gVar;
        if (this.f46132a == null) {
            this.f46132a = (AudioManager) context.getApplicationContext().getSystemService("audio");
            c();
        }
    }

    public void b() {
        AudioManager audioManager = this.f46132a;
        if (audioManager != null) {
            audioManager.abandonAudioFocus(this.f46134c);
        }
    }

    public void c() {
        AudioManager audioManager = this.f46132a;
        if (audioManager != null) {
            audioManager.requestAudioFocus(this.f46134c, 3, 3);
        }
    }

    public void a() {
        b();
        this.f46132a = null;
    }
}
