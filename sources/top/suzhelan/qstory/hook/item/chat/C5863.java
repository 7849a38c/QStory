package top.suzhelan.qstory.hook.item.chat;

import android.view.View;
import com.bumptech.glide.AbstractC3056;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.InterfaceC3743;
import java.io.File;
import kotlin.text.AbstractC5143;
import p010.AbstractC6151;
import p087.C7064;
import p257.C8208;
import p324.C8735;
import p391.C9111;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.chat.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5863 implements InterfaceC3743 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ Object f16018;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f16019;

    public /* synthetic */ C5863(Object obj, int i) {
        this.f16019 = i;
        this.f16018 = obj;
    }

    @Override // com.kongzue.dialogx.interfaces.InterfaceC3743
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final boolean mo8075(AbstractC3737 abstractC3737, View view, String str) {
        int i = this.f16019;
        Object obj = this.f16018;
        switch (i) {
            case 0:
                int i2 = C5854.f16010;
                str.getClass();
                String string = AbstractC5143.m10150(str).toString();
                int length = string.length();
                C9111 c9111 = ((C5854) obj).f16011;
                if (length != 0) {
                    c9111.m14638(string, AbstractC3056.m6668(-3540586485216726707L));
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540586639835549363L).concat(string));
                } else {
                    c9111.m14638(AbstractC3056.m6668(-3540586425087184563L), AbstractC3056.m6668(-3540586485216726707L));
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540586717144960691L));
                }
                break;
            default:
                C7064 c7064 = (C7064) obj;
                str.getClass();
                if (str.length() != 0) {
                    C8735.f24637.getClass();
                    File file = new File(C8735.m14403(), str);
                    if (file.exists()) {
                        C8208.m13719(AbstractC3056.m6668(-3540561677485625011L)).m13723();
                    } else if (file.mkdirs()) {
                        C8208.m13719(AbstractC3056.m6668(-3540561647420853939L).concat(str)).m13722();
                        c7064.invoke(str);
                    }
                } else {
                    C8208.m13719(AbstractC3056.m6668(-3540561716140330675L)).m13723();
                }
                break;
        }
        return false;
    }
}
