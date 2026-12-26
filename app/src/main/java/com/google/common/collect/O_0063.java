package com.google.common.collect;

import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0063 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final Collector f3458O_0001 = Collector.of(new androidx.emoji2.text.flatbuffer.O_0002(1), new O_0070(1), new O_0084(1), new O_0075(1), new Collector.Characteristics[0]);

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final Collector f3459O_0002 = Collector.of(new androidx.emoji2.text.flatbuffer.O_0002(3), new O_0070(2), new O_0084(2), new O_0075(2), new Collector.Characteristics[0]);

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final Collector f3460O_0003 = Collector.of(new androidx.emoji2.text.flatbuffer.O_0002(2), new O_0070(0), new O_0084(0), new O_0075(0), new Collector.Characteristics[0]);

    public static Collector O_0001(Function function, ToIntFunction toIntFunction) {
        function.getClass();
        toIntFunction.getClass();
        return Collector.of(new androidx.emoji2.text.flatbuffer.O_0002(4), new O_0071(function, toIntFunction, 5), new O_0084(3), new O_0075(4), new Collector.Characteristics[0]);
    }
}
