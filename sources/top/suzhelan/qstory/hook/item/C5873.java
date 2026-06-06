package top.suzhelan.qstory.hook.item;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.AbstractC3056;
import kotlin.text.AbstractC5143;
import p193.C7823;
import p352.C8869;
import p356.C8895;
import p356.C8904;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5873 implements TextWatcher {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f16042;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ View f16043;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16044;

    public /* synthetic */ C5873(int i, View view, Object obj) {
        this.f16044 = i;
        this.f16042 = obj;
        this.f16043 = view;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.f16044) {
            case 0:
                if (((C5876) this.f16042).f17374.booleanValue() && String.valueOf(editable).equals(AbstractC3056.m6668(-3540633150036397747L))) {
                    Object parent = ((TextView) this.f16043).getParent();
                    View view = parent instanceof View ? (View) parent : null;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = this.f16044;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = this.f16044;
        int i5 = 8;
        View view = this.f16043;
        Object obj = this.f16042;
        switch (i4) {
            case 0:
                break;
            case 1:
                C8895 c8895 = ((C8869) obj).f25008;
                String strValueOf = String.valueOf(charSequence);
                c8895.getClass();
                AbstractC3056.m6668(-3540798141205073587L);
                c8895.f25064 = AbstractC5143.m10150(strValueOf).toString();
                c8895.m14525();
                ImageView imageView = (ImageView) view;
                if (charSequence != null && charSequence.length() != 0) {
                    i5 = 0;
                }
                imageView.setVisibility(i5);
                break;
            default:
                C8904 c8904 = (C8904) ((C7823) obj).f21369;
                String strValueOf2 = String.valueOf(charSequence);
                c8904.getClass();
                AbstractC3056.m6668(-3540798141205073587L);
                c8904.f25086 = AbstractC5143.m10150(strValueOf2).toString();
                c8904.m14526();
                ImageView imageView2 = (ImageView) view;
                if (charSequence != null && charSequence.length() != 0) {
                    i5 = 0;
                }
                imageView2.setVisibility(i5);
                break;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    private final void m11219(Editable editable) {
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    private final void m11220(Editable editable) {
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    private final void m11215(int i, int i2, int i3, CharSequence charSequence) {
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    private final void m11216(int i, int i2, int i3, CharSequence charSequence) {
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    private final void m11217(int i, int i2, int i3, CharSequence charSequence) {
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    private final void m11218(int i, int i2, int i3, CharSequence charSequence) {
    }
}
