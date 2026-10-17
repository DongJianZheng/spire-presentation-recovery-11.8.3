package com.spire.presentation.packages;

public class sprqww extends sprvzs {
   private sprhpw spr_u2020_;
   private sprhpw spr_u2026_;
   private boolean spr_u203C_;
   public static final boolean spr_u201D_ = true;
   private static final sprusca spr_u2031_;

   public void spr_u257B__u2580_/* $VF was: spr╻▀ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public sprhpw spr_u2543__u2580_/* $VF was: spr╃▀ */() {
      return this.spr_u2026_;
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "clrFrom";
      astring[1] = "clrTo";
      astring[2] = "useA";
      spr_u2031_ = new sprusca(astring);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (!this.spr_u203C_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("useA", this.spr_u203C_ ? "1" : "0");
      }

      this.spr_u2020_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "clrFrom");
      this.spr_u2026_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "clrTo");
      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public boolean spr_u2587__u2580_/* $VF was: spr▇▀ */() {
      return this.spr_u203C_;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label69:
         while (true) {
            int j = i;

            label67:
            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label69;
               }

               sprqww sprqww;
               switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprqww = this;
                        break;
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }
                  case 1:
                     try {
                        this.spr_u2026_ = new sprhpw(sprlnga);
                     } catch (Exception exception2) {
                        j = i;
                        exception2.printStackTrace();
                        continue;
                     }

                     j = i;
                     continue;
                  default:
                     byte b0;
                     j = b0 = 1;
                     continue;
               }

               while (true) {
                  try {
                     if (true) {
                        sprqww.spr_u2020_ = new sprhpw(sprlnga);
                        break;
                     }
                  } catch (Exception exception1) {
                     j = i;
                     exception1.printStackTrace();
                     continue label67;
                  }
               }

               j = i;
            }

            return;
         }
      }
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u203C_ = true;
   }

   public sprqww() {
   }

   public sprqww(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprhpw spr_u2539__u2580_/* $VF was: spr┹▀ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u2020_ = new sprhpw();
      this.spr_u2026_ = new sprhpw();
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
                   switch (spr_u2031_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 2: {
                           this.spr_u203C_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block4;
                       }
                   }
                   break;
               }
           }
       }
}
