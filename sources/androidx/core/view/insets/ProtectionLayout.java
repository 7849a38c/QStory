package androidx.core.view.insets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.material.ripple.RunnableC1107;
import com.davemorrissey.labs.subscaleview.R;
import java.util.ArrayList;
import java.util.List;
import p007.AbstractC6133;
import p151.AbstractC7584;
import p151.C7580;
import p151.C7582;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class ProtectionLayout extends FrameLayout {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final Object f6460 = new Object();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public C7582 f6461;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final ArrayList f6462;

    public ProtectionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        this.f6462 = new ArrayList();
    }

    private C7580 getOrInstallSystemBarStateMonitor() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(R.id.tag_system_bar_state_monitor);
        if (tag instanceof C7580) {
            return (C7580) tag;
        }
        C7580 c7580 = new C7580(viewGroup);
        viewGroup.setTag(R.id.tag_system_bar_state_monitor, c7580);
        return c7580;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getTag() != f6460) {
            C7582 c7582 = this.f6461;
            int childCount = getChildCount() - (c7582 != null ? c7582.f20564.size() : 0);
            if (i > childCount || i < 0) {
                i = childCount;
            }
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m3982();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m3981();
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(R.id.tag_system_bar_state_monitor);
        if (tag instanceof C7580) {
            C7580 c7580 = (C7580) tag;
            if (c7580.f20555.isEmpty()) {
                c7580.f20556.post(new RunnableC1107(c7580, 20));
                viewGroup.setTag(R.id.tag_system_bar_state_monitor, null);
            }
        }
    }

    public void setProtections(List<AbstractC7584> list) {
        ArrayList arrayList = this.f6462;
        arrayList.clear();
        arrayList.addAll(list);
        if (isAttachedToWindow()) {
            m3982();
            requestApplyInsets();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m3981() {
        if (this.f6461 != null) {
            removeViews(getChildCount() - this.f6461.f20564.size(), this.f6461.f20564.size());
            int size = this.f6461.f20564.size();
            C7582 c7582 = this.f6461;
            if (size > 0) {
                ((AbstractC7584) c7582.f20564.get(0)).getClass();
                throw null;
            }
            ArrayList arrayList = c7582.f20564;
            if (!c7582.f20559) {
                c7582.f20559 = true;
                c7582.f20563.f20555.remove(c7582);
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    ((AbstractC7584) arrayList.get(size2)).f20573 = null;
                }
                arrayList.clear();
            }
            this.f6461 = null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m3982() {
        ArrayList arrayList = this.f6462;
        if (arrayList.isEmpty()) {
            m3981();
            return;
        }
        C7580 orInstallSystemBarStateMonitor = getOrInstallSystemBarStateMonitor();
        m3981();
        this.f6461 = new C7582(orInstallSystemBarStateMonitor, arrayList);
        getChildCount();
        if (this.f6461.f20564.size() <= 0) {
            return;
        }
        AbstractC7584 abstractC7584 = (AbstractC7584) this.f6461.f20564.get(0);
        getContext();
        abstractC7584.getClass();
        C5880.m11230(AbstractC6133.m11556(0, "Unexpected side: "));
    }
}
