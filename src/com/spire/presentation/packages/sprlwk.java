package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprlwk implements sprii {
   private static final BigInteger spr_u201D_ = BigInteger.valueOf(1L);
   private sprzlk spr_u2031_;

   @Override
   public void spr_u253A_/* $VF was: spr┺ */(sprgye sprgye) {
      this.spr_u2031_ = (sprzlk)sprgye;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(
         new sprfdl(
            sprdcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bu\bm,_\u000eC'"), sprrkl.spr_u2584__u246B_/* $VF was: spr▄⑫ */(sprgye.spr_u251B__u2046_/* $VF was: spr┛⁆ */()), null, spriil.spr_u2018_
         )
      );
   }

   public boolean spr_u25A1__u2446_/* $VF was: spr□⑆ */(BigInteger biginteger) {
      int i = spr_u2013__u2327_/* $VF was: spr–⌧ */(biginteger.bitLength(), this.spr_u2031_.spr_u2328__uFE3B_/* $VF was: spr⌨︻ */());
      return !sprwoh.spr_u252F__u233B_/* $VF was: spr┯⌻ */(biginteger) && sprwoh.spr_u2517__u233B_/* $VF was: spr┗⌻ */(biginteger, this.spr_u2031_.spr_u257D__u2046_/* $VF was: spr╽⁆ */(), i);
   }

   @Override
   public sprsil spr_u2503_/* $VF was: spr┃ */() {
      sprsil sprsil = null;
      boolean flag = false;
      int i;
      int j = ((i = this.spr_u2031_.spr_u251B__u2046_/* $VF was: spr┛⁆ */()) + 1) / 2;
      int k = i - j;
      int l;
      if ((l = i / 2 - 100) < i / 3) {
         l = i / 3;
      }

      int i1 = i >> 2;
      BigInteger biginteger = BigInteger.valueOf(2L).pow(i / 2);
      BigInteger biginteger1 = spr_u201D_.shiftLeft(i - 1);
      BigInteger biginteger2 = spr_u201D_.shiftLeft(l);
      boolean flag1 = flag;

      label45:
      while (!flag1) {
         BigInteger biginteger7 = this.spr_u2031_.spr_u2157__uFE34_/* $VF was: spr⅗︴ */();
         BigInteger biginteger3 = this.spr_u215A__u2447_/* $VF was: spr⅚⑇ */(j, biginteger7, biginteger1);

         while (true) {
            sprlwk sprlwk = this;

            BigInteger biginteger4;
            BigInteger biginteger11;
            while ((biginteger11 = (biginteger4 = sprlwk.spr_u215A__u2447_/* $VF was: spr⅚⑇ */(k, biginteger7, biginteger1)).subtract(biginteger3).abs()).bitLength() >= l) {
               if (biginteger11.compareTo(biginteger2) <= 0) {
                  sprlwk = this;
               } else {
                  BigInteger biginteger5;
                  if ((biginteger5 = biginteger3.multiply(biginteger4)).bitLength() != i) {
                     biginteger3 = biginteger3.max(biginteger4);
                     sprlwk = this;
                  } else {
                     if (sprdvh.spr_u2592__u203B_/* $VF was: spr▒※ */(biginteger5) >= i1) {
                        if (biginteger3.compareTo(biginteger4) < 0) {
                           BigInteger biginteger14 = biginteger3;
                           biginteger3 = biginteger4;
                           biginteger4 = biginteger14;
                        }

                        BigInteger biginteger8 = biginteger3.subtract(spr_u201D_);
                        BigInteger biginteger9 = biginteger4.subtract(spr_u201D_);
                        BigInteger biginteger10 = biginteger8.divide(biginteger8.gcd(biginteger9)).multiply(biginteger9);
                        BigInteger biginteger6;
                        if ((biginteger6 = biginteger7.modInverse(biginteger10)).compareTo(biginteger) <= 0) {
                           flag1 = flag;
                        } else {
                           flag = true;
                           biginteger11 = biginteger6.remainder(biginteger8);
                           BigInteger biginteger12 = biginteger6.remainder(biginteger9);
                           BigInteger biginteger13 = sprhdf.spr_u2502__u222C_/* $VF was: spr│∬ */(biginteger3, biginteger4);
                           sprsil = new sprsil(
                              new sprkik(false, biginteger5, biginteger7, true),
                              new sprkhk(biginteger5, biginteger7, biginteger6, biginteger3, biginteger4, biginteger11, biginteger12, biginteger13, true)
                           );
                           flag1 = flag;
                        }
                        continue label45;
                     }

                     sprlwk = this;
                     biginteger3 = this.spr_u215A__u2447_/* $VF was: spr⅚⑇ */(j, biginteger7, biginteger1);
                  }
               }
            }
         }
      }

      return sprsil;
   }

   public BigInteger spr_u215A__u2447_/* $VF was: spr⅚⑇ */(int i, BigInteger biginteger, BigInteger biginteger1) {
      int j;
      for (int k = j = 0; k != 5 * i; k = ++j) {
         BigInteger biginteger2;
         if (!(biginteger2 = sprhdf.spr_u2158__u222C_/* $VF was: spr⅘∬ */(i, 1, this.spr_u2031_.spr_u257D__u2046_/* $VF was: spr╽⁆ */())).mod(biginteger).equals(spr_u201D_)
            && biginteger2.multiply(biginteger2).compareTo(biginteger1) >= 0
            && this.spr_u25A1__u2446_/* $VF was: spr□⑆ */(biginteger2)
            && biginteger.gcd(biginteger2.subtract(spr_u201D_)).equals(spr_u201D_)) {
            return biginteger2;
         }
      }

      throw new IllegalStateException(
         sprdmo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "H\u0019\\\u0015Q\u0012\u001d\u0003RWZ\u0012S\u0012O\u0016I\u0012\u001d\u0007O\u001eP\u0012\u001d\u0019H\u001a_\u0012OW[\u0018OWo$|WV\u0012D"
         )
      );
   }

   private static int spr_u2013__u2327_(int arg0, int arg1) {
      if (arg0 < 1536) {
         if (arg0 < 1024) {
            if (arg0 < 512) {
               if (arg1 > 80) {
                  int recoveredValue0 = (arg1 - 80);
                  int recoveredValue1 = (recoveredValue0 + 1);
                  int recoveredValue2 = (recoveredValue1 / 2);
                  int recoveredValue3 = (40 + recoveredValue2);
                  return (int)(recoveredValue3);
               } else {
                  return (int)(40);
               }
            } else {
               if (arg1 > 80) {
                  if (arg1 > 100) {
                     int recoveredValue4 = (arg1 - 100);
                     int recoveredValue5 = (recoveredValue4 + 1);
                     int recoveredValue6 = (recoveredValue5 / 2);
                     int recoveredValue7 = (7 + recoveredValue6);
                     return (int)(recoveredValue7);
                  } else {
                     return (int)(7);
                  }
               } else {
                  return (int)(5);
               }
            }
         } else {
            if (arg1 > 100) {
               if (arg1 > 112) {
                  int recoveredValue8 = (arg1 - 112);
                  int recoveredValue9 = (recoveredValue8 + 1);
                  int recoveredValue10 = (recoveredValue9 / 2);
                  int recoveredValue11 = (5 + recoveredValue10);
                  return (int)(recoveredValue11);
               } else {
                  return (int)(5);
               }
            } else {
               return (int)(4);
            }
         }
      } else {
         if (arg1 > 100) {
            if (arg1 > 128) {
               int recoveredValue12 = (arg1 - 128);
               int recoveredValue13 = (recoveredValue12 + 1);
               int recoveredValue14 = (recoveredValue13 / 2);
               int recoveredValue15 = (4 + recoveredValue14);
               return (int)(recoveredValue15);
            } else {
               return (int)(4);
            }
         } else {
            return (int)(3);
         }
      }
   }
}
