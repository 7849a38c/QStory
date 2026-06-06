package lin.xposed.hook.javaplugin.util;

import android.util.Log;
import com.android.dx.io.Opcodes;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import p032.AbstractC6313;
import p032.AbstractC6314;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class PluginMessageTool {
    private static String bytes2HexStr(byte[] bArr) {
        return (String) XposedHelpers.callStaticMethod(AbstractC6314.m11833(AbstractC3056.m6668(-3540437535750901427L)), AbstractC3056.m6668(-3540437385427046067L), new Class[]{byte[].class}, new Object[]{bArr});
    }

    public static String getAudioUrl(String str, Object obj) {
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(100);
            byteBufferAllocate.put(hexStr2Bytes(AbstractC3056.m6668(-3540435409742089907L)));
            byteBufferAllocate.put(int2Bytes(new BigInteger(str).intValue()));
            byteBufferAllocate.put(hexStr2Bytes(AbstractC3056.m6668(-3540435242238365363L)));
            byteBufferAllocate.put(((String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540435237943398067L), obj)).getBytes());
            byteBufferAllocate.put(hexStr2Bytes(AbstractC3056.m6668(-3540435199288692403L)));
            byteBufferAllocate.put(int2Bytes((int) (System.currentTimeMillis() / 1000)));
            byteBufferAllocate.put(hexStr2Bytes(AbstractC3056.m6668(-3540435160633986739L)));
            byteBufferAllocate.flip();
            return String.format(AbstractC3056.m6668(-3540435422626991795L) + AbstractC6313.m11826(Integer.TYPE, AbstractC3056.m6668(-3540436234375810739L), obj), bytes2HexStr(byteBufferAllocate.array()));
        } catch (Exception e) {
            Log.d(AbstractC3056.m6668(-3540436174246268595L), String.valueOf(e));
            return AbstractC3056.m6668(-3540498958078201523L);
        }
    }

    public static String getVideoUrl(String str, Object obj) {
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(256);
            byteBufferAllocate.put(hexStr2Bytes(AbstractC3056.m6668(-3540436148476464819L)));
            byteBufferAllocate.put(int2Bytes(new BigInteger(str).intValue()));
            byteBufferAllocate.put(hexStr2Bytes(AbstractC3056.m6668(-3540435972382805683L)));
            byteBufferAllocate.put(((String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540435237943398067L), obj)).getBytes());
            byteBufferAllocate.put(hexStr2Bytes(AbstractC3056.m6668(-3540435199288692403L)));
            long jCurrentTimeMillis = System.currentTimeMillis();
            byteBufferAllocate.put(int2Bytes((int) (jCurrentTimeMillis / 1000)));
            byteBufferAllocate.put(hexStr2Bytes(AbstractC3056.m6668(-3540434293050592947L)));
            byteBufferAllocate.flip();
            return String.format(AbstractC3056.m6668(-3540434331705298611L) + jCurrentTimeMillis + AbstractC3056.m6668(-3540437582995541683L), bytes2HexStr(byteBufferAllocate.array()));
        } catch (Exception e) {
            Log.d(AbstractC3056.m6668(-3540437561520705203L), String.valueOf(e));
            return AbstractC3056.m6668(-3540498958078201523L);
        }
    }

    private static byte[] hexStr2Bytes(String str) {
        return (byte[]) XposedHelpers.callStaticMethod(AbstractC6314.m11833(AbstractC3056.m6668(-3540437535750901427L)), AbstractC3056.m6668(-3540437879348285107L), new Class[]{String.class}, new Object[]{str});
    }

    private static byte[] int2Bytes(int i) {
        byte[] bArr = new byte[4];
        int i2 = 0;
        while (i2 < 4) {
            int i3 = i2 + 1;
            bArr[i2] = (byte) ((i >> (32 - (i3 * 8))) & Opcodes.CONST_METHOD_TYPE);
            i2 = i3;
        }
        return bArr;
    }
}
