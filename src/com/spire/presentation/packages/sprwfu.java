package com.spire.presentation.packages;

public class sprwfu extends sprwdu {
   private sprhxt spr_u2019_;
   private sprtqs spr_u00B6_;
   private static final sprusca spr_u201C_;
   private sprnot spr_u2018_;
   private sprngu spr_u2020_;
   private sprmlv spr_u2026_;
   private sprgvs spr_u203C_;
   private sprmyt spr_u201D_;
   private sprrgv spr_u2031_;

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "nvCxnSpPr";
      astring[1] = "spPr";
      astring[2] = "style";
      astring[3] = "extLst";
      spr_u201C_ = new sprusca(astring);
   }

   @Override
   public sprnot spr_u2020__u2551_/* $VF was: spr†║ */() {
      return this.spr_u2018_;
   }

   @Override
   public sprmlv spr_u2156__u00AE_/* $VF was: spr⅖® */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u2020_ = new sprngu();
      this.spr_u2031_ = new sprrgv();
   }

   @Override
   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u00B6_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      this.spr_u2020_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "nvCxnSpPr");
      this.spr_u2031_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "spPr");
      if (this.spr_u2026_ != null) {
         this.spr_u2026_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "style");
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprwfu() {
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         boolean b0 = false;
         boolean j = !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */();
         boolean a = sprlnga.spr_u00A7_/* $VF was: spr§ */();
         boolean k = sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15;
         boolean l = sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s);
         

         while (b0 && j || a) {
            if (k && l) {
               break;
            }

            label74: {
               b0 = false;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1) {
                  switch (spr_u201C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                     case 0:

                        this.spr_u2020_ = new sprngu(sprlnga);
                        sprlnga = sprlnga;
                        break label74;
                     case 1:
                        try {
                           this.spr_u2031_ = new sprrgv(sprlnga);
                        } catch (Exception exception1) {
                           sprlnga = sprlnga;
                           exception1.printStackTrace();
                           break label74;
                        }

                        sprlnga = sprlnga;
                        break label74;
                     case 2:
                        try {
                           this.spr_u2026_ = new sprmlv(sprlnga);
                        } catch (Exception exception) {
                           sprlnga = sprlnga;
                           exception.printStackTrace();
                           break label74;
                        }

                        sprlnga = sprlnga;
                        break label74;
                     case 3:
                        this.spr_u201D_ = new sprmyt(sprlnga);
                        sprlnga = sprlnga;
                        break label74;
                     default:
                        b0 = true;
                  }
               }

               sprlnga = sprlnga;
            }

            j = !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */();
            a = sprlnga.spr_u00A7_/* $VF was: spr§ */();
            k = sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15;
            l = sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s);
            
         }
      }
   }

   @Override
   public sprngu spr_u3004__u2550_/* $VF was: spr〄═ */() {
      return this.spr_u2020_;
   }

   @Override
   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2018_ = new sprayt(this);
      this.spr_u2019_ = new sprqau(this);
      this.spr_u00B6_ = new sprrau(this);
      this.spr_u203C_ = new sprzyt(this);
   }

   @Override
   public sprhxt spr_u25D0__u2551_/* $VF was: spr◐║ */() {
      return this.spr_u2019_;
   }

   public sprwfu(sprlnga sprlnga) {
      super(sprlnga);
   }

   @Override
   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u203C_;
   }

   @Override
   public sprrgv spr_u2021__u2551_/* $VF was: spr‡║ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static void spr_u2328__u254B_(com.spire.presentation.packages.sprwfu arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   public static void spr_u2507__u254B_(com.spire.presentation.packages.sprwfu arg0, com.spire.presentation.packages.sprmlv arg1) {
      arg0.spr_u2512__u2551_((com.spire.presentation.packages.sprmlv)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprmlv spr_u253E__u2550_(com.spire.presentation.packages.sprwfu arg0) {
      com.spire.presentation.packages.sprmlv recoveredValue0 = arg0.spr_u2046__u2550_();
      return recoveredValue0;
   }

   private void spr_u2512__u2551_(com.spire.presentation.packages.sprmlv arg0) {
      this.spr_u2026_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.sprncu spr_u2530__u254B_(com.spire.presentation.packages.sprwfu arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprmyt recoveredValue0 = (com.spire.presentation.packages.sprmyt)(arg0);
      this.spr_u201D_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprmlv spr_u2046__u2550_() {
      com.spire.presentation.packages.sprmlv recoveredValue0 = ((com.spire.presentation.packages.sprwfu)(this)).spr_u2026_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprxjg.spr_u2156__u201C_((java.lang.String)(("\n\u001a)\re\u001b+\u0011eH6\u0000<\u0018 Je\u0011)\u0011(\u0011+\u0000e\u0017$\u001ae\u0016 T$\u0010!\u0011!Z"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprmlv recoveredValue6 = new com.spire.presentation.packages.sprmlv();
      ((com.spire.presentation.packages.sprwfu)(this)).spr_u2026_ = recoveredValue6;
      com.spire.presentation.packages.sprmlv recoveredValue7 = ((com.spire.presentation.packages.sprwfu)(this)).spr_u2026_;
      return (com.spire.presentation.packages.sprmlv)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprmyt recoveredValue0 = ((com.spire.presentation.packages.sprwfu)(this)).spr_u201D_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprpch.spr_u2156__u201C_((java.lang.String)(("\u0003d sle\"ol6)r8F?~r*)f)g)d8*/k\"*.olk(n)nb"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprmyt recoveredValue6 = new com.spire.presentation.packages.sprmyt();
      ((com.spire.presentation.packages.sprwfu)(this)).spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprmyt recoveredValue7 = ((com.spire.presentation.packages.sprwfu)(this)).spr_u201D_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }
}
