package p301;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import com.davemorrissey.labs.subscaleview.R;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import p155.C7602;
import p155.C7605;
import p169.AbstractC7715;

/* JADX INFO: renamed from: 飘花落叶言楪苏世哲子兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8611 extends AbstractC7715 {

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public final /* synthetic */ Chip f24147;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8611(Chip chip, Chip chip2) {
        super(chip2);
        this.f24147 = chip;
    }

    @Override // p169.AbstractC7715
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰 */
    public final void mo12996(int i, C7602 c7602) {
        AccessibilityNodeInfo accessibilityNodeInfo = c7602.f20633;
        if (i != 1) {
            accessibilityNodeInfo.setContentDescription("");
            accessibilityNodeInfo.setBoundsInParent(Chip.f10209);
            return;
        }
        Chip chip = this.f24147;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            accessibilityNodeInfo.setContentDescription(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            accessibilityNodeInfo.setContentDescription(chip.getContext().getString(R.string.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
        }
        accessibilityNodeInfo.setBoundsInParent(chip.getCloseIconTouchBoundsInt());
        c7602.m12792(C7605.f20635);
        accessibilityNodeInfo.setEnabled(chip.isEnabled());
        c7602.m12801(Button.class.getName());
    }

    @Override // p169.AbstractC7715
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final void mo12997(int i, boolean z) {
        Chip chip = this.f24147;
        if (i == 1) {
            chip.f10213 = z;
        }
        C8610 c8610 = chip.f10224;
        boolean z2 = chip.f10213;
        boolean zM14247 = false;
        if (c8610.f24140 != null) {
            zM14247 = c8610.m14247(z2 ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : C8610.f24085);
        }
        if (zM14247) {
            chip.refreshDrawableState();
        }
    }

    @Override // p169.AbstractC7715
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世 */
    public final void mo12999(ArrayList arrayList) {
        C8610 c8610;
        arrayList.add(0);
        Rect rect = Chip.f10209;
        Chip chip = this.f24147;
        if (!chip.m7101() || (c8610 = chip.f10224) == null || !c8610.f24139 || chip.f10225 == null) {
            return;
        }
        arrayList.add(1);
    }
}
