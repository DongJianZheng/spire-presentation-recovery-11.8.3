package com.spire.presentation.packages;

public class sprcbu extends spraqs {
   private sprlau spr_u00B6_;
   private sprgnw spr_u201C_;
   private sprgvs spr_u2018_;
   private static final sprusca spr_u2020_;
   private sprvrx<sprgvx> spr_u2026_;
   private sprrxs spr_u203C_;
   private sprzzv spr_u201D_;
   private sprtqs spr_u2031_;

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "nvGrpSpPr";
      astring[1] = "grpSpPr";
      astring[2] = "sp";
      astring[3] = "grpSp";
      astring[4] = "extLst";
      spr_u2020_ = new sprusca(astring);
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2026_ = new sprvrx<>();
   }

   @Override
   public sprrxs spr_u00AE__u2556_/* $VF was: spr®╖ */() {
      return this.spr_u203C_;
   }

   @Override
   public sprgnw spr_u2519__u2556_/* $VF was: spr┙╖ */() {
      return this.spr_u201C_;
   }

   public void spr_u3028__u2556_/* $VF was: spr〨╖ */(sprgvx sprgvx) {
      this.spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx);
   }

   public sprcbu() {
   }

   @Override
   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         while (i != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */()) {
            if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15 && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s)) {
               break;
            }

            i = 0;
            if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1) {
               switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u00B6_ = new sprlau(sprlnga);
                     break;
                  case 1:
                     try {
                        this.spr_u201C_ = new sprgnw(sprlnga);
                     } catch (Exception exception) {
                        exception.printStackTrace();
                     }
                     break;
                  case 2:
                     sprjtt sprjtt = new sprjtt(sprlnga);
                     this.spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("sp", sprjtt));
                     break;
                  case 3:
                     sprcbu sprcbu = new sprcbu(sprlnga);
                     this.spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgvx.spr_u2501__u2585_/* $VF was: spr━▅ */("grpSp", sprcbu));
                     break;
                  case 4:
                     this.spr_u201D_ = new sprzzv(sprlnga);
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   @Override
   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      this.spr_u00B6_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("dsp", sprnmga, "nvCxnSpPr");
      this.spr_u201C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("dsp", sprnmga, "nvCxnSpPr");

      for (sprgvx sprgvx : this.spr_u2026_) {
         switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
            case 2:

               sprgvx.<sprjtt>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("dsp", sprnmga, sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               break;
            case 3:
               sprgvx.<sprcbu>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("dsp", sprnmga, sprgvx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
         }
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("dsp", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprcbu(sprlnga sprlnga) {
      super(sprlnga);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u00B6_ = new sprlau();
      this.spr_u201C_ = new sprgnw();
   }

   @Override
   public sprgvx[] spr_u2518__u2556_/* $VF was: spr┘╖ */() {
      sprvrx sprvrx = this.spr_u2026_;
      sprgvx[] asprgvx = new sprgvx[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprgvx[])sprvrx.toArray(asprgvx);
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u203C_ = new sprpcu(this);
      this.spr_u2031_ = new sprmau(this);
      this.spr_u2018_ = new sprizt(this);
   }

   @Override
   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u201D_;
   }

   @Override
   public spruiu spr_u2157__u2557_/* $VF was: spr⅗╗ */() {
      return this.spr_u00B6_;
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static void spr_u2525__u254B_(com.spire.presentation.packages.sprcbu arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprncu spr_u2538__u2550_(com.spire.presentation.packages.sprcbu arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprgvx spr_u2326__u254B_(com.spire.presentation.packages.sprcbu arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = arg0.spr_u25A6__u2557_((java.lang.String)(arg1));
      return recoveredValue0;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprzzv recoveredValue0 = (com.spire.presentation.packages.sprzzv)(arg0);
      this.spr_u201D_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprzzv recoveredValue0 = ((com.spire.presentation.packages.sprcbu)(this)).spr_u201D_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprzqh.spr_u2156__u201C_((java.lang.String)(("KBhU$CjI$\u0010aTp`wX:\fa@aAaBp\fgMj\ffI$M`HaH*"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprzzv recoveredValue6 = new com.spire.presentation.packages.sprzzv();
      ((com.spire.presentation.packages.sprcbu)(this)).spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprzzv recoveredValue7 = ((com.spire.presentation.packages.sprcbu)(this)).spr_u201D_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprgvx spr_u25A6__u2557_(java.lang.String arg0) {
      com.spire.presentation.packages.sprusca recoveredValue0 = com.spire.presentation.packages.sprcbu.spr_u2020_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprusca)(recoveredValue0)).spr_u2327__u2157_((java.lang.String)(arg0));
      switch (recoveredValue1) {
         case 2: {
         java.lang.String recoveredValue2 = "sp";
         java.lang.String recoveredValue3 = (java.lang.String)(recoveredValue2);
         looprecoveredValue4: while (true) {
            if (0 != 0) {
               java.lang.String recoveredValue5 = (java.lang.String)(recoveredValue3);
               recoveredValue3 = recoveredValue5;
               continue looprecoveredValue4;
            } else {
               com.spire.presentation.packages.sprjtt recoveredValue7 = new com.spire.presentation.packages.sprjtt();
               com.spire.presentation.packages.sprgvx recoveredValue8 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue3), (com.spire.presentation.packages.sprvzs)(recoveredValue7));
               com.spire.presentation.packages.sprgvx recoveredValue9 = recoveredValue8;
               com.spire.presentation.packages.sprvrx recoveredValue10 = ((com.spire.presentation.packages.sprcbu)(this)).spr_u2026_;
               ((com.spire.presentation.packages.sprvrx)(recoveredValue10)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue9));
               return (com.spire.presentation.packages.sprgvx)(recoveredValue9);
            }
         }
         }
         case 3: {
         java.lang.String recoveredValue11 = "grpSp";
         com.spire.presentation.packages.sprcbu recoveredValue13 = new com.spire.presentation.packages.sprcbu();
         com.spire.presentation.packages.sprgvx recoveredValue14 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue11), (com.spire.presentation.packages.sprvzs)(recoveredValue13));
         com.spire.presentation.packages.sprgvx recoveredValue15 = recoveredValue14;
         com.spire.presentation.packages.sprvrx recoveredValue16 = ((com.spire.presentation.packages.sprcbu)(this)).spr_u2026_;
         ((com.spire.presentation.packages.sprvrx)(recoveredValue16)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue15));
         return (com.spire.presentation.packages.sprgvx)(recoveredValue15);
         }
         default: {
         java.lang.String[] recoveredValue18;
         java.lang.String recoveredValue19;
         java.lang.String recoveredValue20;
         java.lang.String recoveredValue21;
         com.spire.presentation.packages.sprcqq recoveredValue22 = new com.spire.presentation.packages.sprcqq((switch (0) { default -> {
            recoveredValue18 = new java.lang.String[2];
            recoveredValue19 = "L3t/|a~-~,~/o{;";
            recoveredValue20 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue19));
            ((java.lang.Object[])(recoveredValue18))[0] = recoveredValue20;
            ((java.lang.Object[])(recoveredValue18))[1] = arg0;
            recoveredValue21 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue18));
            yield (java.lang.String)(recoveredValue21);
         } }));
         throw recoveredValue22;
         }
      }
   }
}
