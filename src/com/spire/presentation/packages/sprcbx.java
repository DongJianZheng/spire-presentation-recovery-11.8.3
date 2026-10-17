package com.spire.presentation.packages;

public class sprcbx extends sprvzs {
   public static final double spr_u201C_ = 6.0;
   public static final double spr_u2018_ = 6.0;
   private static final sprusca spr_u2020_;
   private int spr_u2026_;
   private double spr_u203C_;
   private double spr_u201D_;
   public static final int spr_u2031_ = spreku.spr_u251E__u2512_/* $VF was: spr┞┒ */("circle");

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u201D_ = 6.0;
      this.spr_u203C_ = 6.0;
      this.spr_u2026_ = spr_u2031_;
   }

   public double spr_u2521__u203B_/* $VF was: spr┡※ */() {
      return this.spr_u201D_;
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

   public void spr_u2578__u257A_/* $VF was: spr╸╺ */(double d0) {
      this.spr_u203C_ = d0;
   }

   public void spr_u2587__u257D_/* $VF was: spr▇╽ */(int i) {
      this.spr_u2026_ = i;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u201D_ != 6.0) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "w", spruwga.spr_u25A5__u06E9__uFEFF__u2014_/* $VF was: spr▥۩﻿— */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u201D_ * 12700.0), 14))
         );
      }

      if (this.spr_u203C_ != 6.0) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "h", spruwga.spr_u25A5__u06E9__uFEFF__u2014_/* $VF was: spr▥۩﻿— */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u203C_ * 12700.0), 14))
         );
      }

      if (this.spr_u2026_ != spr_u2031_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("prst", spruws.spr_u25CF__u2555_/* $VF was: spr●╕ */(this.spr_u2026_));
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public int spr_u06E9__u2578_/* $VF was: spr۩╸ */() {
      return this.spr_u2026_;
   }

   public double spr_u2507__u2046_/* $VF was: spr┇⁆ */() {
      return this.spr_u203C_;
   }

   public sprcbx() {
   }

   public void spr_uFEFF__u2014__u257D_/* $VF was: spr﻿—╽ */(double d0) {
      this.spr_u201D_ = d0;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprcbx(sprlnga sprlnga) {
      super(sprlnga);
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "w";
      astring[1] = "h";
      astring[2] = "prst";
      spr_u2020_ = new sprusca(astring);
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block6: while (true) {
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
                           this.spr_u201D_ = (double)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 12700.0;
                           sprlnga2 = reader;
                           continue block6;
                       }
                       case 1: {
                           this.spr_u203C_ = (double)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 12700.0;
                           sprlnga2 = reader;
                           continue block6;
                       }
                       case 2: {
                           this.spr_u2026_ = spruws.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block6;
                       }
                   }
                   break;
               }
           }
       }
}
