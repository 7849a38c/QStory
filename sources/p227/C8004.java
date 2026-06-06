package p227;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.bumptech.glide.AbstractC3064;
import p221.C7971;
import p228.C8031;
import p228.InterfaceC8028;
import p286.C8393;

/* JADX INFO: renamed from: 飘花落叶言楪世子兰苏哲.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8004 implements InterfaceC8028 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Class f22116;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC8028 f22117;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC8028 f22118;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Context f22119;

    public C8004(Context context, InterfaceC8028 interfaceC8028, InterfaceC8028 interfaceC80282, Class cls) {
        this.f22119 = context.getApplicationContext();
        this.f22118 = interfaceC8028;
        this.f22117 = interfaceC80282;
        this.f22116 = cls;
    }

    @Override // p228.InterfaceC8028
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final boolean mo13461(Object obj) {
        return Build.VERSION.SDK_INT >= 29 && AbstractC3064.m6779((Uri) obj);
    }

    @Override // p228.InterfaceC8028
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final C8031 mo13462(Object obj, int i, int i2, C8393 c8393) {
        Uri uri = (Uri) obj;
        return new C8031(new C7971(uri), new C8005(this.f22119, this.f22118, this.f22117, uri, i, i2, c8393, this.f22116));
    }
}
