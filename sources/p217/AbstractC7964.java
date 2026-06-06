package p217;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC2450;
import androidx.recyclerview.widget.AbstractC2484;
import androidx.recyclerview.widget.C2475;
import androidx.recyclerview.widget.RecyclerView;
import com.davemorrissey.labs.subscaleview.R;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.collections.EmptyList;
import lin.xposed.hook.javaplugin.view.ViewOnLongClickListenerC5544;
import lin.xposed.hook.view.main.itemview.ViewOnClickListenerC5561;
import p075.C6954;
import p315.C8667;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪世兰子哲苏.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7964 extends AbstractC2450 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public InterfaceC7958 f22041;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public InterfaceC7959 f22042;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public List f22043;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public RecyclerView f22044;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public List f22045;

    public AbstractC7964() {
        EmptyList emptyList = EmptyList.INSTANCE;
        emptyList.getClass();
        this.f22043 = emptyList;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public static void m13418(AbstractC7964 abstractC7964, List list) {
        if (list == null) {
            abstractC7964.getClass();
            list = EmptyList.INSTANCE;
        }
        abstractC7964.getClass();
        abstractC7964.f22043.getClass();
        list.getClass();
        List list2 = abstractC7964.f22043;
        abstractC7964.f22043 = list;
        abstractC7964.m4781();
        List list3 = abstractC7964.f22043;
        list2.getClass();
        list3.getClass();
    }

    public final void removeOnViewAttachStateChangeListener(InterfaceC7957 interfaceC7957) {
        interfaceC7957.getClass();
        List list = this.f22045;
        if (list != null) {
            list.remove(interfaceC7957);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final int mo4782(int i) {
        this.f22043.getClass();
        return mo13413(i, this.f22043);
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final long mo4783(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final int mo4784() {
        this.f22043.getClass();
        List list = this.f22043;
        list.getClass();
        return list.size();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏 */
    public int mo13413(int i, List list) {
        list.getClass();
        return 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final Context m13419() {
        RecyclerView recyclerView = this.f22044;
        if (recyclerView == null) {
            C5880.m11233("Please get it after onAttachedToRecyclerView()");
            return null;
        }
        Context context = recyclerView.getContext();
        context.getClass();
        return context;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏 */
    public void mo13414(AbstractC2484 abstractC2484, int i, Object obj, List list) {
        list.getClass();
        mo13417(abstractC2484, i, obj);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世 */
    public abstract AbstractC2484 mo13415(Context context, ViewGroup viewGroup, int i);

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲 */
    public boolean mo13416(int i) {
        return i == R.id.BaseQuickAdapter_empty_view;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public abstract void mo13417(AbstractC2484 abstractC2484, int i, Object obj);

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏 */
    public final void mo4787(RecyclerView recyclerView) {
        this.f22044 = null;
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰 */
    public final AbstractC2484 mo4788(int i, ViewGroup viewGroup) {
        if (i == R.id.BaseQuickAdapter_empty_view) {
            return new C8667(viewGroup);
        }
        Context context = viewGroup.getContext();
        context.getClass();
        AbstractC2484 abstractC2484Mo13415 = mo13415(context, viewGroup, i);
        if (this.f22042 != null) {
            abstractC2484Mo13415.itemView.setOnClickListener(new ViewOnClickListenerC5561(abstractC2484Mo13415, 9, this));
        }
        if (this.f22041 != null) {
            abstractC2484Mo13415.itemView.setOnLongClickListener(new ViewOnLongClickListenerC5544(abstractC2484Mo13415, 4, this));
        }
        return abstractC2484Mo13415;
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏 */
    public void mo4789(AbstractC2484 abstractC2484) {
        List list = this.f22045;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC7957) it.next()).getClass();
            }
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public void mo4792(AbstractC2484 abstractC2484) {
        int bindingAdapterPosition = abstractC2484.getBindingAdapterPosition();
        if (((abstractC2484 instanceof C8667) || (bindingAdapterPosition != -1 && mo13416(mo4782(bindingAdapterPosition)))) && (abstractC2484.itemView.getLayoutParams() instanceof C2475)) {
            ViewGroup.LayoutParams layoutParams = abstractC2484.itemView.getLayoutParams();
            layoutParams.getClass();
            ((C2475) layoutParams).f7423 = true;
        }
        List list = this.f22045;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((C7963) ((InterfaceC7957) it.next())).getClass();
                AbstractC2450 bindingAdapter = abstractC2484.getBindingAdapter();
                if (bindingAdapter != null) {
                    bindingAdapter.mo4784();
                }
                abstractC2484.getBindingAdapterPosition();
            }
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo4795(AbstractC2484 abstractC2484, int i) {
        if (abstractC2484 instanceof C8667) {
            C6954.m12231(((C8667) abstractC2484).f24455);
        } else {
            mo13417(abstractC2484, i, AbstractC4343.m8831(i, this.f22043));
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世 */
    public final void mo4796(AbstractC2484 abstractC2484, int i, List list) {
        list.getClass();
        if (list.isEmpty()) {
            mo4795(abstractC2484, i);
        } else if (abstractC2484 instanceof C8667) {
            C6954.m12231(((C8667) abstractC2484).f24455);
        } else {
            mo13414(abstractC2484, i, AbstractC4343.m8831(i, this.f22043), list);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final void mo4798(RecyclerView recyclerView) {
        this.f22044 = recyclerView;
    }
}
