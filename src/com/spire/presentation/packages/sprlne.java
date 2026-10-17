/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbcq;
import com.spire.presentation.packages.sprewe;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprqle;
import com.spire.presentation.packages.sprsmaa;
import com.spire.presentation.packages.sprtve;
import com.spire.presentation.packages.spryle;
import com.spire.presentation.packages.spryne;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.Provider;
import java.security.SecureRandom;
import java.util.Random;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class sprlne
extends SecureRandom {
    private static final boolean spr_u00B6_;
    private static final boolean spr_u201C_;
    private static final boolean spr_u2018_;
    private static BigInteger spr_u2020_;
    private static BigInteger spr_u2026_;
    private static BigInteger spr_u203C_;
    private int spr_u201D_;
    private byte[] spr_u2031_;

    public static /* synthetic */ byte[] spr_u2525__u222C_(int arg0, byte[] arg1) {
        return sprlne.spr_u2447__u222C_(arg0, arg1);
    }

    private static /* synthetic */ spryne[] spr_u2120__u222C_(byte[][] arg0) {
        int n;
        spryne[] spryneArray = new spryne[arg0.length];
        int n2 = n = 0;
        while (n2 != arg0.length) {
            int n3 = n;
            spryne spryne2 = new spryne(arg0[n]);
            spryneArray[n3] = spryne2;
            n2 = ++n;
        }
        return spryneArray;
    }

    public sprlne(byte[] arg0) {
this(new sprtve[]{new spryne(arg0)});
    }

    @Override
    public long nextLong() {
        long l = 0L;
        l = 0L | (long)this.spr_u2531__uFE34_() << 56;
        l |= (long)this.spr_u2531__uFE34_() << 48;
        l |= (long)this.spr_u2531__uFE34_() << 40;
        l |= (long)this.spr_u2531__uFE34_() << 32;
        l |= (long)this.spr_u2531__uFE34_() << 24;
        l |= (long)this.spr_u2531__uFE34_() << 16;
        l |= (long)this.spr_u2531__uFE34_() << 8;
        return l |= (long)this.spr_u2531__uFE34_();
    }

    public sprlne(sprtve[] arg0) {
        super(null, (Provider)new sprqle());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (spr_u00B6_) {
            if (spr_u2018_) {
                int n;
                int n2 = n = 0;
                while (n2 != arg0.length) {
                    try {
                        if (arg0[n] instanceof sprewe) {
                            int n3;
                            byte[] byArray = arg0[n].spr_u2031_;
                            int n4 = arg0[n].spr_u2031_.length - byArray.length % 4;
                            int n5 = n3 = byArray.length - n4 - 1;
                            while (n5 >= 0) {
                                byteArrayOutputStream.write(byArray[n3--]);
                                n5 = n3;
                            }
                            int n6 = n3 = byArray.length - n4;
                            while (n6 < byArray.length) {
                                int n7 = n3;
                                byteArrayOutputStream.write(byArray, n7, 4);
                                n6 = n3 += 4;
                            }
                        } else {
                            byteArrayOutputStream.write(arg0[n].spr_u2031_);
                        }
                    }
                    catch (IOException iOException) {
                        throw new IllegalArgumentException(sprbcq.spr_u2156__u201C_((String)"3\u0016>P$W#\u0016&\u0012p\u00011\u001b%\u0012p\u0004?\u0002\"\u00145Y"));
                    }
                    n2 = ++n;
                }
            } else {
                int n;
                int n8 = n = 0;
                while (n8 != arg0.length) {
                    try {
                        byteArrayOutputStream.write(arg0[n].spr_u2031_);
                    }
                    catch (IOException iOException) {
                        throw new IllegalArgumentException(sprsmaa.spr_u2156__u201C_((String)"(\u0012%T?S8\u0012=\u0016k\u0005*\u001f>\u0016k\u0000$\u00069\u0010.]"));
                    }
                    n8 = ++n;
                }
            }
        } else if (spr_u201C_) {
            int n;
            int n9 = n = 0;
            while (n9 != arg0.length) {
                try {
                    if (arg0[n] instanceof sprewe) {
                        int n10;
                        byte[] byArray = arg0[n].spr_u2031_;
                        int n11 = arg0[n].spr_u2031_.length - byArray.length % 4;
                        int n12 = n10 = 0;
                        while (n12 < n11) {
                            n10 += 4;
                            byteArrayOutputStream.write(byArray, byArray.length - n10, 4);
                            n12 = n10;
                        }
                        if (byArray.length - n11 != 0) {
                            int n13 = n10 = 0;
                            while (n13 != 4 - (byArray.length - n11)) {
                                byteArrayOutputStream.write(0);
                                n13 = ++n10;
                            }
                        }
                        int n14 = n10 = 0;
                        while (n14 != byArray.length - n11) {
                            int n15 = n11 + n10;
                            byteArrayOutputStream.write(byArray[n15]);
                            n14 = ++n10;
                        }
                    } else {
                        byteArrayOutputStream.write(arg0[n].spr_u2031_);
                    }
                }
                catch (IOException iOException) {
                    throw new IllegalArgumentException(sprbcq.spr_u2156__u201C_((String)"3\u0016>P$W#\u0016&\u0012p\u00011\u001b%\u0012p\u0004?\u0002\"\u00145Y"));
                }
                n9 = ++n;
            }
        } else {
            throw new IllegalStateException(sprsmaa.spr_u2156__u201C_((String)"\u001e\u001d9\u0016(\u001c,\u001d\"\t.\u0017k1\"\u0014\u0002\u001d?\u0016,\u00169S\"\u001e;\u001f.\u001e.\u001d?\u0012?\u001a$\u001d"));
        }
        this.spr_u2031_ = byteArrayOutputStream.toByteArray();
    }

    @Override
    public int nextInt() {
        int n = 0;
        n = 0 | this.spr_u2531__uFE34_() << 24;
        n |= this.spr_u2531__uFE34_() << 16;
        n |= this.spr_u2531__uFE34_() << 8;
        return n |= this.spr_u2531__uFE34_();
    }

    public sprlne(byte[][] arg0) {
        this((sprtve[])sprlne.spr_u2120__u222C_(arg0));
    }

    private /* synthetic */ int spr_u2531__uFE34_() {
        return this.spr_u2031_[this.spr_u201D_++] & 0xFF;
    }

    public boolean spr_u251A__uFE34_() {
        sprlne sprlne2 = this;
        return sprlne2.spr_u201D_ == sprlne2.spr_u2031_.length;
    }

    static {
        BigInteger bigInteger;
        spr_u203C_ = new BigInteger(sprbcq.spr_u2156__u201C_((String)"`F`E`D`C6\u00116\u00116\u00116\u0011`B`A`@`OaFaFaFaF"), 16);
        spr_u2020_ = new BigInteger(sprsmaa.spr_u2156__u201C_((String)"zBzBzBzB{F{E{D{K-\u0015-\u0015-\u0015-\u0015{B{A{@{G"), 16);
        spr_u2026_ = new BigInteger(sprbcq.spr_u2156__u201C_((String)"D`E`F`C6\u00116\u00116\u00116\u0011`B`A`@`OaFaFaF"), 16);
        BigInteger bigInteger2 = bigInteger = new BigInteger(128, (Random)new spryle());
        spr_u201C_ = bigInteger2.equals(spr_u2020_);
        spr_u00B6_ = bigInteger2.equals(spr_u203C_);
        spr_u2018_ = new BigInteger(120, (Random)new spryle()).equals(spr_u2026_);
    }

    @Override
    public void nextBytes(byte[] arg0) {
        sprlne sprlne2 = this;
        System.arraycopy(sprlne2.spr_u2031_, sprlne2.spr_u201D_, arg0, 0, arg0.length);
        this.spr_u201D_ += arg0.length;
    }

    private static /* synthetic */ byte[] spr_u2447__u222C_(int arg0, byte[] arg1) {
        if ((arg0 + 7) / 8 > arg1.length) {
            byte[] byArray = new byte[(arg0 + 7) / 8];
            System.arraycopy(arg1, 0, byArray, byArray.length - arg1.length, arg1.length);
            if (spr_u201C_ && arg0 % 8 != 0) {
                sprpxe.spr_u2503__u2021_((int)(sprpxe.spr_u246B__u201D_((byte[])byArray, (int)0) << 8 - arg0 % 8), (byte[])byArray, (int)0);
            }
            return byArray;
        }
        if (spr_u201C_ && arg0 < arg1.length * 8 && arg0 % 8 != 0) {
            int n = sprpxe.spr_u246B__u201D_((byte[])arg1, (int)0);
            sprpxe.spr_u2503__u2021_((int)(n << 8 - arg0 % 8), (byte[])arg1, (int)0);
        }
        return arg1;
    }

    @Override
    public byte[] generateSeed(int arg0) {
        byte[] byArray = new byte[arg0];
        this.nextBytes(byArray);
        return byArray;
    }
}

