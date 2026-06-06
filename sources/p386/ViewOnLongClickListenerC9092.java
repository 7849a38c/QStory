package p386;

import android.content.Context;
import android.view.View;
import androidx.activity.AbstractC0053;
import androidx.activity.compose.C0004;
import kotlin.C5175;
import lin.xposed.hook.javaplugin.view.C5548;
import p052.InterfaceC6539;
import p217.AbstractC7964;
import p257.C8204;
import p315.C8668;
import p319.C8697;
import p343.C8827;
import p355.C8890;
import p388.C9096;
import p388.C9102;

/* JADX INFO: renamed from: 飘花落叶言苏楪兰世子哲.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnLongClickListenerC9092 implements View.OnLongClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ Object f25402;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ AbstractC7964 f25403;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ C8668 f25404;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f25405;

    public /* synthetic */ ViewOnLongClickListenerC9092(AbstractC7964 abstractC7964, C8668 c8668, Object obj, int i) {
        this.f25405 = i;
        this.f25403 = abstractC7964;
        this.f25404 = c8668;
        this.f25402 = obj;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int i = this.f25405;
        Object obj = this.f25402;
        final C8668 c8668 = this.f25404;
        AbstractC7964 abstractC7964 = this.f25403;
        final int i2 = 1;
        switch (i) {
            case 0:
                final C9091 c9091 = (C9091) abstractC7964;
                final C9096 c9096 = (C9096) obj;
                c8668.itemView.getContext().getClass();
                final int i3 = 2;
                C9091.m14600("是否复制插件名称？(下载到本地后可在本地脚本长按选中复制)", c9096.getPluginInfo().getName() + " v" + c9096.getPluginInfo().getVersion(), new InterfaceC6539(c9091, c8668, c9096, i3) { // from class: 飘花落叶言苏楪兰世子哲.飘花落叶言子楪世苏哲兰

                    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
                    public final /* synthetic */ C8668 f25409;

                    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
                    public final /* synthetic */ C9096 f25410;

                    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
                    public final /* synthetic */ int f25411;

                    {
                        this.f25411 = i3;
                        this.f25409 = c8668;
                        this.f25410 = c9096;
                    }

                    @Override // p052.InterfaceC6539
                    public final Object invoke() {
                        int i4 = this.f25411;
                        C5175 c5175 = C5175.f14739;
                        C9096 c90962 = this.f25410;
                        C8668 c86682 = this.f25409;
                        switch (i4) {
                            case 0:
                                Context context = c86682.itemView.getContext();
                                context.getClass();
                                C9091.m14601(context, c90962.getPluginInfo().getDescription());
                                break;
                            case 1:
                                Context context2 = c86682.itemView.getContext();
                                context2.getClass();
                                C9091.m14601(context2, "作者: " + c90962.getPluginInfo().getAuthor());
                                break;
                            default:
                                Context context3 = c86682.itemView.getContext();
                                context3.getClass();
                                C9091.m14601(context3, c90962.getPluginInfo().getName() + " v" + c90962.getPluginInfo().getVersion());
                                break;
                        }
                        return c5175;
                    }
                });
                break;
            case 1:
                final C9091 c90912 = (C9091) abstractC7964;
                final C9096 c90962 = (C9096) obj;
                c8668.itemView.getContext().getClass();
                C9091.m14600("是否复制作者信息？(下载到本地后可在本地脚本长按选中复制)", AbstractC0053.m152("作者: ", c90962.getPluginInfo().getAuthor()), new InterfaceC6539(c90912, c8668, c90962, i2) { // from class: 飘花落叶言苏楪兰世子哲.飘花落叶言子楪世苏哲兰

                    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
                    public final /* synthetic */ C8668 f25409;

                    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
                    public final /* synthetic */ C9096 f25410;

                    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
                    public final /* synthetic */ int f25411;

                    {
                        this.f25411 = i2;
                        this.f25409 = c8668;
                        this.f25410 = c90962;
                    }

                    @Override // p052.InterfaceC6539
                    public final Object invoke() {
                        int i4 = this.f25411;
                        C5175 c5175 = C5175.f14739;
                        C9096 c909622 = this.f25410;
                        C8668 c86682 = this.f25409;
                        switch (i4) {
                            case 0:
                                Context context = c86682.itemView.getContext();
                                context.getClass();
                                C9091.m14601(context, c909622.getPluginInfo().getDescription());
                                break;
                            case 1:
                                Context context2 = c86682.itemView.getContext();
                                context2.getClass();
                                C9091.m14601(context2, "作者: " + c909622.getPluginInfo().getAuthor());
                                break;
                            default:
                                Context context3 = c86682.itemView.getContext();
                                context3.getClass();
                                C9091.m14601(context3, c909622.getPluginInfo().getName() + " v" + c909622.getPluginInfo().getVersion());
                                break;
                        }
                        return c5175;
                    }
                });
                break;
            case 2:
                final C9091 c90913 = (C9091) abstractC7964;
                final C9096 c90963 = (C9096) obj;
                c8668.itemView.getContext().getClass();
                final int i4 = 0;
                C9091.m14600("是否复制脚本描述？(下载到本地后可在本地脚本长按选中复制)", c90963.getPluginInfo().getDescription(), new InterfaceC6539(c90913, c8668, c90963, i4) { // from class: 飘花落叶言苏楪兰世子哲.飘花落叶言子楪世苏哲兰

                    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
                    public final /* synthetic */ C8668 f25409;

                    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
                    public final /* synthetic */ C9096 f25410;

                    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
                    public final /* synthetic */ int f25411;

                    {
                        this.f25411 = i4;
                        this.f25409 = c8668;
                        this.f25410 = c90963;
                    }

                    @Override // p052.InterfaceC6539
                    public final Object invoke() {
                        int i42 = this.f25411;
                        C5175 c5175 = C5175.f14739;
                        C9096 c909622 = this.f25410;
                        C8668 c86682 = this.f25409;
                        switch (i42) {
                            case 0:
                                Context context = c86682.itemView.getContext();
                                context.getClass();
                                C9091.m14601(context, c909622.getPluginInfo().getDescription());
                                break;
                            case 1:
                                Context context2 = c86682.itemView.getContext();
                                context2.getClass();
                                C9091.m14601(context2, "作者: " + c909622.getPluginInfo().getAuthor());
                                break;
                            default:
                                Context context3 = c86682.itemView.getContext();
                                context3.getClass();
                                C9091.m14601(context3, c909622.getPluginInfo().getName() + " v" + c909622.getPluginInfo().getVersion());
                                break;
                        }
                        return c5175;
                    }
                });
                break;
            default:
                C9102 c9102 = (C9102) obj;
                c8668.itemView.getContext().getClass();
                String content = c9102.getContent();
                C0004 c0004 = new C0004((C8827) abstractC7964, c8668, c9102);
                C8204 c8204 = new C8204();
                c8204.f22614 = "是否复制评论内容？(下载到本地后可在本地脚本长按选中复制)";
                c8204.mo13703();
                c8204.f22626 = content;
                c8204.mo13703();
                C8890 c8890 = new C8890(8);
                c8204.f11592 = c8890;
                if (c8204.f11579) {
                    c8890.mo8081(c8204);
                }
                c8204.mo13701("复制", new C8697(c0004, 4));
                C5548 c5548 = new C5548(6);
                c8204.f22629 = "取消";
                c8204.f22622 = c5548;
                c8204.mo13703();
                c8204.m13713();
                break;
        }
        return true;
    }
}
