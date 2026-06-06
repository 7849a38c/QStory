package top.suzhelan.qstory.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.AbstractC3056;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p010.AbstractC6154;
import p230.C8044;
import p353.InterfaceC8880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Ltop/suzhelan/qstory/ui/views/CustomRecycleView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "L飘花落叶言苏哲楪兰世子/飘花落叶言子楪世苏哲兰;", "飘花落叶言子兰楪哲苏世", "L飘花落叶言苏哲楪兰世子/飘花落叶言子楪世苏哲兰;", "getOnTouchTouchCallback", "()L飘花落叶言苏哲楪兰世子/飘花落叶言子楪世苏哲兰;", "setOnTouchTouchCallback", "(L飘花落叶言苏哲楪兰世子/飘花落叶言子楪世苏哲兰;)V", "onTouchTouchCallback", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class CustomRecycleView extends RecyclerView {

    /* JADX INFO: renamed from: 飘花落叶言子兰楪哲苏世, reason: contains not printable characters and from kotlin metadata */
    public InterfaceC8880 onTouchTouchCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomRecycleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC3056.m6668(-3540495801277238963L);
        context.getClass();
        AbstractC3056.m6668(-3540715570458807987L);
        attributeSet.getClass();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        InterfaceC8880 interfaceC8880;
        AbstractC3056.m6668(-3540715828156845747L);
        motionEvent.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            InterfaceC8880 interfaceC88802 = this.onTouchTouchCallback;
            if (interfaceC88802 != null) {
                String strM6668 = AbstractC3056.m6668(-3540562923026140851L);
                String str = AbstractC6154.f16778;
                AbstractC6154.m11573(strM6668, AbstractC3056.m6668(-3540443608834657971L));
                ((FollowRecycleViewLinearLayout) ((C8044) interfaceC88802).f22219).setDisableScroll(true);
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && (interfaceC8880 = this.onTouchTouchCallback) != null) {
            String strM66682 = AbstractC3056.m6668(-3540562884371435187L);
            String str2 = AbstractC6154.f16778;
            AbstractC6154.m11573(strM66682, AbstractC3056.m6668(-3540443608834657971L));
            ((FollowRecycleViewLinearLayout) ((C8044) interfaceC8880).f22219).setDisableScroll(false);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final InterfaceC8880 getOnTouchTouchCallback() {
        return this.onTouchTouchCallback;
    }

    public final void setOnTouchTouchCallback(InterfaceC8880 interfaceC8880) {
        this.onTouchTouchCallback = interfaceC8880;
    }
}
