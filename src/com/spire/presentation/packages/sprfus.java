package com.spire.presentation.packages;

public class sprfus extends sprvzs {
   public sprtqs spr_u00B6_;
   private sprnyt spr_u201C_;
   private spruhu spr_u2018_;
   public sprgvs spr_u2020_;
   public sprdys spr_u2026_;
   public sprars spr_u203C_;
   private sprxlu spr_u201D_;
   private static final sprusca spr_u2031_;

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label70:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label70;
               }

               switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     label61: {
                        try {
                        } catch (Exception exception1) {
                           exception1.printStackTrace();
                           break label61;
                        }

                        while (true) {
                           try {
                              if (true) {
                                 this.spr_u201D_ = new sprxlu(sprlnga);
                                 break;
                              }
                           } catch (Exception exception2) {
                              exception2.printStackTrace();
                              break;
                           }
                        }
                     }

                     byte b1;
                     j = b1 = 1;
                     break;
                  case 1:
                     try {
                        this.spr_u2018_ = new spruhu(sprlnga);
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        break;
                     }

                     j = i;
                     break;
                  case 2:
                     this.spr_u201C_ = new sprnyt(sprlnga);
                     j = i;
                     break;
                  default:
                     sprlnga.spr_u252D__u203C__uFEFF__u2014_/* $VF was: spr┭‼﻿— */();
                     byte b0;
                     j = b0 = 1;
               }
            }

            return;
         }
      }
   }

   public sprxlu spr_u2242__u2556_/* $VF was: spr≂╖ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u201D_ = new sprxlu();
   }

   public sprfus() {
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "cViewPr";
      astring[1] = "sldLst";
      astring[2] = "extLst";
      spr_u2031_ = new sprusca(astring);
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2026_ = new sprgxs(this);
      this.spr_u203C_ = new sprcys(this);
      this.spr_u00B6_ = new sprrrs(this);
      this.spr_u2020_ = new sprdxs(this);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "cViewPr");
      if (this.spr_u2018_ != null) {
         this.spr_u2018_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "sldLst");
      }

      if (this.spr_u201C_ != null) {
         this.spr_u201C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprfus(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprnyt spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u201C_;
   }

   public spruhu spr_u2581__u2556_/* $VF was: spr▁╖ */() {
      return this.spr_u2018_;
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static void spr_u2581__u2557_(com.spire.presentation.packages.sprfus arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprncu spr_u25D1__u2557_(com.spire.presentation.packages.sprfus arg0) throws java.lang.Exception {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   private void spr_u2154__u2556_(com.spire.presentation.packages.spruhu arg0) {
      this.spr_u2018_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.spruhu spr_u257C__u2557_(com.spire.presentation.packages.sprfus arg0) throws java.lang.Exception {
      com.spire.presentation.packages.spruhu recoveredValue0 = arg0.spr_u203C__u2556_();
      return recoveredValue0;
   }

   public static void spr_u257D__u2557_(com.spire.presentation.packages.sprfus arg0, com.spire.presentation.packages.spruhu arg1) {
      arg0.spr_u2154__u2556_((com.spire.presentation.packages.spruhu)(arg1));
      return;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprnyt recoveredValue0 = (com.spire.presentation.packages.sprnyt)(arg0);
      this.spr_u201C_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.spruhu spr_u203C__u2556_() throws java.lang.Exception {
      com.spire.presentation.packages.spruhu recoveredValue0 = ((com.spire.presentation.packages.sprfus)(this)).spr_u2018_;
      if (!(recoveredValue0 == null)) {
         java.lang.Exception recoveredValue4 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprriq.spr_u2156__u201C_((java.lang.String)(("JC~ZgUoBkR.\n}Zjz}B0\u0016kZk[kXz\u0016mW`\u0016lS.WjRkR "))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.spruhu recoveredValue6 = new com.spire.presentation.packages.spruhu();
      ((com.spire.presentation.packages.sprfus)(this)).spr_u2018_ = recoveredValue6;
      com.spire.presentation.packages.spruhu recoveredValue7 = ((com.spire.presentation.packages.sprfus)(this)).spr_u2018_;
      return (com.spire.presentation.packages.spruhu)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() throws java.lang.Exception {
      com.spire.presentation.packages.sprnyt recoveredValue0 = ((com.spire.presentation.packages.sprfus)(this)).spr_u201C_;
      if (!(recoveredValue0 == null)) {
         java.lang.Exception recoveredValue4 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprrica.spr_u2156__u201C_((java.lang.String)(("f(R1K>C)G9\u0002aG%V\u0011Q)\u001c}G1G0G3V}A<L}@8\u0002<F9G9\f"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprnyt recoveredValue6 = new com.spire.presentation.packages.sprnyt();
      ((com.spire.presentation.packages.sprfus)(this)).spr_u201C_ = recoveredValue6;
      com.spire.presentation.packages.sprnyt recoveredValue7 = ((com.spire.presentation.packages.sprfus)(this)).spr_u201C_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }
}
