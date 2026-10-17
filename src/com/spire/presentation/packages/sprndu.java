package com.spire.presentation.packages;

public class sprndu extends sprvzs {
   private sprnyt spr_u2020_;
   private sprgvs spr_u2026_;
   private String spr_u203C_;
   private sprtqs spr_u201D_;
   private static final sprusca spr_u2031_;

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("r:id", this.spr_u203C_);
      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public void spr_u2158__u2555_/* $VF was: spr⅘╕ */(String s) {
      this.spr_u203C_ = s;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201D_ = new sprdgu(this);
      this.spr_u2026_ = new sprieu(this);
   }

   public String spr_u2510__u2555_/* $VF was: spr┐╕ */() {
      return this.spr_u203C_;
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

               switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u2020_ = new sprnyt(sprlnga);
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

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u201D_;
   }

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u2026_;
   }

   public sprndu() {
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "extLst";
      astring[1] = "r:id";
      spr_u2031_ = new sprusca(astring);
   }

   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   public sprndu(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   private void spr_u322E__u20DE__u2556_(sprlnga reader) {
      while (reader.spr_u252D__u2542_()) {
         if ("xmlns".equals(reader.spr_u258D__u250F_())) {
            continue;
         }
         if (spr_u2031_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader)) == 1) {
            this.spr_u203C_ = reader.spr_u2540_();
         }
      }
      reader.spr_u2042__u2542_();
   }


   private void spr_u252D__u2556_(sprncu value) {
      this.spr_u2020_ = (sprnyt)value;
   }

   private sprncu spr_u2155__u2557_() {
      if (this.spr_u2020_ != null) {
         throw new sprcqq(sprvye.spr_u2156__u201C_("2\u0003\u0011\u0014]\u0002\u0013\b]Q\u0018\u0015\t!\u000e\u0019CM\u0018\u0001\u0018\u0000\u0018\u0003\tM\u001e\f\u0013M\u001f\b]\f\u0019\t\u0018\tS"));
      }
      this.spr_u2020_ = new sprnyt();
      return this.spr_u2020_;
   }

   public static sprncu spr_uFE3C__u2550_(sprndu owner) {
      return owner.spr_u2155__u2557_();
   }

   public static void spr_u21AE__u2551_(sprndu owner, sprncu value) {
      owner.spr_u252D__u2556_(value);
   }
}
