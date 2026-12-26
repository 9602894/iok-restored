package p_0015;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class O_0050 implements p_0004.O_0010 {

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public static final p_0032.O_0013 f388O_0012 = new p_0032.O_0013(50);

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0016.O_0008 f389O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0004.O_0010 f390O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final p_0004.O_0010 f391O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final int f392O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final int f393O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final Class f394O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final p_0004.O_0013 f395O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final p_0004.O_0016 f396O_0007;

    public O_0050(p_0016.O_0008 o_0008, p_0004.O_0010 o_0010, p_0004.O_0010 o_00102, int i, int i2, p_0004.O_0016 o_0016, Class cls, p_0004.O_0013 o_0013) {
        this.f389O_0002 = o_0008;
        this.f390O_0003 = o_0010;
        this.f391O_0006 = o_00102;
        this.f392O_0005 = i;
        this.f393O_0009 = i2;
        this.f396O_0007 = o_0016;
        this.f394O_0008 = cls;
        this.f395O_0010 = o_0013;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p_0004.O_0010
    public final void O_0001(MessageDigest messageDigest) {
        Object objO_0009;
        p_0016.O_0008 o_0008 = this.f389O_0002;
        synchronized (o_0008) {
            p_0016.O_0009 o_0009 = o_0008.f417O_0002;
            p_0016.O_0007 o_0007O_0006 = (p_0016.O_0007) ((ArrayDeque) o_0009.f406O_0001).poll();
            if (o_0007O_0006 == null) {
                o_0007O_0006 = o_0009.O_0006();
            }
            p_0016.O_0005 o_0005 = (p_0016.O_0005) o_0007O_0006;
            o_0005.f413O_0002 = 8;
            o_0005.f414O_0003 = byte[].class;
            objO_0009 = o_0008.O_0009(o_0005, byte[].class);
        }
        byte[] bArr = (byte[]) objO_0009;
        ByteBuffer.wrap(bArr).putInt(this.f392O_0005).putInt(this.f393O_0009).array();
        this.f391O_0006.O_0001(messageDigest);
        this.f390O_0003.O_0001(messageDigest);
        messageDigest.update(bArr);
        p_0004.O_0016 o_0016 = this.f396O_0007;
        if (o_0016 != null) {
            o_0016.O_0001(messageDigest);
        }
        this.f395O_0010.O_0001(messageDigest);
        p_0032.O_0013 o_0013 = f388O_0012;
        Class cls = this.f394O_0008;
        byte[] bytes = (byte[]) o_0013.O_0001(cls);
        if (bytes == null) {
            bytes = cls.getName().getBytes(p_0004.O_0010.f189O_0001);
            o_0013.O_0006(cls, bytes);
        }
        messageDigest.update(bytes);
        this.f389O_0002.O_0010(bArr);
    }

    @Override // p_0004.O_0010
    public final boolean equals(Object obj) {
        if (!(obj instanceof O_0050)) {
            return false;
        }
        O_0050 o_0050 = (O_0050) obj;
        return this.f393O_0009 == o_0050.f393O_0009 && this.f392O_0005 == o_0050.f392O_0005 && p_0032.O_0016.O_0002(this.f396O_0007, o_0050.f396O_0007) && this.f394O_0008.equals(o_0050.f394O_0008) && this.f390O_0003.equals(o_0050.f390O_0003) && this.f391O_0006.equals(o_0050.f391O_0006) && this.f395O_0010.equals(o_0050.f395O_0010);
    }

    @Override // p_0004.O_0010
    public final int hashCode() {
        int iHashCode = ((((this.f391O_0006.hashCode() + (this.f390O_0003.hashCode() * 31)) * 31) + this.f392O_0005) * 31) + this.f393O_0009;
        p_0004.O_0016 o_0016 = this.f396O_0007;
        if (o_0016 != null) {
            iHashCode = (iHashCode * 31) + o_0016.hashCode();
        }
        return this.f395O_0010.f201O_0002.hashCode() + ((this.f394O_0008.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f390O_0003 + ", signature=" + this.f391O_0006 + ", width=" + this.f392O_0005 + ", height=" + this.f393O_0009 + ", decodedResourceClass=" + this.f394O_0008 + ", transformation='" + this.f396O_0007 + "', options=" + this.f395O_0010 + '}';
    }
}
