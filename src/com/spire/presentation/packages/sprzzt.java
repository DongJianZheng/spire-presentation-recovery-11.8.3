package com.spire.presentation.packages;

public class sprzzt extends sprvzs {
   private boolean spr_u203C_;
   private static final sprusca spr_u201D_;
   public static final boolean spr_u2031_ = false;

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u203C_ = false;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u203C_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("thruBlk", this.spr_u203C_ ? "1" : "0");
      }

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

               switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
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
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "thruBlk";
      spr_u201D_ = new sprusca(astring);
   }

   public boolean spr_u2031__u2550_/* $VF was: spr‱═ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprzzt() {
   }

   public sprzzt(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public void spr_u215A__u2551_/* $VF was: spr⅚║ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   private void spr_u322E__u20DE__u2556_(sprlnga reader) {
      while (reader.spr_u252D__u2542_()) {
         if ("xmlns".equals(reader.spr_u258D__u250F_())) {
            continue;
         }
         if (spr_u201D_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader)) == 0) {
            this.spr_u203C_ = spruwga.spr_u250E__u3020_(reader.spr_u2540_());
         }
      }
      reader.spr_u2042__u2542_();
   }

}
