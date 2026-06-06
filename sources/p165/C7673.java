package p165;

import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import androidx.profileinstaller.ChoreographerFrameCallbackC2446;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.types.C4870;
import p033.AbstractC6321;
import p305.InterfaceC8624;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子哲苏世兰楪.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7673 extends AbstractC7666 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public boolean f20852;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public C7672 f20853;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public float f20854;

    public C7673(InterfaceC8624 interfaceC8624, AbstractC6321 abstractC6321) {
        super(interfaceC8624, abstractC6321);
        this.f20853 = null;
        this.f20854 = Float.MAX_VALUE;
        this.f20852 = false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m12942() {
        if (this.f20853.f20846 <= 0.0d) {
            C5880.m11227("Spring animations can only come to an end when there is damping");
            return;
        }
        C4870 c4870 = AbstractC7666.m12939().f20834;
        c4870.getClass();
        if (Thread.currentThread() != ((Looper) c4870.f14161).getThread()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f20822) {
            this.f20852 = true;
        }
    }

    /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Object, 飘花落叶言子哲苏世兰楪.飘花落叶言子楪世苏哲兰] */
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m12943(float f) {
        if (this.f20822) {
            this.f20854 = f;
            return;
        }
        if (this.f20853 == null) {
            this.f20853 = new C7672(f);
        }
        C7672 c7672 = this.f20853;
        double d = f;
        c7672.f20850 = d;
        double d2 = (float) d;
        if (d2 > 3.4028234663852886E38d) {
            C5880.m11227("Final position of the spring cannot be greater than the max value.");
            return;
        }
        float f2 = this.f20821;
        if (d2 < f2) {
            C5880.m11227("Final position of the spring cannot be less than the min value.");
            return;
        }
        double dAbs = Math.abs(this.f20827 * 0.75f);
        c7672.f20844 = dAbs;
        c7672.f20843 = dAbs * 62.5d;
        C4870 c4870 = AbstractC7666.m12939().f20834;
        c4870.getClass();
        if (Thread.currentThread() != ((Looper) c4870.f14161).getThread()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        boolean z = this.f20822;
        if (z || z) {
            return;
        }
        this.f20822 = true;
        float fMo7074 = this.f20823.mo7074(this.f20824);
        this.f20825 = fMo7074;
        if (fMo7074 > Float.MAX_VALUE || fMo7074 < f2) {
            C5880.m11230("Starting value need to be in between min value and max value");
            return;
        }
        C7670 c7670M12939 = AbstractC7666.m12939();
        ArrayList arrayList = c7670M12939.f20837;
        if (arrayList.size() == 0) {
            ((Choreographer) c7670M12939.f20834.f14160).postFrameCallback(new ChoreographerFrameCallbackC2446(c7670M12939.f20835));
            if (Build.VERSION.SDK_INT >= 33) {
                c7670M12939.f20840 = ValueAnimator.getDurationScale();
                if (c7670M12939.f20839 == null) {
                    c7670M12939.f20839 = new C4870(c7670M12939, 18);
                }
                final C4870 c48702 = c7670M12939.f20839;
                if (((C7671) c48702.f14160) == null) {
                    ?? r1 = new ValueAnimator.DurationScaleChangeListener() { // from class: 飘花落叶言子哲苏世兰楪.飘花落叶言子楪世苏哲兰
                        @Override // android.animation.ValueAnimator.DurationScaleChangeListener
                        public final void onChanged(float f3) {
                            ((C7670) c48702.f14161).f20840 = f3;
                        }
                    };
                    c48702.f14160 = r1;
                    ValueAnimator.registerDurationScaleChangeListener(r1);
                }
            }
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }
}
