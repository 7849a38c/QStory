package p324;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import lin.xposed.hook.util.qq.QQMessageUtils;
import p075.C6957;
import p319.AbstractC8696;

/* JADX INFO: renamed from: 飘花落叶言苏世兰楪子哲.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CallableC8744 implements Callable {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ Object f24649;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f24650;

    public /* synthetic */ CallableC8744(Object obj, int i) {
        this.f24650 = i;
        this.f24649 = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f24650;
        Object obj = this.f24649;
        switch (i) {
            case 0:
                C6957 c6957 = C8745.f24651;
                ExecutorService executorService = AbstractC8696.f24526;
                Map<String, String> msgRecordMd5UrlMap = QQMessageUtils.getMsgRecordMd5UrlMap(obj);
                AbstractC3056.m6668(-3540560930161315507L);
                msgRecordMd5UrlMap.getClass();
                AbstractC8696.m14378(msgRecordMd5UrlMap);
                break;
            default:
                C6957 c69572 = C8745.f24651;
                Map<String, String> msgRecordMd5UrlMap2 = QQMessageUtils.getMsgRecordMd5UrlMap(XposedHelpers.callMethod(obj, AbstractC3056.m6668(-3540515309018697395L), new Object[0]));
                if (!msgRecordMd5UrlMap2.isEmpty()) {
                    AbstractC8696.m14378(msgRecordMd5UrlMap2);
                }
                break;
        }
        return null;
    }
}
