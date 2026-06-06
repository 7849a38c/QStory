package p022;

import androidx.activity.AbstractC0053;
import androidx.compose.foundation.C1030;
import java.io.IOException;
import java.net.SocketTimeoutException;
import okhttp3.internal.http2.ErrorCode;
import p005.C6101;
import p012.C6162;

/* JADX INFO: renamed from: 飘花落叶言世兰苏楪子哲.飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6271 extends C6101 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final /* synthetic */ C6272 f17289;

    public C6271(C6272 c6272) {
        this.f17289 = c6272;
    }

    @Override // p005.C6101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo10872() {
        this.f17289.m11769(ErrorCode.CANCEL);
        C6273 c6273 = this.f17289.f17300;
        synchronized (c6273) {
            long j = c6273.f17309;
            long j2 = c6273.f17310;
            if (j < j2) {
                return;
            }
            c6273.f17310 = j2 + 1;
            c6273.f17308 = System.nanoTime() + 1000000000;
            C6162.m11590(c6273.f17322, AbstractC0053.m146(new StringBuilder(), c6273.f17327, " ping"), new C1030(c6273, 26));
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final void m11768() {
        if (m11502()) {
            throw mo10873(null);
        }
    }

    @Override // p005.C6101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final IOException mo10873(IOException iOException) {
        return new SocketTimeoutException("timeout");
    }
}
