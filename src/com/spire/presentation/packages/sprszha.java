package com.spire.presentation.packages;

public class sprszha extends sprorha {
   private static final int spr_u201C_ = 1000;
   private int spr_u2018_;
   private byte[] spr_u2020_;
   private int spr_u2026_;
   private byte[] spr_u203C_;
   private int spr_u201D_;
   private sprbjia spr_u2031_;

   public sprszha(String s, int i) {
      this(s, i, 1000);
   }

   public sprszha(String s, byte[] abyte) {
      this(s, abyte, 1000);
   }

   public sprszha(String s, int i, int j) {
      if (s == null) {
         throw new sprkyja("password");
      }

      if (i < 0) {
         throw new sprawja(sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0002z\u0017E\nl\u0006"), sprjjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("n>q1k9cpt1k$'<b>`$o"));
      }

      this.spr_u25A0__u2328_/* $VF was: spr■⌨ */(sprhyda.spr_u244A__u215E_/* $VF was: spr⑊⅞ */(i));
      this.spr_u2517__u2042_/* $VF was: spr┗⁂ */(j);
      this.spr_u2031_ = new sprbjia(sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s));
   }

   public sprszha(String s, byte[] abyte, int i) {
      if (s == null) {
         throw new sprkyja("password");
      }

      this.spr_u25A0__u2328_/* $VF was: spr■⌨ */(abyte);
      this.spr_u2517__u2042_/* $VF was: spr┗⁂ */(i);
      this.spr_u2031_ = new sprbjia(sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s));
   }

   public byte[] spr_u2501__u2031_/* $VF was: spr━‱ */() {
      return (byte[])this.spr_u2020_.clone();
   }

   public int spr_u25A7__u2030_/* $VF was: spr▧‰ */() {
      return this.spr_u2018_;
   }

   @Override
   public byte[] spr_u2587__u201D_/* $VF was: spr▇” */(int i) {
      if (i < 1) {
         throw new sprawja(sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u0001"));
      }

      int j = i / 20;
      if (i % 20 != 0) {
         j++;
      }

      byte[] abyte2 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte2;
      int k = 0;
      if (this.spr_u201D_ > 0) {
         int l;
         int k1 = l = Math.min(20 - this.spr_u201D_, i);
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_), this.spr_u201D_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, l);
         if (k1 >= i) {
            return abyte;
         }

         if ((j - 1) * 20 + l > abyte.length) {
            j--;
         }

         this.spr_u201D_ = 0;
         k = l;
      }

      abyte2 = new byte[this.spr_u2020_.length + 4];
      flag = true;
      byte[] abyte1 = abyte2;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, this.spr_u2020_.length);

      int i1;
      for (int l1 = i1 = 1; l1 <= j; l1 = ++i1) {
         this.spr_u203C_ = this.spr_u2592__u222C__uFEFF__u2014_/* $VF was: spr▒∬﻿— */(abyte1, this.spr_u2018_, ++this.spr_u2026_);
         int j1 = i1 == j ? abyte.length - k : 20;
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_), this.spr_u201D_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), k, j1);
         k += this.spr_u201D_ + j1;
         this.spr_u201D_ = j1 == 20 ? 0 : j1;
      }

      return abyte;
   }

   public void spr_u25A0__u2328_/* $VF was: spr■⌨ */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprjjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003f<s"));
      }

      if (abyte.length < 8) {
         throw new sprquha(sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\u0002z\u00176_6[6\u0001o\u0017s\u0010"));
      }

      this.spr_u2020_ = (byte[])abyte.clone();
   }

   public sprszha(byte[] abyte, byte[] abyte1, int i) {
      if (abyte == null) {
         throw new sprkyja("password");
      }

      this.spr_u25A0__u2328_/* $VF was: spr■⌨ */(abyte1);
      this.spr_u2517__u2042_/* $VF was: spr┗⁂ */(i);
      this.spr_u2031_ = new sprbjia(abyte);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_ = null;
      this.spr_u201D_ = 0;
      this.spr_u2026_ = 0;
   }

   public void spr_u2517__u2042_/* $VF was: spr┗⁂ */(int i) {
      if (i < 1) {
         throw new sprawja("value", sprjjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019s5u1s9h>D?r>sp;p6"));
      }

      this.spr_u2018_ = i;
   }

   private byte[] spr_u2592__u222C__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = (recoveredValue0 - 4);
      int recoveredValue2 = (arg2 >> 24);
      byte recoveredValue3 = (byte)(recoveredValue2);
      arg0[recoveredValue1] = recoveredValue3;
      int recoveredValue4 = arg0.length;
      int recoveredValue5 = (recoveredValue4 - 3);
      int recoveredValue6 = (arg2 >> 16);
      byte recoveredValue7 = (byte)(recoveredValue6);
      arg0[recoveredValue5] = recoveredValue7;
      int recoveredValue8 = arg0.length;
      int recoveredValue9 = (recoveredValue8 - 2);
      int recoveredValue10 = (arg2 >> 8);
      byte recoveredValue11 = (byte)(recoveredValue10);
      arg0[recoveredValue9] = recoveredValue11;
      int recoveredValue12 = arg0.length;
      int recoveredValue13 = (recoveredValue12 - 1);
      byte recoveredValue14 = (byte)(arg2);
      arg0[recoveredValue13] = recoveredValue14;
      com.spire.presentation.packages.sprbjia recoveredValue15 = ((com.spire.presentation.packages.sprszha)(this)).spr_u2031_;
      byte[] recoveredValue16 = ((com.spire.presentation.packages.sprbjia)(recoveredValue15)).spr_u2518__u215C_((byte[])(arg0));
      byte[] recoveredValue17 = recoveredValue16;
      byte[] recoveredValue18 = recoveredValue16;
      int recoveredValue19 = 1;
      byte[] recoveredValue20 = (byte[])(recoveredValue18);
      int recoveredValue21 = (int)(recoveredValue19);
      int recoveredValue22 = (int)(1);
      looprecoveredValue23: while (true) {
         if (recoveredValue22 >= arg1) {
            return (byte[])(recoveredValue17);
         } else {
            com.spire.presentation.packages.sprbjia recoveredValue24 = ((com.spire.presentation.packages.sprszha)(this)).spr_u2031_;
            byte[] recoveredValue25 = ((com.spire.presentation.packages.sprbjia)(recoveredValue24)).spr_u2518__u215C_((byte[])(recoveredValue20));
            byte[] recoveredValue26 = recoveredValue25;
            int recoveredValue27 = 0;
            int recoveredValue28 = (int)(recoveredValue27);
            int recoveredValue29 = (int)(0);
            looprecoveredValue30: while (true) {
               if (recoveredValue29 >= 20) {
                  int recoveredValue31 = recoveredValue21 + (1);
                  byte[] recoveredValue32 = recoveredValue26;
                  byte[] recoveredValue33 = (byte[])(recoveredValue32);
                  int recoveredValue34 = (int)(recoveredValue31);
                  int recoveredValue35 = (int)(recoveredValue31);
                  recoveredValue20 = recoveredValue33;
                  recoveredValue21 = recoveredValue34;
                  recoveredValue22 = recoveredValue35;
                  continue looprecoveredValue23;
               } else {
                  byte recoveredValue36 = recoveredValue17[recoveredValue28];
                  int recoveredValue37 = (recoveredValue36 & 255);
                  byte recoveredValue38 = recoveredValue26[recoveredValue28];
                  int recoveredValue39 = (recoveredValue38 & 255);
                  int recoveredValue40 = (recoveredValue37 ^ recoveredValue39);
                  byte recoveredValue41 = (byte)(recoveredValue40);
                  int recoveredValue42 = recoveredValue28 + (1);
                  recoveredValue17[recoveredValue28] = recoveredValue41;
                  int recoveredValue43 = (int)(recoveredValue42);
                  int recoveredValue44 = (int)(recoveredValue42);
                  recoveredValue28 = recoveredValue43;
                  recoveredValue29 = recoveredValue44;
                  continue looprecoveredValue30;
               }
            }
         }
      }
   }
}
