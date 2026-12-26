package sun.misc;

import java.lang.reflect.Field;

/**
 * Compile-time stub only.
 *
 * <p>Guava's decompiled {@code AbstractFuture} intrinsics
 * ({@code com.google.common.util.concurrent.O_0004/O_0011-O_0014}) reference
 * {@code sun.misc.Unsafe}, which is not part of the Android SDK
 * bootclasspath. This stub is compiled into
 * {@code app/libs/compile-stubs.jar} and declared {@code compileOnly}, so it
 * is never packaged into the APK; at runtime the Android system class is
 * used. Only the members actually referenced by the decompiled sources are
 * declared.
 */
public final class Unsafe {

    private static final Unsafe theUnsafe = new Unsafe();

    private Unsafe() {
    }

    public static Unsafe getUnsafe() {
        throw new UnsupportedOperationException("compile-time stub");
    }

    public long objectFieldOffset(Field field) {
        throw new UnsupportedOperationException("compile-time stub");
    }

    public boolean compareAndSwapObject(Object object, long offset,
                                        Object expected, Object update) {
        throw new UnsupportedOperationException("compile-time stub");
    }

    public Object getObject(Object object, long offset) {
        throw new UnsupportedOperationException("compile-time stub");
    }

    public void putObject(Object object, long offset, Object value) {
        throw new UnsupportedOperationException("compile-time stub");
    }
}
