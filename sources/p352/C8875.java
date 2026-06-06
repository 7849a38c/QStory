package p352;

import android.view.View;
import com.bumptech.glide.AbstractC3056;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.InterfaceC3749;
import lin.xposed.hook.util.qq.QQEnvTool;
import p031.C6305;
import p230.C8044;
import p257.C8194;
import p257.C8204;
import p348.InterfaceC8857;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪世子兰.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8875 implements InterfaceC3749 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C8044 f25025;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f25026;

    public /* synthetic */ C8875(C8044 c8044, int i) {
        this.f25026 = i;
        this.f25025 = c8044;
    }

    @Override // com.kongzue.dialogx.interfaces.InterfaceC3749
    public final boolean onClick(AbstractC3737 abstractC3737, View view) {
        int i = this.f25026;
        int i2 = 1;
        C8044 c8044 = this.f25025;
        C8204 c8204 = (C8204) abstractC3737;
        switch (i) {
            case 0:
                C8204 c82042 = new C8204();
                c82042.f22614 = AbstractC3056.m6668(-3540766809418649267L);
                c82042.mo13703();
                c82042.f22626 = AbstractC3056.m6668(-3540766787943812787L);
                c82042.mo13703();
                c82042.mo13701(AbstractC3056.m6668(-3540766813713616563L), new C8875(c8044, i2));
                c82042.m13713();
                return false;
            default:
                C8194.m13689(AbstractC3056.m6668(-3540767019872046771L));
                InterfaceC8857 interfaceC8857 = (InterfaceC8857) c8044.f22219;
                String currentUin = QQEnvTool.getCurrentUin();
                AbstractC3056.m6668(-3540420712364002995L);
                currentUin.getClass();
                interfaceC8857.m14496(currentUin).mo11105(new C6305(c8204, c8044));
                return true;
        }
    }
}
