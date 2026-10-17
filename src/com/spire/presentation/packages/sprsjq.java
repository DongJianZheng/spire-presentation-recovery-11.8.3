/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprrmo
 *  com.spire.presentation.packages.sprvsz
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprrmo;
import com.spire.presentation.packages.sprvsz;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprsjq
extends recovery.build.EnumBase<sprsjq> {
    private static final /* synthetic */ sprsjq[] spr_u2019_;
    public static final /* enum */ sprsjq spr_u00B6_;
    public static final /* enum */ sprsjq spr_u201C_;
    private int spr_u2018_;
    public static final /* enum */ sprsjq spr_u2020_;
    public static final /* enum */ sprsjq spr_u2026_;
    private String spr_u203C_;
    public static final /* enum */ sprsjq spr_u201D_;
    public static final /* enum */ sprsjq spr_u2031_;

    private sprsjq(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2018_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    public static sprsjq valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprsjq.class, name);
    }

    static {
        spr_u2020_ = new sprsjq(sprvsz.spr_u2156__u201C_("InPxJdKo]uBeKoPd@xBkC"), 0, sprrmo.spr_u2156__u201C_("\u0003N\u001aX\u0000D\u0001O\u0017U\bE\u0001O\u001aD\nX\bK\t"), 0);
        spr_u201C_ = new sprsjq(sprvsz.spr_u2156__u201C_("lKu]oAnJxPg@nJuCcHb["), 1, sprrmo.spr_u2156__u201C_("L\u0001U\u0017O\u000bN\u0000X\u001aG\nN\u0000U\tC\u0002B\u0011"), 1);
        spr_u2026_ = new sprsjq(sprvsz.spr_u2156__u201C_("InPxJdKo]uBeKoPg@d@"), 2, sprrmo.spr_u2156__u201C_("\u0003N\u001aX\u0000D\u0001O\u0017U\bE\u0001O\u001aG\nD\n"), 2);
        spr_u2031_ = new sprsjq(sprvsz.spr_u2156__u201C_("lKu]oAnJxPg@nJuCiK"), 3, sprrmo.spr_u2156__u201C_("L\u0001U\u0017O\u000bN\u0000X\u001aG\nN\u0000U\tI\u0001"), 3);
        spr_u00B6_ = new sprsjq(sprvsz.spr_u2156__u201C_("lKu]oAnJxPg@nJuCiKuY"), 4, sprrmo.spr_u2156__u201C_("L\u0001U\u0017O\u000bN\u0000X\u001aG\nN\u0000U\tI\u0001U\u0013"), 4);
        spr_u201D_ = new sprsjq(sprvsz.spr_u2156__u201C_("lKu]oAnJxPg@nJuBkW"), 5, sprrmo.spr_u2156__u201C_("L\u0001U\u0017O\u000bN\u0000X\u001aG\nN\u0000U\bK\u001d"), 5);
        sprsjq[] sprsjqArray = new sprsjq[6];
        sprsjqArray[0] = spr_u2020_;
        sprsjqArray[1] = spr_u201C_;
        sprsjqArray[2] = spr_u2026_;
        sprsjqArray[3] = spr_u2031_;
        sprsjqArray[4] = spr_u00B6_;
        sprsjqArray[5] = spr_u201D_;
        spr_u2019_ = sprsjqArray;
    }

    public static sprsjq[] values() {
        return (sprsjq[])spr_u2019_.clone();
    }
}

