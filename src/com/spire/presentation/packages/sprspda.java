package com.spire.presentation.packages;

public class sprspda extends sprfjda {
   private sprpyda spr_u2031_;

   @Override
   public void spr_u2532__u215D_/* $VF was: spr┲⅝ */() {
      this.spr_u2542__u215D_/* $VF was: spr╂⅝ */();
   }

   @Override
   public void spr_u2542__u215D_/* $VF was: spr╂⅝ */() {
      this.spr_u2031_ = new sprpyda();
      int i = 0;
      int j = this.spr_u253C__u215D_/* $VF was: spr┼⅝ */();

      while (i < j) {
         i += 3;
         int k = this.spr_u253C__u215D_/* $VF was: spr┼⅝ */();
         if (k > 0) {
            byte[] abyte = this.spr_u2046__u2514_/* $VF was: spr⁆└ */(k);
            spraxda spraxda = new spraxda(abyte);
            this.spr_u2031_.spr_u2594__u215C_/* $VF was: spr▔⅜ */(spraxda);
            i += k;
         }
      }

      this.spr_u257C__u215D_/* $VF was: spr╼⅝ */(this.spr_u2031_);
   }

   @Override
   public void spr_u2511__u253A_/* $VF was: spr┑┺ */() {
      super.spr_u2511__u253A_/* $VF was: spr┑┺ */();
      this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u00A7__u215E_/* $VF was: spr§⅞ */().spr_u250F__u215B_/* $VF was: spr┏⅛ */(this.spr_u2031_);
      this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u00A7__u215E_/* $VF was: spr§⅞ */().spr_u257E__u215B_/* $VF was: spr╾⅛ */();
   }

   public sprspda(sprmqda sprmqda, byte[] abyte) {
      super(sprmqda, (byte)11, abyte);
   }

   public static boolean spr_u25A2__u215C_/* $VF was: spr▢⅜ */(String s, String s1) {
      int i;
      if ((i = sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s1, '*')) == -1) {
         return sprraia.spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(s, s1, true, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) == 0;
      } else if (i != s1.length() - 1 && s1.charAt(i + 1) != '.') {
         return false;
      } else if (sprraia.spr_u2538__u21C6__uFEFF__u2014_/* $VF was: spr┸⇆﻿— */(s1, '*', i + 1) != -1) {
         return false;
      } else {
         String s2 = sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s1, i + 1);
         int j;
         if ((j = s.length() - s2.length()) <= 0) {
            return false;
         } else if (sprraia.spr_u2120__u21C6__uFEFF__u2014_/* $VF was: spr℠⇆﻿— */(s, j, s2, 0, s2.length(), true, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) != 0) {
            return false;
         } else if (i == 0) {
            int k;
            return (k = sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s, '.')) == -1 || k >= s.length() - s2.length();
         } else {
            String s3 = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s1, 0, i);
            return sprraia.spr_u2120__u21C6__uFEFF__u2014_/* $VF was: spr℠⇆﻿— */(s, 0, s3, 0, s3.length(), true, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) == 0;
         }
      }
   }

   private void spr_u257C__u215D_(com.spire.presentation.packages.sprpyda arg0) {
      com.spire.presentation.packages.sprmqda recoveredValue0 = ((com.spire.presentation.packages.sprspda)(this)).spr_u2531__u00AC_();
      com.spire.presentation.packages.sprvida recoveredValue1 = (com.spire.presentation.packages.sprvida)(recoveredValue0);
      com.spire.presentation.packages.sprvida recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 42;
      com.spire.presentation.packages.spraqda recoveredValue4 = ((com.spire.presentation.packages.sprvida)(recoveredValue2)).spr_u2157__u215C_();
      boolean recoveredValue5 = ((com.spire.presentation.packages.spraqda)(recoveredValue4)).spr_u2516__u215C_();
      if ((recoveredValue5 ? 1 : 0) == 0) {
         this.spr_u3027__u215D_((com.spire.presentation.packages.sprvida)(recoveredValue2), (byte)(recoveredValue3));
         return;
      } else {
         this.spr_u2528__u215D_((com.spire.presentation.packages.sprvida)(recoveredValue2), (byte)(recoveredValue3));
         return;
      }
   }

   private void spr_u2528__u215D_(com.spire.presentation.packages.sprvida arg0, byte arg1) {
      com.spire.presentation.packages.spraqda recoveredValue0 = ((com.spire.presentation.packages.sprvida)(arg0)).spr_u2157__u215C_();
      com.spire.presentation.packages.sprpyda recoveredValue1 = ((com.spire.presentation.packages.sprspda)(this)).spr_u2031_;
      com.spire.presentation.packages.sprqmda recoveredValue2 = ((com.spire.presentation.packages.spraqda)(recoveredValue0)).spr_u00AC__u215D_((com.spire.presentation.packages.sprpyda)(recoveredValue1));
      com.spire.presentation.packages.sprqmda recoveredValue3 = recoveredValue2;
      boolean recoveredValue4 = ((com.spire.presentation.packages.sprqmda)(recoveredValue2)).spr_u253D__u215B_();
      if (!((recoveredValue4 ? 1 : 0) == 0)) {
         return;
      }
      int recoveredValue5 = ((com.spire.presentation.packages.sprqmda)(recoveredValue3)).spr_u224C__u222B_();
      long recoveredValue6 = (long)(recoveredValue5);
      long recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (int)(recoveredValue6);
      switch (recoveredValue8) {
         case -2146762495: {
         int recoveredValue9 = (int)(arg1);
         int recoveredValue10 = (int)(45);
         looprecoveredValue11: while (true) {
            if (0 != 0) {
               int recoveredValue12 = (int)(recoveredValue9);
               int recoveredValue13 = (int)(recoveredValue10);
               recoveredValue9 = recoveredValue12;
               recoveredValue10 = recoveredValue13;
               continue looprecoveredValue11;
            } else {
               int recoveredValue14 = recoveredValue10;
               java.lang.String recoveredValue15 = "5\u0013\n\u001c\u0010\u0014\u0018]\u001f\u0018\u000e\t\u0015\u001b\u0015\u001e\u001d\t\u0019]\u000e\u0018\u001f\u0018\u0015\u000b\u0019\u0019\\\u001b\u000e\u0012\u0011]\u000f\u0018\u000e\u000b\u0019\u000fR]9\u000f\u000e\u0012\u000e]\u001f\u0012\u0018\u0018F]L\u0005\u0007MF\u0005\u0001";
               java.lang.String recoveredValue16 = com.spire.presentation.packages.sprcoa.spr_u2156__u201C_((java.lang.String)(recoveredValue15));
               java.lang.Object[] recoveredValue17 = new java.lang.Object[1];
               java.lang.Long recoveredValue18 = java.lang.Long.valueOf((long)(recoveredValue7));
               java.lang.Object recoveredValue19 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue18));
               ((java.lang.Object[])(recoveredValue17))[0] = recoveredValue19;
               java.lang.String recoveredValue20 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue16), (java.lang.Object[])(recoveredValue17));
               java.lang.String recoveredValue21 = recoveredValue20;
               com.spire.presentation.packages.sprjmda recoveredValue23 = new com.spire.presentation.packages.sprjmda((byte)((byte)(recoveredValue14)), (java.lang.String)(recoveredValue21));
               throw recoveredValue23;
            }
         }
         }
         case -2146762487: {
         int recoveredValue24 = 48;
         java.lang.String recoveredValue25 = "5\u0013\n\u001c\u0010\u0014\u0018]\u001f\u0018\u000e\t\u0015\u001b\u0015\u001e\u001d\t\u0019]\u000e\u0018\u001f\u0018\u0015\u000b\u0019\u0019\\\u001b\u000e\u0012\u0011]\u000f\u0018\u000e\u000b\u0019\u000fR]9\u000f\u000e\u0012\u000e]\u001f\u0012\u0018\u0018F]L\u0005\u0007MF\u0005\u0001";
         java.lang.String recoveredValue26 = com.spire.presentation.packages.sprcoa.spr_u2156__u201C_((java.lang.String)(recoveredValue25));
         java.lang.Object[] recoveredValue27 = new java.lang.Object[1];
         java.lang.Long recoveredValue28 = java.lang.Long.valueOf((long)(recoveredValue7));
         java.lang.Object recoveredValue29 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue28));
         ((java.lang.Object[])(recoveredValue27))[0] = recoveredValue29;
         java.lang.String recoveredValue30 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue26), (java.lang.Object[])(recoveredValue27));
         java.lang.String recoveredValue31 = recoveredValue30;
         com.spire.presentation.packages.sprjmda recoveredValue33 = new com.spire.presentation.packages.sprjmda((byte)((byte)(recoveredValue24)), (java.lang.String)(recoveredValue31));
         throw recoveredValue33;
         }
         case -2146762486: {
         int recoveredValue34 = 48;
         java.lang.String recoveredValue35 = "5\u0013\n\u001c\u0010\u0014\u0018]\u001f\u0018\u000e\t\u0015\u001b\u0015\u001e\u001d\t\u0019]\u000e\u0018\u001f\u0018\u0015\u000b\u0019\u0019\\\u001b\u000e\u0012\u0011]\u000f\u0018\u000e\u000b\u0019\u000fR]9\u000f\u000e\u0012\u000e]\u001f\u0012\u0018\u0018F]L\u0005\u0007MF\u0005\u0001";
         java.lang.String recoveredValue36 = com.spire.presentation.packages.sprcoa.spr_u2156__u201C_((java.lang.String)(recoveredValue35));
         java.lang.Object[] recoveredValue37 = new java.lang.Object[1];
         java.lang.Long recoveredValue38 = java.lang.Long.valueOf((long)(recoveredValue7));
         java.lang.Object recoveredValue39 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue38));
         ((java.lang.Object[])(recoveredValue37))[0] = recoveredValue39;
         java.lang.String recoveredValue40 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue36), (java.lang.Object[])(recoveredValue37));
         java.lang.String recoveredValue41 = recoveredValue40;
         com.spire.presentation.packages.sprjmda recoveredValue43 = new com.spire.presentation.packages.sprjmda((byte)((byte)(recoveredValue34)), (java.lang.String)(recoveredValue41));
         throw recoveredValue43;
         }
         default: {
         int recoveredValue44 = 46;
         java.lang.String recoveredValue45 = "5\u0013\n\u001c\u0010\u0014\u0018]\u001f\u0018\u000e\t\u0015\u001b\u0015\u001e\u001d\t\u0019]\u000e\u0018\u001f\u0018\u0015\u000b\u0019\u0019\\\u001b\u000e\u0012\u0011]\u000f\u0018\u000e\u000b\u0019\u000fR]9\u000f\u000e\u0012\u000e]\u001f\u0012\u0018\u0018F]L\u0005\u0007MF\u0005\u0001";
         java.lang.String recoveredValue46 = com.spire.presentation.packages.sprcoa.spr_u2156__u201C_((java.lang.String)(recoveredValue45));
         java.lang.Object[] recoveredValue47 = new java.lang.Object[1];
         java.lang.Long recoveredValue48 = java.lang.Long.valueOf((long)(recoveredValue7));
         java.lang.Object recoveredValue49 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue48));
         ((java.lang.Object[])(recoveredValue47))[0] = recoveredValue49;
         java.lang.String recoveredValue50 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue46), (java.lang.Object[])(recoveredValue47));
         java.lang.String recoveredValue51 = recoveredValue50;
         com.spire.presentation.packages.sprjmda recoveredValue53 = new com.spire.presentation.packages.sprjmda((byte)((byte)(recoveredValue44)), (java.lang.String)(recoveredValue51));
         throw recoveredValue53;
         }
      }
   }

   private void spr_u3027__u215D_(com.spire.presentation.packages.sprvida arg0, byte arg1) {
      com.spire.presentation.packages.sprpyda recoveredValue0 = ((com.spire.presentation.packages.sprspda)(this)).spr_u2031_;
      com.spire.presentation.packages.spraxda recoveredValue1 = ((com.spire.presentation.packages.sprpyda)(recoveredValue0)).spr_u232C__u00A9_((int)(0));
      com.spire.presentation.packages.spraxda recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprezha recoveredValue5 = new com.spire.presentation.packages.sprezha((byte[])((((com.spire.presentation.packages.spraxda)(recoveredValue2)).spr_u2556__u00A9_())));
      com.spire.presentation.packages.sprezha recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprwvn recoveredValue8 = new com.spire.presentation.packages.sprwvn();
      com.spire.presentation.packages.sprwvn recoveredValue9 = recoveredValue8;
      boolean recoveredValue10 = this.spr_u2046__u215D_((com.spire.presentation.packages.spraxda)(recoveredValue2));
      joinrecoveredValue11: {
if ((recoveredValue10 ? 1 : 0) != 0) {
         
         break joinrecoveredValue11;
      } else {
         java.lang.Integer recoveredValue13 = java.lang.Integer.valueOf((int)(-2146762490));
         java.lang.Object recoveredValue14 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue13));
         int recoveredValue15 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue14));
         
         break joinrecoveredValue11;
      }
      }
      boolean recoveredValue17 = this.spr_u25D1__u215D_((com.spire.presentation.packages.spraxda)(recoveredValue2));
      joinrecoveredValue18: {
if ((recoveredValue17 ? 1 : 0) != 0) {
         
         break joinrecoveredValue18;
      } else {
         java.lang.Integer recoveredValue20 = java.lang.Integer.valueOf((int)(-2146762481));
         java.lang.Object recoveredValue21 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue20));
         int recoveredValue22 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue21));
         
         break joinrecoveredValue18;
      }
      }
      com.spire.presentation.packages.sprpyda recoveredValue26 = new com.spire.presentation.packages.sprpyda((com.spire.presentation.packages.sprpyda)((((com.spire.presentation.packages.sprspda)(this)).spr_u2031_)));
      com.spire.presentation.packages.sprpyda recoveredValue27 = recoveredValue26;
      ((com.spire.presentation.packages.sprpyda)(recoveredValue26)).spr_u232C__u215D_((com.spire.presentation.packages.spraxda)(recoveredValue2));
      com.spire.presentation.packages.sprpbea recoveredValue29 = new com.spire.presentation.packages.sprpbea((com.spire.presentation.packages.sprpyda)(recoveredValue27));
      com.spire.presentation.packages.sprpbea recoveredValue30 = recoveredValue29;
      int recoveredValue31 = 0;
      int recoveredValue174;
      tryExitrecoveredValue32: {
try {
         boolean recoveredValue33 = ((com.spire.presentation.packages.sprpbea)(recoveredValue30)).spr_u00B6__u215E_((com.spire.presentation.packages.spraxda)(recoveredValue2));
         boolean recoveredValue34 = recoveredValue33;
         recoveredValue174 = (int)((recoveredValue34 ? 1 : 0));
         break tryExitrecoveredValue32;
      } catch (java.lang.RuntimeException recoveredValue36) {
         int recoveredValue37 = 0;
         if (0 != 0) {
            java.lang.Class recoveredValue38 = java.lang.Integer.TYPE;
            com.spire.presentation.packages.sprvfia recoveredValue39 = com.spire.presentation.packages.spresca.spr_u258F__u2157_((java.lang.Class)(recoveredValue38));
            com.spire.presentation.packages.sprvvja recoveredValue40 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u2527__u2510_((com.spire.presentation.packages.sprvfia)(recoveredValue39));
            java.lang.Class recoveredValue41 = int[].class;
            java.lang.Object recoveredValue42 = com.spire.presentation.packages.spresca.spr_u2502__u2158_((java.lang.Object)(recoveredValue40), (java.lang.Class)(recoveredValue41));
            int[] recoveredValue43 = (int[])((java.lang.Object)(recoveredValue42));
            int[] recoveredValue44 = recoveredValue43;
            com.spire.presentation.packages.spraqda recoveredValue45 = ((com.spire.presentation.packages.sprvida)(arg0)).spr_u2157__u215C_();
            boolean recoveredValue46 = ((com.spire.presentation.packages.spraqda)(recoveredValue45)).spr_u232B__u215D_((com.spire.presentation.packages.sprezha)(recoveredValue6), (int[])(recoveredValue44));
            if (!((recoveredValue46 ? 1 : 0) != 0)) {
               com.spire.presentation.packages.sprjmda recoveredValue50 = new com.spire.presentation.packages.sprjmda((byte)(arg1), (java.lang.String)((com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(("\u0018;'4=<5u20#!83860!4u#0208#41q3#:<u\"0##4'\u007f"))))));
               throw recoveredValue50;
            }
            return;
         } else {
            int recoveredValue51 = ((com.spire.presentation.packages.sprpbea)(recoveredValue30)).spr_u2591__u201D_();
            switch (recoveredValue51) {
               case 1: {
               int recoveredValue52 = (int)(arg1);
               int recoveredValue53 = (int)(45);
               looprecoveredValue54: while (true) {
                  if (0 != 0) {
                     int recoveredValue55 = (int)(recoveredValue52);
                     int recoveredValue56 = (int)(recoveredValue53);
                     recoveredValue52 = recoveredValue55;
                     recoveredValue53 = recoveredValue56;
                     continue looprecoveredValue54;
                  } else {
                     int recoveredValue57 = recoveredValue53;
                     java.lang.Integer recoveredValue58 = java.lang.Integer.valueOf((int)(-2146762495));
                     java.lang.Object recoveredValue59 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue58));
                     int recoveredValue60 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue59));
                     java.lang.Class recoveredValue61 = java.lang.Integer.TYPE;
                     com.spire.presentation.packages.sprvfia recoveredValue62 = com.spire.presentation.packages.spresca.spr_u258F__u2157_((java.lang.Class)(recoveredValue61));
                     com.spire.presentation.packages.sprvvja recoveredValue63 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u2527__u2510_((com.spire.presentation.packages.sprvfia)(recoveredValue62));
                     java.lang.Class recoveredValue64 = int[].class;
                     java.lang.Object recoveredValue65 = com.spire.presentation.packages.spresca.spr_u2502__u2158_((java.lang.Object)(recoveredValue63), (java.lang.Class)(recoveredValue64));
                     int[] recoveredValue66 = (int[])((java.lang.Object)(recoveredValue65));
                     int[] recoveredValue67 = recoveredValue66;
                     com.spire.presentation.packages.spraqda recoveredValue68 = ((com.spire.presentation.packages.sprvida)(arg0)).spr_u2157__u215C_();
                     boolean recoveredValue69 = ((com.spire.presentation.packages.spraqda)(recoveredValue68)).spr_u232B__u215D_((com.spire.presentation.packages.sprezha)(recoveredValue6), (int[])(recoveredValue67));
                     if (!((recoveredValue69 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprjmda recoveredValue73 = new com.spire.presentation.packages.sprjmda((byte)((byte)(recoveredValue57)), (java.lang.String)((com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(("\u0018;'4=<5u20#!83860!4u#0208#41q3#:<u\"0##4'\u007f"))))));
                        throw recoveredValue73;
                     }
                     return;
                  }
               }
               }
               case 2: {
               java.lang.Integer recoveredValue74 = java.lang.Integer.valueOf((int)(-2146762494));
               java.lang.Object recoveredValue75 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue74));
               int recoveredValue76 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue75));
               java.lang.Class recoveredValue77 = java.lang.Integer.TYPE;
               com.spire.presentation.packages.sprvfia recoveredValue78 = com.spire.presentation.packages.spresca.spr_u258F__u2157_((java.lang.Class)(recoveredValue77));
               com.spire.presentation.packages.sprvvja recoveredValue79 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u2527__u2510_((com.spire.presentation.packages.sprvfia)(recoveredValue78));
               java.lang.Class recoveredValue80 = int[].class;
               java.lang.Object recoveredValue81 = com.spire.presentation.packages.spresca.spr_u2502__u2158_((java.lang.Object)(recoveredValue79), (java.lang.Class)(recoveredValue80));
               int[] recoveredValue82 = (int[])((java.lang.Object)(recoveredValue81));
               int[] recoveredValue83 = recoveredValue82;
               com.spire.presentation.packages.spraqda recoveredValue84 = ((com.spire.presentation.packages.sprvida)(arg0)).spr_u2157__u215C_();
               boolean recoveredValue85 = ((com.spire.presentation.packages.spraqda)(recoveredValue84)).spr_u232B__u215D_((com.spire.presentation.packages.sprezha)(recoveredValue6), (int[])(recoveredValue83));
               if (!((recoveredValue85 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprjmda recoveredValue89 = new com.spire.presentation.packages.sprjmda((byte)(arg1), (java.lang.String)((com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(("\u0018;'4=<5u20#!83860!4u#0208#41q3#:<u\"0##4'\u007f"))))));
                  throw recoveredValue89;
               }
               return;
               }
               case 8: {
               java.lang.Integer recoveredValue90 = java.lang.Integer.valueOf((int)(-2146869232));
               java.lang.Object recoveredValue91 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue90));
               int recoveredValue92 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue91));
               java.lang.Class recoveredValue93 = java.lang.Integer.TYPE;
               com.spire.presentation.packages.sprvfia recoveredValue94 = com.spire.presentation.packages.spresca.spr_u258F__u2157_((java.lang.Class)(recoveredValue93));
               com.spire.presentation.packages.sprvvja recoveredValue95 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u2527__u2510_((com.spire.presentation.packages.sprvfia)(recoveredValue94));
               java.lang.Class recoveredValue96 = int[].class;
               java.lang.Object recoveredValue97 = com.spire.presentation.packages.spresca.spr_u2502__u2158_((java.lang.Object)(recoveredValue95), (java.lang.Class)(recoveredValue96));
               int[] recoveredValue98 = (int[])((java.lang.Object)(recoveredValue97));
               int[] recoveredValue99 = recoveredValue98;
               com.spire.presentation.packages.spraqda recoveredValue100 = ((com.spire.presentation.packages.sprvida)(arg0)).spr_u2157__u215C_();
               boolean recoveredValue101 = ((com.spire.presentation.packages.spraqda)(recoveredValue100)).spr_u232B__u215D_((com.spire.presentation.packages.sprezha)(recoveredValue6), (int[])(recoveredValue99));
               if (!((recoveredValue101 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprjmda recoveredValue105 = new com.spire.presentation.packages.sprjmda((byte)(arg1), (java.lang.String)((com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(("\u0018;'4=<5u20#!83860!4u#0208#41q3#:<u\"0##4'\u007f"))))));
                  throw recoveredValue105;
               }
               return;
               }
               case 32: {
               int recoveredValue106 = 48;
               java.lang.Integer recoveredValue107 = java.lang.Integer.valueOf((int)(-2146762487));
               java.lang.Object recoveredValue108 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue107));
               int recoveredValue109 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue108));
               java.lang.Class recoveredValue110 = java.lang.Integer.TYPE;
               com.spire.presentation.packages.sprvfia recoveredValue111 = com.spire.presentation.packages.spresca.spr_u258F__u2157_((java.lang.Class)(recoveredValue110));
               com.spire.presentation.packages.sprvvja recoveredValue112 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u2527__u2510_((com.spire.presentation.packages.sprvfia)(recoveredValue111));
               java.lang.Class recoveredValue113 = int[].class;
               java.lang.Object recoveredValue114 = com.spire.presentation.packages.spresca.spr_u2502__u2158_((java.lang.Object)(recoveredValue112), (java.lang.Class)(recoveredValue113));
               int[] recoveredValue115 = (int[])((java.lang.Object)(recoveredValue114));
               int[] recoveredValue116 = recoveredValue115;
               com.spire.presentation.packages.spraqda recoveredValue117 = ((com.spire.presentation.packages.sprvida)(arg0)).spr_u2157__u215C_();
               boolean recoveredValue118 = ((com.spire.presentation.packages.spraqda)(recoveredValue117)).spr_u232B__u215D_((com.spire.presentation.packages.sprezha)(recoveredValue6), (int[])(recoveredValue116));
               if (!((recoveredValue118 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprjmda recoveredValue122 = new com.spire.presentation.packages.sprjmda((byte)((byte)(recoveredValue106)), (java.lang.String)((com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(("\u0018;'4=<5u20#!83860!4u#0208#41q3#:<u\"0##4'\u007f"))))));
                  throw recoveredValue122;
               }
               return;
               }
               case 1024: {
               java.lang.Integer recoveredValue123 = java.lang.Integer.valueOf((int)(-2146869223));
               java.lang.Object recoveredValue124 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue123));
               int recoveredValue125 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue124));
               java.lang.Class recoveredValue126 = java.lang.Integer.TYPE;
               com.spire.presentation.packages.sprvfia recoveredValue127 = com.spire.presentation.packages.spresca.spr_u258F__u2157_((java.lang.Class)(recoveredValue126));
               com.spire.presentation.packages.sprvvja recoveredValue128 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u2527__u2510_((com.spire.presentation.packages.sprvfia)(recoveredValue127));
               java.lang.Class recoveredValue129 = int[].class;
               java.lang.Object recoveredValue130 = com.spire.presentation.packages.spresca.spr_u2502__u2158_((java.lang.Object)(recoveredValue128), (java.lang.Class)(recoveredValue129));
               int[] recoveredValue131 = (int[])((java.lang.Object)(recoveredValue130));
               int[] recoveredValue132 = recoveredValue131;
               com.spire.presentation.packages.spraqda recoveredValue133 = ((com.spire.presentation.packages.sprvida)(arg0)).spr_u2157__u215C_();
               boolean recoveredValue134 = ((com.spire.presentation.packages.spraqda)(recoveredValue133)).spr_u232B__u215D_((com.spire.presentation.packages.sprezha)(recoveredValue6), (int[])(recoveredValue132));
               if (!((recoveredValue134 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprjmda recoveredValue138 = new com.spire.presentation.packages.sprjmda((byte)(arg1), (java.lang.String)((com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(("\u0018;'4=<5u20#!83860!4u#0208#41q3#:<u\"0##4'\u007f"))))));
                  throw recoveredValue138;
               }
               return;
               }
               case 65536: {
               int recoveredValue139 = 48;
               java.lang.Integer recoveredValue140 = java.lang.Integer.valueOf((int)(-2146762486));
               java.lang.Object recoveredValue141 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue140));
               int recoveredValue142 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue141));
               java.lang.Class recoveredValue143 = java.lang.Integer.TYPE;
               com.spire.presentation.packages.sprvfia recoveredValue144 = com.spire.presentation.packages.spresca.spr_u258F__u2157_((java.lang.Class)(recoveredValue143));
               com.spire.presentation.packages.sprvvja recoveredValue145 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u2527__u2510_((com.spire.presentation.packages.sprvfia)(recoveredValue144));
               java.lang.Class recoveredValue146 = int[].class;
               java.lang.Object recoveredValue147 = com.spire.presentation.packages.spresca.spr_u2502__u2158_((java.lang.Object)(recoveredValue145), (java.lang.Class)(recoveredValue146));
               int[] recoveredValue148 = (int[])((java.lang.Object)(recoveredValue147));
               int[] recoveredValue149 = recoveredValue148;
               com.spire.presentation.packages.spraqda recoveredValue150 = ((com.spire.presentation.packages.sprvida)(arg0)).spr_u2157__u215C_();
               boolean recoveredValue151 = ((com.spire.presentation.packages.spraqda)(recoveredValue150)).spr_u232B__u215D_((com.spire.presentation.packages.sprezha)(recoveredValue6), (int[])(recoveredValue149));
               if (!((recoveredValue151 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprjmda recoveredValue155 = new com.spire.presentation.packages.sprjmda((byte)((byte)(recoveredValue139)), (java.lang.String)((com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(("\u0018;'4=<5u20#!83860!4u#0208#41q3#:<u\"0##4'\u007f"))))));
                  throw recoveredValue155;
               }
               return;
               }
               default: {
               int recoveredValue156 = 46;
               int recoveredValue157 = ((com.spire.presentation.packages.sprpbea)(recoveredValue30)).spr_u2591__u201D_();
               java.lang.Integer recoveredValue158 = java.lang.Integer.valueOf((int)(recoveredValue157));
               java.lang.Object recoveredValue159 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue158));
               int recoveredValue160 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue159));
               java.lang.Class recoveredValue161 = java.lang.Integer.TYPE;
               com.spire.presentation.packages.sprvfia recoveredValue162 = com.spire.presentation.packages.spresca.spr_u258F__u2157_((java.lang.Class)(recoveredValue161));
               com.spire.presentation.packages.sprvvja recoveredValue163 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u2527__u2510_((com.spire.presentation.packages.sprvfia)(recoveredValue162));
               java.lang.Class recoveredValue164 = int[].class;
               java.lang.Object recoveredValue165 = com.spire.presentation.packages.spresca.spr_u2502__u2158_((java.lang.Object)(recoveredValue163), (java.lang.Class)(recoveredValue164));
               int[] recoveredValue166 = (int[])((java.lang.Object)(recoveredValue165));
               int[] recoveredValue167 = recoveredValue166;
               com.spire.presentation.packages.spraqda recoveredValue168 = ((com.spire.presentation.packages.sprvida)(arg0)).spr_u2157__u215C_();
               boolean recoveredValue169 = ((com.spire.presentation.packages.spraqda)(recoveredValue168)).spr_u232B__u215D_((com.spire.presentation.packages.sprezha)(recoveredValue6), (int[])(recoveredValue167));
               if (!((recoveredValue169 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprjmda recoveredValue173 = new com.spire.presentation.packages.sprjmda((byte)((byte)(recoveredValue156)), (java.lang.String)((com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(("\u0018;'4=<5u20#!83860!4u#0208#41q3#:<u\"0##4'\u007f"))))));
                  throw recoveredValue173;
               }
               return;
               }
            }
         }
      }
      }
      if (recoveredValue174 != 0) {
         java.lang.Class recoveredValue175 = java.lang.Integer.TYPE;
         com.spire.presentation.packages.sprvfia recoveredValue176 = com.spire.presentation.packages.spresca.spr_u258F__u2157_((java.lang.Class)(recoveredValue175));
         com.spire.presentation.packages.sprvvja recoveredValue177 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u2527__u2510_((com.spire.presentation.packages.sprvfia)(recoveredValue176));
         java.lang.Class recoveredValue178 = int[].class;
         java.lang.Object recoveredValue179 = com.spire.presentation.packages.spresca.spr_u2502__u2158_((java.lang.Object)(recoveredValue177), (java.lang.Class)(recoveredValue178));
         int[] recoveredValue180 = (int[])((java.lang.Object)(recoveredValue179));
         int[] recoveredValue181 = recoveredValue180;
         com.spire.presentation.packages.spraqda recoveredValue182 = ((com.spire.presentation.packages.sprvida)(arg0)).spr_u2157__u215C_();
         boolean recoveredValue183 = ((com.spire.presentation.packages.spraqda)(recoveredValue182)).spr_u232B__u215D_((com.spire.presentation.packages.sprezha)(recoveredValue6), (int[])(recoveredValue181));
         if (!((recoveredValue183 ? 1 : 0) != 0)) {
            com.spire.presentation.packages.sprjmda recoveredValue187 = new com.spire.presentation.packages.sprjmda((byte)(arg1), (java.lang.String)((com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(("\u0018;'4=<5u20#!83860!4u#0208#41q3#:<u\"0##4'\u007f"))))));
            throw recoveredValue187;
         }
         return;
      } else {
         int recoveredValue188 = ((com.spire.presentation.packages.sprpbea)(recoveredValue30)).spr_u2591__u201D_();
         switch (recoveredValue188) {
            case 1: {
            int recoveredValue189 = (int)(arg1);
            int recoveredValue190 = (int)(45);
            looprecoveredValue191: while (true) {
               if (0 != 0) {
                  int recoveredValue192 = (int)(recoveredValue189);
                  int recoveredValue193 = (int)(recoveredValue190);
                  recoveredValue189 = recoveredValue192;
                  recoveredValue190 = recoveredValue193;
                  continue looprecoveredValue191;
               } else {
                  int recoveredValue194 = recoveredValue190;
                  java.lang.Integer recoveredValue195 = java.lang.Integer.valueOf((int)(-2146762495));
                  java.lang.Object recoveredValue196 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue195));
                  int recoveredValue197 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue196));
                  java.lang.Class recoveredValue198 = java.lang.Integer.TYPE;
                  com.spire.presentation.packages.sprvfia recoveredValue199 = com.spire.presentation.packages.spresca.spr_u258F__u2157_((java.lang.Class)(recoveredValue198));
                  com.spire.presentation.packages.sprvvja recoveredValue200 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u2527__u2510_((com.spire.presentation.packages.sprvfia)(recoveredValue199));
                  java.lang.Class recoveredValue201 = int[].class;
                  java.lang.Object recoveredValue202 = com.spire.presentation.packages.spresca.spr_u2502__u2158_((java.lang.Object)(recoveredValue200), (java.lang.Class)(recoveredValue201));
                  int[] recoveredValue203 = (int[])((java.lang.Object)(recoveredValue202));
                  int[] recoveredValue204 = recoveredValue203;
                  com.spire.presentation.packages.spraqda recoveredValue205 = ((com.spire.presentation.packages.sprvida)(arg0)).spr_u2157__u215C_();
                  boolean recoveredValue206 = ((com.spire.presentation.packages.spraqda)(recoveredValue205)).spr_u232B__u215D_((com.spire.presentation.packages.sprezha)(recoveredValue6), (int[])(recoveredValue204));
                  if (!((recoveredValue206 ? 1 : 0) != 0)) {
                     com.spire.presentation.packages.sprjmda recoveredValue210 = new com.spire.presentation.packages.sprjmda((byte)((byte)(recoveredValue194)), (java.lang.String)((com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(("\u0018;'4=<5u20#!83860!4u#0208#41q3#:<u\"0##4'\u007f"))))));
                     throw recoveredValue210;
                  }
                  return;
               }
            }
            }
            case 2: {
            java.lang.Integer recoveredValue211 = java.lang.Integer.valueOf((int)(-2146762494));
            java.lang.Object recoveredValue212 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue211));
            int recoveredValue213 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue212));
            java.lang.Class recoveredValue214 = java.lang.Integer.TYPE;
            com.spire.presentation.packages.sprvfia recoveredValue215 = com.spire.presentation.packages.spresca.spr_u258F__u2157_((java.lang.Class)(recoveredValue214));
            com.spire.presentation.packages.sprvvja recoveredValue216 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u2527__u2510_((com.spire.presentation.packages.sprvfia)(recoveredValue215));
            java.lang.Class recoveredValue217 = int[].class;
            java.lang.Object recoveredValue218 = com.spire.presentation.packages.spresca.spr_u2502__u2158_((java.lang.Object)(recoveredValue216), (java.lang.Class)(recoveredValue217));
            int[] recoveredValue219 = (int[])((java.lang.Object)(recoveredValue218));
            int[] recoveredValue220 = recoveredValue219;
            com.spire.presentation.packages.spraqda recoveredValue221 = ((com.spire.presentation.packages.sprvida)(arg0)).spr_u2157__u215C_();
            boolean recoveredValue222 = ((com.spire.presentation.packages.spraqda)(recoveredValue221)).spr_u232B__u215D_((com.spire.presentation.packages.sprezha)(recoveredValue6), (int[])(recoveredValue220));
            if (!((recoveredValue222 ? 1 : 0) != 0)) {
               com.spire.presentation.packages.sprjmda recoveredValue226 = new com.spire.presentation.packages.sprjmda((byte)(arg1), (java.lang.String)((com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(("\u0018;'4=<5u20#!83860!4u#0208#41q3#:<u\"0##4'\u007f"))))));
               throw recoveredValue226;
            }
            return;
            }
            case 8: {
            java.lang.Integer recoveredValue227 = java.lang.Integer.valueOf((int)(-2146869232));
            java.lang.Object recoveredValue228 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue227));
            int recoveredValue229 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue228));
            java.lang.Class recoveredValue230 = java.lang.Integer.TYPE;
            com.spire.presentation.packages.sprvfia recoveredValue231 = com.spire.presentation.packages.spresca.spr_u258F__u2157_((java.lang.Class)(recoveredValue230));
            com.spire.presentation.packages.sprvvja recoveredValue232 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u2527__u2510_((com.spire.presentation.packages.sprvfia)(recoveredValue231));
            java.lang.Class recoveredValue233 = int[].class;
            java.lang.Object recoveredValue234 = com.spire.presentation.packages.spresca.spr_u2502__u2158_((java.lang.Object)(recoveredValue232), (java.lang.Class)(recoveredValue233));
            int[] recoveredValue235 = (int[])((java.lang.Object)(recoveredValue234));
            int[] recoveredValue236 = recoveredValue235;
            com.spire.presentation.packages.spraqda recoveredValue237 = ((com.spire.presentation.packages.sprvida)(arg0)).spr_u2157__u215C_();
            boolean recoveredValue238 = ((com.spire.presentation.packages.spraqda)(recoveredValue237)).spr_u232B__u215D_((com.spire.presentation.packages.sprezha)(recoveredValue6), (int[])(recoveredValue236));
            if (!((recoveredValue238 ? 1 : 0) != 0)) {
               com.spire.presentation.packages.sprjmda recoveredValue242 = new com.spire.presentation.packages.sprjmda((byte)(arg1), (java.lang.String)((com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(("\u0018;'4=<5u20#!83860!4u#0208#41q3#:<u\"0##4'\u007f"))))));
               throw recoveredValue242;
            }
            return;
            }
            case 32: {
            int recoveredValue243 = 48;
            java.lang.Integer recoveredValue244 = java.lang.Integer.valueOf((int)(-2146762487));
            java.lang.Object recoveredValue245 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue244));
            int recoveredValue246 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue245));
            java.lang.Class recoveredValue247 = java.lang.Integer.TYPE;
            com.spire.presentation.packages.sprvfia recoveredValue248 = com.spire.presentation.packages.spresca.spr_u258F__u2157_((java.lang.Class)(recoveredValue247));
            com.spire.presentation.packages.sprvvja recoveredValue249 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u2527__u2510_((com.spire.presentation.packages.sprvfia)(recoveredValue248));
            java.lang.Class recoveredValue250 = int[].class;
            java.lang.Object recoveredValue251 = com.spire.presentation.packages.spresca.spr_u2502__u2158_((java.lang.Object)(recoveredValue249), (java.lang.Class)(recoveredValue250));
            int[] recoveredValue252 = (int[])((java.lang.Object)(recoveredValue251));
            int[] recoveredValue253 = recoveredValue252;
            com.spire.presentation.packages.spraqda recoveredValue254 = ((com.spire.presentation.packages.sprvida)(arg0)).spr_u2157__u215C_();
            boolean recoveredValue255 = ((com.spire.presentation.packages.spraqda)(recoveredValue254)).spr_u232B__u215D_((com.spire.presentation.packages.sprezha)(recoveredValue6), (int[])(recoveredValue253));
            if (!((recoveredValue255 ? 1 : 0) != 0)) {
               com.spire.presentation.packages.sprjmda recoveredValue259 = new com.spire.presentation.packages.sprjmda((byte)((byte)(recoveredValue243)), (java.lang.String)((com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(("\u0018;'4=<5u20#!83860!4u#0208#41q3#:<u\"0##4'\u007f"))))));
               throw recoveredValue259;
            }
            return;
            }
            case 1024: {
            java.lang.Integer recoveredValue260 = java.lang.Integer.valueOf((int)(-2146869223));
            java.lang.Object recoveredValue261 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue260));
            int recoveredValue262 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue261));
            java.lang.Class recoveredValue263 = java.lang.Integer.TYPE;
            com.spire.presentation.packages.sprvfia recoveredValue264 = com.spire.presentation.packages.spresca.spr_u258F__u2157_((java.lang.Class)(recoveredValue263));
            com.spire.presentation.packages.sprvvja recoveredValue265 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u2527__u2510_((com.spire.presentation.packages.sprvfia)(recoveredValue264));
            java.lang.Class recoveredValue266 = int[].class;
            java.lang.Object recoveredValue267 = com.spire.presentation.packages.spresca.spr_u2502__u2158_((java.lang.Object)(recoveredValue265), (java.lang.Class)(recoveredValue266));
            int[] recoveredValue268 = (int[])((java.lang.Object)(recoveredValue267));
            int[] recoveredValue269 = recoveredValue268;
            com.spire.presentation.packages.spraqda recoveredValue270 = ((com.spire.presentation.packages.sprvida)(arg0)).spr_u2157__u215C_();
            boolean recoveredValue271 = ((com.spire.presentation.packages.spraqda)(recoveredValue270)).spr_u232B__u215D_((com.spire.presentation.packages.sprezha)(recoveredValue6), (int[])(recoveredValue269));
            if (!((recoveredValue271 ? 1 : 0) != 0)) {
               com.spire.presentation.packages.sprjmda recoveredValue275 = new com.spire.presentation.packages.sprjmda((byte)(arg1), (java.lang.String)((com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(("\u0018;'4=<5u20#!83860!4u#0208#41q3#:<u\"0##4'\u007f"))))));
               throw recoveredValue275;
            }
            return;
            }
            case 65536: {
            int recoveredValue276 = 48;
            java.lang.Integer recoveredValue277 = java.lang.Integer.valueOf((int)(-2146762486));
            java.lang.Object recoveredValue278 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue277));
            int recoveredValue279 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue278));
            java.lang.Class recoveredValue280 = java.lang.Integer.TYPE;
            com.spire.presentation.packages.sprvfia recoveredValue281 = com.spire.presentation.packages.spresca.spr_u258F__u2157_((java.lang.Class)(recoveredValue280));
            com.spire.presentation.packages.sprvvja recoveredValue282 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u2527__u2510_((com.spire.presentation.packages.sprvfia)(recoveredValue281));
            java.lang.Class recoveredValue283 = int[].class;
            java.lang.Object recoveredValue284 = com.spire.presentation.packages.spresca.spr_u2502__u2158_((java.lang.Object)(recoveredValue282), (java.lang.Class)(recoveredValue283));
            int[] recoveredValue285 = (int[])((java.lang.Object)(recoveredValue284));
            int[] recoveredValue286 = recoveredValue285;
            com.spire.presentation.packages.spraqda recoveredValue287 = ((com.spire.presentation.packages.sprvida)(arg0)).spr_u2157__u215C_();
            boolean recoveredValue288 = ((com.spire.presentation.packages.spraqda)(recoveredValue287)).spr_u232B__u215D_((com.spire.presentation.packages.sprezha)(recoveredValue6), (int[])(recoveredValue286));
            if (!((recoveredValue288 ? 1 : 0) != 0)) {
               com.spire.presentation.packages.sprjmda recoveredValue292 = new com.spire.presentation.packages.sprjmda((byte)((byte)(recoveredValue276)), (java.lang.String)((com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(("\u0018;'4=<5u20#!83860!4u#0208#41q3#:<u\"0##4'\u007f"))))));
               throw recoveredValue292;
            }
            return;
            }
            default: {
            int recoveredValue293 = 46;
            int recoveredValue294 = ((com.spire.presentation.packages.sprpbea)(recoveredValue30)).spr_u2591__u201D_();
            java.lang.Integer recoveredValue295 = java.lang.Integer.valueOf((int)(recoveredValue294));
            java.lang.Object recoveredValue296 = com.spire.presentation.packages.spresca.spr_u2243__u2158_((java.lang.Object)(recoveredValue295));
            int recoveredValue297 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue296));
            java.lang.Class recoveredValue298 = java.lang.Integer.TYPE;
            com.spire.presentation.packages.sprvfia recoveredValue299 = com.spire.presentation.packages.spresca.spr_u258F__u2157_((java.lang.Class)(recoveredValue298));
            com.spire.presentation.packages.sprvvja recoveredValue300 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u2527__u2510_((com.spire.presentation.packages.sprvfia)(recoveredValue299));
            java.lang.Class recoveredValue301 = int[].class;
            java.lang.Object recoveredValue302 = com.spire.presentation.packages.spresca.spr_u2502__u2158_((java.lang.Object)(recoveredValue300), (java.lang.Class)(recoveredValue301));
            int[] recoveredValue303 = (int[])((java.lang.Object)(recoveredValue302));
            int[] recoveredValue304 = recoveredValue303;
            com.spire.presentation.packages.spraqda recoveredValue305 = ((com.spire.presentation.packages.sprvida)(arg0)).spr_u2157__u215C_();
            boolean recoveredValue306 = ((com.spire.presentation.packages.spraqda)(recoveredValue305)).spr_u232B__u215D_((com.spire.presentation.packages.sprezha)(recoveredValue6), (int[])(recoveredValue304));
            if (!((recoveredValue306 ? 1 : 0) != 0)) {
               com.spire.presentation.packages.sprjmda recoveredValue310 = new com.spire.presentation.packages.sprjmda((byte)((byte)(recoveredValue293)), (java.lang.String)((com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(("\u0018;'4=<5u20#!83860!4u#0208#41q3#:<u\"0##4'\u007f"))))));
               throw recoveredValue310;
            }
            return;
            }
         }
      }
   }

   private boolean spr_u2046__u215D_(com.spire.presentation.packages.spraxda arg0) {
      com.spire.presentation.packages.sprmqda recoveredValue0 = ((com.spire.presentation.packages.sprspda)(this)).spr_u2531__u00AC_();
      com.spire.presentation.packages.sprvida recoveredValue1 = (com.spire.presentation.packages.sprvida)((java.lang.Object)(recoveredValue0));
      com.spire.presentation.packages.sprvida recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u201D_();
      if (!(recoveredValue3 >= 3)) {
         return ((1 & 1) != 0);
      }
      int recoveredValue4 = 0;
      com.spire.presentation.packages.sprgida recoveredValue5 = ((com.spire.presentation.packages.sprvida)(recoveredValue2)).spr_u252C__u215D_();
      com.spire.presentation.packages.sprsnda recoveredValue6 = ((com.spire.presentation.packages.sprgida)(recoveredValue5)).spr_u2531_();
      int recoveredValue7 = ((com.spire.presentation.packages.sprsnda)(recoveredValue6)).spr_u2556__u215B_();
      switch (recoveredValue7) {
         case 0: {
         int recoveredValue8 = (int)(recoveredValue4);
         int recoveredValue9 = (int)(8);
         looprecoveredValue10: while (true) {
            if (0 != 0) {
               int recoveredValue11 = (int)(recoveredValue8);
               int recoveredValue12 = (int)(recoveredValue9);
               recoveredValue8 = recoveredValue11;
               recoveredValue9 = recoveredValue12;
               continue looprecoveredValue10;
            } else {
               int recoveredValue13 = recoveredValue9;
               java.lang.Object recoveredValue14 = null;
               java.lang.Object recoveredValue15 = null;
               com.spire.presentation.packages.sprvvda recoveredValue16 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_();
               java.lang.String recoveredValue17 = "2.5.29.15";
               com.spire.presentation.packages.sprplda recoveredValue18 = ((com.spire.presentation.packages.sprvvda)(recoveredValue16)).spr_u2243__u253B_((java.lang.String)(recoveredValue17));
               com.spire.presentation.packages.sprplda recoveredValue19 = recoveredValue18;
               com.spire.presentation.packages.sprdjda recoveredValue26;
               joinrecoveredValue20: {
         if (recoveredValue18 == null) {
                  recoveredValue26 = (com.spire.presentation.packages.sprdjda)((com.spire.presentation.packages.sprdjda)(recoveredValue14));
                  break joinrecoveredValue20;
               } else {
                  com.spire.presentation.packages.sprdjda recoveredValue23 = new com.spire.presentation.packages.sprdjda((com.spire.presentation.packages.sprplda)(recoveredValue19));
                  com.spire.presentation.packages.sprdjda recoveredValue24 = recoveredValue23;
                  recoveredValue26 = (com.spire.presentation.packages.sprdjda)(recoveredValue24);
                  break joinrecoveredValue20;
               }
               }
               com.spire.presentation.packages.sprvvda recoveredValue27 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_();
               java.lang.String recoveredValue28 = "2.5.29.37";
               com.spire.presentation.packages.sprplda recoveredValue29 = ((com.spire.presentation.packages.sprvvda)(recoveredValue27)).spr_u2243__u253B_((java.lang.String)(recoveredValue28));
               com.spire.presentation.packages.sprplda recoveredValue30 = recoveredValue29;
               com.spire.presentation.packages.sprdida recoveredValue37;
               joinrecoveredValue31: {
         if (recoveredValue29 == null) {
                  recoveredValue37 = (com.spire.presentation.packages.sprdida)((com.spire.presentation.packages.sprdida)(recoveredValue15));
                  break joinrecoveredValue31;
               } else {
                  com.spire.presentation.packages.sprdida recoveredValue34 = new com.spire.presentation.packages.sprdida((com.spire.presentation.packages.sprplda)(recoveredValue30));
                  com.spire.presentation.packages.sprdida recoveredValue35 = recoveredValue34;
                  recoveredValue37 = (com.spire.presentation.packages.sprdida)(recoveredValue35);
                  break joinrecoveredValue31;
               }
               }
               if (recoveredValue26 == null) {
                  if (!(recoveredValue26 == null)) {
                     boolean recoveredValue38 = ((com.spire.presentation.packages.sprdjda)(recoveredValue26)).spr_u2158__u215C_((int)(recoveredValue13));
                     return recoveredValue38;
                  }
                  if (!(recoveredValue37 == null)) {
                     com.spire.presentation.packages.sprwvn recoveredValue39 = ((com.spire.presentation.packages.sprdida)(recoveredValue37)).spr_u2518__u215D_();
                     java.lang.String recoveredValue40 = "`{b{g{`{d{d{f{b{`";
                     java.lang.String recoveredValue41 = com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(recoveredValue40));
                     boolean recoveredValue42 = ((com.spire.presentation.packages.sprwvn)(recoveredValue39)).contains((java.lang.Object)(recoveredValue41));
                     if ((recoveredValue42 ? 1 : 0) != 0) {
                        return ((1 & 1) != 0);
                     } else {
                        com.spire.presentation.packages.sprwvn recoveredValue43 = ((com.spire.presentation.packages.sprdida)(recoveredValue37)).spr_u2518__u215D_();
                        java.lang.String recoveredValue44 = "NSMKREHMRLRLMNKNLSHSM";
                        java.lang.String recoveredValue45 = com.spire.presentation.packages.sprcoa.spr_u2156__u201C_((java.lang.String)(recoveredValue44));
                        boolean recoveredValue46 = ((com.spire.presentation.packages.sprwvn)(recoveredValue43)).contains((java.lang.Object)(recoveredValue45));
                        if (!((recoveredValue46 ? 1 : 0) == 0)) {
                           return ((1 & 1) != 0);
                        }
                        return ((0 & 1) != 0);
                     }
                  }
                  com.spire.presentation.packages.sprvvda recoveredValue47 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_();
                  java.lang.String recoveredValue48 = "2.16.840.1.113730.1.1";
                  com.spire.presentation.packages.sprplda recoveredValue49 = ((com.spire.presentation.packages.sprvvda)(recoveredValue47)).spr_u2243__u253B_((java.lang.String)(recoveredValue48));
                  com.spire.presentation.packages.sprplda recoveredValue50 = recoveredValue49;
                  if (!(recoveredValue49 == null)) {
                     com.spire.presentation.packages.sprpjda recoveredValue52 = new com.spire.presentation.packages.sprpjda((com.spire.presentation.packages.sprplda)(recoveredValue50));
                     boolean recoveredValue53 = ((com.spire.presentation.packages.sprpjda)(recoveredValue52)).spr_u2158__u215C_((int)(64));
                     return recoveredValue53;
                  }
                  return ((1 & 1) != 0);
               } else {
                  if (!(recoveredValue37 == null)) {
                     boolean recoveredValue54 = ((com.spire.presentation.packages.sprdjda)(recoveredValue26)).spr_u2158__u215C_((int)(recoveredValue13));
                     if (!((recoveredValue54 ? 1 : 0) != 0)) {
                        return ((0 & 1) != 0);
                     }
                     com.spire.presentation.packages.sprwvn recoveredValue55 = ((com.spire.presentation.packages.sprdida)(recoveredValue37)).spr_u2518__u215D_();
                     java.lang.String recoveredValue56 = "`{b{g{`{d{d{f{b{`";
                     java.lang.String recoveredValue57 = com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(recoveredValue56));
                     boolean recoveredValue58 = ((com.spire.presentation.packages.sprwvn)(recoveredValue55)).contains((java.lang.Object)(recoveredValue57));
                     if ((recoveredValue58 ? 1 : 0) != 0) {
                        return ((1 & 1) != 0);
                     } else {
                        com.spire.presentation.packages.sprwvn recoveredValue59 = ((com.spire.presentation.packages.sprdida)(recoveredValue37)).spr_u2518__u215D_();
                        java.lang.String recoveredValue60 = "NSMKREHMRLRLMNKNLSHSM";
                        java.lang.String recoveredValue61 = com.spire.presentation.packages.sprcoa.spr_u2156__u201C_((java.lang.String)(recoveredValue60));
                        boolean recoveredValue62 = ((com.spire.presentation.packages.sprwvn)(recoveredValue59)).contains((java.lang.Object)(recoveredValue61));
                        if (!((recoveredValue62 ? 1 : 0) == 0)) {
                           return ((1 & 1) != 0);
                        }
                        return ((0 & 1) != 0);
                     }
                  }
                  if (!(recoveredValue26 == null)) {
                     boolean recoveredValue63 = ((com.spire.presentation.packages.sprdjda)(recoveredValue26)).spr_u2158__u215C_((int)(recoveredValue13));
                     return recoveredValue63;
                  }
                  if (!(recoveredValue37 == null)) {
                     com.spire.presentation.packages.sprwvn recoveredValue64 = ((com.spire.presentation.packages.sprdida)(recoveredValue37)).spr_u2518__u215D_();
                     java.lang.String recoveredValue65 = "`{b{g{`{d{d{f{b{`";
                     java.lang.String recoveredValue66 = com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(recoveredValue65));
                     boolean recoveredValue67 = ((com.spire.presentation.packages.sprwvn)(recoveredValue64)).contains((java.lang.Object)(recoveredValue66));
                     if ((recoveredValue67 ? 1 : 0) != 0) {
                        return ((1 & 1) != 0);
                     } else {
                        com.spire.presentation.packages.sprwvn recoveredValue68 = ((com.spire.presentation.packages.sprdida)(recoveredValue37)).spr_u2518__u215D_();
                        java.lang.String recoveredValue69 = "NSMKREHMRLRLMNKNLSHSM";
                        java.lang.String recoveredValue70 = com.spire.presentation.packages.sprcoa.spr_u2156__u201C_((java.lang.String)(recoveredValue69));
                        boolean recoveredValue71 = ((com.spire.presentation.packages.sprwvn)(recoveredValue68)).contains((java.lang.Object)(recoveredValue70));
                        if (!((recoveredValue71 ? 1 : 0) == 0)) {
                           return ((1 & 1) != 0);
                        }
                        return ((0 & 1) != 0);
                     }
                  }
                  com.spire.presentation.packages.sprvvda recoveredValue72 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_();
                  java.lang.String recoveredValue73 = "2.16.840.1.113730.1.1";
                  com.spire.presentation.packages.sprplda recoveredValue74 = ((com.spire.presentation.packages.sprvvda)(recoveredValue72)).spr_u2243__u253B_((java.lang.String)(recoveredValue73));
                  com.spire.presentation.packages.sprplda recoveredValue75 = recoveredValue74;
                  if (!(recoveredValue74 == null)) {
                     com.spire.presentation.packages.sprpjda recoveredValue77 = new com.spire.presentation.packages.sprpjda((com.spire.presentation.packages.sprplda)(recoveredValue75));
                     boolean recoveredValue78 = ((com.spire.presentation.packages.sprpjda)(recoveredValue77)).spr_u2158__u215C_((int)(64));
                     return recoveredValue78;
                  }
                  return ((1 & 1) != 0);
               }
            }
         }
         }
         case 1: {
         return ((0 & 1) != 0);
         }
         case 2: default: {
         java.lang.Object recoveredValue79 = null;
         java.lang.Object recoveredValue80 = null;
         com.spire.presentation.packages.sprvvda recoveredValue81 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_();
         java.lang.String recoveredValue82 = "2.5.29.15";
         com.spire.presentation.packages.sprplda recoveredValue83 = ((com.spire.presentation.packages.sprvvda)(recoveredValue81)).spr_u2243__u253B_((java.lang.String)(recoveredValue82));
         com.spire.presentation.packages.sprplda recoveredValue84 = recoveredValue83;
         com.spire.presentation.packages.sprdjda recoveredValue91;
         joinrecoveredValue85: {
   if (recoveredValue83 == null) {
            recoveredValue91 = (com.spire.presentation.packages.sprdjda)((com.spire.presentation.packages.sprdjda)(recoveredValue79));
            break joinrecoveredValue85;
         } else {
            com.spire.presentation.packages.sprdjda recoveredValue88 = new com.spire.presentation.packages.sprdjda((com.spire.presentation.packages.sprplda)(recoveredValue84));
            com.spire.presentation.packages.sprdjda recoveredValue89 = recoveredValue88;
            recoveredValue91 = (com.spire.presentation.packages.sprdjda)(recoveredValue89);
            break joinrecoveredValue85;
         }
         }
         com.spire.presentation.packages.sprvvda recoveredValue92 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_();
         java.lang.String recoveredValue93 = "2.5.29.37";
         com.spire.presentation.packages.sprplda recoveredValue94 = ((com.spire.presentation.packages.sprvvda)(recoveredValue92)).spr_u2243__u253B_((java.lang.String)(recoveredValue93));
         com.spire.presentation.packages.sprplda recoveredValue95 = recoveredValue94;
         com.spire.presentation.packages.sprdida recoveredValue102;
         joinrecoveredValue96: {
   if (recoveredValue94 == null) {
            recoveredValue102 = (com.spire.presentation.packages.sprdida)((com.spire.presentation.packages.sprdida)(recoveredValue80));
            break joinrecoveredValue96;
         } else {
            com.spire.presentation.packages.sprdida recoveredValue99 = new com.spire.presentation.packages.sprdida((com.spire.presentation.packages.sprplda)(recoveredValue95));
            com.spire.presentation.packages.sprdida recoveredValue100 = recoveredValue99;
            recoveredValue102 = (com.spire.presentation.packages.sprdida)(recoveredValue100);
            break joinrecoveredValue96;
         }
         }
         if (recoveredValue91 == null) {
            if (!(recoveredValue91 == null)) {
               boolean recoveredValue103 = ((com.spire.presentation.packages.sprdjda)(recoveredValue91)).spr_u2158__u215C_((int)(recoveredValue4));
               return recoveredValue103;
            }
            if (!(recoveredValue102 == null)) {
               com.spire.presentation.packages.sprwvn recoveredValue104 = ((com.spire.presentation.packages.sprdida)(recoveredValue102)).spr_u2518__u215D_();
               java.lang.String recoveredValue105 = "`{b{g{`{d{d{f{b{`";
               java.lang.String recoveredValue106 = com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(recoveredValue105));
               boolean recoveredValue107 = ((com.spire.presentation.packages.sprwvn)(recoveredValue104)).contains((java.lang.Object)(recoveredValue106));
               if ((recoveredValue107 ? 1 : 0) != 0) {
                  return ((1 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue108 = ((com.spire.presentation.packages.sprdida)(recoveredValue102)).spr_u2518__u215D_();
                  java.lang.String recoveredValue109 = "NSMKREHMRLRLMNKNLSHSM";
                  java.lang.String recoveredValue110 = com.spire.presentation.packages.sprcoa.spr_u2156__u201C_((java.lang.String)(recoveredValue109));
                  boolean recoveredValue111 = ((com.spire.presentation.packages.sprwvn)(recoveredValue108)).contains((java.lang.Object)(recoveredValue110));
                  if (!((recoveredValue111 ? 1 : 0) == 0)) {
                     return ((1 & 1) != 0);
                  }
                  return ((0 & 1) != 0);
               }
            }
            com.spire.presentation.packages.sprvvda recoveredValue112 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_();
            java.lang.String recoveredValue113 = "2.16.840.1.113730.1.1";
            com.spire.presentation.packages.sprplda recoveredValue114 = ((com.spire.presentation.packages.sprvvda)(recoveredValue112)).spr_u2243__u253B_((java.lang.String)(recoveredValue113));
            com.spire.presentation.packages.sprplda recoveredValue115 = recoveredValue114;
            if (!(recoveredValue114 == null)) {
               com.spire.presentation.packages.sprpjda recoveredValue117 = new com.spire.presentation.packages.sprpjda((com.spire.presentation.packages.sprplda)(recoveredValue115));
               boolean recoveredValue118 = ((com.spire.presentation.packages.sprpjda)(recoveredValue117)).spr_u2158__u215C_((int)(64));
               return recoveredValue118;
            }
            return ((1 & 1) != 0);
         } else {
            if (!(recoveredValue102 == null)) {
               boolean recoveredValue119 = ((com.spire.presentation.packages.sprdjda)(recoveredValue91)).spr_u2158__u215C_((int)(recoveredValue4));
               if (!((recoveredValue119 ? 1 : 0) != 0)) {
                  return ((0 & 1) != 0);
               }
               com.spire.presentation.packages.sprwvn recoveredValue120 = ((com.spire.presentation.packages.sprdida)(recoveredValue102)).spr_u2518__u215D_();
               java.lang.String recoveredValue121 = "`{b{g{`{d{d{f{b{`";
               java.lang.String recoveredValue122 = com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(recoveredValue121));
               boolean recoveredValue123 = ((com.spire.presentation.packages.sprwvn)(recoveredValue120)).contains((java.lang.Object)(recoveredValue122));
               if ((recoveredValue123 ? 1 : 0) != 0) {
                  return ((1 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue124 = ((com.spire.presentation.packages.sprdida)(recoveredValue102)).spr_u2518__u215D_();
                  java.lang.String recoveredValue125 = "NSMKREHMRLRLMNKNLSHSM";
                  java.lang.String recoveredValue126 = com.spire.presentation.packages.sprcoa.spr_u2156__u201C_((java.lang.String)(recoveredValue125));
                  boolean recoveredValue127 = ((com.spire.presentation.packages.sprwvn)(recoveredValue124)).contains((java.lang.Object)(recoveredValue126));
                  if (!((recoveredValue127 ? 1 : 0) == 0)) {
                     return ((1 & 1) != 0);
                  }
                  return ((0 & 1) != 0);
               }
            }
            if (!(recoveredValue91 == null)) {
               boolean recoveredValue128 = ((com.spire.presentation.packages.sprdjda)(recoveredValue91)).spr_u2158__u215C_((int)(recoveredValue4));
               return recoveredValue128;
            }
            if (!(recoveredValue102 == null)) {
               com.spire.presentation.packages.sprwvn recoveredValue129 = ((com.spire.presentation.packages.sprdida)(recoveredValue102)).spr_u2518__u215D_();
               java.lang.String recoveredValue130 = "`{b{g{`{d{d{f{b{`";
               java.lang.String recoveredValue131 = com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(recoveredValue130));
               boolean recoveredValue132 = ((com.spire.presentation.packages.sprwvn)(recoveredValue129)).contains((java.lang.Object)(recoveredValue131));
               if ((recoveredValue132 ? 1 : 0) != 0) {
                  return ((1 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue133 = ((com.spire.presentation.packages.sprdida)(recoveredValue102)).spr_u2518__u215D_();
                  java.lang.String recoveredValue134 = "NSMKREHMRLRLMNKNLSHSM";
                  java.lang.String recoveredValue135 = com.spire.presentation.packages.sprcoa.spr_u2156__u201C_((java.lang.String)(recoveredValue134));
                  boolean recoveredValue136 = ((com.spire.presentation.packages.sprwvn)(recoveredValue133)).contains((java.lang.Object)(recoveredValue135));
                  if (!((recoveredValue136 ? 1 : 0) == 0)) {
                     return ((1 & 1) != 0);
                  }
                  return ((0 & 1) != 0);
               }
            }
            com.spire.presentation.packages.sprvvda recoveredValue137 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_();
            java.lang.String recoveredValue138 = "2.16.840.1.113730.1.1";
            com.spire.presentation.packages.sprplda recoveredValue139 = ((com.spire.presentation.packages.sprvvda)(recoveredValue137)).spr_u2243__u253B_((java.lang.String)(recoveredValue138));
            com.spire.presentation.packages.sprplda recoveredValue140 = recoveredValue139;
            if (!(recoveredValue139 == null)) {
               com.spire.presentation.packages.sprpjda recoveredValue142 = new com.spire.presentation.packages.sprpjda((com.spire.presentation.packages.sprplda)(recoveredValue140));
               boolean recoveredValue143 = ((com.spire.presentation.packages.sprpjda)(recoveredValue142)).spr_u2158__u215C_((int)(64));
               return recoveredValue143;
            }
            return ((1 & 1) != 0);
         }
         }
         case 3: {
         int recoveredValue144 = 32;
         java.lang.Object recoveredValue145 = null;
         java.lang.Object recoveredValue146 = null;
         com.spire.presentation.packages.sprvvda recoveredValue147 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_();
         java.lang.String recoveredValue148 = "2.5.29.15";
         com.spire.presentation.packages.sprplda recoveredValue149 = ((com.spire.presentation.packages.sprvvda)(recoveredValue147)).spr_u2243__u253B_((java.lang.String)(recoveredValue148));
         com.spire.presentation.packages.sprplda recoveredValue150 = recoveredValue149;
         com.spire.presentation.packages.sprdjda recoveredValue157;
         joinrecoveredValue151: {
   if (recoveredValue149 == null) {
            recoveredValue157 = (com.spire.presentation.packages.sprdjda)((com.spire.presentation.packages.sprdjda)(recoveredValue145));
            break joinrecoveredValue151;
         } else {
            com.spire.presentation.packages.sprdjda recoveredValue154 = new com.spire.presentation.packages.sprdjda((com.spire.presentation.packages.sprplda)(recoveredValue150));
            com.spire.presentation.packages.sprdjda recoveredValue155 = recoveredValue154;
            recoveredValue157 = (com.spire.presentation.packages.sprdjda)(recoveredValue155);
            break joinrecoveredValue151;
         }
         }
         com.spire.presentation.packages.sprvvda recoveredValue158 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_();
         java.lang.String recoveredValue159 = "2.5.29.37";
         com.spire.presentation.packages.sprplda recoveredValue160 = ((com.spire.presentation.packages.sprvvda)(recoveredValue158)).spr_u2243__u253B_((java.lang.String)(recoveredValue159));
         com.spire.presentation.packages.sprplda recoveredValue161 = recoveredValue160;
         com.spire.presentation.packages.sprdida recoveredValue168;
         joinrecoveredValue162: {
   if (recoveredValue160 == null) {
            recoveredValue168 = (com.spire.presentation.packages.sprdida)((com.spire.presentation.packages.sprdida)(recoveredValue146));
            break joinrecoveredValue162;
         } else {
            com.spire.presentation.packages.sprdida recoveredValue165 = new com.spire.presentation.packages.sprdida((com.spire.presentation.packages.sprplda)(recoveredValue161));
            com.spire.presentation.packages.sprdida recoveredValue166 = recoveredValue165;
            recoveredValue168 = (com.spire.presentation.packages.sprdida)(recoveredValue166);
            break joinrecoveredValue162;
         }
         }
         if (recoveredValue157 == null) {
            if (!(recoveredValue157 == null)) {
               boolean recoveredValue169 = ((com.spire.presentation.packages.sprdjda)(recoveredValue157)).spr_u2158__u215C_((int)(recoveredValue144));
               return recoveredValue169;
            }
            if (!(recoveredValue168 == null)) {
               com.spire.presentation.packages.sprwvn recoveredValue170 = ((com.spire.presentation.packages.sprdida)(recoveredValue168)).spr_u2518__u215D_();
               java.lang.String recoveredValue171 = "`{b{g{`{d{d{f{b{`";
               java.lang.String recoveredValue172 = com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(recoveredValue171));
               boolean recoveredValue173 = ((com.spire.presentation.packages.sprwvn)(recoveredValue170)).contains((java.lang.Object)(recoveredValue172));
               if ((recoveredValue173 ? 1 : 0) != 0) {
                  return ((1 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue174 = ((com.spire.presentation.packages.sprdida)(recoveredValue168)).spr_u2518__u215D_();
                  java.lang.String recoveredValue175 = "NSMKREHMRLRLMNKNLSHSM";
                  java.lang.String recoveredValue176 = com.spire.presentation.packages.sprcoa.spr_u2156__u201C_((java.lang.String)(recoveredValue175));
                  boolean recoveredValue177 = ((com.spire.presentation.packages.sprwvn)(recoveredValue174)).contains((java.lang.Object)(recoveredValue176));
                  if (!((recoveredValue177 ? 1 : 0) == 0)) {
                     return ((1 & 1) != 0);
                  }
                  return ((0 & 1) != 0);
               }
            }
            com.spire.presentation.packages.sprvvda recoveredValue178 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_();
            java.lang.String recoveredValue179 = "2.16.840.1.113730.1.1";
            com.spire.presentation.packages.sprplda recoveredValue180 = ((com.spire.presentation.packages.sprvvda)(recoveredValue178)).spr_u2243__u253B_((java.lang.String)(recoveredValue179));
            com.spire.presentation.packages.sprplda recoveredValue181 = recoveredValue180;
            if (!(recoveredValue180 == null)) {
               com.spire.presentation.packages.sprpjda recoveredValue183 = new com.spire.presentation.packages.sprpjda((com.spire.presentation.packages.sprplda)(recoveredValue181));
               boolean recoveredValue184 = ((com.spire.presentation.packages.sprpjda)(recoveredValue183)).spr_u2158__u215C_((int)(64));
               return recoveredValue184;
            }
            return ((1 & 1) != 0);
         } else {
            if (!(recoveredValue168 == null)) {
               boolean recoveredValue185 = ((com.spire.presentation.packages.sprdjda)(recoveredValue157)).spr_u2158__u215C_((int)(recoveredValue144));
               if (!((recoveredValue185 ? 1 : 0) != 0)) {
                  return ((0 & 1) != 0);
               }
               com.spire.presentation.packages.sprwvn recoveredValue186 = ((com.spire.presentation.packages.sprdida)(recoveredValue168)).spr_u2518__u215D_();
               java.lang.String recoveredValue187 = "`{b{g{`{d{d{f{b{`";
               java.lang.String recoveredValue188 = com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(recoveredValue187));
               boolean recoveredValue189 = ((com.spire.presentation.packages.sprwvn)(recoveredValue186)).contains((java.lang.Object)(recoveredValue188));
               if ((recoveredValue189 ? 1 : 0) != 0) {
                  return ((1 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue190 = ((com.spire.presentation.packages.sprdida)(recoveredValue168)).spr_u2518__u215D_();
                  java.lang.String recoveredValue191 = "NSMKREHMRLRLMNKNLSHSM";
                  java.lang.String recoveredValue192 = com.spire.presentation.packages.sprcoa.spr_u2156__u201C_((java.lang.String)(recoveredValue191));
                  boolean recoveredValue193 = ((com.spire.presentation.packages.sprwvn)(recoveredValue190)).contains((java.lang.Object)(recoveredValue192));
                  if (!((recoveredValue193 ? 1 : 0) == 0)) {
                     return ((1 & 1) != 0);
                  }
                  return ((0 & 1) != 0);
               }
            }
            if (!(recoveredValue157 == null)) {
               boolean recoveredValue194 = ((com.spire.presentation.packages.sprdjda)(recoveredValue157)).spr_u2158__u215C_((int)(recoveredValue144));
               return recoveredValue194;
            }
            if (!(recoveredValue168 == null)) {
               com.spire.presentation.packages.sprwvn recoveredValue195 = ((com.spire.presentation.packages.sprdida)(recoveredValue168)).spr_u2518__u215D_();
               java.lang.String recoveredValue196 = "`{b{g{`{d{d{f{b{`";
               java.lang.String recoveredValue197 = com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(recoveredValue196));
               boolean recoveredValue198 = ((com.spire.presentation.packages.sprwvn)(recoveredValue195)).contains((java.lang.Object)(recoveredValue197));
               if ((recoveredValue198 ? 1 : 0) != 0) {
                  return ((1 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue199 = ((com.spire.presentation.packages.sprdida)(recoveredValue168)).spr_u2518__u215D_();
                  java.lang.String recoveredValue200 = "NSMKREHMRLRLMNKNLSHSM";
                  java.lang.String recoveredValue201 = com.spire.presentation.packages.sprcoa.spr_u2156__u201C_((java.lang.String)(recoveredValue200));
                  boolean recoveredValue202 = ((com.spire.presentation.packages.sprwvn)(recoveredValue199)).contains((java.lang.Object)(recoveredValue201));
                  if (!((recoveredValue202 ? 1 : 0) == 0)) {
                     return ((1 & 1) != 0);
                  }
                  return ((0 & 1) != 0);
               }
            }
            com.spire.presentation.packages.sprvvda recoveredValue203 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_();
            java.lang.String recoveredValue204 = "2.16.840.1.113730.1.1";
            com.spire.presentation.packages.sprplda recoveredValue205 = ((com.spire.presentation.packages.sprvvda)(recoveredValue203)).spr_u2243__u253B_((java.lang.String)(recoveredValue204));
            com.spire.presentation.packages.sprplda recoveredValue206 = recoveredValue205;
            if (!(recoveredValue205 == null)) {
               com.spire.presentation.packages.sprpjda recoveredValue208 = new com.spire.presentation.packages.sprpjda((com.spire.presentation.packages.sprplda)(recoveredValue206));
               boolean recoveredValue209 = ((com.spire.presentation.packages.sprpjda)(recoveredValue208)).spr_u2158__u215C_((int)(64));
               return recoveredValue209;
            }
            return ((1 & 1) != 0);
         }
         }
         case 4: {
         int recoveredValue210 = 128;
         java.lang.Object recoveredValue211 = null;
         java.lang.Object recoveredValue212 = null;
         com.spire.presentation.packages.sprvvda recoveredValue213 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_();
         java.lang.String recoveredValue214 = "2.5.29.15";
         com.spire.presentation.packages.sprplda recoveredValue215 = ((com.spire.presentation.packages.sprvvda)(recoveredValue213)).spr_u2243__u253B_((java.lang.String)(recoveredValue214));
         com.spire.presentation.packages.sprplda recoveredValue216 = recoveredValue215;
         com.spire.presentation.packages.sprdjda recoveredValue223;
         joinrecoveredValue217: {
   if (recoveredValue215 == null) {
            recoveredValue223 = (com.spire.presentation.packages.sprdjda)((com.spire.presentation.packages.sprdjda)(recoveredValue211));
            break joinrecoveredValue217;
         } else {
            com.spire.presentation.packages.sprdjda recoveredValue220 = new com.spire.presentation.packages.sprdjda((com.spire.presentation.packages.sprplda)(recoveredValue216));
            com.spire.presentation.packages.sprdjda recoveredValue221 = recoveredValue220;
            recoveredValue223 = (com.spire.presentation.packages.sprdjda)(recoveredValue221);
            break joinrecoveredValue217;
         }
         }
         com.spire.presentation.packages.sprvvda recoveredValue224 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_();
         java.lang.String recoveredValue225 = "2.5.29.37";
         com.spire.presentation.packages.sprplda recoveredValue226 = ((com.spire.presentation.packages.sprvvda)(recoveredValue224)).spr_u2243__u253B_((java.lang.String)(recoveredValue225));
         com.spire.presentation.packages.sprplda recoveredValue227 = recoveredValue226;
         com.spire.presentation.packages.sprdida recoveredValue234;
         joinrecoveredValue228: {
   if (recoveredValue226 == null) {
            recoveredValue234 = (com.spire.presentation.packages.sprdida)((com.spire.presentation.packages.sprdida)(recoveredValue212));
            break joinrecoveredValue228;
         } else {
            com.spire.presentation.packages.sprdida recoveredValue231 = new com.spire.presentation.packages.sprdida((com.spire.presentation.packages.sprplda)(recoveredValue227));
            com.spire.presentation.packages.sprdida recoveredValue232 = recoveredValue231;
            recoveredValue234 = (com.spire.presentation.packages.sprdida)(recoveredValue232);
            break joinrecoveredValue228;
         }
         }
         if (recoveredValue223 == null) {
            if (!(recoveredValue223 == null)) {
               boolean recoveredValue235 = ((com.spire.presentation.packages.sprdjda)(recoveredValue223)).spr_u2158__u215C_((int)(recoveredValue210));
               return recoveredValue235;
            }
            if (!(recoveredValue234 == null)) {
               com.spire.presentation.packages.sprwvn recoveredValue236 = ((com.spire.presentation.packages.sprdida)(recoveredValue234)).spr_u2518__u215D_();
               java.lang.String recoveredValue237 = "`{b{g{`{d{d{f{b{`";
               java.lang.String recoveredValue238 = com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(recoveredValue237));
               boolean recoveredValue239 = ((com.spire.presentation.packages.sprwvn)(recoveredValue236)).contains((java.lang.Object)(recoveredValue238));
               if ((recoveredValue239 ? 1 : 0) != 0) {
                  return ((1 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue240 = ((com.spire.presentation.packages.sprdida)(recoveredValue234)).spr_u2518__u215D_();
                  java.lang.String recoveredValue241 = "NSMKREHMRLRLMNKNLSHSM";
                  java.lang.String recoveredValue242 = com.spire.presentation.packages.sprcoa.spr_u2156__u201C_((java.lang.String)(recoveredValue241));
                  boolean recoveredValue243 = ((com.spire.presentation.packages.sprwvn)(recoveredValue240)).contains((java.lang.Object)(recoveredValue242));
                  if (!((recoveredValue243 ? 1 : 0) == 0)) {
                     return ((1 & 1) != 0);
                  }
                  return ((0 & 1) != 0);
               }
            }
            com.spire.presentation.packages.sprvvda recoveredValue244 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_();
            java.lang.String recoveredValue245 = "2.16.840.1.113730.1.1";
            com.spire.presentation.packages.sprplda recoveredValue246 = ((com.spire.presentation.packages.sprvvda)(recoveredValue244)).spr_u2243__u253B_((java.lang.String)(recoveredValue245));
            com.spire.presentation.packages.sprplda recoveredValue247 = recoveredValue246;
            if (!(recoveredValue246 == null)) {
               com.spire.presentation.packages.sprpjda recoveredValue249 = new com.spire.presentation.packages.sprpjda((com.spire.presentation.packages.sprplda)(recoveredValue247));
               boolean recoveredValue250 = ((com.spire.presentation.packages.sprpjda)(recoveredValue249)).spr_u2158__u215C_((int)(64));
               return recoveredValue250;
            }
            return ((1 & 1) != 0);
         } else {
            if (!(recoveredValue234 == null)) {
               boolean recoveredValue251 = ((com.spire.presentation.packages.sprdjda)(recoveredValue223)).spr_u2158__u215C_((int)(recoveredValue210));
               if (!((recoveredValue251 ? 1 : 0) != 0)) {
                  return ((0 & 1) != 0);
               }
               com.spire.presentation.packages.sprwvn recoveredValue252 = ((com.spire.presentation.packages.sprdida)(recoveredValue234)).spr_u2518__u215D_();
               java.lang.String recoveredValue253 = "`{b{g{`{d{d{f{b{`";
               java.lang.String recoveredValue254 = com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(recoveredValue253));
               boolean recoveredValue255 = ((com.spire.presentation.packages.sprwvn)(recoveredValue252)).contains((java.lang.Object)(recoveredValue254));
               if ((recoveredValue255 ? 1 : 0) != 0) {
                  return ((1 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue256 = ((com.spire.presentation.packages.sprdida)(recoveredValue234)).spr_u2518__u215D_();
                  java.lang.String recoveredValue257 = "NSMKREHMRLRLMNKNLSHSM";
                  java.lang.String recoveredValue258 = com.spire.presentation.packages.sprcoa.spr_u2156__u201C_((java.lang.String)(recoveredValue257));
                  boolean recoveredValue259 = ((com.spire.presentation.packages.sprwvn)(recoveredValue256)).contains((java.lang.Object)(recoveredValue258));
                  if (!((recoveredValue259 ? 1 : 0) == 0)) {
                     return ((1 & 1) != 0);
                  }
                  return ((0 & 1) != 0);
               }
            }
            if (!(recoveredValue223 == null)) {
               boolean recoveredValue260 = ((com.spire.presentation.packages.sprdjda)(recoveredValue223)).spr_u2158__u215C_((int)(recoveredValue210));
               return recoveredValue260;
            }
            if (!(recoveredValue234 == null)) {
               com.spire.presentation.packages.sprwvn recoveredValue261 = ((com.spire.presentation.packages.sprdida)(recoveredValue234)).spr_u2518__u215D_();
               java.lang.String recoveredValue262 = "`{b{g{`{d{d{f{b{`";
               java.lang.String recoveredValue263 = com.spire.presentation.packages.sprksq.spr_u2156__u201C_((java.lang.String)(recoveredValue262));
               boolean recoveredValue264 = ((com.spire.presentation.packages.sprwvn)(recoveredValue261)).contains((java.lang.Object)(recoveredValue263));
               if ((recoveredValue264 ? 1 : 0) != 0) {
                  return ((1 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue265 = ((com.spire.presentation.packages.sprdida)(recoveredValue234)).spr_u2518__u215D_();
                  java.lang.String recoveredValue266 = "NSMKREHMRLRLMNKNLSHSM";
                  java.lang.String recoveredValue267 = com.spire.presentation.packages.sprcoa.spr_u2156__u201C_((java.lang.String)(recoveredValue266));
                  boolean recoveredValue268 = ((com.spire.presentation.packages.sprwvn)(recoveredValue265)).contains((java.lang.Object)(recoveredValue267));
                  if (!((recoveredValue268 ? 1 : 0) == 0)) {
                     return ((1 & 1) != 0);
                  }
                  return ((0 & 1) != 0);
               }
            }
            com.spire.presentation.packages.sprvvda recoveredValue269 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_();
            java.lang.String recoveredValue270 = "2.16.840.1.113730.1.1";
            com.spire.presentation.packages.sprplda recoveredValue271 = ((com.spire.presentation.packages.sprvvda)(recoveredValue269)).spr_u2243__u253B_((java.lang.String)(recoveredValue270));
            com.spire.presentation.packages.sprplda recoveredValue272 = recoveredValue271;
            if (!(recoveredValue271 == null)) {
               com.spire.presentation.packages.sprpjda recoveredValue274 = new com.spire.presentation.packages.sprpjda((com.spire.presentation.packages.sprplda)(recoveredValue272));
               boolean recoveredValue275 = ((com.spire.presentation.packages.sprpjda)(recoveredValue274)).spr_u2158__u215C_((int)(64));
               return recoveredValue275;
            }
            return ((1 & 1) != 0);
         }
         }
      }
   }

   private boolean spr_u25D1__u215D_(com.spire.presentation.packages.spraxda arg0) {
      com.spire.presentation.packages.sprmqda recoveredValue0 = ((com.spire.presentation.packages.sprspda)(this)).spr_u2531__u00AC_();
      com.spire.presentation.packages.sprvida recoveredValue1 = (com.spire.presentation.packages.sprvida)((java.lang.Object)(recoveredValue0));
      com.spire.presentation.packages.sprlida recoveredValue2 = ((com.spire.presentation.packages.sprvida)(recoveredValue1)).spr_u2545__u215D_();
      java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprlida)(recoveredValue2)).spr_u2587__u215B_();
      java.lang.String recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprvvda recoveredValue5 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u25A1__u201D_();
      java.lang.String recoveredValue6 = "2.5.29.17";
      com.spire.presentation.packages.sprplda recoveredValue7 = ((com.spire.presentation.packages.sprvvda)(recoveredValue5)).spr_u2243__u253B_((java.lang.String)(recoveredValue6));
      com.spire.presentation.packages.sprplda recoveredValue8 = recoveredValue7;
      if (recoveredValue7 == null) {
         java.lang.String recoveredValue9 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u2021__u215F_();
         boolean recoveredValue10 = this.spr_u2446__u215D_((java.lang.String)(recoveredValue9));
         return recoveredValue10;
      } else {
         com.spire.presentation.packages.sprglda recoveredValue12 = new com.spire.presentation.packages.sprglda((com.spire.presentation.packages.sprplda)(recoveredValue8));
         com.spire.presentation.packages.sprglda recoveredValue13 = recoveredValue12;
         java.lang.String[] recoveredValue14 = ((com.spire.presentation.packages.sprglda)(recoveredValue12)).spr_u2159__u215C_();
         java.lang.String[] recoveredValue15 = recoveredValue14;
         int recoveredValue16 = recoveredValue14.length;
         int recoveredValue17 = recoveredValue16;
         int recoveredValue18 = 0;
         int recoveredValue19 = (int)(recoveredValue18);
         int recoveredValue20 = (int)(0);
         looprecoveredValue21: while (true) {
            if (recoveredValue20 >= recoveredValue17) {
               java.lang.String[] recoveredValue22 = ((com.spire.presentation.packages.sprglda)(recoveredValue13)).spr_u252E__u215D_();
               java.lang.String[] recoveredValue23 = recoveredValue22;
               int recoveredValue24 = recoveredValue22.length;
               int recoveredValue25 = recoveredValue24;
               int recoveredValue26 = 0;
               int recoveredValue27 = (int)(recoveredValue26);
               int recoveredValue28 = (int)(0);
               looprecoveredValue29: while (true) {
                  if (recoveredValue28 >= recoveredValue25) {
                     java.lang.String recoveredValue30 = ((com.spire.presentation.packages.spraxda)(arg0)).spr_u2021__u215F_();
                     boolean recoveredValue31 = this.spr_u2446__u215D_((java.lang.String)(recoveredValue30));
                     return recoveredValue31;
                  } else {
                     java.lang.String recoveredValue32 = recoveredValue23[recoveredValue27];
                     java.lang.String recoveredValue33 = recoveredValue32;
                     boolean recoveredValue34 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue32), (java.lang.String)(recoveredValue4));
                     if (!((recoveredValue34 ? 1 : 0) == 0)) {
                        return ((1 & 1) != 0);
                     }
                     int recoveredValue35 = recoveredValue27 + (1);
                     int recoveredValue36 = (int)(recoveredValue35);
                     int recoveredValue37 = (int)(recoveredValue35);
                     recoveredValue27 = recoveredValue36;
                     recoveredValue28 = recoveredValue37;
                     continue looprecoveredValue29;
                  }
               }
            } else {
               java.lang.String recoveredValue38 = recoveredValue15[recoveredValue19];
               java.lang.String recoveredValue39 = recoveredValue38;
               boolean recoveredValue40 = com.spire.presentation.packages.sprspda.spr_u25A2__u215C_((java.lang.String)(recoveredValue4), (java.lang.String)(recoveredValue39));
               if (!((recoveredValue40 ? 1 : 0) == 0)) {
                  return ((1 & 1) != 0);
               }
               int recoveredValue41 = recoveredValue19 + (1);
               int recoveredValue42 = (int)(recoveredValue41);
               int recoveredValue43 = (int)(recoveredValue41);
               recoveredValue19 = recoveredValue42;
               recoveredValue20 = recoveredValue43;
               continue looprecoveredValue21;
            }
         }
      }
   }

   private boolean spr_u2446__u215D_(java.lang.String arg0) {
      com.spire.presentation.packages.sprmqda recoveredValue0 = ((com.spire.presentation.packages.sprspda)(this)).spr_u2531__u00AC_();
      com.spire.presentation.packages.sprvida recoveredValue1 = (com.spire.presentation.packages.sprvida)((java.lang.Object)(recoveredValue0));
      com.spire.presentation.packages.sprvida recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprraia.spr_u201D_;
      java.lang.String recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprruha recoveredValue8 = new com.spire.presentation.packages.sprruha((java.lang.String)((com.spire.presentation.packages.sprcoa.spr_u2156__u201C_((java.lang.String)((">2!\u000fWA!\u000fWT&\"Q!WU"))))));
      com.spire.presentation.packages.sprawha recoveredValue9 = ((com.spire.presentation.packages.sprruha)(recoveredValue8)).spr_uFE3C__u06E9__uFEFF__u2014_((java.lang.String)(arg0));
      com.spire.presentation.packages.sprawha recoveredValue10 = recoveredValue9;
      int recoveredValue11 = ((com.spire.presentation.packages.sprawha)(recoveredValue9)).spr_u2593__u00AC_();
      if (recoveredValue11 != 1) {
         com.spire.presentation.packages.sprlida recoveredValue12 = ((com.spire.presentation.packages.sprvida)(recoveredValue2)).spr_u2545__u215D_();
         java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprlida)(recoveredValue12)).spr_u2587__u215B_();
         boolean recoveredValue14 = com.spire.presentation.packages.sprspda.spr_u25A2__u215C_((java.lang.String)(recoveredValue13), (java.lang.String)(recoveredValue4));
         return recoveredValue14;
      } else {
         com.spire.presentation.packages.sprxwha recoveredValue15 = ((com.spire.presentation.packages.sprawha)(recoveredValue10)).spr_u2534_((int)(0));
         boolean recoveredValue16 = ((com.spire.presentation.packages.sprxwha)(recoveredValue15)).spr_u2587__u2019__uFEFF__u2014_();
         if ((recoveredValue16 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprlida recoveredValue17 = ((com.spire.presentation.packages.sprvida)(recoveredValue2)).spr_u2545__u215D_();
            java.lang.String recoveredValue18 = ((com.spire.presentation.packages.sprlida)(recoveredValue17)).spr_u2587__u215B_();
            boolean recoveredValue19 = com.spire.presentation.packages.sprspda.spr_u25A2__u215C_((java.lang.String)(recoveredValue18), (java.lang.String)(recoveredValue4));
            return recoveredValue19;
         } else {
            com.spire.presentation.packages.sprxwha recoveredValue20 = ((com.spire.presentation.packages.sprawha)(recoveredValue10)).spr_u2534_((int)(0));
            com.spire.presentation.packages.spriuha recoveredValue21 = ((com.spire.presentation.packages.sprxwha)(recoveredValue20)).spr_u2120__uFE34__uFEFF__u2014_();
            com.spire.presentation.packages.sprisha recoveredValue22 = ((com.spire.presentation.packages.spriuha)(recoveredValue21)).spr_u232C__u00A9_((int)(1));
            java.lang.String recoveredValue23 = ((com.spire.presentation.packages.sprisha)(recoveredValue22)).spr_u2540_();
            java.lang.String recoveredValue24 = ((java.lang.String)(recoveredValue23)).toString();
            java.lang.String recoveredValue25 = recoveredValue24;
            com.spire.presentation.packages.sprlida recoveredValue26 = ((com.spire.presentation.packages.sprvida)(recoveredValue2)).spr_u2545__u215D_();
            java.lang.String recoveredValue27 = ((com.spire.presentation.packages.sprlida)(recoveredValue26)).spr_u2587__u215B_();
            boolean recoveredValue28 = com.spire.presentation.packages.sprspda.spr_u25A2__u215C_((java.lang.String)(recoveredValue27), (java.lang.String)(recoveredValue25));
            return recoveredValue28;
         }
      }
   }
}
