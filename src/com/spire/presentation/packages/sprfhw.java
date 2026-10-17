package com.spire.presentation.packages;

public class sprfhw extends sprvzs {
   private sprhdba spr_u201C_;
   private spreiba spr_u2018_;
   public static final spreiba spr_u2020_ = spreiba.spr_u00B6_;
   private static final sprusca spr_u2026_;
   private sprqiba spr_u203C_;
   public static final sprqiba spr_u201D_ = sprqiba.spr_u201C_;
   public static final sprhdba spr_u2031_ = sprhdba.spr_u2031_;

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprqiba spr_u2521__u203B_/* $VF was: spr┡※ */() {
      return this.spr_u203C_;
   }

   public sprhdba spr_u251A__u222F_/* $VF was: spr┚∯ */() {
      return this.spr_u201C_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2018_ != spr_u2020_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("type", sprjus.spr_u2546__u2555_/* $VF was: spr╆╕ */(this.spr_u2018_));
      }

      if (this.spr_u203C_ != spr_u201D_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("w", sprnws.spr_u2153__u2555_/* $VF was: spr⅓╕ */(this.spr_u203C_));
      }

      if (this.spr_u201C_ != spr_u2031_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("len", sprbrs.spr_u250D__u2555_/* $VF was: spr┍╕ */(this.spr_u201C_));
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public spreiba spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2018_;
   }

   public void spr_u2021__u257F_/* $VF was: spr‡╿ */(spreiba spreiba) {
      this.spr_u2018_ = spreiba;
   }

   public void spr_u253B__u257F_/* $VF was: spr┻╿ */(sprhdba sprhdba) {
      this.spr_u201C_ = sprhdba;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   public void spr_u25A6__u257F_/* $VF was: spr▦╿ */(sprqiba sprqiba) {
      this.spr_u203C_ = sprqiba;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2018_ = spr_u2020_;
      this.spr_u203C_ = spr_u201D_;
      this.spr_u201C_ = spr_u2031_;
   }

   public sprfhw(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "type";
      astring[1] = "w";
      astring[2] = "len";
      spr_u2026_ = new sprusca(astring);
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

   public sprfhw() {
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
                   switch (spr_u2026_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 0: {
                           this.spr_u2018_ = sprjus.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block6;
                       }
                       case 1: {
                           this.spr_u203C_ = sprnws.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block6;
                       }
                       case 2: {
                           this.spr_u201C_ = sprbrs.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block6;
                       }
                   }
                   break;
               }
           }
       }
}
