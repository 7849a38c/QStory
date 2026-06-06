package p271;

import com.google.gson.AbstractC3250;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.InterfaceC3237;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import p259.C8240;
import p259.C8241;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8302 extends AbstractC3250 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Object f22915;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Object f22916;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f22917 = 1;

    public C8302(C8315 c8315, InterfaceC3237 interfaceC3237) {
        this.f22916 = c8315;
        this.f22915 = interfaceC3237;
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo7335(C8240 c8240, Object obj) throws IOException {
        switch (this.f22917) {
            case 0:
                Collection collection = (Collection) obj;
                if (collection != null) {
                    c8240.m13754();
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        ((C8315) this.f22916).mo7335(c8240, it.next());
                    }
                    c8240.m13762();
                } else {
                    c8240.m13760();
                }
                break;
            default:
                ((C8275) this.f22915).f22902.mo7335(c8240, obj);
                break;
        }
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Object mo7336(C8241 c8241) throws IOException {
        int i = this.f22917;
        Object obj = this.f22915;
        Object obj2 = this.f22916;
        switch (i) {
            case 0:
                if (c8241.m13768() == JsonToken.NULL) {
                    c8241.m13773();
                    return null;
                }
                Collection collection = (Collection) ((InterfaceC3237) obj).mo4472();
                c8241.m13777();
                while (c8241.m13782()) {
                    collection.add(((C8315) obj2).f22945.mo7336(c8241));
                }
                c8241.m13784();
                return collection;
            default:
                Class cls = (Class) obj2;
                Object objMo7336 = ((C8275) obj).f22902.mo7336(c8241);
                if (objMo7336 == null || cls.isInstance(objMo7336)) {
                    return objMo7336;
                }
                throw new JsonSyntaxException("Expected a " + cls.getName() + " but was " + objMo7336.getClass().getName() + "; at path " + c8241.m13787(true));
        }
    }

    public C8302(C8275 c8275, Class cls) {
        this.f22915 = c8275;
        this.f22916 = cls;
    }
}
