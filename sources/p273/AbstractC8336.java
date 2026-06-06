package p273;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.C1093;
import androidx.recyclerview.widget.AbstractC2450;
import androidx.recyclerview.widget.AbstractC2484;
import androidx.recyclerview.widget.AbstractC2519;
import androidx.recyclerview.widget.C2475;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import lin.xposed.hook.javaplugin.dialog.ViewOnClickListenerC5532;
import p033.C6327;
import p038.ViewOnLongClickListenerC6383;
import p230.C8044;

/* JADX INFO: renamed from: 飘花落叶言楪哲苏世兰子.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8336 extends AbstractC2450 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final SparseArray f23000;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final SparseArray f23001;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final List f23002;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final C8044 f23003;

    public AbstractC8336(List list) {
        list.getClass();
        this.f23002 = list;
        this.f23001 = new SparseArray();
        this.f23000 = new SparseArray();
        C8044 c8044 = new C8044(9, false);
        c8044.f22219 = new SparseArray();
        this.f23003 = c8044;
    }

    public final void setOnItemClickListener(InterfaceC8337 interfaceC8337) {
        interfaceC8337.getClass();
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final int mo4782(int i) {
        SparseArray sparseArray = this.f23001;
        if (i < sparseArray.size()) {
            return sparseArray.keyAt(i);
        }
        if (m13836(i)) {
            int size = i - sparseArray.size();
            int iMo4784 = mo4784() - sparseArray.size();
            SparseArray sparseArray2 = this.f23000;
            return sparseArray2.keyAt(size - (iMo4784 - sparseArray2.size()));
        }
        C8044 c8044 = this.f23003;
        if (((SparseArray) c8044.f22219).size() <= 0) {
            return 0;
        }
        this.f23002.get(i - sparseArray.size());
        sparseArray.size();
        SparseArray sparseArray3 = (SparseArray) c8044.f22219;
        int size2 = sparseArray3.size() - 1;
        if (-1 >= size2) {
            return 0;
        }
        ((C8339) sparseArray3.valueAt(size2)).getClass();
        return sparseArray3.keyAt(size2);
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final int mo4784() {
        return this.f23000.size() + this.f23001.size() + this.f23002.size();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final boolean m13836(int i) {
        SparseArray sparseArray = this.f23001;
        return i >= ((mo4784() - sparseArray.size()) - this.f23000.size()) + sparseArray.size();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final void m13837(C8335 c8335, Object obj, List list) {
        c8335.getAdapterPosition();
        this.f23001.size();
        C8044 c8044 = this.f23003;
        c8044.getClass();
        SparseArray sparseArray = (SparseArray) c8044.f22219;
        if (sparseArray.size() > 0) {
            C8339 c8339 = (C8339) sparseArray.valueAt(0);
            c8339.getClass();
            C6327 c6327 = c8339.f23005;
            if (list == null || list.isEmpty()) {
                c6327.m11880(c8335, obj);
            } else {
                c6327.m11880(c8335, obj);
            }
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰 */
    public final AbstractC2484 mo4788(int i, ViewGroup viewGroup) {
        SparseArray sparseArray = this.f23001;
        if (sparseArray.get(i) != null) {
            int i2 = C8335.f22998;
            Object obj = sparseArray.get(i);
            obj.getClass();
            return new C8335((View) obj);
        }
        SparseArray sparseArray2 = this.f23000;
        if (sparseArray2.get(i) != null) {
            int i3 = C8335.f22998;
            Object obj2 = sparseArray2.get(i);
            obj2.getClass();
            return new C8335((View) obj2);
        }
        Object obj3 = ((SparseArray) this.f23003.f22219).get(i);
        obj3.getClass();
        int i4 = ((C8339) obj3).f23005.f23004;
        int i5 = C8335.f22998;
        Context context = viewGroup.getContext();
        context.getClass();
        View viewInflate = LayoutInflater.from(context).cloneInContext(context).inflate(i4, viewGroup, false);
        viewInflate.getClass();
        C8335 c8335 = new C8335(viewInflate);
        View view = c8335.f22999;
        view.getClass();
        view.setOnClickListener(new ViewOnClickListenerC5532(this, c8335));
        view.setOnLongClickListener(new ViewOnLongClickListenerC6383(this, c8335));
        return c8335;
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final void mo4792(AbstractC2484 abstractC2484) {
        ViewGroup.LayoutParams layoutParams;
        C8335 c8335 = (C8335) abstractC2484;
        int layoutPosition = c8335.getLayoutPosition();
        if ((layoutPosition >= this.f23001.size() && !m13836(layoutPosition)) || (layoutParams = c8335.itemView.getLayoutParams()) == null || !(layoutParams instanceof C2475)) {
            return;
        }
        ((C2475) layoutParams).f7423 = true;
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo4795(AbstractC2484 abstractC2484, int i) {
        C8335 c8335 = (C8335) abstractC2484;
        SparseArray sparseArray = this.f23001;
        if (i >= sparseArray.size() && !m13836(i)) {
            m13837(c8335, this.f23002.get(i - sparseArray.size()), null);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世 */
    public final void mo4796(AbstractC2484 abstractC2484, int i, List list) {
        C8335 c8335 = (C8335) abstractC2484;
        list.getClass();
        SparseArray sparseArray = this.f23001;
        if (i >= sparseArray.size() && !m13836(i)) {
            m13837(c8335, this.f23002.get(i - sparseArray.size()), list);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final void mo4798(RecyclerView recyclerView) {
        C1093 c1093 = new C1093(this, 9);
        AbstractC2519 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.mo4622(new C8334(c1093, gridLayoutManager, gridLayoutManager.f7151));
            gridLayoutManager.m4620(gridLayoutManager.f7141);
        }
    }

    public final void setMOnItemClickListener(InterfaceC8337 interfaceC8337) {
    }
}
