package p271;

import com.google.gson.AbstractC3250;
import com.google.gson.C3252;
import com.google.gson.InterfaceC3246;
import com.google.gson.InterfaceC3248;
import java.util.Calendar;
import java.util.GregorianCalendar;
import org.slf4j.Marker;
import p260.C8242;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8316 implements InterfaceC3248 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f22948;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22949;

    public /* synthetic */ C8316(Object obj, int i) {
        this.f22949 = i;
        this.f22948 = obj;
    }

    public String toString() {
        switch (this.f22949) {
            case 2:
                return "Factory[type=" + Calendar.class.getName() + Marker.ANY_NON_NULL_MARKER + GregorianCalendar.class.getName() + ",adapter=" + ((C8280) this.f22948) + "]";
            default:
                return super.toString();
        }
    }

    @Override // com.google.gson.InterfaceC3248
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final AbstractC3250 mo7334(C3252 c3252, C8242 c8242) {
        int i = this.f22949;
        Object obj = this.f22948;
        switch (i) {
            case 0:
                if (c8242.f22814 == Number.class) {
                    return (C8314) obj;
                }
                return null;
            case 1:
                if (c8242.f22814 == Object.class) {
                    return new C8305(c3252, (InterfaceC3246) obj);
                }
                return null;
            default:
                Class cls = c8242.f22814;
                if (cls == Calendar.class || cls == GregorianCalendar.class) {
                    return (C8280) obj;
                }
                return null;
        }
    }
}
