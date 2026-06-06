package top.suzhelan.qstory.hook.item.chat;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.C2358;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3064;
import com.davemorrissey.labs.subscaleview.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import lin.xposed.hook.util.qq.QQAIOTool;
import net.bytebuddy.description.method.MethodDescription;
import p000.AbstractC6084;
import p007.AbstractC6133;
import p026.AbstractC6289;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p038.C6408;
import p316.C8672;
import p383.C9019;
import p383.C9022;
import p391.C9111;
import p392.C9122;
import top.suzhelan.qstory.hook.api.C5817;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.chat.飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/chat/飘花落叶言子世楪苏哲兰;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5835 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final int f15979 = 2720642;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C9111 f15980 = new C9111(AbstractC3056.m6668(-3540591278400229043L), 0);

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final LinkedHashMap f15976 = new LinkedHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final LinkedHashMap f15975 = new LinkedHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final ArrayList f15977 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final ArrayList f15978 = new ArrayList();

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        String strM6668 = AbstractC3056.m6668(-3540591750846631603L);
        C9111 c9111 = this.f15980;
        ArrayList arrayListM14641 = c9111.m14641(C9022.class, strM6668);
        ArrayList<C9022> arrayList = this.f15977;
        arrayList.addAll(arrayListM14641);
        ArrayList arrayListM146412 = c9111.m14641(C9019.class, AbstractC3056.m6668(-3540591699307024051L));
        ArrayList<C9019> arrayList2 = this.f15978;
        arrayList2.addAll(arrayListM146412);
        for (C9022 c9022 : arrayList) {
            this.f15976.put(c9022.f25318 + c9022.f25317, c9022);
        }
        for (C9019 c9019 : arrayList2) {
            this.f15975.put(c9019.f25315 + c9019.f25313, c9019);
        }
        C5851 c5851 = new C5851(this, 0);
        AbstractC3056.m6668(-3540643208849804979L);
        AbstractC3064.f9794 = c5851;
        C9122 c9122M14678 = C9122.m14678(AbstractC3056.m6668(-3540661556950093491L));
        c9122M14678.m14682(String.class, byte[].class, AbstractC6314.m11833(AbstractC3056.m6668(-3540664009376419507L)));
        c9122M14678.f25499 = AbstractC3056.m6668(-3540664344383868595L);
        m11798((Method) c9122M14678.m14683(), new C2358(this, 7));
        HashMap map = C5817.f15949;
        C8672.m14349(this, new C6408(this, 2));
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540591798091271859L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void m11187(ViewGroup viewGroup, String str) {
        Context context = viewGroup.getContext();
        int id = viewGroup.getId();
        int contentId = QQAIOTool.getContentId(viewGroup);
        Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540627772737343155L));
        Class cls = Integer.TYPE;
        cls.getClass();
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) AbstractC6084.m11389(new Object[]{-2, -2}, new Class[]{cls, cls}, clsM11833);
        AbstractC6313.m11832(layoutParams, AbstractC3056.m6668(-3540628288133418675L), Integer.valueOf(id));
        AbstractC6313.m11832(layoutParams, AbstractC3056.m6668(-3540628232298843827L), Integer.valueOf(id));
        AbstractC6313.m11832(layoutParams, AbstractC3056.m6668(-3540628176464268979L), Integer.valueOf(contentId));
        TextView textView = new TextView(context);
        StringBuilder sb = new StringBuilder();
        AbstractC6133.m11544(-3540591652062383795L, sb, str);
        sb.append(AbstractC3056.m6668(-3540591630587547315L));
        textView.setText(sb.toString());
        textView.setId(this.f15979);
        textView.setGravity(17);
        textView.setTextSize(14.0f);
        textView.setTextColor(context.getColor(R.color.QQ__res_0x24060001));
        textView.setClickable(false);
        viewGroup.addView(textView, layoutParams);
    }
}
