package com.spire.presentation.packages;

import com.spire.presentation.TabAlignmentType;

public class spriuu extends sprvzs {
   private static final sprusca spr_u2020_;
   private TabAlignmentType spr_u2026_;
   private double spr_u203C_;
   public static final TabAlignmentType spr_u201D_ = TabAlignmentType.LEFT;
   public static final double spr_u2031_ = Double.NaN;

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u203C_ = Double.NaN;
      this.spr_u2026_ = spr_u201D_;
   }

   public spriuu(sprlnga sprlnga) {
      super(sprlnga);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public spriuu() {
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (!sprssja.spr_u2122__u233C__uFEFF__u2014_/* $VF was: spr™⌼﻿— */(this.spr_u203C_)) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "pos", spruwga.spr_u25A5__u06E9__uFEFF__u2014_/* $VF was: spr▥۩﻿— */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u203C_ * 12700.0), 14))
         );
      }

      if (this.spr_u2026_ != spr_u201D_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("algn", sprdws.spr_u2155__u2555_/* $VF was: spr⅕╕ */(this.spr_u2026_));
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public void spr_u2524__u2578_/* $VF was: spr┤╸ */(TabAlignmentType tabalignmenttype) {
      this.spr_u2026_ = tabalignmenttype;
   }

   public TabAlignmentType spr_u3028__u254B_/* $VF was: spr〨╋ */() {
      return this.spr_u2026_;
   }

   public void spr_u2528__u2550_/* $VF was: spr┨═ */(double d0) {
      this.spr_u203C_ = d0;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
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

               switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  default:
                     byte b0;
                     j = b0 = 1;
               }
            }

            return;
         }
      }
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "pos";
      astring[1] = "algn";
      spr_u2020_ = new sprusca(astring);
   }

   public double spr_u2154__u2550_/* $VF was: spr⅔═ */() {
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
                   switch (spr_u2020_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 0: {
                           this.spr_u203C_ = (double)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 12700.0;
                           sprlnga2 = reader;
                           continue block5;
                       }
                       case 1: {
                           this.spr_u2026_ = sprdws.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block5;
                       }
                   }
                   break;
               }
           }
       }
}
