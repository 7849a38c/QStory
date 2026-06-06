package p270;

import com.google.gson.AbstractC3250;
import java.sql.Timestamp;
import java.util.Date;
import p259.C8240;
import p259.C8241;

/* JADX INFO: renamed from: 飘花落叶言楪哲子兰苏世.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8269 extends AbstractC3250 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C8270 f22895 = new C8270();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final AbstractC3250 f22896;

    public C8269(AbstractC3250 abstractC3250) {
        this.f22896 = abstractC3250;
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo7335(C8240 c8240, Object obj) {
        this.f22896.mo7335(c8240, (Timestamp) obj);
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Object mo7336(C8241 c8241) {
        Date date = (Date) this.f22896.mo7336(c8241);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }
}
