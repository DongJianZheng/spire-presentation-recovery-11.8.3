package com.spire.presentation.packages;

public class sprgiu extends sprseu {
   private sprgvs spr_u201C_;
   private sprsps spr_u2018_;
   private sprtqs spr_u2020_;
   private static final sprusca spr_u2026_;
   private sprwsu spr_u203C_;
   private spraiu spr_u201D_;
   private sprmyt spr_u2031_;

   @Override
   public sprwsu spr_u251E__u254B_/* $VF was: spr┞╋ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u201D_ = new spraiu();
      this.spr_u203C_ = new sprwsu();
      this.spr_u2018_ = new sprsps();
   }

   @Override
   public spraiu spr_u2534__u2550_/* $VF was: spr┴═ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprsps spr_u201C__u254B_/* $VF was: spr“╋ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "nvGraphicFramePr");
      this.spr_u203C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "xfrm");
      this.spr_u2018_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "graphic");
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2020_ = new sprtfu(this);
      this.spr_u201C_ = new sprybu(this);
   }

   public sprgiu(sprlnga sprlnga) {
      super(sprlnga);
   }

   @Override
   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u201C_;
   }

   @Override
   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label65:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label65;
               }

               switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u201D_ = new spraiu(sprlnga);
                     j = i;
                     break;
                  case 1:
                     try {
                        this.spr_u203C_ = new sprwsu(sprlnga);
                     } catch (Exception exception1) {
                        j = i;
                        exception1.printStackTrace();
                        break;
                     }

                     j = i;
                     break;
                  case 2:
                     try {
                        this.spr_u2018_ = new sprsps(sprlnga);
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        break;
                     }

                     j = i;
                     break;
                  case 3:
                     this.spr_u2031_ = new sprmyt(sprlnga);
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

   public sprgiu() {
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "nvGraphicFramePr";
      astring[1] = "xfrm";
      astring[2] = "graphic";
      astring[3] = "extLst";
      spr_u2026_ = new sprusca(astring);
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static com.spire.presentation.packages.sprncu spr_u2020__u254B_(com.spire.presentation.packages.sprgiu arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   public static void spr_u2122__u2550_(com.spire.presentation.packages.sprgiu arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprmyt recoveredValue0 = (com.spire.presentation.packages.sprmyt)(arg0);
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprmyt recoveredValue0 = ((com.spire.presentation.packages.sprgiu)(this)).spr_u2031_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprhxy.spr_u2156__u201C_((java.lang.String)(("{yXn\u0014xZr\u0014+Qo@[Gc\n7Q{QzQy@7WvZ7Vr\u0014vPsQs\u001a"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprmyt recoveredValue6 = new com.spire.presentation.packages.sprmyt();
      ((com.spire.presentation.packages.sprgiu)(this)).spr_u2031_ = recoveredValue6;
      com.spire.presentation.packages.sprmyt recoveredValue7 = ((com.spire.presentation.packages.sprgiu)(this)).spr_u2031_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }
}
