package com.spire.presentation.packages;

public class sproaw extends sprvzs {
   public static final sprdraa spr_u2019_ = sprdraa.spr_u2328_;
   private static final sprusca spr_u00B6_;
   private sprart spr_u201C_;
   private sprart spr_u2018_;
   private sprhpw spr_u2020_;
   private sprdraa spr_u2026_;
   private sprkrt spr_u203C_;
   private sprhpw spr_u201D_;
   private sprkrt spr_u2031_;

   public sprdraa spr_u06E9__u2578_/* $VF was: spr۩╸ */() {
      return this.spr_u2026_;
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "fgClr";
      astring[1] = "bgClr";
      astring[2] = "prst";
      spr_u00B6_ = new sprusca(astring);
   }

   public sprhpw spr_u2121__u257D_/* $VF was: spr℡╽ */() {
      return this.spr_u201D_;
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

               switch (spr_u00B6_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u2020_ = new sprhpw(sprlnga);
                     j = i;
                     break;
                  case 1:
                     this.spr_u201D_ = new sprhpw(sprlnga);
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

   public void spr_u2536__u257E_/* $VF was: spr┶╾ */(sprdraa sprdraa) {
      this.spr_u2026_ = sprdraa;
   }

   public sprart spr_u2583__u257D_/* $VF was: spr▃╽ */() {
      return this.spr_u2018_;
   }

   public sprkrt spr_u2536__u257D_/* $VF was: spr┶╽ */() {
      return this.spr_u2031_;
   }

   public sproaw() {
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u203C_ = new sprgbw(this);
      this.spr_u201C_ = new sprixv(this);
      this.spr_u2031_ = new sprivv(this);
      this.spr_u2018_ = new sprcwv(this);
   }

   public sprkrt spr_u2513__u257E_/* $VF was: spr┓╾ */() {
      return this.spr_u203C_;
   }

   public sprhpw spr_u25A1__u257D_/* $VF was: spr□╽ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2026_ != spr_u2019_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("prst", spreat.spr_u2591__u2555_/* $VF was: spr░╕ */(this.spr_u2026_));
      }

      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "fgClr");
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "bgClr");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprart spr_u21A1__u257E_/* $VF was: spr↡╾ */() {
      return this.spr_u201C_;
   }

   public sproaw(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2026_ = spr_u2019_;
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
                   switch (spr_u00B6_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 2: {
                           this.spr_u2026_ = spreat.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block4;
                       }
                   }
                   break;
               }
           }
       }

   private void spr_u322C__u20DD__u257D_(com.spire.presentation.packages.sprhpw arg0) {
      this.spr_u2020_ = arg0;
      return;
   }

   private void spr_u2533__u257D_(com.spire.presentation.packages.sprhpw arg0) {
      this.spr_u201D_ = arg0;
      return;
   }

   public static void spr_u2157__u257D_(com.spire.presentation.packages.sproaw arg0, com.spire.presentation.packages.sprhpw arg1) {
      arg0.spr_u322C__u20DD__u257D_((com.spire.presentation.packages.sprhpw)(arg1));
      return;
   }

   public static void spr_u2582__u257D_(com.spire.presentation.packages.sproaw arg0, com.spire.presentation.packages.sprhpw arg1) {
      arg0.spr_u2533__u257D_((com.spire.presentation.packages.sprhpw)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprhpw spr_u2591__u257D_(com.spire.presentation.packages.sproaw arg0) {
      com.spire.presentation.packages.sprhpw recoveredValue0 = arg0.spr_u2528__u257E_();
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprhpw spr_u2018__u257E_(com.spire.presentation.packages.sproaw arg0) {
      com.spire.presentation.packages.sprhpw recoveredValue0 = arg0.spr_u00A9__u257E_();
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprhpw spr_u00A9__u257E_() {
      com.spire.presentation.packages.sprhpw recoveredValue0 = ((com.spire.presentation.packages.sproaw)(this)).spr_u201D_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.spraiaa.spr_u2156__u201C_((java.lang.String)(("\u0015+6<z*4 zy8\"\u0019)({z 6 7 41z&;+z'?e;!> >k"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprhpw recoveredValue6 = new com.spire.presentation.packages.sprhpw();
      ((com.spire.presentation.packages.sproaw)(this)).spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprhpw recoveredValue7 = ((com.spire.presentation.packages.sproaw)(this)).spr_u201D_;
      return (com.spire.presentation.packages.sprhpw)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprhpw spr_u2528__u257E_() {
      com.spire.presentation.packages.sprhpw recoveredValue0 = ((com.spire.presentation.packages.sproaw)(this)).spr_u2020_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprzmq.spr_u2156__u201C_((java.lang.String)(("i#J4\u0006\"H(\u0006q@*e!Ts\u0006(J(K(H9\u0006.G#\u0006/CmG)B(Bc"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprhpw recoveredValue6 = new com.spire.presentation.packages.sprhpw();
      ((com.spire.presentation.packages.sproaw)(this)).spr_u2020_ = recoveredValue6;
      com.spire.presentation.packages.sprhpw recoveredValue7 = ((com.spire.presentation.packages.sproaw)(this)).spr_u2020_;
      return (com.spire.presentation.packages.sprhpw)(recoveredValue7);
   }
}
