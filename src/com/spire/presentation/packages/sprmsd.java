package com.spire.presentation.packages;

import java.util.ArrayList;

public class sprmsd implements sprb {
   public final spra spr_u2031_;

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprmsd)) {
         return false;
      }

      sprmsd sprmsd = (sprmsd)object;
      return this.spr_u2031_.equals(sprmsd.spr_u2031_);
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   public spruhe[] spr_u2542__u2019_/* $VF was: spr╂’ */() {
      spryee spryee;
      sprmee[] asprmee = (this.spr_u2031_ instanceof spryie ? ((spryie)this.spr_u2031_).spr_u2121__u21AE_/* $VF was: spr℡↮ */() : (spryee = (spryee)this.spr_u2031_))
         .spr_u2542__u2019_/* $VF was: spr╂’ */();
      ArrayList arraylist = new ArrayList(asprmee.length);

      int i;
      for (int j = i = 0; j != asprmee.length; j = ++i) {
         if (asprmee[i].spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 4) {
            arraylist.add(spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(asprmee[i].spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
         }
      }

      spruhe[] aspruhe = new spruhe[arraylist.size()];
      boolean flag = true;
      return (com.spire.presentation.packages.spruhe[])arraylist.toArray(aspruhe);
   }

   public sprmsd(sproee sproee) {
      this.spr_u2031_ = sproee.spr_u2022_/* $VF was: spr• */();
   }

   public sprmsd(spruhe spruhe) {
      this.spr_u2031_ = new spryie(new spryee(new sprmee(spruhe)));
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      if (!(object instanceof sprcyd)) {
         return false;
      }

      sprcyd sprcyd = (sprcyd)object;
      if (this.spr_u2031_ instanceof spryie) {
         spryie spryie;
         if ((spryie = (spryie)this.spr_u2031_).spr_u2545__u21AE_/* $VF was: spr╅↮ */() != null) {
            if (spryie.spr_u2545__u21AE_/* $VF was: spr╅↮ */().spr_u21A0__u21AE_/* $VF was: spr↠↮ */().spr_u2540_/* $VF was: spr╀ */().equals(sprcyd.spr_u00AC_/* $VF was: spr¬ */())
               && this.spr_u2327__u21C7_/* $VF was: spr⌧⇇ */(sprcyd.spr_u2022_/* $VF was: spr• */(), spryie.spr_u2545__u21AE_/* $VF was: spr╅↮ */().spr_u2022_/* $VF was: spr• */())) {
               return true;
            }

            return false;
         }

         spryee spryeex = spryie.spr_u2121__u21AE_/* $VF was: spr℡↮ */();
         if (this.spr_u2327__u21C7_/* $VF was: spr⌧⇇ */(sprcyd.spr_u2019__u203B_/* $VF was: spr’※ */(), spryeex)) {
            return true;
         }
      } else {
         spryee spryee = (spryee)this.spr_u2031_;
         if (this.spr_u2327__u21C7_/* $VF was: spr⌧⇇ */(sprcyd.spr_u2019__u203B_/* $VF was: spr’※ */(), spryee)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public Object clone() {
      return new sprmsd(sproee.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_));
   }

   private boolean spr_u2327__u21C7_(spruhe arg0, spryee arg1) {
      sprmee[] var3 = arg1.spr_u2542__u2019_();

      int var4;
      for(int var10000 = var4 = 0; var10000 != var3.length; var10000 = var4) {
         sprmee var5;
         if ((var5 = var3[var4]).spr_u2502__uFEFF__u2014_() == 4 && spruhe.spr_u2531__u201C_(var5.spr_u232D__uFEFF__u2014_()).equals(arg0)) {
            return true;
         }

         ++var4;
      }

      return false;
   }
}
