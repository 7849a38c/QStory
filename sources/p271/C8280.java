package p271;

import com.google.gson.AbstractC3250;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Calendar;
import java.util.GregorianCalendar;
import p259.C8240;
import p259.C8241;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C8280 extends AbstractC3250 {
    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo7335(C8240 c8240, Object obj) throws IOException {
        if (((Calendar) obj) == null) {
            c8240.m13760();
            return;
        }
        c8240.m13753();
        c8240.m13764("year");
        c8240.m13750(r4.get(1));
        c8240.m13764("month");
        c8240.m13750(r4.get(2));
        c8240.m13764("dayOfMonth");
        c8240.m13750(r4.get(5));
        c8240.m13764("hourOfDay");
        c8240.m13750(r4.get(11));
        c8240.m13764("minute");
        c8240.m13750(r4.get(12));
        c8240.m13764("second");
        c8240.m13750(r4.get(13));
        c8240.m13766();
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Object mo7336(C8241 c8241) throws IOException {
        int iM13780;
        if (c8241.m13768() == JsonToken.NULL) {
            c8241.m13773();
            return null;
        }
        c8241.m13776();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (c8241.m13768() != JsonToken.END_OBJECT) {
            String strM13771 = c8241.m13771();
            iM13780 = c8241.m13780();
            switch (strM13771) {
                case "dayOfMonth":
                    i3 = iM13780;
                    break;
                case "minute":
                    i5 = iM13780;
                    break;
                case "second":
                    i6 = iM13780;
                    break;
                case "year":
                    i = iM13780;
                    break;
                case "month":
                    i2 = iM13780;
                    break;
                case "hourOfDay":
                    i4 = iM13780;
                    break;
            }
        }
        c8241.m13788();
        return new GregorianCalendar(i, i2, i3, i4, i5, i6);
    }
}
