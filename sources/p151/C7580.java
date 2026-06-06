package p151;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ViewOnAttachStateChangeListenerC1841;
import androidx.core.view.AbstractC2193;
import androidx.core.view.AbstractC2270;
import androidx.fragment.app.C2358;
import com.kongzue.dialogx.util.views.C3755;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p164.C7660;

/* JADX INFO: renamed from: 飘花落叶言子哲世兰楪苏.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7580 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public int f20552;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public C7660 f20553;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public C7660 f20554;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ArrayList f20555 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C7581 f20556;

    public C7580(ViewGroup viewGroup) {
        View childAt;
        C7660 c7660 = C7660.f20809;
        this.f20554 = c7660;
        this.f20553 = c7660;
        Drawable background = viewGroup.getBackground();
        this.f20552 = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        C7581 c7581 = new C7581(this, viewGroup.getContext(), viewGroup);
        this.f20556 = c7581;
        c7581.setVisibility(8);
        c7581.setWillNotDraw(true);
        C2358 c2358 = new C2358(this, 21);
        WeakHashMap weakHashMap = AbstractC2270.f6593;
        AbstractC2193.m3994(c7581, c2358);
        AbstractC2270.m4232(c7581, new C3755(this));
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                childAt = null;
                break;
            }
            childAt = viewGroup.getChildAt(childCount);
            if (childAt.isAttachedToWindow() != viewGroup.isAttachedToWindow()) {
                break;
            } else {
                childCount--;
            }
        }
        if (childAt == null) {
            viewGroup.addView(c7581, 0);
        } else {
            childAt.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1841(5, viewGroup, c7581));
        }
    }
}
