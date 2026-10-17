package com.spire.presentation.packages;

public class sprruea extends sprfvea {
   private sprxpea[] spr_u201D_;
   private long spr_u2031_;

   public void spr_u2540__u2122__uFEFF__u2014_/* $VF was: spr╀™﻿— */(sprxpea[] asprxpea) {
      int j = 0;
      this.spr_u201D_ = asprxpea;

      for (int i = 0; j < this.spr_u201D_.length; j = ++i) {
         switch (this.spr_u201D_[i].spr_u2539__u2018_/* $VF was: spr┹‘ */()) {
            case 513:

               this.spr_u2031_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u201D_[i].spr_u2540_/* $VF was: spr╀ */(), long[].class)[0];
            case 514:
            case 515:
            case 516:
            case 517:
            case 518:
            case 519:
            case 520:
            case 521:
         }
      }
   }

   @Override
   public void spr_u2510__u2122__uFEFF__u2014_/* $VF was: spr┐™﻿— */(sprbsea sprbsea, sprcrfa sprcrfa, sprhba sprhba) {
      sprpoea sprpoea = new sprpoea(sprbsea, sprhba, this.spr_u2031_);
      sprztfa.spr_u2528__u2019__uFEFF__u2014_/* $VF was: spr┨’﻿— */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprpoea);
   }

   public sprxpea[] spr_u2556__u2122__uFEFF__u2014_/* $VF was: spr╖™﻿— */() {
      return this.spr_u201D_;
   }

   public sprruea(sprxhea sprxhea, int i, int j) {
      super(sprxhea, i, j);
   }
}
