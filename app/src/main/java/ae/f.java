package ae;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScaleGestureDetector f291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public VelocityTracker f296h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f297i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f298j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f299k = 0;

    public class a implements ScaleGestureDetector.OnScaleGestureListener {
        public a() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                return false;
            }
            f.this.f292d.onScale(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            return f.this.f292d.onScaleBegin();
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            f.this.f292d.onScaleEnd();
        }
    }

    public interface b {
        void onActionCancel(@NonNull MotionEvent motionEvent);

        void onActionDown(@NonNull MotionEvent motionEvent);

        void onActionUp(@NonNull MotionEvent motionEvent);
    }

    public interface c {
        void onDrag(float f10, float f11);

        void onFling(float f10, float f11, float f12, float f13);

        void onScale(float f10, float f11, float f12);

        boolean onScaleBegin();

        void onScaleEnd();
    }

    public f(Context context) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f290b = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f289a = viewConfiguration.getScaledTouchSlop();
        this.f291c = new ScaleGestureDetector(context, new a());
    }

    public float getActiveX(@NonNull MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f299k);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    public float getActiveY(@NonNull MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f299k);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    public boolean isDragging() {
        return this.f297i;
    }

    public boolean isScaling() {
        return this.f291c.isInProgress();
    }

    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        try {
            this.f291c.onTouchEvent(motionEvent);
            try {
                int action = motionEvent.getAction() & 255;
                if (action == 0) {
                    this.f298j = motionEvent.getPointerId(0);
                } else if (action == 1 || action == 3) {
                    this.f298j = -1;
                } else if (action == 6) {
                    int pointerIndex = yd.f.getPointerIndex(motionEvent.getAction());
                    if (motionEvent.getPointerId(pointerIndex) == this.f298j) {
                        int i10 = pointerIndex == 0 ? 1 : 0;
                        this.f298j = motionEvent.getPointerId(i10);
                        this.f294f = motionEvent.getX(i10);
                        this.f295g = motionEvent.getY(i10);
                    }
                }
                int i11 = this.f298j;
                if (i11 == -1) {
                    i11 = 0;
                }
                this.f299k = motionEvent.findPointerIndex(i11);
                try {
                    int action2 = motionEvent.getAction();
                    if (action2 == 0) {
                        VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
                        this.f296h = velocityTrackerObtain;
                        if (velocityTrackerObtain != null) {
                            velocityTrackerObtain.addMovement(motionEvent);
                        } else {
                            nd.e.w("ScaleDragGestureDetector", "Velocity tracker is null");
                        }
                        this.f294f = getActiveX(motionEvent);
                        this.f295g = getActiveY(motionEvent);
                        this.f297i = false;
                        b bVar = this.f293e;
                        if (bVar != null) {
                            bVar.onActionDown(motionEvent);
                        }
                    } else if (action2 == 1) {
                        if (this.f297i && this.f296h != null) {
                            this.f294f = getActiveX(motionEvent);
                            this.f295g = getActiveY(motionEvent);
                            this.f296h.addMovement(motionEvent);
                            this.f296h.computeCurrentVelocity(1000);
                            float xVelocity = this.f296h.getXVelocity();
                            float yVelocity = this.f296h.getYVelocity();
                            if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f290b) {
                                this.f292d.onFling(this.f294f, this.f295g, -xVelocity, -yVelocity);
                            }
                        }
                        VelocityTracker velocityTracker = this.f296h;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                            this.f296h = null;
                        }
                        b bVar2 = this.f293e;
                        if (bVar2 != null) {
                            bVar2.onActionUp(motionEvent);
                        }
                    } else if (action2 == 2) {
                        float activeX = getActiveX(motionEvent);
                        float activeY = getActiveY(motionEvent);
                        float f10 = activeX - this.f294f;
                        float f11 = activeY - this.f295g;
                        if (!this.f297i) {
                            this.f297i = Math.sqrt((double) ((f10 * f10) + (f11 * f11))) >= ((double) this.f289a);
                        }
                        if (this.f297i) {
                            this.f292d.onDrag(f10, f11);
                            this.f294f = activeX;
                            this.f295g = activeY;
                            VelocityTracker velocityTracker2 = this.f296h;
                            if (velocityTracker2 != null) {
                                velocityTracker2.addMovement(motionEvent);
                            }
                        }
                    } else if (action2 == 3) {
                        VelocityTracker velocityTracker3 = this.f296h;
                        if (velocityTracker3 != null) {
                            velocityTracker3.recycle();
                            this.f296h = null;
                        }
                        b bVar3 = this.f293e;
                        if (bVar3 != null) {
                            bVar3.onActionCancel(motionEvent);
                        }
                    }
                } catch (IllegalArgumentException unused) {
                }
                return true;
            } catch (IllegalArgumentException e10) {
                e10.printStackTrace();
                return true;
            }
        } catch (IllegalArgumentException e11) {
            e11.printStackTrace();
            return true;
        }
    }

    public void setActionListener(b bVar) {
        this.f293e = bVar;
    }

    public void setOnGestureListener(c cVar) {
        this.f292d = cVar;
    }
}
