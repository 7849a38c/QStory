package p227;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.AbstractC3064;
import com.bumptech.glide.load.resource.bitmap.C3021;
import p221.C7971;
import p228.C8027;
import p228.C8031;
import p228.C8033;
import p228.InterfaceC8028;
import p231.C8051;
import p286.C8393;

/* JADX INFO: renamed from: 飘花落叶言楪世子兰苏哲.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8007 implements InterfaceC8028 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Context f22131;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f22132;

    public C8007(Context context, int i) {
        this.f22132 = i;
        switch (i) {
            case 1:
                this.f22131 = context.getApplicationContext();
                break;
            case 2:
                this.f22131 = context;
                break;
            default:
                this.f22131 = context.getApplicationContext();
                break;
        }
    }

    @Override // p228.InterfaceC8028
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final boolean mo13461(Object obj) {
        switch (this.f22132) {
            case 0:
                Uri uri = (Uri) obj;
                return AbstractC3064.m6779(uri) && !uri.getPathSegments().contains("video");
            case 1:
                Uri uri2 = (Uri) obj;
                return AbstractC3064.m6779(uri2) && uri2.getPathSegments().contains("video");
            default:
                return AbstractC3064.m6779((Uri) obj);
        }
    }

    @Override // p228.InterfaceC8028
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final C8031 mo13462(Object obj, int i, int i2, C8393 c8393) {
        Long l;
        int i3 = this.f22132;
        Context context = this.f22131;
        switch (i3) {
            case 0:
                Uri uri = (Uri) obj;
                if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384) {
                    return null;
                }
                return new C8031(new C7971(uri), C8033.m13483(context, uri, new C8051(context.getContentResolver(), 0)));
            case 1:
                Uri uri2 = (Uri) obj;
                if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384 || (l = (Long) c8393.m13945(C3021.f9629)) == null || l.longValue() != -1) {
                    return null;
                }
                return new C8031(new C7971(uri2), C8033.m13483(context, uri2, new C8051(context.getContentResolver(), 1)));
            default:
                Uri uri3 = (Uri) obj;
                return new C8031(new C7971(uri3), new C8027(context, 0, uri3));
        }
    }
}
