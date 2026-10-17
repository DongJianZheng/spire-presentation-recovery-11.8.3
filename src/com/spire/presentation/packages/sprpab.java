package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprpab implements sprh {
   private SecureRandom spr_u2020_;
   private sprheb spr_u2026_;
   private boolean spr_u203C_;
   private sprobb spr_u201D_;
   private spryeb spr_u2031_;

      public com.spire.presentation.packages.sprama spr_u2530__u203B_(com.spire.presentation.packages.sprama arg0, com.spire.presentation.packages.sprd arg1, com.spire.presentation.packages.sprama arg2) {
      com.spire.presentation.packages.sprheb recoveredValue0 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprheb)(recoveredValue0)).spr_u2013_;
      com.spire.presentation.packages.sprama recoveredValue2 = ((com.spire.presentation.packages.sprd)(arg1)).spr_u222C_((com.spire.presentation.packages.sprama)(arg2), (int)(recoveredValue1));
      com.spire.presentation.packages.sprama recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprheb recoveredValue4 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      int recoveredValue5 = ((com.spire.presentation.packages.sprheb)(recoveredValue4)).spr_u2013_;
      ((com.spire.presentation.packages.sprama)(recoveredValue3)).spr_u252C__u2021_((com.spire.presentation.packages.sprama)(arg0), (int)(recoveredValue5));
      com.spire.presentation.packages.sprheb recoveredValue6 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      int recoveredValue7 = ((com.spire.presentation.packages.sprheb)(recoveredValue6)).spr_u2013_;
      ((com.spire.presentation.packages.sprama)(recoveredValue3)).spr_u2476__u2020_((int)(recoveredValue7));
      return (com.spire.presentation.packages.sprama)(recoveredValue3);
   }


   @Override
   public byte[] spr_u250A_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprpjd {
      byte[] recoveredValue0 = new byte[arg2];
      byte[] recoveredValue1 = recoveredValue0;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(recoveredValue1), (int)(0), (int)(arg2));
      boolean recoveredValue2 = this.spr_u203C_;
      if ((recoveredValue2 ? 1 : 0) == 0) {
         com.spire.presentation.packages.spryeb recoveredValue3 = this.spr_u2031_;
         byte[] recoveredValue4 = this.spr_u2109__u2042_((byte[])(recoveredValue1), (com.spire.presentation.packages.spryeb)(recoveredValue3));
         return (byte[])(recoveredValue4);
      } else {
         com.spire.presentation.packages.sprobb recoveredValue5 = this.spr_u201D_;
         byte[] recoveredValue6 = this.spr_u25A0__u2046_((byte[])(recoveredValue1), (com.spire.presentation.packages.sprobb)(recoveredValue5));
         return (byte[])(recoveredValue6);
      }
   }

   @Override
   public int spr_u2502_/* $VF was: spr│ */() {
      return (this.spr_u2026_.spr_u201C_ * this.spr_u2339__u2046_/* $VF was: spr⌹⁆ */(this.spr_u2026_.spr_u2013_) + 7) / 8;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (this.spr_u203C_ = (boolean)i) {
         sprpab sprpab;
         if (sprt instanceof spraed) {
            spraed spraedx;
            spraed spraedx__local39_20 = spraedx = (spraed)sprt;
            this.spr_u2020_ = spraedx__local39_20.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            this.spr_u201D_ = (sprobb)spraedx__local39_20.spr_u25D1_/* $VF was: spr◑ */();
            sprpab = this;
         } else {
            this.spr_u2020_ = new SecureRandom();
            this.spr_u201D_ = (sprobb)sprt;
            sprpab = this;
         }

         sprpab.spr_u2026_ = this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */();
      } else {
         this.spr_u2031_ = (spryeb)sprt;
         this.spr_u2026_ = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */();
      }
   }

      public com.spire.presentation.packages.sprama spr_u258F__u2046_(com.spire.presentation.packages.sprama arg0, com.spire.presentation.packages.sprk arg1, com.spire.presentation.packages.sprama arg2) {
      com.spire.presentation.packages.sprheb recoveredValue0 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprheb)(recoveredValue0)).spr_u201D_;
      if ((recoveredValue1 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprheb recoveredValue2 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
         int recoveredValue3 = ((com.spire.presentation.packages.sprheb)(recoveredValue2)).spr_u2013_;
         com.spire.presentation.packages.sprama recoveredValue4 = ((com.spire.presentation.packages.sprk)(arg1)).spr_u222C_((com.spire.presentation.packages.sprama)(arg0), (int)(recoveredValue3));
         com.spire.presentation.packages.sprama recoveredValue5 = recoveredValue4;
         com.spire.presentation.packages.sprheb recoveredValue6 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprheb)(recoveredValue6)).spr_u2013_;
         ((com.spire.presentation.packages.sprama)(recoveredValue4)).spr_u2555__u2021_((int)(recoveredValue7));
         ((com.spire.presentation.packages.sprama)(recoveredValue5)).spr_u2554__u2020_();
         com.spire.presentation.packages.sprheb recoveredValue8 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
         boolean recoveredValue9 = ((com.spire.presentation.packages.sprheb)(recoveredValue8)).spr_u201D_;
         if ((recoveredValue9 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprwua recoveredValue11 = new com.spire.presentation.packages.sprwua((com.spire.presentation.packages.sprama)(recoveredValue5));
            com.spire.presentation.packages.sprama recoveredValue12 = ((com.spire.presentation.packages.sprwua)(recoveredValue11)).spr_u222C_((com.spire.presentation.packages.sprama)(arg2), (int)(3));
            com.spire.presentation.packages.sprama recoveredValue13 = recoveredValue12;
            ((com.spire.presentation.packages.sprama)(recoveredValue13)).spr_u2555__u2021_((int)(3));
            return (com.spire.presentation.packages.sprama)(recoveredValue13);
         } else {
            com.spire.presentation.packages.sprama recoveredValue14 = recoveredValue5;
            ((com.spire.presentation.packages.sprama)(recoveredValue14)).spr_u2555__u2021_((int)(3));
            return (com.spire.presentation.packages.sprama)(recoveredValue14);
         }
      } else {
         com.spire.presentation.packages.sprheb recoveredValue15 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
         int recoveredValue16 = ((com.spire.presentation.packages.sprheb)(recoveredValue15)).spr_u2013_;
         com.spire.presentation.packages.sprama recoveredValue17 = ((com.spire.presentation.packages.sprk)(arg1)).spr_u222C_((com.spire.presentation.packages.sprama)(arg0), (int)(recoveredValue16));
         com.spire.presentation.packages.sprama recoveredValue18 = recoveredValue17;
         ((com.spire.presentation.packages.sprama)(recoveredValue18)).spr_u222F__u2020_((int)(3));
         ((com.spire.presentation.packages.sprama)(recoveredValue18)).spr_u2528__u2020_((com.spire.presentation.packages.sprama)(arg0));
         com.spire.presentation.packages.sprheb recoveredValue19 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
         int recoveredValue20 = ((com.spire.presentation.packages.sprheb)(recoveredValue19)).spr_u2013_;
         ((com.spire.presentation.packages.sprama)(recoveredValue18)).spr_u2555__u2021_((int)(recoveredValue20));
         ((com.spire.presentation.packages.sprama)(recoveredValue18)).spr_u2554__u2020_();
         com.spire.presentation.packages.sprheb recoveredValue21 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
         boolean recoveredValue22 = ((com.spire.presentation.packages.sprheb)(recoveredValue21)).spr_u201D_;
         if ((recoveredValue22 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprwua recoveredValue24 = new com.spire.presentation.packages.sprwua((com.spire.presentation.packages.sprama)(recoveredValue18));
            com.spire.presentation.packages.sprama recoveredValue25 = ((com.spire.presentation.packages.sprwua)(recoveredValue24)).spr_u222C_((com.spire.presentation.packages.sprama)(arg2), (int)(3));
            com.spire.presentation.packages.sprama recoveredValue26 = recoveredValue25;
            ((com.spire.presentation.packages.sprama)(recoveredValue26)).spr_u2555__u2021_((int)(3));
            return (com.spire.presentation.packages.sprama)(recoveredValue26);
         } else {
            com.spire.presentation.packages.sprama recoveredValue27 = recoveredValue18;
            ((com.spire.presentation.packages.sprama)(recoveredValue27)).spr_u2555__u2021_((int)(3));
            return (com.spire.presentation.packages.sprama)(recoveredValue27);
         }
      }
   }


   @Override
   public int spr_u2507_/* $VF was: spr┇ */() {
      return this.spr_u2026_.spr_u2018_;
   }

   private int spr_u2339__u2046_(int arg0) {
      if (!(arg0 != 2048)) {
         return (int)(11);
      }
      java.lang.IllegalStateException recoveredValue3 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprseo.spr_u2156__u201C_((java.lang.String)((">:5gr;=!r3'9>,r<?%>0?0<!71"))))));
      throw recoveredValue3;
   }

   private byte[] spr_u2109__u2042_(byte[] arg0, com.spire.presentation.packages.spryeb arg1) throws com.spire.presentation.packages.sprpjd {
      com.spire.presentation.packages.sprk recoveredValue0 = ((com.spire.presentation.packages.spryeb)(arg1)).spr_u203C_;
      com.spire.presentation.packages.sprk recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprama recoveredValue2 = ((com.spire.presentation.packages.spryeb)(arg1)).spr_u201D_;
      com.spire.presentation.packages.sprama recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprama recoveredValue4 = ((com.spire.presentation.packages.spryeb)(arg1)).spr_u2031_;
      com.spire.presentation.packages.sprama recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprheb recoveredValue6 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      int recoveredValue7 = ((com.spire.presentation.packages.sprheb)(recoveredValue6)).spr_u201C_;
      int recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprheb recoveredValue9 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      int recoveredValue10 = ((com.spire.presentation.packages.sprheb)(recoveredValue9)).spr_u2013_;
      int recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprheb recoveredValue12 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      int recoveredValue13 = ((com.spire.presentation.packages.sprheb)(recoveredValue12)).spr_u2023_;
      int recoveredValue14 = recoveredValue13;
      com.spire.presentation.packages.sprheb recoveredValue15 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      int recoveredValue16 = ((com.spire.presentation.packages.sprheb)(recoveredValue15)).spr_u2018_;
      int recoveredValue17 = recoveredValue16;
      com.spire.presentation.packages.sprheb recoveredValue18 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      int recoveredValue19 = ((com.spire.presentation.packages.sprheb)(recoveredValue18)).spr_u2122_;
      int recoveredValue20 = recoveredValue19;
      com.spire.presentation.packages.sprheb recoveredValue21 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      int recoveredValue22 = ((com.spire.presentation.packages.sprheb)(recoveredValue21)).spr_u2046_;
      int recoveredValue23 = recoveredValue22;
      com.spire.presentation.packages.sprheb recoveredValue24 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      int recoveredValue25 = ((com.spire.presentation.packages.sprheb)(recoveredValue24)).spr_uFE34_;
      int recoveredValue26 = recoveredValue25;
      com.spire.presentation.packages.sprheb recoveredValue27 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      boolean recoveredValue28 = ((com.spire.presentation.packages.sprheb)(recoveredValue27)).spr_uFE3C_;
      boolean recoveredValue29 = recoveredValue28;
      com.spire.presentation.packages.sprheb recoveredValue30 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      byte[] recoveredValue31 = ((com.spire.presentation.packages.sprheb)(recoveredValue30)).spr_uFE3B_;
      byte[] recoveredValue32 = recoveredValue31;
      if (!(recoveredValue17 <= 255)) {
         com.spire.presentation.packages.sprjkd recoveredValue36 = new com.spire.presentation.packages.sprjkd((java.lang.String)((com.spire.presentation.packages.sprwor.spr_u2156__u201C_((java.lang.String)((";Z.v%\\\u001a^8y/O3HvM7W#^%\u001b4R1\\3IvO>Z8\u001bd\u000ec\u001b7I3\u001b8T\"\u001b%N&K9I\"^2"))))));
         throw recoveredValue36;
      }
      int recoveredValue37 = (recoveredValue14 / 8);
      int recoveredValue38 = recoveredValue37;
      com.spire.presentation.packages.sprama recoveredValue39 = com.spire.presentation.packages.sprama.spr_u257C__u2021_((byte[])(arg0), (int)(recoveredValue8), (int)(recoveredValue11));
      com.spire.presentation.packages.sprama recoveredValue40 = recoveredValue39;
      com.spire.presentation.packages.sprama recoveredValue41 = ((com.spire.presentation.packages.sprpab)(this)).spr_u258F__u2046_((com.spire.presentation.packages.sprama)(recoveredValue40), (com.spire.presentation.packages.sprk)(recoveredValue1), (com.spire.presentation.packages.sprama)(recoveredValue3));
      com.spire.presentation.packages.sprama recoveredValue42 = recoveredValue41;
      int recoveredValue43 = ((com.spire.presentation.packages.sprama)(recoveredValue41)).spr_u252D__u2021_((int)(-1));
      if (!(recoveredValue43 >= recoveredValue20)) {
         com.spire.presentation.packages.sprpjd recoveredValue47 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprseo.spr_u2156__u201C_((java.lang.String)(("\u00197&!u&=3;r1?er6=043;6;0<!!u7$'4>u\u007fd"))))));
         throw recoveredValue47;
      }
      int recoveredValue48 = ((com.spire.presentation.packages.sprama)(recoveredValue42)).spr_u252D__u2021_((int)(0));
      if (!(recoveredValue48 >= recoveredValue20)) {
         com.spire.presentation.packages.sprpjd recoveredValue52 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprwor.spr_u2156__u201C_((java.lang.String)(("w3H%\u001b\"S7Uv_;\u000bvX9^0]?X?^8O%\u001b3J#Z:\u001bf"))))));
         throw recoveredValue52;
      }
      int recoveredValue53 = ((com.spire.presentation.packages.sprama)(recoveredValue42)).spr_u252D__u2021_((int)(1));
      if (!(recoveredValue53 >= recoveredValue20)) {
         com.spire.presentation.packages.sprpjd recoveredValue57 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprseo.spr_u2156__u201C_((java.lang.String)(("\u001e0!&r!:4<u68bu1:734<1<7;&&r0# 39rd"))))));
         throw recoveredValue57;
      }
      java.lang.Object recoveredValue58 = ((com.spire.presentation.packages.sprama)(recoveredValue40)).clone();
      com.spire.presentation.packages.sprama recoveredValue59 = (com.spire.presentation.packages.sprama)((java.lang.Object)(recoveredValue58));
      com.spire.presentation.packages.sprama recoveredValue60 = recoveredValue59;
      ((com.spire.presentation.packages.sprama)(recoveredValue60)).spr_u251A__u2020_((com.spire.presentation.packages.sprama)(recoveredValue42));
      ((com.spire.presentation.packages.sprama)(recoveredValue60)).spr_u2557__u2020_((int)(recoveredValue11));
      java.lang.Object recoveredValue61 = ((com.spire.presentation.packages.sprama)(recoveredValue60)).clone();
      com.spire.presentation.packages.sprama recoveredValue62 = (com.spire.presentation.packages.sprama)((java.lang.Object)(recoveredValue61));
      com.spire.presentation.packages.sprama recoveredValue63 = recoveredValue62;
      ((com.spire.presentation.packages.sprama)(recoveredValue63)).spr_u2557__u2020_((int)(4));
      byte[] recoveredValue64 = ((com.spire.presentation.packages.sprama)(recoveredValue63)).spr_u2533__u2020_((int)(4));
      byte[] recoveredValue65 = recoveredValue64;
      com.spire.presentation.packages.sprama recoveredValue66 = this.spr_u251C__u2046_((byte[])(recoveredValue65), (int)(recoveredValue8), (int)(recoveredValue26), (boolean)(recoveredValue29));
      com.spire.presentation.packages.sprama recoveredValue67 = recoveredValue66;
      ((com.spire.presentation.packages.sprama)(recoveredValue42)).spr_u251A__u2020_((com.spire.presentation.packages.sprama)(recoveredValue67));
      ((com.spire.presentation.packages.sprama)(recoveredValue42)).spr_u2554__u2020_();
      byte[] recoveredValue68 = ((com.spire.presentation.packages.sprama)(recoveredValue42)).spr_u2547__u2021_();
      byte[] recoveredValue69 = recoveredValue68;
      byte[] recoveredValue70 = new byte[recoveredValue38];
      byte[] recoveredValue71 = recoveredValue70;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue69), (int)(0), (java.lang.Object)(recoveredValue71), (int)(0), (int)(recoveredValue38));
      byte recoveredValue72 = recoveredValue69[recoveredValue38];
      int recoveredValue73 = (recoveredValue72 & 255);
      int recoveredValue74 = recoveredValue73;
      if (!(recoveredValue73 <= recoveredValue17)) {
         com.spire.presentation.packages.sprpjd recoveredValue86 = new com.spire.presentation.packages.sprpjd((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwor.spr_u2156__u201C_((java.lang.String)(("v3H%Z1^vO9TvW9U1\u0001v"))))))))).append((int)(recoveredValue74))))).append((java.lang.String)((">")))))).append((int)(recoveredValue17))))).toString())));
         throw recoveredValue86;
      }
      byte[] recoveredValue87 = new byte[recoveredValue74];
      byte[] recoveredValue88 = recoveredValue87;
      int recoveredValue89 = (recoveredValue38 + 1);
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue69), (int)(recoveredValue89), (java.lang.Object)(recoveredValue88), (int)(0), (int)(recoveredValue74));
      int recoveredValue90 = recoveredValue69.length;
      int recoveredValue91 = (recoveredValue38 + 1);
      int recoveredValue92 = (recoveredValue91 + recoveredValue74);
      int recoveredValue93 = (recoveredValue90 - recoveredValue92);
      byte[] recoveredValue94 = new byte[recoveredValue93];
      byte[] recoveredValue95 = recoveredValue94;
      int recoveredValue96 = (recoveredValue38 + 1);
      int recoveredValue97 = (recoveredValue96 + recoveredValue74);
      int recoveredValue98 = recoveredValue95.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue69), (int)(recoveredValue97), (java.lang.Object)(recoveredValue95), (int)(0), (int)(recoveredValue98));
      int recoveredValue99 = recoveredValue95.length;
      byte[] recoveredValue100 = new byte[recoveredValue99];
      boolean recoveredValue101 = com.spire.presentation.packages.sprzra.spr_u2520__u201D_((byte[])(recoveredValue95), (byte[])(recoveredValue100));
      if (!((recoveredValue101 ? 1 : 0) != 0)) {
         com.spire.presentation.packages.sprpjd recoveredValue105 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprseo.spr_u2156__u201C_((java.lang.String)(("\u0001:0r87&!450r<!u<:&u4:>9=\"71r7+u(0 :7&"))))));
         throw recoveredValue105;
      }
      byte[] recoveredValue106 = ((com.spire.presentation.packages.sprama)(recoveredValue5)).spr_u2533__u2020_((int)(recoveredValue11));
      byte[] recoveredValue107 = recoveredValue106;
      int recoveredValue108 = (recoveredValue23 / 8);
      byte[] recoveredValue109 = this.spr_u2023__u201D_((byte[])(recoveredValue107), (int)(recoveredValue108));
      byte[] recoveredValue110 = recoveredValue109;
      byte[] recoveredValue111 = this.spr_u253A__u203B_((byte[])(recoveredValue32), (byte[])(recoveredValue88), (int)(recoveredValue74), (byte[])(recoveredValue71), (byte[])(recoveredValue110));
      com.spire.presentation.packages.sprk recoveredValue112 = this.spr_u257B__u2046_((byte[])(recoveredValue111), (byte[])(recoveredValue88));
      com.spire.presentation.packages.sprama recoveredValue113 = ((com.spire.presentation.packages.sprk)(recoveredValue112)).spr_u21A0_((com.spire.presentation.packages.sprama)(recoveredValue5));
      com.spire.presentation.packages.sprama recoveredValue114 = recoveredValue113;
      ((com.spire.presentation.packages.sprama)(recoveredValue114)).spr_u2557__u2020_((int)(recoveredValue11));
      boolean recoveredValue115 = ((com.spire.presentation.packages.sprama)(recoveredValue114)).equals((java.lang.Object)(recoveredValue60));
      if (!((recoveredValue115 ? 1 : 0) != 0)) {
         com.spire.presentation.packages.sprpjd recoveredValue119 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprwor.spr_u2156__u201C_((java.lang.String)(("r8M7W?_vV3H%Z1^v^8X9_?U1"))))));
         throw recoveredValue119;
      }
      return (byte[])(recoveredValue88);
   }

   private byte[] spr_u2023__u201D_(byte[] arg0, int arg1) {
      byte[] recoveredValue0 = new byte[arg1];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = arg0.length;
      if (arg1 >= recoveredValue2) {
         int recoveredValue3 = arg0.length;
         java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue1), (int)(0), (int)(recoveredValue3));
         return (byte[])(recoveredValue1);
      } else {
         java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue1), (int)(0), (int)(arg1));
         return (byte[])(recoveredValue1);
      }
   }

   private byte[] spr_u253A__u203B_(byte[] arg0, byte[] arg1, int arg2, byte[] arg3, byte[] arg4) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = (recoveredValue0 + arg2);
      int recoveredValue2 = arg3.length;
      int recoveredValue3 = (recoveredValue1 + recoveredValue2);
      int recoveredValue4 = arg4.length;
      int recoveredValue5 = (recoveredValue3 + recoveredValue4);
      byte[] recoveredValue6 = new byte[recoveredValue5];
      byte[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = arg0.length;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue7), (int)(0), (int)(recoveredValue8));
      int recoveredValue9 = arg0.length;
      int recoveredValue10 = arg1.length;
      java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue7), (int)(recoveredValue9), (int)(recoveredValue10));
      int recoveredValue11 = arg0.length;
      int recoveredValue12 = arg1.length;
      int recoveredValue13 = (recoveredValue11 + recoveredValue12);
      int recoveredValue14 = arg3.length;
      java.lang.System.arraycopy((java.lang.Object)(arg3), (int)(0), (java.lang.Object)(recoveredValue7), (int)(recoveredValue13), (int)(recoveredValue14));
      int recoveredValue15 = arg0.length;
      int recoveredValue16 = arg1.length;
      int recoveredValue17 = (recoveredValue15 + recoveredValue16);
      int recoveredValue18 = arg3.length;
      int recoveredValue19 = (recoveredValue17 + recoveredValue18);
      int recoveredValue20 = arg4.length;
      java.lang.System.arraycopy((java.lang.Object)(arg4), (int)(0), (java.lang.Object)(recoveredValue7), (int)(recoveredValue19), (int)(recoveredValue20));
      return (byte[])(recoveredValue7);
   }

   private com.spire.presentation.packages.sprk spr_u257B__u2046_(byte[] arg0, byte[] arg1) {
      com.spire.presentation.packages.sprogb recoveredValue2 = new com.spire.presentation.packages.sprogb((byte[])(arg0), (com.spire.presentation.packages.sprheb)((((com.spire.presentation.packages.sprpab)(this)).spr_u2026_)));
      com.spire.presentation.packages.sprogb recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprheb recoveredValue4 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      int recoveredValue5 = ((com.spire.presentation.packages.sprheb)(recoveredValue4)).spr_u2026_;
      if (recoveredValue5 != 1) {
         com.spire.presentation.packages.sprheb recoveredValue6 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprheb)(recoveredValue6)).spr_u2022_;
         int recoveredValue8 = recoveredValue7;
         com.spire.presentation.packages.sprheb recoveredValue9 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
         boolean recoveredValue10 = ((com.spire.presentation.packages.sprheb)(recoveredValue9)).spr_u2030_;
         boolean recoveredValue11 = recoveredValue10;
         int[] recoveredValue12 = this.spr_u2122__u2042_((com.spire.presentation.packages.sprogb)(recoveredValue3), (int)(recoveredValue8));
         int[] recoveredValue13 = recoveredValue12;
         if ((recoveredValue11 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprwua recoveredValue15 = new com.spire.presentation.packages.sprwua((int[])(recoveredValue13));
            return (com.spire.presentation.packages.sprk)(recoveredValue15);
         } else {
            com.spire.presentation.packages.sproqa recoveredValue17 = new com.spire.presentation.packages.sproqa((int[])(recoveredValue13));
            return (com.spire.presentation.packages.sprk)(recoveredValue17);
         }
      } else {
         com.spire.presentation.packages.sproqa recoveredValue22 = new com.spire.presentation.packages.sproqa((int[])((this.spr_u2122__u2042_((com.spire.presentation.packages.sprogb)(recoveredValue3), (int)((((com.spire.presentation.packages.sprheb)((((com.spire.presentation.packages.sprpab)(this)).spr_u2026_))).spr_u203C_))))));
         com.spire.presentation.packages.sproqa recoveredValue23 = recoveredValue22;
         com.spire.presentation.packages.sproqa recoveredValue28 = new com.spire.presentation.packages.sproqa((int[])((this.spr_u2122__u2042_((com.spire.presentation.packages.sprogb)(recoveredValue3), (int)((((com.spire.presentation.packages.sprheb)((((com.spire.presentation.packages.sprpab)(this)).spr_u2026_))).spr_u224B_))))));
         com.spire.presentation.packages.sproqa recoveredValue29 = recoveredValue28;
         com.spire.presentation.packages.sproqa recoveredValue34 = new com.spire.presentation.packages.sproqa((int[])((this.spr_u2122__u2042_((com.spire.presentation.packages.sprogb)(recoveredValue3), (int)((((com.spire.presentation.packages.sprheb)((((com.spire.presentation.packages.sprpab)(this)).spr_u2026_))).spr_u00AE_))))));
         com.spire.presentation.packages.sproqa recoveredValue35 = recoveredValue34;
         com.spire.presentation.packages.sprpqa recoveredValue37 = new com.spire.presentation.packages.sprpqa((com.spire.presentation.packages.sproqa)(recoveredValue23), (com.spire.presentation.packages.sproqa)(recoveredValue29), (com.spire.presentation.packages.sproqa)(recoveredValue35));
         return (com.spire.presentation.packages.sprk)(recoveredValue37);
      }
   }

   private int[] spr_u2122__u2042_(com.spire.presentation.packages.sprogb arg0, int arg1) {
      com.spire.presentation.packages.sprheb recoveredValue0 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprheb)(recoveredValue0)).spr_u201C_;
      int[] recoveredValue2 = new int[recoveredValue1];
      int[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = -1;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(-1);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 > 1) {
            return (int[])(recoveredValue3);
         } else {
            int recoveredValue8 = 0;
            int recoveredValue9 = (int)(recoveredValue8);
            looprecoveredValue10: while (true) {
               if (recoveredValue9 >= arg1) {
                  int recoveredValue11 = recoveredValue5 + (2);
                  int recoveredValue12 = (int)(recoveredValue11);
                  int recoveredValue13 = (int)(recoveredValue11);
                  recoveredValue5 = recoveredValue12;
                  recoveredValue6 = recoveredValue13;
                  continue looprecoveredValue7;
               } else {
                  int recoveredValue14 = ((com.spire.presentation.packages.sprogb)(arg0)).spr_u2155__u2042_();
                  int recoveredValue15 = recoveredValue14;
                  int recoveredValue16 = recoveredValue3[recoveredValue14];
                  if (recoveredValue16 != 0) {
                     int recoveredValue17 = (int)(recoveredValue9);
                     recoveredValue9 = recoveredValue17;
                     continue looprecoveredValue10;
                  } else {
                     int recoveredValue18 = recoveredValue9 + (1);
                     recoveredValue3[recoveredValue15] = recoveredValue5;
                     int recoveredValue19 = (int)(recoveredValue18);
                     recoveredValue9 = recoveredValue19;
                     continue looprecoveredValue10;
                  }
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprama spr_u251C__u2046_(byte[] arg0, int arg1, int arg2, boolean arg3) {
      com.spire.presentation.packages.sprheb recoveredValue0 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      com.spire.presentation.packages.sprlc recoveredValue1 = ((com.spire.presentation.packages.sprheb)(recoveredValue0)).spr_uFEFF__u2014_;
      com.spire.presentation.packages.sprlc recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprlc)(recoveredValue1)).spr_u2522__uFEFF__u2014_();
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (arg2 * recoveredValue4);
      byte[] recoveredValue6 = new byte[recoveredValue5];
      byte[] recoveredValue7 = recoveredValue6;
      if ((arg3 ? 1 : 0) == 0) {
         byte[] recoveredValue8 = arg0;
         int recoveredValue9 = 0;
         int recoveredValue10 = (int)(recoveredValue9);
         int recoveredValue11 = (int)(0);
         looprecoveredValue12: while (true) {
            if (recoveredValue11 >= arg2) {
               com.spire.presentation.packages.sprama recoveredValue14 = new com.spire.presentation.packages.sprama((int)(arg1));
               com.spire.presentation.packages.sprama recoveredValue15 = recoveredValue14;
               byte[] recoveredValue16 = (byte[])(recoveredValue7);
               int recoveredValue17 = (int)(recoveredValue10);
               looprecoveredValue18: while (true) {
                  int recoveredValue19 = 0;
                  int recoveredValue20 = 0;
                  int recoveredValue21 = (int)(recoveredValue19);
                  int recoveredValue22 = (int)(recoveredValue20);
                  int recoveredValue23 = (int)(0);
                  looprecoveredValue24: while (true) {
                     int recoveredValue25 = recoveredValue16.length;
                     if (recoveredValue23 == recoveredValue25) {
                        if (recoveredValue21 < arg1) {
                           int recoveredValue26 = recoveredValue8.length;
                           ((com.spire.presentation.packages.sprlc)(recoveredValue2)).spr_u2449_((byte[])(recoveredValue8), (int)(0), (int)(recoveredValue26));
                           this.spr_u2446__u2046_((com.spire.presentation.packages.sprlc)(recoveredValue2), (int)(recoveredValue17));
                           byte[] recoveredValue27 = this.spr_u252A__u2046_((com.spire.presentation.packages.sprlc)(recoveredValue2));
                           int recoveredValue28 = recoveredValue17 + (1);
                           byte[] recoveredValue29 = recoveredValue27;
                           byte[] recoveredValue30 = recoveredValue27;
                           byte[] recoveredValue31 = (byte[])(recoveredValue30);
                           int recoveredValue32 = (int)(recoveredValue28);
                           recoveredValue16 = recoveredValue31;
                           recoveredValue17 = recoveredValue32;
                           continue looprecoveredValue18;
                        } else {
                           return (com.spire.presentation.packages.sprama)(recoveredValue15);
                        }
                     } else {
                        byte recoveredValue33 = recoveredValue16[recoveredValue22];
                        int recoveredValue34 = (recoveredValue33 & 255);
                        int recoveredValue35 = recoveredValue34;
                        if (recoveredValue34 < 243) {
                           int recoveredValue36 = 0;
                           int recoveredValue37 = (int)(recoveredValue21);
                           int recoveredValue38 = (int)(recoveredValue35);
                           int recoveredValue39 = (int)(recoveredValue36);
                           int recoveredValue40 = (int)(0);
                           looprecoveredValue41: while (true) {
                              if (recoveredValue40 >= 4) {
                                 int[] recoveredValue42 = ((com.spire.presentation.packages.sprama)(recoveredValue15)).spr_u2026_;
                                 int recoveredValue43 = (recoveredValue38 - 1);
                                 int recoveredValue44 = recoveredValue37 + (1);
                                 recoveredValue42[recoveredValue37] = recoveredValue43;
                                 if (recoveredValue44 != arg1) {
                                    int recoveredValue45 = recoveredValue22 + (1);
                                    int recoveredValue46 = (int)(recoveredValue44);
                                    int recoveredValue47 = (int)(recoveredValue45);
                                    int recoveredValue48 = (int)(recoveredValue45);
                                    recoveredValue21 = recoveredValue46;
                                    recoveredValue22 = recoveredValue47;
                                    recoveredValue23 = recoveredValue48;
                                    continue looprecoveredValue24;
                                 } else {
                                    return (com.spire.presentation.packages.sprama)(recoveredValue15);
                                 }
                              } else {
                                 int recoveredValue49 = (recoveredValue38 % 3);
                                 int recoveredValue50 = recoveredValue49;
                                 int[] recoveredValue51 = ((com.spire.presentation.packages.sprama)(recoveredValue15)).spr_u2026_;
                                 int recoveredValue52 = (recoveredValue50 - 1);
                                 int recoveredValue53 = recoveredValue37 + (1);
                                 recoveredValue51[recoveredValue37] = recoveredValue52;
                                 if (recoveredValue53 != arg1) {
                                    int recoveredValue54 = (recoveredValue38 - recoveredValue50);
                                    int recoveredValue55 = recoveredValue39 + (1);
                                    int recoveredValue56 = (recoveredValue54 / 3);
                                    int recoveredValue57 = recoveredValue56;
                                    int recoveredValue58 = (int)(recoveredValue53);
                                    int recoveredValue59 = (int)(recoveredValue57);
                                    int recoveredValue60 = (int)(recoveredValue55);
                                    int recoveredValue61 = (int)(recoveredValue55);
                                    recoveredValue37 = recoveredValue58;
                                    recoveredValue38 = recoveredValue59;
                                    recoveredValue39 = recoveredValue60;
                                    recoveredValue40 = recoveredValue61;
                                    continue looprecoveredValue41;
                                 } else {
                                    return (com.spire.presentation.packages.sprama)(recoveredValue15);
                                 }
                              }
                           }
                        } else {
                           int recoveredValue62 = recoveredValue22 + (1);
                           int recoveredValue63 = (int)(recoveredValue21);
                           int recoveredValue64 = (int)(recoveredValue62);
                           int recoveredValue65 = (int)(recoveredValue62);
                           recoveredValue21 = recoveredValue63;
                           recoveredValue22 = recoveredValue64;
                           recoveredValue23 = recoveredValue65;
                           continue looprecoveredValue24;
                        }
                     }
                  }
               }
            } else {
               int recoveredValue66 = recoveredValue8.length;
               ((com.spire.presentation.packages.sprlc)(recoveredValue2)).spr_u2449_((byte[])(recoveredValue8), (int)(0), (int)(recoveredValue66));
               this.spr_u2446__u2046_((com.spire.presentation.packages.sprlc)(recoveredValue2), (int)(recoveredValue10));
               byte[] recoveredValue67 = this.spr_u252A__u2046_((com.spire.presentation.packages.sprlc)(recoveredValue2));
               byte[] recoveredValue68 = recoveredValue67;
               int recoveredValue69 = recoveredValue10 + (1);
               int recoveredValue70 = (recoveredValue10 * recoveredValue4);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue67), (int)(0), (java.lang.Object)(recoveredValue7), (int)(recoveredValue70), (int)(recoveredValue4));
               int recoveredValue71 = (int)(recoveredValue69);
               int recoveredValue72 = (int)(recoveredValue69);
               recoveredValue10 = recoveredValue71;
               recoveredValue11 = recoveredValue72;
               continue looprecoveredValue12;
            }
         }
      } else {
         byte[] recoveredValue73 = this.spr_u2155__u2046_((com.spire.presentation.packages.sprlc)(recoveredValue2), (byte[])(arg0));
         byte[] recoveredValue74 = recoveredValue73;
         int recoveredValue75 = 0;
         int recoveredValue76 = (int)(recoveredValue75);
         int recoveredValue77 = (int)(0);
         looprecoveredValue78: while (true) {
            if (recoveredValue77 >= arg2) {
               com.spire.presentation.packages.sprama recoveredValue80 = new com.spire.presentation.packages.sprama((int)(arg1));
               com.spire.presentation.packages.sprama recoveredValue81 = recoveredValue80;
               byte[] recoveredValue82 = (byte[])(recoveredValue7);
               int recoveredValue83 = (int)(recoveredValue76);
               looprecoveredValue84: while (true) {
                  int recoveredValue85 = 0;
                  int recoveredValue86 = 0;
                  int recoveredValue87 = (int)(recoveredValue85);
                  int recoveredValue88 = (int)(recoveredValue86);
                  int recoveredValue89 = (int)(0);
                  looprecoveredValue90: while (true) {
                     int recoveredValue91 = recoveredValue82.length;
                     if (recoveredValue89 == recoveredValue91) {
                        if (recoveredValue87 < arg1) {
                           int recoveredValue92 = recoveredValue74.length;
                           ((com.spire.presentation.packages.sprlc)(recoveredValue2)).spr_u2449_((byte[])(recoveredValue74), (int)(0), (int)(recoveredValue92));
                           this.spr_u2446__u2046_((com.spire.presentation.packages.sprlc)(recoveredValue2), (int)(recoveredValue83));
                           byte[] recoveredValue93 = this.spr_u252A__u2046_((com.spire.presentation.packages.sprlc)(recoveredValue2));
                           int recoveredValue94 = recoveredValue83 + (1);
                           byte[] recoveredValue95 = recoveredValue93;
                           byte[] recoveredValue96 = recoveredValue93;
                           byte[] recoveredValue97 = (byte[])(recoveredValue96);
                           int recoveredValue98 = (int)(recoveredValue94);
                           recoveredValue82 = recoveredValue97;
                           recoveredValue83 = recoveredValue98;
                           continue looprecoveredValue84;
                        } else {
                           return (com.spire.presentation.packages.sprama)(recoveredValue81);
                        }
                     } else {
                        byte recoveredValue99 = recoveredValue82[recoveredValue88];
                        int recoveredValue100 = (recoveredValue99 & 255);
                        int recoveredValue101 = recoveredValue100;
                        if (recoveredValue100 < 243) {
                           int recoveredValue102 = 0;
                           int recoveredValue103 = (int)(recoveredValue87);
                           int recoveredValue104 = (int)(recoveredValue101);
                           int recoveredValue105 = (int)(recoveredValue102);
                           int recoveredValue106 = (int)(0);
                           looprecoveredValue107: while (true) {
                              if (recoveredValue106 >= 4) {
                                 int[] recoveredValue108 = ((com.spire.presentation.packages.sprama)(recoveredValue81)).spr_u2026_;
                                 int recoveredValue109 = (recoveredValue104 - 1);
                                 int recoveredValue110 = recoveredValue103 + (1);
                                 recoveredValue108[recoveredValue103] = recoveredValue109;
                                 if (recoveredValue110 != arg1) {
                                    int recoveredValue111 = recoveredValue88 + (1);
                                    int recoveredValue112 = (int)(recoveredValue110);
                                    int recoveredValue113 = (int)(recoveredValue111);
                                    int recoveredValue114 = (int)(recoveredValue111);
                                    recoveredValue87 = recoveredValue112;
                                    recoveredValue88 = recoveredValue113;
                                    recoveredValue89 = recoveredValue114;
                                    continue looprecoveredValue90;
                                 } else {
                                    return (com.spire.presentation.packages.sprama)(recoveredValue81);
                                 }
                              } else {
                                 int recoveredValue115 = (recoveredValue104 % 3);
                                 int recoveredValue116 = recoveredValue115;
                                 int[] recoveredValue117 = ((com.spire.presentation.packages.sprama)(recoveredValue81)).spr_u2026_;
                                 int recoveredValue118 = (recoveredValue116 - 1);
                                 int recoveredValue119 = recoveredValue103 + (1);
                                 recoveredValue117[recoveredValue103] = recoveredValue118;
                                 if (recoveredValue119 != arg1) {
                                    int recoveredValue120 = (recoveredValue104 - recoveredValue116);
                                    int recoveredValue121 = recoveredValue105 + (1);
                                    int recoveredValue122 = (recoveredValue120 / 3);
                                    int recoveredValue123 = recoveredValue122;
                                    int recoveredValue124 = (int)(recoveredValue119);
                                    int recoveredValue125 = (int)(recoveredValue123);
                                    int recoveredValue126 = (int)(recoveredValue121);
                                    int recoveredValue127 = (int)(recoveredValue121);
                                    recoveredValue103 = recoveredValue124;
                                    recoveredValue104 = recoveredValue125;
                                    recoveredValue105 = recoveredValue126;
                                    recoveredValue106 = recoveredValue127;
                                    continue looprecoveredValue107;
                                 } else {
                                    return (com.spire.presentation.packages.sprama)(recoveredValue81);
                                 }
                              }
                           }
                        } else {
                           int recoveredValue128 = recoveredValue88 + (1);
                           int recoveredValue129 = (int)(recoveredValue87);
                           int recoveredValue130 = (int)(recoveredValue128);
                           int recoveredValue131 = (int)(recoveredValue128);
                           recoveredValue87 = recoveredValue129;
                           recoveredValue88 = recoveredValue130;
                           recoveredValue89 = recoveredValue131;
                           continue looprecoveredValue90;
                        }
                     }
                  }
               }
            } else {
               int recoveredValue132 = recoveredValue74.length;
               ((com.spire.presentation.packages.sprlc)(recoveredValue2)).spr_u2449_((byte[])(recoveredValue74), (int)(0), (int)(recoveredValue132));
               this.spr_u2446__u2046_((com.spire.presentation.packages.sprlc)(recoveredValue2), (int)(recoveredValue76));
               byte[] recoveredValue133 = this.spr_u252A__u2046_((com.spire.presentation.packages.sprlc)(recoveredValue2));
               byte[] recoveredValue134 = recoveredValue133;
               int recoveredValue135 = recoveredValue76 + (1);
               int recoveredValue136 = (recoveredValue76 * recoveredValue4);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue133), (int)(0), (java.lang.Object)(recoveredValue7), (int)(recoveredValue136), (int)(recoveredValue4));
               int recoveredValue137 = (int)(recoveredValue135);
               int recoveredValue138 = (int)(recoveredValue135);
               recoveredValue76 = recoveredValue137;
               recoveredValue77 = recoveredValue138;
               continue looprecoveredValue78;
            }
         }
      }
   }

   private byte[] spr_u25A0__u2046_(byte[] arg0, com.spire.presentation.packages.sprobb arg1) {
      com.spire.presentation.packages.sprama recoveredValue0 = ((com.spire.presentation.packages.sprobb)(arg1)).spr_u2031_;
      com.spire.presentation.packages.sprama recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprheb recoveredValue2 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprheb)(recoveredValue2)).spr_u201C_;
      int recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprheb recoveredValue5 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprheb)(recoveredValue5)).spr_u2013_;
      int recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprheb recoveredValue8 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      int recoveredValue9 = ((com.spire.presentation.packages.sprheb)(recoveredValue8)).spr_u2018_;
      int recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprheb recoveredValue11 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      int recoveredValue12 = ((com.spire.presentation.packages.sprheb)(recoveredValue11)).spr_u2023_;
      int recoveredValue13 = recoveredValue12;
      com.spire.presentation.packages.sprheb recoveredValue14 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      int recoveredValue15 = ((com.spire.presentation.packages.sprheb)(recoveredValue14)).spr_u2019_;
      int recoveredValue16 = recoveredValue15;
      com.spire.presentation.packages.sprheb recoveredValue17 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      int recoveredValue18 = ((com.spire.presentation.packages.sprheb)(recoveredValue17)).spr_u2122_;
      int recoveredValue19 = recoveredValue18;
      com.spire.presentation.packages.sprheb recoveredValue20 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      int recoveredValue21 = ((com.spire.presentation.packages.sprheb)(recoveredValue20)).spr_u2046_;
      int recoveredValue22 = recoveredValue21;
      com.spire.presentation.packages.sprheb recoveredValue23 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      int recoveredValue24 = ((com.spire.presentation.packages.sprheb)(recoveredValue23)).spr_uFE34_;
      int recoveredValue25 = recoveredValue24;
      com.spire.presentation.packages.sprheb recoveredValue26 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      boolean recoveredValue27 = ((com.spire.presentation.packages.sprheb)(recoveredValue26)).spr_uFE3C_;
      boolean recoveredValue28 = recoveredValue27;
      com.spire.presentation.packages.sprheb recoveredValue29 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2026_;
      byte[] recoveredValue30 = ((com.spire.presentation.packages.sprheb)(recoveredValue29)).spr_uFE3B_;
      byte[] recoveredValue31 = recoveredValue30;
      int recoveredValue32 = arg0.length;
      int recoveredValue33 = recoveredValue32;
      if (!(recoveredValue10 <= 255)) {
         java.lang.IllegalArgumentException recoveredValue37 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprwor.spr_u2156__u201C_((java.lang.String)((":W3UvM7W#^%\u001b4R1\\3IvO>Z8\u001bg\u001b7I3\u001b8T\"\u001b%N&K9I\"^2"))))));
         throw recoveredValue37;
      }
      if (!(recoveredValue33 <= recoveredValue10)) {
         com.spire.presentation.packages.sprjkd recoveredValue49 = new com.spire.presentation.packages.sprjkd((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprseo.spr_u2156__u201C_((java.lang.String)(("\u001f0!&327u&:=u>:<2hu"))))))))).append((int)(recoveredValue33))))).append((java.lang.String)((">")))))).append((int)(recoveredValue10))))).toString())));
         throw recoveredValue49;
      }
      int recoveredValue50 = (int)(recoveredValue13);
      looprecoveredValue51: while (true) {
         int recoveredValue52 = (recoveredValue50 / 8);
         byte[] recoveredValue53 = new byte[recoveredValue52];
         byte[] recoveredValue54 = recoveredValue53;
         java.security.SecureRandom recoveredValue55 = ((com.spire.presentation.packages.sprpab)(this)).spr_u2020_;
         ((java.security.SecureRandom)(recoveredValue55)).nextBytes((byte[])(recoveredValue54));
         int recoveredValue56 = (recoveredValue10 + 1);
         int recoveredValue57 = (recoveredValue56 - recoveredValue33);
         byte[] recoveredValue58 = new byte[recoveredValue57];
         byte[] recoveredValue59 = recoveredValue58;
         int recoveredValue60 = (recoveredValue16 / 8);
         byte[] recoveredValue61 = new byte[recoveredValue60];
         byte[] recoveredValue62 = recoveredValue61;
         int recoveredValue63 = recoveredValue54.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue54), (int)(0), (java.lang.Object)(recoveredValue62), (int)(0), (int)(recoveredValue63));
         int recoveredValue64 = recoveredValue54.length;
         byte recoveredValue65 = (byte)(recoveredValue33);
         recoveredValue62[recoveredValue64] = recoveredValue65;
         int recoveredValue66 = recoveredValue54.length;
         int recoveredValue67 = (recoveredValue66 + 1);
         int recoveredValue68 = arg0.length;
         java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue62), (int)(recoveredValue67), (int)(recoveredValue68));
         int recoveredValue69 = recoveredValue54.length;
         int recoveredValue70 = (recoveredValue69 + 1);
         int recoveredValue71 = arg0.length;
         int recoveredValue72 = (recoveredValue70 + recoveredValue71);
         int recoveredValue73 = recoveredValue59.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue59), (int)(0), (java.lang.Object)(recoveredValue62), (int)(recoveredValue72), (int)(recoveredValue73));
         com.spire.presentation.packages.sprama recoveredValue74 = com.spire.presentation.packages.sprama.spr_u253E__u2021_((byte[])(recoveredValue62), (int)(recoveredValue4));
         com.spire.presentation.packages.sprama recoveredValue75 = recoveredValue74;
         byte[] recoveredValue76 = ((com.spire.presentation.packages.sprama)(recoveredValue1)).spr_u2533__u2020_((int)(recoveredValue7));
         byte[] recoveredValue77 = recoveredValue76;
         int recoveredValue78 = (recoveredValue22 / 8);
         byte[] recoveredValue79 = this.spr_u2023__u201D_((byte[])(recoveredValue77), (int)(recoveredValue78));
         byte[] recoveredValue80 = recoveredValue79;
         byte[] recoveredValue81 = this.spr_u253A__u203B_((byte[])(recoveredValue31), (byte[])(arg0), (int)(recoveredValue33), (byte[])(recoveredValue54), (byte[])(recoveredValue80));
         com.spire.presentation.packages.sprk recoveredValue82 = this.spr_u257B__u2046_((byte[])(recoveredValue81), (byte[])(recoveredValue62));
         com.spire.presentation.packages.sprama recoveredValue83 = ((com.spire.presentation.packages.sprk)(recoveredValue82)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue1), (int)(recoveredValue7));
         com.spire.presentation.packages.sprama recoveredValue84 = recoveredValue83;
         java.lang.Object recoveredValue85 = ((com.spire.presentation.packages.sprama)(recoveredValue83)).clone();
         com.spire.presentation.packages.sprama recoveredValue86 = (com.spire.presentation.packages.sprama)((java.lang.Object)(recoveredValue85));
         com.spire.presentation.packages.sprama recoveredValue87 = recoveredValue86;
         ((com.spire.presentation.packages.sprama)(recoveredValue87)).spr_u2557__u2020_((int)(4));
         byte[] recoveredValue88 = ((com.spire.presentation.packages.sprama)(recoveredValue87)).spr_u2533__u2020_((int)(4));
         byte[] recoveredValue89 = recoveredValue88;
         com.spire.presentation.packages.sprama recoveredValue90 = this.spr_u251C__u2046_((byte[])(recoveredValue89), (int)(recoveredValue4), (int)(recoveredValue25), (boolean)(recoveredValue28));
         com.spire.presentation.packages.sprama recoveredValue91 = recoveredValue90;
         ((com.spire.presentation.packages.sprama)(recoveredValue75)).spr_u2528__u2020_((com.spire.presentation.packages.sprama)(recoveredValue91));
         ((com.spire.presentation.packages.sprama)(recoveredValue75)).spr_u2554__u2020_();
         int recoveredValue92 = ((com.spire.presentation.packages.sprama)(recoveredValue75)).spr_u252D__u2021_((int)(-1));
         if (recoveredValue92 >= recoveredValue19) {
            int recoveredValue93 = ((com.spire.presentation.packages.sprama)(recoveredValue75)).spr_u252D__u2021_((int)(0));
            if (recoveredValue93 >= recoveredValue19) {
               int recoveredValue94 = ((com.spire.presentation.packages.sprama)(recoveredValue75)).spr_u252D__u2021_((int)(1));
               if (recoveredValue94 >= recoveredValue19) {
                  ((com.spire.presentation.packages.sprama)(recoveredValue84)).spr_u252C__u2021_((com.spire.presentation.packages.sprama)(recoveredValue75), (int)(recoveredValue7));
                  ((com.spire.presentation.packages.sprama)(recoveredValue84)).spr_u2476__u2020_((int)(recoveredValue7));
                  byte[] recoveredValue95 = ((com.spire.presentation.packages.sprama)(recoveredValue84)).spr_u2533__u2020_((int)(recoveredValue7));
                  return (byte[])(recoveredValue95);
               } else {
                  int recoveredValue96 = (int)(recoveredValue13);
                  recoveredValue50 = recoveredValue96;
                  continue looprecoveredValue51;
               }
            } else {
               int recoveredValue97 = (int)(recoveredValue13);
               recoveredValue50 = recoveredValue97;
               continue looprecoveredValue51;
            }
         } else {
            int recoveredValue98 = (int)(recoveredValue13);
            recoveredValue50 = recoveredValue98;
            continue looprecoveredValue51;
         }
      }
   }

   private void spr_u2446__u2046_(com.spire.presentation.packages.sprlc arg0, int arg1) {
      int recoveredValue0 = (arg1 >> 24);
      byte recoveredValue1 = (byte)(recoveredValue0);
      ((com.spire.presentation.packages.sprlc)(arg0)).spr_u244A_((byte)(recoveredValue1));
      int recoveredValue2 = (arg1 >> 16);
      byte recoveredValue3 = (byte)(recoveredValue2);
      ((com.spire.presentation.packages.sprlc)(arg0)).spr_u244A_((byte)(recoveredValue3));
      int recoveredValue4 = (arg1 >> 8);
      byte recoveredValue5 = (byte)(recoveredValue4);
      ((com.spire.presentation.packages.sprlc)(arg0)).spr_u244A_((byte)(recoveredValue5));
      byte recoveredValue6 = (byte)(arg1);
      ((com.spire.presentation.packages.sprlc)(arg0)).spr_u244A_((byte)(recoveredValue6));
      return;
   }

   private byte[] spr_u252A__u2046_(com.spire.presentation.packages.sprlc arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprlc)(arg0)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue1 = new byte[recoveredValue0];
      byte[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprlc)(arg0)).spr_u257E_((byte[])(recoveredValue1), (int)(0));
      return (byte[])(recoveredValue2);
   }

   private byte[] spr_u2155__u2046_(com.spire.presentation.packages.sprlc arg0, byte[] arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprlc)(arg0)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue1 = new byte[recoveredValue0];
      byte[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = arg1.length;
      ((com.spire.presentation.packages.sprlc)(arg0)).spr_u2449_((byte[])(arg1), (int)(0), (int)(recoveredValue3));
      int recoveredValue4 = ((com.spire.presentation.packages.sprlc)(arg0)).spr_u257E_((byte[])(recoveredValue2), (int)(0));
      return (byte[])(recoveredValue2);
   }
}
