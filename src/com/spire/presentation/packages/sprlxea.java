package com.spire.presentation.packages;

public abstract class sprlxea extends sprsqea {
   private int spr_u203C_;
   public int spr_u201D_;
   public final int spr_u2031_;

   public sprlxea(int i, spryyea spryyea, sprnnea sprnnea, sprofea sprofea, sprcrfa sprcrfa) {
      super(spryyea, sprnnea, sprofea, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      this.spr_u2031_ = i;
   }

   public void spr_u253F__u2122__uFEFF__u2014_/* $VF was: spr┿™﻿— */() {
      if (((sprjqea)this).spr_u201D_.spr_u2042__u00A7__uFEFF__u2014_/* $VF was: spr⁂§﻿— */()) {
         this.spr_u203C_ = 0;
      }

      boolean flag = true;
      boolean flag1 = true;
      int i = ((sprjqea)this).spr_u201D_.spr_u222B__u2122__uFEFF__u2014_/* $VF was: spr∫™﻿— */();

      boolean flag2;
      while (true) {
         if (this.spr_u203C_ >= this.spr_u2031_ || !flag) {
            flag2 = flag1;
            break;
         }

         byte b0 = 13;
         int[] aint = sprpwea.spr_u3004__u2122__uFEFF__u2014_/* $VF was: spr〄™﻿— */();
         if (i == 0) {
            aint = sprpwea.spr_u2530__u2122__uFEFF__u2014_/* $VF was: spr┰™﻿— */();
            b0 = 12;
         }

         sprdyea sprdyea;
         if ((sprdyea = ((sprjqea)this).spr_u2031_.spr_u25CD__u2122__uFEFF__u2014_/* $VF was: spr◍™﻿— */(b0, true).spr_u215C__u2530_/* $VF was: spr⅜┰ */()).spr_u203C_ == 2) {
            flag2 = false;
            this.spr_u2555__u2122__uFEFF__u2014_/* $VF was: spr╕™﻿— */(sprdyea.spr_u201D_);
            this.spr_u203C_ = this.spr_u2031_;
            flag1 = false;
            break;
         }

         sprcpea sprcpea;
         sprlxea sprlxea;
         if (sprdyea.spr_u203C_ == 0) {
            int j = sprdyea.spr_u2026_;
            sprcpea = com.spire.presentation.packages.sprcpea.spr_u2153__u00AE__uFEFF__u2014_/* $VF was: spr⅓®﻿— */(aint, sprdyea.spr_u2026_);
            sprlxea = this;
         } else {
            sprcpea = com.spire.presentation.packages.sprcpea.spr_u2526__u2122__uFEFF__u2014_/* $VF was: spr┦™﻿— */();
            sprlxea = this;
         }

         ((sprjqea)sprlxea).spr_u2031_.spr_u2109__u2122__uFEFF__u2014_/* $VF was: spr℉™﻿— */(sprcpea.spr_u2153__u2122__uFEFF__u2014_/* $VF was: spr⅓™﻿— */() & 255);
         switch (sprcpea.spr_u2586__u2122__uFEFF__u2014_/* $VF was: spr▆™﻿— */()) {
            case 7:
            case 8:

               int l = this.spr_u201D_ + sprcpea.spr_u2103__u00AE__uFEFF__u2014_/* $VF was: spr℃®﻿— */();
               this.spr_u203C_ += l;
               this.spr_u201D_ = 0;
               ((sprjqea)this).spr_u201D_.spr_u2446__u2122__uFEFF__u2014_/* $VF was: spr⑆™﻿— */(l);
               ((sprjqea)this).spr_u201D_.spr_u2520__u2122__uFEFF__u2014_/* $VF was: spr┠™﻿— */();
               i = ((sprjqea)this).spr_u201D_.spr_u222B__u2122__uFEFF__u2014_/* $VF was: spr∫™﻿— */();
               break;
            case 9:
            case 10:
            case 11:
               this.spr_u201D_ = this.spr_u201D_ + sprcpea.spr_u2103__u00AE__uFEFF__u2014_/* $VF was: spr℃®﻿— */();
               break;
            case 12:
               flag = false;
         }
      }

      int k;
      if (flag2 && (k = this.spr_u2031_ - this.spr_u203C_) > 0) {
         ((sprjqea)this).spr_u201D_.spr_u2446__u2122__uFEFF__u2014_/* $VF was: spr⑆™﻿— */(k);
      }
   }
}
