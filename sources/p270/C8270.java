package p270;

import com.google.gson.AbstractC3250;
import com.google.gson.C3252;
import com.google.gson.InterfaceC3248;
import java.sql.Timestamp;
import java.util.Date;
import p260.C8242;

/* JADX INFO: renamed from: 飘花落叶言楪哲子兰苏世.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C8270 implements InterfaceC3248 {
    @Override // com.google.gson.InterfaceC3248
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final AbstractC3250 mo7334(C3252 c3252, C8242 c8242) {
        if (c8242.f22814 != Timestamp.class) {
            return null;
        }
        c3252.getClass();
        return new C8269(c3252.m7353(new C8242(Date.class)));
    }
}
