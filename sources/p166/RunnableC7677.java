package p166;

import android.os.Handler;
import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import p167.AbstractC7705;
import p167.C7708;

/* JADX INFO: renamed from: 飘花落叶言子哲苏兰世楪.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC7677 extends AbstractC7705 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final WeakReference f20861;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final WeakReference f20862;

    public RunnableC7677(TextView textView, C7676 c7676) {
        this.f20862 = new WeakReference(textView);
        this.f20861 = new WeakReference(c7676);
    }

    @Override // java.lang.Runnable
    public final void run() {
        InputFilter[] filters;
        int length;
        TextView textView = (TextView) this.f20862.get();
        InputFilter inputFilter = (InputFilter) this.f20861.get();
        if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
            return;
        }
        for (InputFilter inputFilter2 : filters) {
            if (inputFilter2 == inputFilter) {
                if (textView.isAttachedToWindow()) {
                    CharSequence text = textView.getText();
                    C7708 c7708M12967 = C7708.m12967();
                    if (text == null) {
                        length = 0;
                    } else {
                        c7708M12967.getClass();
                        length = text.length();
                    }
                    CharSequence charSequenceM12973 = c7708M12967.m12973(0, length, 0, text);
                    if (text == charSequenceM12973) {
                        return;
                    }
                    int selectionStart = Selection.getSelectionStart(charSequenceM12973);
                    int selectionEnd = Selection.getSelectionEnd(charSequenceM12973);
                    textView.setText(charSequenceM12973);
                    if (charSequenceM12973 instanceof Spannable) {
                        Spannable spannable = (Spannable) charSequenceM12973;
                        if (selectionStart >= 0 && selectionEnd >= 0) {
                            Selection.setSelection(spannable, selectionStart, selectionEnd);
                            return;
                        } else if (selectionStart >= 0) {
                            Selection.setSelection(spannable, selectionStart);
                            return;
                        } else {
                            if (selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionEnd);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            }
        }
    }

    @Override // p167.AbstractC7705
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void mo12945() {
        Handler handler;
        TextView textView = (TextView) this.f20862.get();
        if (textView == null || (handler = textView.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }
}
