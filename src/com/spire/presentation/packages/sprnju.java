package com.spire.presentation.packages;

public class sprnju extends sprvzs {
   private sprrhw spr_u2018_;
   private sprutu spr_u2020_;
   private sprgvx spr_u2026_;
   private static final sprusca spr_u203C_;
   private sprotu spr_u201D_;
   private sprrxs spr_u2031_;

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2020_ = new sprwtu(this);
      this.spr_u201D_ = new sprwqu(this);
      this.spr_u2031_ = new spreru(this);
   }

   public void spr_u2517__u2578_/* $VF was: spr┗╸ */(sprgvx sprgvx) {
      this.spr_u2026_ = sprgvx;
   }

   public sprrhw spr_u2590__u254B_/* $VF was: spr▐╋ */() {
      return this.spr_u2018_;
   }

   public sprotu spr_u233A__u2578_/* $VF was: spr⌺╸ */() {
      return this.spr_u201D_;
   }

   public sprgvx spr_u250E__u2544_/* $VF was: spr┎╄ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2018_ != null) {
         this.spr_u2018_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "ln");
      }

      sprnmga sprnmgax;
      label26: {
         if (this.spr_u2026_ != null) {
            switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(this.spr_u2026_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               case 1:

                  this.spr_u2026_.<sprttw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u2026_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label26;
               case 2:
                  this.spr_u2026_.<sprhyw>spr_u2540_/* $VF was: spr╀ */().spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, this.spr_u2026_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprnmgax = sprnmga;
                  break label26;
            }
         }

         sprnmgax = sprnmga;
      }

      sprnmgax.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprrxs spr_u2512__u2578_/* $VF was: spr┒╸ */() {
      return this.spr_u2031_;
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "ln";
      astring[1] = "effectLst";
      astring[2] = "effectDag";
      spr_u203C_ = new sprusca(astring);
   }

   public sprnju(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprutu spr_u2557__u254B_/* $VF was: spr╗╋ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label75:
         while (true) {
            int j = i;

            label73:
            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label75;
               }

               sprnju sprnju;
               switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprnju = this;
                        break;
                     } catch (Exception exception1) {
                        j = i;
                        exception1.printStackTrace();
                        continue;
                     }
                  case 1:
                     try {
                        this.spr_u2026_ = sprgvx.spr_u2540__u2584_/* $VF was: spr╀▄ */("effectLst", new sprttw(sprlnga));
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        continue;
                     }

                     j = i;
                     continue;
                  case 2:
                     try {
                        this.spr_u2026_ = sprgvx.spr_u00AE__u2585_/* $VF was: spr®▅ */("effectDag", new sprhyw(sprlnga));
                     } catch (Exception exception3) {
                        j = i;
                        exception3.printStackTrace();
                        continue;
                     }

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
                        sprnju.spr_u2018_ = new sprrhw(sprlnga);
                        break;
                     }
                  } catch (Exception exception2) {
                     j = i;
                     exception2.printStackTrace();
                     continue label73;
                  }
               }

               j = i;
            }

            return;
         }
      }
   }

   public sprnju() {
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   private void spr_u232D__u2578_(com.spire.presentation.packages.sprrhw arg0) {
      this.spr_u2018_ = arg0;
      return;
   }

   public static void spr_u257B__u2578_(com.spire.presentation.packages.sprnju arg0, com.spire.presentation.packages.sprrhw arg1) {
      arg0.spr_u232D__u2578_((com.spire.presentation.packages.sprrhw)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprgvx spr_u258A__u254B_(com.spire.presentation.packages.sprnju arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = arg0.spr_u257C__u254B_((java.lang.String)(arg1));
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprrhw spr_u2247__u2578_(com.spire.presentation.packages.sprnju arg0) {
      com.spire.presentation.packages.sprrhw recoveredValue0 = arg0.spr_u00A9__u2578_();
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprrhw spr_u00A9__u2578_() {
      com.spire.presentation.packages.sprrhw recoveredValue0 = ((com.spire.presentation.packages.sprnju)(this)).spr_u2018_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprucda.spr_u2156__u201C_((java.lang.String)(("Tuwb;tu~;'wu%;~w~v~uo;xzu;y~;z\u007f\u007f~\u007f5"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprrhw recoveredValue6 = new com.spire.presentation.packages.sprrhw();
      ((com.spire.presentation.packages.sprnju)(this)).spr_u2018_ = recoveredValue6;
      com.spire.presentation.packages.sprrhw recoveredValue7 = ((com.spire.presentation.packages.sprnju)(this)).spr_u2018_;
      return (com.spire.presentation.packages.sprrhw)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprgvx spr_u257C__u254B_(java.lang.String arg0) {
      com.spire.presentation.packages.sprgvx recoveredValue0 = ((com.spire.presentation.packages.sprnju)(this)).spr_u2026_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprucda.spr_u2156__u201C_((java.lang.String)(("^}}~xoKitk~ior~h;zwi~z\u007fb;rh;rurorzwra~\u007f5"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprusca recoveredValue5 = com.spire.presentation.packages.sprnju.spr_u203C_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprusca)(recoveredValue5)).spr_u2327__u2157_((java.lang.String)(arg0));
      switch (recoveredValue6) {
         case 1: {
         com.spire.presentation.packages.sprnju recoveredValue7 = (com.spire.presentation.packages.sprnju)(this);
         looprecoveredValue8: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprnju recoveredValue9 = (com.spire.presentation.packages.sprnju)(recoveredValue7);
               recoveredValue7 = recoveredValue9;
               continue looprecoveredValue8;
            } else {
               java.lang.String recoveredValue10 = "effectLst";
               com.spire.presentation.packages.sprttw recoveredValue12 = new com.spire.presentation.packages.sprttw();
               com.spire.presentation.packages.sprgvx recoveredValue13 = com.spire.presentation.packages.sprgvx.spr_u2540__u2584_((java.lang.String)(recoveredValue10), (com.spire.presentation.packages.sprttw)(recoveredValue12));
               ((com.spire.presentation.packages.sprnju)(recoveredValue7)).spr_u2026_ = recoveredValue13;
               com.spire.presentation.packages.sprgvx recoveredValue14 = ((com.spire.presentation.packages.sprnju)(recoveredValue7)).spr_u2026_;
               return (com.spire.presentation.packages.sprgvx)(recoveredValue14);
            }
         }
         }
         case 2: {
         java.lang.String recoveredValue15 = "effectDag";
         com.spire.presentation.packages.sprhyw recoveredValue17 = new com.spire.presentation.packages.sprhyw();
         com.spire.presentation.packages.sprgvx recoveredValue18 = com.spire.presentation.packages.sprgvx.spr_u00AE__u2585_((java.lang.String)(recoveredValue15), (com.spire.presentation.packages.sprhyw)(recoveredValue17));
         ((com.spire.presentation.packages.sprnju)(this)).spr_u2026_ = recoveredValue18;
         com.spire.presentation.packages.sprgvx recoveredValue19 = ((com.spire.presentation.packages.sprnju)(this)).spr_u2026_;
         return (com.spire.presentation.packages.sprgvx)(recoveredValue19);
         }
         default: {
         java.lang.String[] recoveredValue21;
         java.lang.String recoveredValue22;
         java.lang.String recoveredValue23;
         java.lang.String recoveredValue24;
         com.spire.presentation.packages.sprcqq recoveredValue25 = new com.spire.presentation.packages.sprcqq((switch (0) { default -> {
            recoveredValue21 = new java.lang.String[2];
            recoveredValue22 = "\u0001b9~103|3}3~\"*v";
            recoveredValue23 = com.spire.presentation.packages.sprtza.spr_u2156__u201C_((java.lang.String)(recoveredValue22));
            ((java.lang.Object[])(recoveredValue21))[0] = recoveredValue23;
            ((java.lang.Object[])(recoveredValue21))[1] = arg0;
            recoveredValue24 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue21));
            yield (java.lang.String)(recoveredValue24);
         } }));
         throw recoveredValue25;
         }
      }
   }
}
