package p228;

import android.net.Uri;
import com.bumptech.glide.load.data.C2964;
import com.bumptech.glide.load.data.C2965;
import com.bumptech.glide.load.data.InterfaceC2961;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p221.C7971;
import p286.C8393;

/* JADX INFO: renamed from: 飘花落叶言楪世子哲兰苏.飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8010 implements InterfaceC8028 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final Set f22137 = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C8011 f22138;

    public C8010(C8011 c8011) {
        this.f22138 = c8011;
    }

    @Override // p228.InterfaceC8028
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final boolean mo13461(Object obj) {
        return f22137.contains(((Uri) obj).getScheme());
    }

    @Override // p228.InterfaceC8028
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final C8031 mo13462(Object obj, int i, int i2, C8393 c8393) {
        InterfaceC2961 c2964;
        Uri uri = (Uri) obj;
        C7971 c7971 = new C7971(uri);
        C8011 c8011 = this.f22138;
        switch (c8011.f22141) {
            case 0:
                c2964 = new C2964(c8011.f22139, uri, c8011.f22140, 0);
                break;
            case 1:
                c2964 = new C2964(c8011.f22139, uri, c8011.f22140, 1);
                break;
            default:
                c2964 = new C2965(c8011.f22139, uri, c8011.f22140);
                break;
        }
        return new C8031(c7971, c2964);
    }
}
