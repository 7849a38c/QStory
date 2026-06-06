package p022;

import java.io.IOException;
import java.util.List;
import kotlin.C5175;
import okhttp3.internal.http2.ErrorCode;
import p052.InterfaceC6539;

/* JADX INFO: renamed from: 飘花落叶言世兰苏楪子哲.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6284 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ List f17362;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C6273 f17363;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ int f17364;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f17365 = 0;

    public /* synthetic */ C6284(C6273 c6273, int i, List list) {
        this.f17363 = c6273;
        this.f17364 = i;
        this.f17362 = list;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        switch (this.f17365) {
            case 0:
                C6273 c6273 = this.f17363;
                int i = this.f17364;
                c6273.f17312.getClass();
                try {
                    c6273.f17304.m11765(i, ErrorCode.CANCEL);
                    synchronized (c6273) {
                        c6273.f17306.remove(Integer.valueOf(i));
                    }
                } catch (IOException unused) {
                }
                return C5175.f14739;
            default:
                C6273 c62732 = this.f17363;
                int i2 = this.f17364;
                c62732.f17312.getClass();
                try {
                    c62732.f17304.m11765(i2, ErrorCode.CANCEL);
                    synchronized (c62732) {
                        c62732.f17306.remove(Integer.valueOf(i2));
                    }
                } catch (IOException unused2) {
                }
                return C5175.f14739;
        }
    }

    public /* synthetic */ C6284(C6273 c6273, int i, List list, boolean z) {
        this.f17363 = c6273;
        this.f17364 = i;
        this.f17362 = list;
    }
}
