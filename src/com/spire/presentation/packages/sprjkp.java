package com.spire.presentation.packages;

@sprtea
public class sprjkp extends spreen {
   private spralq spr_u00A9_ = new spralq(10);
   private long spr_u2019_;
   private int spr_u00B6_;
   private long spr_u201C_;
   private spreen spr_u2018_;
   private long spr_u2020_;
   private long spr_u2026_;
   private static final int spr_u203C_ = 10;
   private sprmcp spr_u201D_;
   private int spr_u2031_ = Integer.MIN_VALUE;

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) {
      int k = sprrgga.spr_u2042__u2022_/* $VF was: spr⁂• */(sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(j, (int)(this.spr_u2019_ - this.spr_u2020_)), 0);
      long l = 0L;
      int i1 = i;

      for (int l1 = k; l1 > l; l1 = k) {
         byte[] abyte1 = this.spr_u2102__u251F_/* $VF was: sprℂ┟ */((int)this.spr_u2020_);
         int j1 = (int)this.spr_u2020_ % this.spr_u00B6_;
         long k1 = sprrgga.spr_u25A6__u2042__uFEFF__u2014_/* $VF was: spr▦⁂﻿— */(this.spr_u00B6_ - j1, j - l);
         System.arraycopy(abyte1, j1, abyte, i1, (int)k1);
         this.spr_u2020_ += k1;
         l += k1;
         i1 += (int)k1;
      }

      return (int)l;
   }

   @Override
   public int spr_u2501__u00A9_/* $VF was: spr━© */() {
      byte[] abyte1 = new byte[1];
      boolean flag = true;
      byte[] abyte = abyte1;
      return this.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, 1) == 0 ? -1 : abyte[0] & 0xFF;
   }

   @Override
   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      throw new UnsupportedOperationException();
   }

   @sprtea
   public sprjkp(spreen spreen, sprmcp sprmcp, long i, int j, int k) {
      this.spr_u201C_ = 0L;
      this.spr_u201D_ = sprmcp;
      this.spr_u2019_ = j;
      this.spr_u2026_ = i;
      this.spr_u2018_ = spreen;
      this.spr_u00B6_ = k;
      this.spr_u2020_ = 0L;
   }

   @Override
   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return true;
   }

   @Override
   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      this.spr_u2020_ = i;
   }

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      throw new UnsupportedOperationException();
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u2019_;
   }

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      throw new UnsupportedOperationException();
   }

   @Override
   public long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      sprjkp sprjkp;
      switch (j) {
         case 0:
            sprjkp = this;


            this.spr_u2020_ = i;
            break;
         case 1:
            sprjkp = this;
            this.spr_u2020_ += i;
            break;
         case 2:
            this.spr_u2020_ = this.spr_u2019_ - i;
         default:
            sprjkp = this;
      }

      return sprjkp.spr_u2020_;
   }

   @Override
   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      return true;
   }

   @Override
   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      return false;
   }

   @Override
   public void spr_u00AE__u2503_/* $VF was: spr®┃ */(byte i) {
      throw new UnsupportedOperationException(sprfql.spr_u2156__u201C_/* $VF was: spr⅖“ */("ndPb\\T@b\\>[oMs\u0019`XzLs\u0010"));
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      throw new UnsupportedOperationException(sprfql.spr_u2156__u201C_/* $VF was: spr⅖“ */("zzVe\\>\u0010"));
   }

   private byte[] spr_u2102__u251F_(long arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprjkp)(this)).spr_u00B6_;
      long recoveredValue1 = (long)(recoveredValue0);
      long recoveredValue2 = (arg0 / recoveredValue1);
      int recoveredValue3 = ((com.spire.presentation.packages.sprjkp)(this)).spr_u00B6_;
      long recoveredValue4 = (long)(recoveredValue3);
      long recoveredValue5 = (recoveredValue2 * recoveredValue4);
      long recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.spralq recoveredValue7 = ((com.spire.presentation.packages.sprjkp)(this)).spr_u00A9_;
      java.lang.Long recoveredValue8 = java.lang.Long.valueOf((long)(recoveredValue6));
      java.lang.Object recoveredValue9 = ((com.spire.presentation.packages.spralq)(recoveredValue7)).get((java.lang.Object)(recoveredValue8));
      byte[] recoveredValue10 = (byte[])((java.lang.Object)(recoveredValue9));
      byte[] recoveredValue11 = (byte[])((java.lang.Object)(recoveredValue10));
      byte[] recoveredValue12 = recoveredValue11;
      if (!(recoveredValue11 == null)) {
         return (byte[])(recoveredValue12);
      }
      long recoveredValue13 = ((com.spire.presentation.packages.sprjkp)(this)).spr_u2020_;
      int recoveredValue14 = (int)(recoveredValue13);
      int recoveredValue15 = ((com.spire.presentation.packages.sprjkp)(this)).spr_u00B6_;
      int recoveredValue16 = (recoveredValue14 / recoveredValue15);
      int recoveredValue17 = recoveredValue16;
      int recoveredValue18 = (recoveredValue16 - 1);
      int recoveredValue19 = ((com.spire.presentation.packages.sprjkp)(this)).spr_u2031_;
      if (recoveredValue18 != recoveredValue19) {
         long recoveredValue20 = ((com.spire.presentation.packages.sprjkp)(this)).spr_u2026_;
         long recoveredValue21 = recoveredValue20;
         int recoveredValue22 = 0;
         long recoveredValue23 = (long)(recoveredValue21);
         int recoveredValue24 = (int)(recoveredValue22);
         int recoveredValue25 = (int)(0);
         looprecoveredValue26: while (true) {
            if (recoveredValue25 >= recoveredValue17) {
               ((com.spire.presentation.packages.sprjkp)(this)).spr_u2031_ = recoveredValue17;
               ((com.spire.presentation.packages.sprjkp)(this)).spr_u201C_ = recoveredValue23;
               byte[] recoveredValue27 = this.spr_u215C__u2526_((long)(recoveredValue6), (long)(recoveredValue23));
               byte[] recoveredValue28 = recoveredValue27;
               return (byte[])(recoveredValue27);
            } else {
               boolean recoveredValue29 = com.spire.presentation.packages.sprjkp.spr_u2524__u251F_((long)(recoveredValue23));
               if (!((recoveredValue29 ? 1 : 0) == 0)) {
                  java.lang.IllegalStateException recoveredValue33 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprvuca.spr_u2156__u201C_((java.lang.String)(("Z.n\"c%/4``}%n$/\"j9`5a$/3{2j!bn"))))));
                  throw recoveredValue33;
               }
               com.spire.presentation.packages.sprmcp recoveredValue34 = ((com.spire.presentation.packages.sprjkp)(this)).spr_u201D_;
               int recoveredValue35 = recoveredValue24 + (1);
               long recoveredValue36 = ((com.spire.presentation.packages.sprmcp)(recoveredValue34)).spr_u251D__u251E_((long)(recoveredValue23));
               long recoveredValue37 = recoveredValue36;
               long recoveredValue38 = (long)(recoveredValue37);
               int recoveredValue39 = (int)(recoveredValue35);
               int recoveredValue40 = (int)(recoveredValue35);
               recoveredValue23 = recoveredValue38;
               recoveredValue24 = recoveredValue39;
               recoveredValue25 = recoveredValue40;
               continue looprecoveredValue26;
            }
         }
      } else {
         com.spire.presentation.packages.sprmcp recoveredValue41 = ((com.spire.presentation.packages.sprjkp)(this)).spr_u201D_;
         long recoveredValue42 = ((com.spire.presentation.packages.sprjkp)(this)).spr_u201C_;
         long recoveredValue43 = ((com.spire.presentation.packages.sprmcp)(recoveredValue41)).spr_u251D__u251E_((long)(recoveredValue42));
         long recoveredValue44 = recoveredValue43;
         ((com.spire.presentation.packages.sprjkp)(this)).spr_u2031_ = recoveredValue17;
         ((com.spire.presentation.packages.sprjkp)(this)).spr_u201C_ = recoveredValue44;
         byte[] recoveredValue45 = this.spr_u215C__u2526_((long)(recoveredValue6), (long)(recoveredValue44));
         byte[] recoveredValue46 = recoveredValue45;
         return (byte[])(recoveredValue45);
      }
   }

   private byte[] spr_u215C__u2526_(long arg0, long arg1) {
      com.spire.presentation.packages.sprujo recoveredValue2 = new com.spire.presentation.packages.sprujo((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprjkp)(this)).spr_u2018_)));
      com.spire.presentation.packages.spreen recoveredValue3 = ((com.spire.presentation.packages.sprjkp)(this)).spr_u2018_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprjkp)(this)).spr_u00B6_;
      long recoveredValue5 = com.spire.presentation.packages.sprvcp.spr_u232B__u2527_((long)(arg1), (int)(recoveredValue4));
      ((com.spire.presentation.packages.spreen)(recoveredValue3)).spr_u25CF__u2501_((long)(recoveredValue5));
      int recoveredValue6 = ((com.spire.presentation.packages.sprjkp)(this)).spr_u00B6_;
      byte[] recoveredValue7 = ((com.spire.presentation.packages.sprujo)(recoveredValue2)).spr_u2046__u2514_((int)(recoveredValue6));
      byte[] recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.spralq recoveredValue9 = ((com.spire.presentation.packages.sprjkp)(this)).spr_u00A9_;
      int recoveredValue10 = ((com.spire.presentation.packages.spralq)(recoveredValue9)).size();
      if (recoveredValue10 <= 10) {
         com.spire.presentation.packages.spralq recoveredValue11 = ((com.spire.presentation.packages.sprjkp)(this)).spr_u00A9_;
         java.lang.Long recoveredValue12 = java.lang.Long.valueOf((long)(arg0));
         ((com.spire.presentation.packages.spralq)(recoveredValue11)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue12), (java.lang.Object)(recoveredValue8));
         return (byte[])(recoveredValue8);
      } else {
         com.spire.presentation.packages.spralq recoveredValue13 = ((com.spire.presentation.packages.sprjkp)(this)).spr_u00A9_;
         int recoveredValue14 = ((com.spire.presentation.packages.spralq)(recoveredValue13)).size();
         long[] recoveredValue15 = new long[recoveredValue14];
         long[] recoveredValue16 = recoveredValue15;
         com.spire.presentation.packages.spralq recoveredValue17 = ((com.spire.presentation.packages.sprjkp)(this)).spr_u00A9_;
         com.spire.presentation.packages.sprww recoveredValue18 = ((com.spire.presentation.packages.spralq)(recoveredValue17)).spr_u257C__u00AC_();
         com.spire.presentation.packages.sprvvja recoveredValue19 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue16));
         ((com.spire.presentation.packages.sprww)(recoveredValue18)).copyTo((com.spire.presentation.packages.sprvvja)(recoveredValue19), (int)(0));
         com.spire.presentation.packages.spralq recoveredValue20 = ((com.spire.presentation.packages.sprjkp)(this)).spr_u00A9_;
         long recoveredValue21 = recoveredValue16[0];
         java.lang.Long recoveredValue22 = java.lang.Long.valueOf((long)(recoveredValue21));
         java.lang.Object recoveredValue23 = ((com.spire.presentation.packages.spralq)(recoveredValue20)).remove((java.lang.Object)(recoveredValue22));
         com.spire.presentation.packages.spralq recoveredValue24 = ((com.spire.presentation.packages.sprjkp)(this)).spr_u00A9_;
         java.lang.Long recoveredValue25 = java.lang.Long.valueOf((long)(arg0));
         ((com.spire.presentation.packages.spralq)(recoveredValue24)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue25), (java.lang.Object)(recoveredValue8));
         return (byte[])(recoveredValue8);
      }
   }

   private static boolean spr_u2524__u251F_(long arg0) {
      int recoveredValue0 = (arg0 > 4294967294L ? 1 : arg0 == 4294967294L ? 0 : -1);
      if (recoveredValue0 == 0) {
         return ((1 & 1) != 0);
      } else {
         int recoveredValue1 = (arg0 > 4294967295L ? 1 : arg0 == 4294967295L ? 0 : -1);
         if (recoveredValue1 != 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }
}
