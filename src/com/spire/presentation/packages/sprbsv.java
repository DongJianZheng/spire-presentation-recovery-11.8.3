package com.spire.presentation.packages;

public class sprbsv extends sprvzs {
   private boolean spr_u2019_;
   public static final boolean spr_u00B6_ = false;
   private sprzzv spr_u201C_;
   private sprgvs spr_u2018_;
   private static final sprusca spr_u2020_;
   private sprclv spr_u2026_;
   private sprmwv spr_u203C_;
   private sprruv spr_u201D_;
   private sprtqs spr_u2031_;

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2019_ = false;
   }

   public sprbsv() {
   }

   public sprbsv(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201D_ = new sprecw(this);
      this.spr_u203C_ = new sprhsv(this);
      this.spr_u2031_ = new sprztv(this);
      this.spr_u2018_ = new sprwwv(this);
   }

   public sprruv spr_u2521__u257D_/* $VF was: spr┡╽ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2019_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("txBox", this.spr_u2019_ ? "1" : "0");
      }

      if (this.spr_u2026_ != null) {
         this.spr_u2026_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "spLocks");
      }

      if (this.spr_u201C_ != null) {
         this.spr_u201C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public boolean spr_u224B__u257E_/* $VF was: spr≋╾ */() {
      return this.spr_u2019_;
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "spLocks";
      astring[1] = "extLst";
      astring[2] = "txBox";
      spr_u2020_ = new sprusca(astring);
   }

   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u201C_;
   }

   public sprclv spr_u2512__u257D_/* $VF was: spr┒╽ */() {
      return this.spr_u2026_;
   }

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u2018_;
   }

   public void spr_u2327__u257D_/* $VF was: spr⌧╽ */(boolean i) {
      this.spr_u2019_ = (boolean)i;
   }

   public sprmwv spr_u2449__u257D_/* $VF was: spr⑉╽ */() {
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

         label63:
         while (true) {
            int j = i;

            label61:
            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label63;
               }

               sprbsv sprbsv;
               switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprbsv = this;
                        break;
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }
                  case 1:
                     this.spr_u201C_ = new sprzzv(sprlnga);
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
                        sprbsv.spr_u2026_ = new sprclv(sprlnga);
                        break;
                     }
                  } catch (Exception exception1) {
                     j = i;
                     exception1.printStackTrace();
                     continue label61;
                  }
               }

               j = i;
            }

            return;
         }
      }
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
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
                   switch (spr_u2020_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 2: {
                           this.spr_u2019_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block4;
                       }
                   }
                   break;
               }
           }
       }

   private void spr_u232B__u257D_(com.spire.presentation.packages.sprclv arg0) {
      this.spr_u2026_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.sprncu spr_u322D__u20DF__u257D_(com.spire.presentation.packages.sprbsv arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprclv spr_u21AE__u257E_(com.spire.presentation.packages.sprbsv arg0) {
      com.spire.presentation.packages.sprclv recoveredValue0 = arg0.spr_u2507__u257E_();
      return recoveredValue0;
   }

   public static void spr_u2447__u257D_(com.spire.presentation.packages.sprbsv arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   public static void spr_u2584__u257D_(com.spire.presentation.packages.sprbsv arg0, com.spire.presentation.packages.sprclv arg1) {
      arg0.spr_u232B__u257D_((com.spire.presentation.packages.sprclv)(arg1));
      return;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprzzv recoveredValue0 = (com.spire.presentation.packages.sprzzv)(arg0);
      this.spr_u201C_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprzzv recoveredValue0 = ((com.spire.presentation.packages.sprbsv)(this)).spr_u201C_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprugb.spr_u2156__u201C_((java.lang.String)(("A>b).?`5.lk(z\u001c}$0pk<k=k>zpm1`pl5.1j4k4 "))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprzzv recoveredValue6 = new com.spire.presentation.packages.sprzzv();
      ((com.spire.presentation.packages.sprbsv)(this)).spr_u201C_ = recoveredValue6;
      com.spire.presentation.packages.sprzzv recoveredValue7 = ((com.spire.presentation.packages.sprbsv)(this)).spr_u201C_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprclv spr_u2507__u257E_() {
      com.spire.presentation.packages.sprclv recoveredValue0 = ((com.spire.presentation.packages.sprbsv)(this)).spr_u2026_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprnnp.spr_u2156__u201C_((java.lang.String)(("\u0011&21~'0-~t-8\u0012'=#-v~-2-3-0<~+?&~*;h?,:-:f"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprclv recoveredValue6 = new com.spire.presentation.packages.sprclv();
      ((com.spire.presentation.packages.sprbsv)(this)).spr_u2026_ = recoveredValue6;
      com.spire.presentation.packages.sprclv recoveredValue7 = ((com.spire.presentation.packages.sprbsv)(this)).spr_u2026_;
      return (com.spire.presentation.packages.sprclv)(recoveredValue7);
   }
}
