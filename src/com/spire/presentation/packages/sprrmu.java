package com.spire.presentation.packages;

public class sprrmu extends sprvzs {
   private double spr_u2026_;
   private double spr_u203C_;
   private double spr_u201D_;
   private static final sprusca spr_u2031_;

   public void spr_uFE3B__u2578_/* $VF was: spr︻╸ */(double d0) {
      this.spr_u201D_ = d0;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2026_ = this.spr_u201D_ = Double.NaN;
      this.spr_u203C_ = Double.NaN;
   }

   public sprrmu(sprlnga sprlnga) {
      super(sprlnga);
   }

   public void spr_u2550__u2578_/* $VF was: spr═╸ */(double d0) {
      this.spr_u203C_ = d0;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
         "dx", spruwga.spr_u25A5__u06E9__uFEFF__u2014_/* $VF was: spr▥۩﻿— */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u201D_ * 12700.0), 14))
      );
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
         "dy", spruwga.spr_u25A5__u06E9__uFEFF__u2014_/* $VF was: spr▥۩﻿— */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u2026_ * 12700.0), 14))
      );
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
         "dz", spruwga.spr_u25A5__u06E9__uFEFF__u2014_/* $VF was: spr▥۩﻿— */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u203C_ * 12700.0), 14))
      );
      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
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

   public void spr_u2522__u2578_/* $VF was: spr┢╸ */(double d0) {
      this.spr_u2026_ = d0;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   public double spr_u3180__u253D_/* $VF was: sprㆀ┽ */() {
      return this.spr_u2026_;
   }

   public sprrmu() {
   }

   public double spr_u2595__u253E_/* $VF was: spr▕┾ */() {
      return this.spr_u201D_;
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "dx";
      astring[1] = "dy";
      astring[2] = "dz";
      spr_u2031_ = new sprusca(astring);
   }

   public double spr_u251A__u2544_/* $VF was: spr┚╄ */() {
      return this.spr_u203C_;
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
                   switch (spr_u2031_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 0: {
                           this.spr_u201D_ = (double)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 12700.0;
                           sprlnga2 = reader;
                           continue block6;
                       }
                       case 1: {
                           this.spr_u2026_ = (double)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 12700.0;
                           sprlnga2 = reader;
                           continue block6;
                       }
                       case 2: {
                           this.spr_u203C_ = (double)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 12700.0;
                           sprlnga2 = reader;
                           continue block6;
                       }
                   }
                   break;
               }
           }
       }
}
