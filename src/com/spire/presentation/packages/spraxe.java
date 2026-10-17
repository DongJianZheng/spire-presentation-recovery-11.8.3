package com.spire.presentation.packages;

import java.math.BigDecimal;
import java.math.BigInteger;

public class spraxe {
   public BigDecimal[] spr_u203C_;
   private static final BigDecimal spr_u201D_ = new BigDecimal("0.5");
   private static final BigDecimal spr_u2031_ = new BigDecimal("0");

   public spraxe spr_u2541_/* $VF was: spr╁ */(sprsgf sprsgf) {
      return this.spr_u2508__u222E_/* $VF was: spr┈∮ */(new spraxe(sprsgf));
   }

   public spraxe(int i) {
      BigDecimal[] abigdecimal = new BigDecimal[i];
      boolean flag = true;
      this.spr_u203C_ = abigdecimal;

      int j;
      for (int k = j = 0; k < i; k = j) {
         this.spr_u203C_[j++] = spr_u2031_;
      }
   }

   @Override
   public Object clone() {
      return new spraxe((BigDecimal[])this.spr_u203C_.clone());
   }

   public spraxe(BigDecimal[] abigdecimal) {
      this.spr_u203C_ = abigdecimal;
   }

   public void spr_u2505__u2020_/* $VF was: spr┅† */() {
      int i;
      for (int j = i = 0; j < this.spr_u203C_.length; j = i) {
         BigDecimal[] abigdecimal = this.spr_u203C_;
         int k = i;
         BigDecimal bigdecimal = this.spr_u203C_[i].multiply(spr_u201D_);
         i++;
         abigdecimal[k] = bigdecimal;
      }
   }

   public spraxe spr_u2508__u222E_/* $VF was: spr┈∮ */(spraxe spraxe) {
      int i = this.spr_u203C_.length;
      if (spraxe.spr_u203C_.length != i) {
         throw new IllegalArgumentException(
            sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "*\u0019\t\u000e\u0001\u001eD\u0003\u0002L\u0007\u0003\u0001\n\u0002\u0005\u0007\u0005\u0001\u0002\u0010\u001fD\u0001\u0011\u001f\u0010L\u0006\tD\u0018\f\tD\u001f\u0005\u0001\u0001"
            )
         );
      }

      spraxe spraxex;
      if ((spraxex = this.spr_u2533__u222E_/* $VF was: spr┳∮ */(spraxe)).spr_u203C_.length > i) {
         int j;
         for (int k = j = i; k < spraxex.spr_u203C_.length; k = j) {
            BigDecimal[] abigdecimal = spraxex.spr_u203C_;
            int l = j - i;
            BigDecimal bigdecimal = spraxex.spr_u203C_[j - i].add(spraxex.spr_u203C_[j]);
            j++;
            abigdecimal[l] = bigdecimal;
         }

         spraxex.spr_u203C_ = this.spr_u25CD__u2021_/* $VF was: spr◍‡ */(spraxex.spr_u203C_, i);
      }

      return spraxex;
   }

   public BigDecimal[] spr_u2516__u2020_/* $VF was: spr┖† */() {
      BigDecimal[] abigdecimal1 = new BigDecimal[this.spr_u203C_.length];
      boolean flag = true;
      BigDecimal[] abigdecimal = abigdecimal1;
      System.arraycopy(this.spr_u203C_, 0, abigdecimal, 0, this.spr_u203C_.length);
      return abigdecimal;
   }

   public void spr_u2590__u222D_/* $VF was: spr▐∭ */(spraxe spraxe) {
      if (spraxe.spr_u203C_.length > this.spr_u203C_.length) {
         int i = this.spr_u203C_.length;
         this.spr_u203C_ = this.spr_u25CD__u2021_/* $VF was: spr◍‡ */(this.spr_u203C_, spraxe.spr_u203C_.length);

         int j;
         for (int j1 = j = i; j1 < this.spr_u203C_.length; j1 = j) {
            this.spr_u203C_[j++] = spr_u2031_;
         }
      }

      int k;
      for (int l = k = 0; l < spraxe.spr_u203C_.length; l = k) {
         BigDecimal[] abigdecimal = this.spr_u203C_;
         BigDecimal bigdecimal = this.spr_u203C_[k];
         int i1 = k;
         bigdecimal = bigdecimal.subtract(spraxe.spr_u203C_[k]);
         k++;
         abigdecimal[i1] = bigdecimal;
      }
   }

   public void spr_u2447__u222E_/* $VF was: spr⑇∮ */(spraxe spraxe) {
      if (spraxe.spr_u203C_.length > this.spr_u203C_.length) {
         int i = this.spr_u203C_.length;
         this.spr_u203C_ = this.spr_u25CD__u2021_/* $VF was: spr◍‡ */(this.spr_u203C_, spraxe.spr_u203C_.length);

         int j;
         for (int j1 = j = i; j1 < this.spr_u203C_.length; j1 = j) {
            this.spr_u203C_[j++] = spr_u2031_;
         }
      }

      int k;
      for (int l = k = 0; l < spraxe.spr_u203C_.length; l = k) {
         BigDecimal[] abigdecimal = this.spr_u203C_;
         BigDecimal bigdecimal = this.spr_u203C_[k];
         int i1 = k;
         bigdecimal = bigdecimal.add(spraxe.spr_u203C_[k]);
         k++;
         abigdecimal[i1] = bigdecimal;
      }
   }

   public spraxe(sprsgf sprsgf) {
      int i = sprsgf.spr_u201D_.length;
      BigDecimal[] abigdecimal1 = new BigDecimal[i];
      boolean flag = true;
      this.spr_u203C_ = abigdecimal1;

      int j;
      for (int l = j = 0; l < i; l = j) {
         BigDecimal[] abigdecimal = this.spr_u203C_;
         int k = j;
         BigDecimal bigdecimal = new BigDecimal(sprsgf.spr_u201D_[j]);
         j++;
         abigdecimal[k] = bigdecimal;
      }
   }

   public sprsgf spr_u2153__u2021_/* $VF was: spr⅓‡ */() {
      int i = this.spr_u203C_.length;
      sprsgf sprsgf = new sprsgf(i);

      int j;
      for (int k = j = 0; k < i; k = j) {
         BigInteger[] abiginteger = sprsgf.spr_u201D_;
         int l = j;
         BigInteger biginteger = this.spr_u203C_[j].setScale(0, 6).toBigInteger();
         j++;
         abiginteger[l] = biginteger;
      }

      return sprsgf;
   }

   private BigDecimal[] spr_u25CD__u2021_(BigDecimal[] arg0, int arg1) {
      BigDecimal[] var10000 = new BigDecimal[arg1];
      boolean var10002 = true;
      BigDecimal[] var3 = var10000;
      System.arraycopy(arg0, 0, var3, 0, arg0.length < arg1 ? arg0.length : arg1);
      return var3;
   }

   private com.spire.presentation.packages.spraxe spr_u2533__u222E_(com.spire.presentation.packages.spraxe arg0) {
      java.math.BigDecimal[] recoveredValue0 = ((com.spire.presentation.packages.spraxe)(this)).spr_u203C_;
      java.math.BigDecimal[] recoveredValue1 = recoveredValue0;
      java.math.BigDecimal[] recoveredValue2 = ((com.spire.presentation.packages.spraxe)(arg0)).spr_u203C_;
      java.math.BigDecimal[] recoveredValue3 = recoveredValue2;
      java.math.BigDecimal[] recoveredValue4 = ((com.spire.presentation.packages.spraxe)(arg0)).spr_u203C_;
      int recoveredValue5 = recoveredValue4.length;
      int recoveredValue6 = recoveredValue5;
      if (recoveredValue5 > 1) {
         int recoveredValue7 = (recoveredValue6 / 2);
         int recoveredValue8 = recoveredValue7;
         com.spire.presentation.packages.spraxe recoveredValue11 = new com.spire.presentation.packages.spraxe((java.math.BigDecimal[])((this.spr_u25CD__u2021_((java.math.BigDecimal[])(recoveredValue1), (int)(recoveredValue8)))));
         com.spire.presentation.packages.spraxe recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.spraxe recoveredValue15 = new com.spire.presentation.packages.spraxe((java.math.BigDecimal[])((this.spr_u2553__u2021_((java.math.BigDecimal[])(recoveredValue1), (int)(recoveredValue8), (int)(recoveredValue6)))));
         com.spire.presentation.packages.spraxe recoveredValue16 = recoveredValue15;
         com.spire.presentation.packages.spraxe recoveredValue19 = new com.spire.presentation.packages.spraxe((java.math.BigDecimal[])((this.spr_u25CD__u2021_((java.math.BigDecimal[])(recoveredValue3), (int)(recoveredValue8)))));
         com.spire.presentation.packages.spraxe recoveredValue20 = recoveredValue19;
         com.spire.presentation.packages.spraxe recoveredValue23 = new com.spire.presentation.packages.spraxe((java.math.BigDecimal[])((this.spr_u2553__u2021_((java.math.BigDecimal[])(recoveredValue3), (int)(recoveredValue8), (int)(recoveredValue6)))));
         com.spire.presentation.packages.spraxe recoveredValue24 = recoveredValue23;
         java.lang.Object recoveredValue25 = ((com.spire.presentation.packages.spraxe)(recoveredValue12)).clone();
         com.spire.presentation.packages.spraxe recoveredValue26 = (com.spire.presentation.packages.spraxe)(recoveredValue25);
         com.spire.presentation.packages.spraxe recoveredValue27 = recoveredValue26;
         ((com.spire.presentation.packages.spraxe)(recoveredValue27)).spr_u2447__u222E_((com.spire.presentation.packages.spraxe)(recoveredValue16));
         java.lang.Object recoveredValue28 = ((com.spire.presentation.packages.spraxe)(recoveredValue20)).clone();
         com.spire.presentation.packages.spraxe recoveredValue29 = (com.spire.presentation.packages.spraxe)(recoveredValue28);
         com.spire.presentation.packages.spraxe recoveredValue30 = recoveredValue29;
         ((com.spire.presentation.packages.spraxe)(recoveredValue30)).spr_u2447__u222E_((com.spire.presentation.packages.spraxe)(recoveredValue24));
         com.spire.presentation.packages.spraxe recoveredValue31 = recoveredValue12.spr_u2533__u222E_((com.spire.presentation.packages.spraxe)(recoveredValue20));
         com.spire.presentation.packages.spraxe recoveredValue32 = recoveredValue31;
         com.spire.presentation.packages.spraxe recoveredValue33 = recoveredValue16.spr_u2533__u222E_((com.spire.presentation.packages.spraxe)(recoveredValue24));
         com.spire.presentation.packages.spraxe recoveredValue34 = recoveredValue33;
         com.spire.presentation.packages.spraxe recoveredValue35 = recoveredValue27.spr_u2533__u222E_((com.spire.presentation.packages.spraxe)(recoveredValue30));
         com.spire.presentation.packages.spraxe recoveredValue36 = recoveredValue35;
         ((com.spire.presentation.packages.spraxe)(recoveredValue36)).spr_u2590__u222D_((com.spire.presentation.packages.spraxe)(recoveredValue32));
         ((com.spire.presentation.packages.spraxe)(recoveredValue36)).spr_u2590__u222D_((com.spire.presentation.packages.spraxe)(recoveredValue34));
         com.spire.presentation.packages.spraxe recoveredValue40 = new com.spire.presentation.packages.spraxe((int)(((((2 * recoveredValue6)) - 1))));
         com.spire.presentation.packages.spraxe recoveredValue41 = recoveredValue40;
         int recoveredValue42 = 0;
         int recoveredValue43 = (int)(recoveredValue42);
         int recoveredValue44 = (int)(0);
         looprecoveredValue45: while (true) {
            java.math.BigDecimal[] recoveredValue46 = ((com.spire.presentation.packages.spraxe)(recoveredValue32)).spr_u203C_;
            int recoveredValue47 = recoveredValue46.length;
            if (recoveredValue44 >= recoveredValue47) {
               int recoveredValue48 = 0;
               int recoveredValue49 = (int)(recoveredValue48);
               int recoveredValue50 = (int)(0);
               looprecoveredValue51: while (true) {
                  java.math.BigDecimal[] recoveredValue52 = ((com.spire.presentation.packages.spraxe)(recoveredValue36)).spr_u203C_;
                  int recoveredValue53 = recoveredValue52.length;
                  if (recoveredValue50 >= recoveredValue53) {
                     int recoveredValue54 = 0;
                     int recoveredValue55 = (int)(recoveredValue54);
                     int recoveredValue56 = (int)(0);
                     looprecoveredValue57: while (true) {
                        java.math.BigDecimal[] recoveredValue58 = ((com.spire.presentation.packages.spraxe)(recoveredValue34)).spr_u203C_;
                        int recoveredValue59 = recoveredValue58.length;
                        if (recoveredValue56 >= recoveredValue59) {
                           return (com.spire.presentation.packages.spraxe)(recoveredValue41);
                        } else {
                           java.math.BigDecimal[] recoveredValue60 = ((com.spire.presentation.packages.spraxe)(recoveredValue41)).spr_u203C_;
                           int recoveredValue61 = (2 * recoveredValue8);
                           int recoveredValue62 = (recoveredValue61 + recoveredValue55);
                           java.math.BigDecimal[] recoveredValue63 = ((com.spire.presentation.packages.spraxe)(recoveredValue41)).spr_u203C_;
                           int recoveredValue64 = (2 * recoveredValue8);
                           int recoveredValue65 = (recoveredValue64 + recoveredValue55);
                           java.math.BigDecimal recoveredValue66 = recoveredValue63[recoveredValue65];
                           java.math.BigDecimal[] recoveredValue67 = ((com.spire.presentation.packages.spraxe)(recoveredValue34)).spr_u203C_;
                           java.math.BigDecimal recoveredValue68 = recoveredValue67[recoveredValue55];
                           java.math.BigDecimal recoveredValue69 = ((java.math.BigDecimal)(recoveredValue66)).add((java.math.BigDecimal)(recoveredValue68));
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
                     java.math.BigDecimal[] recoveredValue73 = ((com.spire.presentation.packages.spraxe)(recoveredValue41)).spr_u203C_;
                     int recoveredValue74 = (recoveredValue8 + recoveredValue49);
                     java.math.BigDecimal[] recoveredValue75 = ((com.spire.presentation.packages.spraxe)(recoveredValue41)).spr_u203C_;
                     int recoveredValue76 = (recoveredValue8 + recoveredValue49);
                     java.math.BigDecimal recoveredValue77 = recoveredValue75[recoveredValue76];
                     java.math.BigDecimal[] recoveredValue78 = ((com.spire.presentation.packages.spraxe)(recoveredValue36)).spr_u203C_;
                     java.math.BigDecimal recoveredValue79 = recoveredValue78[recoveredValue49];
                     java.math.BigDecimal recoveredValue80 = ((java.math.BigDecimal)(recoveredValue77)).add((java.math.BigDecimal)(recoveredValue79));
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
               java.math.BigDecimal[] recoveredValue84 = ((com.spire.presentation.packages.spraxe)(recoveredValue41)).spr_u203C_;
               java.math.BigDecimal[] recoveredValue85 = ((com.spire.presentation.packages.spraxe)(recoveredValue32)).spr_u203C_;
               java.math.BigDecimal recoveredValue86 = recoveredValue85[recoveredValue43];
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
         java.math.BigDecimal[] recoveredValue90 = ((com.spire.presentation.packages.spraxe)(this)).spr_u203C_;
         java.lang.Object recoveredValue91 = ((java.math.BigDecimal[])(recoveredValue90)).clone();
         java.math.BigDecimal[] recoveredValue92 = (java.math.BigDecimal[])(recoveredValue91);
         java.math.BigDecimal[] recoveredValue93 = recoveredValue92;
         int recoveredValue94 = 0;
         int recoveredValue95 = (int)(recoveredValue94);
         int recoveredValue96 = (int)(0);
         looprecoveredValue97: while (true) {
            java.math.BigDecimal[] recoveredValue98 = ((com.spire.presentation.packages.spraxe)(this)).spr_u203C_;
            int recoveredValue99 = recoveredValue98.length;
            if (recoveredValue96 >= recoveredValue99) {
               com.spire.presentation.packages.spraxe recoveredValue101 = new com.spire.presentation.packages.spraxe((java.math.BigDecimal[])(recoveredValue93));
               return (com.spire.presentation.packages.spraxe)(recoveredValue101);
            } else {
               java.math.BigDecimal recoveredValue102 = recoveredValue93[recoveredValue95];
               java.math.BigDecimal[] recoveredValue103 = ((com.spire.presentation.packages.spraxe)(arg0)).spr_u203C_;
               java.math.BigDecimal recoveredValue104 = recoveredValue103[0];
               java.math.BigDecimal recoveredValue105 = ((java.math.BigDecimal)(recoveredValue102)).multiply((java.math.BigDecimal)(recoveredValue104));
               int recoveredValue106 = recoveredValue95 + (1);
               ((java.lang.Object[])(recoveredValue93))[recoveredValue95] = recoveredValue105;
               int recoveredValue107 = (int)(recoveredValue106);
               int recoveredValue108 = (int)(recoveredValue106);
               recoveredValue95 = recoveredValue107;
               recoveredValue96 = recoveredValue108;
               continue looprecoveredValue97;
            }
         }
      }
   }

   private java.math.BigDecimal[] spr_u2553__u2021_(java.math.BigDecimal[] arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg2 - arg1);
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (arg2 - arg1);
      java.math.BigDecimal[] recoveredValue3 = new java.math.BigDecimal[recoveredValue2];
      java.math.BigDecimal[] recoveredValue4 = recoveredValue3;
      int recoveredValue5 = arg0.length;
      int recoveredValue6 = (recoveredValue5 - arg1);
      if (recoveredValue6 >= recoveredValue1) {
         java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(recoveredValue4), (int)(0), (int)(recoveredValue1));
         return (java.math.BigDecimal[])(recoveredValue4);
      } else {
         int recoveredValue7 = arg0.length;
         int recoveredValue8 = (recoveredValue7 - arg1);
         java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(recoveredValue4), (int)(0), (int)(recoveredValue8));
         return (java.math.BigDecimal[])(recoveredValue4);
      }
   }
}
