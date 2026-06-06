package p234;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.bumptech.glide.load.engine.InterfaceC2988;
import com.bumptech.glide.load.resource.bitmap.C3025;
import java.security.MessageDigest;
import p222.AbstractC7984;
import p286.InterfaceC8395;

/* JADX INFO: renamed from: 飘花落叶言楪世苏哲兰子.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8075 implements InterfaceC8395 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC8395 f22272;

    public C8075(InterfaceC8395 interfaceC8395) {
        AbstractC7984.m13429(interfaceC8395, "Argument must not be null");
        this.f22272 = interfaceC8395;
    }

    @Override // p286.InterfaceC8389
    public final boolean equals(Object obj) {
        if (obj instanceof C8075) {
            return this.f22272.equals(((C8075) obj).f22272);
        }
        return false;
    }

    @Override // p286.InterfaceC8389
    public final int hashCode() {
        return this.f22272.hashCode();
    }

    @Override // p286.InterfaceC8395
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final InterfaceC2988 mo6475(Context context, InterfaceC2988 interfaceC2988, int i, int i2) {
        C8077 c8077 = (C8077) interfaceC2988.get();
        C3025 c3025 = new C3025(((C8079) c8077.f22284.f20286).f22305, ComponentCallbacks2C3057.m6722(context).f9765);
        InterfaceC8395 interfaceC8395 = this.f22272;
        InterfaceC2988 interfaceC2988Mo6475 = interfaceC8395.mo6475(context, c3025, i, i2);
        if (c3025 != interfaceC2988Mo6475) {
            c3025.recycle();
        }
        ((C8079) c8077.f22284.f20286).m13522(interfaceC8395, (Bitmap) interfaceC2988Mo6475.get());
        return interfaceC2988;
    }

    @Override // p286.InterfaceC8389
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo6410(MessageDigest messageDigest) {
        this.f22272.mo6410(messageDigest);
    }
}
