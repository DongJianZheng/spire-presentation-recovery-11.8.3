/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprkep
 *  com.spire.presentation.packages.sproen
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprkep;
import com.spire.presentation.packages.sproen;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spraqq
extends recovery.build.EnumBase<spraqq> {
    public static final /* enum */ spraqq spr_u2019_;
    private String spr_u00B6_;
    private static final /* synthetic */ spraqq[] spr_u201C_;
    public static final /* enum */ spraqq spr_u2018_;
    public static final /* enum */ spraqq spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ spraqq spr_u203C_;
    public static final /* enum */ spraqq spr_u201D_;
    public static final /* enum */ spraqq spr_u2031_;

    static {
        spr_u203C_ = new spraqq(sprkep.spr_u2156__u201C_("K\u0017R\u0010X\u0001[\u0016R\u0007L\u0014R\u001cC"), 0, sproen.spr_u2156__u201C_("vVoQe@fWoFqUo]~"), 1);
        spr_u2031_ = new spraqq(sprkep.spr_u2156__u201C_("\u0015I\fN\u0006_\u0005H\fY\u0012J\fN\u001cC\u001aN"), 1, sproen.spr_u2156__u201C_("TtMsGbDuMdSwMs]~[s"), 0);
        spr_u2019_ = new spraqq(sprkep.spr_u2156__u201C_("\u0015I\fN\u0006_\u0005H\fY\u0012J\fN\u0006O\u001aN"), 2, sproen.spr_u2156__u201C_("TtMsGbDuMdSwMsGr[s"), 2);
        spr_u2020_ = new spraqq(sprkep.spr_u2156__u201C_("\u0015I\fN\u0006_\u0005H\fY\u0012J\fY\u001cX\u0010E\fU"), 3, sproen.spr_u2156__u201C_("TtMsGbDuMdSwMd]eQxMh"), 8);
        spr_u2018_ = new spraqq(sprkep.spr_u2156__u201C_("\u0015I\fN\u0006_\u0005H\fY\u0012J\fY\u001cX\u0010E\fT"), 4, sproen.spr_u2156__u201C_("TtMsGbDuMdSwMd]eQxMi"), 16);
        spr_u201D_ = new spraqq(sprkep.spr_u2156__u201C_("K\u0017R\u0010X\u0001[\u0016R\u0007L\u0014R\u0007B\u0006N\u001bR\u0011B\u0007E"), 5, sproen.spr_u2156__u201C_("vVoQe@fWoFqUoF\u007fGsZoP\u007fFx"), 24);
        spraqq[] spraqqArray = new spraqq[6];
        spraqqArray[0] = spr_u203C_;
        spraqqArray[1] = spr_u2031_;
        spraqqArray[2] = spr_u2019_;
        spraqqArray[3] = spr_u2020_;
        spraqqArray[4] = spr_u2018_;
        spraqqArray[5] = spr_u201D_;
        spr_u201C_ = spraqqArray;
    }

    private spraqq(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u00B6_ = displayName;
        this.spr_u2026_ = value;
    }

    public static spraqq valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spraqq.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    public static spraqq[] values() {
        return (spraqq[])spr_u201C_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u00B6_;
    }
}

