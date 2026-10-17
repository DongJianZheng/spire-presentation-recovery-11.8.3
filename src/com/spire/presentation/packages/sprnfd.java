package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Vector;

public class sprnfd implements spry {
   private sprxjd spr_u203C_;
   private static int[] spr_u201D_;
   private static final BigInteger spr_u2031_ = BigInteger.valueOf(1L);

   @Override
   public sprwnd spr_u2503_/* $VF was: spr┃ */() {
      int i = this.spr_u203C_.spr_u251B__u2046_/* $VF was: spr┛⁆ */();
      SecureRandom securerandom = this.spr_u203C_.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      int j = this.spr_u203C_.spr_u2328__uFE3B_/* $VF was: spr⌨︻ */();
      boolean flag;
      if (flag = this.spr_u203C_.spr_u2531__uFE3B_/* $VF was: spr┱︻ */()) {
         System.out
            .println(
               new StringBuilder()
                  .insert(0, sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0011N\u0017R\u001dT\u0013\u001a\u0012S\u0006I\u0000\u001a"))
                  .append(this.spr_u203C_.spr_u25A9__uFE34_/* $VF was: spr▩︴ */())
                  .append(sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("ri p?|!7"))
                  .toString()
            );
      }

      Vector vector = spr_u322F__u20E0__uFE3C_/* $VF was: spr㈯⃠︼ */(spr_u21A1__uFE3C_/* $VF was: spr↡︼ */(this.spr_u203C_.spr_u25A9__uFE34_/* $VF was: spr▩︴ */()), securerandom);
      BigInteger biginteger = spr_u2031_;
      BigInteger biginteger1 = spr_u2031_;

      int k;
      for (int i3 = k = 0; i3 < vector.size() / 2; i3 = k) {
         Object object1 = vector.elementAt(k);
         k++;
         biginteger = biginteger.multiply((BigInteger)object1);
      }

      for (int l1 = k = vector.size() / 2; l1 < vector.size(); l1 = k) {
         Object object = vector.elementAt(k);
         k++;
         biginteger1 = biginteger1.multiply((BigInteger)object);
      }

      BigInteger biginteger15 = biginteger.multiply(biginteger1);
      int l;
      BigInteger biginteger2 = spr_u2554__uFE3C_/* $VF was: spr╔︼ */((l = i - biginteger15.bitLength() - 48) / 2 + 1, j, securerandom);
      BigInteger biginteger3 = spr_u2554__uFE3C_/* $VF was: spr╔︼ */(l / 2 + 1, j, securerandom);
      long i1 = 0L;
      if (flag) {
         System.out.println(sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013_\u001a_\u0006[\u0000S\u001a]TJT[\u001a^TK"));
      }

      BigInteger biginteger8 = biginteger2.multiply(biginteger).shiftLeft(1);
      BigInteger biginteger9 = biginteger3.multiply(biginteger1).shiftLeft(1);

      label142:
      while (true) {
         long i2 = i1;

         while (true) {
            i1 = i2 + 1L;
            BigInteger biginteger4;
            BigInteger biginteger6;
            if (!(biginteger6 = (biginteger4 = spr_u2554__uFE3C_/* $VF was: spr╔︼ */(24, j, securerandom)).multiply(biginteger8).add(spr_u2031_)).isProbablePrime(j)) {
               i2 = i1;
            } else {
               while (true) {
                  BigInteger biginteger5 = spr_u2554__uFE3C_/* $VF was: spr╔︼ */(24, j, securerandom);
                  if (!biginteger4.equals(biginteger5)) {
                     BigInteger biginteger7;
                     if ((biginteger7 = biginteger5.multiply(biginteger9).add(spr_u2031_)).isProbablePrime(j)) {
                        if (!biginteger15.gcd(biginteger4.multiply(biginteger5)).equals(spr_u2031_)) {
                           i2 = i1;
                        } else {
                           if (biginteger6.multiply(biginteger7).bitLength() >= i) {
                              if (flag) {
                                 System.out
                                    .println(
                                       new StringBuilder()
                                          .insert(0, sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("w7|6|69"))
                                          .append(i1)
                                          .append(
                                             sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                                                "\u001a\u0000H\u001d_\u0007\u001a\u0000UT]\u0011T\u0011H\u0015N\u0011\u001a\u0004\u001a\u0015T\u0010\u001a\u0005\u0014"
                                             )
                                          )
                                          .toString()
                                    );
                              }

                              BigInteger biginteger10 = biginteger6.multiply(biginteger7);
                              BigInteger biginteger11 = biginteger6.subtract(spr_u2031_).multiply(biginteger7.subtract(spr_u2031_));
                              i1 = 0L;
                              if (flag) {
                                 System.out.println(sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("5|<| x&p<~r~"));
                              }

                              while (true) {
                                 Vector vector1 = new Vector();

                                 int j1;
                                 for (int j2 = j1 = 0; j2 != vector.size(); j2 = ++j1) {
                                    BigInteger biginteger13 = (BigInteger)vector.elementAt(j1);
                                    BigInteger biginteger14 = biginteger11.divide(biginteger13);
                                    i2 = i1;

                                    while (true) {
                                       i1 = i2 + 1L;
                                       BigInteger biginteger12;
                                       if (!(biginteger12 = new BigInteger(i, j, securerandom)).modPow(biginteger14, biginteger10).equals(spr_u2031_)) {
                                          vector1.addElement(biginteger12);
                                          break;
                                       }

                                       i2 = i1;
                                    }
                                 }

                                 BigInteger biginteger16 = spr_u2031_;

                                 for (int k2 = j1 = 0; k2 < vector.size(); k2 = j1) {
                                    BigInteger biginteger17 = biginteger16.multiply(
                                       ((BigInteger)vector1.elementAt(j1)).modPow(biginteger15.divide((BigInteger)vector.elementAt(j1)), biginteger10)
                                    );
                                    j1++;
                                    biginteger16 = biginteger17.mod(biginteger10);
                                 }

                                 boolean flag1 = false;
      boolean flag2;
                                 int k1;
                                 int l2 = k1 = 0;

                                 while (true) {
                                    if (l2 >= vector.size()) {
                                       flag2 = flag1;
                                       break;
                                    }

                                    if (biginteger16.modPow(biginteger11.divide((BigInteger)vector.elementAt(k1)), biginteger10).equals(spr_u2031_)) {
                                       if (flag) {
                                          System.out
                                             .println(
                                                new StringBuilder()
                                                   .insert(0, sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("]TR\u0015ITU\u0006^\u0011HTJ\u001cS\\T]\u0015"))
                                                   .append(vector.elementAt(k1))
                                                   .append(sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013r~h9"))
                                                   .append(biginteger16)
                                                   .toString()
                                             );
                                       }

                                       flag2 = flag1 = true;
                                       break;
                                    }

                                    l2 = ++k1;
                                 }

                                 if (!flag2) {
                                    if (biginteger16.modPow(biginteger11.divide(BigInteger.valueOf(4L)), biginteger10).equals(spr_u2031_)) {
                                       if (flag) {
                                          System.out
                                             .println(
                                                new StringBuilder()
                                                   .insert(
                                                      0,
                                                      sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                                                         "\u0013\u001a\u001c[\u0007\u001a\u001bH\u0010_\u0006\u001a\u0004R\u001d\u0012\u001a\u0013[\u000e~\u001a\u0013\u0000"
                                                      )
                                                   )
                                                   .append(biginteger16)
                                                   .toString()
                                             );
                                       }
                                    } else if (biginteger16.modPow(biginteger11.divide(biginteger4), biginteger10).equals(spr_u2031_)) {
                                       if (flag) {
                                          System.out
                                             .println(
                                                new StringBuilder()
                                                   .insert(0, sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("59:x!9=k6| 9\"q;1<0}iu\u0013r~h9"))
                                                   .append(biginteger16)
                                                   .toString()
                                             );
                                       }
                                    } else if (biginteger16.modPow(biginteger11.divide(biginteger5), biginteger10).equals(spr_u2031_)) {
                                       if (flag) {
                                          System.out
                                             .println(
                                                new StringBuilder()
                                                   .insert(
                                                      0,
                                                      sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                                                         "\u0013\u001a\u001c[\u0007\u001a\u001bH\u0010_\u0006\u001a\u0004R\u001d\u0012\u001a\u0013[KS0T]N\u001a"
                                                      )
                                                   )
                                                   .append(biginteger16)
                                                   .toString()
                                             );
                                       }
                                    } else if (biginteger16.modPow(biginteger11.divide(biginteger2), biginteger10).equals(spr_u2031_)) {
                                       if (flag) {
                                          System.out
                                             .println(
                                                new StringBuilder()
                                                   .insert(0, sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("~rq3jrv }7kri:pzw{63\u0013r~h9"))
                                                   .append(biginteger16)
                                                   .toString()
                                             );
                                       }
                                    } else {
                                       if (!biginteger16.modPow(biginteger11.divide(biginteger3), biginteger10).equals(spr_u2031_)) {
                                          if (flag) {
                                             System.out
                                                .println(
                                                   new StringBuilder()
                                                      .insert(0, sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("w7|6|69"))
                                                      .append(i1)
                                                      .append(sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("TN\u0006S\u0011ITN\u001b\u001a\u0013_\u001a_\u0006[\u0000_T]"))
                                                      .toString()
                                                );
                                             System.out.println();
                                             System.out.println(sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f=l<}rw7nrW3z1x1q7J&| wrz;i:| 9$x p3{>|!#"));
                                             System.out
                                                .println(
                                                   new StringBuilder()
                                                      .insert(0, sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u0019[\u0018V$H\u001dW\u0011IN\u001a"))
                                                      .append(vector)
                                                      .toString()
                                                );
                                             System.out
                                                .println(
                                                   new StringBuilder()
                                                      .insert(0, sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("j;~?xh7|7|7|9"))
                                                      .append(biginteger15)
                                                      .append(sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u0012"))
                                                      .append(biginteger15.bitLength())
                                                      .append(sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("r{;m!0"))
                                                      .toString()
                                                );
                                             System.out
                                                .println(
                                                   new StringBuilder()
                                                      .insert(0, sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("[N\u0014Z\u0014Z\u0014Z\u0014Z\u0014Z\u001a"))
                                                      .append(biginteger2)
                                                      .toString()
                                                );
                                             System.out
                                                .println(
                                                   new StringBuilder()
                                                      .insert(0, sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("{h7|7|7|7|7|9"))
                                                      .append(biginteger3)
                                                      .toString()
                                                );
                                             System.out
                                                .println(
                                                   new StringBuilder()
                                                      .insert(0, sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("JS\u0000Z\u0014Z\u0014Z\u0014Z\u0014Z\u001a"))
                                                      .append(biginteger4)
                                                      .toString()
                                                );
                                             System.out
                                                .println(
                                                   new StringBuilder()
                                                      .insert(0, sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("hu#|7|7|7|7|9"))
                                                      .append(biginteger5)
                                                      .toString()
                                                );
                                             System.out
                                                .println(
                                                   new StringBuilder()
                                                      .insert(0, sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("JN\u0014Z\u0014Z\u0014Z\u0014Z\u0014Z\u001a"))
                                                      .append(biginteger6)
                                                      .toString()
                                                );
                                             System.out
                                                .println(
                                                   new StringBuilder()
                                                      .insert(0, sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("hh7|7|7|7|7|9"))
                                                      .append(biginteger7)
                                                      .toString()
                                                );
                                             System.out
                                                .println(
                                                   new StringBuilder()
                                                      .insert(0, sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("TN\u0014Z\u0014Z\u0014Z\u0014Z\u0014Z\u001a"))
                                                      .append(biginteger10)
                                                      .toString()
                                                );
                                             System.out
                                                .println(
                                                   new StringBuilder()
                                                      .insert(0, sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("i:pzw{#|7|7|9"))
                                                      .append(biginteger11)
                                                      .toString()
                                                );
                                             System.out
                                                .println(
                                                   new StringBuilder()
                                                      .insert(0, sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("]N\u0014Z\u0014Z\u0014Z\u0014Z\u0014Z\u001a"))
                                                      .append(biginteger16)
                                                      .toString()
                                                );
                                             System.out.println();
                                          }

                                          return new sprwnd(
                                             new sprakd(false, biginteger16, biginteger10, biginteger15.bitLength()),
                                             new sprpdd(biginteger16, biginteger10, biginteger15.bitLength(), vector, biginteger11)
                                          );
                                       }

                                       if (flag) {
                                          System.out
                                             .println(
                                                new StringBuilder()
                                                   .insert(
                                                      0, sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("]TR\u0015ITU\u0006^\u0011HTJ\u001cS\\T]\u0015\u00160T]N\u001a")
                                                   )
                                                   .append(biginteger16)
                                                   .toString()
                                             );
                                       }
                                    }
                                 }
                              }
                           }

                           if (!flag) {
                              continue label142;
                           }

                           System.out
                              .println(
                                 new StringBuilder()
                                    .insert(0, sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("9|+9!p(|rm=vrj?x>u|9\u0001q=l>}r{79"))
                                    .append(i)
                                    .append(sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u0016O\u0000\u001a\u001dIT[\u0017N\u0001[\u0018V\r\u001a"))
                                    .append(biginteger6.multiply(biginteger7).bitLength())
                                    .toString()
                              );
                           i2 = i1;
                        }
                        break;
                     }
                     continue;
                  }
               }
            }
         }
      }
   }

   @Override
   public void spr_u250D_/* $VF was: spr┍ */(sprccb sprccb) {
      this.spr_u203C_ = (sprxjd)sprccb;
   }

   static {
      int[] aint = new int[101];
      boolean flag = true;
      aint[0] = 3;
      aint[1] = 5;
      aint[2] = 7;
      aint[3] = 11;
      aint[4] = 13;
      aint[5] = 17;
      aint[6] = 19;
      aint[7] = 23;
      aint[8] = 29;
      aint[9] = 31;
      aint[10] = 37;
      aint[11] = 41;
      aint[12] = 43;
      aint[13] = 47;
      aint[14] = 53;
      aint[15] = 59;
      aint[16] = 61;
      aint[17] = 67;
      aint[18] = 71;
      aint[19] = 73;
      aint[20] = 79;
      aint[21] = 83;
      aint[22] = 89;
      aint[23] = 97;
      aint[24] = 101;
      aint[25] = 103;
      aint[26] = 107;
      aint[27] = 109;
      aint[28] = 113;
      aint[29] = 127;
      aint[30] = 131;
      aint[31] = 137;
      aint[32] = 139;
      aint[33] = 149;
      aint[34] = 151;
      aint[35] = 157;
      aint[36] = 163;
      aint[37] = 167;
      aint[38] = 173;
      aint[39] = 179;
      aint[40] = 181;
      aint[41] = 191;
      aint[42] = 193;
      aint[43] = 197;
      aint[44] = 199;
      aint[45] = 211;
      aint[46] = 223;
      aint[47] = 227;
      aint[48] = 229;
      aint[49] = 233;
      aint[50] = 239;
      aint[51] = 241;
      aint[52] = 251;
      aint[53] = 257;
      aint[54] = 263;
      aint[55] = 269;
      aint[56] = 271;
      aint[57] = 277;
      aint[58] = 281;
      aint[59] = 283;
      aint[60] = 293;
      aint[61] = 307;
      aint[62] = 311;
      aint[63] = 313;
      aint[64] = 317;
      aint[65] = 331;
      aint[66] = 337;
      aint[67] = 347;
      aint[68] = 349;
      aint[69] = 353;
      aint[70] = 359;
      aint[71] = 367;
      aint[72] = 373;
      aint[73] = 379;
      aint[74] = 383;
      aint[75] = 389;
      aint[76] = 397;
      aint[77] = 401;
      aint[78] = 409;
      aint[79] = 419;
      aint[80] = 421;
      aint[81] = 431;
      aint[82] = 433;
      aint[83] = 439;
      aint[84] = 443;
      aint[85] = 449;
      aint[86] = 457;
      aint[87] = 461;
      aint[88] = 463;
      aint[89] = 467;
      aint[90] = 479;
      aint[91] = 487;
      aint[92] = 491;
      aint[93] = 499;
      aint[94] = 503;
      aint[95] = 509;
      aint[96] = 521;
      aint[97] = 523;
      aint[98] = 541;
      aint[99] = 547;
      aint[100] = 557;
      spr_u201D_ = aint;
   }

   private static BigInteger spr_u2554__uFE3C_(int arg0, int arg1, SecureRandom arg2) {
      BigInteger var3;
      for(BigInteger var10000 = var3 = new BigInteger(arg0, arg1, arg2); var10000.bitLength() != arg0; var10000 = var3 = new BigInteger(arg0, arg1, arg2)) {
      }

      return var3;
   }

   private static java.util.Vector spr_u21A1__uFE3C_(int arg0) {
      java.util.Vector recoveredValue1 = new java.util.Vector((int)(arg0));
      java.util.Vector recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 == arg0) {
            return (java.util.Vector)(recoveredValue2);
         } else {
            int[] recoveredValue7 = com.spire.presentation.packages.sprnfd.spr_u201D_;
            int recoveredValue8 = recoveredValue7[recoveredValue4];
            int recoveredValue9 = recoveredValue4 + (1);
            long recoveredValue10 = (long)(recoveredValue8);
            java.math.BigInteger recoveredValue11 = java.math.BigInteger.valueOf((long)(recoveredValue10));
            ((java.util.Vector)(recoveredValue2)).addElement((java.lang.Object)(recoveredValue11));
            int recoveredValue12 = (int)(recoveredValue9);
            int recoveredValue13 = (int)(recoveredValue9);
            recoveredValue4 = recoveredValue12;
            recoveredValue5 = recoveredValue13;
            continue looprecoveredValue6;
         }
      }
   }

   private static java.util.Vector spr_u322F__u20E0__uFE3C_(java.util.Vector arg0, java.security.SecureRandom arg1) {
      java.util.Vector recoveredValue1 = new java.util.Vector();
      java.util.Vector recoveredValue2 = recoveredValue1;
      java.util.Vector recoveredValue4 = new java.util.Vector();
      java.util.Vector recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         int recoveredValue10 = ((java.util.Vector)(arg0)).size();
         if (recoveredValue8 >= recoveredValue10) {
            java.lang.Object recoveredValue11 = ((java.util.Vector)(recoveredValue5)).elementAt((int)(0));
            ((java.util.Vector)(recoveredValue2)).addElement((java.lang.Object)(recoveredValue11));
            ((java.util.Vector)(recoveredValue5)).removeElementAt((int)(0));
            java.util.Vector recoveredValue12 = (java.util.Vector)(recoveredValue5);
            looprecoveredValue13: while (true) {
               int recoveredValue14 = ((java.util.Vector)(recoveredValue12)).size();
               if (recoveredValue14 == 0) {
                  return (java.util.Vector)(recoveredValue2);
               } else {
                  java.lang.Object recoveredValue15 = ((java.util.Vector)(recoveredValue5)).elementAt((int)(0));
                  int recoveredValue16 = ((java.util.Vector)(recoveredValue2)).size();
                  int recoveredValue17 = (recoveredValue16 + 1);
                  int recoveredValue18 = com.spire.presentation.packages.sprnfd.spr_u2022__uFE3C_((java.security.SecureRandom)(arg1), (int)(recoveredValue17));
                  ((java.util.Vector)(recoveredValue2)).insertElementAt((java.lang.Object)(recoveredValue15), (int)(recoveredValue18));
                  ((java.util.Vector)(recoveredValue5)).removeElementAt((int)(0));
                  java.util.Vector recoveredValue19 = (java.util.Vector)(recoveredValue5);
                  recoveredValue12 = recoveredValue19;
                  continue looprecoveredValue13;
               }
            }
         } else {
            int recoveredValue20 = recoveredValue7 + (1);
            java.lang.Object recoveredValue21 = ((java.util.Vector)(arg0)).elementAt((int)(recoveredValue7));
            ((java.util.Vector)(recoveredValue5)).addElement((java.lang.Object)(recoveredValue21));
            int recoveredValue22 = (int)(recoveredValue20);
            int recoveredValue23 = (int)(recoveredValue20);
            recoveredValue7 = recoveredValue22;
            recoveredValue8 = recoveredValue23;
            continue looprecoveredValue9;
         }
      }
   }

   private static int spr_u2022__uFE3C_(java.security.SecureRandom arg0, int arg1) {
      int recoveredValue0 = -(arg1);
      int recoveredValue1 = (arg1 & recoveredValue0);
      if (recoveredValue1 != arg1) {
         looprecoveredValue2: while (true) {
            int recoveredValue3 = ((java.security.SecureRandom)(arg0)).nextInt();
            int recoveredValue4 = (recoveredValue3 & 2147483647);
            int recoveredValue5 = recoveredValue4;
            int recoveredValue6 = (recoveredValue4 % arg1);
            int recoveredValue7 = recoveredValue6;
            int recoveredValue8 = (recoveredValue5 - recoveredValue7);
            int recoveredValue9 = (arg1 - 1);
            int recoveredValue10 = (recoveredValue8 + recoveredValue9);
            if (recoveredValue10 < 0) {
               continue looprecoveredValue2;
            } else {
               return (int)(recoveredValue7);
            }
         }
      } else {
         long recoveredValue11 = (long)(arg1);
         int recoveredValue12 = ((java.security.SecureRandom)(arg0)).nextInt();
         int recoveredValue13 = (recoveredValue12 & 2147483647);
         long recoveredValue14 = (long)(recoveredValue13);
         long recoveredValue15 = (recoveredValue11 * recoveredValue14);
         long recoveredValue16 = (recoveredValue15 >> 31);
         int recoveredValue17 = (int)(recoveredValue16);
         return (int)(recoveredValue17);
      }
   }
}
