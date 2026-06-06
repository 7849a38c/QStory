package p167;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.ConnectivityManager;
import androidx.fragment.app.RunnableC2346;
import java.io.InputStream;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p222.InterfaceC7982;
import p227.C8007;
import p228.C8018;
import p228.C8022;
import p228.InterfaceC8028;
import p228.InterfaceC8029;
import p251.AbstractC8170;

/* JADX INFO: renamed from: 飘花落叶言子哲苏兰楪世.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7707 implements InterfaceC7704, InterfaceC8029, InterfaceC7982 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Context f20918;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f20919;

    public C7707(Context context) {
        this.f20919 = 0;
        this.f20918 = context.getApplicationContext();
    }

    @Override // p222.InterfaceC7982
    public Object get() {
        return (ConnectivityManager) this.f20918.getSystemService("connectivity");
    }

    @Override // p167.InterfaceC7704
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public void mo12964(AbstractC8170 abstractC8170) {
        ThreadFactoryC7691 threadFactoryC7691 = new ThreadFactoryC7691("EmojiCompatInitializer");
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), threadFactoryC7691);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new RunnableC2346(this, abstractC8170, threadPoolExecutor, 10));
    }

    @Override // p228.InterfaceC8029
    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲 */
    public InterfaceC8028 mo316(C8022 c8022) {
        int i = this.f20919;
        Context context = this.f20918;
        switch (i) {
            case 1:
                return new C8007(context, 0);
            case 2:
                return new C8007(context, 1);
            case 3:
                return new C8018(context, this);
            case 4:
                return new C8018(context, this);
            case 5:
                return new C8018(context, this);
            case 6:
                return new C8007(context, 2);
            case 7:
                return new C8018(context, c8022.m13471(Integer.class, AssetFileDescriptor.class));
            default:
                return new C8018(context, c8022.m13471(Integer.class, InputStream.class));
        }
    }

    public /* synthetic */ C7707(Context context, int i) {
        this.f20919 = i;
        this.f20918 = context;
    }
}
