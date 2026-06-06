package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.core.view.InterfaceC2283;
import com.google.android.material.checkbox.C3106;
import com.google.android.material.checkbox.C3110;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.textfield.C3198;
import java.util.ArrayList;
import p128.AbstractC7479;
import p129.C7482;

/* JADX INFO: renamed from: androidx.appcompat.widget.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C0188 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ Object f740;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f741;

    public C0188(InterfaceC2283 interfaceC2283, View view) {
        this.f741 = 1;
        this.f740 = interfaceC2283;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i = this.f741;
        Object obj = this.f740;
        switch (i) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.f424 = null;
                actionBarOverlayLayout.f433 = false;
                break;
            case 1:
                ((InterfaceC2283) obj).mo607();
                break;
            case 5:
                super.onAnimationCancel(animator);
                FocusRingDrawable focusRingDrawable = (FocusRingDrawable) obj;
                focusRingDrawable.f10394 = 1.0f;
                focusRingDrawable.invalidateSelf();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i = this.f741;
        Object obj = this.f740;
        switch (i) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.f424 = null;
                actionBarOverlayLayout.f433 = false;
                break;
            case 1:
                ((InterfaceC2283) obj).mo323();
                break;
            case 2:
                C3198 c3198 = (C3198) obj;
                c3198.m7268();
                c3198.f10785.start();
                break;
            case 3:
                ((AbstractC7479) obj).m12686();
                animator.removeListener(this);
                break;
            case 4:
                C7482 c7482 = (C7482) obj;
                ArrayList arrayList = new ArrayList(c7482.f20281);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ColorStateList colorStateList = ((C3110) arrayList.get(i2)).f10205.f10188;
                    if (colorStateList != null) {
                        c7482.setTintList(colorStateList);
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i = this.f741;
        Object obj = this.f740;
        switch (i) {
            case 1:
                ((InterfaceC2283) obj).mo324();
                break;
            case 4:
                C7482 c7482 = (C7482) obj;
                ArrayList arrayList = new ArrayList(c7482.f20281);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    C3106 c3106 = ((C3110) arrayList.get(i2)).f10205;
                    ColorStateList colorStateList = c3106.f10188;
                    if (colorStateList != null) {
                        c7482.setTint(colorStateList.getColorForState(c3106.f10196, colorStateList.getDefaultColor()));
                    }
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ C0188(Object obj, int i) {
        this.f741 = i;
        this.f740 = obj;
    }
}
