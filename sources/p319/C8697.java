package p319;

import android.view.View;
import androidx.activity.compose.C0004;
import androidx.compose.ui.platform.RunnableC1898;
import com.bumptech.glide.AbstractC3056;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.InterfaceC3749;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.collections.AbstractC4343;
import p052.InterfaceC6539;
import p087.C7064;
import p257.C8194;
import p257.C8204;
import p257.C8208;
import p257.C8224;
import p261.AbstractC8244;
import p321.C8718;
import p327.C8770;
import p327.RunnableC8771;
import p352.C8877;
import p352.InterfaceC8876;
import top.suzhelan.qstory.hook.item.chat.C5863;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲子楪.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8697 implements InterfaceC3749 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ Object f24527;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f24528;

    public /* synthetic */ C8697(Object obj, int i) {
        this.f24528 = i;
        this.f24527 = obj;
    }

    @Override // com.kongzue.dialogx.interfaces.InterfaceC3749
    public final boolean onClick(AbstractC3737 abstractC3737, View view) throws NoSuchMethodException {
        int i = this.f24528;
        int i2 = 1;
        Object obj = this.f24527;
        switch (i) {
            case 0:
                C7064 c7064 = new C7064((C8204) abstractC3737, 3, (LinkedHashSet) obj);
                AbstractC3056.m6668(-3540561832104447667L);
                String strM6668 = AbstractC3056.m6668(-3540561771974905523L);
                String strM66682 = AbstractC3056.m6668(-3540561741910134451L);
                String strM66683 = AbstractC3056.m6668(-3540561729025232563L);
                String strM66684 = AbstractC3056.m6668(-3540436273030516403L);
                C8224 c8224 = new C8224();
                c8224.f11580 = AbstractC8244.f22818;
                c8224.f22614 = strM6668;
                c8224.f22626 = strM66682;
                c8224.f22625 = strM66683;
                c8224.f22629 = strM66684;
                c8224.f22623 = new C5863(c7064, i2);
                c8224.m13713();
                break;
            case 1:
                int i3 = C8718.f24583;
                C8194.m13689(AbstractC3056.m6668(-3540413625667964595L));
                new Thread(new RunnableC1898((C8718) obj, 17)).start();
                break;
            case 2:
                String str = C8770.f24708;
                new Thread(new RunnableC8771((C8770) obj, i2)).start();
                break;
            case 3:
                C8877 c8877 = (C8877) obj;
                InterfaceC8876 interfaceC8876 = c8877.f25029;
                LinkedHashMap linkedHashMap = (LinkedHashMap) c8877.f25028.f24836;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (((Boolean) entry.getValue()).booleanValue()) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                interfaceC8876.mo4474(AbstractC4343.m8804(linkedHashMap2.keySet()));
                break;
            case 4:
                ((C0004) obj).invoke();
                C8208.m13719("已复制到剪切板");
                break;
            default:
                ((InterfaceC6539) obj).invoke();
                C8208.m13719("已复制到剪切板");
                break;
        }
        return false;
    }
}
