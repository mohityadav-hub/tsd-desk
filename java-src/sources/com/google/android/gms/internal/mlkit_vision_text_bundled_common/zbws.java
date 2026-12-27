package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* loaded from: classes9.dex */
final class zbws {
    static final long zba;
    static final boolean zbb;
    private static final Unsafe zbc = zbg();
    private static final Class zbd;
    private static final boolean zbe;
    private static final zbwr zbf;
    private static final boolean zbg;
    private static final boolean zbh;

    static {
        boolean z;
        boolean z2;
        zbwr zbwrVar;
        int i = zbsm.zba;
        zbd = Memory.class;
        zbe = zbv(Long.TYPE);
        boolean zbv = zbv(Integer.TYPE);
        Unsafe unsafe = zbc;
        zbwr zbwrVar2 = null;
        if (unsafe != null) {
            if (zbe) {
                zbwrVar2 = new zbwq(unsafe);
            } else if (zbv) {
                zbwrVar2 = new zbwp(unsafe);
            }
        }
        zbf = zbwrVar2;
        zbwr zbwrVar3 = zbf;
        if (zbwrVar3 == null) {
            z = false;
        } else {
            try {
                Class<?> cls = zbwrVar3.zba.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                z = zbB() != null;
            } catch (Throwable th) {
                zbh(th);
                z = false;
            }
        }
        zbg = z;
        zbwr zbwrVar4 = zbf;
        if (zbwrVar4 == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls2 = zbwrVar4.zba.getClass();
                cls2.getMethod("objectFieldOffset", Field.class);
                cls2.getMethod("arrayBaseOffset", Class.class);
                cls2.getMethod("arrayIndexScale", Class.class);
                cls2.getMethod("getInt", Object.class, Long.TYPE);
                cls2.getMethod("putInt", Object.class, Long.TYPE, Integer.TYPE);
                cls2.getMethod("getLong", Object.class, Long.TYPE);
                cls2.getMethod("putLong", Object.class, Long.TYPE, Long.TYPE);
                cls2.getMethod("getObject", Object.class, Long.TYPE);
                cls2.getMethod("putObject", Object.class, Long.TYPE, Object.class);
                z2 = true;
            } catch (Throwable th2) {
                zbh(th2);
                z2 = false;
            }
        }
        zbh = z2;
        zba = zbz(byte[].class);
        zbz(boolean[].class);
        zbA(boolean[].class);
        zbz(int[].class);
        zbA(int[].class);
        zbz(long[].class);
        zbA(long[].class);
        zbz(float[].class);
        zbA(float[].class);
        zbz(double[].class);
        zbA(double[].class);
        zbz(Object[].class);
        zbA(Object[].class);
        Field zbB = zbB();
        if (zbB != null && (zbwrVar = zbf) != null) {
            zbwrVar.zba.objectFieldOffset(zbB);
        }
        zbb = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private zbws() {
    }

    private static int zbA(Class cls) {
        if (zbh) {
            return zbf.zba.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field zbB() {
        int i = zbsm.zba;
        Field zbC = zbC(Buffer.class, "effectiveDirectAddress");
        if (zbC != null) {
            return zbC;
        }
        Field zbC2 = zbC(Buffer.class, "address");
        if (zbC2 == null || zbC2.getType() != Long.TYPE) {
            return null;
        }
        return zbC2;
    }

    private static Field zbC(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable th) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zbD(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int i = zbf.zba.getInt(obj, j2);
        int i2 = ((~((int) j)) & 3) << 3;
        zbf.zba.putInt(obj, j2, ((255 & b) << i2) | (i & (~(255 << i2))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zbE(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        zbf.zba.putInt(obj, j2, ((255 & b) << i) | (zbf.zba.getInt(obj, j2) & (~(255 << i))));
    }

    static double zba(Object obj, long j) {
        return zbf.zba(obj, j);
    }

    static float zbb(Object obj, long j) {
        return zbf.zbb(obj, j);
    }

    static int zbc(Object obj, long j) {
        return zbf.zba.getInt(obj, j);
    }

    static long zbd(Object obj, long j) {
        return zbf.zba.getLong(obj, j);
    }

    static Object zbe(Class cls) {
        try {
            return zbc.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    static Object zbf(Object obj, long j) {
        return zbf.zba.getObject(obj, j);
    }

    static Unsafe zbg() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zbwo());
        } catch (Throwable th) {
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void zbh(Throwable th) {
        Logger.getLogger(zbws.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static void zbm(Object obj, long j, boolean z) {
        zbf.zbc(obj, j, z);
    }

    static void zbn(byte[] bArr, long j, byte b) {
        zbf.zbd(bArr, zba + j, b);
    }

    static void zbo(Object obj, long j, double d) {
        zbf.zbe(obj, j, d);
    }

    static void zbp(Object obj, long j, float f) {
        zbf.zbf(obj, j, f);
    }

    static void zbq(Object obj, long j, int i) {
        zbf.zba.putInt(obj, j, i);
    }

    static void zbr(Object obj, long j, long j2) {
        zbf.zba.putLong(obj, j, j2);
    }

    static void zbs(Object obj, long j, Object obj2) {
        zbf.zba.putObject(obj, j, obj2);
    }

    static /* bridge */ /* synthetic */ boolean zbt(Object obj, long j) {
        return ((byte) ((zbf.zba.getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean zbu(Object obj, long j) {
        return ((byte) ((zbf.zba.getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean zbv(Class cls) {
        int i = zbsm.zba;
        try {
            Class cls2 = zbd;
            cls2.getMethod("peekLong", cls, Boolean.TYPE);
            cls2.getMethod("pokeLong", cls, Long.TYPE, Boolean.TYPE);
            cls2.getMethod("pokeInt", cls, Integer.TYPE, Boolean.TYPE);
            cls2.getMethod("peekInt", cls, Boolean.TYPE);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, Integer.TYPE, Integer.TYPE);
            cls2.getMethod("peekByteArray", cls, byte[].class, Integer.TYPE, Integer.TYPE);
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    static boolean zbw(Object obj, long j) {
        return zbf.zbg(obj, j);
    }

    static boolean zbx() {
        return zbh;
    }

    static boolean zby() {
        return zbg;
    }

    private static int zbz(Class cls) {
        if (zbh) {
            return zbf.zba.arrayBaseOffset(cls);
        }
        return -1;
    }
}
