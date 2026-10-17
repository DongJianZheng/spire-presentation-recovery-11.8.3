package com.spire.presentation.packages;

public abstract class spryqea {
   public int spr_u203C_;
   public int spr_u201D_;
   private int spr_u2031_;

   public void spr_u2557__u00A7__uFEFF__u2014_/* $VF was: spr╗§﻿— */(int i) {
      this.spr_u2031_ = i;
   }

   public abstract sprhrea spr_u2554__u00A7__uFEFF__u2014_/* $VF was: spr╔§﻿— */(sprgpea sprgpea);

   public int spr_u21A1__u2505_/* $VF was: spr↡┅ */() {
      return this.spr_u2031_;
   }

   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u201D_;
   }

   public boolean spr_u250E__u00A7__uFEFF__u2014_/* $VF was: spr┎§﻿— */(sprgpea sprgpea) {
      sprgpea.spr_u2509__u2502_/* $VF was: spr┉│ */(4L, 1);
      return sprgpea.spr_u251D__u00A7__uFEFF__u2014_/* $VF was: spr┝§﻿— */() == this.spr_u2583_/* $VF was: spr▃ */();
   }

   public sprhrea spr_u233B__u00B6__uFEFF__u2014_/* $VF was: spr⌻¶﻿— */(sprgpea sprgpea) {
      this.spr_u2518__u00A7__uFEFF__u2014_/* $VF was: spr┘§﻿— */(sprgpea);
      long i = sprgpea.spr_u25A6_/* $VF was: spr▦ */();
      sprhrea sprhrea = this.spr_u2554__u00A7__uFEFF__u2014_/* $VF was: spr╔§﻿— */(sprgpea);
      sprgpea.spr_u25CF__u2501_/* $VF was: spr●━ */(i + this.spr_u201D_);
      this.spr_u2557__u00A7__uFEFF__u2014_/* $VF was: spr╗§﻿— */(sprgpea.spr_u251D__u00A7__uFEFF__u2014_/* $VF was: spr┝§﻿— */());
      return sprhrea;
   }

   public void spr_u215B__u2505_/* $VF was: spr⅛┅ */(int i) {
      this.spr_u201D_ = i;
   }

   public abstract int spr_u2583_/* $VF was: spr▃ */();

   private void spr_u2518__u00A7__uFEFF__u2014_(com.spire.presentation.packages.sprgpea arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprgpea)(arg0)).spr_u251D__u00A7__uFEFF__u2014_();
      ((com.spire.presentation.packages.spryqea)(this)).spr_u215B__u2505_((int)(recoveredValue0));
      int recoveredValue2 = ((com.spire.presentation.packages.sprgpea)(arg0)).spr_u251D__u00A7__uFEFF__u2014_();
      this.spr_u203C_ = recoveredValue2;
      return;
   }
}
