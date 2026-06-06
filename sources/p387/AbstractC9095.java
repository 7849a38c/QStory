package p387;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;

/* JADX INFO: renamed from: 飘花落叶言苏楪兰哲世子.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9095 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final /* synthetic */ int f25412 = 0;

    static {
        ZoneId.systemDefault().getClass();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static String m14602(String str) {
        str.getClass();
        Instant instant = Instant.parse(str);
        long jBetween = ChronoUnit.SECONDS.between(instant, Instant.now());
        if (jBetween < 60) {
            return jBetween + "秒前";
        }
        if (jBetween < 3600) {
            return (jBetween / 60) + "分钟前";
        }
        if (jBetween < 86400) {
            return (jBetween / 3600) + "小时前";
        }
        LocalDate localDateNow = LocalDate.now();
        LocalDate localDate = instant.atZone(ZoneId.systemDefault()).toLocalDate();
        long jBetween2 = ChronoUnit.DAYS.between(localDate, localDateNow);
        if (jBetween2 == 1) {
            return "昨天";
        }
        if (jBetween2 == 2) {
            return "前天";
        }
        return localDate.getYear() + "-" + localDate.getMonthValue() + "-" + localDate.getDayOfMonth();
    }
}
