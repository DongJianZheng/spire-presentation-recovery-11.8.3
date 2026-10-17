package com.spire.presentation.packages;

public class sprnyw extends sprvzs {
   private boolean spr_u2020_;
   private static final sprusca spr_u2026_;
   public static final double spr_u203C_ = 0.0;
   public static final boolean spr_u201D_ = true;
   private double spr_u2031_;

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

               switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  default:
                     byte b0;
                     j = b0 = 1;
               }
            }

            return;
         }
      }
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   public double spr_u2589__u257C_/* $VF was: spr▉╼ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2031_ = 0.0;
      this.spr_u2020_ = true;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2031_ != 0.0) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "rad", spruwga.spr_u2030__u21A1__uFEFF__u2014_/* $VF was: spr‰↡﻿— */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u2031_ * 12700.0), 14))
         );
      }

      if (!this.spr_u2020_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("grow", this.spr_u2020_ ? "1" : "0");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "rad";
      astring[1] = "grow";
      spr_u2026_ = new sprusca(astring);
   }

   public sprnyw(sprlnga sprlnga) {
      super(sprlnga);
   }

   public void spr_u2019__u257C_/* $VF was: spr’╼ */(double d0) {
      this.spr_u2031_ = d0;
   }

   public void spr_u2155__u2580_/* $VF was: spr⅕▀ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public boolean spr_u2339__u2581_/* $VF was: spr⌹▁ */() {
      return this.spr_u2020_;
   }

   public sprnyw() {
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
                   switch (spr_u2026_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 0: {
                           this.spr_u2031_ = (double)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 12700.0;
                           sprlnga2 = reader;
                           continue block5;
                       }
                       case 1: {
                           this.spr_u2020_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block5;
                       }
                   }
                   break;
               }
           }
       }
}
