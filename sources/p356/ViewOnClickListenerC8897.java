package p356;

import android.view.View;
import androidx.compose.foundation.lazy.C0755;
import java.util.ArrayList;
import java.util.Iterator;
import p217.AbstractC7960;
import top.suzhelan.qstory.hook.plugin.entity.NewFriendInfo;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪子兰世.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC8897 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ Object f25070;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ int f25071;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ AbstractC7960 f25072;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f25073;

    public /* synthetic */ ViewOnClickListenerC8897(int i, ArrayList arrayList, C8895 c8895) {
        this.f25073 = 1;
        this.f25071 = i;
        this.f25070 = arrayList;
        this.f25072 = c8895;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        int i = this.f25073;
        AbstractC7960 abstractC7960 = this.f25072;
        int i2 = this.f25071;
        Object obj = this.f25070;
        switch (i) {
            case 0:
                C8893 c8893 = (C8893) obj;
                C8895 c8895 = (C8895) abstractC7960;
                c8893.f25057 = !c8893.f25057;
                c8895.f25062.put(Integer.valueOf(i2), Boolean.valueOf(c8893.f25057));
                c8895.m14525();
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                C8895 c88952 = (C8895) abstractC7960;
                z = i2 < arrayList.size();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c88952.f25066.put(((NewFriendInfo) it.next()).uin, Boolean.valueOf(z));
                }
                c88952.m4781();
                C0755 c0755 = c88952.f25065;
                if (c0755 != null) {
                    c0755.invoke();
                }
                break;
            case 2:
                C8899 c8899 = (C8899) obj;
                C8904 c8904 = (C8904) abstractC7960;
                c8899.f25076 = !c8899.f25076;
                c8904.f25087.put(Integer.valueOf(i2), Boolean.valueOf(c8899.f25076));
                c8904.m14526();
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                C8904 c89042 = (C8904) abstractC7960;
                if (!arrayList2.isEmpty()) {
                    z = i2 < arrayList2.size();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        c89042.f25089.put(((C8898) it2.next()).f25075.GroupUin, Boolean.valueOf(z));
                    }
                    c89042.m4781();
                    C0755 c07552 = c89042.f25088;
                    if (c07552 != null) {
                        c07552.invoke();
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ViewOnClickListenerC8897(Object obj, AbstractC7960 abstractC7960, int i, int i2) {
        this.f25073 = i2;
        this.f25070 = obj;
        this.f25072 = abstractC7960;
        this.f25071 = i;
    }

    public /* synthetic */ ViewOnClickListenerC8897(ArrayList arrayList, int i, C8904 c8904) {
        this.f25073 = 3;
        this.f25070 = arrayList;
        this.f25071 = i;
        this.f25072 = c8904;
    }
}
