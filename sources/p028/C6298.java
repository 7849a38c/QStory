package p028;

import androidx.compose.foundation.draganddrop.AbstractC0455;
import com.alibaba.fastjson2.InterfaceC2915;
import com.alibaba.fastjson2.JSONObject;
import com.bumptech.glide.AbstractC3056;
import java.io.File;
import p035.AbstractC6336;
import p036.AbstractC6351;

/* JADX INFO: renamed from: 飘花落叶言世哲子兰苏楪.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6298 extends C6297 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f17382;

    public C6298(String str, String str2) {
        super(str);
        this.f17382 = str2;
        try {
            this.f17380 = InterfaceC2915.m6316(new String(AbstractC6351.m11909(str2, AbstractC0455.m1144(new File(mo11805())))));
        } catch (Exception unused) {
            this.f17380 = new JSONObject();
        }
    }

    @Override // p028.C6297
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo11802() {
        AbstractC0455.m1146(mo11805(), AbstractC6351.m11907(this.f17382, this.f17380.toString().getBytes()));
    }

    @Override // p028.C6297
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final String mo11805() {
        return AbstractC6336.f17458.getDataDir() + AbstractC3056.m6668(-3540499383279963827L) + this.f17381;
    }

    @Override // p028.C6297
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11804() {
    }
}
