package p270;

import com.google.gson.AbstractC3250;
import com.google.gson.C3252;
import com.google.gson.InterfaceC3248;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import p259.C8240;
import p259.C8241;
import p260.C8242;

/* JADX INFO: renamed from: 飘花落叶言楪哲子兰苏世.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8271 extends AbstractC3250 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C8272 f22897 = new C8272();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final SimpleDateFormat f22898;

    /* JADX INFO: renamed from: 飘花落叶言楪哲子兰苏世.飘花落叶言子楪世苏兰哲$飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    public class C8272 implements InterfaceC3248 {
        @Override // com.google.gson.InterfaceC3248
        /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
        public final AbstractC3250 mo7334(C3252 c3252, C8242 c8242) {
            if (c8242.f22814 == Time.class) {
                return new C8271(0);
            }
            return null;
        }
    }

    private C8271() {
        this.f22898 = new SimpleDateFormat("hh:mm:ss a");
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo7335(C8240 c8240, Object obj) throws IOException {
        String str;
        Time time = (Time) obj;
        if (time == null) {
            c8240.m13760();
            return;
        }
        synchronized (this) {
            str = this.f22898.format((Date) time);
        }
        c8240.m13752(str);
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Object mo7336(C8241 c8241) throws IOException {
        Time time;
        if (c8241.m13768() == JsonToken.NULL) {
            c8241.m13773();
            return null;
        }
        String strM13769 = c8241.m13769();
        synchronized (this) {
            TimeZone timeZone = this.f22898.getTimeZone();
            try {
                try {
                    time = new Time(this.f22898.parse(strM13769).getTime());
                } catch (ParseException e) {
                    throw new JsonSyntaxException("Failed parsing '" + strM13769 + "' as SQL Time; at path " + c8241.m13787(true), e);
                }
            } finally {
                this.f22898.setTimeZone(timeZone);
            }
        }
        return time;
    }

    public /* synthetic */ C8271(int i) {
        this();
    }
}
