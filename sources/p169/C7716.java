package p169;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import p155.C7602;
import p301.C8611;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: 飘花落叶言子哲苏楪兰世.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7716 extends C5851 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ AbstractC7715 f20974;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7716(AbstractC7715 abstractC7715) {
        super(15);
        this.f20974 = abstractC7715;
    }

    @Override // top.suzhelan.qstory.hook.item.chat.C5851
    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰 */
    public final C7602 mo3495(int i) {
        AbstractC7715 abstractC7715 = this.f20974;
        int i2 = i == 2 ? abstractC7715.f20966 : abstractC7715.f20965;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return mo3496(i2);
    }

    @Override // top.suzhelan.qstory.hook.item.chat.C5851
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲 */
    public final C7602 mo3496(int i) {
        return new C7602(AccessibilityNodeInfo.obtain(this.f20974.m12992(i).f20633));
    }

    @Override // top.suzhelan.qstory.hook.item.chat.C5851
    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰 */
    public final boolean mo3497(int i, int i2, Bundle bundle) {
        int i3;
        AbstractC7715 abstractC7715 = this.f20974;
        Chip chip = abstractC7715.f20971;
        if (i == -1) {
            return chip.performAccessibilityAction(i2, bundle);
        }
        if (i2 == 1) {
            return abstractC7715.m12994(i);
        }
        if (i2 == 2) {
            return abstractC7715.m13000(i);
        }
        boolean z = false;
        if (i2 == 64) {
            AccessibilityManager accessibilityManager = abstractC7715.f20970;
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i3 = abstractC7715.f20966) == i) {
                return false;
            }
            if (i3 != Integer.MIN_VALUE) {
                abstractC7715.f20966 = Integer.MIN_VALUE;
                chip.invalidate();
                abstractC7715.m12995(i3, 65536);
            }
            abstractC7715.f20966 = i;
            chip.invalidate();
            abstractC7715.m12995(i, 32768);
            return true;
        }
        if (i2 == 128) {
            if (abstractC7715.f20966 != i) {
                return false;
            }
            abstractC7715.f20966 = Integer.MIN_VALUE;
            chip.invalidate();
            abstractC7715.m12995(i, 65536);
            return true;
        }
        Chip chip2 = ((C8611) abstractC7715).f24147;
        if (i2 == 16) {
            if (i == 0) {
                return chip2.performClick();
            }
            if (i == 1) {
                chip2.playSoundEffect(0);
                View.OnClickListener onClickListener = chip2.f10225;
                if (onClickListener != null) {
                    onClickListener.onClick(chip2);
                    z = true;
                }
                if (chip2.f10219) {
                    chip2.f10220.m12995(1, 1);
                }
            }
        }
        return z;
    }
}
