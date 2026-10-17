package com.spire.presentation.packages;

public abstract class sprtsl implements sprzq {
   private final char[] spr_u2026_;
   private int spr_u203C_ = 1;

   public sprtsl spr_u2533__u21A1_/* $VF was: spr┳↡ */(int i) {
      this.spr_u203C_ = i;
      return this;
   }

   @Override
   public byte[] spr_u2026__u00AC_/* $VF was: spr…¬ */(int i, sprddm sprddm, int j) throws sprlyl {
      spryrm spryrm = com.spire.presentation.packages.spryrm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprddm.spr_u25D1_/* $VF was: spr◑ */());
      byte[] abyte = i == 0 ? sprkuh.spr_u2444__u2031_/* $VF was: spr⑄‱ */(this.spr_u2026_) : sprkuh.spr_uFEFF__u2014__u2031_/* $VF was: spr﻿—‱ */(this.spr_u2026_);

      try {
         sprnrk sprnrk = new sprnrk(sprmol.spr_u215A__u246B_/* $VF was: spr⅚⑫ */(spryrm.spr_u2243__u2022_/* $VF was: spr≃• */()));
         sprnrk.spr_u2508__u2031_/* $VF was: spr┈‱ */(abyte, spryrm.spr_u2501__u2031_/* $VF was: spr━‱ */(), spryrm.spr_u25A7__u2030_/* $VF was: spr▧‰ */().intValue());
         return ((sprtpk)sprnrk.spr_u2122__u2031_/* $VF was: spr™‱ */(j)).spr_u2447_/* $VF was: spr⑇ */();
      } catch (Exception exception) {
         throw new sprlyl(
            new StringBuilder().insert(0, sprhtc.spr_u2156__u201C_/* $VF was: spr⅖“ */("%m#p0a)z.5#g%t4|.r`q%g)c%q`~%lz5")).append(exception.getMessage()).toString(),
            exception
         );
      }
   }

   public sprtsl(char[] achar) {
      this.spr_u2026_ = achar;
   }

   @Override
   public int spr_u2031__uFEFF__u2014_/* $VF was: spr‱﻿— */() {
      return this.spr_u203C_;
   }

   public sprtpk spr_u2031__u246B_/* $VF was: spr‱⑫ */(sprddm sprddm, sprddm sprddm2, byte[] abyte, byte[] abyte1) throws sprlyl {
      spryy spryyx;
      spryy spryyx__local40_13 = spryyx = sprmol.spr_u224B__u246B_/* $VF was: spr≋⑫ */(sprddm.spr_u250F_/* $VF was: spr┏ */());
      boolean flag = false;
      spryyx__local40_13.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(
         false, new sprkpk(new sprtpk(abyte), sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprddm.spr_u25D1_/* $VF was: spr◑ */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */())
      );

      try {
         return new sprtpk(spryyx__local40_13.spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(abyte1, 0, abyte1.length));
      } catch (sprull sprull) {
         throw new sprlyl(
            new StringBuilder().insert(0, sprbye.spr_u2156__u201C_/* $VF was: spr⅖“ */("}aimdj({g/}a\u007f}i\u007f(dmv2/")).append(sprull.getMessage()).toString(), sprull
         );
      }
   }

   @Override
   public char[] spr_u2522_/* $VF was: spr┢ */() {
      return this.spr_u2026_;
   }
}
