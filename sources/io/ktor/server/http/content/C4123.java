package io.ktor.server.http.content;

import android.widget.ProgressBar;
import androidx.compose.foundation.lazy.C0756;
import androidx.profileinstaller.AbstractC2442;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import io.ktor.server.application.InterfaceC4056;
import java.util.ArrayList;
import java.util.List;
import kotlin.C5175;
import kotlin.Pair;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4346;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import lin.xposed.hook.javaplugin.bean.MessageData;
import net.bytebuddy.pool.TypePool;
import p052.InterfaceC6554;
import p088.C7148;
import p088.C7153;
import p217.AbstractC7964;
import p315.C8668;
import p325.C8755;
import p325.C8763;
import p326.C8767;
import p341.C8812;

/* JADX INFO: renamed from: io.ktor.server.http.content.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4123 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final /* synthetic */ Object f12511;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ Object f12512;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ String f12513;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f12514;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f12515 = 0;

    public /* synthetic */ C4123(String str, InterfaceC4056 interfaceC4056, String str2, InterfaceC6554 interfaceC6554) {
        this.f12513 = str;
        this.f12512 = interfaceC4056;
        this.f12514 = str2;
        this.f12511 = interfaceC6554;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        int i = this.f12515;
        C5175 c5175 = C5175.f14739;
        Object obj2 = this.f12511;
        String str = this.f12513;
        Object obj3 = this.f12512;
        Object obj4 = this.f12514;
        switch (i) {
            case 0:
                CompressedFileType compressedFileType = (CompressedFileType) obj;
                compressedFileType.getClass();
                String str2 = str + TypePool.Default.LazyTypeDescription.GenericTypeToken.INNER_CLASS_PATH + compressedFileType.getExtension();
                Pair pairM8530 = AbstractC4122.m8530(((InterfaceC4056) obj3).mo8470(), str2, (String) obj4, new C0756(str2, str, (InterfaceC6554) obj2, 6));
                if (pairM8530 != null) {
                    break;
                }
                break;
            case 1:
                MessageData messageData = (MessageData) obj4;
                C7148 c7148 = (C7148) obj3;
                C8767 c8767 = (C8767) obj2;
                C8755 c8755 = (C8755) obj;
                c8755.m14432(Long.valueOf(messageData.MessageTime), AbstractC2442.m4573(-3540602977891143347L, c8755, -3540552524910317235L));
                String strM6668 = AbstractC3056.m6668(-3540513019801128627L);
                String strM66682 = messageData.MessageContent;
                if (strM66682 == null) {
                    strM66682 = AbstractC3056.m6668(-3540498958078201523L);
                }
                c8755.m14432(strM66682, strM6668);
                c8755.m14432(Integer.valueOf(messageData.MessageType), AbstractC3056.m6668(-3540550819808300723L));
                c8755.m14432(str, AbstractC3056.m6668(-3540550746793856691L));
                c8755.m14432(messageData.SenderNickName, AbstractC3056.m6668(-3540550716729085619L));
                String strM66683 = AbstractC3056.m6668(-3540550648009608883L);
                String strM66684 = messageData.FileName;
                if (strM66684 == null) {
                    strM66684 = AbstractC3056.m6668(-3540498958078201523L);
                }
                c8755.m14432(strM66684, strM66683);
                c8755.m14432(messageData.FileUrl, AbstractC3056.m6668(-3540550587880066739L));
                c8755.m14432(Long.valueOf(messageData.FileSize), AbstractC3056.m6668(-3540551116161044147L));
                String strM66685 = AbstractC3056.m6668(-3540551056031502003L);
                String strM66686 = messageData.LocalPath;
                if (strM66686 == null) {
                    strM66686 = AbstractC3056.m6668(-3540498958078201523L);
                }
                c8755.m14432(strM66686, strM66685);
                String strM66687 = AbstractC3056.m6668(-3540551025966730931L);
                String strM66688 = messageData.ReplyTo;
                if (strM66688 == null) {
                    strM66688 = AbstractC3056.m6668(-3540498958078201523L);
                }
                c8755.m14432(strM66688, strM66687);
                String strM66689 = AbstractC3056.m6668(-3540550952952286899L);
                AbstractC3056.m6668(-3540547847690931891L);
                C8763 c8763 = new C8763();
                AbstractC3056.m6668(-3540533734428397235L);
                String[] strArr = messageData.AtList;
                List listM8850 = strArr != null ? AbstractC4346.m8850(strArr) : null;
                if (listM8850 == null) {
                    listM8850 = EmptyList.INSTANCE;
                }
                c8763.m14433(listM8850);
                c8755.m14432(new C7153(c8763.f24691), strM66689);
                String strM666810 = AbstractC3056.m6668(-3540550918592548531L);
                AbstractC3056.m6668(-3540547847690931891L);
                C8763 c87632 = new C8763();
                AbstractC3056.m6668(-3540533734428397235L);
                ArrayList<String> arrayList = messageData.PicUrlList;
                List listM8804 = arrayList != null ? AbstractC4343.m8804(arrayList) : null;
                if (listM8804 == null) {
                    listM8804 = EmptyList.INSTANCE;
                }
                c87632.m14433(listM8804);
                c8755.m14432(new C7153(c87632.f24691), strM666810);
                c8755.m14432(c7148, AbstractC3056.m6668(-3540550862757973683L));
                String str3 = c8767.f24705;
                String str4 = c8767.f24704;
                if (!AbstractC4394.m8917(str3, AbstractC3056.m6668(-3540551717456465587L))) {
                    c8755.m14432(str4, AbstractC3056.m6668(-3540551369564114611L));
                } else {
                    c8755.m14432(str4, AbstractC3056.m6668(-3540541577038679731L));
                }
                break;
            default:
                C8668 c8668 = (C8668) obj3;
                ProgressBar progressBar = (ProgressBar) obj2;
                List list = (List) obj;
                list.getClass();
                AbstractC7964.m13418((C8812) obj4, list);
                if (list.isEmpty()) {
                    c8668.m14339(R.id.tv_page_title, str + " ，暂无表情包");
                }
                progressBar.setVisibility(8);
                break;
        }
        return c5175;
    }

    public /* synthetic */ C4123(MessageData messageData, String str, C7148 c7148, C8767 c8767) {
        this.f12514 = messageData;
        this.f12513 = str;
        this.f12512 = c7148;
        this.f12511 = c8767;
    }

    public /* synthetic */ C4123(C8812 c8812, C8668 c8668, String str, ProgressBar progressBar) {
        this.f12514 = c8812;
        this.f12512 = c8668;
        this.f12513 = str;
        this.f12511 = progressBar;
    }
}
