package p087;

import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.app.RunnableC0099;
import androidx.compose.runtime.internal.C1251;
import androidx.profileinstaller.AbstractC2442;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.dialogs.WaitDialog$TYPE;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.C5175;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.jvm.internal.Ref$ObjectRef;
import p052.InterfaceC6539;
import p052.InterfaceC6547;
import p052.InterfaceC6554;
import p088.C7148;
import p088.C7153;
import p089.InterfaceC7180;
import p091.C7191;
import p093.C7197;
import p193.C7823;
import p217.AbstractC7964;
import p230.C8048;
import p249.C8154;
import p252.C8184;
import p257.AbstractC8207;
import p257.C8194;
import p257.C8204;
import p257.C8236;
import p319.AbstractC8696;
import p324.C8735;
import p325.AbstractC8754;
import p325.C8755;
import p325.C8759;
import p325.C8763;
import p341.C8812;
import p343.C8827;
import p386.C9091;
import p392.AbstractC9121;
import top.suzhelan.plugin.sdk.online.net.PluginSdkConfig;
import top.suzhelan.plugin.sdk.online.widget.CustomRecycleView;
import top.suzhelan.sticker.sdk.entity.OnlineStickerInfo;
import top.suzhelan.sticker.sdk.presenter.C5976;
import top.yukonga.miuix.kmp.utils.C6048;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C7064 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f18972;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f18973;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f18974;

    public /* synthetic */ C7064(Object obj, int i, Object obj2) {
        this.f18974 = i;
        this.f18972 = obj;
        this.f18973 = obj2;
    }

    /* JADX WARN: Type inference failed for: r9v15, types: [T, java.lang.Object, java.lang.String] */
    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        int i = this.f18974;
        int i2 = 8;
        C5175 c5175 = C5175.f14739;
        Object obj2 = this.f18973;
        Object obj3 = this.f18972;
        switch (i) {
            case 0:
                C7191 c7191 = (C7191) obj;
                c7191.getClass();
                C7191.m12411(c7191, "key", ((InterfaceC7180) obj3).getDescriptor());
                C7191.m12411(c7191, "value", ((InterfaceC7180) obj2).getDescriptor());
                return c5175;
            case 1:
                ((C7197) obj3).f19219.removeCallbacks((RunnableC0099) obj2);
                return c5175;
            case 2:
                C8154 c8154 = (C8154) obj;
                c8154.getClass();
                c8154.f22499 = AbstractC9121.m14657((InterfaceC6539) obj3);
                c8154.f22498 = (Throwable) obj2;
                return c5175;
            case 3:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj2;
                AbstractC3056.m6668(-3540420927112367795L);
                ((String) obj).getClass();
                LinearLayout linearLayout = (LinearLayout) ((C8204) obj3).mo13708().findViewById(R.id.ll_dir_list);
                C8735.f24637.getClass();
                List listM14409 = C8735.m14409();
                linkedHashSet.clear();
                linearLayout.removeAllViews();
                AbstractC8696.m14379(linearLayout, listM14409, linkedHashSet);
                return c5175;
            case 4:
                List list = (List) obj3;
                C8755 c8755 = (C8755) obj;
                c8755.m14432(AbstractC3056.m6668(-3540540065210191539L), AbstractC2442.m4573(-3540602977891143347L, c8755, -3540433554316218035L));
                c8755.m14432(AbstractC8754.m14431(new C6048((List) obj2, i2)), AbstractC3056.m6668(-3540541272096001715L));
                if (!list.isEmpty()) {
                    String strM6668 = AbstractC3056.m6668(-3540541757427306163L);
                    AbstractC3056.m6668(-3540547847690931891L);
                    C8763 c8763 = new C8763();
                    AbstractC3056.m6668(-3540533734428397235L);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        c8763.m14434(it.next());
                    }
                    c8755.m14432(new C7153(c8763.f24691), strM6668);
                }
                return c5175;
            case 5:
                C7148 c7148 = (C7148) obj2;
                C8755 c87552 = (C8755) obj;
                c87552.m14432(AbstractC8754.m14429(((InterfaceC6547) obj3).invoke(AbstractC3056.m6713(c7148, AbstractC3056.m6668(-3540535869027143347L)), AbstractC3056.m6713(c7148, AbstractC3056.m6668(-3540535808897601203L)), c7148)), AbstractC2442.m4573(-3540602977891143347L, c87552, -3540425582856916659L));
                return c5175;
            case 6:
                List list2 = (List) obj;
                list2.getClass();
                AbstractC7964.m13418((C8812) obj3, list2);
                ((ProgressBar) obj2).setVisibility(8);
                return c5175;
            case 7:
                C8236 c8236 = (C8236) obj3;
                C7823 c7823 = (C7823) obj2;
                String str = (String) obj;
                str.getClass();
                if (str.length() == 0) {
                    AbstractC8207.m13717("未配置表情存储目录", WaitDialog$TYPE.ERROR);
                } else {
                    C8194.m13689("下载中...");
                    c8236.m13745();
                    ((C5976) c7823.f21368).m11304((OnlineStickerInfo) c7823.f21367, str, new C8759(7));
                }
                return c5175;
            case 8:
                File file = (File) obj;
                file.getClass();
                ((C8236) obj3).m13745();
                C7064 c7064 = (C7064) ((C8048) obj2).f22224;
                String name = file.getName();
                name.getClass();
                c7064.invoke(name);
                return c5175;
            case 9:
                ?? r9 = (String) obj;
                AbstractC3056.m6668(-3540416486116183731L);
                r9.getClass();
                ((Ref$ObjectRef) obj3).element = r9;
                ((CountDownLatch) obj2).countDown();
                return c5175;
            case 10:
                C8827 c8827 = (C8827) obj2;
                ((String) obj).getClass();
                CustomRecycleView customRecycleView = (CustomRecycleView) ((C1251) obj3).f3633;
                if (customRecycleView != null) {
                    customRecycleView.m4736(c8827.mo4784());
                    return c5175;
                }
                AbstractC4394.m8918("rvCommentList");
                throw null;
            default:
                String str2 = (String) obj2;
                ((Boolean) obj).getClass();
                C8194.m13689("解压中...");
                ((C9091) obj3).f25401.m11157(str2, PluginSdkConfig.getINSTALL_DIR(), new C8184(str2, 3));
                return c5175;
        }
    }
}
