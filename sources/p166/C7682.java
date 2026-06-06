package p166;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import p167.C7708;

/* JADX INFO: renamed from: 飘花落叶言子哲苏兰世楪.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7682 implements TextWatcher {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public RunnableC7680 f20870;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public boolean f20871 = true;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final EditText f20872;

    public C7682(EditText editText) {
        this.f20872 = editText;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m12946(EditText editText, int i) {
        int length;
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C7708 c7708M12967 = C7708.m12967();
            if (editableText == null) {
                length = 0;
            } else {
                c7708M12967.getClass();
                length = editableText.length();
            }
            c7708M12967.m12973(0, length, 0, editableText);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        EditText editText = this.f20872;
        if (!editText.isInEditMode() && this.f20871 && C7708.m12966() && i2 <= i3 && (charSequence instanceof Spannable)) {
            int iM12970 = C7708.m12967().m12970();
            if (iM12970 != 0) {
                if (iM12970 == 1) {
                    C7708.m12967().m12973(i, i3 + i, 0, (Spannable) charSequence);
                    return;
                } else if (iM12970 != 3) {
                    return;
                }
            }
            C7708 c7708M12967 = C7708.m12967();
            if (this.f20870 == null) {
                this.f20870 = new RunnableC7680(editText);
            }
            c7708M12967.m12972(this.f20870);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
