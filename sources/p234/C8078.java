package p234;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import androidx.activity.AbstractC0053;
import com.alibaba.fastjson2.AbstractC2904;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.engine.InterfaceC2988;
import com.bumptech.glide.load.engine.bitmap_recycle.C2973;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC2978;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import p075.C6957;
import p129.C7483;
import p222.AbstractC7981;
import p230.C8045;
import p230.C8048;
import p285.C8383;
import p285.C8384;
import p285.C8385;
import p286.C8393;
import p286.InterfaceC8396;

/* JADX INFO: renamed from: 飘花落叶言楪世苏哲兰子.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8078 implements InterfaceC8396 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final C6957 f22285 = new C6957(17);

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final C8045 f22286 = new C8045(1);

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C8048 f22287;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C6957 f22288 = f22285;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C8045 f22289 = f22286;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ArrayList f22290;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Context f22291;

    public C8078(Context context, ArrayList arrayList, InterfaceC2978 interfaceC2978, C2973 c2973) {
        this.f22291 = context.getApplicationContext();
        this.f22290 = arrayList;
        this.f22287 = new C8048(interfaceC2978, c2973);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static int m13520(C8385 c8385, int i, int i2) {
        int iMin = Math.min(c8385.f23253 / i2, c8385.f23246 / i);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            StringBuilder sbM151 = AbstractC0053.m151(iMax, i, "Downsampling GIF, sampleSize: ", ", target dimens: [", "x");
            sbM151.append(i2);
            sbM151.append("], actual dimens: [");
            sbM151.append(c8385.f23246);
            sbM151.append("x");
            sbM151.append(c8385.f23253);
            sbM151.append("]");
            Log.v("BufferGifDecoder", sbM151.toString());
        }
        return iMax;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C8076 m13521(ByteBuffer byteBuffer, int i, int i2, C8384 c8384, C8393 c8393) {
        StringBuilder sb;
        int i3 = AbstractC7981.f22065;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            C8385 c8385M13943 = c8384.m13943();
            if (c8385M13943.f23249 > 0 && c8385M13943.f23250 == 0) {
                Bitmap.Config config = c8393.m13945(AbstractC8081.f22309) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                int iM13520 = m13520(c8385M13943, i, i2);
                C6957 c6957 = this.f22288;
                C8048 c8048 = this.f22287;
                c6957.getClass();
                C8383 c8383 = new C8383(c8048, c8385M13943, byteBuffer, iM13520);
                c8383.m13936(config);
                c8383.f23238 = (c8383.f23238 + 1) % c8383.f23239.f23249;
                Bitmap bitmapM13937 = c8383.m13937();
                if (bitmapM13937 == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb = new StringBuilder("Decoded GIF from stream in ");
                        sb.append(AbstractC7981.m13427(jElapsedRealtimeNanos));
                        Log.v("BufferGifDecoder", sb.toString());
                        return null;
                    }
                    return null;
                }
                C8076 c8076 = new C8076(new C8077(new C7483(new C8079(ComponentCallbacks2C3057.m6722(this.f22291), c8383, i, i2, bitmapM13937), 1)), 0);
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + AbstractC7981.m13427(jElapsedRealtimeNanos));
                }
                return c8076;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                sb = new StringBuilder("Decoded GIF from stream in ");
                sb.append(AbstractC7981.m13427(jElapsedRealtimeNanos));
                Log.v("BufferGifDecoder", sb.toString());
                return null;
            }
            return null;
        } finally {
        }
    }

    @Override // p286.InterfaceC8396
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final InterfaceC2988 mo6464(Object obj, int i, int i2, C8393 c8393) {
        C8384 c8384;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        C8045 c8045 = this.f22289;
        synchronized (c8045) {
            try {
                C8384 c83842 = (C8384) c8045.f22221.poll();
                if (c83842 == null) {
                    c83842 = new C8384();
                }
                c8384 = c83842;
                c8384.f23244 = null;
                Arrays.fill(c8384.f23245, (byte) 0);
                c8384.f23243 = new C8385();
                c8384.f23242 = 0;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                c8384.f23244 = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                c8384.f23244.order(ByteOrder.LITTLE_ENDIAN);
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            return m13521(byteBuffer, i, i2, c8384, c8393);
        } finally {
            this.f22289.m13499(c8384);
        }
    }

    @Override // p286.InterfaceC8396
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final boolean mo6465(Object obj, C8393 c8393) {
        return !((Boolean) c8393.m13945(AbstractC8081.f22308)).booleanValue() && AbstractC2904.m6245(this.f22290, (ByteBuffer) obj) == ImageHeaderParser$ImageType.GIF;
    }
}
