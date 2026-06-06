package p233;

import com.bumptech.glide.load.engine.InterfaceC2988;
import com.bumptech.glide.load.resource.bitmap.C3017;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.serialization.protobuf.internal.C5516;
import p222.AbstractC7979;
import p234.C8077;
import p234.C8079;
import p286.C8393;

/* JADX INFO: renamed from: 飘花落叶言楪世苏兰子哲.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8070 implements InterfaceC8072 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final C8070 f22261 = new C8070(0);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22262;

    public /* synthetic */ C8070(int i) {
        this.f22262 = i;
    }

    @Override // p233.InterfaceC8072
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final InterfaceC2988 mo339(InterfaceC2988 interfaceC2988, C8393 c8393) {
        byte[] bArrArray;
        switch (this.f22262) {
            default:
                ByteBuffer byteBufferAsReadOnlyBuffer = ((C8079) ((C8077) interfaceC2988.get()).f22284.f20286).f22297.f23224.asReadOnlyBuffer();
                AtomicReference atomicReference = AbstractC7979.f22062;
                C5516 c5516 = (byteBufferAsReadOnlyBuffer.isReadOnly() || !byteBufferAsReadOnlyBuffer.hasArray()) ? null : new C5516(byteBufferAsReadOnlyBuffer.array(), byteBufferAsReadOnlyBuffer.arrayOffset(), byteBufferAsReadOnlyBuffer.limit());
                if (c5516 != null && c5516.f15247 == 0 && c5516.f15246 == c5516.f15248.length) {
                    bArrArray = byteBufferAsReadOnlyBuffer.array();
                } else {
                    ByteBuffer byteBufferAsReadOnlyBuffer2 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
                    byte[] bArr = new byte[byteBufferAsReadOnlyBuffer2.limit()];
                    byteBufferAsReadOnlyBuffer2.get(bArr);
                    bArrArray = bArr;
                }
                interfaceC2988 = new C3017(bArrArray);
            case 0:
                return interfaceC2988;
        }
    }
}
