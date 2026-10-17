package com.spire.presentation.packages;

public class sprxet extends sprvzs {
   private long spr_u2026_;
   public static final long spr_u203C_ = 0L;
   private static final sprusca spr_u201D_;
   private sprjht spr_u2031_;

   public sprjht spr_u21C6__u2555_/* $VF was: spr⇆╕ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u2031_ = new sprjht();
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2026_, 10) != spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(0L, 10)) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("lvl", spruwga.spr_u2023__u06E9__uFEFF__u2014_/* $VF was: spr‣۩﻿— */(this.spr_u2026_));
      }

      this.spr_u2031_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "tnLst");
      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprxet(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public void spr_u244A__u2555_/* $VF was: spr⑊╕ */(long i) {
      this.spr_u2026_ = i;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   public long spr_u2511__u2555_/* $VF was: spr┑╕ */() {
      return this.spr_u2026_;
   }

   public sprxet() {
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "tnLst";
      astring[1] = "lvl";
      spr_u201D_ = new sprusca(astring);
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2026_ = 0L;
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label57:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label57;
               }

               switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        while (true) {
                           if (true) {
                              this.spr_u2031_ = new sprjht(sprlnga);
                              break;
                           }
                        }
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        break;
                     }

                     j = i;
                     break;
                  default:
                     byte b0;
                     j = b0 = 1;
               }
            }

            return;
         }
      }
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block4: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u201D_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 1: {
                           this.spr_u2026_ = spresca.spr_u250C__u2158_((Object)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()), (int)11);
                           sprlnga2 = reader;
                           continue block4;
                       }
                   }
                   break;
               }
           }
       }
}
