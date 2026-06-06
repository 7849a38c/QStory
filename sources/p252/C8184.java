package p252;

import androidx.profileinstaller.AbstractC2442;
import com.bumptech.glide.AbstractC3056;
import com.kongzue.dialogx.dialogs.WaitDialog$TYPE;
import io.ktor.server.engine.C4098;
import java.io.File;
import kotlin.C5175;
import p052.InterfaceC6554;
import p088.C7148;
import p257.AbstractC8207;
import p257.C8194;
import p325.C8755;
import p325.C8763;

/* JADX INFO: renamed from: 飘花落叶言楪兰苏世哲子.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8184 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ String f22561;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22562;

    public /* synthetic */ C8184(String str, int i) {
        this.f22562 = i;
        this.f22561 = str;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        int i = this.f22562;
        C5175 c5175 = C5175.f14739;
        String str = this.f22561;
        switch (i) {
            case 0:
                C4098 c4098 = (C4098) obj;
                c4098.getClass();
                c4098.f12442 = str;
                break;
            case 1:
                C8763 c8763 = (C8763) obj;
                AbstractC3056.m6668(-3540533734428397235L);
                c8763.getClass();
                AbstractC3056.m6668(-3540547847690931891L);
                C8755 c8755 = new C8755();
                AbstractC3056.m6668(-3540602977891143347L);
                c8755.m14432(AbstractC3056.m6668(-3540424268596924083L), AbstractC3056.m6668(-3540433554316218035L));
                c8755.m14432(str, AbstractC3056.m6668(-3540424268596924083L));
                c8763.m14434(new C7148(c8755.f24676));
                break;
            case 2:
                C8755 c87552 = (C8755) obj;
                c87552.m14432(AbstractC3056.m6668(-3540539987900780211L), AbstractC2442.m4573(-3540602977891143347L, c87552, -3540433554316218035L));
                c87552.m14432(str, AbstractC3056.m6668(-3540601551962001075L));
                break;
            default:
                ((Boolean) obj).getClass();
                C8194.m13692();
                AbstractC8207.m13717("安装成功!可在本地脚本查看", WaitDialog$TYPE.SUCCESS);
                new File(str).delete();
                break;
        }
        return c5175;
    }
}
