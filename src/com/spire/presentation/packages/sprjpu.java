package com.spire.presentation.packages;

public class sprjpu extends sprvzs {
   private boolean spr_u201C_;
   private boolean spr_u2018_;
   public static final boolean spr_u2020_ = false;
   private static final sprusca spr_u2026_;
   private int spr_u203C_;
   public static final int spr_u201D_ = sprxzs.spr_u251E__u2512_/* $VF was: spr┞┒ */("l");
   public static final boolean spr_u2031_ = false;

   public void spr_u322E__u20DE__u2578_/* $VF was: spr㈮⃞╸ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "dir";
      astring[1] = "isContent";
      astring[2] = "isInverted";
      spr_u2026_ = new sprusca(astring);
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u203C_ = spr_u201D_;
      this.spr_u201C_ = false;
      this.spr_u2018_ = false;
   }

   public sprjpu() {
   }

   public void spr_u2540__u2578_/* $VF was: spr╀╸ */(boolean i) {
      this.spr_u201C_ = (boolean)i;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u203C_ != spr_u201D_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("dir", sprxzs.spr_u25CF__u2555_/* $VF was: spr●╕ */(this.spr_u203C_));
      }

      if (this.spr_u201C_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("isContent", this.spr_u201C_ ? "1" : "0");
      }

      if (this.spr_u2018_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("isInverted", this.spr_u2018_ ? "1" : "0");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprjpu(sprlnga sprlnga) throws Exception {
      super(sprlnga);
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

   public boolean spr_u25A8__u2578_/* $VF was: spr▨╸ */() {
      return this.spr_u201C_;
   }

   public void spr_u2546__u2551_/* $VF was: spr╆║ */(int i) {
      this.spr_u203C_ = i;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   public int spr_u2449__u2553_/* $VF was: spr⑉╓ */() {
      return this.spr_u203C_;
   }

   public boolean spr_u258F__u254B_/* $VF was: spr▏╋ */() {
      return this.spr_u2018_;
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
                           this.spr_u203C_ = sprxzs.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block6;
                       }
                       case 1: {
                           this.spr_u201C_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block6;
                       }
                       case 2: {
                           this.spr_u2018_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block6;
                       }
                   }
                   break;
               }
           }
       }
}
