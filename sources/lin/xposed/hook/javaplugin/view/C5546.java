package lin.xposed.hook.javaplugin.view;

import android.view.View;
import androidx.compose.foundation.text.selection.C0916;
import com.bumptech.glide.AbstractC3056;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.InterfaceC3749;
import java.io.File;
import java.util.List;
import p010.AbstractC6151;
import p035.C6337;
import p193.C7823;
import p251.C8173;
import p257.C8194;
import p257.C8204;
import p324.C8741;
import p342.RunnableC8816;
import p352.C8869;
import top.suzhelan.qstory.entity.Notice;

/* JADX INFO: renamed from: lin.xposed.hook.javaplugin.view.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5546 implements InterfaceC3749 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ Object f15307;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ Object f15308;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f15309;

    public /* synthetic */ C5546(Object obj, int i, Object obj2) {
        this.f15309 = i;
        this.f15308 = obj;
        this.f15307 = obj2;
    }

    @Override // com.kongzue.dialogx.interfaces.InterfaceC3749
    public final boolean onClick(AbstractC3737 abstractC3737, View view) {
        int i = this.f15309;
        int i2 = 12;
        Object obj = this.f15307;
        Object obj2 = this.f15308;
        switch (i) {
            case 0:
                break;
            case 1:
                ((C6337) obj2).f17464.m14638(Integer.valueOf(((Notice) obj).getVersion()), AbstractC3056.m6668(-3540417400944217779L));
                break;
            case 2:
                C0916 c0916 = (C0916) obj;
                File file = new File(((C8741) obj2).f24647);
                if (file.exists() && file.delete()) {
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540561853579284147L));
                    c0916.invoke();
                }
                break;
            case 3:
                C8869 c8869 = (C8869) obj2;
                List list = (List) obj;
                ((C8204) abstractC3737).m13712();
                C8204 c8204 = c8869.f25007;
                if (c8204 != null) {
                    c8204.m13712();
                }
                C8194 c8194M13690 = C8194.m13690(AbstractC3056.m6668(-3540767346289561267L) + list.size() + AbstractC3056.m6668(-3540767299044921011L), 0.0f);
                c8194M13690.f22575 = new C8173(i2);
                c8194M13690.m13693();
                new Thread(new RunnableC8816(list, 4, c8869)).start();
                break;
            default:
                C7823 c7823 = (C7823) obj2;
                List list2 = (List) obj;
                ((C8204) abstractC3737).m13712();
                C8204 c82042 = (C8204) c7823.f21367;
                if (c82042 != null) {
                    c82042.m13712();
                }
                C8194 c8194M136902 = C8194.m13690(AbstractC3056.m6668(-3540767835915833011L) + list2.size() + AbstractC3056.m6668(-3540767299044921011L), 0.0f);
                c8194M136902.f22575 = new C8173(i2);
                c8194M136902.m13693();
                new Thread(new RunnableC8816(list2, 6, c7823)).start();
                break;
        }
        return false;
    }
}
