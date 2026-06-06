package p286;

import android.content.Context;
import com.bumptech.glide.load.engine.InterfaceC2988;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪子兰哲苏世.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8388 implements InterfaceC8395 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final List f23268;

    public C8388(InterfaceC8395... interfaceC8395Arr) {
        if (interfaceC8395Arr.length != 0) {
            this.f23268 = Arrays.asList(interfaceC8395Arr);
        } else {
            C5880.m11230("MultiTransformation must contain at least one Transformation");
            throw null;
        }
    }

    @Override // p286.InterfaceC8389
    public final boolean equals(Object obj) {
        if (obj instanceof C8388) {
            return this.f23268.equals(((C8388) obj).f23268);
        }
        return false;
    }

    @Override // p286.InterfaceC8389
    public final int hashCode() {
        return this.f23268.hashCode();
    }

    @Override // p286.InterfaceC8395
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final InterfaceC2988 mo6475(Context context, InterfaceC2988 interfaceC2988, int i, int i2) {
        Iterator it = this.f23268.iterator();
        InterfaceC2988 interfaceC29882 = interfaceC2988;
        while (it.hasNext()) {
            InterfaceC2988 interfaceC2988Mo6475 = ((InterfaceC8395) it.next()).mo6475(context, interfaceC29882, i, i2);
            if (interfaceC29882 != null && !interfaceC29882.equals(interfaceC2988) && !interfaceC29882.equals(interfaceC2988Mo6475)) {
                interfaceC29882.recycle();
            }
            interfaceC29882 = interfaceC2988Mo6475;
        }
        return interfaceC29882;
    }

    @Override // p286.InterfaceC8389
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo6410(MessageDigest messageDigest) {
        Iterator it = this.f23268.iterator();
        while (it.hasNext()) {
            ((InterfaceC8395) it.next()).mo6410(messageDigest);
        }
    }
}
