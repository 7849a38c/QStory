package p228;

import java.io.File;
import p221.C7971;
import p286.C8393;

/* JADX INFO: renamed from: 飘花落叶言楪世子哲兰苏.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8017 implements InterfaceC8028 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Object f22153;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f22154;

    public /* synthetic */ C8017(Object obj, int i) {
        this.f22154 = i;
        this.f22153 = obj;
    }

    @Override // p228.InterfaceC8028
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final boolean mo13461(Object obj) {
        switch (this.f22154) {
            case 0:
                return true;
            case 1:
                return obj.toString().startsWith("data:image");
            default:
                return true;
        }
    }

    @Override // p228.InterfaceC8028
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final C8031 mo13462(Object obj, int i, int i2, C8393 c8393) {
        int i3 = this.f22154;
        Object obj2 = this.f22153;
        switch (i3) {
            case 0:
                byte[] bArr = (byte[]) obj;
                return new C8031(new C7971(bArr), new C8027(bArr, 1, (C8013) obj2));
            case 1:
                return new C8031(new C7971(obj), new C8027(obj.toString(), (C8013) obj2));
            default:
                File file = (File) obj;
                return new C8031(new C7971(file), new C8033(file, (C8013) obj2, 0));
        }
    }
}
