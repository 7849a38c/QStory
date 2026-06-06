package p330;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.fastjson2.AbstractC2906;
import com.alibaba.fastjson2.InterfaceC2915;
import com.alibaba.fastjson2.JSONReader$Feature;
import de.robv.android.xposed.XC_MethodHook;
import java.io.RandomAccessFile;
import java.util.HashMap;
import org.apache.commons.io.filefilter.MagicNumberFileFilter;
import p015.AbstractC6198;
import p026.InterfaceC6290;
import p035.RunnableC6334;
import p358.InterfaceC8914;
import retrofit2.InterfaceC5788;

/* JADX INFO: renamed from: 飘花落叶言苏世哲楪子兰.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8788 implements InterfaceC6290, InterfaceC5788, InterfaceC8914 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ Object f24740;

    public /* synthetic */ C8788(Object obj) {
        this.f24740 = obj;
    }

    @Override // retrofit2.InterfaceC5788
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public Object mo4149(Object obj) {
        return InterfaceC2915.m6312(((AbstractC6198) obj).m11648(), (AbstractC2906) this.f24740, new JSONReader$Feature[0]);
    }

    @Override // p358.InterfaceC8914
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public Object mo14443(RandomAccessFile randomAccessFile) {
        return ((MagicNumberFileFilter) this.f24740).lambda$accept$0(randomAccessFile);
    }

    @Override // p026.InterfaceC6290
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
        C8787 c8787 = (C8787) this.f24740;
        HashMap map = C8787.f24739;
        new Handler(Looper.getMainLooper()).post(new RunnableC6334(c8787, methodHookParam));
    }
}
