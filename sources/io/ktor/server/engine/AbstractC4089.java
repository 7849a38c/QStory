package io.ktor.server.engine;

import androidx.appcompat.app.C0109;
import io.ktor.server.application.AbstractC4053;
import io.ktor.server.application.AbstractC4059;
import io.ktor.server.application.DuplicatePluginException;
import io.ktor.server.response.C4134;
import io.ktor.util.C4208;
import io.ktor.util.pipeline.InvalidPhaseException;
import java.util.Map;
import java.util.TimeZone;
import kotlinx.coroutines.AbstractC5398;
import kotlinx.coroutines.C5437;
import p230.C8044;
import p230.C8048;
import p243.AbstractC8145;
import p252.C8184;

/* JADX INFO: renamed from: io.ktor.server.engine.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4089 implements InterfaceC4093 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C5437 f12424;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C4102 f12425;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8044 f12426;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C4091 f12427;

    public AbstractC4089(C4091 c4091, C8044 c8044, boolean z) throws InvalidPhaseException, DuplicatePluginException {
        C8048 c8048 = c4091.f12432;
        c8048.getClass();
        C4102 c4102 = new C4102(z);
        C8048 c8048M13501 = c8048.m13501("ktor.deployment.shutdown.url");
        int i = 0;
        if (c8048M13501 != null) {
            Object obj = ((Map) c8048M13501.f22225).get((String) c8048M13501.f22224);
            obj.getClass();
            AbstractC4053.m8466(c4102, C4099.f12444, new C8184((String) obj, i));
        }
        c4102.m8589(C4102.f12463, new DefaultEnginePipelineKt$defaultEnginePipeline$1(null));
        c8044.getClass();
        this.f12427 = c4091;
        this.f12426 = c8044;
        this.f12425 = c4102;
        this.f12424 = AbstractC5398.m10486();
        C0109 c0109 = new C0109();
        c0109.f323 = true;
        TimeZone timeZone = AbstractC8145.f22474;
        c0109.f322 = System.currentTimeMillis();
        C4208 c4208 = AbstractC4107.f12474;
        C4134 c4134 = c4102.f12465;
        c4134.getClass();
        c4134.m8589(C4134.f12525, new BaseApplicationResponse$Companion$setupSendPipeline$1(null));
        c8044.m13492(AbstractC4059.f12354, new C4090(c0109, i, c4102));
        c8044.m13492(AbstractC4059.f12353, new C4090(c0109, 1, c4091));
    }
}
