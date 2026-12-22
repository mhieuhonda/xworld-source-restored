package com.xiao.nicevideoplayer;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;
import java.util.List;
import kotlin.time.g;

/* JADX INFO: loaded from: classes6.dex */
public class ChangeClarityDialog extends Dialog {
    private boolean backCallbackRegistered;
    private int mCurrentCheckedIndex;
    private LinearLayout mLinearLayout;
    private OnClarityChangedListener mListener;

    public interface OnClarityChangedListener {
        void onClarityChanged(int i10);

        void onClarityNotChanged();
    }

    public static final class PredictiveBack {
        private PredictiveBack() {
        }

        public static void register(final ChangeClarityDialog changeClarityDialog) {
            if (Build.VERSION.SDK_INT >= 33) {
                OnBackInvokedDispatcher onBackInvokedDispatcher = changeClarityDialog.getOnBackInvokedDispatcher();
                Objects.requireNonNull(changeClarityDialog);
                onBackInvokedDispatcher.registerOnBackInvokedCallback(g.NANOS_IN_MILLIS, new OnBackInvokedCallback() { // from class: com.xiao.nicevideoplayer.b
                    public final void onBackInvoked() {
                        changeClarityDialog.handlePredictiveBack();
                    }
                });
            }
        }
    }

    public ChangeClarityDialog(Context context) {
        super(context, R.style.dialog_change_clarity);
        init(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePredictiveBack() {
        OnClarityChangedListener onClarityChangedListener = this.mListener;
        if (onClarityChangedListener != null) {
            onClarityChangedListener.onClarityNotChanged();
        }
        dismiss();
    }

    private void init(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        this.mLinearLayout = linearLayout;
        linearLayout.setGravity(17);
        this.mLinearLayout.setOrientation(1);
        this.mLinearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.xiao.nicevideoplayer.ChangeClarityDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ChangeClarityDialog.this.mListener != null) {
                    ChangeClarityDialog.this.mListener.onClarityNotChanged();
                }
                ChangeClarityDialog.this.dismiss();
            }
        });
        setContentView(this.mLinearLayout, new ViewGroup.LayoutParams(-1, -1));
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = NiceUtil.getScreenHeight(context);
        attributes.height = NiceUtil.getScreenWidth(context);
        getWindow().setAttributes(attributes);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        OnClarityChangedListener onClarityChangedListener = this.mListener;
        if (onClarityChangedListener != null) {
            onClarityChangedListener.onClarityNotChanged();
        }
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT < 33 || this.backCallbackRegistered) {
            return;
        }
        PredictiveBack.register(this);
        this.backCallbackRegistered = true;
    }

    public void setClarityGrade(List<String> list, int i10) {
        this.mCurrentCheckedIndex = i10;
        int i11 = 0;
        while (i11 < list.size()) {
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.item_change_clarity, (ViewGroup) this.mLinearLayout, false);
            textView.setTag(Integer.valueOf(i11));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.xiao.nicevideoplayer.ChangeClarityDialog.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (ChangeClarityDialog.this.mListener != null) {
                        int iIntValue = ((Integer) view.getTag()).intValue();
                        if (iIntValue != ChangeClarityDialog.this.mCurrentCheckedIndex) {
                            int i12 = 0;
                            while (i12 < ChangeClarityDialog.this.mLinearLayout.getChildCount()) {
                                ChangeClarityDialog.this.mLinearLayout.getChildAt(i12).setSelected(iIntValue == i12);
                                i12++;
                            }
                            ChangeClarityDialog.this.mListener.onClarityChanged(iIntValue);
                            ChangeClarityDialog.this.mCurrentCheckedIndex = iIntValue;
                        } else {
                            ChangeClarityDialog.this.mListener.onClarityNotChanged();
                        }
                    }
                    ChangeClarityDialog.this.dismiss();
                }
            });
            textView.setText(list.get(i11));
            textView.setSelected(i11 == i10);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
            marginLayoutParams.topMargin = i11 == 0 ? 0 : NiceUtil.dp2px(getContext(), 16.0f);
            this.mLinearLayout.addView(textView, marginLayoutParams);
            i11++;
        }
    }

    public void setOnClarityCheckedListener(OnClarityChangedListener onClarityChangedListener) {
        this.mListener = onClarityChangedListener;
    }
}
