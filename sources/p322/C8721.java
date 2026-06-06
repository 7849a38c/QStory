package p322;

import com.bumptech.glide.AbstractC3056;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import p394.C9128;

/* JADX INFO: renamed from: 飘花落叶言苏世兰子楪哲.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8721 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C8721 f24588;

    static {
        AbstractC3056.m6668(-3540554376041221811L);
        AbstractC3056.m6668(-3540554320206646963L);
        f24588 = new C8721();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static Class m14398() {
        C9128 c9128 = new C9128();
        c9128.m14696(AbstractC3056.m6668(-3540554839897689779L), AbstractC3056.m6668(-3540553048896327347L));
        c9128.f25544 = AbstractC3056.m6668(-3540463211065396915L);
        Class clsM14698 = c9128.m14698();
        AbstractC3056.m6668(-3540660693661666995L);
        clsM14698.getClass();
        return clsM14698;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static byte[] m14399(byte[] bArr) {
        AbstractC3056.m6668(-3540554483415404211L);
        bArr.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length + 4);
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeInt(bArr.length + 4);
                dataOutputStream.write(bArr);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                dataOutputStream.close();
                byteArrayOutputStream.close();
                AbstractC3056.m6668(-3540554461940567731L);
                byteArray.getClass();
                return byteArray;
            } finally {
            }
        } finally {
        }
    }
}
