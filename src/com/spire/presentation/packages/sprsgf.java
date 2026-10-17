package com.spire.presentation.packages;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;

public class sprsgf {
   public BigInteger[] spr_u201D_;
   private static final double spr_u2031_ = Math.log10(2.0);

   public BigInteger spr_u257F__u2020_/* $VF was: spr╿† */() {
      BigInteger biginteger = sprwhf.spr_u201D_;

      int i;
      for (int j = i = 0; j < this.spr_u201D_.length; j = i) {
         biginteger = biginteger.add(this.spr_u201D_[i++]);
      }

      return biginteger;
   }

   public sprsgf(int i) {
      BigInteger[] abiginteger = new BigInteger[i];
      boolean flag = true;
      this.spr_u201D_ = abiginteger;

      int j;
      for (int k = j = 0; k < i; k = j) {
         this.spr_u201D_[j++] = sprwhf.spr_u201D_;
      }
   }

   public void spr_u2103__u2021_/* $VF was: spr℃‡ */(BigInteger biginteger) {
      int i;
      for (int j = i = 0; j < this.spr_u201D_.length; j = i) {
         BigInteger[] abiginteger = this.spr_u201D_;
         int k = i;
         BigInteger biginteger1 = this.spr_u201D_[i].mod(biginteger);
         i++;
         abiginteger[k] = biginteger1;
      }
   }

   public int spr_u2512__u2020_/* $VF was: spr┒† */() {
      return (int)(this.spr_u2541__u2020_/* $VF was: spr╁† */().bitLength() * spr_u2031_) + 1;
   }

   public sprsgf(BigInteger[] abiginteger) {
      this.spr_u201D_ = abiginteger;
   }

   @Override
   public int hashCode() {
      byte b0 = 1;
      return 31 * b0 + sproze.spr_u233A__u2021_/* $VF was: spr⌺‡ */(this.spr_u201D_);
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object == null) {
         return false;
      }

      if (this.getClass() != object.getClass()) {
         return false;
      }

      sprsgf sprsgf = (sprsgf)object;
      return sproze.spr_u2516__u2021_/* $VF was: spr┖‡ */(this.spr_u201D_, sprsgf.spr_u201D_);
   }

   public void spr_u233B__u222E_/* $VF was: spr⌻∮ */(sprsgf sprsgf, BigInteger biginteger) {
      this.spr_u2555__u222D_/* $VF was: spr╕∭ */(sprsgf);
      this.spr_u2103__u2021_/* $VF was: spr℃‡ */(biginteger);
   }

   public void spr_u232D__u2020_/* $VF was: spr⌭† */(BigInteger biginteger) {
      int i;
      for (int j = i = 0; j < this.spr_u201D_.length; j = i) {
         BigInteger[] abiginteger = this.spr_u201D_;
         int k = i;
         BigInteger biginteger1 = this.spr_u201D_[i].multiply(biginteger);
         i++;
         abiginteger[k] = biginteger1;
      }
   }

   public BigInteger[] spr_u2516__u2020_/* $VF was: spr┖† */() {
      return sproze.spr_u2533__u201D_/* $VF was: spr┳” */(this.spr_u201D_);
   }

   public void spr_u2595__u222E_/* $VF was: spr▕∮ */(sprsgf sprsgf) {
      if (sprsgf.spr_u201D_.length > this.spr_u201D_.length) {
         int i = this.spr_u201D_.length;
         this.spr_u201D_ = sproze.spr_u222E__u2021_/* $VF was: spr∮‡ */(this.spr_u201D_, sprsgf.spr_u201D_.length);

         int j;
         for (int j1 = j = i; j1 < this.spr_u201D_.length; j1 = j) {
            this.spr_u201D_[j++] = sprwhf.spr_u201D_;
         }
      }

      int k;
      for (int l = k = 0; l < sprsgf.spr_u201D_.length; l = k) {
         BigInteger[] abiginteger = this.spr_u201D_;
         BigInteger biginteger = this.spr_u201D_[k];
         int i1 = k;
         biginteger = biginteger.subtract(sprsgf.spr_u201D_[k]);
         k++;
         abiginteger[i1] = biginteger;
      }
   }

   public void spr_u25CF__u2021_/* $VF was: spr●‡ */(BigInteger biginteger) {
      BigInteger biginteger1 = biginteger.add(sprwhf.spr_u2031_).divide(BigInteger.valueOf(2L));

      int i;
      for (int j = i = 0; j < this.spr_u201D_.length; j = i) {
         this.spr_u201D_[i] = this.spr_u201D_[i].compareTo(sprwhf.spr_u201D_) > 0 ? this.spr_u201D_[i].add(biginteger1) : this.spr_u201D_[i].add(biginteger1.negate());
         BigInteger[] abiginteger = this.spr_u201D_;
         int k = i;
         BigInteger biginteger2 = this.spr_u201D_[i].divide(biginteger);
         i++;
         abiginteger[k] = biginteger2;
      }
   }

   @Override
   public Object clone() {
      return new sprsgf((BigInteger[])this.spr_u201D_.clone());
   }

   public spraxe spr_u2582__u2021_/* $VF was: spr▂‡ */(BigDecimal bigdecimal, int i) {
      int j = (int)(this.spr_u2541__u2020_/* $VF was: spr╁† */().bitLength() * spr_u2031_) + 1;
      BigDecimal bigdecimal1 = sprwhf.spr_u203C_.divide(bigdecimal, j + i + 1, 6);
      spraxe spraxe = new spraxe(this.spr_u201D_.length);

      int k;
      for (int l = k = 0; l < this.spr_u201D_.length; l = k) {
         BigDecimal[] abigdecimal = spraxe.spr_u203C_;
         int i1 = k;
         BigDecimal bigdecimal2 = new BigDecimal(this.spr_u201D_[k]).multiply(bigdecimal1).setScale(i, 6);
         k++;
         abigdecimal[i1] = bigdecimal2;
      }

      return spraxe;
   }

   public void spr_u2555__u222D_/* $VF was: spr╕∭ */(sprsgf sprsgf) {
      if (sprsgf.spr_u201D_.length > this.spr_u201D_.length) {
         int i = this.spr_u201D_.length;
         this.spr_u201D_ = sproze.spr_u222E__u2021_/* $VF was: spr∮‡ */(this.spr_u201D_, sprsgf.spr_u201D_.length);

         int j;
         for (int j1 = j = i; j1 < this.spr_u201D_.length; j1 = j) {
            this.spr_u201D_[j++] = sprwhf.spr_u201D_;
         }
      }

      int k;
      for (int l = k = 0; l < sprsgf.spr_u201D_.length; l = k) {
         BigInteger[] abiginteger = this.spr_u201D_;
         BigInteger biginteger = this.spr_u201D_[k];
         int i1 = k;
         biginteger = biginteger.add(sprsgf.spr_u201D_[k]);
         k++;
         abiginteger[i1] = biginteger;
      }
   }

   public static sprsgf spr_u2579__u2021_/* $VF was: spr╹‡ */(int i, int j, int k) {
      ArrayList arraylist = new ArrayList();

      int l;
      for (int l1 = l = 0; l1 < j; l1 = l) {
         l++;
         arraylist.add(sprwhf.spr_u2031_);
      }

      for (int j1 = l = 0; j1 < k; j1 = l) {
         l++;
         arraylist.add(BigInteger.valueOf(-1L));
      }

      ArrayList arraylist1 = arraylist;

      while (arraylist1.size() < i) {
         arraylist1 = arraylist;
         arraylist.add(sprwhf.spr_u201D_);
      }

      Collections.shuffle(arraylist, sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */());
      sprsgf sprsgf = new sprsgf(i);

      int i1;
      for (int k1 = i1 = 0; k1 < arraylist.size(); k1 = i1) {
         BigInteger[] abiginteger = sprsgf.spr_u201D_;
         int i2 = i1;
         BigInteger biginteger = (BigInteger)arraylist.get(i1);
         i1++;
         abiginteger[i2] = biginteger;
      }

      return sprsgf;
   }

   public sprsgf(sprhgf sprhgf) {
      BigInteger[] abiginteger1 = new BigInteger[sprhgf.spr_u201D_.length];
      boolean flag = true;
      this.spr_u201D_ = abiginteger1;

      int i;
      for (int k = i = 0; k < this.spr_u201D_.length; k = i) {
         BigInteger[] abiginteger = this.spr_u201D_;
         int j = i;
         BigInteger biginteger = BigInteger.valueOf(sprhgf.spr_u201D_[i]);
         i++;
         abiginteger[j] = biginteger;
      }
   }

   public sprsgf spr_u2541_/* $VF was: spr╁ */(sprsgf sprsgf) {
      int i = this.spr_u201D_.length;
      if (sprsgf.spr_u201D_.length != i) {
         throw new IllegalArgumentException(
            sprnzha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ":p\u0019g\u0011wTj\u0012%\u0017j\u0011c\u0012l\u0017l\u0011k\u0000vTh\u0001v\u0000%\u0016`Tq\u001c`Tv\u0015h\u0011"
            )
         );
      }

      sprsgf sprsgfx;
      if ((sprsgfx = this.spr_u232D__u222E_/* $VF was: spr⌭∮ */(sprsgf)).spr_u201D_.length > i) {
         int j;
         for (int k = j = i; k < sprsgfx.spr_u201D_.length; k = j) {
            BigInteger[] abiginteger = sprsgfx.spr_u201D_;
            int l = j - i;
            BigInteger biginteger = sprsgfx.spr_u201D_[j - i].add(sprsgfx.spr_u201D_[j]);
            j++;
            abiginteger[l] = biginteger;
         }

         sprsgfx.spr_u201D_ = sproze.spr_u222E__u2021_/* $VF was: spr∮‡ */(sprsgfx.spr_u201D_, i);
      }

      return sprsgfx;
   }

   public void spr_u222F__u2020_/* $VF was: spr∯† */(int i) {
      this.spr_u232D__u2020_/* $VF was: spr⌭† */(BigInteger.valueOf(i));
   }

   private BigInteger spr_u2541__u2020_() {
      BigInteger var1 = this.spr_u201D_[0].abs();

      int var2;
      for(int var10000 = var2 = 1; var10000 < this.spr_u201D_.length; var10000 = var2) {
         BigInteger var3;
         if ((var3 = this.spr_u201D_[var2].abs()).compareTo(var1) > 0) {
            var1 = var3;
         }

         ++var2;
      }

      return var1;
   }

   private com.spire.presentation.packages.sprsgf spr_u232D__u222E_(com.spire.presentation.packages.sprsgf arg0) {
      java.math.BigInteger[] recoveredValue0 = ((com.spire.presentation.packages.sprsgf)(this)).spr_u201D_;
      java.math.BigInteger[] recoveredValue1 = recoveredValue0;
      java.math.BigInteger[] recoveredValue2 = ((com.spire.presentation.packages.sprsgf)(arg0)).spr_u201D_;
      java.math.BigInteger[] recoveredValue3 = recoveredValue2;
      java.math.BigInteger[] recoveredValue4 = ((com.spire.presentation.packages.sprsgf)(arg0)).spr_u201D_;
      int recoveredValue5 = recoveredValue4.length;
      int recoveredValue6 = recoveredValue5;
      if (recoveredValue5 > 1) {
         int recoveredValue7 = (recoveredValue6 / 2);
         int recoveredValue8 = recoveredValue7;
         com.spire.presentation.packages.sprsgf recoveredValue11 = new com.spire.presentation.packages.sprsgf((java.math.BigInteger[])((com.spire.presentation.packages.sproze.spr_u222E__u2021_((java.math.BigInteger[])(recoveredValue1), (int)(recoveredValue8)))));
         com.spire.presentation.packages.sprsgf recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.sprsgf recoveredValue15 = new com.spire.presentation.packages.sprsgf((java.math.BigInteger[])((com.spire.presentation.packages.sproze.spr_u2544__u201D_((java.math.BigInteger[])(recoveredValue1), (int)(recoveredValue8), (int)(recoveredValue6)))));
         com.spire.presentation.packages.sprsgf recoveredValue16 = recoveredValue15;
         com.spire.presentation.packages.sprsgf recoveredValue19 = new com.spire.presentation.packages.sprsgf((java.math.BigInteger[])((com.spire.presentation.packages.sproze.spr_u222E__u2021_((java.math.BigInteger[])(recoveredValue3), (int)(recoveredValue8)))));
         com.spire.presentation.packages.sprsgf recoveredValue20 = recoveredValue19;
         com.spire.presentation.packages.sprsgf recoveredValue23 = new com.spire.presentation.packages.sprsgf((java.math.BigInteger[])((com.spire.presentation.packages.sproze.spr_u2544__u201D_((java.math.BigInteger[])(recoveredValue3), (int)(recoveredValue8), (int)(recoveredValue6)))));
         com.spire.presentation.packages.sprsgf recoveredValue24 = recoveredValue23;
         java.lang.Object recoveredValue25 = ((com.spire.presentation.packages.sprsgf)(recoveredValue12)).clone();
         com.spire.presentation.packages.sprsgf recoveredValue26 = (com.spire.presentation.packages.sprsgf)(recoveredValue25);
         com.spire.presentation.packages.sprsgf recoveredValue27 = recoveredValue26;
         ((com.spire.presentation.packages.sprsgf)(recoveredValue27)).spr_u2555__u222D_((com.spire.presentation.packages.sprsgf)(recoveredValue16));
         java.lang.Object recoveredValue28 = ((com.spire.presentation.packages.sprsgf)(recoveredValue20)).clone();
         com.spire.presentation.packages.sprsgf recoveredValue29 = (com.spire.presentation.packages.sprsgf)(recoveredValue28);
         com.spire.presentation.packages.sprsgf recoveredValue30 = recoveredValue29;
         ((com.spire.presentation.packages.sprsgf)(recoveredValue30)).spr_u2555__u222D_((com.spire.presentation.packages.sprsgf)(recoveredValue24));
         com.spire.presentation.packages.sprsgf recoveredValue31 = recoveredValue12.spr_u232D__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue20));
         com.spire.presentation.packages.sprsgf recoveredValue32 = recoveredValue31;
         com.spire.presentation.packages.sprsgf recoveredValue33 = recoveredValue16.spr_u232D__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue24));
         com.spire.presentation.packages.sprsgf recoveredValue34 = recoveredValue33;
         com.spire.presentation.packages.sprsgf recoveredValue35 = recoveredValue27.spr_u232D__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue30));
         com.spire.presentation.packages.sprsgf recoveredValue36 = recoveredValue35;
         ((com.spire.presentation.packages.sprsgf)(recoveredValue36)).spr_u2595__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue32));
         ((com.spire.presentation.packages.sprsgf)(recoveredValue36)).spr_u2595__u222E_((com.spire.presentation.packages.sprsgf)(recoveredValue34));
         com.spire.presentation.packages.sprsgf recoveredValue40 = new com.spire.presentation.packages.sprsgf((int)(((((2 * recoveredValue6)) - 1))));
         com.spire.presentation.packages.sprsgf recoveredValue41 = recoveredValue40;
         int recoveredValue42 = 0;
         int recoveredValue43 = (int)(recoveredValue42);
         int recoveredValue44 = (int)(0);
         looprecoveredValue45: while (true) {
            java.math.BigInteger[] recoveredValue46 = ((com.spire.presentation.packages.sprsgf)(recoveredValue32)).spr_u201D_;
            int recoveredValue47 = recoveredValue46.length;
            if (recoveredValue44 >= recoveredValue47) {
               int recoveredValue48 = 0;
               int recoveredValue49 = (int)(recoveredValue48);
               int recoveredValue50 = (int)(0);
               looprecoveredValue51: while (true) {
                  java.math.BigInteger[] recoveredValue52 = ((com.spire.presentation.packages.sprsgf)(recoveredValue36)).spr_u201D_;
                  int recoveredValue53 = recoveredValue52.length;
                  if (recoveredValue50 >= recoveredValue53) {
                     int recoveredValue54 = 0;
                     int recoveredValue55 = (int)(recoveredValue54);
                     int recoveredValue56 = (int)(0);
                     looprecoveredValue57: while (true) {
                        java.math.BigInteger[] recoveredValue58 = ((com.spire.presentation.packages.sprsgf)(recoveredValue34)).spr_u201D_;
                        int recoveredValue59 = recoveredValue58.length;
                        if (recoveredValue56 >= recoveredValue59) {
                           return (com.spire.presentation.packages.sprsgf)(recoveredValue41);
                        } else {
                           java.math.BigInteger[] recoveredValue60 = ((com.spire.presentation.packages.sprsgf)(recoveredValue41)).spr_u201D_;
                           int recoveredValue61 = (2 * recoveredValue8);
                           int recoveredValue62 = (recoveredValue61 + recoveredValue55);
                           java.math.BigInteger[] recoveredValue63 = ((com.spire.presentation.packages.sprsgf)(recoveredValue41)).spr_u201D_;
                           int recoveredValue64 = (2 * recoveredValue8);
                           int recoveredValue65 = (recoveredValue64 + recoveredValue55);
                           java.math.BigInteger recoveredValue66 = recoveredValue63[recoveredValue65];
                           java.math.BigInteger[] recoveredValue67 = ((com.spire.presentation.packages.sprsgf)(recoveredValue34)).spr_u201D_;
                           java.math.BigInteger recoveredValue68 = recoveredValue67[recoveredValue55];
                           java.math.BigInteger recoveredValue69 = ((java.math.BigInteger)(recoveredValue66)).add((java.math.BigInteger)(recoveredValue68));
                           int recoveredValue70 = recoveredValue55 + (1);
                           ((java.lang.Object[])(recoveredValue60))[recoveredValue62] = recoveredValue69;
                           int recoveredValue71 = (int)(recoveredValue70);
                           int recoveredValue72 = (int)(recoveredValue70);
                           recoveredValue55 = recoveredValue71;
                           recoveredValue56 = recoveredValue72;
                           continue looprecoveredValue57;
                        }
                     }
                  } else {
                     java.math.BigInteger[] recoveredValue73 = ((com.spire.presentation.packages.sprsgf)(recoveredValue41)).spr_u201D_;
                     int recoveredValue74 = (recoveredValue8 + recoveredValue49);
                     java.math.BigInteger[] recoveredValue75 = ((com.spire.presentation.packages.sprsgf)(recoveredValue41)).spr_u201D_;
                     int recoveredValue76 = (recoveredValue8 + recoveredValue49);
                     java.math.BigInteger recoveredValue77 = recoveredValue75[recoveredValue76];
                     java.math.BigInteger[] recoveredValue78 = ((com.spire.presentation.packages.sprsgf)(recoveredValue36)).spr_u201D_;
                     java.math.BigInteger recoveredValue79 = recoveredValue78[recoveredValue49];
                     java.math.BigInteger recoveredValue80 = ((java.math.BigInteger)(recoveredValue77)).add((java.math.BigInteger)(recoveredValue79));
                     int recoveredValue81 = recoveredValue49 + (1);
                     ((java.lang.Object[])(recoveredValue73))[recoveredValue74] = recoveredValue80;
                     int recoveredValue82 = (int)(recoveredValue81);
                     int recoveredValue83 = (int)(recoveredValue81);
                     recoveredValue49 = recoveredValue82;
                     recoveredValue50 = recoveredValue83;
                     continue looprecoveredValue51;
                  }
               }
            } else {
               java.math.BigInteger[] recoveredValue84 = ((com.spire.presentation.packages.sprsgf)(recoveredValue41)).spr_u201D_;
               java.math.BigInteger[] recoveredValue85 = ((com.spire.presentation.packages.sprsgf)(recoveredValue32)).spr_u201D_;
               java.math.BigInteger recoveredValue86 = recoveredValue85[recoveredValue43];
               int recoveredValue87 = recoveredValue43 + (1);
               ((java.lang.Object[])(recoveredValue84))[recoveredValue43] = recoveredValue86;
               int recoveredValue88 = (int)(recoveredValue87);
               int recoveredValue89 = (int)(recoveredValue87);
               recoveredValue43 = recoveredValue88;
               recoveredValue44 = recoveredValue89;
               continue looprecoveredValue45;
            }
         }
      } else {
         java.math.BigInteger[] recoveredValue90 = ((com.spire.presentation.packages.sprsgf)(this)).spr_u201D_;
         java.math.BigInteger[] recoveredValue91 = com.spire.presentation.packages.sproze.spr_u2533__u201D_((java.math.BigInteger[])(recoveredValue90));
         java.math.BigInteger[] recoveredValue92 = recoveredValue91;
         int recoveredValue93 = 0;
         int recoveredValue94 = (int)(recoveredValue93);
         int recoveredValue95 = (int)(0);
         looprecoveredValue96: while (true) {
            java.math.BigInteger[] recoveredValue97 = ((com.spire.presentation.packages.sprsgf)(this)).spr_u201D_;
            int recoveredValue98 = recoveredValue97.length;
            if (recoveredValue95 >= recoveredValue98) {
               com.spire.presentation.packages.sprsgf recoveredValue100 = new com.spire.presentation.packages.sprsgf((java.math.BigInteger[])(recoveredValue92));
               return (com.spire.presentation.packages.sprsgf)(recoveredValue100);
            } else {
               java.math.BigInteger recoveredValue101 = recoveredValue92[recoveredValue94];
               java.math.BigInteger[] recoveredValue102 = ((com.spire.presentation.packages.sprsgf)(arg0)).spr_u201D_;
               java.math.BigInteger recoveredValue103 = recoveredValue102[0];
               java.math.BigInteger recoveredValue104 = ((java.math.BigInteger)(recoveredValue101)).multiply((java.math.BigInteger)(recoveredValue103));
               int recoveredValue105 = recoveredValue94 + (1);
               ((java.lang.Object[])(recoveredValue92))[recoveredValue94] = recoveredValue104;
               int recoveredValue106 = (int)(recoveredValue105);
               int recoveredValue107 = (int)(recoveredValue105);
               recoveredValue94 = recoveredValue106;
               recoveredValue95 = recoveredValue107;
               continue looprecoveredValue96;
            }
         }
      }
   }
}
