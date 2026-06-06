package p356;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.activity.compose.C0004;
import androidx.recyclerview.widget.AbstractC2484;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
import java.util.ArrayList;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4344;
import p217.AbstractC7964;
import p253.AbstractC8186;
import p315.C8668;
import top.suzhelan.qstory.hook.item.mcp.config.C5867;
import top.yukonga.miuix.kmp.utils.C6048;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪子兰世.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8906 extends AbstractC7964 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public C0004 f25092;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final ArrayList f25093;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public C6048 f25094;

    public C8906(ArrayList arrayList) {
        AbstractC3056.m6668(-3540469292739088051L);
        this.f25093 = arrayList;
        AbstractC7964.m13418(this, AbstractC4343.m8804(arrayList));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final ArrayList m14527() {
        ArrayList arrayList = this.f25093;
        ArrayList arrayList2 = new ArrayList(AbstractC4344.m8832(arrayList, 10));
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC8186.m13661();
                throw null;
            }
            arrayList2.add(C5867.m11208((C5867) obj, false, i, 15));
            i = i2;
        }
        return arrayList2;
    }

    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世 */
    public final AbstractC2484 mo13415(Context context, ViewGroup viewGroup, int i) {
        AbstractC3056.m6668(-3540495801277238963L);
        AbstractC3056.m6668(-3540420970062040755L);
        return new C8668(R.layout.item_mcp_server_config, viewGroup);
    }

    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public final void mo13417(AbstractC2484 abstractC2484, int i, Object obj) {
        final C8668 c8668 = (C8668) abstractC2484;
        C5867 c5867 = (C5867) obj;
        AbstractC3056.m6668(-3540420957177138867L);
        if (c5867 == null) {
            return;
        }
        boolean z = c5867.f16035;
        c8668.m14339(R.id.tv_mcp_order, String.valueOf(i + 1));
        c8668.m14339(R.id.tv_mcp_title, c5867.f16037);
        c8668.m14339(R.id.tv_mcp_description, c5867.f16036);
        c8668.m14339(R.id.tv_mcp_status, AbstractC3056.m6668(z ? -3540798274349059763L : -3540798257169190579L));
        TextView textView = (TextView) c8668.m14340(R.id.tv_mcp_status);
        textView.setBackground(textView.getContext().getDrawable(z ? R.drawable.mcp_config_status_enabled : R.drawable.mcp_config_status_disabled));
        Switch r5 = (Switch) c8668.m14340(R.id.switch_mcp_enabled);
        r5.setOnCheckedChangeListener(null);
        r5.setChecked(z);
        r5.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: 飘花落叶言苏哲楪子兰世.飘花落叶言子楪苏世哲兰
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) throws NoSuchMethodException {
                AbstractC3056.m6668(-3540420927112367795L);
                compoundButton.getClass();
                int bindingAdapterPosition = c8668.getBindingAdapterPosition();
                if (bindingAdapterPosition == -1) {
                    return;
                }
                C8906 c8906 = this;
                ArrayList arrayList = c8906.f25093;
                C5867 c58672 = (C5867) AbstractC4343.m8831(bindingAdapterPosition, arrayList);
                if (c58672 == null) {
                    return;
                }
                arrayList.set(bindingAdapterPosition, C5867.m11208(c58672, z2, 0, 23));
                AbstractC7964.m13418(c8906, AbstractC4343.m8804(arrayList));
                C0004 c0004 = c8906.f25092;
                if (c0004 != null) {
                    c0004.invoke();
                }
            }
        });
        ImageView imageView = (ImageView) c8668.m14340(R.id.iv_mcp_drag);
        c8668.itemView.setOnClickListener(new ViewOnClickListenerC3182(r5, 29));
        imageView.setOnTouchListener(new View.OnTouchListener() { // from class: 飘花落叶言苏哲楪子兰世.飘花落叶言子楪苏世兰哲
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                C6048 c6048;
                if (motionEvent.getActionMasked() != 0 || (c6048 = this.f25094) == null) {
                    return false;
                }
                c6048.invoke(c8668);
                return false;
            }
        });
    }
}
