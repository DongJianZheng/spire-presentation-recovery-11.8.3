package com.spire.presentation.packages;

public class sprsuv extends sprvzs {
   private spritv spr_u201C_;
   private sprmtv spr_u2018_;
   private sprtqs spr_u2020_;
   private sprgvs spr_u2026_;
   private sprzzv spr_u203C_;
   private static final sprusca spr_u201D_;
   private sprffw spr_u2031_;

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "graphicFrameLocks");
      }

      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u203C_;
   }

   public sprsuv(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) throws Exception {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label51:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label51;
               }

               switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u2031_ = new sprffw(sprlnga);
                     j = i;
                     break;
                  case 1:
                     this.spr_u203C_ = new sprzzv(sprlnga);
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

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u2026_;
   }

   public sprmtv spr_u257F__u257D_/* $VF was: spr╿╽ */() {
      return this.spr_u2018_;
   }

   public sprsuv() {
   }

   public spritv spr_u2022__u257E_/* $VF was: spr•╾ */() {
      return this.spr_u201C_;
   }

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u2020_;
   }

   public sprffw spr_u2515__u257E_/* $VF was: spr┕╾ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2018_ = new sprqsv(this);
      this.spr_u201C_ = new sprstv(this);
      this.spr_u2020_ = new spraaw(this);
      this.spr_u2026_ = new sprzyv(this);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "graphicFrameLocks";
      astring[1] = "extLst";
      spr_u201D_ = new sprusca(astring);
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static com.spire.presentation.packages.sprncu spr_u258F__u257D_(com.spire.presentation.packages.sprsuv arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   private void spr_u2122__u257D_(com.spire.presentation.packages.sprffw arg0) {
      this.spr_u2031_ = arg0;
      return;
   }

   public static void spr_u251F__u257D_(com.spire.presentation.packages.sprsuv arg0, com.spire.presentation.packages.sprffw arg1) {
      arg0.spr_u2122__u257D_((com.spire.presentation.packages.sprffw)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprffw spr_u215F__u257D_(com.spire.presentation.packages.sprsuv arg0) {
      com.spire.presentation.packages.sprffw recoveredValue0 = arg0.spr_u253D__u257E_();
      return recoveredValue0;
   }

   public static void spr_u2446__u257E_(com.spire.presentation.packages.sprsuv arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprzzv recoveredValue0 = (com.spire.presentation.packages.sprzzv)(arg0);
      this.spr_u203C_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprffw spr_u253D__u257E_() {
      com.spire.presentation.packages.sprffw recoveredValue0 = ((com.spire.presentation.packages.sprsuv)(this)).spr_u2031_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprmzo.spr_u2156__u201C_((java.lang.String)(("7Z\u0014MX[\u0016QX\b\u001fF\u0019D\u0010]\u001br\nU\u0015Q4[\u001b_\u000b\nXQ\u0014Q\u0015Q\u0016@XW\u0019ZXV\u001d\u0014\u0019P\u001cQ\u001c\u001a"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprffw recoveredValue6 = new com.spire.presentation.packages.sprffw();
      ((com.spire.presentation.packages.sprsuv)(this)).spr_u2031_ = recoveredValue6;
      com.spire.presentation.packages.sprffw recoveredValue7 = ((com.spire.presentation.packages.sprsuv)(this)).spr_u2031_;
      return (com.spire.presentation.packages.sprffw)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprzzv recoveredValue0 = ((com.spire.presentation.packages.sprsuv)(this)).spr_u203C_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("\u0006R%EiS'Yi\u0000,D=p:Hw\u001c,P,Q,R=\u001c*]'\u001c+Yi]-X,Xg"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprzzv recoveredValue6 = new com.spire.presentation.packages.sprzzv();
      ((com.spire.presentation.packages.sprsuv)(this)).spr_u203C_ = recoveredValue6;
      com.spire.presentation.packages.sprzzv recoveredValue7 = ((com.spire.presentation.packages.sprsuv)(this)).spr_u203C_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }
}
