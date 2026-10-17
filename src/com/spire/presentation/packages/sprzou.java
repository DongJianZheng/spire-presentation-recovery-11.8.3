package com.spire.presentation.packages;

public class sprzou extends sprvzs {
   private static final sprusca spr_u2020_;
   private sprzzv spr_u2026_;
   private String spr_u203C_;
   private sprgvs spr_u201D_;
   private sprtqs spr_u2031_;

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("r:link", this.spr_u203C_);
      if (this.spr_u2026_ != null) {
         this.spr_u2026_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "extLst";
      astring[1] = "r:link";
      spr_u2020_ = new sprusca(astring);
   }

   public sprzou() {
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u2026_;
   }

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2031_ = new sprgtu(this);
      this.spr_u201D_ = new sprlnu(this);
   }

   public String spr_u2544__u254B_/* $VF was: spr╄╋ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label50:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label50;
               }

               switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u2026_ = new sprzzv(sprlnga);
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

   public void spr_u2579__u254B_/* $VF was: spr╹╋ */(String s) {
      this.spr_u203C_ = s;
   }

   public sprzou(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   private void spr_u322E__u20DE__u2556_(sprlnga reader) {
      while (reader.spr_u252D__u2542_()) {
         if ("xmlns".equals(reader.spr_u258D__u250F_())) {
            continue;
         }
         if (spr_u2020_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader)) == 1) {
            this.spr_u203C_ = reader.spr_u2540_();
         }
      }
      reader.spr_u2042__u2542_();
   }


   private void spr_u252D__u2556_(sprncu value) {
      this.spr_u2026_ = (sprzzv)value;
   }

   private sprncu spr_u2155__u2557_() {
      if (this.spr_u2026_ != null) {
         throw new sprcqq(sprnraa.spr_u2156__u201C_("\u0011P2G~Q0[~\u0002;F*r-J`\u001e;R;S;P*\u001e=_0\u001e<[~_:Z;Zp"));
      }
      this.spr_u2026_ = new sprzzv();
      return this.spr_u2026_;
   }

   public static sprncu spr_u2444__u2578_(sprzou owner) {
      return owner.spr_u2155__u2557_();
   }

   public static void spr_u257E__u254B_(sprzou owner, sprncu value) {
      owner.spr_u252D__u2556_(value);
   }
}
