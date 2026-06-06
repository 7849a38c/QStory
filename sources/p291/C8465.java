package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.C2894;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import p278.AbstractC8360;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子兰苏世楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8465 extends AbstractC8360 implements InterfaceC8528 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final C8465 f23430 = new C8465(null, null);

    @Override // p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲 */
    public final void mo5633(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        if (this.f23069 != null) {
            mo5634(abstractC2896, obj, obj2, type, j);
        } else {
            abstractC2896.mo5930((LocalDateTime) obj);
        }
    }

    @Override // p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰 */
    public final void mo5634(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            abstractC2896.mo5922();
            return;
        }
        C2894 c2894 = abstractC2896.f9176;
        LocalDateTime localDateTime = (LocalDateTime) obj;
        if (this.f23068) {
            abstractC2896.mo5918(localDateTime.atZone(c2894.m5980()).toInstant().toEpochMilli() / 1000);
            return;
        }
        if (this.f23067) {
            abstractC2896.mo5918(localDateTime.atZone(c2894.m5980()).toInstant().toEpochMilli());
            return;
        }
        int year = localDateTime.getYear();
        if (year >= 0 && year <= 9999) {
            if (this.f23066) {
                abstractC2896.mo5933(year, localDateTime.getMonthValue(), localDateTime.getDayOfMonth(), localDateTime.getHour(), localDateTime.getMinute(), localDateTime.getSecond(), localDateTime.getNano() / 1000000, c2894.m5980().getRules().getOffset(localDateTime).getTotalSeconds(), true);
                return;
            }
            if (this.f23079) {
                abstractC2896.mo5932(year, localDateTime.getMonthValue(), localDateTime.getDayOfMonth(), localDateTime.getHour(), localDateTime.getMinute(), localDateTime.getSecond());
                return;
            }
            if (this.f23077) {
                abstractC2896.mo5936(year, localDateTime.getMonthValue(), localDateTime.getDayOfMonth(), localDateTime.getHour(), localDateTime.getMinute(), localDateTime.getSecond());
                return;
            } else if (this.f23070) {
                abstractC2896.mo5948(year, localDateTime.getMonthValue(), localDateTime.getDayOfMonth());
                return;
            } else if (this.f23071) {
                abstractC2896.mo5947(year, localDateTime.getMonthValue(), localDateTime.getDayOfMonth());
                return;
            }
        }
        DateTimeFormatter dateTimeFormatterM13850 = m13850();
        if (dateTimeFormatterM13850 == null) {
            dateTimeFormatterM13850 = null;
        }
        if (dateTimeFormatterM13850 == null) {
            abstractC2896.mo5930(localDateTime);
        } else {
            abstractC2896.mo5972(this.f23072 ? new SimpleDateFormat(this.f23069).format(new Date(localDateTime.toInstant(c2894.m5980().getRules().getOffset(localDateTime)).toEpochMilli())) : this.f23078 != null ? dateTimeFormatterM13850.format(ZonedDateTime.of(localDateTime, c2894.m5980())) : dateTimeFormatterM13850.format(localDateTime));
        }
    }
}
