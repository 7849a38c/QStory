package p228;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import com.bumptech.glide.load.engine.InterfaceC2988;
import com.bumptech.glide.load.resource.bitmap.C3025;
import java.io.InputStream;
import p233.InterfaceC8072;
import p286.C8393;

/* JADX INFO: renamed from: 飘花落叶言楪世子哲兰苏.飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8023 implements InterfaceC8029, InterfaceC8072 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Resources f22169;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22170;

    public /* synthetic */ C8023(Resources resources, int i) {
        this.f22170 = i;
        this.f22169 = resources;
    }

    @Override // p233.InterfaceC8072
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public InterfaceC2988 mo339(InterfaceC2988 interfaceC2988, C8393 c8393) {
        if (interfaceC2988 == null) {
            return null;
        }
        return new C3025(this.f22169, interfaceC2988);
    }

    @Override // p228.InterfaceC8029
    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲 */
    public InterfaceC8028 mo316(C8022 c8022) {
        int i = this.f22170;
        Resources resources = this.f22169;
        switch (i) {
            case 0:
                return new C8018(resources, c8022.m13471(Uri.class, AssetFileDescriptor.class));
            case 1:
                return new C8018(resources, c8022.m13471(Uri.class, InputStream.class));
            default:
                return new C8018(resources, C8012.f22142);
        }
    }
}
