package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class sprgwe extends sprvva {
   private final int spr_u203C_;
   private final boolean spr_u201D_;
   private final byte[] spr_u2031_;

   @Override
   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      return this.spr_u201D_;
   }

   public sprgwe(boolean i, int j, byte[] abyte) {
      this.spr_u201D_ = (boolean)i;
      this.spr_u203C_ = j;
      this.spr_u2031_ = abyte;
   }

   public static sprgwe spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprgwe) {
         return (sprgwe)object;
      }

      if (object instanceof byte[]) {
         try {
            return spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object));
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprqyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZdUiYa\u001cqS%_jRvHwIfH%SgV`_q\u001ccNjQ%^|H`gX\u0006%"))
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprlfk.spr_u2156__u201C_/* $VF was: spr⅖“ */(")M7M3T2\u00033A6F?W|J2\u0003;F(j2P(B2@9\u0019|"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public sprgwe(int i, sprlre sprlre) {
      this.spr_u203C_ = i;
      this.spr_u201D_ = true;
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

      int j;
      for (int k = j = 0; k != sprlre.spr_u2339_/* $VF was: spr⌹ */(); k = ++j) {
         try {
            bytearrayoutputstream.write(((sprkra)sprlre.spr_u2534_/* $VF was: spr┴ */(j)).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         } catch (IOException ioexception) {
            throw new spraqe(
               new StringBuilder().insert(0, sprqyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("QdPcSwQ`X%SgV`_q\u0006%")).append(ioexception).toString(), ioexception
            );
         }
      }

      this.spr_u2031_ = bytearrayoutputstream.toByteArray();
   }

   public sprgwe(int i, byte[] abyte) {
      this(false, i, abyte);
   }

   public sprvva spr_u2514__u2022_/* $VF was: spr└• */() throws IOException {
      return new sprgle(this.spr_u322D__u20DF__u21C6_/* $VF was: spr㈭⃟⇆ */()).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
   }

   public int spr_u2020__u222B_/* $VF was: spr†∫ */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u322D__u20DF__u21C6_/* $VF was: spr㈭⃟⇆ */() {
      return this.spr_u2031_;
   }

   @Override
   public int hashCode() {
      byte b0;
      sprgwe sprgwe;
      if (this.spr_u201D_) {
         b0 = 1;
         sprgwe = this;
      } else {
         b0 = 0;
         sprgwe = this;
      }

      return b0 ^ sprgwe.spr_u203C_ ^ sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      if (!(sprvva instanceof sprgwe)) {
         return false;
      }

      sprgwe sprgwe = (sprgwe)sprvva;
      return this.spr_u201D_ == sprgwe.spr_u201D_ && this.spr_u203C_ == sprgwe.spr_u203C_ && sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sprgwe.spr_u2031_);
   }

   public sprgwe(int i, spra spra) throws IOException {
      this(true, i, spra);
   }

   public sprgwe(boolean i, int j, spra spra) throws IOException {
      sprvva sprvva;
      byte[] abyte = (sprvva = spra.spr_u201C_/* $VF was: spr“ */()).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      this.spr_u201D_ = i || sprvva instanceof sprere || sprvva instanceof sprbne;
      this.spr_u203C_ = j;
      if (i) {
         this.spr_u2031_ = abyte;
      } else {
         int k = this.spr_u2535__u222B_/* $VF was: spr┵∫ */(abyte);
         byte[] abyte2 = new byte[abyte.length - k];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         System.arraycopy(abyte, k, abyte1, 0, abyte1.length);
         this.spr_u2031_ = abyte1;
      }
   }

   public com.spire.presentation.packages.sprvva spr_u2102__u222B_(int arg0) throws java.io.IOException {
      if (!(arg0 < 31)) {
         java.io.IOException recoveredValue3 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprlfk.spr_u2156__u201C_((java.lang.String)(("V2P)S,L.W9G|W=D|M)N>F."))))));
         throw recoveredValue3;
      }
      byte[] recoveredValue4 = ((com.spire.presentation.packages.sprgwe)(this)).spr_u2018_();
      byte[] recoveredValue5 = recoveredValue4;
      byte[] recoveredValue6 = this.spr_u257B__u222B_((int)(arg0), (byte[])(recoveredValue5));
      byte[] recoveredValue7 = recoveredValue6;
      byte recoveredValue8 = recoveredValue5[0];
      int recoveredValue9 = (recoveredValue8 & 32);
      if (recoveredValue9 == 0) {
         com.spire.presentation.packages.sprgle recoveredValue11 = new com.spire.presentation.packages.sprgle((byte[])(recoveredValue7));
         com.spire.presentation.packages.sprvva recoveredValue12 = ((com.spire.presentation.packages.sprgle)(recoveredValue11)).spr_u2500__uFEFF__u2014_();
         return (com.spire.presentation.packages.sprvva)(recoveredValue12);
      } else {
         byte recoveredValue13 = recoveredValue7[0];
         int recoveredValue14 = (recoveredValue13 | 32);
         byte recoveredValue15 = (byte)(recoveredValue14);
         recoveredValue7[0] = recoveredValue15;
         com.spire.presentation.packages.sprgle recoveredValue17 = new com.spire.presentation.packages.sprgle((byte[])(recoveredValue7));
         com.spire.presentation.packages.sprvva recoveredValue18 = ((com.spire.presentation.packages.sprgle)(recoveredValue17)).spr_u2500__uFEFF__u2014_();
         return (com.spire.presentation.packages.sprvva)(recoveredValue18);
      }
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() throws IOException {
      return sprcme.spr_uFEFF__u2014__u222C_/* $VF was: spr﻿—∬ */(this.spr_u203C_) + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(this.spr_u2031_.length) + this.spr_u2031_.length;
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      byte b0 = 64;
      if (this.spr_u201D_) {
         b0 |= 32;
      }

      sprope.spr_u25A6__u222B_/* $VF was: spr▦∫ */(b0, this.spr_u203C_, this.spr_u2031_);
   }

   private int spr_u2535__u222B_(byte[] arg0) {
      byte recoveredValue0 = arg0[1];
      int recoveredValue1 = (recoveredValue0 & 255);
      int recoveredValue2 = recoveredValue1;
      if (!(recoveredValue1 != 128)) {
         return (int)(2);
      }
      if (!(recoveredValue2 <= 127)) {
         int recoveredValue3 = (recoveredValue2 & 127);
         int recoveredValue4 = recoveredValue3;
         if (!(recoveredValue3 <= 4)) {
            java.lang.IllegalStateException recoveredValue13 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlfk.spr_u2156__u201C_((java.lang.String)(("g\u0019q|O9M;W4\u00031L.F|W4B2\u0003h\u0003>Z(F/\u0019|"))))))))).append((int)(recoveredValue4))))).toString())));
            throw recoveredValue13;
         }
         int recoveredValue14 = (recoveredValue4 + 2);
         return (int)(recoveredValue14);
      }
      return (int)(2);
   }

   private byte[] spr_u257B__u222B_(int arg0, byte[] arg1) throws java.io.IOException {
      byte recoveredValue0 = arg1[0];
      int recoveredValue1 = (recoveredValue0 & 31);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 1;
      if (recoveredValue2 != 31) {
         int recoveredValue4 = arg1.length;
         int recoveredValue5 = (recoveredValue4 - recoveredValue3);
         int recoveredValue6 = (recoveredValue5 + 1);
         byte[] recoveredValue7 = new byte[recoveredValue6];
         byte[] recoveredValue8 = recoveredValue7;
         int recoveredValue9 = recoveredValue8.length;
         int recoveredValue10 = (recoveredValue9 - 1);
         java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(recoveredValue3), (java.lang.Object)(recoveredValue8), (int)(1), (int)(recoveredValue10));
         byte recoveredValue11 = (byte)(arg0);
         recoveredValue8[0] = recoveredValue11;
         return (byte[])(recoveredValue8);
      } else {
         int recoveredValue12 = 0;
         byte recoveredValue13 = arg1[recoveredValue3];
         int recoveredValue14 = (recoveredValue13 & 255);
         int recoveredValue15 = recoveredValue3 + (1);
         int recoveredValue16 = recoveredValue14;
         int recoveredValue17 = (recoveredValue14 & 127);
         if (!(recoveredValue17 != 0)) {
            com.spire.presentation.packages.spraqe recoveredValue21 = new com.spire.presentation.packages.spraqe((java.lang.String)((com.spire.presentation.packages.sprqyy.spr_u2156__u201C_((java.lang.String)(("_jNwIuH`X%OqN`]h\u001c(\u001clRs]iUa\u001cmUbT%Hd[%RpQgYw\u001ccSpRa"))))));
            throw recoveredValue21;
         }
         int recoveredValue22 = (int)(recoveredValue12);
         int recoveredValue23 = (int)(recoveredValue15);
         int recoveredValue24 = (int)(recoveredValue16);
         int recoveredValue25 = (int)(recoveredValue16);
         looprecoveredValue26: while (true) {
            if (recoveredValue25 < 0) {
               int recoveredValue27 = (recoveredValue24 & 127);
               int recoveredValue28 = (recoveredValue22 | recoveredValue27);
               int recoveredValue29 = recoveredValue28;
               int recoveredValue30 = arg1.length;
               int recoveredValue31 = (recoveredValue30 - recoveredValue23);
               int recoveredValue32 = (recoveredValue31 + 1);
               byte[] recoveredValue33 = new byte[recoveredValue32];
               byte[] recoveredValue34 = recoveredValue33;
               int recoveredValue35 = recoveredValue34.length;
               int recoveredValue36 = (recoveredValue35 - 1);
               java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(recoveredValue23), (java.lang.Object)(recoveredValue34), (int)(1), (int)(recoveredValue36));
               byte recoveredValue37 = (byte)(arg0);
               recoveredValue34[0] = recoveredValue37;
               return (byte[])(recoveredValue34);
            } else {
               int recoveredValue38 = (recoveredValue24 & 128);
               if (recoveredValue38 == 0) {
                  int recoveredValue39 = (recoveredValue24 & 127);
                  int recoveredValue40 = (recoveredValue22 | recoveredValue39);
                  int recoveredValue41 = recoveredValue40;
                  int recoveredValue42 = arg1.length;
                  int recoveredValue43 = (recoveredValue42 - recoveredValue23);
                  int recoveredValue44 = (recoveredValue43 + 1);
                  byte[] recoveredValue45 = new byte[recoveredValue44];
                  byte[] recoveredValue46 = recoveredValue45;
                  int recoveredValue47 = recoveredValue46.length;
                  int recoveredValue48 = (recoveredValue47 - 1);
                  java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(recoveredValue23), (java.lang.Object)(recoveredValue46), (int)(1), (int)(recoveredValue48));
                  byte recoveredValue49 = (byte)(arg0);
                  recoveredValue46[0] = recoveredValue49;
                  return (byte[])(recoveredValue46);
               } else {
                  int recoveredValue50 = (recoveredValue24 & 127);
                  int recoveredValue51 = (recoveredValue22 | recoveredValue50);
                  int recoveredValue52 = recoveredValue51;
                  int recoveredValue53 = (recoveredValue51 << 7);
                  int recoveredValue54 = recoveredValue53;
                  byte recoveredValue55 = arg1[recoveredValue23];
                  int recoveredValue56 = (recoveredValue55 & 255);
                  int recoveredValue57 = recoveredValue23 + (1);
                  int recoveredValue58 = recoveredValue56;
                  int recoveredValue59 = (int)(recoveredValue54);
                  int recoveredValue60 = (int)(recoveredValue57);
                  int recoveredValue61 = (int)(recoveredValue58);
                  int recoveredValue62 = (int)(recoveredValue56);
                  recoveredValue22 = recoveredValue59;
                  recoveredValue23 = recoveredValue60;
                  recoveredValue24 = recoveredValue61;
                  recoveredValue25 = recoveredValue62;
                  continue looprecoveredValue26;
               }
            }
         }
      }
   }
}
