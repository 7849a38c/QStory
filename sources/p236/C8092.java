package p236;

import com.android.dx.io.Opcodes;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.AbstractC4338;
import kotlin.collections.AbstractC4344;
import p253.AbstractC8186;

/* JADX INFO: renamed from: 飘花落叶言楪兰世哲子苏.飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8092 implements Comparable {

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public static final C8092 f22340;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public static final C8092 f22341;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public static final C8092 f22342;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public static final C8092 f22343;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public static final C8092 f22344;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public static final C8092 f22345;

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
    public static final List f22346;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public static final C8092 f22347;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public static final C8092 f22348;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public static final C8092 f22349;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public static final C8092 f22350;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public static final C8092 f22351;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static final C8092 f22352;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public static final C8092 f22353;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public static final C8092 f22354;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public static final C8092 f22355;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public static final C8092 f22356;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final C8092 f22357;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final String f22358;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final int f22359;

    static {
        C8092 c8092 = new C8092(100, "Continue");
        f22357 = c8092;
        C8092 c80922 = new C8092(101, "Switching Protocols");
        f22352 = c80922;
        C8092 c80923 = new C8092(102, "Processing");
        C8092 c80924 = new C8092(200, "OK");
        f22351 = c80924;
        C8092 c80925 = new C8092(201, "Created");
        C8092 c80926 = new C8092(Opcodes.REM_FLOAT_2ADDR, "Accepted");
        C8092 c80927 = new C8092(Opcodes.ADD_DOUBLE_2ADDR, "Non-Authoritative Information");
        C8092 c80928 = new C8092(Opcodes.SUB_DOUBLE_2ADDR, "No Content");
        f22355 = c80928;
        C8092 c80929 = new C8092(Opcodes.MUL_DOUBLE_2ADDR, "Reset Content");
        C8092 c809210 = new C8092(Opcodes.DIV_DOUBLE_2ADDR, "Partial Content");
        C8092 c809211 = new C8092(Opcodes.REM_DOUBLE_2ADDR, "Multi-Status");
        C8092 c809212 = new C8092(300, "Multiple Choices");
        C8092 c809213 = new C8092(301, "Moved Permanently");
        C8092 c809214 = new C8092(302, "Found");
        C8092 c809215 = new C8092(303, "See Other");
        C8092 c809216 = new C8092(304, "Not Modified");
        f22356 = c809216;
        C8092 c809217 = new C8092(305, "Use Proxy");
        C8092 c809218 = new C8092(306, "Switch Proxy");
        C8092 c809219 = new C8092(307, "Temporary Redirect");
        C8092 c809220 = new C8092(308, "Permanent Redirect");
        C8092 c809221 = new C8092(400, "Bad Request");
        f22353 = c809221;
        C8092 c809222 = new C8092(401, "Unauthorized");
        C8092 c809223 = new C8092(402, "Payment Required");
        C8092 c809224 = new C8092(403, "Forbidden");
        f22354 = c809224;
        C8092 c809225 = new C8092(404, "Not Found");
        f22345 = c809225;
        C8092 c809226 = new C8092(405, "Method Not Allowed");
        f22344 = c809226;
        C8092 c809227 = new C8092(406, "Not Acceptable");
        f22343 = c809227;
        C8092 c809228 = new C8092(407, "Proxy Authentication Required");
        C8092 c809229 = new C8092(408, "Request Timeout");
        C8092 c809230 = new C8092(409, "Conflict");
        C8092 c809231 = new C8092(410, "Gone");
        f22342 = c809231;
        C8092 c809232 = new C8092(411, "Length Required");
        C8092 c809233 = new C8092(412, "Precondition Failed");
        f22341 = c809233;
        C8092 c809234 = new C8092(413, "Payload Too Large");
        f22340 = c809234;
        C8092 c809235 = new C8092(414, "Request-URI Too Long");
        C8092 c809236 = new C8092(415, "Unsupported Media Type");
        f22350 = c809236;
        C8092 c809237 = new C8092(416, "Requested Range Not Satisfiable");
        C8092 c809238 = new C8092(417, "Expectation Failed");
        f22349 = c809238;
        C8092 c809239 = new C8092(422, "Unprocessable Entity");
        C8092 c809240 = new C8092(423, "Locked");
        C8092 c809241 = new C8092(424, "Failed Dependency");
        C8092 c809242 = new C8092(425, "Too Early");
        C8092 c809243 = new C8092(426, "Upgrade Required");
        C8092 c809244 = new C8092(429, "Too Many Requests");
        C8092 c809245 = new C8092(431, "Request Header Fields Too Large");
        C8092 c809246 = new C8092(500, "Internal Server Error");
        f22348 = c809246;
        C8092 c809247 = new C8092(501, "Not Implemented");
        C8092 c809248 = new C8092(502, "Bad Gateway");
        C8092 c809249 = new C8092(503, "Service Unavailable");
        C8092 c809250 = new C8092(504, "Gateway Timeout");
        f22347 = c809250;
        List listM13658 = AbstractC8186.m13658(c8092, c80922, c80923, c80924, c80925, c80926, c80927, c80928, c80929, c809210, c809211, c809212, c809213, c809214, c809215, c809216, c809217, c809218, c809219, c809220, c809221, c809222, c809223, c809224, c809225, c809226, c809227, c809228, c809229, c809230, c809231, c809232, c809233, c809234, c809235, c809236, c809237, c809238, c809239, c809240, c809241, c809242, c809243, c809244, c809245, c809246, c809247, c809248, c809249, c809250, new C8092(505, "HTTP Version Not Supported"), new C8092(506, "Variant Also Negotiates"), new C8092(507, "Insufficient Storage"));
        f22346 = listM13658;
        int iM8779 = AbstractC4338.m8779(AbstractC4344.m8832(listM13658, 10));
        if (iM8779 < 16) {
            iM8779 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM8779);
        for (Object obj : listM13658) {
            linkedHashMap.put(Integer.valueOf(((C8092) obj).f22359), obj);
        }
    }

    public C8092(int i, String str) {
        str.getClass();
        this.f22359 = i;
        this.f22358 = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C8092 c8092 = (C8092) obj;
        c8092.getClass();
        return this.f22359 - c8092.f22359;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C8092) && ((C8092) obj).f22359 == this.f22359;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f22359);
    }

    public final String toString() {
        return this.f22359 + ' ' + this.f22358;
    }
}
