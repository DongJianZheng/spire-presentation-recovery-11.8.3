package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Random;

public class sprwkb extends sprwtb {
   public BigInteger spr_u00B6_;
   public BigInteger spr_u201C_;
   public BigInteger spr_u2018_;

   @Override
   public sprwtb spr_u00AE__u2030_/* $VF was: spr®‰ */() {
      return this.spr_u2018_.signum() == 0 ? this : new sprwkb(this.spr_u201C_, this.spr_u00B6_, this.spr_u201C_.subtract(this.spr_u2018_));
   }

   @Override
   public BigInteger spr_u2158__u203C_/* $VF was: spr⅘‼ */() {
      return this.spr_u2018_;
   }

   @Override
   public sprwtb spr_u258D__u203B_/* $VF was: spr▍※ */(sprwtb sprwtb) {
      return new sprwkb(this.spr_u201C_, this.spr_u00B6_, this.spr_u253D__u2030_/* $VF was: spr┽‰ */(this.spr_u2018_, sprwtb.spr_u2158__u203C_/* $VF was: spr⅘‼ */()));
   }

      public com.spire.presentation.packages.sprwtb spr_u25A7__u203B_(com.spire.presentation.packages.sprwtb arg0, com.spire.presentation.packages.sprwtb arg1) {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprwkb)(this)).spr_u2018_;
      java.math.BigInteger recoveredValue1 = recoveredValue0;
      java.math.BigInteger recoveredValue2 = ((com.spire.presentation.packages.sprwtb)(arg0)).spr_u2158__u203C_();
      java.math.BigInteger recoveredValue3 = recoveredValue2;
      java.math.BigInteger recoveredValue4 = ((com.spire.presentation.packages.sprwtb)(arg1)).spr_u2158__u203C_();
      java.math.BigInteger recoveredValue5 = recoveredValue4;
      java.math.BigInteger recoveredValue6 = ((java.math.BigInteger)(recoveredValue1)).multiply((java.math.BigInteger)(recoveredValue1));
      java.math.BigInteger recoveredValue7 = recoveredValue6;
      java.math.BigInteger recoveredValue8 = ((java.math.BigInteger)(recoveredValue3)).multiply((java.math.BigInteger)(recoveredValue5));
      java.math.BigInteger recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprwkb recoveredValue15 = new com.spire.presentation.packages.sprwkb((java.math.BigInteger)((((com.spire.presentation.packages.sprwkb)(this)).spr_u201C_)), (java.math.BigInteger)((((com.spire.presentation.packages.sprwkb)(this)).spr_u00B6_)), (java.math.BigInteger)((((com.spire.presentation.packages.sprwkb)(this)).spr_u21AE__u2030_((java.math.BigInteger)((((java.math.BigInteger)(recoveredValue7)).subtract((java.math.BigInteger)(recoveredValue9))))))));
      return (com.spire.presentation.packages.sprwtb)(recoveredValue15);
   }


   public BigInteger spr_u00AE__u2031_/* $VF was: spr®‱ */(BigInteger biginteger, BigInteger biginteger1) {
      BigInteger biginteger2;
      if ((biginteger2 = biginteger.subtract(biginteger1)).signum() < 0) {
         biginteger2 = biginteger2.add(this.spr_u201C_);
      }

      return biginteger2;
   }

   @Override
   public sprwtb spr_u233A_/* $VF was: spr⌺ */() {
      return new sprwkb(this.spr_u201C_, this.spr_u00B6_, this.spr_u2446__u2030_/* $VF was: spr⑆‰ */(this.spr_u2018_));
   }

   public BigInteger spr_u253D__u2030_/* $VF was: spr┽‰ */(BigInteger biginteger, BigInteger biginteger1) {
      return this.spr_u21AE__u2030_/* $VF was: spr↮‰ */(biginteger.multiply(biginteger1));
   }

   @Override
   public sprwtb spr_u2592__u203C_/* $VF was: spr▒‼ */() {
      BigInteger biginteger;
      if ((biginteger = this.spr_u2018_.add(sprpb.spr_u2020_)).compareTo(this.spr_u201C_) == 0) {
         biginteger = sprpb.spr_u2026_;
      }

      return new sprwkb(this.spr_u201C_, this.spr_u00B6_, biginteger);
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprwkb)) {
         return false;
      }

      sprwkb sprwkb = (sprwkb)object;
      return this.spr_u201C_.equals(sprwkb.spr_u201C_) && this.spr_u2018_.equals(sprwkb.spr_u2018_);
   }

   public BigInteger spr_u2544__u2030_/* $VF was: spr╄‰ */(BigInteger biginteger, BigInteger biginteger1) {
      BigInteger biginteger2;
      if ((biginteger2 = biginteger.add(biginteger1)).compareTo(this.spr_u201C_) >= 0) {
         biginteger2 = biginteger2.subtract(this.spr_u201C_);
      }

      return biginteger2;
   }

   @Override
   public String spr_u2155__u203B_/* $VF was: spr⅕※ */() {
      return sprghha.spr_u2156__u201C_/* $VF was: spr⅖“ */("gi");
   }

   public BigInteger spr_u2514__u2031_/* $VF was: spr└‱ */(BigInteger biginteger) {
      if (biginteger.testBit(0)) {
         biginteger = this.spr_u201C_.add(biginteger);
      }

      return biginteger.shiftRight(1);
   }

   @Override
   public sprwtb spr_u2582__u203B_/* $VF was: spr▂※ */(sprwtb sprwtb) {
      return new sprwkb(this.spr_u201C_, this.spr_u00B6_, this.spr_u253D__u2030_/* $VF was: spr┽‰ */(this.spr_u2018_, this.spr_u2446__u2030_/* $VF was: spr⑆‰ */(sprwtb.spr_u2158__u203C_/* $VF was: spr⅘‼ */())));
   }

   public sprwkb(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) {
      if (biginteger2 != null && biginteger2.signum() >= 0 && biginteger2.compareTo(biginteger) < 0) {
         this.spr_u201C_ = biginteger;
         this.spr_u00B6_ = biginteger1;
         this.spr_u2018_ = biginteger2;
      } else {
         throw new IllegalArgumentException(sprhyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q5_tE`L5@{_tE|M5@{\tSY5O|LyM5LyLxL{]"));
      }
   }

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return this.spr_u201C_.bitLength();
   }

   public BigInteger spr_u215F__u2030_/* $VF was: spr⅟‰ */(BigInteger biginteger) {
      BigInteger biginteger1;
      if ((biginteger1 = biginteger.shiftLeft(1)).compareTo(this.spr_u201C_) >= 0) {
         biginteger1 = biginteger1.subtract(this.spr_u201C_);
      }

      return biginteger1;
   }

      public com.spire.presentation.packages.sprwtb spr_u253E__u203C_(com.spire.presentation.packages.sprwtb arg0, com.spire.presentation.packages.sprwtb arg1, com.spire.presentation.packages.sprwtb arg2) {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprwkb)(this)).spr_u2018_;
      java.math.BigInteger recoveredValue1 = recoveredValue0;
      java.math.BigInteger recoveredValue2 = ((com.spire.presentation.packages.sprwtb)(arg0)).spr_u2158__u203C_();
      java.math.BigInteger recoveredValue3 = recoveredValue2;
      java.math.BigInteger recoveredValue4 = ((com.spire.presentation.packages.sprwtb)(arg1)).spr_u2158__u203C_();
      java.math.BigInteger recoveredValue5 = recoveredValue4;
      java.math.BigInteger recoveredValue6 = ((com.spire.presentation.packages.sprwtb)(arg2)).spr_u2158__u203C_();
      java.math.BigInteger recoveredValue7 = recoveredValue6;
      java.math.BigInteger recoveredValue8 = ((java.math.BigInteger)(recoveredValue1)).multiply((java.math.BigInteger)(recoveredValue3));
      java.math.BigInteger recoveredValue9 = recoveredValue8;
      java.math.BigInteger recoveredValue10 = ((java.math.BigInteger)(recoveredValue5)).multiply((java.math.BigInteger)(recoveredValue7));
      java.math.BigInteger recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprwkb recoveredValue17 = new com.spire.presentation.packages.sprwkb((java.math.BigInteger)((((com.spire.presentation.packages.sprwkb)(this)).spr_u201C_)), (java.math.BigInteger)((((com.spire.presentation.packages.sprwkb)(this)).spr_u00B6_)), (java.math.BigInteger)((((com.spire.presentation.packages.sprwkb)(this)).spr_u21AE__u2030_((java.math.BigInteger)((((java.math.BigInteger)(recoveredValue9)).add((java.math.BigInteger)(recoveredValue11))))))));
      return (com.spire.presentation.packages.sprwtb)(recoveredValue17);
   }


   @Override
   public sprwtb spr_u2525__u203C_/* $VF was: spr┥‼ */(sprwtb sprwtb) {
      return new sprwkb(this.spr_u201C_, this.spr_u00B6_, this.spr_u00AE__u2031_/* $VF was: spr®‱ */(this.spr_u2018_, sprwtb.spr_u2158__u203C_/* $VF was: spr⅘‼ */()));
   }

   /** @deprecated */
   public sprwkb(BigInteger biginteger, BigInteger biginteger1) {
      this(biginteger, spr_u2591__u2030_/* $VF was: spr░‰ */(biginteger), biginteger1);
   }

   @Override
   public int hashCode() {
      return this.spr_u201C_.hashCode() ^ this.spr_u2018_.hashCode();
   }

   @Override
   public sprwtb spr_u2587__u203B_/* $VF was: spr▇※ */(sprwtb sprwtb) {
      return new sprwkb(this.spr_u201C_, this.spr_u00B6_, this.spr_u2544__u2030_/* $VF was: spr╄‰ */(this.spr_u2018_, sprwtb.spr_u2158__u203C_/* $VF was: spr⅘‼ */()));
   }

   @Override
   public sprwtb spr_u2584__u2021_/* $VF was: spr▄‡ */() {
      return new sprwkb(this.spr_u201C_, this.spr_u00B6_, this.spr_u253D__u2030_/* $VF was: spr┽‰ */(this.spr_u2018_, this.spr_u2018_));
   }

      public com.spire.presentation.packages.sprwtb spr_u3020__u203C_(com.spire.presentation.packages.sprwtb arg0, com.spire.presentation.packages.sprwtb arg1) {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprwkb)(this)).spr_u2018_;
      java.math.BigInteger recoveredValue1 = recoveredValue0;
      java.math.BigInteger recoveredValue2 = ((com.spire.presentation.packages.sprwtb)(arg0)).spr_u2158__u203C_();
      java.math.BigInteger recoveredValue3 = recoveredValue2;
      java.math.BigInteger recoveredValue4 = ((com.spire.presentation.packages.sprwtb)(arg1)).spr_u2158__u203C_();
      java.math.BigInteger recoveredValue5 = recoveredValue4;
      java.math.BigInteger recoveredValue6 = ((java.math.BigInteger)(recoveredValue1)).multiply((java.math.BigInteger)(recoveredValue1));
      java.math.BigInteger recoveredValue7 = recoveredValue6;
      java.math.BigInteger recoveredValue8 = ((java.math.BigInteger)(recoveredValue3)).multiply((java.math.BigInteger)(recoveredValue5));
      java.math.BigInteger recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprwkb recoveredValue15 = new com.spire.presentation.packages.sprwkb((java.math.BigInteger)((((com.spire.presentation.packages.sprwkb)(this)).spr_u201C_)), (java.math.BigInteger)((((com.spire.presentation.packages.sprwkb)(this)).spr_u00B6_)), (java.math.BigInteger)((((com.spire.presentation.packages.sprwkb)(this)).spr_u21AE__u2030_((java.math.BigInteger)((((java.math.BigInteger)(recoveredValue7)).add((java.math.BigInteger)(recoveredValue9))))))));
      return (com.spire.presentation.packages.sprwtb)(recoveredValue15);
   }


   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u201C_;
   }

   public BigInteger spr_u2511__u2031_/* $VF was: spr┑‱ */(BigInteger biginteger) {
      if (biginteger.testBit(0)) {
         biginteger = this.spr_u201C_.subtract(biginteger);
      }

      return biginteger.shiftRight(1);
   }

   public static BigInteger spr_u2591__u2030_/* $VF was: spr░‰ */(BigInteger biginteger) {
      int i;
      return (i = biginteger.bitLength()) >= 96 && biginteger.shiftRight(i - 64).longValue() == -1L ? spr_u2020_.shiftLeft(i).subtract(biginteger) : null;
   }

   public BigInteger spr_u21AE__u2030_/* $VF was: spr↮‰ */(BigInteger biginteger) {
      if (this.spr_u00B6_ != null) {
         boolean flag = biginteger.signum() < 0;
         if (flag) {
            biginteger = biginteger.abs();
         }

         int i = this.spr_u201C_.bitLength();
         boolean flag1 = this.spr_u00B6_.equals(sprpb.spr_u2020_);
         BigInteger biginteger3 = biginteger;

         while (biginteger3.bitLength() > i + 1) {
            BigInteger biginteger1;
            BigInteger biginteger2 = biginteger.subtract((biginteger1 = biginteger.shiftRight(i)).shiftLeft(i));
            if (!flag1) {
               biginteger1 = biginteger1.multiply(this.spr_u00B6_);
            }

            biginteger3 = biginteger = biginteger1.add(biginteger2);
         }

         biginteger3 = biginteger;

         while (biginteger3.compareTo(this.spr_u201C_) >= 0) {
            biginteger3 = biginteger = biginteger.subtract(this.spr_u201C_);
         }

         if (flag && biginteger.signum() != 0) {
            biginteger = this.spr_u201C_.subtract(biginteger);
         }
      } else {
         biginteger = biginteger.mod(this.spr_u201C_);
      }

      return biginteger;
   }

   @Override
   public sprwtb spr_u2505__u203C_/* $VF was: spr┅‼ */() {
      if (!this.spr_u21AE_/* $VF was: spr↮ */() && !this.spr_u224C_/* $VF was: spr≌ */()) {
         if (!this.spr_u201C_.testBit(0)) {
            throw new RuntimeException(sprghha.spr_u2156__u201C_/* $VF was: spr⅖“ */("OvU9EvO|\u0001`Dm"));
         }

         if (this.spr_u201C_.testBit(1)) {
            BigInteger biginteger9 = this.spr_u201C_.shiftRight(2).add(sprpb.spr_u2020_);
            return this.spr_u2518__u2030_/* $VF was: spr┘‰ */(new sprwkb(this.spr_u201C_, this.spr_u00B6_, this.spr_u2018_.modPow(biginteger9, this.spr_u201C_)));
         }

         if (this.spr_u201C_.testBit(2)) {
            BigInteger biginteger8;
            BigInteger biginteger10;
            if (this.spr_u253D__u2030_/* $VF was: spr┽‰ */(
                  biginteger10 = this.spr_u253D__u2030_/* $VF was: spr┽‰ */(biginteger8 = this.spr_u2018_.modPow(this.spr_u201C_.shiftRight(3), this.spr_u201C_), this.spr_u2018_), biginteger8
               )
               .equals(sprpb.spr_u2020_)) {
               return this.spr_u2518__u2030_/* $VF was: spr┘‰ */(new sprwkb(this.spr_u201C_, this.spr_u00B6_, biginteger10));
            }

            BigInteger biginteger11 = sprpb.spr_u2031_.modPow(this.spr_u201C_.shiftRight(2), this.spr_u201C_);
            BigInteger biginteger12 = this.spr_u253D__u2030_/* $VF was: spr┽‰ */(biginteger10, biginteger11);
            return this.spr_u2518__u2030_/* $VF was: spr┘‰ */(new sprwkb(this.spr_u201C_, this.spr_u00B6_, biginteger12));
         } else {
            BigInteger biginteger = this.spr_u201C_.shiftRight(1);
            if (!this.spr_u2018_.modPow(biginteger, this.spr_u201C_).equals(sprpb.spr_u2020_)) {
               return null;
            }

            BigInteger biginteger1 = this.spr_u2018_;
            BigInteger biginteger2 = this.spr_u215F__u2030_/* $VF was: spr⅟‰ */(this.spr_u215F__u2030_/* $VF was: spr⅟‰ */(this.spr_u2018_));
            BigInteger biginteger3 = biginteger.add(sprpb.spr_u2020_);
            BigInteger biginteger4 = this.spr_u201C_.subtract(sprpb.spr_u2020_);
            Random random = new Random();

            while (true) {
               BigInteger biginteger7;
               while ((biginteger7 = new BigInteger(this.spr_u201C_.bitLength(), random)).compareTo(this.spr_u201C_) >= 0) {
               }

               if (this.spr_u21AE__u2030_/* $VF was: spr↮‰ */(biginteger7.multiply(biginteger7).subtract(biginteger2)).modPow(biginteger, this.spr_u201C_).equals(biginteger4)) {
                  BigInteger[] abiginteger = this.spr_uFE3C__u2030_/* $VF was: spr︼‰ */(biginteger7, biginteger1, biginteger3);
                  BigInteger biginteger5 = abiginteger[0];
                  BigInteger biginteger6;
                  BigInteger biginteger13 = biginteger6 = abiginteger[1];
                  if (this.spr_u253D__u2030_/* $VF was: spr┽‰ */(biginteger13, biginteger13).equals(biginteger2)) {
                     return new sprwkb(this.spr_u201C_, this.spr_u00B6_, this.spr_u2511__u2031_/* $VF was: spr┑‱ */(biginteger6));
                  }

                  if (!biginteger5.equals(sprpb.spr_u2020_) && !biginteger5.equals(biginteger4)) {
                     return null;
                  }
               }
            }
         }
      } else {
         return this;
      }
   }

   public BigInteger spr_u2446__u2030_/* $VF was: spr⑆‰ */(BigInteger biginteger) {
      int i;
      int j = (i = this.spr_u2588_/* $VF was: spr█ */()) + 31 >> 5;
      int[] aint = sprrpb.spr_u2554__u2042_/* $VF was: spr╔⁂ */(i, this.spr_u201C_);
      int[] aint1 = sprrpb.spr_u2554__u2042_/* $VF was: spr╔⁂ */(i, biginteger);
      int[] aint2 = sprrpb.spr_u25D0__u203C_/* $VF was: spr◐‼ */(j);
      sprfob.spr_u2020__u203C_/* $VF was: spr†‼ */(aint, aint1, aint2);
      return sprrpb.spr_u232D__u203C_/* $VF was: spr⌭‼ */(j, aint2);
   }

      public com.spire.presentation.packages.sprwtb spr_u2504__u203C_(com.spire.presentation.packages.sprwtb arg0, com.spire.presentation.packages.sprwtb arg1, com.spire.presentation.packages.sprwtb arg2) {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprwkb)(this)).spr_u2018_;
      java.math.BigInteger recoveredValue1 = recoveredValue0;
      java.math.BigInteger recoveredValue2 = ((com.spire.presentation.packages.sprwtb)(arg0)).spr_u2158__u203C_();
      java.math.BigInteger recoveredValue3 = recoveredValue2;
      java.math.BigInteger recoveredValue4 = ((com.spire.presentation.packages.sprwtb)(arg1)).spr_u2158__u203C_();
      java.math.BigInteger recoveredValue5 = recoveredValue4;
      java.math.BigInteger recoveredValue6 = ((com.spire.presentation.packages.sprwtb)(arg2)).spr_u2158__u203C_();
      java.math.BigInteger recoveredValue7 = recoveredValue6;
      java.math.BigInteger recoveredValue8 = ((java.math.BigInteger)(recoveredValue1)).multiply((java.math.BigInteger)(recoveredValue3));
      java.math.BigInteger recoveredValue9 = recoveredValue8;
      java.math.BigInteger recoveredValue10 = ((java.math.BigInteger)(recoveredValue5)).multiply((java.math.BigInteger)(recoveredValue7));
      java.math.BigInteger recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprwkb recoveredValue17 = new com.spire.presentation.packages.sprwkb((java.math.BigInteger)((((com.spire.presentation.packages.sprwkb)(this)).spr_u201C_)), (java.math.BigInteger)((((com.spire.presentation.packages.sprwkb)(this)).spr_u00B6_)), (java.math.BigInteger)((((com.spire.presentation.packages.sprwkb)(this)).spr_u21AE__u2030_((java.math.BigInteger)((((java.math.BigInteger)(recoveredValue9)).subtract((java.math.BigInteger)(recoveredValue11))))))));
      return (com.spire.presentation.packages.sprwtb)(recoveredValue17);
   }


   private sprwtb spr_u2518__u2030_(sprwtb arg0) {
      return arg0.spr_u2584__u2021_().equals(this) ? arg0 : null;
   }

   private java.math.BigInteger[] spr_uFE3C__u2030_(java.math.BigInteger arg0, java.math.BigInteger arg1, java.math.BigInteger arg2) {
      int recoveredValue0 = ((java.math.BigInteger)(arg2)).bitLength();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.math.BigInteger)(arg2)).getLowestSetBit();
      int recoveredValue3 = recoveredValue2;
      java.math.BigInteger recoveredValue4 = com.spire.presentation.packages.sprpb.spr_u2020_;
      java.math.BigInteger recoveredValue5 = recoveredValue4;
      java.math.BigInteger recoveredValue6 = com.spire.presentation.packages.sprpb.spr_u2031_;
      java.math.BigInteger recoveredValue7 = recoveredValue6;
      java.math.BigInteger recoveredValue8 = arg0;
      java.math.BigInteger recoveredValue9 = com.spire.presentation.packages.sprpb.spr_u2020_;
      java.math.BigInteger recoveredValue10 = recoveredValue9;
      java.math.BigInteger recoveredValue11 = com.spire.presentation.packages.sprpb.spr_u2020_;
      java.math.BigInteger recoveredValue12 = recoveredValue11;
      int recoveredValue13 = (recoveredValue1 - 1);
      int recoveredValue14 = recoveredValue13;
      java.math.BigInteger recoveredValue15 = (java.math.BigInteger)(recoveredValue5);
      java.math.BigInteger recoveredValue16 = (java.math.BigInteger)(recoveredValue7);
      java.math.BigInteger recoveredValue17 = (java.math.BigInteger)(recoveredValue8);
      java.math.BigInteger recoveredValue18 = (java.math.BigInteger)(recoveredValue10);
      java.math.BigInteger recoveredValue19 = (java.math.BigInteger)(recoveredValue12);
      int recoveredValue20 = (int)(recoveredValue14);
      int recoveredValue21 = (int)(recoveredValue13);
      looprecoveredValue22: while (true) {
         int recoveredValue23 = (recoveredValue3 + 1);
         if (recoveredValue21 < recoveredValue23) {
            java.math.BigInteger recoveredValue24 = ((com.spire.presentation.packages.sprwkb)(this)).spr_u253D__u2030_((java.math.BigInteger)(recoveredValue18), (java.math.BigInteger)(recoveredValue19));
            java.math.BigInteger recoveredValue25 = recoveredValue24;
            java.math.BigInteger recoveredValue26 = ((com.spire.presentation.packages.sprwkb)(this)).spr_u253D__u2030_((java.math.BigInteger)(recoveredValue24), (java.math.BigInteger)(arg1));
            java.math.BigInteger recoveredValue27 = recoveredValue26;
            java.math.BigInteger recoveredValue28 = ((java.math.BigInteger)(recoveredValue15)).multiply((java.math.BigInteger)(recoveredValue16));
            java.math.BigInteger recoveredValue29 = ((java.math.BigInteger)(recoveredValue28)).subtract((java.math.BigInteger)(recoveredValue25));
            java.math.BigInteger recoveredValue30 = ((com.spire.presentation.packages.sprwkb)(this)).spr_u21AE__u2030_((java.math.BigInteger)(recoveredValue29));
            java.math.BigInteger recoveredValue31 = recoveredValue30;
            java.math.BigInteger recoveredValue32 = ((java.math.BigInteger)(recoveredValue17)).multiply((java.math.BigInteger)(recoveredValue16));
            java.math.BigInteger recoveredValue33 = ((java.math.BigInteger)(arg0)).multiply((java.math.BigInteger)(recoveredValue25));
            java.math.BigInteger recoveredValue34 = ((java.math.BigInteger)(recoveredValue32)).subtract((java.math.BigInteger)(recoveredValue33));
            java.math.BigInteger recoveredValue35 = ((com.spire.presentation.packages.sprwkb)(this)).spr_u21AE__u2030_((java.math.BigInteger)(recoveredValue34));
            java.math.BigInteger recoveredValue36 = recoveredValue35;
            java.math.BigInteger recoveredValue37 = ((com.spire.presentation.packages.sprwkb)(this)).spr_u253D__u2030_((java.math.BigInteger)(recoveredValue25), (java.math.BigInteger)(recoveredValue27));
            java.math.BigInteger recoveredValue38 = recoveredValue37;
            int recoveredValue39 = 1;
            java.math.BigInteger recoveredValue40 = (java.math.BigInteger)(recoveredValue31);
            java.math.BigInteger recoveredValue41 = (java.math.BigInteger)(recoveredValue36);
            java.math.BigInteger recoveredValue42 = (java.math.BigInteger)(recoveredValue38);
            int recoveredValue43 = (int)(recoveredValue39);
            int recoveredValue44 = (int)(1);
            looprecoveredValue45: while (true) {
               if (recoveredValue44 > recoveredValue3) {
                  java.math.BigInteger[] recoveredValue46 = new java.math.BigInteger[2];
                  ((java.lang.Object[])(recoveredValue46))[0] = recoveredValue40;
                  ((java.lang.Object[])(recoveredValue46))[1] = recoveredValue41;
                  return (java.math.BigInteger[])(recoveredValue46);
               } else {
                  java.math.BigInteger recoveredValue47 = ((com.spire.presentation.packages.sprwkb)(this)).spr_u253D__u2030_((java.math.BigInteger)(recoveredValue40), (java.math.BigInteger)(recoveredValue41));
                  java.math.BigInteger recoveredValue48 = recoveredValue47;
                  java.math.BigInteger recoveredValue49 = ((java.math.BigInteger)(recoveredValue41)).multiply((java.math.BigInteger)(recoveredValue41));
                  java.math.BigInteger recoveredValue50 = ((java.math.BigInteger)(recoveredValue42)).shiftLeft((int)(1));
                  java.math.BigInteger recoveredValue51 = ((java.math.BigInteger)(recoveredValue49)).subtract((java.math.BigInteger)(recoveredValue50));
                  java.math.BigInteger recoveredValue52 = ((com.spire.presentation.packages.sprwkb)(this)).spr_u21AE__u2030_((java.math.BigInteger)(recoveredValue51));
                  java.math.BigInteger recoveredValue53 = recoveredValue52;
                  int recoveredValue54 = recoveredValue43 + (1);
                  java.math.BigInteger recoveredValue55 = ((com.spire.presentation.packages.sprwkb)(this)).spr_u253D__u2030_((java.math.BigInteger)(recoveredValue42), (java.math.BigInteger)(recoveredValue42));
                  java.math.BigInteger recoveredValue56 = recoveredValue55;
                  java.math.BigInteger recoveredValue57 = (java.math.BigInteger)(recoveredValue48);
                  java.math.BigInteger recoveredValue58 = (java.math.BigInteger)(recoveredValue53);
                  java.math.BigInteger recoveredValue59 = (java.math.BigInteger)(recoveredValue56);
                  int recoveredValue60 = (int)(recoveredValue54);
                  int recoveredValue61 = (int)(recoveredValue54);
                  recoveredValue40 = recoveredValue57;
                  recoveredValue41 = recoveredValue58;
                  recoveredValue42 = recoveredValue59;
                  recoveredValue43 = recoveredValue60;
                  recoveredValue44 = recoveredValue61;
                  continue looprecoveredValue45;
               }
            }
         } else {
            java.math.BigInteger recoveredValue62 = ((com.spire.presentation.packages.sprwkb)(this)).spr_u253D__u2030_((java.math.BigInteger)(recoveredValue18), (java.math.BigInteger)(recoveredValue19));
            java.math.BigInteger recoveredValue63 = recoveredValue62;
            boolean recoveredValue64 = ((java.math.BigInteger)(arg2)).testBit((int)(recoveredValue20));
            if ((recoveredValue64 ? 1 : 0) == 0) {
               java.math.BigInteger recoveredValue65 = recoveredValue63;
               java.math.BigInteger recoveredValue66 = ((java.math.BigInteger)(recoveredValue15)).multiply((java.math.BigInteger)(recoveredValue16));
               java.math.BigInteger recoveredValue67 = ((java.math.BigInteger)(recoveredValue66)).subtract((java.math.BigInteger)(recoveredValue63));
               java.math.BigInteger recoveredValue68 = ((com.spire.presentation.packages.sprwkb)(this)).spr_u21AE__u2030_((java.math.BigInteger)(recoveredValue67));
               java.math.BigInteger recoveredValue69 = recoveredValue68;
               java.math.BigInteger recoveredValue70 = ((java.math.BigInteger)(recoveredValue17)).multiply((java.math.BigInteger)(recoveredValue16));
               java.math.BigInteger recoveredValue71 = ((java.math.BigInteger)(arg0)).multiply((java.math.BigInteger)(recoveredValue63));
               java.math.BigInteger recoveredValue72 = ((java.math.BigInteger)(recoveredValue70)).subtract((java.math.BigInteger)(recoveredValue71));
               java.math.BigInteger recoveredValue73 = ((com.spire.presentation.packages.sprwkb)(this)).spr_u21AE__u2030_((java.math.BigInteger)(recoveredValue72));
               java.math.BigInteger recoveredValue74 = recoveredValue73;
               java.math.BigInteger recoveredValue75 = ((java.math.BigInteger)(recoveredValue16)).multiply((java.math.BigInteger)(recoveredValue16));
               java.math.BigInteger recoveredValue76 = ((java.math.BigInteger)(recoveredValue63)).shiftLeft((int)(1));
               java.math.BigInteger recoveredValue77 = ((java.math.BigInteger)(recoveredValue75)).subtract((java.math.BigInteger)(recoveredValue76));
               java.math.BigInteger recoveredValue78 = ((com.spire.presentation.packages.sprwkb)(this)).spr_u21AE__u2030_((java.math.BigInteger)(recoveredValue77));
               java.math.BigInteger recoveredValue79 = recoveredValue78;
               int recoveredValue80 = recoveredValue20 + (-1);
               java.math.BigInteger recoveredValue81 = (java.math.BigInteger)(recoveredValue69);
               java.math.BigInteger recoveredValue82 = (java.math.BigInteger)(recoveredValue79);
               java.math.BigInteger recoveredValue83 = (java.math.BigInteger)(recoveredValue74);
               java.math.BigInteger recoveredValue84 = (java.math.BigInteger)(recoveredValue63);
               java.math.BigInteger recoveredValue85 = (java.math.BigInteger)(recoveredValue65);
               int recoveredValue86 = (int)(recoveredValue80);
               int recoveredValue87 = (int)(recoveredValue80);
               recoveredValue15 = recoveredValue81;
               recoveredValue16 = recoveredValue82;
               recoveredValue17 = recoveredValue83;
               recoveredValue18 = recoveredValue84;
               recoveredValue19 = recoveredValue85;
               recoveredValue20 = recoveredValue86;
               recoveredValue21 = recoveredValue87;
               continue looprecoveredValue22;
            } else {
               java.math.BigInteger recoveredValue88 = ((com.spire.presentation.packages.sprwkb)(this)).spr_u253D__u2030_((java.math.BigInteger)(recoveredValue63), (java.math.BigInteger)(arg1));
               java.math.BigInteger recoveredValue89 = recoveredValue88;
               java.math.BigInteger recoveredValue90 = ((com.spire.presentation.packages.sprwkb)(this)).spr_u253D__u2030_((java.math.BigInteger)(recoveredValue15), (java.math.BigInteger)(recoveredValue17));
               java.math.BigInteger recoveredValue91 = recoveredValue90;
               java.math.BigInteger recoveredValue92 = ((java.math.BigInteger)(recoveredValue17)).multiply((java.math.BigInteger)(recoveredValue16));
               java.math.BigInteger recoveredValue93 = ((java.math.BigInteger)(arg0)).multiply((java.math.BigInteger)(recoveredValue63));
               java.math.BigInteger recoveredValue94 = ((java.math.BigInteger)(recoveredValue92)).subtract((java.math.BigInteger)(recoveredValue93));
               java.math.BigInteger recoveredValue95 = ((com.spire.presentation.packages.sprwkb)(this)).spr_u21AE__u2030_((java.math.BigInteger)(recoveredValue94));
               java.math.BigInteger recoveredValue96 = recoveredValue95;
               java.math.BigInteger recoveredValue97 = ((java.math.BigInteger)(recoveredValue17)).multiply((java.math.BigInteger)(recoveredValue17));
               java.math.BigInteger recoveredValue98 = ((java.math.BigInteger)(recoveredValue89)).shiftLeft((int)(1));
               java.math.BigInteger recoveredValue99 = ((java.math.BigInteger)(recoveredValue97)).subtract((java.math.BigInteger)(recoveredValue98));
               java.math.BigInteger recoveredValue100 = ((com.spire.presentation.packages.sprwkb)(this)).spr_u21AE__u2030_((java.math.BigInteger)(recoveredValue99));
               java.math.BigInteger recoveredValue101 = recoveredValue100;
               int recoveredValue102 = recoveredValue20 + (-1);
               java.math.BigInteger recoveredValue103 = (java.math.BigInteger)(recoveredValue91);
               java.math.BigInteger recoveredValue104 = (java.math.BigInteger)(recoveredValue96);
               java.math.BigInteger recoveredValue105 = (java.math.BigInteger)(recoveredValue101);
               java.math.BigInteger recoveredValue106 = (java.math.BigInteger)(recoveredValue63);
               java.math.BigInteger recoveredValue107 = (java.math.BigInteger)(recoveredValue89);
               int recoveredValue108 = (int)(recoveredValue102);
               int recoveredValue109 = (int)(recoveredValue102);
               recoveredValue15 = recoveredValue103;
               recoveredValue16 = recoveredValue104;
               recoveredValue17 = recoveredValue105;
               recoveredValue18 = recoveredValue106;
               recoveredValue19 = recoveredValue107;
               recoveredValue20 = recoveredValue108;
               recoveredValue21 = recoveredValue109;
               continue looprecoveredValue22;
            }
         }
      }
   }
}
