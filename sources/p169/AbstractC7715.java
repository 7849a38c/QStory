package p169;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.AbstractC2270;
import androidx.core.view.C2246;
import bsh.C2632;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p075.C6954;
import p075.C6957;
import p155.C7602;
import p301.C8610;
import p301.C8611;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: 飘花落叶言子哲苏楪兰世.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7715 extends C2246 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public C7716 f20967;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final AccessibilityManager f20970;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final Chip f20971;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public static final Rect f20962 = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public static final C6954 f20961 = new C6954(8);

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public static final C6957 f20963 = new C6957(8);

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final Rect f20969 = new Rect();

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final Rect f20968 = new Rect();

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final Rect f20972 = new Rect();

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final int[] f20973 = new int[2];

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public int f20966 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public int f20965 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public int f20964 = Integer.MIN_VALUE;

    public AbstractC7715(Chip chip) {
        this.f20971 = chip;
        this.f20970 = (AccessibilityManager) chip.getContext().getSystemService("accessibility");
        chip.setFocusable(true);
        if (chip.getImportantForAccessibility() == 0) {
            chip.setImportantForAccessibility(1);
        }
    }

    @Override // androidx.core.view.C2246
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo3581(View view, C7602 c7602) {
        AccessibilityNodeInfo accessibilityNodeInfo = c7602.f20633;
        this.f6546.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        Chip chip = ((C8611) this).f24147;
        C8610 c8610 = chip.f10224;
        accessibilityNodeInfo.setCheckable(c8610 != null && c8610.f24133);
        accessibilityNodeInfo.setClickable(chip.isClickable());
        c7602.m12801(chip.getAccessibilityClassName());
        c7602.m12794(chip.getText());
    }

    @Override // androidx.core.view.C2246
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final C5851 mo3566(View view) {
        if (this.f20967 == null) {
            this.f20967 = new C7716(this);
        }
        return this.f20967;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final C7602 m12992(int i) {
        if (i != -1) {
            return m12998(i);
        }
        Chip chip = this.f20971;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(chip);
        C7602 c7602 = new C7602(accessibilityNodeInfoObtain);
        WeakHashMap weakHashMap = AbstractC2270.f6593;
        chip.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        mo12999(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            C2632.m5294("Views cannot have both real and virtual children");
            return null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            c7602.f20633.addChild(chip, ((Integer) arrayList.get(i2)).intValue());
        }
        return c7602;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0145  */
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m12993(int r21, android.graphics.Rect r22) {
        /*
            Method dump skipped, instruction units count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p169.AbstractC7715.m12993(int, android.graphics.Rect):boolean");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final boolean m12994(int i) {
        int i2;
        Chip chip = this.f20971;
        if ((!chip.isFocused() && !chip.requestFocus()) || (i2 = this.f20965) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            m13000(i2);
        }
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        this.f20965 = i;
        mo12997(i, true);
        m12995(i, 8);
        return true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final void m12995(int i, int i2) {
        View view;
        ViewParent parent;
        AccessibilityEvent accessibilityEventObtain;
        if (i == Integer.MIN_VALUE || !this.f20970.isEnabled() || (parent = (view = this.f20971).getParent()) == null) {
            return;
        }
        if (i != -1) {
            accessibilityEventObtain = AccessibilityEvent.obtain(i2);
            C7602 c7602M12992 = m12992(i);
            accessibilityEventObtain.getText().add(c7602M12992.m12797());
            AccessibilityNodeInfo accessibilityNodeInfo = c7602M12992.f20633;
            accessibilityEventObtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            accessibilityEventObtain.setScrollable(accessibilityNodeInfo.isScrollable());
            accessibilityEventObtain.setPassword(accessibilityNodeInfo.isPassword());
            accessibilityEventObtain.setEnabled(accessibilityNodeInfo.isEnabled());
            accessibilityEventObtain.setChecked(accessibilityNodeInfo.isChecked());
            if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
                C2632.m5294("Callbacks must add text or a content description in populateEventForVirtualViewId()");
                return;
            } else {
                accessibilityEventObtain.setClassName(accessibilityNodeInfo.getClassName());
                accessibilityEventObtain.setSource(view, i);
                accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
            }
        } else {
            accessibilityEventObtain = AccessibilityEvent.obtain(i2);
            view.onInitializeAccessibilityEvent(accessibilityEventObtain);
        }
        parent.requestSendAccessibilityEvent(view, accessibilityEventObtain);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public abstract void mo12996(int i, C7602 c7602);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public abstract void mo12997(int i, boolean z);

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final C7602 m12998(int i) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        C7602 c7602 = new C7602(accessibilityNodeInfoObtain);
        accessibilityNodeInfoObtain.setEnabled(true);
        accessibilityNodeInfoObtain.setFocusable(true);
        c7602.m12801("android.view.View");
        Rect rect = f20962;
        accessibilityNodeInfoObtain.setBoundsInParent(rect);
        c7602.m12800(rect);
        c7602.f20632 = -1;
        Chip chip = this.f20971;
        accessibilityNodeInfoObtain.setParent(chip);
        mo12996(i, c7602);
        if (c7602.m12797() == null && accessibilityNodeInfoObtain.getContentDescription() == null) {
            C2632.m5294("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
            return null;
        }
        Rect rect2 = this.f20968;
        accessibilityNodeInfoObtain.getBoundsInParent(rect2);
        Rect rect3 = this.f20969;
        c7602.m12789(rect3);
        if (rect2.equals(rect) && rect3.equals(rect)) {
            C2632.m5294("Callbacks must set parent bounds or screen bounds in populateNodeForVirtualViewId()");
            return null;
        }
        int actions = accessibilityNodeInfoObtain.getActions();
        if ((actions & 64) != 0) {
            C2632.m5294("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            return null;
        }
        if ((actions & 128) != 0) {
            C2632.m5294("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            return null;
        }
        accessibilityNodeInfoObtain.setPackageName(chip.getContext().getPackageName());
        c7602.f20631 = i;
        accessibilityNodeInfoObtain.setSource(chip, i);
        if (this.f20966 == i) {
            accessibilityNodeInfoObtain.setAccessibilityFocused(true);
            c7602.m12793(128);
        } else {
            accessibilityNodeInfoObtain.setAccessibilityFocused(false);
            c7602.m12793(64);
        }
        boolean z = this.f20965 == i;
        if (z) {
            c7602.m12793(2);
        } else if (accessibilityNodeInfoObtain.isFocusable()) {
            c7602.m12793(1);
        }
        accessibilityNodeInfoObtain.setFocused(z);
        int[] iArr = this.f20973;
        chip.getLocationOnScreen(iArr);
        if (rect3.equals(rect)) {
            accessibilityNodeInfoObtain.setBoundsInParent(rect2);
            Rect rect4 = new Rect();
            rect4.set(rect2);
            if (c7602.f20632 != -1) {
                C7602 c76022 = new C7602(AccessibilityNodeInfo.obtain());
                Rect rect5 = new Rect();
                for (int i2 = c7602.f20632; i2 != -1; i2 = c76022.f20632) {
                    c76022.f20632 = -1;
                    AccessibilityNodeInfo accessibilityNodeInfo = c76022.f20633;
                    accessibilityNodeInfo.setParent(chip, -1);
                    accessibilityNodeInfo.setBoundsInParent(rect);
                    mo12996(i2, c76022);
                    accessibilityNodeInfo.getBoundsInParent(rect5);
                    rect4.offset(rect5.left, rect5.top);
                }
            }
            chip.getLocationOnScreen(iArr);
            rect4.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
            c7602.m12800(rect4);
            c7602.m12789(rect3);
        }
        Rect rect6 = this.f20972;
        if (chip.getLocalVisibleRect(rect6)) {
            rect6.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
            if (rect3.intersect(rect6)) {
                c7602.m12800(rect3);
                if (!rect3.isEmpty() && chip.getWindowVisibility() == 0) {
                    Object parent = chip.getParent();
                    while (true) {
                        if (parent instanceof View) {
                            View view = (View) parent;
                            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                                break;
                            }
                            parent = view.getParent();
                        } else if (parent != null) {
                            c7602.f20633.setVisibleToUser(true);
                        }
                    }
                }
            }
        }
        return c7602;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public abstract void mo12999(ArrayList arrayList);

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final boolean m13000(int i) {
        if (this.f20965 != i) {
            return false;
        }
        this.f20965 = Integer.MIN_VALUE;
        mo12997(i, false);
        m12995(i, 8);
        return true;
    }
}
