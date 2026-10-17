package com.spire.presentation.packages;

public class sprqbu extends sprviu {
   private sprmlv spr_u00A9_;
   private sprnot spr_u2019_;
   private sprgvs spr_u00B6_;
   private sprmzw spr_u201C_;
   private sprrgv spr_u2018_;
   private sprgau spr_u2020_;
   private sprmyt spr_u2026_;
   private static final sprusca spr_u203C_;
   private sprhxt spr_u201D_;
   private sprtqs spr_u2031_;

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   @Override
   public sprgau spr_u251C__u2551_/* $VF was: spr├║ */() {
      return this.spr_u2020_;
   }

   public sprqbu() {
   }

   @Override
   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u2031_;
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "nvPicPr";
      astring[1] = "blipFill";
      astring[2] = "spPr";
      astring[3] = "style";
      astring[4] = "extLst";
      spr_u203C_ = new sprusca(astring);
   }

   @Override
   public sprhxt spr_u25D0__u2551_/* $VF was: spr◐║ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      this.spr_u2020_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "nvPicPr");
      this.spr_u201C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "blipFill");
      this.spr_u2018_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "spPr");
      if (this.spr_u00A9_ != null) {
         this.spr_u00A9_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "style");
      }

      if (this.spr_u2026_ != null) {
         this.spr_u2026_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u00B6_;
   }

   @Override
   public sprmzw spr_u2019__u2550_/* $VF was: spr’═ */() {
      return this.spr_u201C_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u2020_ = new sprgau();
      this.spr_u201C_ = new sprmzw();
      this.spr_u2018_ = new sprrgv();
   }

   @Override
   public sprmlv spr_u2156__u00AE_/* $VF was: spr⅖® */() {
      return this.spr_u00A9_;
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label71:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label71;
               }

               switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u2020_ = new sprgau(sprlnga);
                     j = i;
                     break;
                  case 1:
                     try {
                        this.spr_u201C_ = new sprmzw(sprlnga);
                     } catch (Exception exception2) {
                        j = i;
                        exception2.printStackTrace();
                        break;
                     }

                     j = i;
                     break;
                  case 2:
                     try {
                        this.spr_u2018_ = new sprrgv(sprlnga);
                     } catch (Exception exception1) {
                        j = i;
                        exception1.printStackTrace();
                        break;
                     }

                     j = i;
                     break;
                  case 3:
                     try {
                        this.spr_u00A9_ = new sprmlv(sprlnga);
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        break;
                     }

                     j = i;
                     break;
                  case 4:
                     this.spr_u2026_ = new sprmyt(sprlnga);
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

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2019_ = new sprnot() {
         @Override
         public sprmlv spr_u322F__u20E0__u00AE_/* $VF was: spr㈯⃠® */() {
            return sprqbu.this.spr_u2046__u2550_/* $VF was: spr⁆═ */();
         }
      };
      this.spr_u201D_ = new sprobu(this);
      this.spr_u2031_ = new sprhyt(this);
      this.spr_u00B6_ = new sprbyt(this);
   }

   @Override
   public sprnot spr_u2020__u2551_/* $VF was: spr†║ */() {
      return this.spr_u2019_;
   }

   @Override
   public sprrgv spr_u2021__u2551_/* $VF was: spr‡║ */() {
      return this.spr_u2018_;
   }

   @Override
   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u2026_;
   }

   public sprqbu(sprlnga sprlnga) {
      super(sprlnga);
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static void spr_u232C__u2551_(com.spire.presentation.packages.sprqbu arg0, com.spire.presentation.packages.sprmlv arg1) {
      arg0.spr_u2512__u2551_((com.spire.presentation.packages.sprmlv)(arg1));
      return;
   }

   public static void spr_u25A6__u2553_(com.spire.presentation.packages.sprqbu arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   private void spr_u2512__u2551_(com.spire.presentation.packages.sprmlv arg0) {
      this.spr_u00A9_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.sprncu spr_u251F__u2551_(com.spire.presentation.packages.sprqbu arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprmlv spr_u25D1__u2551_(com.spire.presentation.packages.sprqbu arg0) {
      com.spire.presentation.packages.sprmlv recoveredValue0 = arg0.spr_u2046__u2550_();
      return recoveredValue0;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprmyt recoveredValue0 = (com.spire.presentation.packages.sprmyt)(arg0);
      this.spr_u2026_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprmyt recoveredValue0 = ((com.spire.presentation.packages.sprqbu)(this)).spr_u2026_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(("iEJR\u0006DHN\u0006\u0017CSRgU_\u0018\u000bCGCFCER\u000bEJH\u000bDN\u0006JBOCO\b"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprmyt recoveredValue6 = new com.spire.presentation.packages.sprmyt();
      ((com.spire.presentation.packages.sprqbu)(this)).spr_u2026_ = recoveredValue6;
      com.spire.presentation.packages.sprmyt recoveredValue7 = ((com.spire.presentation.packages.sprqbu)(this)).spr_u2026_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprmlv spr_u2046__u2550_() {
      com.spire.presentation.packages.sprmlv recoveredValue0 = ((com.spire.presentation.packages.sprqbu)(this)).spr_u00A9_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprnuia.spr_u2156__u201C_((java.lang.String)(("XY{N7XyR7\u000bdCn[r\t7R{RzRyC7TvY7Ur\u0017vSsRs\u0019"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprmlv recoveredValue6 = new com.spire.presentation.packages.sprmlv();
      ((com.spire.presentation.packages.sprqbu)(this)).spr_u00A9_ = recoveredValue6;
      com.spire.presentation.packages.sprmlv recoveredValue7 = ((com.spire.presentation.packages.sprqbu)(this)).spr_u00A9_;
      return (com.spire.presentation.packages.sprmlv)(recoveredValue7);
   }
}
