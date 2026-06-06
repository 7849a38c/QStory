package p301;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C2242;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.C3152;

/* JADX INFO: renamed from: 飘花落叶言楪苏世哲子兰.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class ViewGroupOnHierarchyChangeListenerC8613 implements ViewGroup.OnHierarchyChangeListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ AbstractC8612 f24154;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public ViewGroup.OnHierarchyChangeListener f24155;

    public ViewGroupOnHierarchyChangeListenerC8613(AbstractC8612 abstractC8612) {
        this.f24154 = abstractC8612;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        AbstractC8612 abstractC8612 = this.f24154;
        if (view == abstractC8612 && (view2 instanceof Chip)) {
            if (view2.getId() == -1) {
                view2.setId(View.generateViewId());
            }
            C3152 c3152 = abstractC8612.f24150;
            Chip chip = (Chip) view2;
            c3152.f10496.put(Integer.valueOf(chip.getId()), chip);
            if (chip.isChecked()) {
                c3152.m7189(chip);
            }
            chip.setInternalOnCheckedChangeListener(new C2242(c3152, 12));
        }
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f24155;
        if (onHierarchyChangeListener != null) {
            onHierarchyChangeListener.onChildViewAdded(view, view2);
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
        AbstractC8612 abstractC8612 = this.f24154;
        if (view == abstractC8612 && (view2 instanceof Chip)) {
            C3152 c3152 = abstractC8612.f24150;
            Chip chip = (Chip) view2;
            c3152.getClass();
            chip.setInternalOnCheckedChangeListener(null);
            c3152.f10496.remove(Integer.valueOf(chip.getId()));
            c3152.f10495.remove(Integer.valueOf(chip.getId()));
        }
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f24155;
        if (onHierarchyChangeListener != null) {
            onHierarchyChangeListener.onChildViewRemoved(view, view2);
        }
    }
}
