package p356;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.recyclerview.widget.AbstractC2484;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.davemorrissey.labs.subscaleview.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC4394;
import lin.xposed.hook.view.main.itemview.ViewOnClickListenerC5561;
import p007.AbstractC6133;
import p217.InterfaceC7961;
import p253.AbstractC8186;
import p315.C8668;
import top.suzhelan.qstory.hook.plugin.entity.NewFriendInfo;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪子兰世.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8896 implements InterfaceC7961 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C8895 f25068;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f25069;

    public /* synthetic */ C8896(C8895 c8895, int i) {
        this.f25069 = i;
        this.f25068 = c8895;
    }

    @Override // p217.InterfaceC7961
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo11521(AbstractC2484 abstractC2484, int i, Object obj) {
        int i2;
        int i3 = this.f25069;
        C8895 c8895 = this.f25068;
        switch (i3) {
            case 0:
                C8668 c8668 = (C8668) abstractC2484;
                AbstractC8892 abstractC8892 = (AbstractC8892) obj;
                AbstractC3056.m6668(-3540420957177138867L);
                c8668.getClass();
                C8893 c8893 = abstractC8892 instanceof C8893 ? (C8893) abstractC8892 : null;
                if (c8893 == null) {
                    return;
                }
                int i4 = c8893.f25060;
                c8668.m14339(R.id.tv_group_name, c8893.f25059);
                StringBuilder sb = new StringBuilder();
                sb.append(c8893.f25058);
                sb.append((char) 20154);
                c8668.m14339(R.id.tv_group_count, sb.toString());
                ((ImageView) c8668.m14340(R.id.iv_group_arrow)).setRotation(c8893.f25057 ? 90.0f : 0.0f);
                List list = c8895.f25067;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((NewFriendInfo) obj2).categoryId == i4) {
                        arrayList.add(obj2);
                    }
                }
                int i5 = 0;
                if (arrayList.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator it = arrayList.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        if (AbstractC4394.m8917(c8895.f25066.get(((NewFriendInfo) it.next()).uin), Boolean.TRUE) && (i2 = i2 + 1) < 0) {
                            AbstractC8186.m13662();
                            throw null;
                        }
                    }
                }
                ImageView imageView = (ImageView) c8668.m14340(R.id.iv_group_checkbox);
                imageView.setImageResource(i2 == 0 ? R.drawable.cb_group_unchecked : i2 == arrayList.size() ? R.drawable.cb_group_checked : R.drawable.cb_indeterminate);
                c8668.itemView.setOnClickListener(new ViewOnClickListenerC8897(c8893, c8895, i4, i5));
                imageView.setOnClickListener(new ViewOnClickListenerC8897(i2, arrayList, c8895));
                return;
            default:
                C8668 c86682 = (C8668) abstractC2484;
                AbstractC8892 abstractC88922 = (AbstractC8892) obj;
                AbstractC3056.m6668(-3540420957177138867L);
                c86682.getClass();
                C8894 c8894 = abstractC88922 instanceof C8894 ? (C8894) abstractC88922 : null;
                if (c8894 == null) {
                    return;
                }
                NewFriendInfo newFriendInfo = c8894.f25061;
                String str = newFriendInfo.remark;
                AbstractC3056.m6668(-3540665211967262387L);
                str.getClass();
                c86682.m14339(R.id.tv_friend_name, str.length() > 0 ? newFriendInfo.remark : newFriendInfo.nickname);
                StringBuilder sb2 = new StringBuilder();
                String str2 = newFriendInfo.remark;
                AbstractC3056.m6668(-3540665211967262387L);
                str2.getClass();
                if (str2.length() > 0) {
                    sb2.append(AbstractC3056.m6668(-3540795568519663283L));
                    AbstractC6133.m11531(sb2, newFriendInfo.nickname, -3540795547044826803L);
                    sb2.append(newFriendInfo.uin);
                } else {
                    sb2.append(AbstractC3056.m6668(-3540795516980055731L));
                    sb2.append(newFriendInfo.uin);
                }
                c86682.m14339(R.id.tv_friend_info, sb2.toString());
                ((CheckBox) c86682.m14340(R.id.cb_friend_select)).setChecked(AbstractC4394.m8917(c8895.f25066.get(newFriendInfo.uin), Boolean.TRUE));
                String str3 = AbstractC3056.m6668(-3540409077297598131L) + newFriendInfo.uin + AbstractC3056.m6668(-3540409481024523955L);
                ImageView imageView2 = (ImageView) c86682.m14340(R.id.iv_friend_avatar);
                ComponentCallbacks2C3057.m6720(imageView2.getContext()).m6751(str3).m6744(imageView2);
                return;
        }
    }

    @Override // p217.InterfaceC7961
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final AbstractC2484 mo11522(Context context, ViewGroup viewGroup) {
        switch (this.f25069) {
            case 0:
                AbstractC3056.m6668(-3540495801277238963L);
                AbstractC3056.m6668(-3540420970062040755L);
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.item_friend_group_header, viewGroup, false);
                viewInflate.getClass();
                return new C8668(viewInflate);
            default:
                AbstractC3056.m6668(-3540495801277238963L);
                AbstractC3056.m6668(-3540420970062040755L);
                C8668 c8668 = new C8668(R.layout.item_friend_checkbox, viewGroup);
                c8668.itemView.setOnClickListener(new ViewOnClickListenerC5561(c8668, 17, this.f25068));
                return c8668;
        }
    }

    @Override // p217.InterfaceC7961
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final /* bridge */ void mo11523(AbstractC2484 abstractC2484, int i, Object obj, List list) {
        switch (this.f25069) {
            case 0:
                super.mo11523((C8668) abstractC2484, i, (AbstractC8892) obj, list);
                break;
            default:
                super.mo11523((C8668) abstractC2484, i, (AbstractC8892) obj, list);
                break;
        }
    }
}
