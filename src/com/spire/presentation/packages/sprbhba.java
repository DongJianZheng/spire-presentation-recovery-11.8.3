/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprinq
 *  com.spire.presentation.packages.sprkxb
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprinq;
import com.spire.presentation.packages.sprkxb;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprbhba
extends recovery.build.EnumBase<sprbhba> {
    private String spr_u00AE_;
    public static final /* enum */ sprbhba spr_u00A9_ = new sprbhba(sprkxb.spr_u2156__u201C_("\u0018t\u0002d\u0005n\u0006k\u0019i\u0002~\u0012"), 0, sprinq.spr_u2156__u201C_("\u0000s:C\u001di>l!n:y*"), -1);
    private static final /* synthetic */ sprbhba[] spr_u2019_;
    public static final /* enum */ sprbhba spr_u00B6_ = new sprbhba(sprkxb.spr_u2156__u201C_("\u0018t\t}\u001fw\u001a"), 1, sprinq.spr_u2156__u201C_("\u0000s\u0011Z'p\""), 0);
    public static final /* enum */ sprbhba spr_u201C_;
    public static final /* enum */ sprbhba spr_u2018_;
    private int spr_u2020_;
    public static final /* enum */ sprbhba spr_u2026_;
    public static final /* enum */ sprbhba spr_u203C_;
    public static final /* enum */ sprbhba spr_u201D_;
    public static final /* enum */ sprbhba spr_u2031_;

    public static sprbhba[] values() {
        return (sprbhba[])spr_u2019_.clone();
    }

    static {
        spr_u2031_ = new sprbhba(sprkxb.spr_u2156__u201C_("\u0005t\u001ar\u0012"), 2, sprinq.spr_u2156__u201C_("\u001ds\"u*"), 1);
        spr_u203C_ = new sprbhba(sprkxb.spr_u2156__u201C_("|\u0004z\u0012r\u0013u\u0002"), 3, sprinq.spr_u2156__u201C_("[<}*u+r:"), 2);
        spr_u2026_ = new sprbhba(sprkxb.spr_u2156__u201C_("\u0002~\u000eo\u0003i\u0013"), 4, "Texture", 3);
        spr_u201D_ = new sprbhba(sprinq.spr_u2156__u201C_("\u001e]\u001aH\u000bN\u0000"), 5, sprkxb.spr_u2156__u201C_("\u0006Z\"O3I8"), 4);
        spr_u201C_ = new sprbhba(sprinq.spr_u2156__u201C_("\u001eU\rH\u001bN\u000b"), 6, sprkxb.spr_u2156__u201C_("\u0006R5O#I3"), 5);
        spr_u2018_ = new sprbhba(sprinq.spr_u2156__u201C_("\f]\rW\tN\u0001I\u0000X\u0011Z\u0007P\u0002"), 7, sprkxb.spr_u2156__u201C_("\u0014Z5P1I9N8_\t}?W:"), 6);
        sprbhba[] sprbhbaArray = new sprbhba[8];
        sprbhbaArray[0] = spr_u00A9_;
        sprbhbaArray[1] = spr_u00B6_;
        sprbhbaArray[2] = spr_u2031_;
        sprbhbaArray[3] = spr_u203C_;
        sprbhbaArray[4] = spr_u2026_;
        sprbhbaArray[5] = spr_u201D_;
        sprbhbaArray[6] = spr_u201C_;
        sprbhbaArray[7] = spr_u2018_;
        spr_u2019_ = sprbhbaArray;
    }

    public static sprbhba spr_u203C__u322D__u20DF_(long value) {
        int a;
        sprbhba[] a2 = sprbhba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprinq.spr_u2156__u201C_("R!<&}8ynh&u=<=h<u {\u000fp'{ q+r:"));
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    public static sprbhba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprbhba.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u00AE_;
    }

    private sprbhba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u00AE_ = displayName;
        this.spr_u2020_ = value;
    }
}

