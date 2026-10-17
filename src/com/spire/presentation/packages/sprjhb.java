package com.spire.presentation.packages;

import java.nio.Buffer;
import java.nio.ByteBuffer;

/** @deprecated */
public class sprjhb {
   private sprhbb spr_u2026_;
   private sprzya spr_u203C_;
   private sprnbb spr_u201D_;
   private sprlc spr_u2031_;

   public boolean spr_u2505_(byte[] arg0) {
      com.spire.presentation.packages.sprlc recoveredValue0 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u2031_;
      if (recoveredValue0 == null) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprvan.spr_u2156__u201C_((java.lang.String)(("}`Rm\u001ehPhJW[sWgG!XhLrJ "))))));
         throw recoveredValue4;
      } else {
         com.spire.presentation.packages.sprzya recoveredValue5 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u203C_;
         if (!(recoveredValue5 != null)) {
            java.lang.IllegalStateException recoveredValue9 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprvan.spr_u2156__u201C_((java.lang.String)(("}`Rm\u001ehPhJW[sWgG!XhLrJ "))))));
            throw recoveredValue9;
         }
         com.spire.presentation.packages.sprlc recoveredValue10 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u2031_;
         int recoveredValue11 = ((com.spire.presentation.packages.sprlc)(recoveredValue10)).spr_u2522__uFEFF__u2014_();
         byte[] recoveredValue12 = new byte[recoveredValue11];
         byte[] recoveredValue13 = recoveredValue12;
         com.spire.presentation.packages.sprlc recoveredValue14 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u2031_;
         int recoveredValue15 = ((com.spire.presentation.packages.sprlc)(recoveredValue14)).spr_u257E_((byte[])(recoveredValue13), (int)(0));
         com.spire.presentation.packages.sprzya recoveredValue16 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u203C_;
         boolean recoveredValue17 = this.spr_u25CD__u2046_((byte[])(recoveredValue13), (byte[])(arg0), (com.spire.presentation.packages.sprzya)(recoveredValue16));
         return recoveredValue17;
      }
   }

   public sprjhb(sprnbb sprnbb) {
      this.spr_u201D_ = sprnbb;
   }

   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException(sprdcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("e(J%\u0006 H R\u001aO.HiI;\u0006 H R\u001fC;O/_i@ T:Rh"));
      }

      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 1;
      int l1 = (3 ^ 5) << 4 ^ 3 << 1;
      int i2 = 5 << 3 ^ 4;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprama spr_u215D__u2020_/* $VF was: spr⅝† */(byte[] abyte, int i) {
      int j = this.spr_u201D_.spr_u00B6_;
      int k = this.spr_u201D_.spr_u2122_;
      int l;
      int i1 = ((l = 31 - Integer.numberOfLeadingZeros(k)) + 7) / 8;
      sprama sprama = new sprama(j);
      ByteBuffer bytebuffer;
      (bytebuffer = ByteBuffer.allocate(abyte.length + 4)).put(abyte);
      bytebuffer.putInt(i);
      sprwab sprwab = new sprwab(bytebuffer.array(), this.spr_u201D_.spr_u2026_);
      int j1 = 0;

      for (int l1 = j1; l1 < j; l1 = j1) {
         byte[] abyte1;
         byte[] abyte2 = abyte1 = sprwab.spr_u06E9__u2042_/* $VF was: spr۩⁂ */(i1);
         int k1 = abyte2[abyte2.length - 1] >> 8 * i1 - l << 8 * i1 - l;
         abyte1[abyte1.length - 1] = (byte)k1;
         ByteBuffer bytebuffer1;
         (bytebuffer1 = ByteBuffer.allocate(4)).put(abyte1);
         ((Buffer)bytebuffer1).rewind();
         int[] aint = sprama.spr_u2026_;
         int i2 = j1;
         int j2 = Integer.reverseBytes(bytebuffer1.getInt());
         j1++;
         aint[i2] = j2;
      }

      return sprama;
   }

   public byte[] spr_u2511_() {
      com.spire.presentation.packages.sprlc recoveredValue0 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u2031_;
      if (recoveredValue0 == null) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprvan.spr_u2156__u201C_((java.lang.String)(("}`Rm\u001ehPhJRWfP!XhLrJ "))))));
         throw recoveredValue4;
      } else {
         com.spire.presentation.packages.sprhbb recoveredValue5 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u2026_;
         if (!(recoveredValue5 != null)) {
            java.lang.IllegalStateException recoveredValue9 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprvan.spr_u2156__u201C_((java.lang.String)(("}`Rm\u001ehPhJRWfP!XhLrJ "))))));
            throw recoveredValue9;
         }
         com.spire.presentation.packages.sprlc recoveredValue10 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u2031_;
         int recoveredValue11 = ((com.spire.presentation.packages.sprlc)(recoveredValue10)).spr_u2522__uFEFF__u2014_();
         byte[] recoveredValue12 = new byte[recoveredValue11];
         byte[] recoveredValue13 = recoveredValue12;
         com.spire.presentation.packages.sprlc recoveredValue14 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u2031_;
         int recoveredValue15 = ((com.spire.presentation.packages.sprlc)(recoveredValue14)).spr_u257E_((byte[])(recoveredValue13), (int)(0));
         com.spire.presentation.packages.sprhbb recoveredValue16 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u2026_;
         byte[] recoveredValue17 = this.spr_u2524__u2046_((byte[])(recoveredValue13), (com.spire.presentation.packages.sprhbb)(recoveredValue16));
         return (byte[])(recoveredValue17);
      }
   }

   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException(sprdcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("e(J%\u0006 H R\u001aO.HiI;\u0006 H R\u001fC;O/_i@ T:Rh"));
      }

      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      sprjhb sprjhb;
      if (i) {
         this.spr_u2026_ = (sprhbb)sprt;
         sprjhb = this;
      } else {
         this.spr_u203C_ = (sprzya)sprt;
         sprjhb = this;
      }

      sprjhb.spr_u2031_ = this.spr_u201D_.spr_u2026_;
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   private boolean spr_u25CD__u2046_(byte[] arg0, byte[] arg1, com.spire.presentation.packages.sprzya arg2) {
      java.nio.ByteBuffer recoveredValue0 = java.nio.ByteBuffer.wrap((byte[])(arg1));
      java.nio.ByteBuffer recoveredValue1 = recoveredValue0;
      int recoveredValue2 = arg1.length;
      int recoveredValue3 = (recoveredValue2 - 4);
      byte[] recoveredValue4 = new byte[recoveredValue3];
      byte[] recoveredValue5 = recoveredValue4;
      java.nio.ByteBuffer recoveredValue6 = ((java.nio.ByteBuffer)(recoveredValue1)).get((byte[])(recoveredValue5));
      com.spire.presentation.packages.sprnbb recoveredValue7 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u201D_;
      int recoveredValue8 = ((com.spire.presentation.packages.sprnbb)(recoveredValue7)).spr_u00B6_;
      com.spire.presentation.packages.sprnbb recoveredValue9 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u201D_;
      int recoveredValue10 = ((com.spire.presentation.packages.sprnbb)(recoveredValue9)).spr_u2122_;
      com.spire.presentation.packages.sprama recoveredValue11 = com.spire.presentation.packages.sprama.spr_u257C__u2021_((byte[])(recoveredValue5), (int)(recoveredValue8), (int)(recoveredValue10));
      com.spire.presentation.packages.sprama recoveredValue12 = recoveredValue11;
      int recoveredValue13 = ((java.nio.ByteBuffer)(recoveredValue1)).getInt();
      int recoveredValue14 = recoveredValue13;
      com.spire.presentation.packages.sprama recoveredValue15 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u215D__u2020_((byte[])(arg0), (int)(recoveredValue14));
      com.spire.presentation.packages.sprama recoveredValue16 = ((com.spire.presentation.packages.sprzya)(arg2)).spr_u2031_;
      boolean recoveredValue17 = this.spr_u2156__u2046_((com.spire.presentation.packages.sprama)(recoveredValue15), (com.spire.presentation.packages.sprama)(recoveredValue12), (com.spire.presentation.packages.sprama)(recoveredValue16));
      return recoveredValue17;
   }

   private boolean spr_u2156__u2046_(com.spire.presentation.packages.sprama arg0, com.spire.presentation.packages.sprama arg1, com.spire.presentation.packages.sprama arg2) {
      com.spire.presentation.packages.sprnbb recoveredValue0 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u201D_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprnbb)(recoveredValue0)).spr_u2122_;
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprnbb recoveredValue3 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u201D_;
      double recoveredValue4 = ((com.spire.presentation.packages.sprnbb)(recoveredValue3)).spr_u201D_;
      double recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprnbb recoveredValue6 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u201D_;
      double recoveredValue7 = ((com.spire.presentation.packages.sprnbb)(recoveredValue6)).spr_u201C_;
      double recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprama recoveredValue9 = ((com.spire.presentation.packages.sprama)(arg2)).spr_u222C_((com.spire.presentation.packages.sprama)(arg1), (int)(recoveredValue2));
      com.spire.presentation.packages.sprama recoveredValue10 = recoveredValue9;
      ((com.spire.presentation.packages.sprama)(recoveredValue10)).spr_u251A__u2020_((com.spire.presentation.packages.sprama)(arg0));
      long recoveredValue11 = ((com.spire.presentation.packages.sprama)(arg1)).spr_u252E__u2021_((int)(recoveredValue2));
      double recoveredValue12 = (double)(recoveredValue11);
      long recoveredValue13 = ((com.spire.presentation.packages.sprama)(recoveredValue10)).spr_u252E__u2021_((int)(recoveredValue2));
      double recoveredValue14 = (double)(recoveredValue13);
      double recoveredValue15 = (recoveredValue8 * recoveredValue14);
      double recoveredValue16 = (recoveredValue12 + recoveredValue15);
      long recoveredValue17 = (long)(recoveredValue16);
      double recoveredValue18 = (double)(recoveredValue17);
      int recoveredValue19 = (recoveredValue18 < recoveredValue5 ? -1 : recoveredValue18 == recoveredValue5 ? 0 : 1);
      if (recoveredValue19 > 0) {
         return ((0 & 1) != 0);
      } else {
         return ((1 & 1) != 0);
      }
   }

   private byte[] spr_u2524__u2046_(byte[] arg0, com.spire.presentation.packages.sprhbb arg1) {
      int recoveredValue0 = 0;
      com.spire.presentation.packages.sprzya recoveredValue1 = ((com.spire.presentation.packages.sprhbb)(arg1)).spr_u2157_();
      com.spire.presentation.packages.sprzya recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (int)(recoveredValue0);
      looprecoveredValue4: while (true) {
         int recoveredValue5 = recoveredValue3 + (1);
         com.spire.presentation.packages.sprnbb recoveredValue6 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u201D_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprnbb)(recoveredValue6)).spr_u2022_;
         if (!(recoveredValue5 <= recoveredValue7)) {
            java.lang.IllegalStateException recoveredValue20 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprdcka.spr_u2156__u201C_((java.lang.String)(("u A'O'Ai@(O%C-\u001ciR&IiK(H0\u0006;C=T C:\u0006aK(^t"))))))))).append((int)((((com.spire.presentation.packages.sprnbb)((((com.spire.presentation.packages.sprjhb)(this)).spr_u201D_))).spr_u2022_)))))).append((java.lang.String)((")")))))).toString())));
            throw recoveredValue20;
         }
         com.spire.presentation.packages.sprama recoveredValue21 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u215D__u2020_((byte[])(arg0), (int)(recoveredValue5));
         com.spire.presentation.packages.sprama recoveredValue22 = recoveredValue21;
         com.spire.presentation.packages.sprama recoveredValue23 = this.spr_u201C__u2046_((com.spire.presentation.packages.sprama)(recoveredValue21), (com.spire.presentation.packages.sprhbb)(arg1));
         com.spire.presentation.packages.sprama recoveredValue24 = recoveredValue23;
         com.spire.presentation.packages.sprama recoveredValue25 = ((com.spire.presentation.packages.sprzya)(recoveredValue2)).spr_u2031_;
         boolean recoveredValue26 = this.spr_u2156__u2046_((com.spire.presentation.packages.sprama)(recoveredValue22), (com.spire.presentation.packages.sprama)(recoveredValue24), (com.spire.presentation.packages.sprama)(recoveredValue25));
         if ((recoveredValue26 ? 1 : 0) == 0) {
            int recoveredValue27 = (int)(recoveredValue5);
            recoveredValue3 = recoveredValue27;
            continue looprecoveredValue4;
         } else {
            com.spire.presentation.packages.sprnbb recoveredValue28 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u201D_;
            int recoveredValue29 = ((com.spire.presentation.packages.sprnbb)(recoveredValue28)).spr_u2122_;
            byte[] recoveredValue30 = ((com.spire.presentation.packages.sprama)(recoveredValue24)).spr_u2533__u2020_((int)(recoveredValue29));
            byte[] recoveredValue31 = recoveredValue30;
            int recoveredValue32 = recoveredValue30.length;
            int recoveredValue33 = (recoveredValue32 + 4);
            java.nio.ByteBuffer recoveredValue34 = java.nio.ByteBuffer.allocate((int)(recoveredValue33));
            java.nio.ByteBuffer recoveredValue35 = recoveredValue34;
            java.nio.ByteBuffer recoveredValue36 = ((java.nio.ByteBuffer)(recoveredValue34)).put((byte[])(recoveredValue31));
            java.nio.ByteBuffer recoveredValue37 = ((java.nio.ByteBuffer)(recoveredValue35)).putInt((int)(recoveredValue5));
            byte[] recoveredValue38 = ((java.nio.ByteBuffer)(recoveredValue35)).array();
            return (byte[])(recoveredValue38);
         }
      }
   }

   private com.spire.presentation.packages.sprama spr_u201C__u2046_(com.spire.presentation.packages.sprama arg0, com.spire.presentation.packages.sprhbb arg1) {
      com.spire.presentation.packages.sprnbb recoveredValue0 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u201D_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprnbb)(recoveredValue0)).spr_u00B6_;
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprnbb recoveredValue3 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u201D_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprnbb)(recoveredValue3)).spr_u2122_;
      int recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprnbb recoveredValue6 = ((com.spire.presentation.packages.sprjhb)(this)).spr_u201D_;
      int recoveredValue7 = ((com.spire.presentation.packages.sprnbb)(recoveredValue6)).spr_u2019_;
      int recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprhbb recoveredValue9 = arg1;
      com.spire.presentation.packages.sprzya recoveredValue10 = ((com.spire.presentation.packages.sprhbb)(arg1)).spr_u2157_();
      com.spire.presentation.packages.sprzya recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprama recoveredValue13 = new com.spire.presentation.packages.sprama((int)(recoveredValue2));
      com.spire.presentation.packages.sprama recoveredValue14 = recoveredValue13;
      int recoveredValue15 = recoveredValue8;
      com.spire.presentation.packages.sprama recoveredValue16 = (com.spire.presentation.packages.sprama)(arg0);
      int recoveredValue17 = (int)(recoveredValue15);
      int recoveredValue18 = (int)(recoveredValue8);
      looprecoveredValue19: while (true) {
         if (recoveredValue18 < 1) {
            com.spire.presentation.packages.sprsza recoveredValue20 = ((com.spire.presentation.packages.sprhbb)(recoveredValue9)).spr_u2030__u2042_((int)(0));
            com.spire.presentation.packages.sprk recoveredValue21 = ((com.spire.presentation.packages.sprsza)(recoveredValue20)).spr_u201D_;
            com.spire.presentation.packages.sprk recoveredValue22 = recoveredValue21;
            com.spire.presentation.packages.sprsza recoveredValue23 = ((com.spire.presentation.packages.sprhbb)(recoveredValue9)).spr_u2030__u2042_((int)(0));
            com.spire.presentation.packages.sprk recoveredValue24 = ((com.spire.presentation.packages.sprsza)(recoveredValue23)).spr_u2031_;
            com.spire.presentation.packages.sprk recoveredValue25 = recoveredValue24;
            com.spire.presentation.packages.sprama recoveredValue26 = ((com.spire.presentation.packages.sprk)(recoveredValue22)).spr_u21A0_((com.spire.presentation.packages.sprama)(recoveredValue16));
            com.spire.presentation.packages.sprama recoveredValue27 = recoveredValue26;
            ((com.spire.presentation.packages.sprama)(recoveredValue27)).spr_u2520__u2020_((int)(recoveredValue5));
            com.spire.presentation.packages.sprama recoveredValue28 = ((com.spire.presentation.packages.sprk)(recoveredValue25)).spr_u21A0_((com.spire.presentation.packages.sprama)(recoveredValue27));
            com.spire.presentation.packages.sprama recoveredValue29 = recoveredValue28;
            com.spire.presentation.packages.sprama recoveredValue30 = ((com.spire.presentation.packages.sprk)(recoveredValue25)).spr_u21A0_((com.spire.presentation.packages.sprama)(recoveredValue16));
            com.spire.presentation.packages.sprama recoveredValue31 = recoveredValue30;
            ((com.spire.presentation.packages.sprama)(recoveredValue30)).spr_u2520__u2020_((int)(recoveredValue5));
            com.spire.presentation.packages.sprama recoveredValue32 = ((com.spire.presentation.packages.sprk)(recoveredValue22)).spr_u21A0_((com.spire.presentation.packages.sprama)(recoveredValue30));
            com.spire.presentation.packages.sprama recoveredValue33 = recoveredValue32;
            ((com.spire.presentation.packages.sprama)(recoveredValue29)).spr_u251A__u2020_((com.spire.presentation.packages.sprama)(recoveredValue33));
            ((com.spire.presentation.packages.sprama)(recoveredValue14)).spr_u2528__u2020_((com.spire.presentation.packages.sprama)(recoveredValue29));
            ((com.spire.presentation.packages.sprama)(recoveredValue14)).spr_u2557__u2020_((int)(recoveredValue5));
            return (com.spire.presentation.packages.sprama)(recoveredValue14);
         } else {
            com.spire.presentation.packages.sprsza recoveredValue34 = ((com.spire.presentation.packages.sprhbb)(recoveredValue9)).spr_u2030__u2042_((int)(recoveredValue17));
            com.spire.presentation.packages.sprk recoveredValue35 = ((com.spire.presentation.packages.sprsza)(recoveredValue34)).spr_u201D_;
            com.spire.presentation.packages.sprk recoveredValue36 = recoveredValue35;
            com.spire.presentation.packages.sprsza recoveredValue37 = ((com.spire.presentation.packages.sprhbb)(recoveredValue9)).spr_u2030__u2042_((int)(recoveredValue17));
            com.spire.presentation.packages.sprk recoveredValue38 = ((com.spire.presentation.packages.sprsza)(recoveredValue37)).spr_u2031_;
            com.spire.presentation.packages.sprk recoveredValue39 = recoveredValue38;
            com.spire.presentation.packages.sprama recoveredValue40 = ((com.spire.presentation.packages.sprk)(recoveredValue36)).spr_u21A0_((com.spire.presentation.packages.sprama)(recoveredValue16));
            com.spire.presentation.packages.sprama recoveredValue41 = recoveredValue40;
            ((com.spire.presentation.packages.sprama)(recoveredValue41)).spr_u2520__u2020_((int)(recoveredValue5));
            com.spire.presentation.packages.sprama recoveredValue42 = ((com.spire.presentation.packages.sprk)(recoveredValue39)).spr_u21A0_((com.spire.presentation.packages.sprama)(recoveredValue41));
            com.spire.presentation.packages.sprama recoveredValue43 = recoveredValue42;
            com.spire.presentation.packages.sprama recoveredValue44 = ((com.spire.presentation.packages.sprk)(recoveredValue39)).spr_u21A0_((com.spire.presentation.packages.sprama)(recoveredValue16));
            com.spire.presentation.packages.sprama recoveredValue45 = recoveredValue44;
            ((com.spire.presentation.packages.sprama)(recoveredValue44)).spr_u2520__u2020_((int)(recoveredValue5));
            com.spire.presentation.packages.sprama recoveredValue46 = ((com.spire.presentation.packages.sprk)(recoveredValue36)).spr_u21A0_((com.spire.presentation.packages.sprama)(recoveredValue44));
            com.spire.presentation.packages.sprama recoveredValue47 = recoveredValue46;
            com.spire.presentation.packages.sprama recoveredValue48 = recoveredValue43;
            ((com.spire.presentation.packages.sprama)(recoveredValue48)).spr_u251A__u2020_((com.spire.presentation.packages.sprama)(recoveredValue47));
            ((com.spire.presentation.packages.sprama)(recoveredValue14)).spr_u2528__u2020_((com.spire.presentation.packages.sprama)(recoveredValue48));
            com.spire.presentation.packages.sprsza recoveredValue49 = ((com.spire.presentation.packages.sprhbb)(recoveredValue9)).spr_u2030__u2042_((int)(recoveredValue17));
            com.spire.presentation.packages.sprama recoveredValue50 = ((com.spire.presentation.packages.sprsza)(recoveredValue49)).spr_u2026_;
            java.lang.Object recoveredValue51 = ((com.spire.presentation.packages.sprama)(recoveredValue50)).clone();
            com.spire.presentation.packages.sprama recoveredValue52 = (com.spire.presentation.packages.sprama)((java.lang.Object)(recoveredValue51));
            com.spire.presentation.packages.sprama recoveredValue53 = recoveredValue52;
            if (recoveredValue17 <= 1) {
               com.spire.presentation.packages.sprama recoveredValue54 = ((com.spire.presentation.packages.sprzya)(recoveredValue11)).spr_u2031_;
               ((com.spire.presentation.packages.sprama)(recoveredValue53)).spr_u251A__u2020_((com.spire.presentation.packages.sprama)(recoveredValue54));
               int recoveredValue55 = recoveredValue17 + (-1);
               com.spire.presentation.packages.sprama recoveredValue56 = ((com.spire.presentation.packages.sprama)(recoveredValue48)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue53), (int)(recoveredValue5));
               com.spire.presentation.packages.sprama recoveredValue57 = recoveredValue56;
               com.spire.presentation.packages.sprama recoveredValue58 = (com.spire.presentation.packages.sprama)(recoveredValue57);
               int recoveredValue59 = (int)(recoveredValue55);
               int recoveredValue60 = (int)(recoveredValue55);
               recoveredValue16 = recoveredValue58;
               recoveredValue17 = recoveredValue59;
               recoveredValue18 = recoveredValue60;
               continue looprecoveredValue19;
            } else {
               int recoveredValue61 = (recoveredValue17 - 1);
               com.spire.presentation.packages.sprsza recoveredValue62 = ((com.spire.presentation.packages.sprhbb)(recoveredValue9)).spr_u2030__u2042_((int)(recoveredValue61));
               com.spire.presentation.packages.sprama recoveredValue63 = ((com.spire.presentation.packages.sprsza)(recoveredValue62)).spr_u2026_;
               ((com.spire.presentation.packages.sprama)(recoveredValue53)).spr_u251A__u2020_((com.spire.presentation.packages.sprama)(recoveredValue63));
               int recoveredValue64 = recoveredValue17 + (-1);
               com.spire.presentation.packages.sprama recoveredValue65 = ((com.spire.presentation.packages.sprama)(recoveredValue48)).spr_u222C_((com.spire.presentation.packages.sprama)(recoveredValue53), (int)(recoveredValue5));
               com.spire.presentation.packages.sprama recoveredValue66 = recoveredValue65;
               com.spire.presentation.packages.sprama recoveredValue67 = (com.spire.presentation.packages.sprama)(recoveredValue66);
               int recoveredValue68 = (int)(recoveredValue64);
               int recoveredValue69 = (int)(recoveredValue64);
               recoveredValue16 = recoveredValue67;
               recoveredValue17 = recoveredValue68;
               recoveredValue18 = recoveredValue69;
               continue looprecoveredValue19;
            }
         }
      }
   }
}
