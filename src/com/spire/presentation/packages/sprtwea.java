package com.spire.presentation.packages;

public class sprtwea {
   private final int spr_u2020_;
   private final sprfja spr_u2026_;
   private final int spr_u203C_;
   private final sprpzea spr_u201D_;
   private int spr_u2031_;

   public sprtwea(int i, int j, sprfja sprfja, sprxhea sprxhea) {
      this.spr_u2020_ = i;
      this.spr_u203C_ = j;
      this.spr_u2026_ = sprfja;
      this.spr_u2031_ = this.spr_u203C_ * this.spr_u2020_;
      spromea spromea;
      (spromea = new spromea()).spr_u257B__u00A9__uFEFF__u2014_/* $VF was: spr╻©﻿— */(sprrnfa.spr_u258B__u2019__uFEFF__u2014_/* $VF was: spr▋’﻿— */(sprxhea.spr_u25A2__u00A9__uFEFF__u2014_/* $VF was: spr▢©﻿— */()));
      this.spr_u201D_ = new sprpzea(spromea, i, j);
      this.spr_u201D_.spr_u252B__u00AE__uFEFF__u2014_/* $VF was: spr┫®﻿— */(new sprtcfa());
   }

   public void spr_u2544__u2122__uFEFF__u2014_/* $VF was: spr╄™﻿— */(int[] aint, sprcrfa sprcrfa) {
      this.spr_u201D_.spr_u00AE__u00A7__uFEFF__u2014_/* $VF was: spr®§﻿— */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), aint);
      this.spr_u2031_ = this.spr_u2031_ - sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      if (this.spr_u2031_ == 0) {
         sprpdja sprpdja = new sprpdja();

         try {
            this.spr_u201D_.spr_uFE34__u00AC_/* $VF was: spr︴¬ */(sprpdja);
            byte[] abyte = sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
            this.spr_u2026_.spr_u251B__u2019_/* $VF was: spr┛’ */(abyte, abyte.length);
            this.spr_u2026_.spr_u2518__u2018_/* $VF was: spr┘‘ */(this.spr_u203C_);
         } finally {
            if (sprpdja != null) {
               sprpdja.dispose();
            }
         }
      }
   }
}
