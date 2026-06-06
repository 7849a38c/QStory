package io.modelcontextprotocol.kotlin.sdk.server;

import androidx.activity.compose.C0011;
import androidx.compose.foundation.C1030;
import androidx.compose.foundation.C1067;
import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import io.modelcontextprotocol.kotlin.sdk.shared.AbstractC4306;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AbstractC4395;
import p052.InterfaceC6539;
import p056.C6636;
import p056.C6637;
import p056.C6647;
import p056.C6661;
import p056.C6679;
import p056.C6694;
import p056.C6706;
import p056.C6710;
import p056.C6717;
import p056.C6757;
import p056.C6828;

/* JADX INFO: renamed from: io.modelcontextprotocol.kotlin.sdk.server.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4295 extends AbstractC4306 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final LinkedHashMap f12850;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final LinkedHashMap f12851;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final C0011 f12852;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final C6717 f12853;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final C6757 f12854;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final LinkedHashMap f12855;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final InterfaceC6539 f12856;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public C6694 f12857;

    public C4295(C6717 c6717, C4298 c4298) {
        super(c4298);
        this.f12853 = c6717;
        this.f12852 = new C0011(0);
        this.f12856 = new C0011(0);
        C6757 c6757 = c4298.f12858;
        this.f12854 = c6757;
        this.f12855 = new LinkedHashMap();
        this.f12851 = new LinkedHashMap();
        this.f12850 = new LinkedHashMap();
        AbstractC4294.f12849.mo9058(new C1030(this, 18));
        m8747(AbstractC4395.m8922(C6710.class), Method$Defined.Initialize, new Server$2(this, null));
        m8748(Method$Defined.NotificationsInitialized, new C1067(this, 19));
        if (c6757.f18199 != null) {
            m8747(AbstractC4395.m8922(C6637.class), Method$Defined.ToolsList, new Server$4(this, null));
            m8747(AbstractC4395.m8922(C6679.class), Method$Defined.ToolsCall, new Server$5(this, null));
        }
        if (c6757.f18201 != null) {
            m8747(AbstractC4395.m8922(C6661.class), Method$Defined.PromptsList, new Server$6(this, null));
            m8747(AbstractC4395.m8922(C6706.class), Method$Defined.PromptsGet, new Server$7(this, null));
        }
        if (c6757.f18200 != null) {
            m8747(AbstractC4395.m8922(C6636.class), Method$Defined.ResourcesList, new Server$8(this, null));
            m8747(AbstractC4395.m8922(C6828.class), Method$Defined.ResourcesRead, new Server$9(this, null));
            m8747(AbstractC4395.m8922(C6647.class), Method$Defined.ResourcesTemplatesList, new Server$10(this, null));
        }
    }
}
