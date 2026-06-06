package p348;

import com.alibaba.fastjson2.JSONObject;
import kotlin.Metadata;
import p331.C8795;
import p331.C8796;
import p384.InterfaceC9064;
import p384.InterfaceC9075;
import retrofit2.InterfaceC5777;
import top.suzhelan.qstory.entity.QSResult;

/* JADX INFO: renamed from: 飘花落叶言苏哲子兰世楪.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\u0004H'¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\u0004H'¢\u0006\u0004\b\f\u0010\u000bJ%\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u000e\u0010\bJ\u001b\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00050\u0004H'¢\u0006\u0004\b\u0010\u0010\u000b¨\u0006\u0011À\u0006\u0003"}, d2 = {"L飘花落叶言苏哲子兰世楪/飘花落叶言子楪世兰哲苏;", "", "Lcom/alibaba/fastjson2/JSONObject;", "param", "Lretrofit2/飘花落叶言子楪世兰苏哲;", "Ltop/suzhelan/qstory/entity/QSResult;", "L飘花落叶言苏世子兰哲楪/飘花落叶言子楪世苏哲兰;", "飘花落叶言子楪世兰苏哲", "(Lcom/alibaba/fastjson2/JSONObject;)Lretrofit2/飘花落叶言子楪世兰苏哲;", "L飘花落叶言苏世子兰哲楪/飘花落叶言子楪世苏兰哲;", "飘花落叶言子楪世哲兰苏", "()Lretrofit2/飘花落叶言子楪世兰苏哲;", "飘花落叶言子楪世苏兰哲", "", "飘花落叶言子楪世苏哲兰", "", "飘花落叶言子楪世哲苏兰", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public interface InterfaceC8855 {
    @InterfaceC9075("/user-v2/doLogin")
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    InterfaceC5777<QSResult<C8796>> m14488(@InterfaceC9064 JSONObject param);

    @InterfaceC9075("/user-v2/info")
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    InterfaceC5777<QSResult<C8795>> m14489();

    @InterfaceC9075("/user-v2/isLogin")
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    InterfaceC5777<QSResult<Boolean>> m14490();

    @InterfaceC9075("/user-v2/refreshUserInfo")
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    InterfaceC5777<QSResult<C8795>> m14491();

    @InterfaceC9075("/user-v2/commitLoginInfo")
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    InterfaceC5777<QSResult<String>> m14492(@InterfaceC9064 JSONObject param);
}
