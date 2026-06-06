package p040;

import android.app.Activity;
import android.view.WindowManager;
import android.widget.ImageView;
import com.alibaba.fastjson2.AbstractC2904;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;
import com.google.protobuf.DescriptorProtos$Edition;
import java.util.concurrent.atomic.AtomicBoolean;
import p028.C6297;
import p035.ViewOnClickListenerC6332;
import p038.C6394;
import p175.AbstractC7734;

/* JADX INFO: renamed from: 飘花落叶言世哲苏兰楪子.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6426 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static ImageView f17611;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static WindowManager f17612;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static WindowManager.LayoutParams f17613;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static Activity f17614;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final AtomicBoolean f17615;

    static {
        AbstractC3056.m6668(-3540492502742355635L);
        f17615 = new AtomicBoolean();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static void m11932(Activity activity) {
        ImageView imageView = new ImageView(activity);
        f17611 = imageView;
        imageView.setImageDrawable(C6394.m11923());
        f17611.setAdjustViewBounds(true);
        f17611.setOnTouchListener(new ViewOnTouchListenerC6427());
        f17611.setOnClickListener(new ViewOnClickListenerC6332(activity, 1));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static WindowManager.LayoutParams m11933(Activity activity) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        f17613 = layoutParams;
        layoutParams.type = DescriptorProtos$Edition.EDITION_2023_VALUE;
        layoutParams.flags = 8;
        layoutParams.format = 1;
        layoutParams.width = AbstractC2904.m6267(activity, 30.0f);
        f17613.height = AbstractC2904.m6267(activity, 30.0f);
        C6297 c6297 = new C6297(AbstractC3056.m6668(-3540492502742355635L));
        int iIntValue = ((Integer) c6297.m11807(0, AbstractC3056.m6668(-3540492434022878899L))).intValue();
        int iIntValue2 = ((Integer) c6297.m11807(0, AbstractC3056.m6668(-3540492403958107827L))).intValue();
        WindowManager.LayoutParams layoutParams2 = f17613;
        if (iIntValue == 0) {
            iIntValue = 50;
        }
        layoutParams2.x = iIntValue;
        if (iIntValue2 == 0) {
            iIntValue2 = 50;
        }
        layoutParams2.y = iIntValue2;
        return layoutParams2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m11934(boolean z) {
        Activity activityM13018 = AbstractC7734.m13018();
        if (activityM13018 == null) {
            return;
        }
        try {
            AbstractC3065.m6858(activityM13018);
            AtomicBoolean atomicBoolean = f17615;
            if (!z || activityM13018.isFinishing()) {
                if (f17612 == null || !atomicBoolean.getAndSet(false)) {
                    return;
                }
                f17612.removeViewImmediate(f17611);
                C6297 c6297 = new C6297(AbstractC3056.m6668(-3540492502742355635L));
                c6297.m11803(Integer.valueOf(f17613.x), AbstractC3056.m6668(-3540492434022878899L));
                c6297.m11803(Integer.valueOf(f17613.y), AbstractC3056.m6668(-3540492403958107827L));
                c6297.mo11802();
                return;
            }
            if (activityM13018 == f17614) {
                if (atomicBoolean.getAndSet(true)) {
                    return;
                }
                f17612.addView(f17611, m11933(activityM13018));
                return;
            }
            if (atomicBoolean.getAndSet(false)) {
                f17612.removeViewImmediate(f17611);
            }
            f17612 = activityM13018.getWindowManager();
            m11932(activityM13018);
            f17612.addView(f17611, m11933(activityM13018));
            atomicBoolean.set(true);
            f17614 = activityM13018;
        } catch (Exception unused) {
        }
    }
}
