package p385;

import android.content.ClipData;
import android.content.ClipboardManager;
import androidx.activity.compose.C0004;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import kotlin.C5175;
import lin.xposed.hook.javaplugin.view.C5548;
import p052.InterfaceC6554;
import p257.C8204;
import p257.C8208;
import p387.AbstractC9095;
import p388.C9099;
import p388.C9100;
import p388.C9101;
import top.suzhelan.plugin.sdk.online.entity.Message;

/* JADX INFO: renamed from: 飘花落叶言苏楪兰世哲子.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9087 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C9085 f25392;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f25393;

    public /* synthetic */ C9087(C9085 c9085, int i) {
        this.f25393 = i;
        this.f25392 = c9085;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        String str;
        C9100 extraData;
        int i = this.f25393;
        C5175 c5175 = C5175.f14739;
        C9085 c9085 = this.f25392;
        switch (i) {
            case 0:
                C9099 c9099 = (C9099) obj;
                c9099.getClass();
                c9085.m14592(c9099, true);
                break;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                c9085.m14593(str2, true);
                break;
            case 2:
                Message message = (Message) obj;
                message.getClass();
                if (!message.getIsRead()) {
                    c9085.f25378.m11161(message.getId(), new C0004(c9085, 21, message));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(message.getContent());
                sb.append("\n\n");
                int i2 = AbstractC9095.f25412;
                String createdAt = message.getCreatedAt();
                createdAt.getClass();
                String str3 = Instant.parse(createdAt).atZone(ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                str3.getClass();
                sb.append("时间: ".concat(str3));
                int type = message.getType();
                int i3 = 5;
                if (type == 1) {
                    C9100 extraData2 = message.getExtraData();
                    if (extraData2 != null) {
                        String pluginName = extraData2.getPluginName();
                        sb.append("\n\n脚本名称: ".concat(pluginName != null ? pluginName : "未知"));
                    }
                } else if (type == 2 || type == 3) {
                    C9100 extraData3 = message.getExtraData();
                    if (extraData3 != null) {
                        String pluginName2 = extraData3.getPluginName();
                        sb.append("\n\n脚本名称: ".concat(pluginName2 != null ? pluginName2 : "未知"));
                        String processor = extraData3.getProcessor();
                        if (processor != null) {
                            sb.append("\n处理人: ".concat(processor));
                        }
                        String reason = extraData3.getReason();
                        if (reason != null) {
                            sb.append("\n说明: ".concat(reason));
                        }
                    }
                } else {
                    if (type == 4) {
                        C9100 extraData4 = message.getExtraData();
                        if (extraData4 != null) {
                            String pluginName3 = extraData4.getPluginName();
                            sb.append("\n\n脚本名称: ".concat(pluginName3 != null ? pluginName3 : "未知"));
                            C9101 myComment = extraData4.getMyComment();
                            if (myComment != null) {
                                sb.append("\n\n我的评论:\n" + myComment.getContent());
                            }
                            C9101 replyComment = extraData4.getReplyComment();
                            if (replyComment != null) {
                                String nickname = replyComment.getNickname();
                                str = nickname != null ? nickname : "匿名";
                                sb.append("\n\n" + str + "的回复:\n" + replyComment.getContent());
                            }
                        }
                    } else if (type == 5 && (extraData = message.getExtraData()) != null) {
                        String pluginName4 = extraData.getPluginName();
                        sb.append("\n\n脚本名称: ".concat(pluginName4 != null ? pluginName4 : "未知"));
                        C9101 comment = extraData.getComment();
                        if (comment != null) {
                            String nickname2 = comment.getNickname();
                            str = nickname2 != null ? nickname2 : "匿名";
                            sb.append("\n\n" + str + "评论:\n" + comment.getContent());
                        }
                    }
                }
                C8204.m13711(sb.toString(), message.getTitle()).mo13701("确定", new C5548(i3));
                break;
            case 3:
                Message message2 = (Message) obj;
                message2.getClass();
                String content = message2.getContent();
                Object systemService = c9085.f25380.getSystemService("clipboard");
                systemService.getClass();
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("消息内容", content));
                C8208.m13719("已复制消息内容");
                break;
            case 4:
                C9099 c90992 = (C9099) obj;
                c90992.getClass();
                c9085.m14592(c90992, false);
                break;
            default:
                String str4 = (String) obj;
                str4.getClass();
                c9085.m14593(str4, false);
                break;
        }
        return c5175;
    }
}
