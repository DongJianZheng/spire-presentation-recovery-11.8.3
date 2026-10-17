package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprpek {
   private final BigInteger[] spr_u2018_;
   private final int spr_u2020_;
   private static final int spr_u2026_ = 10;
   private final int spr_u203C_;
   private final BigInteger spr_u201D_;
   private static final double spr_u2031_ = Math.log(9.223372E18F);

   public sprpek(int i, int j) {
      this.spr_u203C_ = i;
      this.spr_u2020_ = (int)Math.floor(spr_u2031_ / Math.log(i));
      this.spr_u201D_ = BigInteger.valueOf(i).pow(this.spr_u2020_);
      this.spr_u2018_ = this.spr_u2509__u2446_/* $VF was: spr┉⑆ */(j, this.spr_u201D_);
   }

   public BigInteger spr_u2157__u2444_/* $VF was: spr⅗⑄ */(short[] ashort) {
      BigInteger biginteger = sprhdf.spr_u203C_;
      BigInteger biginteger1 = null;
      int i = 0;

      int j;
      int k;
      for (int j1 = k = (j = ashort.length) - this.spr_u2020_; j1 > -this.spr_u2020_; j1 = k -= this.spr_u2020_) {
         int l = this.spr_u2020_;
         if (k < 0) {
            l = this.spr_u2020_ + k;
            k = 0;
         }

         int i1 = Math.min(k + l, j);
         BigInteger biginteger2 = BigInteger.valueOf(this.spr_u2553__u2446_/* $VF was: spr╓⑆ */(k, i1, ashort));
         if (i == 0) {
            biginteger1 = biginteger2;
         } else {
            biginteger = i <= this.spr_u2018_.length ? this.spr_u2018_[i - 1] : biginteger.multiply(this.spr_u201D_);
            biginteger1 = biginteger1.add(biginteger2.multiply(biginteger));
         }

         i++;
      }

      return biginteger1;
   }

   public int spr_u2517__u2446_/* $VF was: spr┗⑆ */() {
      return this.spr_u2020_;
   }

   public int spr_u00A7__u2013_/* $VF was: spr§– */() {
      return this.spr_u203C_;
   }

   public sprpek(int i) {
      this(i, 10);
   }

   public void spr_u2588__u2444_/* $VF was: spr█⑄ */(BigInteger biginteger, int i, short[] ashort) {
      if (biginteger.signum() < 0) {
         throw new IllegalArgumentException();
      }

      int j = i - 1;

      int k;
      do {
         if (biginteger.equals(BigInteger.ZERO)) {
            ashort[j--] = 0;
            k = j;
         } else {
            BigInteger[] abiginteger;
            biginteger = (abiginteger = biginteger.divideAndRemainder(this.spr_u201D_))[0];
            k = j = this.spr_u2444__u2446_/* $VF was: spr⑄⑆ */(abiginteger[1].longValue(), j, ashort);
         }
      } while (k >= 0);

      if (biginteger.signum() != 0) {
         throw new IllegalArgumentException();
      }
   }

   private long spr_u2553__u2446_(int arg0, int arg1, short[] arg2) {
      long recoveredValue0 = 0L;
      int recoveredValue1 = arg0;
      long recoveredValue2 = (long)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(arg0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= arg1) {
            return (long)(recoveredValue2);
         } else {
            int recoveredValue6 = ((com.spire.presentation.packages.sprpek)(this)).spr_u203C_;
            long recoveredValue7 = (long)(recoveredValue6);
            long recoveredValue8 = (recoveredValue2 * recoveredValue7);
            short recoveredValue9 = arg2[recoveredValue3];
            int recoveredValue10 = (recoveredValue9 & 65535);
            int recoveredValue11 = recoveredValue3 + (1);
            long recoveredValue12 = (long)(recoveredValue10);
            long recoveredValue13 = (recoveredValue8 + recoveredValue12);
            long recoveredValue14 = recoveredValue13;
            long recoveredValue15 = (long)(recoveredValue14);
            int recoveredValue16 = (int)(recoveredValue11);
            int recoveredValue17 = (int)(recoveredValue11);
            recoveredValue2 = recoveredValue15;
            recoveredValue3 = recoveredValue16;
            recoveredValue4 = recoveredValue17;
            continue looprecoveredValue5;
         }
      }
   }

   private int spr_u2444__u2446_(long arg0, int arg1, short[] arg2) {
      int recoveredValue0 = 0;
      long recoveredValue1 = (long)(arg0);
      int recoveredValue2 = (int)(arg1);
      int recoveredValue3 = (int)(recoveredValue0);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = ((com.spire.presentation.packages.sprpek)(this)).spr_u2020_;
         if (recoveredValue4 >= recoveredValue6) {
            int recoveredValue7 = (recoveredValue1 > 0L ? 1 : recoveredValue1 == 0L ? 0 : -1);
            if (!(recoveredValue7 == 0)) {
               java.lang.IllegalStateException recoveredValue11 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprqxz.spr_u2156__u201C_((java.lang.String)(("\f.##/+j;%o) $9/=>o.*)&'.&o$:'-/="))))));
               throw recoveredValue11;
            }
            return (int)(recoveredValue2);
         } else {
            if (recoveredValue2 < 0) {
               int recoveredValue12 = (recoveredValue1 > 0L ? 1 : recoveredValue1 == 0L ? 0 : -1);
               if (!(recoveredValue12 == 0)) {
                  java.lang.IllegalStateException recoveredValue16 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprqxz.spr_u2156__u201C_((java.lang.String)(("\f.##/+j;%o) $9/=>o.*)&'.&o$:'-/="))))));
                  throw recoveredValue16;
               }
               return (int)(recoveredValue2);
            } else {
               int recoveredValue17 = (recoveredValue1 > 0L ? 1 : recoveredValue1 == 0L ? 0 : -1);
               if (recoveredValue17 != 0) {
                  int recoveredValue18 = ((com.spire.presentation.packages.sprpek)(this)).spr_u203C_;
                  int recoveredValue19 = recoveredValue2 + (-1);
                  long recoveredValue20 = (long)(recoveredValue18);
                  long recoveredValue21 = (recoveredValue1 % recoveredValue20);
                  int recoveredValue22 = (int)(recoveredValue21);
                  short recoveredValue23 = (short)(recoveredValue22);
                  arg2[recoveredValue2] = recoveredValue23;
                  int recoveredValue24 = ((com.spire.presentation.packages.sprpek)(this)).spr_u203C_;
                  long recoveredValue25 = (long)(recoveredValue24);
                  long recoveredValue26 = (recoveredValue1 / recoveredValue25);
                  long recoveredValue27 = recoveredValue26;
                  int recoveredValue28 = recoveredValue3 + (1);
                  long recoveredValue29 = (long)(recoveredValue27);
                  int recoveredValue30 = (int)(recoveredValue19);
                  int recoveredValue31 = (int)(recoveredValue28);
                  int recoveredValue32 = (int)(recoveredValue28);
                  recoveredValue1 = recoveredValue29;
                  recoveredValue2 = recoveredValue30;
                  recoveredValue3 = recoveredValue31;
                  recoveredValue4 = recoveredValue32;
                  continue looprecoveredValue5;
               } else {
                  int recoveredValue33 = recoveredValue2 + (-1);
                  arg2[recoveredValue2] = (short)(0);
                  int recoveredValue34 = recoveredValue3 + (1);
                  long recoveredValue35 = (long)(recoveredValue1);
                  int recoveredValue36 = (int)(recoveredValue33);
                  int recoveredValue37 = (int)(recoveredValue34);
                  int recoveredValue38 = (int)(recoveredValue34);
                  recoveredValue1 = recoveredValue35;
                  recoveredValue2 = recoveredValue36;
                  recoveredValue3 = recoveredValue37;
                  recoveredValue4 = recoveredValue38;
                  continue looprecoveredValue5;
               }
            }
         }
      }
   }

   private java.math.BigInteger[] spr_u2509__u2446_(int arg0, java.math.BigInteger arg1) {
      java.math.BigInteger[] recoveredValue0 = new java.math.BigInteger[arg0];
      java.math.BigInteger[] recoveredValue1 = recoveredValue0;
      java.math.BigInteger recoveredValue2 = arg1;
      int recoveredValue3 = 0;
      java.math.BigInteger recoveredValue4 = (java.math.BigInteger)(recoveredValue2);
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= arg0) {
            return (java.math.BigInteger[])(recoveredValue1);
         } else {
            int recoveredValue8 = recoveredValue5 + (1);
            ((java.lang.Object[])(recoveredValue1))[recoveredValue5] = recoveredValue4;
            java.math.BigInteger recoveredValue9 = ((java.math.BigInteger)(recoveredValue4)).multiply((java.math.BigInteger)(arg1));
            java.math.BigInteger recoveredValue10 = recoveredValue9;
            java.math.BigInteger recoveredValue11 = (java.math.BigInteger)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue8);
            int recoveredValue13 = (int)(recoveredValue8);
            recoveredValue4 = recoveredValue11;
            recoveredValue5 = recoveredValue12;
            recoveredValue6 = recoveredValue13;
            continue looprecoveredValue7;
         }
      }
   }
}
