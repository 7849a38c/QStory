package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import p199.C7846;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class Guideline extends View {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public boolean f6396;

    public Guideline(Context context) {
        super(context);
        this.f6396 = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z) {
        this.f6396 = z;
    }

    public void setGuidelineBegin(int i) {
        C7846 c7846 = (C7846) getLayoutParams();
        if (this.f6396 && c7846.f21442 == i) {
            return;
        }
        c7846.f21442 = i;
        setLayoutParams(c7846);
    }

    public void setGuidelineEnd(int i) {
        C7846 c7846 = (C7846) getLayoutParams();
        if (this.f6396 && c7846.f21441 == i) {
            return;
        }
        c7846.f21441 = i;
        setLayoutParams(c7846);
    }

    public void setGuidelinePercent(float f) {
        C7846 c7846 = (C7846) getLayoutParams();
        if (this.f6396 && c7846.f21440 == f) {
            return;
        }
        c7846.f21440 = f;
        setLayoutParams(c7846);
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6396 = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }
}
