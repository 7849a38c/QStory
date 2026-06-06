package p005;

import java.nio.channels.WritableByteChannel;
import okio.ByteString;

/* JADX INFO: renamed from: 飘花落叶言世兰哲苏楪子.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC6117 extends InterfaceC6109, WritableByteChannel {
    @Override // p005.InterfaceC6109, java.io.Flushable
    void flush();

    InterfaceC6117 write(byte[] bArr);

    InterfaceC6117 writeByte(int i);

    InterfaceC6117 writeInt(int i);

    InterfaceC6117 writeShort(int i);

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪 */
    InterfaceC6117 mo11464(ByteString byteString);

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲 */
    InterfaceC6117 mo11470(byte[] bArr, int i);

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲 */
    InterfaceC6117 mo11477(String str);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    C6098 mo11482();

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲 */
    long mo11495(InterfaceC6107 interfaceC6107);
}
