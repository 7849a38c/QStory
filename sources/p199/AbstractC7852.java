package p199;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import p203.C7879;

/* JADX INFO: renamed from: 飘花落叶言子苏兰世楪哲.飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7852 extends AbstractC7849 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public boolean f21500;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public boolean f21501;

    @Override // p199.AbstractC7849, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f21500 || this.f21501) {
            ViewParent parent = getParent();
            if (parent instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) parent;
                int visibility = getVisibility();
                float elevation = getElevation();
                for (int i = 0; i < this.f21487; i++) {
                    View view = (View) constraintLayout.f6395.get(this.f21489[i]);
                    if (view != null) {
                        if (this.f21500) {
                            view.setVisibility(visibility);
                        }
                        if (this.f21501 && elevation > 0.0f) {
                            view.setTranslationZ(view.getTranslationZ() + elevation);
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m13164((ConstraintLayout) parent);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m13164((ConstraintLayout) parent);
    }

    @Override // p199.AbstractC7849
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final void mo13163(ConstraintLayout constraintLayout) {
        m13164(constraintLayout);
    }

    @Override // p199.AbstractC7849
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public void mo13168(AttributeSet attributeSet) {
        super.mo13168(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC7857.f21524);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 6) {
                    this.f21500 = true;
                } else if (index == 22) {
                    this.f21501 = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public abstract void mo3912(C7879 c7879, int i, int i2);
}
