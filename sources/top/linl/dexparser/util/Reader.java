package top.linl.dexparser.util;

import java.io.IOException;
import java.io.InputStream;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class Reader {
    private final InputStream inputStream;

    public Reader(InputStream inputStream) {
        this.inputStream = inputStream;
    }

    public void close() throws IOException {
        this.inputStream.close();
    }

    public byte[] read(int i) throws IOException {
        byte[] bArr = new byte[i];
        if (this.inputStream.read(bArr) != -1) {
            return bArr;
        }
        C5880.m11229("read -1");
        return null;
    }
}
