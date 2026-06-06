package p325;

import androidx.compose.runtime.C1324;
import androidx.compose.runtime.InterfaceC1373;
import com.bumptech.glide.AbstractC3056;
import com.kongzue.dialogx.dialogs.WaitDialog$TYPE;
import java.util.Map;
import kotlin.C5175;
import kotlin.text.AbstractC5143;
import lin.xposed.hook.javaplugin.api.QQNTPluginMethod;
import p007.AbstractC6133;
import p052.InterfaceC6550;
import p088.AbstractC7172;
import p088.C7148;
import p257.AbstractC8207;
import p257.C8194;
import top.suzhelan.qstory.hook.item.C5880;
import top.suzhelan.qstory.ui.components.AbstractC5960;

/* JADX INFO: renamed from: 飘花落叶言苏世哲兰子楪.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8759 implements InterfaceC6550 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f24679;

    public /* synthetic */ C8759(int i) {
        this.f24679 = i;
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f24679;
        C5175 c5175 = C5175.f14739;
        switch (i) {
            case 0:
                C7148 c7148 = (C7148) obj;
                AbstractC7172 abstractC7172 = (AbstractC7172) obj2;
                AbstractC3056.m6668(-3540608187686473395L);
                c7148.getClass();
                int iM14419 = AbstractC8754.m14419(c7148, AbstractC3056.m6668(-3540542268528414387L));
                Integer numValueOf = iM14419 > 0 ? Integer.valueOf(iM14419) : null;
                AbstractC8750.m14414().sendLike(AbstractC3056.m6713(c7148, AbstractC3056.m6668(-3540539841871892147L)), numValueOf != null ? numValueOf.intValue() : 20);
                break;
            case 1:
                C7148 c71482 = (C7148) obj;
                AbstractC6133.m11543(-3540608187686473395L, c71482).sendProto(AbstractC3056.m6713(c71482, AbstractC3056.m6668(-3540477289968193203L)), AbstractC3056.m6713(c71482, AbstractC3056.m6668(-3540547104661589683L)));
                break;
            case 2:
                C7148 c71483 = (C7148) obj;
                AbstractC7172 abstractC71722 = (AbstractC7172) obj2;
                QQNTPluginMethod qQNTPluginMethodM11543 = AbstractC6133.m11543(-3540608187686473395L, c71483);
                String strM14426 = AbstractC8754.m14426(c71483, AbstractC3056.m6668(-3540541577038679731L));
                String string = strM14426 != null ? AbstractC5143.m10150(strM14426).toString() : null;
                if (string == null) {
                    string = AbstractC3056.m6668(-3540498958078201523L);
                }
                qQNTPluginMethodM11543.sendPai(string, AbstractC3056.m6713(c71483, AbstractC3056.m6668(-3540525234688118451L)));
                break;
            case 3:
                C7148 c71484 = (C7148) obj;
                AbstractC7172 abstractC71723 = (AbstractC7172) obj2;
                AbstractC3056.m6668(-3540608187686473395L);
                c71484.getClass();
                String strM6713 = AbstractC3056.m6713(c71484, AbstractC3056.m6668(-3540486133305855667L));
                String strM6668 = AbstractC3056.m6668(-3540469292739088051L);
                AbstractC3056.m6668(-3540424135452937907L);
                AbstractC3056.m6668(-3540478612818120371L);
                C7148 c7148M14418 = AbstractC8754.m14418(c71484, strM6668);
                if (c7148M14418 == null) {
                    C5880.m11230(strM6668.concat(AbstractC3056.m6668(-3540541735952469683L)));
                } else {
                    Map<String, String> mapM14425 = AbstractC8754.m14425(c7148M14418);
                    Map<String, String> mapM14424 = AbstractC8754.m14424(AbstractC8754.m14418(c71484, AbstractC3056.m6668(-3540550514865622707L)));
                    String strHttpPost = mapM14424.isEmpty() ? AbstractC8750.m14414().httpPost(strM6713, mapM14425) : AbstractC8750.m14414().httpPost(strM6713, mapM14424, mapM14425);
                    strHttpPost.getClass();
                }
                break;
            case 4:
                C7148 c71485 = (C7148) obj;
                AbstractC7172 abstractC71724 = (AbstractC7172) obj2;
                AbstractC3056.m6668(-3540608187686473395L);
                c71485.getClass();
                String strM67132 = AbstractC3056.m6713(c71485, AbstractC3056.m6668(-3540486133305855667L));
                String strM67133 = AbstractC3056.m6713(c71485, AbstractC3056.m6668(-3540540224123981491L));
                Map<String, String> mapM144242 = AbstractC8754.m14424(AbstractC8754.m14418(c71485, AbstractC3056.m6668(-3540550514865622707L)));
                if (mapM144242.isEmpty()) {
                    AbstractC8750.m14414().httpDownload(strM67132, strM67133);
                } else {
                    AbstractC8750.m14414().httpDownload(strM67132, strM67133, mapM144242);
                }
                break;
            case 5:
                C7148 c71486 = (C7148) obj;
                AbstractC7172 abstractC71725 = (AbstractC7172) obj2;
                AbstractC3056.m6668(-3540608187686473395L);
                c71486.getClass();
                String strM67134 = AbstractC3056.m6713(c71486, AbstractC3056.m6668(-3540486133305855667L));
                Map<String, String> mapM144243 = AbstractC8754.m14424(AbstractC8754.m14418(c71486, AbstractC3056.m6668(-3540550514865622707L)));
                String strHttpGet = mapM144243.isEmpty() ? AbstractC8750.m14414().httpGet(strM67134) : AbstractC8750.m14414().httpGet(strM67134, mapM144243);
                strHttpGet.getClass();
                break;
            case 6:
                C7148 c71487 = (C7148) obj;
                AbstractC7172 abstractC71726 = (AbstractC7172) obj2;
                AbstractC3056.m6668(-3540608187686473395L);
                c71487.getClass();
                String strM67135 = AbstractC3056.m6713(c71487, AbstractC3056.m6668(-3540486133305855667L));
                String strM67136 = AbstractC3056.m6713(c71487, AbstractC3056.m6668(-3540547104661589683L));
                Map<String, String> mapM144244 = AbstractC8754.m14424(AbstractC8754.m14418(c71487, AbstractC3056.m6668(-3540550514865622707L)));
                String strHttpPostJson = mapM144244.isEmpty() ? AbstractC8750.m14414().httpPostJson(strM67135, strM67136) : AbstractC8750.m14414().httpPostJson(strM67135, mapM144244, strM67136);
                strHttpPostJson.getClass();
                break;
            case 7:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                String str = (String) obj2;
                str.getClass();
                C8194.m13692();
                if (!zBooleanValue) {
                    AbstractC8207.m13717(str, WaitDialog$TYPE.ERROR);
                } else {
                    AbstractC8207.m13717(str, WaitDialog$TYPE.SUCCESS);
                }
                break;
            default:
                InterfaceC1373 interfaceC1373 = (InterfaceC1373) obj;
                int iIntValue = ((Integer) obj2).intValue();
                C1324 c1324 = (C1324) interfaceC1373;
                if (!c1324.m2333(iIntValue & 1, (iIntValue & 3) != 2)) {
                    c1324.m2329();
                } else {
                    AbstractC5960.f16173.invoke(c1324, 0);
                }
                break;
        }
        return c5175;
    }
}
