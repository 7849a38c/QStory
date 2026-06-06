package p235;

import android.graphics.ImageDecoder;
import android.os.Build;
import com.alibaba.fastjson2.AbstractC2904;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.engine.InterfaceC2988;
import com.bumptech.glide.load.engine.bitmap_recycle.C2973;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import p222.AbstractC7979;
import p230.C8048;
import p286.C8393;
import p286.InterfaceC8396;

/* JADX INFO: renamed from: 飘花落叶言楪世苏子兰哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8084 implements InterfaceC8396 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8048 f22315;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f22316;

    public /* synthetic */ C8084(C8048 c8048, int i) {
        this.f22316 = i;
        this.f22315 = c8048;
    }

    @Override // p286.InterfaceC8396
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final InterfaceC2988 mo6464(Object obj, int i, int i2, C8393 c8393) {
        switch (this.f22316) {
            case 0:
                return C8048.m13500(ImageDecoder.createSource((ByteBuffer) obj), i, i2, c8393);
            default:
                return C8048.m13500(ImageDecoder.createSource(AbstractC7979.m13425((InputStream) obj)), i, i2, c8393);
        }
    }

    @Override // p286.InterfaceC8396
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final boolean mo6465(Object obj, C8393 c8393) throws IOException {
        int i = this.f22316;
        C8048 c8048 = this.f22315;
        switch (i) {
            case 0:
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeM6245 = AbstractC2904.m6245((ArrayList) c8048.f22225, (ByteBuffer) obj);
                if (imageHeaderParser$ImageTypeM6245 != ImageHeaderParser$ImageType.ANIMATED_WEBP) {
                    if (Build.VERSION.SDK_INT < 31 || imageHeaderParser$ImageTypeM6245 != ImageHeaderParser$ImageType.ANIMATED_AVIF) {
                    }
                }
                break;
            default:
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeM6246 = AbstractC2904.m6246((ArrayList) c8048.f22225, (InputStream) obj, (C2973) c8048.f22224);
                if (imageHeaderParser$ImageTypeM6246 != ImageHeaderParser$ImageType.ANIMATED_WEBP) {
                    if (Build.VERSION.SDK_INT < 31 || imageHeaderParser$ImageTypeM6246 != ImageHeaderParser$ImageType.ANIMATED_AVIF) {
                    }
                }
                break;
        }
        return false;
    }
}
