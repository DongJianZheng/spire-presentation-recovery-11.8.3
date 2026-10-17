/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprljaa
 *  com.spire.presentation.packages.sprtua
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprljaa;
import com.spire.presentation.packages.sprtua;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprexr
extends recovery.build.EnumBase<sprexr> {
    public static final /* enum */ sprexr spr_u2013_;
    public static final /* enum */ sprexr spr_uFEFF__u2014_;
    public static final /* enum */ sprexr spr_u00AC_;
    private static final /* synthetic */ sprexr[] spr_uFE3B_;
    public static final /* enum */ sprexr spr_u203B_;
    public static final /* enum */ sprexr spr_u00A7_;
    public static final /* enum */ sprexr spr_u2046_;
    public static final /* enum */ sprexr spr_u2122_;
    public static final /* enum */ sprexr spr_u2021_;
    public static final /* enum */ sprexr spr_u2022_;
    public static final /* enum */ sprexr spr_u00AE_;
    public static final /* enum */ sprexr spr_u00A9_;
    public static final /* enum */ sprexr spr_u2019_;
    public static final /* enum */ sprexr spr_u00B6_;
    public static final /* enum */ sprexr spr_u201C_;
    public static final /* enum */ sprexr spr_u2018_;
    public static final /* enum */ sprexr spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sprexr spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ sprexr spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    public static sprexr spr_u2515__u2544_(long value) {
        int a;
        sprexr[] a2 = sprexr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprtua.spr_u2156__u201C_("{\n\u0015\rT\u0013PEA\r\\\u0016\u0015\u0016L\bW\nY\nR\u001ca\u001cE\u0000"));
    }

    public static sprexr[] values() {
        return (sprexr[])spr_uFE3B_.clone();
    }

    public static sprexr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprexr.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    private sprexr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u201D_ = value;
    }

    static {
        spr_u203B_ = new sprexr(sprljaa.spr_u2156__u201C_("-{-q"), 0, sprtua.spr_u2156__u201C_("{\n[\u0000"), 0);
        spr_u2018_ = new sprexr(sprljaa.spr_u2156__u201C_("c,f'g"), 1, "Words", 1);
        spr_u2122_ = new sprexr(sprtua.spr_u2156__u201C_("f,{\"y "), 2, sprljaa.spr_u2156__u201C_("0]\rS\u000fQ"), 2);
        spr_u00A7_ = new sprexr(sprtua.spr_u2156__u201C_("q*`'y "), 3, sprljaa.spr_u2156__u201C_("'[\u0016V\u000fQ"), 3);
        spr_u2020_ = new sprexr(sprtua.spr_u2156__u201C_("q*a1p!"), 4, sprljaa.spr_u2156__u201C_("'[\u0017@\u0006P"), 5);
        spr_u00AE_ = new sprexr(sprtua.spr_u2156__u201C_("-p$c<"), 5, sprljaa.spr_u2156__u201C_("|\u0006U\u0015M"), 4);
        spr_u2046_ = new sprexr(sprtua.spr_u2156__u201C_("} t3l:q*a1p!"), 6, sprljaa.spr_u2156__u201C_("+Q\u0002B\u001ak'[\u0017@\u0006P"), 6);
        spr_u2019_ = new sprexr(sprtua.spr_u2156__u201C_("q$f-p!"), 7, sprljaa.spr_u2156__u201C_("'U\u0010\\\u0006P"), 7);
        spr_u203C_ = new sprexr(sprtua.spr_u2156__u201C_("} t3l:q$f-p!"), 8, sprljaa.spr_u2156__u201C_("+Q\u0002B\u001ak'U\u0010\\\u0006P"), 8);
        spr_u00AC_ = new sprexr(sprtua.spr_u2156__u201C_(")z+r:q$f-p!"), 9, sprljaa.spr_u2156__u201C_("x\fZ\u0004k'U\u0010\\\u0006P"), 9);
        spr_uFEFF__u2014_ = new sprexr(sprtua.spr_u2156__u201C_("-p$c<j)z+r:q$f-p!"), 10, sprljaa.spr_u2156__u201C_("|\u0006U\u0015M<x\fZ\u0004k'U\u0010\\\u0006P"), 10);
        spr_u2021_ = new sprexr(sprtua.spr_u2156__u201C_("q*a:q$f-"), 11, sprljaa.spr_u2156__u201C_("'[\u0017k'U\u0010\\"), 11);
        spr_u00A9_ = new sprexr(sprtua.spr_u2156__u201C_("} t3l:q*a:q$f-"), 12, sprljaa.spr_u2156__u201C_("+Q\u0002B\u001ak'[\u0017k'U\u0010\\"), 12);
        spr_u2022_ = new sprexr(sprtua.spr_u2156__u201C_("q*a:q*a:q$f-"), 13, sprljaa.spr_u2156__u201C_("'[\u0017k'[\u0017k'U\u0010\\"), 13);
        spr_u201C_ = new sprexr(sprtua.spr_u2156__u201C_("} t3l:q*a:q*a:q$f-"), 14, sprljaa.spr_u2156__u201C_("+Q\u0002B\u001ak'[\u0017k'[\u0017k'U\u0010\\"), 14);
        spr_u00B6_ = new sprexr(sprtua.spr_u2156__u201C_("b$c<"), 15, sprljaa.spr_u2156__u201C_("4U\u0015M"), 15);
        spr_u2013_ = new sprexr(sprtua.spr_u2156__u201C_("} t3l:b$c<"), 16, sprljaa.spr_u2156__u201C_("+Q\u0002B\u001ak4U\u0015M"), 16);
        spr_u2031_ = new sprexr(sprtua.spr_u2156__u201C_("!z0w)p:b$c<"), 17, sprljaa.spr_u2156__u201C_("p\fA\u0001X\u0006k4U\u0015M"), 17);
        sprexr[] sprexrArray = new sprexr[18];
        sprexrArray[0] = spr_u203B_;
        sprexrArray[1] = spr_u2018_;
        sprexrArray[2] = spr_u2122_;
        sprexrArray[3] = spr_u00A7_;
        sprexrArray[4] = spr_u2020_;
        sprexrArray[5] = spr_u00AE_;
        sprexrArray[6] = spr_u2046_;
        sprexrArray[7] = spr_u2019_;
        sprexrArray[8] = spr_u203C_;
        sprexrArray[9] = spr_u00AC_;
        sprexrArray[10] = spr_uFEFF__u2014_;
        sprexrArray[11] = spr_u2021_;
        sprexrArray[12] = spr_u00A9_;
        sprexrArray[13] = spr_u2022_;
        sprexrArray[14] = spr_u201C_;
        sprexrArray[15] = spr_u00B6_;
        sprexrArray[16] = spr_u2013_;
        sprexrArray[17] = spr_u2031_;
        spr_uFE3B_ = sprexrArray;
    }
}

