package com.spire.presentation.packages;

public class sprjvv extends sprvzs {
   private float spr_u2020_;
   public static final float spr_u2026_ = Float.NaN;
   private sprtwx spr_u203C_;
   public static final sprtwx spr_u201D_ = sprtwx.spr_u2018_;
   private static final sprusca spr_u2031_;

   public sprjvv() {
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label36:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label36;
               }

               switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  default:
                     byte b0;
                     j = b0 = 1;
               }
            }

            return;
         }
      }
   }

   public float spr_u251F__u257F_/* $VF was: spr┟╿ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2020_ = Float.NaN;
      this.spr_u203C_ = spr_u201D_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (!sprpaia.spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(this.spr_u2020_)) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "ang", spruwga.spr_u2527__u06E9__uFEFF__u2014_/* $VF was: spr┧۩﻿— */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u2020_ * 60000.0F), 14))
         );
      }

      if (this.spr_u203C_ != spr_u201D_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("scaled", this.spr_u203C_ == sprtwx.spr_u2026_ ? "1" : "0");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public void spr_u2013__u257F_/* $VF was: spr–╿ */(sprtwx sprtwx) {
      this.spr_u203C_ = sprtwx;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "ang";
      astring[1] = "scaled";
      spr_u2031_ = new sprusca(astring);
   }

   public sprjvv(sprlnga sprlnga) {
      super(sprlnga);
   }

   public void spr_u2020__u257F_/* $VF was: spr†╿ */(float f) {
      this.spr_u2020_ = f;
   }

   public sprtwx spr_u2581__u2547_/* $VF was: spr▁╇ */() {
      return this.spr_u203C_;
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block5: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u2031_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 0: {
                           this.spr_u2020_ = (float)spruwga.spr_u244A__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 60000.0f;
                           sprlnga2 = reader;
                           continue block5;
                       }
                       case 1: {
                           this.spr_u203C_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_()) ? sprtwx.spr_u2026_ : sprtwx.spr_u2020_;
                           sprlnga2 = reader;
                           continue block5;
                       }
                   }
                   break;
               }
           }
       }
}
