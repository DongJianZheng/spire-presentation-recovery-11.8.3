package com.spire.presentation.packages;

public class sprfpu extends sprvzs {
   private int spr_u2020_;
   public static final int spr_u2026_ = sprmrs.spr_u251E__u2512_/* $VF was: spr┞┒ */("strip");
   private int spr_u203C_;
   public static final int spr_u201D_ = sprpts.spr_u251E__u2512_/* $VF was: spr┞┒ */("in");
   private static final sprusca spr_u2031_;

   public sprfpu() {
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

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   public int spr_u2449__u2553_/* $VF was: spr⑉╓ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2020_ = spr_u2026_;
      this.spr_u203C_ = spr_u201D_;
   }

   public void spr_u2546__u2551_/* $VF was: spr╆║ */(int i) {
      this.spr_u203C_ = i;
   }

   public void spr_u2505__u2578_/* $VF was: spr┅╸ */(int i) {
      this.spr_u2020_ = i;
   }

   public sprfpu(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public int spr_u203C__u250C_/* $VF was: spr‼┌ */() {
      return this.spr_u2020_;
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "pattern";
      astring[1] = "dir";
      spr_u2031_ = new sprusca(astring);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2020_ != spr_u2026_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("pattern", sprmrs.spr_u25CF__u2555_/* $VF was: spr●╕ */(this.spr_u2020_));
      }

      if (this.spr_u203C_ != spr_u201D_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("dir", sprpts.spr_u25CF__u2555_/* $VF was: spr●╕ */(this.spr_u203C_));
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   private void spr_u322E__u20DE__u2556_(sprlnga reader) {
      while (reader.spr_u252D__u2542_()) {
         if ("xmlns".equals(reader.spr_u258D__u250F_())) {
            continue;
         }
         switch (spr_u2031_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
            case 0:
               this.spr_u2020_ = sprmrs.spr_u251E__u2512_(reader.spr_u2540_());
               break;
            case 1:
               this.spr_u203C_ = sprpts.spr_u251E__u2512_(reader.spr_u2540_());
               break;
            default:
               break;
         }
      }
      reader.spr_u2042__u2542_();
   }

}
