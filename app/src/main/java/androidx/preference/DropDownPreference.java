package androidx.preference;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class DropDownPreference extends ListPreference {
    public final Context Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ArrayAdapter f14410a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Spinner f14411b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final AdapterView.OnItemSelectedListener f14412c0;

    public class a implements AdapterView.OnItemSelectedListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            if (i10 >= 0) {
                String string = DropDownPreference.this.getEntryValues()[i10].toString();
                if (string.equals(DropDownPreference.this.getValue()) || !DropDownPreference.this.callChangeListener(string)) {
                    return;
                }
                DropDownPreference.this.setValue(string);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public DropDownPreference(@NonNull Context context) {
        this(context, null);
    }

    @NonNull
    public ArrayAdapter createAdapter() {
        return new ArrayAdapter(this.Z, R.layout.simple_spinner_dropdown_item);
    }

    public final int m(String str) {
        CharSequence[] entryValues = getEntryValues();
        if (str == null || entryValues == null) {
            return -1;
        }
        for (int length = entryValues.length - 1; length >= 0; length--) {
            if (TextUtils.equals(entryValues[length].toString(), str)) {
                return length;
            }
        }
        return -1;
    }

    public final void n() {
        this.f14410a0.clear();
        if (getEntries() != null) {
            for (CharSequence charSequence : getEntries()) {
                this.f14410a0.add(charSequence.toString());
            }
        }
    }

    @Override // androidx.preference.Preference
    public void notifyChanged() {
        super.notifyChanged();
        ArrayAdapter arrayAdapter = this.f14410a0;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(@NonNull e eVar) {
        Spinner spinner = (Spinner) eVar.itemView.findViewById(R$id.spinner);
        this.f14411b0 = spinner;
        spinner.setAdapter((SpinnerAdapter) this.f14410a0);
        this.f14411b0.setOnItemSelectedListener(this.f14412c0);
        this.f14411b0.setSelection(m(getValue()));
        super.onBindViewHolder(eVar);
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    public void onClick() {
        this.f14411b0.performClick();
    }

    @Override // androidx.preference.ListPreference
    public void setEntries(@NonNull CharSequence[] charSequenceArr) {
        super.setEntries(charSequenceArr);
        n();
    }

    @Override // androidx.preference.ListPreference
    public void setValueIndex(int i10) {
        setValue(getEntryValues()[i10].toString());
    }

    public DropDownPreference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.dropdownPreferenceStyle);
    }

    public DropDownPreference(@NonNull Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public DropDownPreference(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f14412c0 = new a();
        this.Z = context;
        this.f14410a0 = createAdapter();
        n();
    }
}
