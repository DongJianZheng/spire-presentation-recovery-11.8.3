package com.spire.presentation.packages;

public class sprxjt extends sprvzs {
   private String spr_u2020_;
   public static final sprowq spr_u2026_ = sprowq.spr_u203C_;
   private static final sprusca spr_u203C_;
   private sprybt spr_u201D_;
   private sprowq spr_u2031_;

   public String spr_u2502__u2553_/* $VF was: spr│╓ */() {
      return this.spr_u2020_;
   }

   public sprowq spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2031_ != spr_u2026_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("type", sprbus.spr_u2525__u2555_/* $VF was: spr┥╕ */(this.spr_u2031_));
      }

      if (this.spr_u2020_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("cmd", this.spr_u2020_);
      }

      this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "cBhvr");
      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprybt spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u201D_ = new sprybt();
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2031_ = spr_u2026_;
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

               switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        while (true) {
                           if (true) {
                              this.spr_u201D_ = new sprybt(sprlnga);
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

   public void spr_uFE3B__u2553_/* $VF was: spr︻╓ */(String s) {
      this.spr_u2020_ = s;
   }

   public sprxjt() {
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "cBhvr";
      astring[1] = "type";
      astring[2] = "cmd";
      spr_u203C_ = new sprusca(astring);
   }

   public sprxjt(sprlnga sprlnga) {
      super(sprlnga);
   }

   public void spr_u251B__u2553_/* $VF was: spr┛╓ */(sprowq sprowq) {
      this.spr_u2031_ = sprowq;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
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
                   switch (spr_u203C_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 1: {
                           this.spr_u2031_ = sprbus.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block5;
                       }
                       case 2: {
                           this.spr_u2020_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block5;
                       }
                   }
                   break;
               }
           }
       }
}
