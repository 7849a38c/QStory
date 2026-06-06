package p278;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: renamed from: 飘花落叶言楪子世兰哲苏.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8360 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final boolean f23065;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final boolean f23066;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final boolean f23067;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean f23068;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f23069;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final boolean f23070;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final boolean f23071;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final boolean f23072;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public DateTimeFormatter f23073;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final boolean f23074;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final boolean f23075;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final boolean f23076;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final boolean f23077;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final Locale f23078;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final boolean f23079;

    public AbstractC8360(String str, Locale locale) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        str = str != null ? str.replace("aa", "a") : str;
        this.f23069 = str;
        this.f23078 = locale;
        this.f23077 = "yyyyMMddHHmmss".equals(str);
        this.f23079 = "yyyy-MM-dd HH:mm:ss".equals(str);
        this.f23076 = "yyyy-MM-dd HH:mm".equals(str);
        this.f23071 = "yyyy-MM-dd".equals(str);
        this.f23070 = "yyyyMMdd".equals(str);
        this.f23072 = "yyyy-MM-dd'T'HH:mm:ssXXX".equals(str);
        boolean z5 = false;
        if (str != null) {
            z2 = true;
            switch (str) {
                case "millis":
                    z = false;
                    z3 = false;
                    break;
                case "unixtime":
                    z = false;
                    z3 = false;
                    z4 = false;
                    z5 = true;
                    z2 = z4;
                    break;
                case "iso8601":
                    z3 = false;
                    z4 = false;
                    z = true;
                    z2 = z4;
                    break;
                default:
                    boolean z6 = str.indexOf(100) != -1;
                    if (str.indexOf(72) == -1 && str.indexOf(104) == -1 && str.indexOf(75) == -1 && str.indexOf(107) == -1) {
                        z2 = false;
                    }
                    z3 = z6;
                    z4 = z2;
                    z = false;
                    z2 = false;
                    break;
            }
            this.f23068 = z5;
            this.f23067 = z2;
            this.f23066 = z;
            this.f23065 = z3;
            this.f23075 = z4;
            this.f23074 = "yyyyMMddHHmmssSSSZ".equals(str);
        }
        z = false;
        z2 = false;
        z3 = false;
        z4 = z3;
        this.f23068 = z5;
        this.f23067 = z2;
        this.f23066 = z;
        this.f23065 = z3;
        this.f23075 = z4;
        this.f23074 = "yyyyMMddHHmmssSSSZ".equals(str);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public final DateTimeFormatter m13849() {
        String str = this.f23069;
        if (str == null || this.f23067 || this.f23066 || this.f23068) {
            return null;
        }
        DateTimeFormatter dateTimeFormatter = this.f23073;
        Locale locale = this.f23078;
        if (dateTimeFormatter != null && (locale == null || (locale != null && locale.equals(null)))) {
            return this.f23073;
        }
        if (locale == null) {
            DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(str);
            this.f23073 = dateTimeFormatterOfPattern;
            return dateTimeFormatterOfPattern;
        }
        DateTimeFormatter dateTimeFormatterOfPattern2 = DateTimeFormatter.ofPattern(str, locale);
        this.f23073 = dateTimeFormatterOfPattern2;
        return dateTimeFormatterOfPattern2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public final DateTimeFormatter m13850() {
        String str;
        if (this.f23073 == null && (str = this.f23069) != null && !this.f23067 && !this.f23066 && !this.f23068) {
            Locale locale = this.f23078;
            if (locale == null) {
                this.f23073 = DateTimeFormatter.ofPattern(str);
            } else {
                this.f23073 = DateTimeFormatter.ofPattern(str, locale);
            }
        }
        return this.f23073;
    }
}
