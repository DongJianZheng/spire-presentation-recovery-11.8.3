package com.spire.presentation.packages;

import com.spire.presentation.ParagraphEx;
import com.spire.presentation.PortionEx;

public final class sprheca implements Comparable {
   private spruhca spr_u203C_;
   public int spr_u201D_;
   public int spr_u2031_;

   public int spr_u21AE__u322F__u20E0_/* $VF was: spr↮㈯⃠ */() {
      return this.spr_u203C_.spr_u2031_[this.spr_u2031_] + this.spr_u201D_;
   }

   public sprheca(spruhca spruhca, int i, int j) {
      super();
      sprheca sprheca = this;
      this.spr_u203C_ = spruhca;
      this.spr_u2031_ = i;

      for (this.spr_u201D_ = j;
         sprheca.spr_u2031_ < this.spr_u2550__u3027_/* $VF was: spr═〧 */().getTextRanges().getCount() - 1
            && this.spr_u252F__u3027_/* $VF was: spr┯〧 */().spr_u2531__u3180_/* $VF was: spr┱ㆀ */().length() == 0;
         this.spr_u2031_++
      ) {
         sprheca = this;
      }

      this.spr_u233C__u322F__u20E0_/* $VF was: spr⌼㈯⃠ */();
   }

   public byte spr_u06E9__u322C__u20DD_/* $VF was: spr۩㈬⃝ */() {
      return (byte)((this.spr_u2517__u322C__u20DD_/* $VF was: spr┗㈬⃝ */() & 255) >> 2 & 3);
   }

   public boolean spr_u25A5__u3028_/* $VF was: spr▥〨 */() {
      return (this.spr_u2516__u2531_/* $VF was: spr┖┱ */() & 65280L) == 61440L;
   }

   public static sprheca spr_u2554__u3027_/* $VF was: spr╔〧 */(sprheca sprheca) {
      return spr_u2525__u3028_/* $VF was: spr┥〨 */(sprheca, 1);
   }

   public static sprheca spr_u322F__u20E0__u3027_/* $VF was: spr㈯⃠〧 */(spruhca spruhca) {
      ParagraphEx a;
      return (a = spruhca.spr_u2550__u3027_/* $VF was: spr═〧 */()).getTextRanges().getCount() < 1
         ? spr_u254B__u3027_/* $VF was: spr╋〧 */(spruhca)
         : new sprheca(spruhca, a.getTextRanges().getCount() - 1, a.getTextRanges().get(a.getTextRanges().getCount() - 1).spr_u2531__u3180_/* $VF was: spr┱ㆀ */().length());
   }

   public void spr_u233B__u322C__u20DD_/* $VF was: spr⌻㈬⃝ */() {
      this.spr_u2557__u322C__u20DD_/* $VF was: spr╗㈬⃝ */(1);
   }

   public static sprheca spr_u2525__u3028_/* $VF was: spr┥〨 */(sprheca sprheca, int i) {
      sprheca sprhecax = new sprheca(sprheca.spr_u203C_, sprheca.spr_u2031_, sprheca.spr_u201D_ - i);
      sprhecax.spr_u233C__u322F__u20E0_/* $VF was: spr⌼㈯⃠ */();
      return sprhecax;
   }

   public boolean spr_u2013__u3028_/* $VF was: spr–〨 */(sprheca sprheca) {
      if (this.spr_u203C_ != sprheca.spr_u203C_) {
         try {
            throw new Exception(sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\b1\u000e5\b;\u000e'\\9\u0015'\u00115\b7\u0014"));
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      this.spr_u233C__u322F__u20E0_/* $VF was: spr⌼㈯⃠ */();
      sprheca.spr_u233C__u322F__u20E0_/* $VF was: spr⌼㈯⃠ */();
      return this.spr_u2031_ == sprheca.spr_u2031_ && this.spr_u201D_ == sprheca.spr_u201D_;
   }

   public char spr_u2516__u2531_/* $VF was: spr┖┱ */() {
      return this.spr_u201D_ >= 0 && this.spr_u252F__u3027_/* $VF was: spr┯〧 */() != null && this.spr_u201D_ < this.spr_u252F__u3027_/* $VF was: spr┯〧 */().spr_u2531__u3180_/* $VF was: spr┱ㆀ */().length()
         ? this.spr_u252F__u3027_/* $VF was: spr┯〧 */().spr_u2531__u3180_/* $VF was: spr┱ㆀ */().charAt(this.spr_u201D_)
         : '\u0000';
   }

   public static sprheca spr_u3004__u3027_/* $VF was: spr〄〧 */(sprheca sprheca) {
      return spr_u25CD__u3027_/* $VF was: spr◍〧 */(sprheca, 1);
   }

      public static boolean spr_u00A9__u3028_(com.spire.presentation.packages.sprheca arg0, com.spire.presentation.packages.sprheca arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprheca)(arg0)).spr_u2046__u3028_((com.spire.presentation.packages.sprheca)(arg1));
      if (!(recoveredValue0 >= 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   @Override
   public boolean equals(Object object) {
      return object instanceof sprheca ? this.spr_u2046__u3028_/* $VF was: spr⁆〨 */((sprheca)object) == 0 : false;
   }

   public static sprheca spr_u25CD__u3027_/* $VF was: spr◍〧 */(sprheca sprheca, int i) {
      sprheca sprhecax = new sprheca(sprheca.spr_u203C_, sprheca.spr_u2031_, sprheca.spr_u201D_ + i);
      sprhecax.spr_u233C__u322F__u20E0_/* $VF was: spr⌼㈯⃠ */();
      return sprhecax;
   }

   public sprheca spr_u2122__u2042_/* $VF was: spr™⁂ */() throws CloneNotSupportedException {
      sprheca a = new sprheca();
      a.spr_u203C_ = this.spr_u203C_;
      a.spr_u201D_ = this.spr_u201D_;
      a.spr_u2031_ = this.spr_u2031_;
      return a;
   }

   public byte spr_u2551__u322C__u20DD_/* $VF was: spr║㈬⃝ */() {
      return (byte)((this.spr_u2517__u322C__u20DD_/* $VF was: spr┗㈬⃝ */() & 255) >> 4 & 3);
   }

   public boolean spr_u2122__u322C__u20DD_/* $VF was: spr™㈬⃝ */() {
      return (this.spr_u2517__u322C__u20DD_/* $VF was: spr┗㈬⃝ */() & 255 & 1) != 0;
   }

   public boolean spr_u2328__u322C__u20DD_/* $VF was: spr⌨㈬⃝ */() {
      char a;
      return (a = this.spr_u2516__u2531_/* $VF was: spr┖┱ */()) == 8211 || a == 8212 || a == '-';
   }

   public sprdyaa spr_u2156__u3027_/* $VF was: spr⅖〧 */() {
      return sprtyaa.spr_u21AE__u25A4_/* $VF was: spr↮▤ */(this.spr_u2516__u2531_/* $VF was: spr┖┱ */());
   }

   public static sprheca spr_u203C__u3028_/* $VF was: spr‼〨 */(spruhca spruhca) {
      return spr_u2525__u3028_/* $VF was: spr┥〨 */(spr_u322F__u20E0__u3027_/* $VF was: spr㈯⃠〧 */(spruhca), 1);
   }

   public sprheca() {
   }

   public void spr_u250D__u322C__u20DD_/* $VF was: spr┍㈬⃝ */(int i) {
      this.spr_u201D_ += i;
      this.spr_u233C__u322F__u20E0_/* $VF was: spr⌼㈯⃠ */();
   }

   public boolean spr_u25CF__u322C__u20DD_/* $VF was: spr●㈬⃝ */() {
      return (this.spr_u2517__u322C__u20DD_/* $VF was: spr┗㈬⃝ */() & 255 & 2) != 0;
   }

   public boolean spr_u2476__u322F__u20E0_/* $VF was: spr⑶㈯⃠ */() {
      return this.spr_u2031_ == 0 && this.spr_u201D_ == 0;
   }

   public byte spr_u2517__u322C__u20DD_/* $VF was: spr┗㈬⃝ */() {
      int a;
      return (a = this.spr_u203C_.spr_u2031_[this.spr_u2031_] + this.spr_u201D_) < this.spr_u203C_.spr_u201D_.length ? this.spr_u203C_.spr_u201D_[a] : 0;
   }

   public sprheca spr_u2444__u322F__u20E0_/* $VF was: spr⑄㈯⃠ */() {
      return this.spr_u2550__u3027_/* $VF was: spr═〧 */() == null ? this : spr_u322F__u20E0__u3027_/* $VF was: spr㈯⃠〧 */(this.spr_u203C_);
   }

   public void spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u250D__u322C__u20DD_/* $VF was: spr┍㈬⃝ */(1);
   }

   public PortionEx spr_u252F__u3027_/* $VF was: spr┯〧 */() {
      return this.spr_u203C_.spr_u2550__u3027_/* $VF was: spr═〧 */() == null ? null : this.spr_u203C_.spr_u2550__u3027_/* $VF was: spr═〧 */().getTextRanges().get(this.spr_u2031_);
   }

   public static java.lang.String spr_u00B6__u3028_(com.spire.presentation.packages.sprheca arg0, com.spire.presentation.packages.sprheca arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprheca.spr_u2020__u3028_((com.spire.presentation.packages.sprheca)(arg0), (com.spire.presentation.packages.sprheca)(arg1));
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         java.lang.String recoveredValue1 = "";
         return (java.lang.String)(recoveredValue1);
      }
      int recoveredValue2 = com.spire.presentation.packages.sprheca.spr_u2523__u3028_((com.spire.presentation.packages.sprheca)(arg1), (com.spire.presentation.packages.sprheca)(arg0));
      char[] recoveredValue3 = new char[recoveredValue2];
      char[] recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      com.spire.presentation.packages.sprheca recoveredValue7 = (com.spire.presentation.packages.sprheca)(arg0);
      looprecoveredValue8: while (true) {
         boolean recoveredValue9 = com.spire.presentation.packages.sprheca.spr_u2542__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue7), (com.spire.presentation.packages.sprheca)(arg1));
         if ((recoveredValue9 ? 1 : 0) == 0) {
            java.lang.String recoveredValue11 = new java.lang.String((char[])(recoveredValue4));
            return (java.lang.String)(recoveredValue11);
         } else {
            char recoveredValue12 = ((com.spire.presentation.packages.sprheca)(arg0)).spr_u2516__u2531_();
            char recoveredValue13 = recoveredValue12;
            int recoveredValue14 = recoveredValue6 + (1);
            recoveredValue4[recoveredValue6] = recoveredValue13;
            ((com.spire.presentation.packages.sprheca)(arg0)).spr_u258A__u00AC_();
            int recoveredValue15 = (int)(recoveredValue14);
            com.spire.presentation.packages.sprheca recoveredValue16 = (com.spire.presentation.packages.sprheca)(arg0);
            recoveredValue6 = recoveredValue15;
            recoveredValue7 = recoveredValue16;
            continue looprecoveredValue8;
         }
      }
   }

   public void spr_u2557__u322C__u20DD_/* $VF was: spr╗㈬⃝ */(int i) {
      this.spr_u201D_ -= i;
      this.spr_u233C__u322F__u20E0_/* $VF was: spr⌼㈯⃠ */();
   }

   @Override
   public int hashCode() {
      return this.spr_u203C_.spr_u2550__u3027_/* $VF was: spr═〧 */().hashCode() + (this.spr_u2031_ << 16) + (this.spr_u2031_ >> 16) + this.spr_u201D_;
   }

   public spruhca spr_u2513__u322C__u20DD_/* $VF was: spr┓㈬⃝ */() {
      return this.spr_u203C_;
   }

   @Override
   public int compareTo(Object object) {
      return this.spr_u2046__u3028_/* $VF was: spr⁆〨 */((sprheca)object);
   }

      public static int spr_u2523__u3028_(com.spire.presentation.packages.sprheca arg0, com.spire.presentation.packages.sprheca arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprheca)(arg0)).spr_u2046__u3028_((com.spire.presentation.packages.sprheca)(arg1));
      int recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprheca recoveredValue23;
      com.spire.presentation.packages.sprheca recoveredValue24;
      com.spire.presentation.packages.sprheca recoveredValue25;
      joinrecoveredValue2: {
if (recoveredValue0 >= 0) {
         recoveredValue23 = (com.spire.presentation.packages.sprheca)(arg0);
recoveredValue24 = (com.spire.presentation.packages.sprheca)(arg1);
recoveredValue25 = (com.spire.presentation.packages.sprheca)(arg0);
         break joinrecoveredValue2;
      } else {
         java.lang.Object recoveredValue4 = null;
         com.spire.presentation.packages.sprheca recoveredValue5 = (com.spire.presentation.packages.sprheca)(arg0);
         com.spire.presentation.packages.sprheca recoveredValue6 = (com.spire.presentation.packages.sprheca)(arg1);
         com.spire.presentation.packages.sprheca recoveredValue19;
         com.spire.presentation.packages.sprheca recoveredValue20;
         com.spire.presentation.packages.sprheca recoveredValue21;
         tryExitrecoveredValue7: {
   try {
            com.spire.presentation.packages.sprheca recoveredValue8 = ((com.spire.presentation.packages.sprheca)(arg0)).spr_u2122__u2042_();
            com.spire.presentation.packages.sprheca recoveredValue9 = recoveredValue8;
            com.spire.presentation.packages.sprheca recoveredValue10 = ((com.spire.presentation.packages.sprheca)(arg1)).spr_u2122__u2042_();
            com.spire.presentation.packages.sprheca recoveredValue11 = recoveredValue10;
            recoveredValue5 = (com.spire.presentation.packages.sprheca)(recoveredValue11);
            com.spire.presentation.packages.sprheca recoveredValue12 = ((com.spire.presentation.packages.sprheca)(recoveredValue9)).spr_u2122__u2042_();
            com.spire.presentation.packages.sprheca recoveredValue13 = recoveredValue12;
            recoveredValue6 = (com.spire.presentation.packages.sprheca)(recoveredValue13);
            recoveredValue19 = (com.spire.presentation.packages.sprheca)(recoveredValue11);
   recoveredValue20 = (com.spire.presentation.packages.sprheca)(recoveredValue13);
   recoveredValue21 = (com.spire.presentation.packages.sprheca)(recoveredValue11);
            break tryExitrecoveredValue7;
         } catch (java.lang.CloneNotSupportedException recoveredValue15) {
            com.spire.presentation.packages.sprheca recoveredValue16 = recoveredValue5;
            com.spire.presentation.packages.sprheca recoveredValue17 = recoveredValue6;
            ((java.lang.CloneNotSupportedException)(recoveredValue15)).printStackTrace();
            recoveredValue19 = (com.spire.presentation.packages.sprheca)(recoveredValue16);
   recoveredValue20 = (com.spire.presentation.packages.sprheca)(recoveredValue17);
   recoveredValue21 = (com.spire.presentation.packages.sprheca)(recoveredValue16);
            break tryExitrecoveredValue7;
         }
         }
         recoveredValue23 = (com.spire.presentation.packages.sprheca)(recoveredValue19);
recoveredValue24 = (com.spire.presentation.packages.sprheca)(recoveredValue20);
recoveredValue25 = (com.spire.presentation.packages.sprheca)(recoveredValue21);
         break joinrecoveredValue2;
      }
      }
      int recoveredValue26 = ((com.spire.presentation.packages.sprheca)(recoveredValue25)).spr_u201D_;
      int recoveredValue27 = ((com.spire.presentation.packages.sprheca)(recoveredValue24)).spr_u201D_;
      int recoveredValue28 = (recoveredValue26 - recoveredValue27);
      int recoveredValue29 = recoveredValue28;
      int recoveredValue30 = ((com.spire.presentation.packages.sprheca)(recoveredValue24)).spr_u2031_;
      int recoveredValue31 = recoveredValue30;
      int recoveredValue32 = (int)(recoveredValue29);
      int recoveredValue33 = (int)(recoveredValue31);
      int recoveredValue34 = (int)(recoveredValue30);
      looprecoveredValue35: while (true) {
         int recoveredValue36 = ((com.spire.presentation.packages.sprheca)(recoveredValue23)).spr_u2031_;
         if (recoveredValue34 >= recoveredValue36) {
            int recoveredValue42;
            joinrecoveredValue37: {
      if (recoveredValue1 >= 0) {
               recoveredValue42 = (int)(recoveredValue32);
               break joinrecoveredValue37;
            } else {
               int recoveredValue39 = -(recoveredValue32);
               int recoveredValue40 = recoveredValue39;
               recoveredValue42 = (int)(recoveredValue40);
               break joinrecoveredValue37;
            }
            }
            return (int)(recoveredValue42);
         } else {
            com.spire.presentation.ParagraphEx recoveredValue43 = ((com.spire.presentation.packages.sprheca)(recoveredValue24)).spr_u2550__u3027_();
            com.spire.presentation.collections.TextRangeCollection recoveredValue44 = ((com.spire.presentation.ParagraphEx)(recoveredValue43)).getTextRanges();
            com.spire.presentation.PortionEx recoveredValue45 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue44)).get((int)(recoveredValue33));
            java.lang.String recoveredValue46 = ((com.spire.presentation.PortionEx)(recoveredValue45)).spr_u2531__u3180_();
            int recoveredValue47 = recoveredValue33 + (1);
            int recoveredValue48 = ((java.lang.String)(recoveredValue46)).length();
            int recoveredValue49 = (recoveredValue32 + recoveredValue48);
            int recoveredValue50 = recoveredValue49;
            int recoveredValue51 = (int)(recoveredValue50);
            int recoveredValue52 = (int)(recoveredValue47);
            int recoveredValue53 = (int)(recoveredValue47);
            recoveredValue32 = recoveredValue51;
            recoveredValue33 = recoveredValue52;
            recoveredValue34 = recoveredValue53;
            continue looprecoveredValue35;
         }
      }
   }


   public sprheca spr_u2527__u3028_/* $VF was: spr┧〨 */() {
      return new sprheca(this.spr_u203C_, this.spr_u2031_, 0);
   }

   public static java.lang.String spr_u322C__u20DD__u3027_(com.spire.presentation.packages.sprheca[] arg0, com.spire.presentation.packages.sprheca arg1, com.spire.presentation.packages.sprdyaa[] arg2, boolean arg3) {
      com.spire.presentation.packages.sprheca recoveredValue0 = arg0[0];
      boolean recoveredValue1 = com.spire.presentation.packages.sprheca.spr_u2020__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue0), (com.spire.presentation.packages.sprheca)(arg1));
      if (!((recoveredValue1 ? 1 : 0) == 0)) {
         java.lang.String recoveredValue2 = "";
         com.spire.presentation.packages.sprdyaa recoveredValue3 = com.spire.presentation.packages.sprdyaa.spr_u2026_;
         ((java.lang.Object[])(arg2))[0] = recoveredValue3;
         return (java.lang.String)(recoveredValue2);
      }
      com.spire.presentation.packages.sprheca recoveredValue4 = arg0[0];
      com.spire.presentation.packages.sprdyaa recoveredValue5 = ((com.spire.presentation.packages.sprheca)(recoveredValue4)).spr_u2156__u3027_();
      ((java.lang.Object[])(arg2))[0] = recoveredValue5;
      java.lang.Object recoveredValue6 = null;
      java.lang.Object recoveredValue7 = null;
      com.spire.presentation.packages.sprheca recoveredValue8 = (com.spire.presentation.packages.sprheca)((com.spire.presentation.packages.sprheca)(recoveredValue6));
      java.lang.Object recoveredValue9 = (java.lang.Object)((java.lang.Object)(recoveredValue7));
      com.spire.presentation.packages.sprheca recoveredValue22;
      com.spire.presentation.packages.sprheca recoveredValue23;
      com.spire.presentation.packages.sprheca recoveredValue24;
      tryExitrecoveredValue10: {
try {
         com.spire.presentation.packages.sprheca recoveredValue11 = arg0[0];
         com.spire.presentation.packages.sprheca recoveredValue12 = ((com.spire.presentation.packages.sprheca)(recoveredValue11)).spr_u2122__u2042_();
         com.spire.presentation.packages.sprheca recoveredValue13 = recoveredValue12;
         recoveredValue8 = (com.spire.presentation.packages.sprheca)(recoveredValue13);
         com.spire.presentation.packages.sprheca recoveredValue14 = arg0[0];
         com.spire.presentation.packages.sprheca recoveredValue15 = ((com.spire.presentation.packages.sprheca)(recoveredValue14)).spr_u2122__u2042_();
         com.spire.presentation.packages.sprheca recoveredValue16 = recoveredValue15;
         recoveredValue9 = (java.lang.Object)(recoveredValue16);
         recoveredValue22 = (com.spire.presentation.packages.sprheca)(recoveredValue13);
recoveredValue23 = (com.spire.presentation.packages.sprheca)(recoveredValue16);
recoveredValue24 = (com.spire.presentation.packages.sprheca)(recoveredValue13);
         break tryExitrecoveredValue10;
      } catch (java.lang.CloneNotSupportedException recoveredValue18) {
         com.spire.presentation.packages.sprheca recoveredValue19 = recoveredValue8;
         java.lang.Object recoveredValue20 = recoveredValue9;
         ((java.lang.CloneNotSupportedException)(recoveredValue18)).printStackTrace();
         recoveredValue22 = (com.spire.presentation.packages.sprheca)(recoveredValue19);
recoveredValue23 = (com.spire.presentation.packages.sprheca)((com.spire.presentation.packages.sprheca)(recoveredValue20));
recoveredValue24 = (com.spire.presentation.packages.sprheca)(recoveredValue19);
         break tryExitrecoveredValue10;
      }
      }
      boolean recoveredValue25 = ((com.spire.presentation.packages.sprheca)(recoveredValue24)).spr_u2122__u322C__u20DD_();
      boolean recoveredValue26 = recoveredValue25;
      looprecoveredValue27: while (true) {
         ((com.spire.presentation.packages.sprheca)(recoveredValue23)).spr_u258A__u00AC_();
         com.spire.presentation.packages.sprdyaa recoveredValue28 = arg2[0];
         com.spire.presentation.packages.sprdyaa recoveredValue29 = ((com.spire.presentation.packages.sprheca)(recoveredValue23)).spr_u2156__u3027_();
         boolean recoveredValue30 = ((com.spire.presentation.packages.sprdyaa)(recoveredValue28)).equals((java.lang.Object)(recoveredValue29));
         if ((recoveredValue30 ? 1 : 0) == 0) {
            java.lang.Object recoveredValue31 = null;
            java.lang.Object recoveredValue32 = (java.lang.Object)((java.lang.Object)(recoveredValue31));
            com.spire.presentation.packages.sprheca recoveredValue41;
            com.spire.presentation.packages.sprheca recoveredValue42;
            tryExitrecoveredValue33: {
      try {
               com.spire.presentation.packages.sprheca recoveredValue34 = com.spire.presentation.packages.sprheca.spr_u2525__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue23), (int)(1));
               com.spire.presentation.packages.sprheca recoveredValue35 = ((com.spire.presentation.packages.sprheca)(recoveredValue34)).spr_u2122__u2042_();
               com.spire.presentation.packages.sprheca recoveredValue36 = recoveredValue35;
               recoveredValue32 = (java.lang.Object)(recoveredValue36);
               recoveredValue41 = (com.spire.presentation.packages.sprheca)(recoveredValue36);
      recoveredValue42 = (com.spire.presentation.packages.sprheca)(recoveredValue36);
               break tryExitrecoveredValue33;
            } catch (java.lang.CloneNotSupportedException recoveredValue38) {
               java.lang.Object recoveredValue39 = recoveredValue32;
               ((java.lang.CloneNotSupportedException)(recoveredValue38)).printStackTrace();
               recoveredValue41 = (com.spire.presentation.packages.sprheca)((com.spire.presentation.packages.sprheca)(recoveredValue39));
      recoveredValue42 = (com.spire.presentation.packages.sprheca)((com.spire.presentation.packages.sprheca)(recoveredValue39));
               break tryExitrecoveredValue33;
            }
            }
            byte recoveredValue43 = ((com.spire.presentation.packages.sprheca)(recoveredValue42)).spr_u2551__u322C__u20DD_();
            byte recoveredValue44 = recoveredValue43;
            if (recoveredValue43 == 0) {
               com.spire.presentation.packages.sprheca recoveredValue45 = arg0[0];
               int recoveredValue46 = com.spire.presentation.packages.sprheca.spr_u2523__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue23), (com.spire.presentation.packages.sprheca)(recoveredValue45));
               char[] recoveredValue47 = new char[recoveredValue46];
               char[] recoveredValue48 = recoveredValue47;
               int recoveredValue49 = 0;
               com.spire.presentation.packages.sprheca recoveredValue50 = arg0[0];
               joinrecoveredValue51: {
         if (recoveredValue50 == null) {
                  
                  break joinrecoveredValue51;
               } else {
                  com.spire.presentation.packages.sprheca recoveredValue53 = arg0[0];
                  char recoveredValue54 = ((com.spire.presentation.packages.sprheca)(recoveredValue53)).spr_u2516__u2531_();
                  if (recoveredValue54 != 8805) {
                     
                     break joinrecoveredValue51;
                  } else {
                     com.spire.presentation.packages.sprheca recoveredValue56 = arg0[0];
                     com.spire.presentation.PortionEx recoveredValue57 = ((com.spire.presentation.packages.sprheca)(recoveredValue56)).spr_u252F__u3027_();
                     if (recoveredValue57 == null) {
                        
                        break joinrecoveredValue51;
                     } else {
                        java.lang.String recoveredValue59 = "`-7\u0006T";
                        java.lang.String recoveredValue60 = com.spire.presentation.packages.sprgjy.spr_u2156__u201C_((java.lang.String)(recoveredValue59));
                        com.spire.presentation.packages.sprheca recoveredValue61 = arg0[0];
                        com.spire.presentation.PortionEx recoveredValue62 = ((com.spire.presentation.packages.sprheca)(recoveredValue61)).spr_u252F__u3027_();
                        java.lang.String recoveredValue63 = ((com.spire.presentation.PortionEx)(recoveredValue62)).getLanguage();
                        boolean recoveredValue64 = ((java.lang.String)(recoveredValue60)).equals((java.lang.Object)(recoveredValue63));
                        if ((recoveredValue64 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue51;
                        } else {
                           com.spire.presentation.packages.sprdyaa recoveredValue66 = com.spire.presentation.packages.sprdyaa.spr_u2031_;
                           ((java.lang.Object[])(arg2))[0] = recoveredValue66;
                           
                           break joinrecoveredValue51;
                        }
                     }
                  }
               }
               }
               int recoveredValue68 = (int)(recoveredValue49);
               com.spire.presentation.packages.sprheca[] recoveredValue69 = (com.spire.presentation.packages.sprheca[])(arg0);
               looprecoveredValue70: while (true) {
                  com.spire.presentation.packages.sprheca recoveredValue71 = recoveredValue69[0];
                  boolean recoveredValue72 = com.spire.presentation.packages.sprheca.spr_u2542__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue71), (com.spire.presentation.packages.sprheca)(recoveredValue23));
                  if ((recoveredValue72 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.spruhca recoveredValue73 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u2513__u322C__u20DD_();
                     byte[] recoveredValue74 = ((com.spire.presentation.packages.spruhca)(recoveredValue73)).spr_u201D_;
                     int recoveredValue75 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u21AE__u322F__u20E0_();
                     java.lang.String recoveredValue76 = com.spire.presentation.packages.sprtyaa.spr_u2502__u25A5_((char[])(recoveredValue48), (int)(recoveredValue68), (byte[])(recoveredValue74), (int)(recoveredValue75));
                     return (java.lang.String)(recoveredValue76);
                  } else {
                     com.spire.presentation.packages.sprheca recoveredValue77 = arg0[0];
                     char recoveredValue78 = ((com.spire.presentation.packages.sprheca)(recoveredValue77)).spr_u2516__u2531_();
                     char recoveredValue79 = recoveredValue78;
                     boolean recoveredValue80 = com.spire.presentation.packages.sprtyaa.spr_u2584__u25A5_((char)(recoveredValue78));
                     if ((recoveredValue80 ? 1 : 0) == 0) {
                        int recoveredValue81 = recoveredValue68 + (1);
                        recoveredValue48[recoveredValue68] = recoveredValue79;
                        com.spire.presentation.packages.sprheca recoveredValue82 = arg0[0];
                        ((com.spire.presentation.packages.sprheca)(recoveredValue82)).spr_u258A__u00AC_();
                        int recoveredValue83 = (int)(recoveredValue81);
                        com.spire.presentation.packages.sprheca[] recoveredValue84 = (com.spire.presentation.packages.sprheca[])(arg0);
                        recoveredValue68 = recoveredValue83;
                        recoveredValue69 = recoveredValue84;
                        continue looprecoveredValue70;
                     } else {
                        com.spire.presentation.packages.sprheca recoveredValue85 = arg0[0];
                        ((com.spire.presentation.packages.sprheca)(recoveredValue85)).spr_u258A__u00AC_();
                        com.spire.presentation.packages.sprheca recoveredValue86 = arg0[0];
                        boolean recoveredValue87 = com.spire.presentation.packages.sprheca.spr_u2542__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue86), (com.spire.presentation.packages.sprheca)(recoveredValue23));
                        if ((recoveredValue87 ? 1 : 0) == 0) {
                           int recoveredValue88 = recoveredValue68 + (1);
                           recoveredValue48[recoveredValue68] = recoveredValue79;
                           com.spire.presentation.packages.sprheca recoveredValue89 = arg0[0];
                           ((com.spire.presentation.packages.sprheca)(recoveredValue89)).spr_u258A__u00AC_();
                           int recoveredValue90 = (int)(recoveredValue88);
                           com.spire.presentation.packages.sprheca[] recoveredValue91 = (com.spire.presentation.packages.sprheca[])(arg0);
                           recoveredValue68 = recoveredValue90;
                           recoveredValue69 = recoveredValue91;
                           continue looprecoveredValue70;
                        } else {
                           com.spire.presentation.packages.spruhca recoveredValue92 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u2513__u322C__u20DD_();
                           byte[] recoveredValue93 = ((com.spire.presentation.packages.spruhca)(recoveredValue92)).spr_u201D_;
                           int recoveredValue94 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u21AE__u322F__u20E0_();
                           java.lang.String recoveredValue95 = com.spire.presentation.packages.sprtyaa.spr_u2502__u25A5_((char[])(recoveredValue48), (int)(recoveredValue68), (byte[])(recoveredValue93), (int)(recoveredValue94));
                           return (java.lang.String)(recoveredValue95);
                        }
                     }
                  }
               }
            } else {
               int recoveredValue96 = (recoveredValue44 & 255);
               int recoveredValue97 = (recoveredValue96 & 1);
               if (recoveredValue97 == 0) {
                  com.spire.presentation.packages.sprheca recoveredValue98 = arg0[0];
                  int recoveredValue99 = com.spire.presentation.packages.sprheca.spr_u2523__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue23), (com.spire.presentation.packages.sprheca)(recoveredValue98));
                  char[] recoveredValue100 = new char[recoveredValue99];
                  char[] recoveredValue101 = recoveredValue100;
                  int recoveredValue102 = 0;
                  com.spire.presentation.packages.sprheca recoveredValue103 = arg0[0];
                  joinrecoveredValue104: {
            if (recoveredValue103 == null) {
                     
                     break joinrecoveredValue104;
                  } else {
                     com.spire.presentation.packages.sprheca recoveredValue106 = arg0[0];
                     char recoveredValue107 = ((com.spire.presentation.packages.sprheca)(recoveredValue106)).spr_u2516__u2531_();
                     if (recoveredValue107 != 8805) {
                        
                        break joinrecoveredValue104;
                     } else {
                        com.spire.presentation.packages.sprheca recoveredValue109 = arg0[0];
                        com.spire.presentation.PortionEx recoveredValue110 = ((com.spire.presentation.packages.sprheca)(recoveredValue109)).spr_u252F__u3027_();
                        if (recoveredValue110 == null) {
                           
                           break joinrecoveredValue104;
                        } else {
                           java.lang.String recoveredValue112 = "`-7\u0006T";
                           java.lang.String recoveredValue113 = com.spire.presentation.packages.sprgjy.spr_u2156__u201C_((java.lang.String)(recoveredValue112));
                           com.spire.presentation.packages.sprheca recoveredValue114 = arg0[0];
                           com.spire.presentation.PortionEx recoveredValue115 = ((com.spire.presentation.packages.sprheca)(recoveredValue114)).spr_u252F__u3027_();
                           java.lang.String recoveredValue116 = ((com.spire.presentation.PortionEx)(recoveredValue115)).getLanguage();
                           boolean recoveredValue117 = ((java.lang.String)(recoveredValue113)).equals((java.lang.Object)(recoveredValue116));
                           if ((recoveredValue117 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue104;
                           } else {
                              com.spire.presentation.packages.sprdyaa recoveredValue119 = com.spire.presentation.packages.sprdyaa.spr_u2031_;
                              ((java.lang.Object[])(arg2))[0] = recoveredValue119;
                              
                              break joinrecoveredValue104;
                           }
                        }
                     }
                  }
                  }
                  int recoveredValue121 = (int)(recoveredValue102);
                  com.spire.presentation.packages.sprheca[] recoveredValue122 = (com.spire.presentation.packages.sprheca[])(arg0);
                  looprecoveredValue123: while (true) {
                     com.spire.presentation.packages.sprheca recoveredValue124 = recoveredValue122[0];
                     boolean recoveredValue125 = com.spire.presentation.packages.sprheca.spr_u2542__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue124), (com.spire.presentation.packages.sprheca)(recoveredValue23));
                     if ((recoveredValue125 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.spruhca recoveredValue126 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u2513__u322C__u20DD_();
                        byte[] recoveredValue127 = ((com.spire.presentation.packages.spruhca)(recoveredValue126)).spr_u201D_;
                        int recoveredValue128 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u21AE__u322F__u20E0_();
                        java.lang.String recoveredValue129 = com.spire.presentation.packages.sprtyaa.spr_u2502__u25A5_((char[])(recoveredValue101), (int)(recoveredValue121), (byte[])(recoveredValue127), (int)(recoveredValue128));
                        return (java.lang.String)(recoveredValue129);
                     } else {
                        com.spire.presentation.packages.sprheca recoveredValue130 = arg0[0];
                        char recoveredValue131 = ((com.spire.presentation.packages.sprheca)(recoveredValue130)).spr_u2516__u2531_();
                        char recoveredValue132 = recoveredValue131;
                        boolean recoveredValue133 = com.spire.presentation.packages.sprtyaa.spr_u2584__u25A5_((char)(recoveredValue131));
                        if ((recoveredValue133 ? 1 : 0) == 0) {
                           int recoveredValue134 = recoveredValue121 + (1);
                           recoveredValue101[recoveredValue121] = recoveredValue132;
                           com.spire.presentation.packages.sprheca recoveredValue135 = arg0[0];
                           ((com.spire.presentation.packages.sprheca)(recoveredValue135)).spr_u258A__u00AC_();
                           int recoveredValue136 = (int)(recoveredValue134);
                           com.spire.presentation.packages.sprheca[] recoveredValue137 = (com.spire.presentation.packages.sprheca[])(arg0);
                           recoveredValue121 = recoveredValue136;
                           recoveredValue122 = recoveredValue137;
                           continue looprecoveredValue123;
                        } else {
                           com.spire.presentation.packages.sprheca recoveredValue138 = arg0[0];
                           ((com.spire.presentation.packages.sprheca)(recoveredValue138)).spr_u258A__u00AC_();
                           com.spire.presentation.packages.sprheca recoveredValue139 = arg0[0];
                           boolean recoveredValue140 = com.spire.presentation.packages.sprheca.spr_u2542__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue139), (com.spire.presentation.packages.sprheca)(recoveredValue23));
                           if ((recoveredValue140 ? 1 : 0) == 0) {
                              int recoveredValue141 = recoveredValue121 + (1);
                              recoveredValue101[recoveredValue121] = recoveredValue132;
                              com.spire.presentation.packages.sprheca recoveredValue142 = arg0[0];
                              ((com.spire.presentation.packages.sprheca)(recoveredValue142)).spr_u258A__u00AC_();
                              int recoveredValue143 = (int)(recoveredValue141);
                              com.spire.presentation.packages.sprheca[] recoveredValue144 = (com.spire.presentation.packages.sprheca[])(arg0);
                              recoveredValue121 = recoveredValue143;
                              recoveredValue122 = recoveredValue144;
                              continue looprecoveredValue123;
                           } else {
                              com.spire.presentation.packages.spruhca recoveredValue145 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u2513__u322C__u20DD_();
                              byte[] recoveredValue146 = ((com.spire.presentation.packages.spruhca)(recoveredValue145)).spr_u201D_;
                              int recoveredValue147 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u21AE__u322F__u20E0_();
                              java.lang.String recoveredValue148 = com.spire.presentation.packages.sprtyaa.spr_u2502__u25A5_((char[])(recoveredValue101), (int)(recoveredValue121), (byte[])(recoveredValue146), (int)(recoveredValue147));
                              return (java.lang.String)(recoveredValue148);
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue149 = (int)(recoveredValue44);
                  looprecoveredValue150: while (true) {
                     ((com.spire.presentation.packages.sprheca)(recoveredValue41)).spr_u258A__u00AC_();
                     byte recoveredValue151 = ((com.spire.presentation.packages.sprheca)(recoveredValue41)).spr_u2551__u322C__u20DD_();
                     byte recoveredValue152 = recoveredValue151;
                     int recoveredValue153 = (recoveredValue151 & 255);
                     int recoveredValue154 = (recoveredValue153 & 1);
                     if (recoveredValue154 != 0) {
                        int recoveredValue155 = (int)(recoveredValue152);
                        recoveredValue149 = recoveredValue155;
                        continue looprecoveredValue150;
                     } else {
                        com.spire.presentation.packages.sprheca recoveredValue156 = (com.spire.presentation.packages.sprheca)(recoveredValue23);
                        com.spire.presentation.packages.sprheca recoveredValue165;
                        com.spire.presentation.packages.sprheca recoveredValue166;
                        tryExitrecoveredValue157: {
                  try {
                           com.spire.presentation.packages.sprheca recoveredValue158 = com.spire.presentation.packages.sprheca.spr_u25CD__u3027_((com.spire.presentation.packages.sprheca)(recoveredValue41), (int)(1));
                           com.spire.presentation.packages.sprheca recoveredValue159 = ((com.spire.presentation.packages.sprheca)(recoveredValue158)).spr_u2122__u2042_();
                           com.spire.presentation.packages.sprheca recoveredValue160 = recoveredValue159;
                           recoveredValue156 = (com.spire.presentation.packages.sprheca)(recoveredValue160);
                           recoveredValue165 = (com.spire.presentation.packages.sprheca)(recoveredValue160);
                  recoveredValue166 = (com.spire.presentation.packages.sprheca)(recoveredValue160);
                           break tryExitrecoveredValue157;
                        } catch (java.lang.CloneNotSupportedException recoveredValue162) {
                           com.spire.presentation.packages.sprheca recoveredValue163 = recoveredValue156;
                           ((java.lang.CloneNotSupportedException)(recoveredValue162)).printStackTrace();
                           recoveredValue165 = (com.spire.presentation.packages.sprheca)(recoveredValue163);
                  recoveredValue166 = (com.spire.presentation.packages.sprheca)(recoveredValue163);
                           break tryExitrecoveredValue157;
                        }
                        }
                        com.spire.presentation.packages.sprheca recoveredValue167 = arg0[0];
                        int recoveredValue168 = com.spire.presentation.packages.sprheca.spr_u2523__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue166), (com.spire.presentation.packages.sprheca)(recoveredValue167));
                        char[] recoveredValue169 = new char[recoveredValue168];
                        char[] recoveredValue170 = recoveredValue169;
                        int recoveredValue171 = 0;
                        com.spire.presentation.packages.sprheca recoveredValue172 = arg0[0];
                        joinrecoveredValue173: {
                  if (recoveredValue172 == null) {
                           
                           break joinrecoveredValue173;
                        } else {
                           com.spire.presentation.packages.sprheca recoveredValue175 = arg0[0];
                           char recoveredValue176 = ((com.spire.presentation.packages.sprheca)(recoveredValue175)).spr_u2516__u2531_();
                           if (recoveredValue176 != 8805) {
                              
                              break joinrecoveredValue173;
                           } else {
                              com.spire.presentation.packages.sprheca recoveredValue178 = arg0[0];
                              com.spire.presentation.PortionEx recoveredValue179 = ((com.spire.presentation.packages.sprheca)(recoveredValue178)).spr_u252F__u3027_();
                              if (recoveredValue179 == null) {
                                 
                                 break joinrecoveredValue173;
                              } else {
                                 java.lang.String recoveredValue181 = "`-7\u0006T";
                                 java.lang.String recoveredValue182 = com.spire.presentation.packages.sprgjy.spr_u2156__u201C_((java.lang.String)(recoveredValue181));
                                 com.spire.presentation.packages.sprheca recoveredValue183 = arg0[0];
                                 com.spire.presentation.PortionEx recoveredValue184 = ((com.spire.presentation.packages.sprheca)(recoveredValue183)).spr_u252F__u3027_();
                                 java.lang.String recoveredValue185 = ((com.spire.presentation.PortionEx)(recoveredValue184)).getLanguage();
                                 boolean recoveredValue186 = ((java.lang.String)(recoveredValue182)).equals((java.lang.Object)(recoveredValue185));
                                 if ((recoveredValue186 ? 1 : 0) == 0) {
                                    
                                    break joinrecoveredValue173;
                                 } else {
                                    com.spire.presentation.packages.sprdyaa recoveredValue188 = com.spire.presentation.packages.sprdyaa.spr_u2031_;
                                    ((java.lang.Object[])(arg2))[0] = recoveredValue188;
                                    
                                    break joinrecoveredValue173;
                                 }
                              }
                           }
                        }
                        }
                        int recoveredValue190 = (int)(recoveredValue171);
                        com.spire.presentation.packages.sprheca[] recoveredValue191 = (com.spire.presentation.packages.sprheca[])(arg0);
                        looprecoveredValue192: while (true) {
                           com.spire.presentation.packages.sprheca recoveredValue193 = recoveredValue191[0];
                           boolean recoveredValue194 = com.spire.presentation.packages.sprheca.spr_u2542__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue193), (com.spire.presentation.packages.sprheca)(recoveredValue165));
                           if ((recoveredValue194 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.spruhca recoveredValue195 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u2513__u322C__u20DD_();
                              byte[] recoveredValue196 = ((com.spire.presentation.packages.spruhca)(recoveredValue195)).spr_u201D_;
                              int recoveredValue197 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u21AE__u322F__u20E0_();
                              java.lang.String recoveredValue198 = com.spire.presentation.packages.sprtyaa.spr_u2502__u25A5_((char[])(recoveredValue170), (int)(recoveredValue190), (byte[])(recoveredValue196), (int)(recoveredValue197));
                              return (java.lang.String)(recoveredValue198);
                           } else {
                              com.spire.presentation.packages.sprheca recoveredValue199 = arg0[0];
                              char recoveredValue200 = ((com.spire.presentation.packages.sprheca)(recoveredValue199)).spr_u2516__u2531_();
                              char recoveredValue201 = recoveredValue200;
                              boolean recoveredValue202 = com.spire.presentation.packages.sprtyaa.spr_u2584__u25A5_((char)(recoveredValue200));
                              if ((recoveredValue202 ? 1 : 0) == 0) {
                                 int recoveredValue203 = recoveredValue190 + (1);
                                 recoveredValue170[recoveredValue190] = recoveredValue201;
                                 com.spire.presentation.packages.sprheca recoveredValue204 = arg0[0];
                                 ((com.spire.presentation.packages.sprheca)(recoveredValue204)).spr_u258A__u00AC_();
                                 int recoveredValue205 = (int)(recoveredValue203);
                                 com.spire.presentation.packages.sprheca[] recoveredValue206 = (com.spire.presentation.packages.sprheca[])(arg0);
                                 recoveredValue190 = recoveredValue205;
                                 recoveredValue191 = recoveredValue206;
                                 continue looprecoveredValue192;
                              } else {
                                 com.spire.presentation.packages.sprheca recoveredValue207 = arg0[0];
                                 ((com.spire.presentation.packages.sprheca)(recoveredValue207)).spr_u258A__u00AC_();
                                 com.spire.presentation.packages.sprheca recoveredValue208 = arg0[0];
                                 boolean recoveredValue209 = com.spire.presentation.packages.sprheca.spr_u2542__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue208), (com.spire.presentation.packages.sprheca)(recoveredValue165));
                                 if ((recoveredValue209 ? 1 : 0) == 0) {
                                    int recoveredValue210 = recoveredValue190 + (1);
                                    recoveredValue170[recoveredValue190] = recoveredValue201;
                                    com.spire.presentation.packages.sprheca recoveredValue211 = arg0[0];
                                    ((com.spire.presentation.packages.sprheca)(recoveredValue211)).spr_u258A__u00AC_();
                                    int recoveredValue212 = (int)(recoveredValue210);
                                    com.spire.presentation.packages.sprheca[] recoveredValue213 = (com.spire.presentation.packages.sprheca[])(arg0);
                                    recoveredValue190 = recoveredValue212;
                                    recoveredValue191 = recoveredValue213;
                                    continue looprecoveredValue192;
                                 } else {
                                    com.spire.presentation.packages.spruhca recoveredValue214 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u2513__u322C__u20DD_();
                                    byte[] recoveredValue215 = ((com.spire.presentation.packages.spruhca)(recoveredValue214)).spr_u201D_;
                                    int recoveredValue216 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u21AE__u322F__u20E0_();
                                    java.lang.String recoveredValue217 = com.spire.presentation.packages.sprtyaa.spr_u2502__u25A5_((char[])(recoveredValue170), (int)(recoveredValue190), (byte[])(recoveredValue215), (int)(recoveredValue216));
                                    return (java.lang.String)(recoveredValue217);
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            boolean recoveredValue218 = com.spire.presentation.packages.sprheca.spr_u2542__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue23), (com.spire.presentation.packages.sprheca)(arg1));
            if ((recoveredValue218 ? 1 : 0) == 0) {
               java.lang.Object recoveredValue219 = null;
               java.lang.Object recoveredValue220 = (java.lang.Object)((java.lang.Object)(recoveredValue219));
               com.spire.presentation.packages.sprheca recoveredValue229;
               com.spire.presentation.packages.sprheca recoveredValue230;
               tryExitrecoveredValue221: {
         try {
                  com.spire.presentation.packages.sprheca recoveredValue222 = com.spire.presentation.packages.sprheca.spr_u2525__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue23), (int)(1));
                  com.spire.presentation.packages.sprheca recoveredValue223 = ((com.spire.presentation.packages.sprheca)(recoveredValue222)).spr_u2122__u2042_();
                  com.spire.presentation.packages.sprheca recoveredValue224 = recoveredValue223;
                  recoveredValue220 = (java.lang.Object)(recoveredValue224);
                  recoveredValue229 = (com.spire.presentation.packages.sprheca)(recoveredValue224);
         recoveredValue230 = (com.spire.presentation.packages.sprheca)(recoveredValue224);
                  break tryExitrecoveredValue221;
               } catch (java.lang.CloneNotSupportedException recoveredValue226) {
                  java.lang.Object recoveredValue227 = recoveredValue220;
                  ((java.lang.CloneNotSupportedException)(recoveredValue226)).printStackTrace();
                  recoveredValue229 = (com.spire.presentation.packages.sprheca)((com.spire.presentation.packages.sprheca)(recoveredValue227));
         recoveredValue230 = (com.spire.presentation.packages.sprheca)((com.spire.presentation.packages.sprheca)(recoveredValue227));
                  break tryExitrecoveredValue221;
               }
               }
               byte recoveredValue231 = ((com.spire.presentation.packages.sprheca)(recoveredValue230)).spr_u2551__u322C__u20DD_();
               byte recoveredValue232 = recoveredValue231;
               if (recoveredValue231 == 0) {
                  com.spire.presentation.packages.sprheca recoveredValue233 = arg0[0];
                  int recoveredValue234 = com.spire.presentation.packages.sprheca.spr_u2523__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue23), (com.spire.presentation.packages.sprheca)(recoveredValue233));
                  char[] recoveredValue235 = new char[recoveredValue234];
                  char[] recoveredValue236 = recoveredValue235;
                  int recoveredValue237 = 0;
                  com.spire.presentation.packages.sprheca recoveredValue238 = arg0[0];
                  joinrecoveredValue239: {
            if (recoveredValue238 == null) {
                     
                     break joinrecoveredValue239;
                  } else {
                     com.spire.presentation.packages.sprheca recoveredValue241 = arg0[0];
                     char recoveredValue242 = ((com.spire.presentation.packages.sprheca)(recoveredValue241)).spr_u2516__u2531_();
                     if (recoveredValue242 != 8805) {
                        
                        break joinrecoveredValue239;
                     } else {
                        com.spire.presentation.packages.sprheca recoveredValue244 = arg0[0];
                        com.spire.presentation.PortionEx recoveredValue245 = ((com.spire.presentation.packages.sprheca)(recoveredValue244)).spr_u252F__u3027_();
                        if (recoveredValue245 == null) {
                           
                           break joinrecoveredValue239;
                        } else {
                           java.lang.String recoveredValue247 = "`-7\u0006T";
                           java.lang.String recoveredValue248 = com.spire.presentation.packages.sprgjy.spr_u2156__u201C_((java.lang.String)(recoveredValue247));
                           com.spire.presentation.packages.sprheca recoveredValue249 = arg0[0];
                           com.spire.presentation.PortionEx recoveredValue250 = ((com.spire.presentation.packages.sprheca)(recoveredValue249)).spr_u252F__u3027_();
                           java.lang.String recoveredValue251 = ((com.spire.presentation.PortionEx)(recoveredValue250)).getLanguage();
                           boolean recoveredValue252 = ((java.lang.String)(recoveredValue248)).equals((java.lang.Object)(recoveredValue251));
                           if ((recoveredValue252 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue239;
                           } else {
                              com.spire.presentation.packages.sprdyaa recoveredValue254 = com.spire.presentation.packages.sprdyaa.spr_u2031_;
                              ((java.lang.Object[])(arg2))[0] = recoveredValue254;
                              
                              break joinrecoveredValue239;
                           }
                        }
                     }
                  }
                  }
                  int recoveredValue256 = (int)(recoveredValue237);
                  com.spire.presentation.packages.sprheca[] recoveredValue257 = (com.spire.presentation.packages.sprheca[])(arg0);
                  looprecoveredValue258: while (true) {
                     com.spire.presentation.packages.sprheca recoveredValue259 = recoveredValue257[0];
                     boolean recoveredValue260 = com.spire.presentation.packages.sprheca.spr_u2542__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue259), (com.spire.presentation.packages.sprheca)(recoveredValue23));
                     if ((recoveredValue260 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.spruhca recoveredValue261 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u2513__u322C__u20DD_();
                        byte[] recoveredValue262 = ((com.spire.presentation.packages.spruhca)(recoveredValue261)).spr_u201D_;
                        int recoveredValue263 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u21AE__u322F__u20E0_();
                        java.lang.String recoveredValue264 = com.spire.presentation.packages.sprtyaa.spr_u2502__u25A5_((char[])(recoveredValue236), (int)(recoveredValue256), (byte[])(recoveredValue262), (int)(recoveredValue263));
                        return (java.lang.String)(recoveredValue264);
                     } else {
                        com.spire.presentation.packages.sprheca recoveredValue265 = arg0[0];
                        char recoveredValue266 = ((com.spire.presentation.packages.sprheca)(recoveredValue265)).spr_u2516__u2531_();
                        char recoveredValue267 = recoveredValue266;
                        boolean recoveredValue268 = com.spire.presentation.packages.sprtyaa.spr_u2584__u25A5_((char)(recoveredValue266));
                        if ((recoveredValue268 ? 1 : 0) == 0) {
                           int recoveredValue269 = recoveredValue256 + (1);
                           recoveredValue236[recoveredValue256] = recoveredValue267;
                           com.spire.presentation.packages.sprheca recoveredValue270 = arg0[0];
                           ((com.spire.presentation.packages.sprheca)(recoveredValue270)).spr_u258A__u00AC_();
                           int recoveredValue271 = (int)(recoveredValue269);
                           com.spire.presentation.packages.sprheca[] recoveredValue272 = (com.spire.presentation.packages.sprheca[])(arg0);
                           recoveredValue256 = recoveredValue271;
                           recoveredValue257 = recoveredValue272;
                           continue looprecoveredValue258;
                        } else {
                           com.spire.presentation.packages.sprheca recoveredValue273 = arg0[0];
                           ((com.spire.presentation.packages.sprheca)(recoveredValue273)).spr_u258A__u00AC_();
                           com.spire.presentation.packages.sprheca recoveredValue274 = arg0[0];
                           boolean recoveredValue275 = com.spire.presentation.packages.sprheca.spr_u2542__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue274), (com.spire.presentation.packages.sprheca)(recoveredValue23));
                           if ((recoveredValue275 ? 1 : 0) == 0) {
                              int recoveredValue276 = recoveredValue256 + (1);
                              recoveredValue236[recoveredValue256] = recoveredValue267;
                              com.spire.presentation.packages.sprheca recoveredValue277 = arg0[0];
                              ((com.spire.presentation.packages.sprheca)(recoveredValue277)).spr_u258A__u00AC_();
                              int recoveredValue278 = (int)(recoveredValue276);
                              com.spire.presentation.packages.sprheca[] recoveredValue279 = (com.spire.presentation.packages.sprheca[])(arg0);
                              recoveredValue256 = recoveredValue278;
                              recoveredValue257 = recoveredValue279;
                              continue looprecoveredValue258;
                           } else {
                              com.spire.presentation.packages.spruhca recoveredValue280 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u2513__u322C__u20DD_();
                              byte[] recoveredValue281 = ((com.spire.presentation.packages.spruhca)(recoveredValue280)).spr_u201D_;
                              int recoveredValue282 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u21AE__u322F__u20E0_();
                              java.lang.String recoveredValue283 = com.spire.presentation.packages.sprtyaa.spr_u2502__u25A5_((char[])(recoveredValue236), (int)(recoveredValue256), (byte[])(recoveredValue281), (int)(recoveredValue282));
                              return (java.lang.String)(recoveredValue283);
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue284 = (recoveredValue232 & 255);
                  int recoveredValue285 = (recoveredValue284 & 1);
                  if (recoveredValue285 == 0) {
                     com.spire.presentation.packages.sprheca recoveredValue286 = arg0[0];
                     int recoveredValue287 = com.spire.presentation.packages.sprheca.spr_u2523__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue23), (com.spire.presentation.packages.sprheca)(recoveredValue286));
                     char[] recoveredValue288 = new char[recoveredValue287];
                     char[] recoveredValue289 = recoveredValue288;
                     int recoveredValue290 = 0;
                     com.spire.presentation.packages.sprheca recoveredValue291 = arg0[0];
                     joinrecoveredValue292: {
               if (recoveredValue291 == null) {
                        
                        break joinrecoveredValue292;
                     } else {
                        com.spire.presentation.packages.sprheca recoveredValue294 = arg0[0];
                        char recoveredValue295 = ((com.spire.presentation.packages.sprheca)(recoveredValue294)).spr_u2516__u2531_();
                        if (recoveredValue295 != 8805) {
                           
                           break joinrecoveredValue292;
                        } else {
                           com.spire.presentation.packages.sprheca recoveredValue297 = arg0[0];
                           com.spire.presentation.PortionEx recoveredValue298 = ((com.spire.presentation.packages.sprheca)(recoveredValue297)).spr_u252F__u3027_();
                           if (recoveredValue298 == null) {
                              
                              break joinrecoveredValue292;
                           } else {
                              java.lang.String recoveredValue300 = "`-7\u0006T";
                              java.lang.String recoveredValue301 = com.spire.presentation.packages.sprgjy.spr_u2156__u201C_((java.lang.String)(recoveredValue300));
                              com.spire.presentation.packages.sprheca recoveredValue302 = arg0[0];
                              com.spire.presentation.PortionEx recoveredValue303 = ((com.spire.presentation.packages.sprheca)(recoveredValue302)).spr_u252F__u3027_();
                              java.lang.String recoveredValue304 = ((com.spire.presentation.PortionEx)(recoveredValue303)).getLanguage();
                              boolean recoveredValue305 = ((java.lang.String)(recoveredValue301)).equals((java.lang.Object)(recoveredValue304));
                              if ((recoveredValue305 ? 1 : 0) == 0) {
                                 
                                 break joinrecoveredValue292;
                              } else {
                                 com.spire.presentation.packages.sprdyaa recoveredValue307 = com.spire.presentation.packages.sprdyaa.spr_u2031_;
                                 ((java.lang.Object[])(arg2))[0] = recoveredValue307;
                                 
                                 break joinrecoveredValue292;
                              }
                           }
                        }
                     }
                     }
                     int recoveredValue309 = (int)(recoveredValue290);
                     com.spire.presentation.packages.sprheca[] recoveredValue310 = (com.spire.presentation.packages.sprheca[])(arg0);
                     looprecoveredValue311: while (true) {
                        com.spire.presentation.packages.sprheca recoveredValue312 = recoveredValue310[0];
                        boolean recoveredValue313 = com.spire.presentation.packages.sprheca.spr_u2542__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue312), (com.spire.presentation.packages.sprheca)(recoveredValue23));
                        if ((recoveredValue313 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.spruhca recoveredValue314 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u2513__u322C__u20DD_();
                           byte[] recoveredValue315 = ((com.spire.presentation.packages.spruhca)(recoveredValue314)).spr_u201D_;
                           int recoveredValue316 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u21AE__u322F__u20E0_();
                           java.lang.String recoveredValue317 = com.spire.presentation.packages.sprtyaa.spr_u2502__u25A5_((char[])(recoveredValue289), (int)(recoveredValue309), (byte[])(recoveredValue315), (int)(recoveredValue316));
                           return (java.lang.String)(recoveredValue317);
                        } else {
                           com.spire.presentation.packages.sprheca recoveredValue318 = arg0[0];
                           char recoveredValue319 = ((com.spire.presentation.packages.sprheca)(recoveredValue318)).spr_u2516__u2531_();
                           char recoveredValue320 = recoveredValue319;
                           boolean recoveredValue321 = com.spire.presentation.packages.sprtyaa.spr_u2584__u25A5_((char)(recoveredValue319));
                           if ((recoveredValue321 ? 1 : 0) == 0) {
                              int recoveredValue322 = recoveredValue309 + (1);
                              recoveredValue289[recoveredValue309] = recoveredValue320;
                              com.spire.presentation.packages.sprheca recoveredValue323 = arg0[0];
                              ((com.spire.presentation.packages.sprheca)(recoveredValue323)).spr_u258A__u00AC_();
                              int recoveredValue324 = (int)(recoveredValue322);
                              com.spire.presentation.packages.sprheca[] recoveredValue325 = (com.spire.presentation.packages.sprheca[])(arg0);
                              recoveredValue309 = recoveredValue324;
                              recoveredValue310 = recoveredValue325;
                              continue looprecoveredValue311;
                           } else {
                              com.spire.presentation.packages.sprheca recoveredValue326 = arg0[0];
                              ((com.spire.presentation.packages.sprheca)(recoveredValue326)).spr_u258A__u00AC_();
                              com.spire.presentation.packages.sprheca recoveredValue327 = arg0[0];
                              boolean recoveredValue328 = com.spire.presentation.packages.sprheca.spr_u2542__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue327), (com.spire.presentation.packages.sprheca)(recoveredValue23));
                              if ((recoveredValue328 ? 1 : 0) == 0) {
                                 int recoveredValue329 = recoveredValue309 + (1);
                                 recoveredValue289[recoveredValue309] = recoveredValue320;
                                 com.spire.presentation.packages.sprheca recoveredValue330 = arg0[0];
                                 ((com.spire.presentation.packages.sprheca)(recoveredValue330)).spr_u258A__u00AC_();
                                 int recoveredValue331 = (int)(recoveredValue329);
                                 com.spire.presentation.packages.sprheca[] recoveredValue332 = (com.spire.presentation.packages.sprheca[])(arg0);
                                 recoveredValue309 = recoveredValue331;
                                 recoveredValue310 = recoveredValue332;
                                 continue looprecoveredValue311;
                              } else {
                                 com.spire.presentation.packages.spruhca recoveredValue333 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u2513__u322C__u20DD_();
                                 byte[] recoveredValue334 = ((com.spire.presentation.packages.spruhca)(recoveredValue333)).spr_u201D_;
                                 int recoveredValue335 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u21AE__u322F__u20E0_();
                                 java.lang.String recoveredValue336 = com.spire.presentation.packages.sprtyaa.spr_u2502__u25A5_((char[])(recoveredValue289), (int)(recoveredValue309), (byte[])(recoveredValue334), (int)(recoveredValue335));
                                 return (java.lang.String)(recoveredValue336);
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue337 = (int)(recoveredValue232);
                     looprecoveredValue338: while (true) {
                        ((com.spire.presentation.packages.sprheca)(recoveredValue229)).spr_u258A__u00AC_();
                        byte recoveredValue339 = ((com.spire.presentation.packages.sprheca)(recoveredValue229)).spr_u2551__u322C__u20DD_();
                        byte recoveredValue340 = recoveredValue339;
                        int recoveredValue341 = (recoveredValue339 & 255);
                        int recoveredValue342 = (recoveredValue341 & 1);
                        if (recoveredValue342 != 0) {
                           int recoveredValue343 = (int)(recoveredValue340);
                           recoveredValue337 = recoveredValue343;
                           continue looprecoveredValue338;
                        } else {
                           com.spire.presentation.packages.sprheca recoveredValue344 = (com.spire.presentation.packages.sprheca)(recoveredValue23);
                           com.spire.presentation.packages.sprheca recoveredValue353;
                           com.spire.presentation.packages.sprheca recoveredValue354;
                           tryExitrecoveredValue345: {
                     try {
                              com.spire.presentation.packages.sprheca recoveredValue346 = com.spire.presentation.packages.sprheca.spr_u25CD__u3027_((com.spire.presentation.packages.sprheca)(recoveredValue229), (int)(1));
                              com.spire.presentation.packages.sprheca recoveredValue347 = ((com.spire.presentation.packages.sprheca)(recoveredValue346)).spr_u2122__u2042_();
                              com.spire.presentation.packages.sprheca recoveredValue348 = recoveredValue347;
                              recoveredValue344 = (com.spire.presentation.packages.sprheca)(recoveredValue348);
                              recoveredValue353 = (com.spire.presentation.packages.sprheca)(recoveredValue348);
                     recoveredValue354 = (com.spire.presentation.packages.sprheca)(recoveredValue348);
                              break tryExitrecoveredValue345;
                           } catch (java.lang.CloneNotSupportedException recoveredValue350) {
                              com.spire.presentation.packages.sprheca recoveredValue351 = recoveredValue344;
                              ((java.lang.CloneNotSupportedException)(recoveredValue350)).printStackTrace();
                              recoveredValue353 = (com.spire.presentation.packages.sprheca)(recoveredValue351);
                     recoveredValue354 = (com.spire.presentation.packages.sprheca)(recoveredValue351);
                              break tryExitrecoveredValue345;
                           }
                           }
                           com.spire.presentation.packages.sprheca recoveredValue355 = arg0[0];
                           int recoveredValue356 = com.spire.presentation.packages.sprheca.spr_u2523__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue354), (com.spire.presentation.packages.sprheca)(recoveredValue355));
                           char[] recoveredValue357 = new char[recoveredValue356];
                           char[] recoveredValue358 = recoveredValue357;
                           int recoveredValue359 = 0;
                           com.spire.presentation.packages.sprheca recoveredValue360 = arg0[0];
                           joinrecoveredValue361: {
                     if (recoveredValue360 == null) {
                              
                              break joinrecoveredValue361;
                           } else {
                              com.spire.presentation.packages.sprheca recoveredValue363 = arg0[0];
                              char recoveredValue364 = ((com.spire.presentation.packages.sprheca)(recoveredValue363)).spr_u2516__u2531_();
                              if (recoveredValue364 != 8805) {
                                 
                                 break joinrecoveredValue361;
                              } else {
                                 com.spire.presentation.packages.sprheca recoveredValue366 = arg0[0];
                                 com.spire.presentation.PortionEx recoveredValue367 = ((com.spire.presentation.packages.sprheca)(recoveredValue366)).spr_u252F__u3027_();
                                 if (recoveredValue367 == null) {
                                    
                                    break joinrecoveredValue361;
                                 } else {
                                    java.lang.String recoveredValue369 = "`-7\u0006T";
                                    java.lang.String recoveredValue370 = com.spire.presentation.packages.sprgjy.spr_u2156__u201C_((java.lang.String)(recoveredValue369));
                                    com.spire.presentation.packages.sprheca recoveredValue371 = arg0[0];
                                    com.spire.presentation.PortionEx recoveredValue372 = ((com.spire.presentation.packages.sprheca)(recoveredValue371)).spr_u252F__u3027_();
                                    java.lang.String recoveredValue373 = ((com.spire.presentation.PortionEx)(recoveredValue372)).getLanguage();
                                    boolean recoveredValue374 = ((java.lang.String)(recoveredValue370)).equals((java.lang.Object)(recoveredValue373));
                                    if ((recoveredValue374 ? 1 : 0) == 0) {
                                       
                                       break joinrecoveredValue361;
                                    } else {
                                       com.spire.presentation.packages.sprdyaa recoveredValue376 = com.spire.presentation.packages.sprdyaa.spr_u2031_;
                                       ((java.lang.Object[])(arg2))[0] = recoveredValue376;
                                       
                                       break joinrecoveredValue361;
                                    }
                                 }
                              }
                           }
                           }
                           int recoveredValue378 = (int)(recoveredValue359);
                           com.spire.presentation.packages.sprheca[] recoveredValue379 = (com.spire.presentation.packages.sprheca[])(arg0);
                           looprecoveredValue380: while (true) {
                              com.spire.presentation.packages.sprheca recoveredValue381 = recoveredValue379[0];
                              boolean recoveredValue382 = com.spire.presentation.packages.sprheca.spr_u2542__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue381), (com.spire.presentation.packages.sprheca)(recoveredValue353));
                              if ((recoveredValue382 ? 1 : 0) == 0) {
                                 com.spire.presentation.packages.spruhca recoveredValue383 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u2513__u322C__u20DD_();
                                 byte[] recoveredValue384 = ((com.spire.presentation.packages.spruhca)(recoveredValue383)).spr_u201D_;
                                 int recoveredValue385 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u21AE__u322F__u20E0_();
                                 java.lang.String recoveredValue386 = com.spire.presentation.packages.sprtyaa.spr_u2502__u25A5_((char[])(recoveredValue358), (int)(recoveredValue378), (byte[])(recoveredValue384), (int)(recoveredValue385));
                                 return (java.lang.String)(recoveredValue386);
                              } else {
                                 com.spire.presentation.packages.sprheca recoveredValue387 = arg0[0];
                                 char recoveredValue388 = ((com.spire.presentation.packages.sprheca)(recoveredValue387)).spr_u2516__u2531_();
                                 char recoveredValue389 = recoveredValue388;
                                 boolean recoveredValue390 = com.spire.presentation.packages.sprtyaa.spr_u2584__u25A5_((char)(recoveredValue388));
                                 if ((recoveredValue390 ? 1 : 0) == 0) {
                                    int recoveredValue391 = recoveredValue378 + (1);
                                    recoveredValue358[recoveredValue378] = recoveredValue389;
                                    com.spire.presentation.packages.sprheca recoveredValue392 = arg0[0];
                                    ((com.spire.presentation.packages.sprheca)(recoveredValue392)).spr_u258A__u00AC_();
                                    int recoveredValue393 = (int)(recoveredValue391);
                                    com.spire.presentation.packages.sprheca[] recoveredValue394 = (com.spire.presentation.packages.sprheca[])(arg0);
                                    recoveredValue378 = recoveredValue393;
                                    recoveredValue379 = recoveredValue394;
                                    continue looprecoveredValue380;
                                 } else {
                                    com.spire.presentation.packages.sprheca recoveredValue395 = arg0[0];
                                    ((com.spire.presentation.packages.sprheca)(recoveredValue395)).spr_u258A__u00AC_();
                                    com.spire.presentation.packages.sprheca recoveredValue396 = arg0[0];
                                    boolean recoveredValue397 = com.spire.presentation.packages.sprheca.spr_u2542__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue396), (com.spire.presentation.packages.sprheca)(recoveredValue353));
                                    if ((recoveredValue397 ? 1 : 0) == 0) {
                                       int recoveredValue398 = recoveredValue378 + (1);
                                       recoveredValue358[recoveredValue378] = recoveredValue389;
                                       com.spire.presentation.packages.sprheca recoveredValue399 = arg0[0];
                                       ((com.spire.presentation.packages.sprheca)(recoveredValue399)).spr_u258A__u00AC_();
                                       int recoveredValue400 = (int)(recoveredValue398);
                                       com.spire.presentation.packages.sprheca[] recoveredValue401 = (com.spire.presentation.packages.sprheca[])(arg0);
                                       recoveredValue378 = recoveredValue400;
                                       recoveredValue379 = recoveredValue401;
                                       continue looprecoveredValue380;
                                    } else {
                                       com.spire.presentation.packages.spruhca recoveredValue402 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u2513__u322C__u20DD_();
                                       byte[] recoveredValue403 = ((com.spire.presentation.packages.spruhca)(recoveredValue402)).spr_u201D_;
                                       int recoveredValue404 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u21AE__u322F__u20E0_();
                                       java.lang.String recoveredValue405 = com.spire.presentation.packages.sprtyaa.spr_u2502__u25A5_((char[])(recoveredValue358), (int)(recoveredValue378), (byte[])(recoveredValue403), (int)(recoveredValue404));
                                       return (java.lang.String)(recoveredValue405);
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               boolean recoveredValue406 = ((com.spire.presentation.packages.sprheca)(recoveredValue23)).spr_u2122__u322C__u20DD_();
               if ((recoveredValue406 ? 1 : 0) == (recoveredValue26 ? 1 : 0)) {
                  continue looprecoveredValue27;
               } else {
                  java.lang.Object recoveredValue407 = null;
                  java.lang.Object recoveredValue408 = (java.lang.Object)((java.lang.Object)(recoveredValue407));
                  com.spire.presentation.packages.sprheca recoveredValue417;
                  com.spire.presentation.packages.sprheca recoveredValue418;
                  tryExitrecoveredValue409: {
            try {
                     com.spire.presentation.packages.sprheca recoveredValue410 = com.spire.presentation.packages.sprheca.spr_u2525__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue23), (int)(1));
                     com.spire.presentation.packages.sprheca recoveredValue411 = ((com.spire.presentation.packages.sprheca)(recoveredValue410)).spr_u2122__u2042_();
                     com.spire.presentation.packages.sprheca recoveredValue412 = recoveredValue411;
                     recoveredValue408 = (java.lang.Object)(recoveredValue412);
                     recoveredValue417 = (com.spire.presentation.packages.sprheca)(recoveredValue412);
            recoveredValue418 = (com.spire.presentation.packages.sprheca)(recoveredValue412);
                     break tryExitrecoveredValue409;
                  } catch (java.lang.CloneNotSupportedException recoveredValue414) {
                     java.lang.Object recoveredValue415 = recoveredValue408;
                     ((java.lang.CloneNotSupportedException)(recoveredValue414)).printStackTrace();
                     recoveredValue417 = (com.spire.presentation.packages.sprheca)((com.spire.presentation.packages.sprheca)(recoveredValue415));
            recoveredValue418 = (com.spire.presentation.packages.sprheca)((com.spire.presentation.packages.sprheca)(recoveredValue415));
                     break tryExitrecoveredValue409;
                  }
                  }
                  byte recoveredValue419 = ((com.spire.presentation.packages.sprheca)(recoveredValue418)).spr_u2551__u322C__u20DD_();
                  byte recoveredValue420 = recoveredValue419;
                  if (recoveredValue419 == 0) {
                     com.spire.presentation.packages.sprheca recoveredValue421 = arg0[0];
                     int recoveredValue422 = com.spire.presentation.packages.sprheca.spr_u2523__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue23), (com.spire.presentation.packages.sprheca)(recoveredValue421));
                     char[] recoveredValue423 = new char[recoveredValue422];
                     char[] recoveredValue424 = recoveredValue423;
                     int recoveredValue425 = 0;
                     com.spire.presentation.packages.sprheca recoveredValue426 = arg0[0];
                     joinrecoveredValue427: {
               if (recoveredValue426 == null) {
                        
                        break joinrecoveredValue427;
                     } else {
                        com.spire.presentation.packages.sprheca recoveredValue429 = arg0[0];
                        char recoveredValue430 = ((com.spire.presentation.packages.sprheca)(recoveredValue429)).spr_u2516__u2531_();
                        if (recoveredValue430 != 8805) {
                           
                           break joinrecoveredValue427;
                        } else {
                           com.spire.presentation.packages.sprheca recoveredValue432 = arg0[0];
                           com.spire.presentation.PortionEx recoveredValue433 = ((com.spire.presentation.packages.sprheca)(recoveredValue432)).spr_u252F__u3027_();
                           if (recoveredValue433 == null) {
                              
                              break joinrecoveredValue427;
                           } else {
                              java.lang.String recoveredValue435 = "`-7\u0006T";
                              java.lang.String recoveredValue436 = com.spire.presentation.packages.sprgjy.spr_u2156__u201C_((java.lang.String)(recoveredValue435));
                              com.spire.presentation.packages.sprheca recoveredValue437 = arg0[0];
                              com.spire.presentation.PortionEx recoveredValue438 = ((com.spire.presentation.packages.sprheca)(recoveredValue437)).spr_u252F__u3027_();
                              java.lang.String recoveredValue439 = ((com.spire.presentation.PortionEx)(recoveredValue438)).getLanguage();
                              boolean recoveredValue440 = ((java.lang.String)(recoveredValue436)).equals((java.lang.Object)(recoveredValue439));
                              if ((recoveredValue440 ? 1 : 0) == 0) {
                                 
                                 break joinrecoveredValue427;
                              } else {
                                 com.spire.presentation.packages.sprdyaa recoveredValue442 = com.spire.presentation.packages.sprdyaa.spr_u2031_;
                                 ((java.lang.Object[])(arg2))[0] = recoveredValue442;
                                 
                                 break joinrecoveredValue427;
                              }
                           }
                        }
                     }
                     }
                     int recoveredValue444 = (int)(recoveredValue425);
                     com.spire.presentation.packages.sprheca[] recoveredValue445 = (com.spire.presentation.packages.sprheca[])(arg0);
                     looprecoveredValue446: while (true) {
                        com.spire.presentation.packages.sprheca recoveredValue447 = recoveredValue445[0];
                        boolean recoveredValue448 = com.spire.presentation.packages.sprheca.spr_u2542__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue447), (com.spire.presentation.packages.sprheca)(recoveredValue23));
                        if ((recoveredValue448 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.spruhca recoveredValue449 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u2513__u322C__u20DD_();
                           byte[] recoveredValue450 = ((com.spire.presentation.packages.spruhca)(recoveredValue449)).spr_u201D_;
                           int recoveredValue451 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u21AE__u322F__u20E0_();
                           java.lang.String recoveredValue452 = com.spire.presentation.packages.sprtyaa.spr_u2502__u25A5_((char[])(recoveredValue424), (int)(recoveredValue444), (byte[])(recoveredValue450), (int)(recoveredValue451));
                           return (java.lang.String)(recoveredValue452);
                        } else {
                           com.spire.presentation.packages.sprheca recoveredValue453 = arg0[0];
                           char recoveredValue454 = ((com.spire.presentation.packages.sprheca)(recoveredValue453)).spr_u2516__u2531_();
                           char recoveredValue455 = recoveredValue454;
                           boolean recoveredValue456 = com.spire.presentation.packages.sprtyaa.spr_u2584__u25A5_((char)(recoveredValue454));
                           if ((recoveredValue456 ? 1 : 0) == 0) {
                              int recoveredValue457 = recoveredValue444 + (1);
                              recoveredValue424[recoveredValue444] = recoveredValue455;
                              com.spire.presentation.packages.sprheca recoveredValue458 = arg0[0];
                              ((com.spire.presentation.packages.sprheca)(recoveredValue458)).spr_u258A__u00AC_();
                              int recoveredValue459 = (int)(recoveredValue457);
                              com.spire.presentation.packages.sprheca[] recoveredValue460 = (com.spire.presentation.packages.sprheca[])(arg0);
                              recoveredValue444 = recoveredValue459;
                              recoveredValue445 = recoveredValue460;
                              continue looprecoveredValue446;
                           } else {
                              com.spire.presentation.packages.sprheca recoveredValue461 = arg0[0];
                              ((com.spire.presentation.packages.sprheca)(recoveredValue461)).spr_u258A__u00AC_();
                              com.spire.presentation.packages.sprheca recoveredValue462 = arg0[0];
                              boolean recoveredValue463 = com.spire.presentation.packages.sprheca.spr_u2542__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue462), (com.spire.presentation.packages.sprheca)(recoveredValue23));
                              if ((recoveredValue463 ? 1 : 0) == 0) {
                                 int recoveredValue464 = recoveredValue444 + (1);
                                 recoveredValue424[recoveredValue444] = recoveredValue455;
                                 com.spire.presentation.packages.sprheca recoveredValue465 = arg0[0];
                                 ((com.spire.presentation.packages.sprheca)(recoveredValue465)).spr_u258A__u00AC_();
                                 int recoveredValue466 = (int)(recoveredValue464);
                                 com.spire.presentation.packages.sprheca[] recoveredValue467 = (com.spire.presentation.packages.sprheca[])(arg0);
                                 recoveredValue444 = recoveredValue466;
                                 recoveredValue445 = recoveredValue467;
                                 continue looprecoveredValue446;
                              } else {
                                 com.spire.presentation.packages.spruhca recoveredValue468 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u2513__u322C__u20DD_();
                                 byte[] recoveredValue469 = ((com.spire.presentation.packages.spruhca)(recoveredValue468)).spr_u201D_;
                                 int recoveredValue470 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u21AE__u322F__u20E0_();
                                 java.lang.String recoveredValue471 = com.spire.presentation.packages.sprtyaa.spr_u2502__u25A5_((char[])(recoveredValue424), (int)(recoveredValue444), (byte[])(recoveredValue469), (int)(recoveredValue470));
                                 return (java.lang.String)(recoveredValue471);
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue472 = (recoveredValue420 & 255);
                     int recoveredValue473 = (recoveredValue472 & 1);
                     if (recoveredValue473 == 0) {
                        com.spire.presentation.packages.sprheca recoveredValue474 = arg0[0];
                        int recoveredValue475 = com.spire.presentation.packages.sprheca.spr_u2523__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue23), (com.spire.presentation.packages.sprheca)(recoveredValue474));
                        char[] recoveredValue476 = new char[recoveredValue475];
                        char[] recoveredValue477 = recoveredValue476;
                        int recoveredValue478 = 0;
                        com.spire.presentation.packages.sprheca recoveredValue479 = arg0[0];
                        joinrecoveredValue480: {
                  if (recoveredValue479 == null) {
                           
                           break joinrecoveredValue480;
                        } else {
                           com.spire.presentation.packages.sprheca recoveredValue482 = arg0[0];
                           char recoveredValue483 = ((com.spire.presentation.packages.sprheca)(recoveredValue482)).spr_u2516__u2531_();
                           if (recoveredValue483 != 8805) {
                              
                              break joinrecoveredValue480;
                           } else {
                              com.spire.presentation.packages.sprheca recoveredValue485 = arg0[0];
                              com.spire.presentation.PortionEx recoveredValue486 = ((com.spire.presentation.packages.sprheca)(recoveredValue485)).spr_u252F__u3027_();
                              if (recoveredValue486 == null) {
                                 
                                 break joinrecoveredValue480;
                              } else {
                                 java.lang.String recoveredValue488 = "`-7\u0006T";
                                 java.lang.String recoveredValue489 = com.spire.presentation.packages.sprgjy.spr_u2156__u201C_((java.lang.String)(recoveredValue488));
                                 com.spire.presentation.packages.sprheca recoveredValue490 = arg0[0];
                                 com.spire.presentation.PortionEx recoveredValue491 = ((com.spire.presentation.packages.sprheca)(recoveredValue490)).spr_u252F__u3027_();
                                 java.lang.String recoveredValue492 = ((com.spire.presentation.PortionEx)(recoveredValue491)).getLanguage();
                                 boolean recoveredValue493 = ((java.lang.String)(recoveredValue489)).equals((java.lang.Object)(recoveredValue492));
                                 if ((recoveredValue493 ? 1 : 0) == 0) {
                                    
                                    break joinrecoveredValue480;
                                 } else {
                                    com.spire.presentation.packages.sprdyaa recoveredValue495 = com.spire.presentation.packages.sprdyaa.spr_u2031_;
                                    ((java.lang.Object[])(arg2))[0] = recoveredValue495;
                                    
                                    break joinrecoveredValue480;
                                 }
                              }
                           }
                        }
                        }
                        int recoveredValue497 = (int)(recoveredValue478);
                        com.spire.presentation.packages.sprheca[] recoveredValue498 = (com.spire.presentation.packages.sprheca[])(arg0);
                        looprecoveredValue499: while (true) {
                           com.spire.presentation.packages.sprheca recoveredValue500 = recoveredValue498[0];
                           boolean recoveredValue501 = com.spire.presentation.packages.sprheca.spr_u2542__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue500), (com.spire.presentation.packages.sprheca)(recoveredValue23));
                           if ((recoveredValue501 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.spruhca recoveredValue502 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u2513__u322C__u20DD_();
                              byte[] recoveredValue503 = ((com.spire.presentation.packages.spruhca)(recoveredValue502)).spr_u201D_;
                              int recoveredValue504 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u21AE__u322F__u20E0_();
                              java.lang.String recoveredValue505 = com.spire.presentation.packages.sprtyaa.spr_u2502__u25A5_((char[])(recoveredValue477), (int)(recoveredValue497), (byte[])(recoveredValue503), (int)(recoveredValue504));
                              return (java.lang.String)(recoveredValue505);
                           } else {
                              com.spire.presentation.packages.sprheca recoveredValue506 = arg0[0];
                              char recoveredValue507 = ((com.spire.presentation.packages.sprheca)(recoveredValue506)).spr_u2516__u2531_();
                              char recoveredValue508 = recoveredValue507;
                              boolean recoveredValue509 = com.spire.presentation.packages.sprtyaa.spr_u2584__u25A5_((char)(recoveredValue507));
                              if ((recoveredValue509 ? 1 : 0) == 0) {
                                 int recoveredValue510 = recoveredValue497 + (1);
                                 recoveredValue477[recoveredValue497] = recoveredValue508;
                                 com.spire.presentation.packages.sprheca recoveredValue511 = arg0[0];
                                 ((com.spire.presentation.packages.sprheca)(recoveredValue511)).spr_u258A__u00AC_();
                                 int recoveredValue512 = (int)(recoveredValue510);
                                 com.spire.presentation.packages.sprheca[] recoveredValue513 = (com.spire.presentation.packages.sprheca[])(arg0);
                                 recoveredValue497 = recoveredValue512;
                                 recoveredValue498 = recoveredValue513;
                                 continue looprecoveredValue499;
                              } else {
                                 com.spire.presentation.packages.sprheca recoveredValue514 = arg0[0];
                                 ((com.spire.presentation.packages.sprheca)(recoveredValue514)).spr_u258A__u00AC_();
                                 com.spire.presentation.packages.sprheca recoveredValue515 = arg0[0];
                                 boolean recoveredValue516 = com.spire.presentation.packages.sprheca.spr_u2542__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue515), (com.spire.presentation.packages.sprheca)(recoveredValue23));
                                 if ((recoveredValue516 ? 1 : 0) == 0) {
                                    int recoveredValue517 = recoveredValue497 + (1);
                                    recoveredValue477[recoveredValue497] = recoveredValue508;
                                    com.spire.presentation.packages.sprheca recoveredValue518 = arg0[0];
                                    ((com.spire.presentation.packages.sprheca)(recoveredValue518)).spr_u258A__u00AC_();
                                    int recoveredValue519 = (int)(recoveredValue517);
                                    com.spire.presentation.packages.sprheca[] recoveredValue520 = (com.spire.presentation.packages.sprheca[])(arg0);
                                    recoveredValue497 = recoveredValue519;
                                    recoveredValue498 = recoveredValue520;
                                    continue looprecoveredValue499;
                                 } else {
                                    com.spire.presentation.packages.spruhca recoveredValue521 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u2513__u322C__u20DD_();
                                    byte[] recoveredValue522 = ((com.spire.presentation.packages.spruhca)(recoveredValue521)).spr_u201D_;
                                    int recoveredValue523 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u21AE__u322F__u20E0_();
                                    java.lang.String recoveredValue524 = com.spire.presentation.packages.sprtyaa.spr_u2502__u25A5_((char[])(recoveredValue477), (int)(recoveredValue497), (byte[])(recoveredValue522), (int)(recoveredValue523));
                                    return (java.lang.String)(recoveredValue524);
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue525 = (int)(recoveredValue420);
                        looprecoveredValue526: while (true) {
                           ((com.spire.presentation.packages.sprheca)(recoveredValue417)).spr_u258A__u00AC_();
                           byte recoveredValue527 = ((com.spire.presentation.packages.sprheca)(recoveredValue417)).spr_u2551__u322C__u20DD_();
                           byte recoveredValue528 = recoveredValue527;
                           int recoveredValue529 = (recoveredValue527 & 255);
                           int recoveredValue530 = (recoveredValue529 & 1);
                           if (recoveredValue530 != 0) {
                              int recoveredValue531 = (int)(recoveredValue528);
                              recoveredValue525 = recoveredValue531;
                              continue looprecoveredValue526;
                           } else {
                              com.spire.presentation.packages.sprheca recoveredValue532 = (com.spire.presentation.packages.sprheca)(recoveredValue23);
                              com.spire.presentation.packages.sprheca recoveredValue541;
                              com.spire.presentation.packages.sprheca recoveredValue542;
                              tryExitrecoveredValue533: {
                        try {
                                 com.spire.presentation.packages.sprheca recoveredValue534 = com.spire.presentation.packages.sprheca.spr_u25CD__u3027_((com.spire.presentation.packages.sprheca)(recoveredValue417), (int)(1));
                                 com.spire.presentation.packages.sprheca recoveredValue535 = ((com.spire.presentation.packages.sprheca)(recoveredValue534)).spr_u2122__u2042_();
                                 com.spire.presentation.packages.sprheca recoveredValue536 = recoveredValue535;
                                 recoveredValue532 = (com.spire.presentation.packages.sprheca)(recoveredValue536);
                                 recoveredValue541 = (com.spire.presentation.packages.sprheca)(recoveredValue536);
                        recoveredValue542 = (com.spire.presentation.packages.sprheca)(recoveredValue536);
                                 break tryExitrecoveredValue533;
                              } catch (java.lang.CloneNotSupportedException recoveredValue538) {
                                 com.spire.presentation.packages.sprheca recoveredValue539 = recoveredValue532;
                                 ((java.lang.CloneNotSupportedException)(recoveredValue538)).printStackTrace();
                                 recoveredValue541 = (com.spire.presentation.packages.sprheca)(recoveredValue539);
                        recoveredValue542 = (com.spire.presentation.packages.sprheca)(recoveredValue539);
                                 break tryExitrecoveredValue533;
                              }
                              }
                              com.spire.presentation.packages.sprheca recoveredValue543 = arg0[0];
                              int recoveredValue544 = com.spire.presentation.packages.sprheca.spr_u2523__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue542), (com.spire.presentation.packages.sprheca)(recoveredValue543));
                              char[] recoveredValue545 = new char[recoveredValue544];
                              char[] recoveredValue546 = recoveredValue545;
                              int recoveredValue547 = 0;
                              com.spire.presentation.packages.sprheca recoveredValue548 = arg0[0];
                              joinrecoveredValue549: {
                        if (recoveredValue548 == null) {
                                 
                                 break joinrecoveredValue549;
                              } else {
                                 com.spire.presentation.packages.sprheca recoveredValue551 = arg0[0];
                                 char recoveredValue552 = ((com.spire.presentation.packages.sprheca)(recoveredValue551)).spr_u2516__u2531_();
                                 if (recoveredValue552 != 8805) {
                                    
                                    break joinrecoveredValue549;
                                 } else {
                                    com.spire.presentation.packages.sprheca recoveredValue554 = arg0[0];
                                    com.spire.presentation.PortionEx recoveredValue555 = ((com.spire.presentation.packages.sprheca)(recoveredValue554)).spr_u252F__u3027_();
                                    if (recoveredValue555 == null) {
                                       
                                       break joinrecoveredValue549;
                                    } else {
                                       java.lang.String recoveredValue557 = "`-7\u0006T";
                                       java.lang.String recoveredValue558 = com.spire.presentation.packages.sprgjy.spr_u2156__u201C_((java.lang.String)(recoveredValue557));
                                       com.spire.presentation.packages.sprheca recoveredValue559 = arg0[0];
                                       com.spire.presentation.PortionEx recoveredValue560 = ((com.spire.presentation.packages.sprheca)(recoveredValue559)).spr_u252F__u3027_();
                                       java.lang.String recoveredValue561 = ((com.spire.presentation.PortionEx)(recoveredValue560)).getLanguage();
                                       boolean recoveredValue562 = ((java.lang.String)(recoveredValue558)).equals((java.lang.Object)(recoveredValue561));
                                       if ((recoveredValue562 ? 1 : 0) == 0) {
                                          
                                          break joinrecoveredValue549;
                                       } else {
                                          com.spire.presentation.packages.sprdyaa recoveredValue564 = com.spire.presentation.packages.sprdyaa.spr_u2031_;
                                          ((java.lang.Object[])(arg2))[0] = recoveredValue564;
                                          
                                          break joinrecoveredValue549;
                                       }
                                    }
                                 }
                              }
                              }
                              int recoveredValue566 = (int)(recoveredValue547);
                              com.spire.presentation.packages.sprheca[] recoveredValue567 = (com.spire.presentation.packages.sprheca[])(arg0);
                              looprecoveredValue568: while (true) {
                                 com.spire.presentation.packages.sprheca recoveredValue569 = recoveredValue567[0];
                                 boolean recoveredValue570 = com.spire.presentation.packages.sprheca.spr_u2542__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue569), (com.spire.presentation.packages.sprheca)(recoveredValue541));
                                 if ((recoveredValue570 ? 1 : 0) == 0) {
                                    com.spire.presentation.packages.spruhca recoveredValue571 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u2513__u322C__u20DD_();
                                    byte[] recoveredValue572 = ((com.spire.presentation.packages.spruhca)(recoveredValue571)).spr_u201D_;
                                    int recoveredValue573 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u21AE__u322F__u20E0_();
                                    java.lang.String recoveredValue574 = com.spire.presentation.packages.sprtyaa.spr_u2502__u25A5_((char[])(recoveredValue546), (int)(recoveredValue566), (byte[])(recoveredValue572), (int)(recoveredValue573));
                                    return (java.lang.String)(recoveredValue574);
                                 } else {
                                    com.spire.presentation.packages.sprheca recoveredValue575 = arg0[0];
                                    char recoveredValue576 = ((com.spire.presentation.packages.sprheca)(recoveredValue575)).spr_u2516__u2531_();
                                    char recoveredValue577 = recoveredValue576;
                                    boolean recoveredValue578 = com.spire.presentation.packages.sprtyaa.spr_u2584__u25A5_((char)(recoveredValue576));
                                    if ((recoveredValue578 ? 1 : 0) == 0) {
                                       int recoveredValue579 = recoveredValue566 + (1);
                                       recoveredValue546[recoveredValue566] = recoveredValue577;
                                       com.spire.presentation.packages.sprheca recoveredValue580 = arg0[0];
                                       ((com.spire.presentation.packages.sprheca)(recoveredValue580)).spr_u258A__u00AC_();
                                       int recoveredValue581 = (int)(recoveredValue579);
                                       com.spire.presentation.packages.sprheca[] recoveredValue582 = (com.spire.presentation.packages.sprheca[])(arg0);
                                       recoveredValue566 = recoveredValue581;
                                       recoveredValue567 = recoveredValue582;
                                       continue looprecoveredValue568;
                                    } else {
                                       com.spire.presentation.packages.sprheca recoveredValue583 = arg0[0];
                                       ((com.spire.presentation.packages.sprheca)(recoveredValue583)).spr_u258A__u00AC_();
                                       com.spire.presentation.packages.sprheca recoveredValue584 = arg0[0];
                                       boolean recoveredValue585 = com.spire.presentation.packages.sprheca.spr_u2542__u3028_((com.spire.presentation.packages.sprheca)(recoveredValue584), (com.spire.presentation.packages.sprheca)(recoveredValue541));
                                       if ((recoveredValue585 ? 1 : 0) == 0) {
                                          int recoveredValue586 = recoveredValue566 + (1);
                                          recoveredValue546[recoveredValue566] = recoveredValue577;
                                          com.spire.presentation.packages.sprheca recoveredValue587 = arg0[0];
                                          ((com.spire.presentation.packages.sprheca)(recoveredValue587)).spr_u258A__u00AC_();
                                          int recoveredValue588 = (int)(recoveredValue586);
                                          com.spire.presentation.packages.sprheca[] recoveredValue589 = (com.spire.presentation.packages.sprheca[])(arg0);
                                          recoveredValue566 = recoveredValue588;
                                          recoveredValue567 = recoveredValue589;
                                          continue looprecoveredValue568;
                                       } else {
                                          com.spire.presentation.packages.spruhca recoveredValue590 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u2513__u322C__u20DD_();
                                          byte[] recoveredValue591 = ((com.spire.presentation.packages.spruhca)(recoveredValue590)).spr_u201D_;
                                          int recoveredValue592 = ((com.spire.presentation.packages.sprheca)(recoveredValue22)).spr_u21AE__u322F__u20E0_();
                                          java.lang.String recoveredValue593 = com.spire.presentation.packages.sprtyaa.spr_u2502__u25A5_((char[])(recoveredValue546), (int)(recoveredValue566), (byte[])(recoveredValue591), (int)(recoveredValue592));
                                          return (java.lang.String)(recoveredValue593);
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

      public static boolean spr_u2020__u3028_(com.spire.presentation.packages.sprheca arg0, com.spire.presentation.packages.sprheca arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprheca)(arg0)).spr_u2013__u3028_((com.spire.presentation.packages.sprheca)(arg1));
      return recoveredValue0;
   }


   public static sprheca spr_u254B__u3027_/* $VF was: spr╋〧 */(spruhca spruhca) {
      return new sprheca(spruhca, 0, 0);
   }

      public static boolean spr_u2542__u3028_(com.spire.presentation.packages.sprheca arg0, com.spire.presentation.packages.sprheca arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprheca)(arg0)).spr_u2013__u3028_((com.spire.presentation.packages.sprheca)(arg1));
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


      public static boolean spr_u2538__u3027_(com.spire.presentation.packages.sprheca arg0, com.spire.presentation.packages.sprheca arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprheca)(arg0)).spr_u2046__u3028_((com.spire.presentation.packages.sprheca)(arg1));
      if (!(recoveredValue0 <= 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


      public static boolean spr_u2583__u3028_(com.spire.presentation.packages.sprheca arg0, com.spire.presentation.packages.sprheca arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprheca)(arg0)).spr_u2046__u3028_((com.spire.presentation.packages.sprheca)(arg1));
      if (!(recoveredValue0 < 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   public int spr_u2046__u3028_/* $VF was: spr⁆〨 */(sprheca sprheca) {
      if (this.spr_u203C_ != sprheca.spr_u203C_) {
         try {
            throw new Exception(sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\b1\u000e5\b;\u000e'\\9\u0015'\u00115\b7\u0014"));
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      this.spr_u233C__u322F__u20E0_/* $VF was: spr⌼㈯⃠ */();
      sprheca.spr_u233C__u322F__u20E0_/* $VF was: spr⌼㈯⃠ */();
      if (this.spr_u2031_ == sprheca.spr_u2031_) {
         if (this.spr_u201D_ == sprheca.spr_u201D_) {
            return 0;
         } else {
            return this.spr_u201D_ < sprheca.spr_u201D_ ? -1 : 1;
         }
      } else {
         return this.spr_u2031_ < sprheca.spr_u2031_ ? -1 : 1;
      }
   }

   public sprheca spr_u2517__u322F__u20E0_/* $VF was: spr┗㈯⃠ */() {
      return new sprheca(this.spr_u203C_, this.spr_u2031_, this.spr_u252F__u3027_/* $VF was: spr┯〧 */().spr_u2531__u3180_/* $VF was: spr┱ㆀ */().length());
   }

   public ParagraphEx spr_u2550__u3027_/* $VF was: spr═〧 */() {
      return this.spr_u203C_.spr_u2550__u3027_/* $VF was: spr═〧 */();
   }

   public static sprheca spr_u2591__u3027_/* $VF was: spr░〧 */(spruhca spruhca) {
      return new sprheca(spruhca, 0, -1);
   }

      public static boolean spr_u2584__u3027_(com.spire.presentation.packages.sprheca arg0, com.spire.presentation.packages.sprheca arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprheca)(arg0)).spr_u2046__u3028_((com.spire.presentation.packages.sprheca)(arg1));
      if (!(recoveredValue0 > 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   private void spr_u233C__u322F__u20E0_() {
      sprheca var10000 = this;

      while(true) {
         if (var10000.spr_u201D_ < 0) {
            if (this.spr_u2526__u322C__u20DD_() < this.spr_u2031_) {
               --this.spr_u2031_;
               var10000 = this;
               this.spr_u201D_ += this.spr_u252F__u3027_().spr_u2531__u3180_().length();
               continue;
            }

            var10000 = this;
            this.spr_u201D_ = -1;
            break;
         }

         var10000 = this;
         break;
      }

      while(var10000.spr_u258D__u322C__u20DD_() > this.spr_u2031_ && this.spr_u201D_ >= this.spr_u252F__u3027_().spr_u2531__u3180_().length()) {
         var10000 = this;
         this.spr_u201D_ -= this.spr_u252F__u3027_().spr_u2531__u3180_().length();
         ++this.spr_u2031_;
      }

      if (this.spr_u258D__u322C__u20DD_() <= this.spr_u2031_ && this.spr_u201D_ >= this.spr_u252F__u3027_().spr_u2531__u3180_().length()) {
         this.spr_u2031_ = this.spr_u2550__u3027_().getTextRanges().getCount() - 1;
         this.spr_u201D_ = this.spr_u252F__u3027_().spr_u2531__u3180_().length();
      }

   }

   private int spr_u2526__u322C__u20DD_() { int value = this.spr_u2031_; return value <= 0 ? 0 : value - 4; }

   private int spr_u258D__u322C__u20DD_() {
      com.spire.presentation.ParagraphEx recoveredValue0 = ((com.spire.presentation.packages.sprheca)(this)).spr_u2550__u3027_();
      if (recoveredValue0 == null) {
         int recoveredValue1 = this.spr_u2031_;
         return (int)(recoveredValue1);
      } else {
         int recoveredValue2 = this.spr_u2031_;
         com.spire.presentation.ParagraphEx recoveredValue3 = ((com.spire.presentation.packages.sprheca)(this)).spr_u2550__u3027_();
         com.spire.presentation.collections.TextRangeCollection recoveredValue4 = ((com.spire.presentation.ParagraphEx)(recoveredValue3)).getTextRanges();
         int recoveredValue5 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue4)).getCount();
         int recoveredValue6 = (recoveredValue5 - 1);
         if (recoveredValue2 >= recoveredValue6) {
            int recoveredValue7 = this.spr_u2031_;
            return (int)(recoveredValue7);
         } else {
            int recoveredValue8 = this.spr_u2031_;
            int recoveredValue9 = (recoveredValue8 + 1);
            return (int)(recoveredValue9);
         }
      }
   }

   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.sprheca recoveredValue0 = ((com.spire.presentation.packages.sprheca)(this)).spr_u2122__u2042_();
      return (java.lang.Object)(recoveredValue0);
   }

}
