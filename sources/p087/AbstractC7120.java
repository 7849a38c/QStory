package p087;

import java.util.Map;
import kotlin.C5172;
import kotlin.C5174;
import kotlin.C5175;
import kotlin.C5176;
import kotlin.C5177;
import kotlin.C5178;
import kotlin.C5179;
import kotlin.C5180;
import kotlin.C5181;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.AbstractC4395;
import kotlin.jvm.internal.C4396;
import kotlin.reflect.InterfaceC5092;
import kotlin.time.C5156;
import kotlin.time.Instant;
import kotlin.uuid.Uuid;
import p305.C8628;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子苏世兰哲楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7120 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final Map f19065;

    static {
        MapBuilder mapBuilder = new MapBuilder();
        C4396 c4396 = AbstractC4395.f12971;
        mapBuilder.put(c4396.mo8927(String.class), C7131.f19093);
        mapBuilder.put(c4396.mo8927(Character.TYPE), C7112.f19057);
        mapBuilder.put(c4396.mo8927(char[].class), C7108.f19050);
        mapBuilder.put(c4396.mo8927(Double.TYPE), C7102.f19037);
        mapBuilder.put(c4396.mo8927(double[].class), C7103.f19038);
        mapBuilder.put(c4396.mo8927(Float.TYPE), C7076.f18996);
        mapBuilder.put(c4396.mo8927(float[].class), C7077.f18997);
        mapBuilder.put(c4396.mo8927(Long.TYPE), C7068.f18980);
        mapBuilder.put(c4396.mo8927(long[].class), C7067.f18978);
        mapBuilder.put(c4396.mo8927(C5178.class), C7093.f19023);
        mapBuilder.put(c4396.mo8927(Integer.TYPE), C7079.f19001);
        mapBuilder.put(c4396.mo8927(int[].class), C7080.f19002);
        mapBuilder.put(c4396.mo8927(C5180.class), C7094.f19025);
        mapBuilder.put(c4396.mo8927(Short.TYPE), C7130.f19091);
        mapBuilder.put(c4396.mo8927(short[].class), C7134.f19094);
        mapBuilder.put(c4396.mo8927(C5172.class), C7089.f19017);
        mapBuilder.put(c4396.mo8927(Byte.TYPE), C7118.f19063);
        mapBuilder.put(c4396.mo8927(byte[].class), C7114.f19058);
        mapBuilder.put(c4396.mo8927(C5177.class), C7128.f19088);
        mapBuilder.put(c4396.mo8927(Boolean.TYPE), C7096.f19029);
        mapBuilder.put(c4396.mo8927(boolean[].class), C7097.f19030);
        mapBuilder.put(c4396.mo8927(C5175.class), C7088.f19014);
        mapBuilder.put(c4396.mo8927(Void.class), C7139.f19105);
        try {
            InterfaceC5092 interfaceC5092Mo8927 = c4396.mo8927(C5156.class);
            C8628 c8628 = C5156.f14712;
            mapBuilder.put(interfaceC5092Mo8927, C7106.f19044);
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        try {
            mapBuilder.put(AbstractC4395.f12971.mo8927(C5179.class), C7092.f19021);
        } catch (ClassNotFoundException | NoClassDefFoundError unused2) {
        }
        try {
            mapBuilder.put(AbstractC4395.f12971.mo8927(C5181.class), C7090.f19018);
        } catch (ClassNotFoundException | NoClassDefFoundError unused3) {
        }
        try {
            mapBuilder.put(AbstractC4395.f12971.mo8927(C5174.class), C7086.f19011);
        } catch (ClassNotFoundException | NoClassDefFoundError unused4) {
        }
        try {
            mapBuilder.put(AbstractC4395.f12971.mo8927(C5176.class), C7129.f19089);
        } catch (ClassNotFoundException | NoClassDefFoundError unused5) {
        }
        try {
            InterfaceC5092 interfaceC5092Mo89272 = AbstractC4395.f12971.mo8927(Uuid.class);
            Uuid.Companion.getClass();
            mapBuilder.put(interfaceC5092Mo89272, C7085.f19010);
        } catch (ClassNotFoundException | NoClassDefFoundError unused6) {
        }
        try {
            InterfaceC5092 interfaceC5092Mo89273 = AbstractC4395.f12971.mo8927(Instant.class);
            Instant.Companion.getClass();
            mapBuilder.put(interfaceC5092Mo89273, C7082.f19006);
        } catch (ClassNotFoundException | NoClassDefFoundError unused7) {
        }
        f19065 = mapBuilder.build();
    }
}
