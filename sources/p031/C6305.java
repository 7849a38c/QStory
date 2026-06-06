package p031;

import androidx.compose.ui.platform.RunnableC1898;
import com.bumptech.glide.AbstractC3056;
import java.time.format.DateTimeFormatter;
import java.util.List;
import p000.AbstractC6084;
import p010.AbstractC6151;
import p010.AbstractC6154;
import p230.C8044;
import p257.C8194;
import p257.C8204;
import p335.AbstractC8800;
import retrofit2.C5754;
import retrofit2.InterfaceC5777;
import retrofit2.InterfaceC5794;
import top.suzhelan.qstory.entity.Notice;
import top.suzhelan.qstory.entity.QSResult;
import top.suzhelan.qstory.entity.UpdateInfo;

/* JADX INFO: renamed from: 飘花落叶言世哲子苏兰楪.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6305 implements InterfaceC5794 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C8204 f17386;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f17387;

    public C6305(C8204 c8204, C8044 c8044) {
        this.f17387 = 2;
        this.f17386 = c8204;
    }

    @Override // retrofit2.InterfaceC5794
    public final void onFailure(InterfaceC5777 interfaceC5777, Throwable th) {
        switch (this.f17387) {
            case 0:
                AbstractC3056.m6668(-3540416735224286899L);
                AbstractC3056.m6668(-3540417254915329715L);
                String message = th.getMessage();
                message.getClass();
                AbstractC6151.m11561(message);
                break;
            case 1:
                AbstractC3056.m6668(-3540416735224286899L);
                AbstractC3056.m6668(-3540417254915329715L);
                String message2 = th.getMessage();
                message2.getClass();
                AbstractC6151.m11561(message2);
                break;
            default:
                AbstractC3056.m6668(-3540416778173959859L);
                AbstractC3056.m6668(-3540419922090020531L);
                C8194.m13692();
                AbstractC6151.m11561(AbstractC3056.m6668(-3540766238187998899L));
                AbstractC6154.m11573(th, AbstractC3056.m6668(-3540766165173554867L));
                break;
        }
    }

    @Override // retrofit2.InterfaceC5794
    public final void onResponse(InterfaceC5777 interfaceC5777, C5754 c5754) {
        List<Notice> list;
        int i = this.f17387;
        final C8204 c8204 = this.f17386;
        AbstractC3056.m6668(-3540416778173959859L);
        AbstractC3056.m6668(-3540416756699123379L);
        switch (i) {
            case 0:
                QSResult qSResult = (QSResult) c5754.f15756;
                list = qSResult != null ? (List) qSResult.getData() : null;
                if (list != null) {
                    AbstractC3056.m6668(-3540417199080754867L);
                    AbstractC3056.m6668(-3540417151836114611L);
                    DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(AbstractC3056.m6668(-3540417087411605171L));
                    final StringBuilder sb = new StringBuilder();
                    for (UpdateInfo updateInfo : list) {
                        sb.append(AbstractC3056.m6668(-3540473652130893491L));
                        sb.append(updateInfo.getVersionName());
                        sb.append(AbstractC3056.m6668(-3540417027282063027L));
                        sb.append(updateInfo.getTime().format(dateTimeFormatterOfPattern));
                        sb.append(AbstractC3056.m6668(-3540498219343826611L));
                        sb.append(updateInfo.getUpdateLog());
                        sb.append(AbstractC3056.m6668(-3540417010102193843L));
                    }
                    final int i2 = 0;
                    AbstractC6084.m11424(new Runnable() { // from class: 飘花落叶言世哲子苏兰楪.飘花落叶言子楪世哲兰苏
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i3 = i2;
                            StringBuilder sb2 = sb;
                            C8204 c82042 = c8204;
                            switch (i3) {
                                case 0:
                                    c82042.mo13704(sb2.toString());
                                    break;
                                default:
                                    c82042.mo13704(sb2.toString());
                                    break;
                            }
                        }
                    });
                }
                break;
            case 1:
                QSResult qSResult2 = (QSResult) c5754.f15756;
                list = qSResult2 != null ? (List) qSResult2.getData() : null;
                if (list != null) {
                    AbstractC3056.m6668(-3540417199080754867L);
                    AbstractC3056.m6668(-3540768153743412915L);
                    DateTimeFormatter dateTimeFormatterOfPattern2 = DateTimeFormatter.ofPattern(AbstractC3056.m6668(-3540417087411605171L));
                    final StringBuilder sb2 = new StringBuilder();
                    for (Notice notice : list) {
                        sb2.append(notice.getTitle());
                        sb2.append(AbstractC3056.m6668(-3540498219343826611L));
                        sb2.append(notice.getContent());
                        sb2.append(AbstractC3056.m6668(-3540498219343826611L));
                        sb2.append(notice.getCreateTime().format(dateTimeFormatterOfPattern2));
                        sb2.append(AbstractC3056.m6668(-3540417353699577523L));
                        sb2.append(notice.getOperator());
                        sb2.append(AbstractC3056.m6668(-3540417010102193843L));
                    }
                    final int i3 = 1;
                    AbstractC6084.m11424(new Runnable() { // from class: 飘花落叶言世哲子苏兰楪.飘花落叶言子楪世哲兰苏
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i32 = i3;
                            StringBuilder sb22 = sb2;
                            C8204 c82042 = c8204;
                            switch (i32) {
                                case 0:
                                    c82042.mo13704(sb22.toString());
                                    break;
                                default:
                                    c82042.mo13704(sb22.toString());
                                    break;
                            }
                        }
                    });
                }
                break;
            default:
                C8194.m13692();
                QSResult qSResult3 = (QSResult) c5754.f15756;
                if (qSResult3 == null) {
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540766298317541043L));
                } else if (qSResult3.isSuccess()) {
                    c8204.m13712();
                    AbstractC6151.m11561(qSResult3.getMsg());
                    C8194.m13689(AbstractC3056.m6668(-3540767165900934835L));
                    AbstractC8800.f24774.execute(new RunnableC1898(19));
                } else {
                    AbstractC6151.m11561(qSResult3.getMsg());
                }
                break;
        }
    }

    public /* synthetic */ C6305(Object obj, C8204 c8204, int i) {
        this.f17387 = i;
        this.f17386 = c8204;
    }
}
