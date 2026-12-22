package com.nineoldandroids.animation;

import android.view.animation.Interpolator;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f19625a = null;

    /* JADX INFO: renamed from: com.nineoldandroids.animation.a$a, reason: collision with other inner class name */
    public interface InterfaceC0300a {
        void onAnimationCancel(a aVar);

        void onAnimationEnd(a aVar);

        void onAnimationRepeat(a aVar);

        void onAnimationStart(a aVar);
    }

    public void addListener(InterfaceC0300a interfaceC0300a) {
        if (this.f19625a == null) {
            this.f19625a = new ArrayList();
        }
        this.f19625a.add(interfaceC0300a);
    }

    public void cancel() {
    }

    public void end() {
    }

    public abstract long getDuration();

    public ArrayList<InterfaceC0300a> getListeners() {
        return this.f19625a;
    }

    public abstract long getStartDelay();

    public abstract boolean isRunning();

    public boolean isStarted() {
        return isRunning();
    }

    public void removeAllListeners() {
        ArrayList arrayList = this.f19625a;
        if (arrayList != null) {
            arrayList.clear();
            this.f19625a = null;
        }
    }

    public void removeListener(InterfaceC0300a interfaceC0300a) {
        ArrayList arrayList = this.f19625a;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(interfaceC0300a);
        if (this.f19625a.size() == 0) {
            this.f19625a = null;
        }
    }

    public abstract a setDuration(long j10);

    public abstract void setInterpolator(Interpolator interpolator);

    public abstract void setStartDelay(long j10);

    public void setTarget(Object obj) {
    }

    public void setupEndValues() {
    }

    public void setupStartValues() {
    }

    public void start() {
    }

    @Override // 
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public a mo4218clone() {
        try {
            a aVar = (a) super.clone();
            ArrayList arrayList = this.f19625a;
            if (arrayList != null) {
                aVar.f19625a = new ArrayList();
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    aVar.f19625a.add(arrayList.get(i10));
                }
            }
            return aVar;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }
}
