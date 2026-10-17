package com.spire.presentation.packages;

public final class sprexha extends sprouha {
   private boolean spr_u2031_;

   @Override
   public void spr_u251F__u215E_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprpzda)(this)).spr_u2026_;
      int recoveredValue1 = (recoveredValue0 >> 3);
      byte[] recoveredValue2 = com.spire.presentation.packages.sprhyda.spr_u232B__u215F_((int)(recoveredValue1));
      ((com.spire.presentation.packages.sprpzda)(this)).spr_u2018_ = recoveredValue2;
      return;
   }

   public boolean spr_u2339__u222D__uFEFF__u2014_/* $VF was: spr⌹∭﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u258B__uFE3C_/* $VF was: spr▋︼ */() {
      this.spr_u00A9_ = sprhyda.spr_u244A__u215E_/* $VF was: spr⑊⅞ */(this.spr_u201D_ >> 3);
   }

   @Override
   public int spr_u21A1__u222E__uFEFF__u2014_/* $VF was: spr↡∮﻿— */() {
      return super.spr_u21A1__u222E__uFEFF__u2014_/* $VF was: spr↡∮﻿— */();
   }

   @Override
   public void spr_u2120__u222D__uFEFF__u2014_/* $VF was: spr℠∭﻿— */(int i) {
      if (i != this.spr_u201D_) {
         throw new sprvlia(
            sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(
               sprvdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cQ?R:C0A<\u00172R \u0017*^#RyZ,D-\u00174V-T1\u00172R \u0017*^#RyQ6EyT6Z)V-^;^5^-N")
            )
         );
      }

      super.spr_u2120__u222D__uFEFF__u2014_/* $VF was: spr℠∭﻿— */(i);
   }

   public void spr_u2501__u222E__uFEFF__u2014_/* $VF was: spr━∮﻿— */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   @Override
   public sprzea spr_u2519__u215E_/* $VF was: spr┙⅞ */(byte[] abyte, byte[] abyte1) {
      return new sprdbia(this, true, abyte, abyte1);
   }

   @Override
   public sprzea spr_u251C__u215F_/* $VF was: spr├⅟ */(byte[] abyte, byte[] abyte1) {
      return new sprdbia(this, false, abyte, abyte1);
   }
}
