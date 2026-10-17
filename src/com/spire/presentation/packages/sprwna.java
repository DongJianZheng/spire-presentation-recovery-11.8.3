package com.spire.presentation.packages;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;

public class sprwna {
   public BigInteger[] spr_u201D_;
   private static final double spr_u2031_ = Math.log10(2.0);

   public BigInteger spr_u257F__u2020_/* $VF was: spr╿† */() {
      BigInteger biginteger = sprvma.spr_u2031_;

      int i;
      for (int j = i = 0; j < this.spr_u201D_.length; j = i) {
         biginteger = biginteger.add(this.spr_u201D_[i++]);
      }

      return biginteger;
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

      sprwna sprwna = (sprwna)object;
      return sprzra.spr_u2516__u2021_/* $VF was: spr┖‡ */(this.spr_u201D_, sprwna.spr_u201D_);
   }

   @Override
   public Object clone() {
      return new sprwna((BigInteger[])this.spr_u201D_.clone());
   }

   public sprbta spr_u2582__u2021_/* $VF was: spr▂‡ */(BigDecimal bigdecimal, int i) {
      int j = (int)(this.spr_u2541__u2020_/* $VF was: spr╁† */().bitLength() * spr_u2031_) + 1;
      BigDecimal bigdecimal1 = sprvma.spr_u201D_.divide(bigdecimal, j + i + 1, 6);
      sprbta sprbta = new sprbta(this.spr_u201D_.length);

      int k;
      for (int l = k = 0; l < this.spr_u201D_.length; l = k) {
         BigDecimal[] abigdecimal = sprbta.spr_u201D_;
         int i1 = k;
         BigDecimal bigdecimal2 = new BigDecimal(this.spr_u201D_[k]).multiply(bigdecimal1).setScale(i, 6);
         k++;
         abigdecimal[i1] = bigdecimal2;
      }

      return sprbta;
   }

   public void spr_u25CF__u2021_/* $VF was: spr●‡ */(BigInteger biginteger) {
      BigInteger biginteger1 = biginteger.add(sprvma.spr_u203C_).divide(BigInteger.valueOf(2L));

      int i;
      for (int j = i = 0; j < this.spr_u201D_.length; j = i) {
         this.spr_u201D_[i] = this.spr_u201D_[i].compareTo(sprvma.spr_u2031_) > 0 ? this.spr_u201D_[i].add(biginteger1) : this.spr_u201D_[i].add(biginteger1.negate());
         BigInteger[] abiginteger = this.spr_u201D_;
         int k = i;
         BigInteger biginteger2 = this.spr_u201D_[i].divide(biginteger);
         i++;
         abiginteger[k] = biginteger2;
      }
   }

   public void spr_u222F__u2020_/* $VF was: spr∯† */(int i) {
      this.spr_u232D__u2020_/* $VF was: spr⌭† */(BigInteger.valueOf(i));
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

   public sprwna(sprama sprama) {
      BigInteger[] abiginteger1 = new BigInteger[sprama.spr_u2026_.length];
      boolean flag = true;
      this.spr_u201D_ = abiginteger1;

      int i;
      for (int k = i = 0; k < this.spr_u201D_.length; k = i) {
         BigInteger[] abiginteger = this.spr_u201D_;
         int j = i;
         BigInteger biginteger = BigInteger.valueOf(sprama.spr_u2026_[i]);
         i++;
         abiginteger[j] = biginteger;
      }
   }

   public BigInteger[] spr_u2516__u2020_/* $VF was: spr┖† */() {
      return sprzra.spr_u2533__u201D_/* $VF was: spr┳” */(this.spr_u201D_);
   }

   public sprwna spr_u222F_/* $VF was: spr∯ */(sprwna sprwna) {
      int i = this.spr_u201D_.length;
      if (sprwna.spr_u201D_.length != i) {
         throw new IllegalArgumentException(sprrhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d!>66&s;5t0;625=0=6:''s9&''t11s ;1s'296"));
      }

      sprwna sprwnax;
      if ((sprwnax = this.spr_u258A__u2021_/* $VF was: spr▊‡ */(sprwna)).spr_u201D_.length > i) {
         int j;
         for (int k = j = i; k < sprwnax.spr_u201D_.length; k = j) {
            BigInteger[] abiginteger = sprwnax.spr_u201D_;
            int l = j - i;
            BigInteger biginteger = sprwnax.spr_u201D_[j - i].add(sprwnax.spr_u201D_[j]);
            j++;
            abiginteger[l] = biginteger;
         }

         sprwnax.spr_u201D_ = sprzra.spr_u222E__u2021_/* $VF was: spr∮‡ */(sprwnax.spr_u201D_, i);
      }

      return sprwnax;
   }

   @Override
   public int hashCode() {
      byte b0 = 1;
      return 31 * b0 + sprzra.spr_u233A__u2021_/* $VF was: spr⌺‡ */(this.spr_u201D_);
   }

   public int spr_u2512__u2020_/* $VF was: spr┒† */() {
      return (int)(this.spr_u2541__u2020_/* $VF was: spr╁† */().bitLength() * spr_u2031_) + 1;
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

   public void spr_u2518__u2020_/* $VF was: spr┘† */(sprwna sprwna) {
      if (sprwna.spr_u201D_.length > this.spr_u201D_.length) {
         int i = this.spr_u201D_.length;
         this.spr_u201D_ = sprzra.spr_u222E__u2021_/* $VF was: spr∮‡ */(this.spr_u201D_, sprwna.spr_u201D_.length);

         int j;
         for (int j1 = j = i; j1 < this.spr_u201D_.length; j1 = j) {
            this.spr_u201D_[j++] = sprvma.spr_u2031_;
         }
      }

      int k;
      for (int l = k = 0; l < sprwna.spr_u201D_.length; l = k) {
         BigInteger[] abiginteger = this.spr_u201D_;
         BigInteger biginteger = this.spr_u201D_[k];
         int i1 = k;
         biginteger = biginteger.subtract(sprwna.spr_u201D_[k]);
         k++;
         abiginteger[i1] = biginteger;
      }
   }

   public sprwna(BigInteger[] abiginteger) {
      this.spr_u201D_ = abiginteger;
   }

   public void spr_u25D0__u2021_/* $VF was: spr◐‡ */(sprwna sprwna, BigInteger biginteger) {
      this.spr_u2546__u2021_/* $VF was: spr╆‡ */(sprwna);
      this.spr_u2103__u2021_/* $VF was: spr℃‡ */(biginteger);
   }

   public static sprwna spr_u2579__u2021_/* $VF was: spr╹‡ */(int i, int j, int k) {
      ArrayList arraylist = new ArrayList();

      int l;
      for (int l1 = l = 0; l1 < j; l1 = l) {
         l++;
         arraylist.add(sprvma.spr_u203C_);
      }

      for (int j1 = l = 0; j1 < k; j1 = l) {
         l++;
         arraylist.add(BigInteger.valueOf(-1L));
      }

      ArrayList arraylist1 = arraylist;

      while (arraylist1.size() < i) {
         arraylist1 = arraylist;
         arraylist.add(sprvma.spr_u2031_);
      }

      Collections.shuffle(arraylist, new SecureRandom());
      sprwna sprwna = new sprwna(i);

      int i1;
      for (int k1 = i1 = 0; k1 < arraylist.size(); k1 = i1) {
         BigInteger[] abiginteger = sprwna.spr_u201D_;
         int i2 = i1;
         BigInteger biginteger = (BigInteger)arraylist.get(i1);
         i1++;
         abiginteger[i2] = biginteger;
      }

      return sprwna;
   }

   public void spr_u2546__u2021_/* $VF was: spr╆‡ */(sprwna sprwna) {
      if (sprwna.spr_u201D_.length > this.spr_u201D_.length) {
         int i = this.spr_u201D_.length;
         this.spr_u201D_ = sprzra.spr_u222E__u2021_/* $VF was: spr∮‡ */(this.spr_u201D_, sprwna.spr_u201D_.length);

         int j;
         for (int j1 = j = i; j1 < this.spr_u201D_.length; j1 = j) {
            this.spr_u201D_[j++] = sprvma.spr_u2031_;
         }
      }

      int k;
      for (int l = k = 0; l < sprwna.spr_u201D_.length; l = k) {
         BigInteger[] abiginteger = this.spr_u201D_;
         BigInteger biginteger = this.spr_u201D_[k];
         int i1 = k;
         biginteger = biginteger.add(sprwna.spr_u201D_[k]);
         k++;
         abiginteger[i1] = biginteger;
      }
   }

   public sprwna(int i) {
      BigInteger[] abiginteger = new BigInteger[i];
      boolean flag = true;
      this.spr_u201D_ = abiginteger;

      int j;
      for (int k = j = 0; k < i; k = j) {
         this.spr_u201D_[j++] = sprvma.spr_u2031_;
      }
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

   private com.spire.presentation.packages.sprwna spr_u258A__u2021_(com.spire.presentation.packages.sprwna arg0) {
      java.math.BigInteger[] recoveredValue0 = ((com.spire.presentation.packages.sprwna)(this)).spr_u201D_;
      java.math.BigInteger[] recoveredValue1 = recoveredValue0;
      java.math.BigInteger[] recoveredValue2 = ((com.spire.presentation.packages.sprwna)(arg0)).spr_u201D_;
      java.math.BigInteger[] recoveredValue3 = recoveredValue2;
      java.math.BigInteger[] recoveredValue4 = ((com.spire.presentation.packages.sprwna)(arg0)).spr_u201D_;
      int recoveredValue5 = recoveredValue4.length;
      int recoveredValue6 = recoveredValue5;
      if (recoveredValue5 > 1) {
         int recoveredValue7 = (recoveredValue6 / 2);
         int recoveredValue8 = recoveredValue7;
         com.spire.presentation.packages.sprwna recoveredValue11 = new com.spire.presentation.packages.sprwna((java.math.BigInteger[])((com.spire.presentation.packages.sprzra.spr_u222E__u2021_((java.math.BigInteger[])(recoveredValue1), (int)(recoveredValue8)))));
         com.spire.presentation.packages.sprwna recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.sprwna recoveredValue15 = new com.spire.presentation.packages.sprwna((java.math.BigInteger[])((com.spire.presentation.packages.sprzra.spr_u2544__u201D_((java.math.BigInteger[])(recoveredValue1), (int)(recoveredValue8), (int)(recoveredValue6)))));
         com.spire.presentation.packages.sprwna recoveredValue16 = recoveredValue15;
         com.spire.presentation.packages.sprwna recoveredValue19 = new com.spire.presentation.packages.sprwna((java.math.BigInteger[])((com.spire.presentation.packages.sprzra.spr_u222E__u2021_((java.math.BigInteger[])(recoveredValue3), (int)(recoveredValue8)))));
         com.spire.presentation.packages.sprwna recoveredValue20 = recoveredValue19;
         com.spire.presentation.packages.sprwna recoveredValue23 = new com.spire.presentation.packages.sprwna((java.math.BigInteger[])((com.spire.presentation.packages.sprzra.spr_u2544__u201D_((java.math.BigInteger[])(recoveredValue3), (int)(recoveredValue8), (int)(recoveredValue6)))));
         com.spire.presentation.packages.sprwna recoveredValue24 = recoveredValue23;
         java.lang.Object recoveredValue25 = ((com.spire.presentation.packages.sprwna)(recoveredValue12)).clone();
         com.spire.presentation.packages.sprwna recoveredValue26 = (com.spire.presentation.packages.sprwna)(recoveredValue25);
         com.spire.presentation.packages.sprwna recoveredValue27 = recoveredValue26;
         ((com.spire.presentation.packages.sprwna)(recoveredValue27)).spr_u2546__u2021_((com.spire.presentation.packages.sprwna)(recoveredValue16));
         java.lang.Object recoveredValue28 = ((com.spire.presentation.packages.sprwna)(recoveredValue20)).clone();
         com.spire.presentation.packages.sprwna recoveredValue29 = (com.spire.presentation.packages.sprwna)(recoveredValue28);
         com.spire.presentation.packages.sprwna recoveredValue30 = recoveredValue29;
         ((com.spire.presentation.packages.sprwna)(recoveredValue30)).spr_u2546__u2021_((com.spire.presentation.packages.sprwna)(recoveredValue24));
         com.spire.presentation.packages.sprwna recoveredValue31 = recoveredValue12.spr_u258A__u2021_((com.spire.presentation.packages.sprwna)(recoveredValue20));
         com.spire.presentation.packages.sprwna recoveredValue32 = recoveredValue31;
         com.spire.presentation.packages.sprwna recoveredValue33 = recoveredValue16.spr_u258A__u2021_((com.spire.presentation.packages.sprwna)(recoveredValue24));
         com.spire.presentation.packages.sprwna recoveredValue34 = recoveredValue33;
         com.spire.presentation.packages.sprwna recoveredValue35 = recoveredValue27.spr_u258A__u2021_((com.spire.presentation.packages.sprwna)(recoveredValue30));
         com.spire.presentation.packages.sprwna recoveredValue36 = recoveredValue35;
         ((com.spire.presentation.packages.sprwna)(recoveredValue36)).spr_u2518__u2020_((com.spire.presentation.packages.sprwna)(recoveredValue32));
         ((com.spire.presentation.packages.sprwna)(recoveredValue36)).spr_u2518__u2020_((com.spire.presentation.packages.sprwna)(recoveredValue34));
         com.spire.presentation.packages.sprwna recoveredValue40 = new com.spire.presentation.packages.sprwna((int)(((((2 * recoveredValue6)) - 1))));
         com.spire.presentation.packages.sprwna recoveredValue41 = recoveredValue40;
         int recoveredValue42 = 0;
         int recoveredValue43 = (int)(recoveredValue42);
         int recoveredValue44 = (int)(0);
         looprecoveredValue45: while (true) {
            java.math.BigInteger[] recoveredValue46 = ((com.spire.presentation.packages.sprwna)(recoveredValue32)).spr_u201D_;
            int recoveredValue47 = recoveredValue46.length;
            if (recoveredValue44 >= recoveredValue47) {
               int recoveredValue48 = 0;
               int recoveredValue49 = (int)(recoveredValue48);
               int recoveredValue50 = (int)(0);
               looprecoveredValue51: while (true) {
                  java.math.BigInteger[] recoveredValue52 = ((com.spire.presentation.packages.sprwna)(recoveredValue36)).spr_u201D_;
                  int recoveredValue53 = recoveredValue52.length;
                  if (recoveredValue50 >= recoveredValue53) {
                     int recoveredValue54 = 0;
                     int recoveredValue55 = (int)(recoveredValue54);
                     int recoveredValue56 = (int)(0);
                     looprecoveredValue57: while (true) {
                        java.math.BigInteger[] recoveredValue58 = ((com.spire.presentation.packages.sprwna)(recoveredValue34)).spr_u201D_;
                        int recoveredValue59 = recoveredValue58.length;
                        if (recoveredValue56 >= recoveredValue59) {
                           return (com.spire.presentation.packages.sprwna)(recoveredValue41);
                        } else {
                           java.math.BigInteger[] recoveredValue60 = ((com.spire.presentation.packages.sprwna)(recoveredValue41)).spr_u201D_;
                           int recoveredValue61 = (2 * recoveredValue8);
                           int recoveredValue62 = (recoveredValue61 + recoveredValue55);
                           java.math.BigInteger[] recoveredValue63 = ((com.spire.presentation.packages.sprwna)(recoveredValue41)).spr_u201D_;
                           int recoveredValue64 = (2 * recoveredValue8);
                           int recoveredValue65 = (recoveredValue64 + recoveredValue55);
                           java.math.BigInteger recoveredValue66 = recoveredValue63[recoveredValue65];
                           java.math.BigInteger[] recoveredValue67 = ((com.spire.presentation.packages.sprwna)(recoveredValue34)).spr_u201D_;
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
                     java.math.BigInteger[] recoveredValue73 = ((com.spire.presentation.packages.sprwna)(recoveredValue41)).spr_u201D_;
                     int recoveredValue74 = (recoveredValue8 + recoveredValue49);
                     java.math.BigInteger[] recoveredValue75 = ((com.spire.presentation.packages.sprwna)(recoveredValue41)).spr_u201D_;
                     int recoveredValue76 = (recoveredValue8 + recoveredValue49);
                     java.math.BigInteger recoveredValue77 = recoveredValue75[recoveredValue76];
                     java.math.BigInteger[] recoveredValue78 = ((com.spire.presentation.packages.sprwna)(recoveredValue36)).spr_u201D_;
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
               java.math.BigInteger[] recoveredValue84 = ((com.spire.presentation.packages.sprwna)(recoveredValue41)).spr_u201D_;
               java.math.BigInteger[] recoveredValue85 = ((com.spire.presentation.packages.sprwna)(recoveredValue32)).spr_u201D_;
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
         java.math.BigInteger[] recoveredValue90 = ((com.spire.presentation.packages.sprwna)(this)).spr_u201D_;
         java.math.BigInteger[] recoveredValue91 = com.spire.presentation.packages.sprzra.spr_u2533__u201D_((java.math.BigInteger[])(recoveredValue90));
         java.math.BigInteger[] recoveredValue92 = recoveredValue91;
         int recoveredValue93 = 0;
         int recoveredValue94 = (int)(recoveredValue93);
         int recoveredValue95 = (int)(0);
         looprecoveredValue96: while (true) {
            java.math.BigInteger[] recoveredValue97 = ((com.spire.presentation.packages.sprwna)(this)).spr_u201D_;
            int recoveredValue98 = recoveredValue97.length;
            if (recoveredValue95 >= recoveredValue98) {
               com.spire.presentation.packages.sprwna recoveredValue100 = new com.spire.presentation.packages.sprwna((java.math.BigInteger[])(recoveredValue92));
               return (com.spire.presentation.packages.sprwna)(recoveredValue100);
            } else {
               java.math.BigInteger recoveredValue101 = recoveredValue92[recoveredValue94];
               java.math.BigInteger[] recoveredValue102 = ((com.spire.presentation.packages.sprwna)(arg0)).spr_u201D_;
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
