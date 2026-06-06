package p228;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p222.AbstractC7979;
import p227.C8003;
import p286.C8393;
import p286.InterfaceC8392;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪世子哲兰苏.飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8013 implements InterfaceC8029, InterfaceC8392 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final C8013 f22144 = new C8013(0);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22145;

    public /* synthetic */ C8013(int i) {
        this.f22145 = i;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static ByteArrayInputStream m13464(String str) {
        if (!str.startsWith("data:image")) {
            C5880.m11230("Not a valid image data URL.");
            return null;
        }
        int iIndexOf = str.indexOf(44);
        if (iIndexOf == -1) {
            C5880.m11230("Missing comma in data URL.");
            return null;
        }
        if (str.substring(0, iIndexOf).endsWith(";base64")) {
            return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
        }
        C5880.m11230("Not a base64 image data URL.");
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public Class m13465() {
        switch (this.f22145) {
            case 1:
                return ByteBuffer.class;
            case 3:
                return InputStream.class;
            case 8:
                return ParcelFileDescriptor.class;
            default:
                return InputStream.class;
        }
    }

    @Override // p286.InterfaceC8392
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public boolean mo298(Object obj, File file, C8393 c8393) throws Throwable {
        try {
            AbstractC7979.m13423((ByteBuffer) obj, file);
            return true;
        } catch (IOException e) {
            if (!Log.isLoggable("ByteBufferEncoder", 3)) {
                return false;
            }
            Log.d("ByteBufferEncoder", "Failed to write data", e);
            return false;
        }
    }

    @Override // p228.InterfaceC8029
    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲 */
    public InterfaceC8028 mo316(C8022 c8022) {
        int i = 0;
        int i2 = 1;
        switch (this.f22145) {
            case 0:
                return C8012.f22142;
            case 2:
                return new C8017(new C8013(i2), i);
            case 4:
                return new C8017(new C8013(3), i);
            case 6:
                return new C8012(i2);
            case 11:
                return new C8003(c8022.m13471(Uri.class, AssetFileDescriptor.class), 1);
            case 12:
                return new C8003(c8022.m13471(Uri.class, ParcelFileDescriptor.class), 1);
            case 13:
                return new C8003(c8022.m13471(Uri.class, InputStream.class), 1);
            default:
                return new C8009(c8022.m13471(C8032.class, InputStream.class));
        }
    }
}
