package com.spire.presentation.packages;

import java.nio.Buffer;
import java.nio.ByteBuffer;

/** @deprecated */
public class sprabf {
   private sprngf spr_u2026_;
   private sprywe spr_u203C_;
   private sprgf spr_u201D_;
   private sprdaf spr_u2031_;

   public boolean spr_u2505_(byte[] arg0) {
      com.spire.presentation.packages.sprgf recoveredValue0 = ((com.spire.presentation.packages.sprabf)(this)).spr_u201D_;
      if (recoveredValue0 == null) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.spridb.spr_u2156__u201C_((java.lang.String)(("]FrK>NpNjq{UwAg\u0007xNlTj\u0006"))))));
         throw recoveredValue4;
      } else {
         com.spire.presentation.packages.sprngf recoveredValue5 = ((com.spire.presentation.packages.sprabf)(this)).spr_u2026_;
         if (!(recoveredValue5 != null)) {
            java.lang.IllegalStateException recoveredValue9 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.spridb.spr_u2156__u201C_((java.lang.String)(("]FrK>NpNjq{UwAg\u0007xNlTj\u0006"))))));
            throw recoveredValue9;
         }
         com.spire.presentation.packages.sprgf recoveredValue10 = ((com.spire.presentation.packages.sprabf)(this)).spr_u201D_;
         int recoveredValue11 = ((com.spire.presentation.packages.sprgf)(recoveredValue10)).spr_u2522__uFEFF__u2014_();
         byte[] recoveredValue12 = new byte[recoveredValue11];
         byte[] recoveredValue13 = recoveredValue12;
         com.spire.presentation.packages.sprgf recoveredValue14 = ((com.spire.presentation.packages.sprabf)(this)).spr_u201D_;
         int recoveredValue15 = ((com.spire.presentation.packages.sprgf)(recoveredValue14)).spr_u257E_((byte[])(recoveredValue13), (int)(0));
         com.spire.presentation.packages.sprngf recoveredValue16 = ((com.spire.presentation.packages.sprabf)(this)).spr_u2026_;
         boolean recoveredValue17 = this.spr_u2519__u222E_((byte[])(recoveredValue13), (byte[])(arg0), (com.spire.presentation.packages.sprngf)(recoveredValue16));
         return recoveredValue17;
      }
   }

   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      sprabf sprabf;
      if (i) {
         this.spr_u2031_ = (sprdaf)sprbj;
         sprabf = this;
      } else {
         this.spr_u2026_ = (sprngf)sprbj;
         sprabf = this;
      }

      sprabf.spr_u201D_ = this.spr_u203C_.spr_u2022_;
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
   }

   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u201D_ == null) {
         throw new IllegalStateException(
            sprqbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\ta\u0004-\u0001c\u0001y;d\u000fcHb\u001a-\u0001c\u0001y>h\u001ad\u000etHk\u0001\u007f\u001byI")
         );
      }

      this.spr_u201D_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public sprhgf spr_u215D__u2020_/* $VF was: spr⅝† */(byte[] abyte, int i) {
      int j = this.spr_u203C_.spr_u00AE_;
      int k = this.spr_u203C_.spr_u201C_;
      int l;
      int i1 = ((l = 31 - Integer.numberOfLeadingZeros(k)) + 7) / 8;
      sprhgf sprhgf = new sprhgf(j);
      ByteBuffer bytebuffer;
      (bytebuffer = ByteBuffer.allocate(abyte.length + 4)).put(abyte);
      bytebuffer.putInt(i);
      sprzcf sprzcf = new sprzcf(bytebuffer.array(), this.spr_u203C_.spr_u2022_);
      int j1 = 0;

      for (int l1 = j1; l1 < j; l1 = j1) {
         byte[] abyte1;
         byte[] abyte2 = abyte1 = sprzcf.spr_u06E9__u2042_/* $VF was: spr۩⁂ */(i1);
         int k1 = abyte2[abyte2.length - 1] >> 8 * i1 - l << 8 * i1 - l;
         abyte1[abyte1.length - 1] = (byte)k1;
         ByteBuffer bytebuffer1;
         (bytebuffer1 = ByteBuffer.allocate(4)).put(abyte1);
         ((Buffer)bytebuffer1).rewind();
         int[] aint = sprhgf.spr_u201D_;
         int i2 = j1;
         int j2 = Integer.reverseBytes(bytebuffer1.getInt());
         j1++;
         aint[i2] = j2;
      }

      return sprhgf;
   }

   public byte[] spr_u2511_() {
      com.spire.presentation.packages.sprgf recoveredValue0 = ((com.spire.presentation.packages.sprabf)(this)).spr_u201D_;
      if (recoveredValue0 == null) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprqbb.spr_u2156__u201C_((java.lang.String)(("N\ta\u0004-\u0001c\u0001y;d\u000fcHk\u0001\u007f\u001byI"))))));
         throw recoveredValue4;
      } else {
         com.spire.presentation.packages.sprdaf recoveredValue5 = ((com.spire.presentation.packages.sprabf)(this)).spr_u2031_;
         if (!(recoveredValue5 != null)) {
            java.lang.IllegalStateException recoveredValue9 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprqbb.spr_u2156__u201C_((java.lang.String)(("N\ta\u0004-\u0001c\u0001y;d\u000fcHk\u0001\u007f\u001byI"))))));
            throw recoveredValue9;
         }
         com.spire.presentation.packages.sprgf recoveredValue10 = ((com.spire.presentation.packages.sprabf)(this)).spr_u201D_;
         int recoveredValue11 = ((com.spire.presentation.packages.sprgf)(recoveredValue10)).spr_u2522__uFEFF__u2014_();
         byte[] recoveredValue12 = new byte[recoveredValue11];
         byte[] recoveredValue13 = recoveredValue12;
         com.spire.presentation.packages.sprgf recoveredValue14 = ((com.spire.presentation.packages.sprabf)(this)).spr_u201D_;
         int recoveredValue15 = ((com.spire.presentation.packages.sprgf)(recoveredValue14)).spr_u257E_((byte[])(recoveredValue13), (int)(0));
         com.spire.presentation.packages.sprdaf recoveredValue16 = ((com.spire.presentation.packages.sprabf)(this)).spr_u2031_;
         byte[] recoveredValue17 = this.spr_u2584__u222D_((byte[])(recoveredValue13), (com.spire.presentation.packages.sprdaf)(recoveredValue16));
         return (byte[])(recoveredValue17);
      }
   }

   public sprabf(sprywe sprywe) {
      this.spr_u203C_ = sprywe;
   }

   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (this.spr_u201D_ == null) {
         throw new IllegalStateException(spridb.spr_u2156__u201C_/* $VF was: spr⅖“ */("]FrK>NpNjtw@p\u0007qU>NpNjq{UwAg\u0007xNlTj\u0006"));
      }

      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   private boolean spr_u2519__u222E_(byte[] arg0, byte[] arg1, com.spire.presentation.packages.sprngf arg2) {
      java.nio.ByteBuffer recoveredValue0 = java.nio.ByteBuffer.wrap((byte[])(arg1));
      java.nio.ByteBuffer recoveredValue1 = recoveredValue0;
      int recoveredValue2 = arg1.length;
      int recoveredValue3 = (recoveredValue2 - 4);
      byte[] recoveredValue4 = new byte[recoveredValue3];
      byte[] recoveredValue5 = recoveredValue4;
      java.nio.ByteBuffer recoveredValue6 = ((java.nio.ByteBuffer)(recoveredValue1)).get((byte[])(recoveredValue5));
      com.spire.presentation.packages.sprywe recoveredValue7 = ((com.spire.presentation.packages.sprabf)(this)).spr_u203C_;
      int recoveredValue8 = ((com.spire.presentation.packages.sprywe)(recoveredValue7)).spr_u00AE_;
      com.spire.presentation.packages.sprywe recoveredValue9 = ((com.spire.presentation.packages.sprabf)(this)).spr_u203C_;
      int recoveredValue10 = ((com.spire.presentation.packages.sprywe)(recoveredValue9)).spr_u201C_;
      com.spire.presentation.packages.sprhgf recoveredValue11 = com.spire.presentation.packages.sprhgf.spr_u257C__u2021_((byte[])(recoveredValue5), (int)(recoveredValue8), (int)(recoveredValue10));
      com.spire.presentation.packages.sprhgf recoveredValue12 = recoveredValue11;
      int recoveredValue13 = ((java.nio.ByteBuffer)(recoveredValue1)).getInt();
      int recoveredValue14 = recoveredValue13;
      com.spire.presentation.packages.sprhgf recoveredValue15 = ((com.spire.presentation.packages.sprabf)(this)).spr_u215D__u2020_((byte[])(arg0), (int)(recoveredValue14));
      com.spire.presentation.packages.sprhgf recoveredValue16 = ((com.spire.presentation.packages.sprngf)(arg2)).spr_u2031_;
      boolean recoveredValue17 = this.spr_u2507__u222E_((com.spire.presentation.packages.sprhgf)(recoveredValue15), (com.spire.presentation.packages.sprhgf)(recoveredValue12), (com.spire.presentation.packages.sprhgf)(recoveredValue16));
      return recoveredValue17;
   }

   private boolean spr_u2507__u222E_(com.spire.presentation.packages.sprhgf arg0, com.spire.presentation.packages.sprhgf arg1, com.spire.presentation.packages.sprhgf arg2) {
      com.spire.presentation.packages.sprywe recoveredValue0 = ((com.spire.presentation.packages.sprabf)(this)).spr_u203C_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprywe)(recoveredValue0)).spr_u201C_;
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprywe recoveredValue3 = ((com.spire.presentation.packages.sprabf)(this)).spr_u203C_;
      double recoveredValue4 = ((com.spire.presentation.packages.sprywe)(recoveredValue3)).spr_u00B6_;
      double recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprywe recoveredValue6 = ((com.spire.presentation.packages.sprabf)(this)).spr_u203C_;
      double recoveredValue7 = ((com.spire.presentation.packages.sprywe)(recoveredValue6)).spr_u2021_;
      double recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprhgf recoveredValue9 = ((com.spire.presentation.packages.sprhgf)(arg2)).spr_u222E__uFEFF__u2014_((com.spire.presentation.packages.sprhgf)(arg1), (int)(recoveredValue2));
      com.spire.presentation.packages.sprhgf recoveredValue10 = recoveredValue9;
      ((com.spire.presentation.packages.sprhgf)(recoveredValue10)).spr_u2591__u222E_((com.spire.presentation.packages.sprhgf)(arg0));
      long recoveredValue11 = ((com.spire.presentation.packages.sprhgf)(arg1)).spr_u252E__u2021_((int)(recoveredValue2));
      double recoveredValue12 = (double)(recoveredValue11);
      long recoveredValue13 = ((com.spire.presentation.packages.sprhgf)(recoveredValue10)).spr_u252E__u2021_((int)(recoveredValue2));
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

   private byte[] spr_u2584__u222D_(byte[] arg0, com.spire.presentation.packages.sprdaf arg1) {
      int recoveredValue0 = 0;
      com.spire.presentation.packages.sprngf recoveredValue1 = ((com.spire.presentation.packages.sprdaf)(arg1)).spr_u2157_();
      com.spire.presentation.packages.sprngf recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (int)(recoveredValue0);
      looprecoveredValue4: while (true) {
         int recoveredValue5 = recoveredValue3 + (1);
         com.spire.presentation.packages.sprywe recoveredValue6 = ((com.spire.presentation.packages.sprabf)(this)).spr_u203C_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprywe)(recoveredValue6)).spr_u2020_;
         if (!(recoveredValue5 <= recoveredValue7)) {
            java.lang.IllegalStateException recoveredValue20 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spridb.spr_u2156__u201C_((java.lang.String)(("MNyIwIy\u0007xFwK{C$\u0007jHq\u0007sFp^>U{SlN{T>\u000fsFf\u001a"))))))))).append((int)((((com.spire.presentation.packages.sprywe)((((com.spire.presentation.packages.sprabf)(this)).spr_u203C_))).spr_u2020_)))))).append((java.lang.String)((")")))))).toString())));
            throw recoveredValue20;
         }
         com.spire.presentation.packages.sprhgf recoveredValue21 = ((com.spire.presentation.packages.sprabf)(this)).spr_u215D__u2020_((byte[])(arg0), (int)(recoveredValue5));
         com.spire.presentation.packages.sprhgf recoveredValue22 = recoveredValue21;
         com.spire.presentation.packages.sprhgf recoveredValue23 = this.spr_u2521__u222D_((com.spire.presentation.packages.sprhgf)(recoveredValue21), (com.spire.presentation.packages.sprdaf)(arg1));
         com.spire.presentation.packages.sprhgf recoveredValue24 = recoveredValue23;
         com.spire.presentation.packages.sprhgf recoveredValue25 = ((com.spire.presentation.packages.sprngf)(recoveredValue2)).spr_u2031_;
         boolean recoveredValue26 = this.spr_u2507__u222E_((com.spire.presentation.packages.sprhgf)(recoveredValue22), (com.spire.presentation.packages.sprhgf)(recoveredValue24), (com.spire.presentation.packages.sprhgf)(recoveredValue25));
         if ((recoveredValue26 ? 1 : 0) == 0) {
            int recoveredValue27 = (int)(recoveredValue5);
            recoveredValue3 = recoveredValue27;
            continue looprecoveredValue4;
         } else {
            com.spire.presentation.packages.sprywe recoveredValue28 = ((com.spire.presentation.packages.sprabf)(this)).spr_u203C_;
            int recoveredValue29 = ((com.spire.presentation.packages.sprywe)(recoveredValue28)).spr_u201C_;
            byte[] recoveredValue30 = ((com.spire.presentation.packages.sprhgf)(recoveredValue24)).spr_u2533__u2020_((int)(recoveredValue29));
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

   private com.spire.presentation.packages.sprhgf spr_u2521__u222D_(com.spire.presentation.packages.sprhgf arg0, com.spire.presentation.packages.sprdaf arg1) {
      com.spire.presentation.packages.sprywe recoveredValue0 = ((com.spire.presentation.packages.sprabf)(this)).spr_u203C_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprywe)(recoveredValue0)).spr_u00AE_;
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprywe recoveredValue3 = ((com.spire.presentation.packages.sprabf)(this)).spr_u203C_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprywe)(recoveredValue3)).spr_u201C_;
      int recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprywe recoveredValue6 = ((com.spire.presentation.packages.sprabf)(this)).spr_u203C_;
      int recoveredValue7 = ((com.spire.presentation.packages.sprywe)(recoveredValue6)).spr_u2031_;
      int recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprdaf recoveredValue9 = arg1;
      com.spire.presentation.packages.sprngf recoveredValue10 = ((com.spire.presentation.packages.sprdaf)(arg1)).spr_u2157_();
      com.spire.presentation.packages.sprngf recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprhgf recoveredValue13 = new com.spire.presentation.packages.sprhgf((int)(recoveredValue2));
      com.spire.presentation.packages.sprhgf recoveredValue14 = recoveredValue13;
      int recoveredValue15 = recoveredValue8;
      com.spire.presentation.packages.sprhgf recoveredValue16 = (com.spire.presentation.packages.sprhgf)(arg0);
      int recoveredValue17 = (int)(recoveredValue15);
      int recoveredValue18 = (int)(recoveredValue8);
      looprecoveredValue19: while (true) {
         if (recoveredValue18 < 1) {
            com.spire.presentation.packages.sprnze recoveredValue20 = ((com.spire.presentation.packages.sprdaf)(recoveredValue9)).spr_u2030__u2042_((int)(0));
            com.spire.presentation.packages.sprhm recoveredValue21 = ((com.spire.presentation.packages.sprnze)(recoveredValue20)).spr_u2031_;
            com.spire.presentation.packages.sprhm recoveredValue22 = recoveredValue21;
            com.spire.presentation.packages.sprnze recoveredValue23 = ((com.spire.presentation.packages.sprdaf)(recoveredValue9)).spr_u2030__u2042_((int)(0));
            com.spire.presentation.packages.sprhm recoveredValue24 = ((com.spire.presentation.packages.sprnze)(recoveredValue23)).spr_u201D_;
            com.spire.presentation.packages.sprhm recoveredValue25 = recoveredValue24;
            com.spire.presentation.packages.sprhgf recoveredValue26 = ((com.spire.presentation.packages.sprhm)(recoveredValue22)).spr_u215C_((com.spire.presentation.packages.sprhgf)(recoveredValue16));
            com.spire.presentation.packages.sprhgf recoveredValue27 = recoveredValue26;
            ((com.spire.presentation.packages.sprhgf)(recoveredValue27)).spr_u2520__u2020_((int)(recoveredValue5));
            com.spire.presentation.packages.sprhgf recoveredValue28 = ((com.spire.presentation.packages.sprhm)(recoveredValue25)).spr_u215C_((com.spire.presentation.packages.sprhgf)(recoveredValue27));
            com.spire.presentation.packages.sprhgf recoveredValue29 = recoveredValue28;
            com.spire.presentation.packages.sprhgf recoveredValue30 = ((com.spire.presentation.packages.sprhm)(recoveredValue25)).spr_u215C_((com.spire.presentation.packages.sprhgf)(recoveredValue16));
            com.spire.presentation.packages.sprhgf recoveredValue31 = recoveredValue30;
            ((com.spire.presentation.packages.sprhgf)(recoveredValue30)).spr_u2520__u2020_((int)(recoveredValue5));
            com.spire.presentation.packages.sprhgf recoveredValue32 = ((com.spire.presentation.packages.sprhm)(recoveredValue22)).spr_u215C_((com.spire.presentation.packages.sprhgf)(recoveredValue30));
            com.spire.presentation.packages.sprhgf recoveredValue33 = recoveredValue32;
            ((com.spire.presentation.packages.sprhgf)(recoveredValue29)).spr_u2591__u222E_((com.spire.presentation.packages.sprhgf)(recoveredValue33));
            ((com.spire.presentation.packages.sprhgf)(recoveredValue14)).spr_u322D__u20DF__u222D_((com.spire.presentation.packages.sprhgf)(recoveredValue29));
            ((com.spire.presentation.packages.sprhgf)(recoveredValue14)).spr_u2557__u2020_((int)(recoveredValue5));
            return (com.spire.presentation.packages.sprhgf)(recoveredValue14);
         } else {
            com.spire.presentation.packages.sprnze recoveredValue34 = ((com.spire.presentation.packages.sprdaf)(recoveredValue9)).spr_u2030__u2042_((int)(recoveredValue17));
            com.spire.presentation.packages.sprhm recoveredValue35 = ((com.spire.presentation.packages.sprnze)(recoveredValue34)).spr_u2031_;
            com.spire.presentation.packages.sprhm recoveredValue36 = recoveredValue35;
            com.spire.presentation.packages.sprnze recoveredValue37 = ((com.spire.presentation.packages.sprdaf)(recoveredValue9)).spr_u2030__u2042_((int)(recoveredValue17));
            com.spire.presentation.packages.sprhm recoveredValue38 = ((com.spire.presentation.packages.sprnze)(recoveredValue37)).spr_u201D_;
            com.spire.presentation.packages.sprhm recoveredValue39 = recoveredValue38;
            com.spire.presentation.packages.sprhgf recoveredValue40 = ((com.spire.presentation.packages.sprhm)(recoveredValue36)).spr_u215C_((com.spire.presentation.packages.sprhgf)(recoveredValue16));
            com.spire.presentation.packages.sprhgf recoveredValue41 = recoveredValue40;
            ((com.spire.presentation.packages.sprhgf)(recoveredValue41)).spr_u2520__u2020_((int)(recoveredValue5));
            com.spire.presentation.packages.sprhgf recoveredValue42 = ((com.spire.presentation.packages.sprhm)(recoveredValue39)).spr_u215C_((com.spire.presentation.packages.sprhgf)(recoveredValue41));
            com.spire.presentation.packages.sprhgf recoveredValue43 = recoveredValue42;
            com.spire.presentation.packages.sprhgf recoveredValue44 = ((com.spire.presentation.packages.sprhm)(recoveredValue39)).spr_u215C_((com.spire.presentation.packages.sprhgf)(recoveredValue16));
            com.spire.presentation.packages.sprhgf recoveredValue45 = recoveredValue44;
            ((com.spire.presentation.packages.sprhgf)(recoveredValue44)).spr_u2520__u2020_((int)(recoveredValue5));
            com.spire.presentation.packages.sprhgf recoveredValue46 = ((com.spire.presentation.packages.sprhm)(recoveredValue36)).spr_u215C_((com.spire.presentation.packages.sprhgf)(recoveredValue44));
            com.spire.presentation.packages.sprhgf recoveredValue47 = recoveredValue46;
            com.spire.presentation.packages.sprhgf recoveredValue48 = recoveredValue43;
            ((com.spire.presentation.packages.sprhgf)(recoveredValue48)).spr_u2591__u222E_((com.spire.presentation.packages.sprhgf)(recoveredValue47));
            ((com.spire.presentation.packages.sprhgf)(recoveredValue14)).spr_u322D__u20DF__u222D_((com.spire.presentation.packages.sprhgf)(recoveredValue48));
            com.spire.presentation.packages.sprnze recoveredValue49 = ((com.spire.presentation.packages.sprdaf)(recoveredValue9)).spr_u2030__u2042_((int)(recoveredValue17));
            com.spire.presentation.packages.sprhgf recoveredValue50 = ((com.spire.presentation.packages.sprnze)(recoveredValue49)).spr_u2026_;
            java.lang.Object recoveredValue51 = ((com.spire.presentation.packages.sprhgf)(recoveredValue50)).clone();
            com.spire.presentation.packages.sprhgf recoveredValue52 = (com.spire.presentation.packages.sprhgf)((java.lang.Object)(recoveredValue51));
            com.spire.presentation.packages.sprhgf recoveredValue53 = recoveredValue52;
            if (recoveredValue17 <= 1) {
               com.spire.presentation.packages.sprhgf recoveredValue54 = ((com.spire.presentation.packages.sprngf)(recoveredValue11)).spr_u2031_;
               ((com.spire.presentation.packages.sprhgf)(recoveredValue53)).spr_u2591__u222E_((com.spire.presentation.packages.sprhgf)(recoveredValue54));
               int recoveredValue55 = recoveredValue17 + (-1);
               com.spire.presentation.packages.sprhgf recoveredValue56 = ((com.spire.presentation.packages.sprhgf)(recoveredValue48)).spr_u222E__uFEFF__u2014_((com.spire.presentation.packages.sprhgf)(recoveredValue53), (int)(recoveredValue5));
               com.spire.presentation.packages.sprhgf recoveredValue57 = recoveredValue56;
               com.spire.presentation.packages.sprhgf recoveredValue58 = (com.spire.presentation.packages.sprhgf)(recoveredValue57);
               int recoveredValue59 = (int)(recoveredValue55);
               int recoveredValue60 = (int)(recoveredValue55);
               recoveredValue16 = recoveredValue58;
               recoveredValue17 = recoveredValue59;
               recoveredValue18 = recoveredValue60;
               continue looprecoveredValue19;
            } else {
               int recoveredValue61 = (recoveredValue17 - 1);
               com.spire.presentation.packages.sprnze recoveredValue62 = ((com.spire.presentation.packages.sprdaf)(recoveredValue9)).spr_u2030__u2042_((int)(recoveredValue61));
               com.spire.presentation.packages.sprhgf recoveredValue63 = ((com.spire.presentation.packages.sprnze)(recoveredValue62)).spr_u2026_;
               ((com.spire.presentation.packages.sprhgf)(recoveredValue53)).spr_u2591__u222E_((com.spire.presentation.packages.sprhgf)(recoveredValue63));
               int recoveredValue64 = recoveredValue17 + (-1);
               com.spire.presentation.packages.sprhgf recoveredValue65 = ((com.spire.presentation.packages.sprhgf)(recoveredValue48)).spr_u222E__uFEFF__u2014_((com.spire.presentation.packages.sprhgf)(recoveredValue53), (int)(recoveredValue5));
               com.spire.presentation.packages.sprhgf recoveredValue66 = recoveredValue65;
               com.spire.presentation.packages.sprhgf recoveredValue67 = (com.spire.presentation.packages.sprhgf)(recoveredValue66);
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
