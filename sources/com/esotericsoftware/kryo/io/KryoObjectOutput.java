package com.esotericsoftware.kryo.io;

import com.esotericsoftware.kryo.Kryo;
import java.io.ObjectOutput;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class KryoObjectOutput extends KryoDataOutput implements ObjectOutput {
    private final Kryo kryo;

    public KryoObjectOutput(Kryo kryo, Output output) {
        super(output);
        this.kryo = kryo;
    }

    @Override // com.esotericsoftware.kryo.io.KryoDataOutput, java.lang.AutoCloseable
    public void close() {
        this.output.close();
    }

    @Override // java.io.ObjectOutput
    public void flush() {
        this.output.flush();
    }

    @Override // java.io.ObjectOutput
    public void writeObject(Object obj) {
        this.kryo.writeClassAndObject(this.output, obj);
    }
}
