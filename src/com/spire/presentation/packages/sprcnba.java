/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprvsq
 *  com.spire.presentation.packages.sprytp
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprvsq;
import com.spire.presentation.packages.sprytp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprcnba
extends recovery.build.EnumBase<sprcnba> {
    public static final /* enum */ sprcnba spr_u00A9_;
    private static final /* synthetic */ sprcnba[] spr_u2019_;
    public static final /* enum */ sprcnba spr_u00B6_;
    public static final /* enum */ sprcnba spr_u201C_;
    public static final /* enum */ sprcnba spr_u2018_;
    public static final /* enum */ sprcnba spr_u2020_;
    public static final /* enum */ sprcnba spr_u2026_;
    public static final /* enum */ sprcnba spr_u203C_;
    private String spr_u201D_;
    private int spr_u2031_;

    public static sprcnba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprcnba.class, name);
    }

    private sprcnba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2031_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public static sprcnba[] values() {
        return (sprcnba[])spr_u2019_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    static {
        spr_u2026_ = new sprcnba(sprytp.spr_u2156__u201C_("c5\u007f*o?e?r1u\"c4j8"), 0, sprvsq.spr_u2156__u201C_("0K\fT<a\u0016A\u0001O\u0006|0J\u0019F"), 0);
        spr_u203C_ = new sprcnba(sprytp.spr_u2156__u201C_(".x2g\"s<d\"~<}8"), 1, sprvsq.spr_u2156__u201C_("p\u000bL\u0014| B\u0017|-B\u000eF"), 1);
        spr_u2020_ = new sprcnba(sprytp.spr_u2156__u201C_(".x2g\"|8w8~9o6u$"), 2, sprvsq.spr_u2156__u201C_("p\u000bL\u0014|/F\u0004F\rG<h\u0006Z"), 2);
        spr_u2018_ = new sprcnba(sprytp.spr_u2156__u201C_("c5\u007f*o-u/s8~)"), 3, sprvsq.spr_u2156__u201C_("0K\fT<s\u0006Q\u0000F\rW"), 3);
        spr_u00B6_ = new sprcnba(sprytp.spr_u2156__u201C_("c5\u007f*o.u/y8c\"~<}8"), 4, sprvsq.spr_u2156__u201C_("0K\fT<p\u0006Q\nF\u0010|-B\u000eF"), 4);
        spr_u00A9_ = new sprcnba(sprytp.spr_u2156__u201C_("c5\u007f*o+q1e8"), 5, sprvsq.spr_u2156__u201C_("0K\fT<u\u0002O\u0016F"), 5);
        spr_u201C_ = new sprcnba(sprytp.spr_u2156__u201C_(".x2g\"|8q9u/o1y3u."), 6, sprvsq.spr_u2156__u201C_("p\u000bL\u0014|/F\u0002G\u0006Q<o\nM\u0006P"), 6);
        sprcnba[] sprcnbaArray = new sprcnba[7];
        sprcnbaArray[0] = spr_u2026_;
        sprcnbaArray[1] = spr_u203C_;
        sprcnbaArray[2] = spr_u2020_;
        sprcnbaArray[3] = spr_u2018_;
        sprcnbaArray[4] = spr_u00B6_;
        sprcnbaArray[5] = spr_u00A9_;
        sprcnbaArray[6] = spr_u201C_;
        spr_u2019_ = sprcnbaArray;
    }
}

