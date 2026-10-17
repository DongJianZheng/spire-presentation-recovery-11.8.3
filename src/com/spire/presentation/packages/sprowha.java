package com.spire.presentation.packages;

public class sprowha extends sprwzha {
   private long[] spr_u201C_;
   private long[] spr_u2018_;
   private sprvfha spr_u2020_;
   private static final int spr_u2026_ = 64;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public byte[] spr_u2524__u215B_/* $VF was: spr┤⅛ */() {
      byte[] abyte1 = new byte[32];
      byte b0 = 1;
      byte[] abyte = abyte1;
      int k = 0;
      this.spr_u2102__u222C__uFEFF__u2014_/* $VF was: sprℂ∬﻿— */(this.spr_u2031_, 0, this.spr_u201D_);

      int j;
      for (int i = 0; k < 8; k = ++i) {
         for (int l = j = 0; l < 4; l = j) {
            int i1 = i * 4 + j;
            b0 = (byte)((this.spr_u2018_[i] & 4294967295L) >> 24 - j * 8);
            j++;
            abyte[i1] = b0;
         }
      }

      this.spr_u203C_ = 0;
      return abyte;
   }

   public void spr_u2120__u222B__uFEFF__u2014_/* $VF was: spr℠∫﻿— */(sprvfha sprvfha, byte[] abyte, int i) {
      int i2 = i;
      sprvfha sprvfhax = sprvfha.spr_u2555__u21A0__uFEFF__u2014_/* $VF was: spr╕↠﻿— */(sprvfha, 56);
      i++;
      abyte[i2] = sprvfhax.byteValue();
      int l1 = i;
      sprvfha sprvfhaxx = sprvfha.spr_u2555__u21A0__uFEFF__u2014_/* $VF was: spr╕↠﻿— */(sprvfha, 48);
      i++;
      abyte[l1] = sprvfhaxx.byteValue();
      int k1 = i;
      sprvfha sprvfhaxxx = sprvfha.spr_u2555__u21A0__uFEFF__u2014_/* $VF was: spr╕↠﻿— */(sprvfha, 40);
      i++;
      abyte[k1] = sprvfhaxxx.byteValue();
      int j1 = i;
      sprvfha sprvfhaxxxx = sprvfha.spr_u2555__u21A0__uFEFF__u2014_/* $VF was: spr╕↠﻿— */(sprvfha, 32);
      i++;
      abyte[j1] = sprvfhaxxxx.byteValue();
      int i1 = i;
      sprvfha sprvfhaxxxxx = sprvfha.spr_u2555__u21A0__uFEFF__u2014_/* $VF was: spr╕↠﻿— */(sprvfha, 24);
      i++;
      abyte[i1] = sprvfhaxxxxx.byteValue();
      int l = i;
      sprvfha sprvfhaxxxxxx = sprvfha.spr_u2555__u21A0__uFEFF__u2014_/* $VF was: spr╕↠﻿— */(sprvfha, 16);
      i++;
      abyte[l] = sprvfhaxxxxxx.byteValue();
      int k = i;
      sprvfha sprvfhaxxxxxxx = sprvfha.spr_u2555__u21A0__uFEFF__u2014_/* $VF was: spr╕↠﻿— */(sprvfha, 8);
      i++;
      abyte[k] = sprvfhaxxxxxxx.byteValue();
      int j = i;
      byte b0 = sprvfha.byteValue();
      i++;
      abyte[j] = b0;
   }

   public sprowha() {
      long[] along1 = new long[8];
      boolean flag2 = true;
      this.spr_u2018_ = along1;
      byte[] abyte = new byte[64];
      boolean flag1 = true;
      this.spr_u2031_ = abyte;
      long[] along = new long[64];
      boolean flag = true;
      this.spr_u201C_ = along;
      this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
   }

   @Override
   public void spr_u250A__u2018_/* $VF was: spr┊‘ */() {
      this.spr_u2020_ = new sprvfha("0");
      this.spr_u201D_ = 0;
      this.spr_u2018_[0] = 1779033703L;
      this.spr_u2018_[1] = 3144134277L;
      this.spr_u2018_[2] = 1013904242L;
      this.spr_u2018_[3] = 2773480762L;
      this.spr_u2018_[4] = 1359893119L;
      this.spr_u2018_[5] = 2600822924L;
      this.spr_u2018_[6] = 528734635L;
      this.spr_u2018_[7] = 1541459225L;
   }

   @Override
   public void spr_u2504__u215C_/* $VF was: spr┄⅜ */(byte[] abyte, int i, int j) {
      this.spr_u203C_ = 1;
      if (this.spr_u201D_ != 0) {
         if (j < 64 - this.spr_u201D_) {
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), this.spr_u201D_, j);
            this.spr_u201D_ += j;
            return;
         }

         int k = 64 - this.spr_u201D_;
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), this.spr_u201D_, k);
         this.spr_u2327__u21A1_/* $VF was: spr⌧↡ */(this.spr_u2031_, 0);
         this.spr_u201D_ = 0;
         i += k;
         j -= k;
      }

      byte b0;
      for (byte b1 = b0 = 0; b1 < j - j % 64; b1 = b0) {
         byte b2 = b0;
         b0 += 64;
         this.spr_u2327__u21A1_/* $VF was: spr⌧↡ */(abyte, i + b2);
      }

      if (j % 64 != 0) {
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), j - j % 64 + i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, j % 64
         );
         this.spr_u201D_ = j % 64;
      }
   }

   private void spr_u2327__u21A1_(byte[] arg0, int arg1) {
      long[] var24 = sprzuha.spr_u201D_;
      long[] var25 = this.spr_u201C_;
      this.spr_u2020_ = sprvfha.spr_u252C__u21AE__uFEFF__u2014_(this.spr_u2020_, new sprvfha(String.valueOf(64)));

      int var23;
      for(int var10000 = var23 = 0; var10000 < 16; var10000 = var23) {
         int var10001 = var23;
         long var10002 = (long)((arg0[arg1 + 4 * var23] & 255) << 24 | (arg0[arg1 + 4 * var23 + 1] & 255) << 16 | (arg0[arg1 + 4 * var23 + 2] & 255) << 8 | arg0[arg1 + 4 * var23 + 3] & 255);
         ++var23;
         var25[var10001] = var10002;
      }

      for(int var32 = var23 = 16; var32 < 64; var32 = var23) {
         long var19;
         var19 = (((var19 = var25[var23 - 15]) & 4294967295L) >> 7 | var19 << 25 & 4294967295L) ^ ((var19 & 4294967295L) >> 18 | var19 << 14 & 4294967295L) ^ (var19 & 4294967295L) >> 3;
         long var21;
         var21 = (((var21 = var25[var23 - 2]) & 4294967295L) >> 17 | var21 << 15 & 4294967295L) ^ ((var21 & 4294967295L) >> 19 | var21 << 13 & 4294967295L) ^ (var21 & 4294967295L) >> 10;
         int var35 = var23;
         long var36 = (var21 & 4294967295L) + (var25[var23 - 7] & 4294967295L) + (var19 & 4294967295L) + (var25[var23 - 16] & 4294967295L);
         ++var23;
         var25[var35] = var36;
      }

      long var3 = this.spr_u2018_[0];
      long var5 = this.spr_u2018_[1];
      long var7 = this.spr_u2018_[2];
      long var9 = this.spr_u2018_[3];
      long var11 = this.spr_u2018_[4];
      long var13 = this.spr_u2018_[5];
      long var15 = this.spr_u2018_[6];
      long var17 = this.spr_u2018_[7];

      for(int var33 = var23 = 0; var33 < 64; var33 = var23) {
         long var27 = (var17 & 4294967295L) + (((var11 & 4294967295L) >> 6 | var11 << 26 & 4294967295L) ^ ((var11 & 4294967295L) >> 11 | var11 << 21 & 4294967295L) ^ ((var11 & 4294967295L) >> 25 | var11 << 7 & 4294967295L)) + (var11 & 4294967295L & var13 & 4294967295L ^ ~(var11 & 4294967295L) & var15 & 4294967295L) + (var24[var23] & 4294967295L) + (var25[var23] & 4294967295L);
         long var29 = ((((var3 & 4294967295L) >> 2 | var3 << 30 & 4294967295L) ^ ((var3 & 4294967295L) >> 13 | var3 << 19 & 4294967295L) ^ ((var3 & 4294967295L) >> 22 | var3 << 10 & 4294967295L)) & 4294967295L) + (var3 & 4294967295L & var5 & 4294967295L ^ var3 & 4294967295L & var7 & 4294967295L ^ var5 & 4294967295L & var7 & 4294967295L);
         var17 = var15;
         var15 = var13;
         var13 = var11;
         var11 = (var9 & 4294967295L) + (var27 & 4294967295L);
         var9 = var7;
         var7 = var5;
         var5 = var3;
         long var34 = var27 & 4294967295L;
         ++var23;
         var3 = var34 + (var29 & 4294967295L);
      }

      this.spr_u2018_[0] = (this.spr_u2018_[0] & 4294967295L) + (var3 & 4294967295L);
      this.spr_u2018_[1] = (this.spr_u2018_[1] & 4294967295L) + (var5 & 4294967295L);
      this.spr_u2018_[2] = (this.spr_u2018_[2] & 4294967295L) + (var7 & 4294967295L);
      this.spr_u2018_[3] = (this.spr_u2018_[3] & 4294967295L) + (var9 & 4294967295L);
      this.spr_u2018_[4] = (this.spr_u2018_[4] & 4294967295L) + (var11 & 4294967295L);
      this.spr_u2018_[5] = (this.spr_u2018_[5] & 4294967295L) + (var13 & 4294967295L);
      this.spr_u2018_[6] = (this.spr_u2018_[6] & 4294967295L) + (var15 & 4294967295L);
      this.spr_u2018_[7] = (this.spr_u2018_[7] & 4294967295L) + (var17 & 4294967295L);
   }

   private void spr_u2102__u222C__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) {
      com.spire.presentation.packages.sprvfha recoveredValue0 = ((com.spire.presentation.packages.sprowha)(this)).spr_u2020_;
      com.spire.presentation.packages.sprvfha recoveredValue3 = new com.spire.presentation.packages.sprvfha((java.lang.String)((java.lang.String.valueOf((int)(arg2)))));
      com.spire.presentation.packages.sprvfha recoveredValue4 = com.spire.presentation.packages.sprvfha.spr_u252C__u21AE__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue0), (com.spire.presentation.packages.sprvfha)(recoveredValue3));
      com.spire.presentation.packages.sprvfha recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprvfha recoveredValue8 = new com.spire.presentation.packages.sprvfha((java.lang.String)((java.lang.String.valueOf((int)(64)))));
      com.spire.presentation.packages.sprvfha recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprvfha recoveredValue10 = com.spire.presentation.packages.sprvfha.spr_u2023__u21C6__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue5), (com.spire.presentation.packages.sprvfha)(recoveredValue9));
      java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprvfha)(recoveredValue10)).toString();
      java.lang.Float recoveredValue12 = java.lang.Float.valueOf((java.lang.String)(recoveredValue11));
      int recoveredValue13 = ((java.lang.Float)(recoveredValue12)).intValue();
      java.lang.Integer recoveredValue14 = java.lang.Integer.valueOf((int)(recoveredValue13));
      java.lang.Integer recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.sprvfha recoveredValue18 = new com.spire.presentation.packages.sprvfha((java.lang.String)((((java.lang.Integer)(recoveredValue15)).toString())));
      com.spire.presentation.packages.sprvfha recoveredValue19 = recoveredValue18;
      com.spire.presentation.packages.sprvfha recoveredValue20 = com.spire.presentation.packages.sprvfha.spr_u2585__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue9), (com.spire.presentation.packages.sprvfha)(recoveredValue19));
      com.spire.presentation.packages.sprvfha recoveredValue21 = com.spire.presentation.packages.sprvfha.spr_u322B__u20E1__u21AE__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue5), (com.spire.presentation.packages.sprvfha)(recoveredValue20));
      com.spire.presentation.packages.sprvfha recoveredValue22 = recoveredValue21;
      java.lang.String recoveredValue23 = ((com.spire.presentation.packages.sprvfha)(recoveredValue22)).toString();
      int recoveredValue24 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue23));
      int recoveredValue25 = (56 - recoveredValue24);
      int recoveredValue26 = recoveredValue25;
      if (recoveredValue25 >= 1) {
         int recoveredValue27 = (arg2 + recoveredValue26);
         int recoveredValue28 = (recoveredValue27 + 8);
         byte[] recoveredValue29 = new byte[recoveredValue28];
         byte[] recoveredValue30 = recoveredValue29;
         int recoveredValue31 = 0;
         int recoveredValue32 = (int)(recoveredValue31);
         int recoveredValue33 = (int)(0);
         looprecoveredValue34: while (true) {
            if (recoveredValue33 >= arg2) {
               recoveredValue30[arg2] = (byte)(-128);
               int recoveredValue35 = (arg2 + 1);
               int recoveredValue36 = recoveredValue35;
               int recoveredValue37 = (int)(recoveredValue36);
               int recoveredValue38 = (int)(recoveredValue35);
               looprecoveredValue39: while (true) {
                  int recoveredValue40 = (arg2 + recoveredValue26);
                  if (recoveredValue38 >= recoveredValue40) {
                     com.spire.presentation.packages.sprvfha recoveredValue41 = com.spire.presentation.packages.sprvfha.spr_u2591__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue5), (int)(3));
                     com.spire.presentation.packages.sprvfha recoveredValue42 = recoveredValue41;
                     int recoveredValue43 = (arg2 + recoveredValue26);
                     ((com.spire.presentation.packages.sprowha)(this)).spr_u2120__u222B__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue42), (byte[])(recoveredValue30), (int)(recoveredValue43));
                     this.spr_u2327__u21A1_((byte[])(recoveredValue30), (int)(0));
                     int recoveredValue44 = (arg2 + recoveredValue26);
                     int recoveredValue45 = (recoveredValue44 + 8);
                     if (recoveredValue45 != 128) {
                        return;
                     } else {
                        this.spr_u2327__u21A1_((byte[])(recoveredValue30), (int)(64));
                        return;
                     }
                  } else {
                     int recoveredValue46 = recoveredValue37 + (1);
                     recoveredValue30[recoveredValue37] = (byte)(0);
                     int recoveredValue47 = (int)(recoveredValue46);
                     int recoveredValue48 = (int)(recoveredValue46);
                     recoveredValue37 = recoveredValue47;
                     recoveredValue38 = recoveredValue48;
                     continue looprecoveredValue39;
                  }
               }
            } else {
               int recoveredValue49 = (recoveredValue32 + arg1);
               byte recoveredValue50 = arg0[recoveredValue49];
               int recoveredValue51 = recoveredValue32 + (1);
               recoveredValue30[recoveredValue32] = recoveredValue50;
               int recoveredValue52 = (int)(recoveredValue51);
               int recoveredValue53 = (int)(recoveredValue51);
               recoveredValue32 = recoveredValue52;
               recoveredValue33 = recoveredValue53;
               continue looprecoveredValue34;
            }
         }
      } else {
         int recoveredValue54 = recoveredValue26 + (64);
         int recoveredValue55 = (arg2 + recoveredValue54);
         int recoveredValue56 = (recoveredValue55 + 8);
         byte[] recoveredValue57 = new byte[recoveredValue56];
         byte[] recoveredValue58 = recoveredValue57;
         int recoveredValue59 = 0;
         int recoveredValue60 = (int)(recoveredValue59);
         int recoveredValue61 = (int)(0);
         looprecoveredValue62: while (true) {
            if (recoveredValue61 >= arg2) {
               recoveredValue58[arg2] = (byte)(-128);
               int recoveredValue63 = (arg2 + 1);
               int recoveredValue64 = recoveredValue63;
               int recoveredValue65 = (int)(recoveredValue64);
               int recoveredValue66 = (int)(recoveredValue63);
               looprecoveredValue67: while (true) {
                  int recoveredValue68 = (arg2 + recoveredValue54);
                  if (recoveredValue66 >= recoveredValue68) {
                     com.spire.presentation.packages.sprvfha recoveredValue69 = com.spire.presentation.packages.sprvfha.spr_u2591__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue5), (int)(3));
                     com.spire.presentation.packages.sprvfha recoveredValue70 = recoveredValue69;
                     int recoveredValue71 = (arg2 + recoveredValue54);
                     ((com.spire.presentation.packages.sprowha)(this)).spr_u2120__u222B__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue70), (byte[])(recoveredValue58), (int)(recoveredValue71));
                     this.spr_u2327__u21A1_((byte[])(recoveredValue58), (int)(0));
                     int recoveredValue72 = (arg2 + recoveredValue54);
                     int recoveredValue73 = (recoveredValue72 + 8);
                     if (recoveredValue73 != 128) {
                        return;
                     } else {
                        this.spr_u2327__u21A1_((byte[])(recoveredValue58), (int)(64));
                        return;
                     }
                  } else {
                     int recoveredValue74 = recoveredValue65 + (1);
                     recoveredValue58[recoveredValue65] = (byte)(0);
                     int recoveredValue75 = (int)(recoveredValue74);
                     int recoveredValue76 = (int)(recoveredValue74);
                     recoveredValue65 = recoveredValue75;
                     recoveredValue66 = recoveredValue76;
                     continue looprecoveredValue67;
                  }
               }
            } else {
               int recoveredValue77 = (recoveredValue60 + arg1);
               byte recoveredValue78 = arg0[recoveredValue77];
               int recoveredValue79 = recoveredValue60 + (1);
               recoveredValue58[recoveredValue60] = recoveredValue78;
               int recoveredValue80 = (int)(recoveredValue79);
               int recoveredValue81 = (int)(recoveredValue79);
               recoveredValue60 = recoveredValue80;
               recoveredValue61 = recoveredValue81;
               continue looprecoveredValue62;
            }
         }
      }
   }
}
