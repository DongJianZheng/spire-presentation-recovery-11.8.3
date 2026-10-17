package com.spire.presentation.packages;

public class sprqxv extends sprvzs {
   private sprvkv spr_u2018_;
   private sprtjv spr_u2020_;
   public static final int spr_u2026_ = sprqxv.spr_u201D_;
   private static final sprusca spr_u203C_;
   private static int spr_u201D_;
   private sprakv spr_u2031_;

   public void spr_u252B__u257E_/* $VF was: spr┫╾ */(int i) {
      spr_u201D_ = i;
   }

   public sprtjv spr_u2504__u257D_/* $VF was: spr┄╽ */() {
      return this.spr_u2020_;
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "fillToRect";
      astring[1] = "path";
      spr_u203C_ = new sprusca(astring);
   }

   public int spr_u233C__u224B_/* $VF was: spr⌼≋ */() {
      return spr_u201D_;
   }

   public sprqxv(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label57:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label57;
               }

               switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        while (true) {
                           if (true) {
                              this.spr_u2020_ = new sprtjv(sprlnga);
                              break;
                           }
                        }
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        break;
                     }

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

   public sprqxv() {
   }

   public sprakv spr_u258A__u257D_/* $VF was: spr▊╽ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      spr_u201D_ = spr_u2026_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2031_ = new sprvsv(this);
      this.spr_u2018_ = new sprntv(this);
   }

   public sprvkv spr_u2502__u257E_/* $VF was: spr│╾ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (spr_u201D_ != spr_u2026_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("path", sprssu.spr_u25CF__u2555_/* $VF was: spr●╕ */(spr_u201D_));
      }

      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "fillToRect");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           block3: while (true) {
               sprlnga sprlnga2 = reader;
               block4: while (sprlnga2.spr_u252D__u2542_()) {
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u203C_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 1: {
                           sprlnga sprlnga3 = reader;
                           sprlnga2 = sprlnga3;
                           spr_u201D_ = sprssu.spr_u251E__u2512_((String)sprlnga3.spr_u2540_());
                           continue block4;
                       }
                   }
                   continue block3;
               }
               break;
           }
           reader.spr_u2042__u2542_();
       }

   public static com.spire.presentation.packages.sprtjv spr_u2120__u257D_(com.spire.presentation.packages.sprqxv arg0) {
      com.spire.presentation.packages.sprtjv recoveredValue0 = arg0.spr_u252E__u257E_();
      return recoveredValue0;
   }

   private void spr_u2519__u257E_(com.spire.presentation.packages.sprtjv arg0) {
      this.spr_u2020_ = arg0;
      return;
   }

   public static void spr_u2543__u257D_(com.spire.presentation.packages.sprqxv arg0, com.spire.presentation.packages.sprtjv arg1) {
      arg0.spr_u2519__u257E_((com.spire.presentation.packages.sprtjv)(arg1));
      return;
   }

   private com.spire.presentation.packages.sprtjv spr_u252E__u257E_() {
      com.spire.presentation.packages.sprtjv recoveredValue0 = ((com.spire.presentation.packages.sprqxv)(this)).spr_u2020_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprhzo.spr_u2156__u201C_((java.lang.String)(("9%\u001a2V$\u0018.Vw\u0010\"\u001a'\"$$.\u0015?Hk\u0013'\u0013&\u0013%\u0002k\u0015*\u0018k\u0014.V*\u0012/\u0013/X"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprtjv recoveredValue6 = new com.spire.presentation.packages.sprtjv();
      ((com.spire.presentation.packages.sprqxv)(this)).spr_u2020_ = recoveredValue6;
      com.spire.presentation.packages.sprtjv recoveredValue7 = ((com.spire.presentation.packages.sprqxv)(this)).spr_u2020_;
      return (com.spire.presentation.packages.sprtjv)(recoveredValue7);
   }
}
