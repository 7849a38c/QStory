package p056;

import io.modelcontextprotocol.kotlin.sdk.CreateMessageRequest$IncludeContext;
import io.modelcontextprotocol.kotlin.sdk.ErrorCode$Defined;
import io.modelcontextprotocol.kotlin.sdk.LoggingLevel;
import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import io.modelcontextprotocol.kotlin.sdk.Role;
import java.lang.annotation.Annotation;
import p052.InterfaceC6539;
import p087.C7073;
import p087.C7099;
import p087.C7131;
import p087.C7142;
import p088.C7150;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6627 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f18021;

    public /* synthetic */ C6627(int i) {
        this.f18021 = i;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        switch (this.f18021) {
            case 0:
                return CreateMessageRequest$IncludeContext.Companion.serializer();
            case 1:
                return new C7099(C7131.f19093, 0);
            case 2:
                return CreateMessageRequest$IncludeContext._init_$_anonymous_();
            case 3:
                return Role.Companion.serializer();
            case 4:
                return ErrorCode$Defined._init_$_anonymous_();
            case 5:
                C7131 c7131 = C7131.f19093;
                return new C7073(c7131, c7131, 1);
            case 6:
                return new C7099(C6733.f18168, 0);
            case 7:
                return new C6831();
            case 8:
                return new C6831();
            case 9:
                return new C7099(C6749.f18185, 0);
            case 10:
                return new C7099(C6795.f18241, 0);
            case 11:
                return new C7099(C6790.f18238, 0);
            case 12:
                return new C7099(C6764.f18209, 0);
            case 13:
                return new C7099(C6575.f17955, 0);
            case 14:
                return LoggingLevel._init_$_anonymous_();
            case 15:
                return LoggingLevel.Companion.serializer();
            case 16:
                return LoggingLevel.Companion.serializer();
            case 17:
                return Method$Defined._init_$_anonymous_();
            case 18:
                return new C7099(C6811.f18259, 0);
            case 19:
                return new C6831();
            case 20:
                return new C7099(C6746.f18180, 0);
            case 21:
                return Role.Companion.serializer();
            case 22:
                return new C7099(C6775.f18219, 0);
            case 23:
                return Role._init_$_anonymous_();
            case 24:
                return Role.Companion.serializer();
            case 25:
                return new C7142("io.modelcontextprotocol.kotlin.sdk.StopReason.EndTurn", C6762.INSTANCE, new Annotation[0]);
            case 26:
                return new C7142("io.modelcontextprotocol.kotlin.sdk.StopReason.MaxTokens", C6761.INSTANCE, new Annotation[0]);
            case 27:
                return new C7142("io.modelcontextprotocol.kotlin.sdk.StopReason.StopSequence", C6579.INSTANCE, new Annotation[0]);
            case 28:
                return new C7099(C7131.f19093, 0);
            default:
                return C7150.f19121;
        }
    }
}
