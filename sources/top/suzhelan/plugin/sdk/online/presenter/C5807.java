package top.suzhelan.plugin.sdk.online.presenter;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.kongzue.dialogx.interfaces.RunnableC3741;
import kotlin.coroutines.AbstractC4358;
import kotlin.coroutines.InterfaceC4359;
import kotlinx.coroutines.C5432;
import kotlinx.coroutines.InterfaceC5403;
import top.suzhelan.qstory.hook.item.C5944;
import top.suzhelan.sticker.sdk.presenter.C5976;

/* JADX INFO: renamed from: top.suzhelan.plugin.sdk.online.presenter.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5807 extends AbstractC4358 implements InterfaceC5403 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f15928;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f15929 = 2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5807(C5806 c5806) {
        super(C5432.f15082);
        this.f15928 = c5806;
    }

    @Override // kotlinx.coroutines.InterfaceC5403
    public final void handleException(InterfaceC4359 interfaceC4359, Throwable th) {
        int i = this.f15929;
        Object obj = this.f15928;
        switch (i) {
            case 0:
                C5806 c5806 = (C5806) obj;
                if (!c5806.f15926) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC3741(5, c5806, th, false));
                    Log.e("CommentPresenter", "exceptionHandler", th);
                }
                break;
            case 1:
                C5805 c5805 = (C5805) obj;
                if (!c5805.f15922) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC3741(6, c5805, th, false));
                    Log.e("MessagePresenter", "Error in MessagePresenter", th);
                }
                break;
            case 2:
                C5804 c5804 = (C5804) obj;
                if (!c5804.f15919) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC3741(7, c5804, th, false));
                    Log.e("PluginPresenter", "exceptionHandler", th);
                    break;
                }
                break;
            case 3:
                ((C5944) obj).getExceptionCollectionToolInstance().m11799(th);
                break;
            default:
                C5976 c5976 = (C5976) obj;
                if (!c5976.f16294) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC3741(8, c5976, th, false));
                    Log.e("StickerPresenter", "exceptionHandler", th);
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5807(C5805 c5805) {
        super(C5432.f15082);
        this.f15928 = c5805;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5807(C5804 c5804) {
        super(C5432.f15082);
        this.f15928 = c5804;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5807(C5976 c5976) {
        super(C5432.f15082);
        this.f15928 = c5976;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5807(C5944 c5944) {
        super(C5432.f15082);
        this.f15928 = c5944;
    }
}
