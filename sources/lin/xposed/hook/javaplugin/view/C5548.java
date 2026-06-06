package lin.xposed.hook.javaplugin.view;

import android.view.View;
import com.bumptech.glide.AbstractC3056;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.InterfaceC3749;
import lin.xposed.hook.util.qq.QQEnvTool;
import p075.C6954;
import p175.AbstractC7734;
import p230.C8044;
import p230.C8048;
import p257.C8194;
import p257.C8204;
import p348.InterfaceC8857;

/* JADX INFO: renamed from: lin.xposed.hook.javaplugin.view.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5548 implements InterfaceC3749 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f15312;

    public /* synthetic */ C5548(int i) {
        this.f15312 = i;
    }

    @Override // com.kongzue.dialogx.interfaces.InterfaceC3749
    public final boolean onClick(AbstractC3737 abstractC3737, View view) {
        switch (this.f15312) {
            case 0:
                break;
            case 1:
                new C6954(26).m12238();
                break;
            case 2:
                AbstractC7734.m13025(AbstractC7734.m13018());
                break;
            case 3:
                break;
            case 4:
                C8204 c8204 = (C8204) abstractC3737;
                C8044 c8044 = new C8044(15);
                c8204.getClass();
                C8194.m13689(AbstractC3056.m6668(-3540766882433093299L));
                InterfaceC8857 interfaceC8857 = (InterfaceC8857) c8044.f22219;
                String currentUin = QQEnvTool.getCurrentUin();
                AbstractC3056.m6668(-3540420712364002995L);
                currentUin.getClass();
                interfaceC8857.m14497(currentUin).mo11105(new C8048(c8204, c8044));
                break;
            case 5:
                break;
            case 6:
                break;
            default:
                break;
        }
        return false;
    }
}
