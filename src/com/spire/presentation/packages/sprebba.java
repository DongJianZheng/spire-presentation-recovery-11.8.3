/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spremy
 *  com.spire.presentation.packages.sprklga
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spremy;
import com.spire.presentation.packages.sprklga;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprebba
extends recovery.build.EnumBase<sprebba> {
    public static final /* enum */ sprebba spr_u00A7_;
    private String spr_u2046_;
    public static final /* enum */ sprebba spr_u2122_;
    public static final /* enum */ sprebba spr_u2021_;
    public static final /* enum */ sprebba spr_u2022_;
    public static final /* enum */ sprebba spr_u00AE_;
    private int spr_u00A9_;
    public static final /* enum */ sprebba spr_u2019_;
    public static final /* enum */ sprebba spr_u00B6_;
    public static final /* enum */ sprebba spr_u201C_;
    public static final /* enum */ sprebba spr_u2018_;
    public static final /* enum */ sprebba spr_u2020_;
    private static final /* synthetic */ sprebba[] spr_u2026_;
    public static final /* enum */ sprebba spr_u203C_;
    public static final /* enum */ sprebba spr_u201D_;
    public static final /* enum */ sprebba spr_u2031_;

    static {
        spr_u201C_ = new sprebba(sprklga.spr_u2156__u201C_("\u0006h\u0011a"), 0, spremy.spr_u2156__u201C_("\u0015d\"m"), 0);
        spr_u2122_ = new sprebba(sprklga.spr_u2156__u201C_("\u0006h\u0011a\u001dm\r}"), 1, spremy.spr_u2156__u201C_("\u0015d\"m\u000eA>q"), 1);
        spr_u2019_ = new sprebba(sprklga.spr_u2156__u201C_("\u0006h\u0011a\u001de\rg\u0005v\u0006h\u0011a"), 2, spremy.spr_u2156__u201C_("\u0015d\"m\u000eI>k6Z\u0015d\"m"), 2);
        spr_u00AE_ = new sprebba(sprklga.spr_u2156__u201C_("\u0006h\u0011a\u001de\rg\u0005v\u0006h\u0011a\u001dm\r}"), 3, spremy.spr_u2156__u201C_("\u0015d\"m\u000eI>k6Z\u0015d\"m\u000eA>q"), 3);
        spr_u00A7_ = new sprebba(sprklga.spr_u2156__u201C_("\u0006h\u0011a\u001de\rg\u0005v\u0006h\u0011a\u001dm\r}\u001dm\r}"), 4, spremy.spr_u2156__u201C_("\u0015d\"m\u000eI>k6Z\u0015d\"m\u000eA>q\u000eA>q"), 4);
        spr_u2022_ = new sprebba(sprklga.spr_u2156__u201C_("{\r|\fm\u001dm\r}"), 5, spremy.spr_u2156__u201C_("W>p?a\u000eA>q"), 5);
        spr_u201D_ = new sprebba(sprklga.spr_u2156__u201C_("z\re\u000bm"), 6, spremy.spr_u2156__u201C_("V>i8a"), 6);
        spr_u2018_ = new sprebba(sprklga.spr_u2156__u201C_("\u0011x\u0017h\u0010l\u001dm\r}"), 7, spremy.spr_u2156__u201C_("\u0002t$d#`\u000eA>q"), 7);
        spr_u2031_ = new sprebba(sprklga.spr_u2156__u201C_("m\u0003{\tv\u0005{\u0003p"), 8, spremy.spr_u2156__u201C_("A0w:Z\u0016w0|"), 8);
        spr_u203C_ = new sprebba(sprklga.spr_u2156__u201C_("\u0006h\u0011a\u001dm\r}\u001dm\r}"), 9, spremy.spr_u2156__u201C_("\u0015d\"m\u000eA>q\u000eA>q"), 9);
        spr_u00B6_ = new sprebba(sprklga.spr_u2156__u201C_("m\r}"), 10, spremy.spr_u2156__u201C_("A>q"), 10);
        spr_u2020_ = new sprebba(sprklga.spr_u2156__u201C_("\u000e`\u0005a\u0016v\u0005{\u0003p"), 11, spremy.spr_u2156__u201C_("\u001dl6m%Z\u0016w0|"), 11);
        spr_u2021_ = new sprebba(sprklga.spr_u2156__u201C_("d\u0007m\u000b|\u000fv\u0005{\u0003p"), 12, spremy.spr_u2156__u201C_("H4a8p<Z\u0016w0|"), 12);
        sprebba[] sprebbaArray = new sprebba[13];
        sprebbaArray[0] = spr_u201C_;
        sprebbaArray[1] = spr_u2122_;
        sprebbaArray[2] = spr_u2019_;
        sprebbaArray[3] = spr_u00AE_;
        sprebbaArray[4] = spr_u00A7_;
        sprebbaArray[5] = spr_u2022_;
        sprebbaArray[6] = spr_u201D_;
        sprebbaArray[7] = spr_u2018_;
        sprebbaArray[8] = spr_u2031_;
        sprebbaArray[9] = spr_u203C_;
        sprebbaArray[10] = spr_u00B6_;
        sprebbaArray[11] = spr_u2020_;
        sprebbaArray[12] = spr_u2021_;
        spr_u2026_ = sprebbaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2046_;
    }

    public static sprebba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprebba.class, name);
    }

    public static sprebba[] values() {
        return (sprebba[])spr_u2026_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u00A9_;
    }

    private sprebba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2046_ = displayName;
        this.spr_u00A9_ = value;
    }
}

