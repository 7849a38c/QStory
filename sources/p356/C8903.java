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
import lin.xposed.hook.javaplugin.bean.GroupInfo;
import lin.xposed.hook.view.main.itemview.ViewOnClickListenerC5561;
import p217.InterfaceC7961;
import p253.AbstractC8186;
import p315.C8668;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪子兰世.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8903 implements InterfaceC7961 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C8904 f25084;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f25085;

    public /* synthetic */ C8903(C8904 c8904, int i) {
        this.f25085 = i;
        this.f25084 = c8904;
    }

    @Override // p217.InterfaceC7961
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo11521(AbstractC2484 abstractC2484, int i, Object obj) {
        int i2;
        int i3 = this.f25085;
        C8904 c8904 = this.f25084;
        switch (i3) {
            case 0:
                C8668 c8668 = (C8668) abstractC2484;
                AbstractC8900 abstractC8900 = (AbstractC8900) obj;
                AbstractC3056.m6668(-3540420957177138867L);
                c8668.getClass();
                C8899 c8899 = abstractC8900 instanceof C8899 ? (C8899) abstractC8900 : null;
                if (c8899 == null) {
                    return;
                }
                int i4 = c8899.f25079;
                c8668.m14339(R.id.tv_group_name, c8899.f25078);
                StringBuilder sb = new StringBuilder();
                sb.append(c8899.f25077);
                sb.append((char) 20010);
                c8668.m14339(R.id.tv_group_count, sb.toString());
                ((ImageView) c8668.m14340(R.id.iv_group_arrow)).setRotation(c8899.f25076 ? 90.0f : 0.0f);
                List list = c8904.f25090;
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (true) {
                    int i5 = 2;
                    if (!it.hasNext()) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : arrayList) {
                            if (!((C8898) obj2).f25074) {
                                arrayList2.add(obj2);
                            }
                        }
                        if (arrayList2.isEmpty()) {
                            i2 = 0;
                        } else {
                            Iterator it2 = arrayList2.iterator();
                            i2 = 0;
                            while (it2.hasNext()) {
                                if (AbstractC4394.m8917(c8904.f25089.get(((C8898) it2.next()).f25075.GroupUin), Boolean.TRUE) && (i2 = i2 + 1) < 0) {
                                    AbstractC8186.m13662();
                                    throw null;
                                }
                            }
                        }
                        ImageView imageView = (ImageView) c8668.m14340(R.id.iv_group_checkbox);
                        boolean zIsEmpty = arrayList2.isEmpty();
                        int i6 = R.drawable.cb_group_unchecked;
                        if (zIsEmpty) {
                            imageView.setImageResource(R.drawable.cb_group_unchecked);
                            imageView.setVisibility(4);
                        } else {
                            imageView.setVisibility(0);
                            if (i2 != 0) {
                                i6 = i2 == arrayList2.size() ? R.drawable.cb_group_checked : R.drawable.cb_indeterminate;
                            }
                            imageView.setImageResource(i6);
                        }
                        c8668.itemView.setOnClickListener(new ViewOnClickListenerC8897(c8899, c8904, i4, i5));
                        imageView.setOnClickListener(new ViewOnClickListenerC8897(arrayList2, i2, c8904));
                        return;
                    }
                    Object next = it.next();
                    C8898 c8898 = (C8898) next;
                    if (c8898.f25074) {
                        i5 = 0;
                    } else if (c8898.f25075.IsOwnerOrAdmin) {
                        i5 = 1;
                    }
                    if (i5 == i4) {
                        arrayList.add(next);
                    }
                }
                break;
            default:
                C8668 c86682 = (C8668) abstractC2484;
                AbstractC8900 abstractC89002 = (AbstractC8900) obj;
                AbstractC3056.m6668(-3540420957177138867L);
                c86682.getClass();
                C8898 c88982 = abstractC89002 instanceof C8898 ? (C8898) abstractC89002 : null;
                if (c88982 == null) {
                    return;
                }
                GroupInfo groupInfo = c88982.f25075;
                c86682.m14339(R.id.tv_troop_name, groupInfo.GroupName);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(AbstractC3056.m6668(-3540798630831345331L));
                sb2.append(groupInfo.GroupUin);
                boolean z = c88982.f25074;
                if (z) {
                    sb2.append(AbstractC3056.m6668(-3540798626536378035L));
                } else if (groupInfo.IsOwnerOrAdmin) {
                    sb2.append(AbstractC3056.m6668(-3540798566406835891L));
                }
                c86682.m14339(R.id.tv_troop_info, sb2.toString());
                CheckBox checkBox = (CheckBox) c86682.m14340(R.id.cb_troop_select);
                if (z) {
                    checkBox.setChecked(false);
                    checkBox.setEnabled(false);
                    checkBox.setAlpha(0.4f);
                } else {
                    checkBox.setChecked(AbstractC4394.m8917(c8904.f25089.get(groupInfo.GroupUin), Boolean.TRUE));
                    checkBox.setEnabled(true);
                    checkBox.setAlpha(1.0f);
                }
                String str = AbstractC3056.m6668(-3540798789745135283L) + groupInfo.GroupUin + '/' + groupInfo.GroupUin + AbstractC3056.m6668(-3540798708140756659L);
                ImageView imageView2 = (ImageView) c86682.m14340(R.id.iv_troop_avatar);
                ComponentCallbacks2C3057.m6720(imageView2.getContext()).m6751(str).m6744(imageView2);
                return;
        }
    }

    @Override // p217.InterfaceC7961
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final AbstractC2484 mo11522(Context context, ViewGroup viewGroup) {
        switch (this.f25085) {
            case 0:
                AbstractC3056.m6668(-3540495801277238963L);
                AbstractC3056.m6668(-3540420970062040755L);
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.item_troop_group_header, viewGroup, false);
                viewInflate.getClass();
                return new C8668(viewInflate);
            default:
                AbstractC3056.m6668(-3540495801277238963L);
                AbstractC3056.m6668(-3540420970062040755L);
                C8668 c8668 = new C8668(R.layout.item_troop_checkbox, viewGroup);
                c8668.itemView.setOnClickListener(new ViewOnClickListenerC5561(c8668, 19, this.f25084));
                return c8668;
        }
    }

    @Override // p217.InterfaceC7961
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final /* bridge */ void mo11523(AbstractC2484 abstractC2484, int i, Object obj, List list) {
        switch (this.f25085) {
            case 0:
                super.mo11523((C8668) abstractC2484, i, (AbstractC8900) obj, list);
                break;
            default:
                super.mo11523((C8668) abstractC2484, i, (AbstractC8900) obj, list);
                break;
        }
    }
}
