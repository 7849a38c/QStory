package p217;

import android.content.Context;
import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.activity.AbstractC0053;
import androidx.recyclerview.widget.AbstractC2484;
import com.davemorrissey.labs.subscaleview.R;
import java.util.List;
import kotlin.collections.EmptyList;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪世兰子哲苏.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7960 extends AbstractC7964 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final SparseArray f22039;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public InterfaceC7962 f22040;

    public AbstractC7960() {
        EmptyList emptyList = EmptyList.INSTANCE;
        emptyList.getClass();
        this.f22043 = emptyList;
        this.f22039 = new SparseArray(1);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public static InterfaceC7961 m13412(AbstractC2484 abstractC2484) {
        Object tag = abstractC2484.itemView.getTag(R.id.BaseQuickAdapter_key_multi);
        if (tag instanceof InterfaceC7961) {
            return (InterfaceC7961) tag;
        }
        return null;
    }

    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final int mo13413(int i, List list) {
        list.getClass();
        InterfaceC7962 interfaceC7962 = this.f22040;
        if (interfaceC7962 != null) {
            return interfaceC7962.mo11236(i, list);
        }
        return 0;
    }

    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final void mo13414(AbstractC2484 abstractC2484, int i, Object obj, List list) {
        list.getClass();
        if (list.isEmpty()) {
            InterfaceC7961 interfaceC7961M13412 = m13412(abstractC2484);
            if (interfaceC7961M13412 != null) {
                interfaceC7961M13412.mo11521(abstractC2484, i, obj);
                return;
            }
            return;
        }
        InterfaceC7961 interfaceC7961M134122 = m13412(abstractC2484);
        if (interfaceC7961M134122 != null) {
            interfaceC7961M134122.mo11523(abstractC2484, i, obj, list);
        }
    }

    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final AbstractC2484 mo13415(Context context, ViewGroup viewGroup, int i) {
        InterfaceC7961 interfaceC7961 = (InterfaceC7961) this.f22039.get(i);
        if (interfaceC7961 == null) {
            C5880.m11230(AbstractC0053.m161(i, "ViewType: ", " not found onViewHolderListener，please use addItemType() first!"));
            return null;
        }
        Context context2 = viewGroup.getContext();
        context2.getClass();
        AbstractC2484 abstractC2484Mo11522 = interfaceC7961.mo11522(context2, viewGroup);
        abstractC2484Mo11522.itemView.setTag(R.id.BaseQuickAdapter_key_multi, interfaceC7961);
        return abstractC2484Mo11522;
    }

    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final boolean mo13416(int i) {
        if (super.mo13416(i)) {
            return true;
        }
        return false;
    }

    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final void mo13417(AbstractC2484 abstractC2484, int i, Object obj) {
        InterfaceC7961 interfaceC7961M13412 = m13412(abstractC2484);
        if (interfaceC7961M13412 != null) {
            interfaceC7961M13412.mo11521(abstractC2484, i, obj);
        }
    }

    @Override // p217.AbstractC7964, androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏 */
    public final void mo4789(AbstractC2484 abstractC2484) {
        super.mo4789(abstractC2484);
        m13412(abstractC2484);
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世 */
    public final void mo4790(AbstractC2484 abstractC2484) {
        abstractC2484.getClass();
        m13412(abstractC2484);
    }

    @Override // androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰 */
    public final boolean mo4791(AbstractC2484 abstractC2484) {
        m13412(abstractC2484);
        return false;
    }

    @Override // p217.AbstractC7964, androidx.recyclerview.widget.AbstractC2450
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final void mo4792(AbstractC2484 abstractC2484) {
        super.mo4792(abstractC2484);
        m13412(abstractC2484);
    }
}
