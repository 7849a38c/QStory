package p257;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.RelativeLayout;
import androidx.appcompat.app.ViewOnClickListenerC0086;
import com.davemorrissey.labs.subscaleview.R;
import com.google.android.material.bottomappbar.ViewOnLayoutChangeListenerC3089;
import com.google.android.material.textfield.C3176;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.AbstractC3748;
import com.kongzue.dialogx.interfaces.InterfaceC3745;
import com.kongzue.dialogx.util.C3766;
import com.kongzue.dialogx.util.views.ActivityScreenShotImageView;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import com.kongzue.dialogx.util.views.MaxRelativeLayout;
import p033.AbstractC6321;
import p261.AbstractC8244;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8219 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final RelativeLayout f22682;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final MaxRelativeLayout f22683;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final RelativeLayout f22684;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final DialogXBaseRelativeLayout f22685;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ActivityScreenShotImageView f22686;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public C3766 f22687;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public float f22688;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public InterfaceC3745 f22689;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public boolean f22690;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final /* synthetic */ C8223 f22691;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public int f22692;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final Rect f22693;

    public C8219(C8223 c8223, View view) {
        C8223 c82232 = c8223.f22701;
        this.f22691 = c8223;
        this.f22688 = -1.0f;
        int i = 0;
        this.f22693 = new Rect(0, 0, 0, 0);
        this.f22690 = true;
        if (view == null) {
            return;
        }
        c8223.m8060(view);
        ActivityScreenShotImageView activityScreenShotImageView = (ActivityScreenShotImageView) view.findViewById(R.id.img_zoom_activity);
        this.f22686 = activityScreenShotImageView;
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout = (DialogXBaseRelativeLayout) view.findViewById(R.id.box_root);
        this.f22685 = dialogXBaseRelativeLayout;
        this.f22684 = (RelativeLayout) view.findViewById(R.id.box_bkg);
        MaxRelativeLayout maxRelativeLayout = (MaxRelativeLayout) view.findViewById(R.id.bkg);
        this.f22683 = maxRelativeLayout;
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.box_custom);
        this.f22682 = relativeLayout;
        activityScreenShotImageView.getClass();
        activityScreenShotImageView.f11609 = c8223;
        view.setBackgroundResource(R.color.black);
        activityScreenShotImageView.setVisibility(0);
        dialogXBaseRelativeLayout.m8086(c82232);
        c8223.m8068().setTranslationZ(0.0f);
        int i2 = 2;
        dialogXBaseRelativeLayout.f11631 = new C8232(this, i2);
        dialogXBaseRelativeLayout.f11632 = new C8228(this);
        C8219 c8219 = c8223.f22708;
        C3766 c3766 = new C3766();
        c3766.f11723 = false;
        c3766.m8104(c82232, c8219);
        this.f22687 = c3766;
        dialogXBaseRelativeLayout.m8087(0.0f);
        dialogXBaseRelativeLayout.post(new RunnableC8220(this, i));
        dialogXBaseRelativeLayout.f11635 = new C8228(this);
        maxRelativeLayout.f11646 = new C8228(this);
        relativeLayout.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC3089(this, i2));
        c8223.f22708 = this;
        m13726();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m13726() {
        GradientDrawable gradientDrawable;
        C8223 c8223 = this.f22691;
        C8223 c82232 = c8223.f22701;
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout = this.f22685;
        if (dialogXBaseRelativeLayout == null || c8223.m8071() == null) {
            return;
        }
        dialogXBaseRelativeLayout.f11634 = c8223.f11589;
        int[] iArr = c8223.f11583;
        int i = 1;
        dialogXBaseRelativeLayout.m8085(iArr[0], iArr[1], iArr[2], iArr[3]);
        AbstractC6321 abstractC6321 = AbstractC8244.f22822;
        MaxRelativeLayout maxRelativeLayout = this.f22683;
        maxRelativeLayout.m8088(0);
        int i2 = c8223.f11585;
        if (i2 == 0) {
            i2 = 0;
        }
        maxRelativeLayout.m8089(i2);
        maxRelativeLayout.setMinimumWidth(0);
        int i3 = c8223.f11584;
        if (i3 == 0) {
            i3 = 0;
        }
        maxRelativeLayout.setMinimumHeight(i3);
        int i4 = 6;
        if (c8223.f11580) {
            dialogXBaseRelativeLayout.setOnClickListener(new ViewOnClickListenerC0086(this, i4));
        } else {
            dialogXBaseRelativeLayout.setOnClickListener(null);
        }
        if (c8223.f22703 > -1.0f) {
            if ((maxRelativeLayout.getBackground() instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) maxRelativeLayout.getBackground()) != null) {
                float f = c8223.f22703;
                gradientDrawable.setCornerRadii(new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f});
            }
            maxRelativeLayout.setOutlineProvider(new C8216(this, i));
            maxRelativeLayout.setClipToOutline(true);
        }
        AbstractC3748 abstractC3748 = c8223.f22706;
        if (abstractC3748 != null) {
            abstractC3748.bindParent(this.f22682, c82232);
            boolean z = c8223.f22706.getCustomView() instanceof InterfaceC3745;
            AbstractC3748 abstractC37482 = c8223.f22706;
            if (z) {
                this.f22689 = (InterfaceC3745) abstractC37482.getCustomView();
            } else {
                KeyEvent.Callback callbackFindViewWithTag = abstractC37482.getCustomView().findViewWithTag("ScrollController");
                if (callbackFindViewWithTag instanceof InterfaceC3745) {
                    this.f22689 = (InterfaceC3745) callbackFindViewWithTag;
                }
            }
        }
        c8223.m8068().setBackgroundResource(R.color.black);
        this.f22686.setVisibility(0);
        this.f22687.m8104(c82232, this);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m13727() {
        C8223 c8223 = this.f22691;
        if (c8223.f11580) {
            m13731(this.f22685);
            return;
        }
        long j = c8223.f11586;
        if (j < 0) {
            j = 300;
        }
        MaxRelativeLayout maxRelativeLayout = this.f22683;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(maxRelativeLayout, "y", maxRelativeLayout.getY(), this.f22688);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m13728() {
        C8223 c8223;
        AbstractC3748 abstractC3748;
        ViewGroup.LayoutParams layoutParams;
        int height = this.f22682.getHeight();
        if (height == 0 || ((abstractC3748 = (c8223 = this.f22691).f22706) != null && abstractC3748.getCustomView() != null && (layoutParams = c8223.f22706.getCustomView().getLayoutParams()) != null && layoutParams.height == -1)) {
            height = (int) this.f22685.getSafeHeight();
        }
        this.f22692 = height;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final float m13729() {
        return Math.max(0.0f, this.f22685.getSafeHeight() - this.f22692);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m13730(int i, final int i2, boolean z) {
        this.f22690 = true;
        long j = this.f22691.f11575;
        if (j < 0) {
            j = 300;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: 飘花落叶言楪哲世兰子苏.飘花落叶言子楪哲兰世苏
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                C8219 c8219 = this.f22714;
                c8219.f22683.setY(iIntValue);
                c8219.m13728();
                float safeHeight = c8219.f22685.getSafeHeight() - c8219.f22692;
                if (safeHeight < 0.0f) {
                    safeHeight = 0.0f;
                }
                if (safeHeight != c8219.f22688) {
                    c8219.f22688 = safeHeight;
                    valueAnimator.cancel();
                    c8219.m13730(iIntValue, (int) safeHeight, true);
                } else if (iIntValue >= i2) {
                    c8219.f22690 = false;
                }
            }
        });
        valueAnimatorOfInt.start();
        this.f22683.setVisibility(0);
        if (z) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.addUpdateListener(new C3176(this, 3));
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m13731(View view) {
        if (view != null) {
            view.setEnabled(false);
        }
        C8223 c8223 = this.f22691;
        if (c8223.m8071() == null || c8223.f11582) {
            return;
        }
        int i = 2;
        if (c8223.f22704 == null) {
            c8223.f22704 = new C8213(this, i);
        }
        C8213 c8213 = c8223.f22704;
        if (c8213 != null) {
            int i2 = 1;
            c8223.f11582 = true;
            if (c8213 == null) {
                c8223.f22704 = new C8213(this, i);
            }
            c8223.f22704.m13725(c8223.f22701);
            RunnableC8220 runnableC8220 = new RunnableC8220(this, i2);
            long j = c8223.f11586;
            if (j == -1) {
                j = 300;
            }
            AbstractC3737.m8042(j, runnableC8220);
        }
    }
}
