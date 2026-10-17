package com.spire.presentation.packages;

public final class sprdhga {
   private static final int spr_u201C_ = 7;
   private static final int spr_u2018_ = 2;
   private static final int spr_u2020_ = 4;
   private static final int spr_u2026_ = 5;
   private static final int spr_u203C_ = 3;
   private static final int spr_u201D_ = 1;
   private static final int spr_u2031_ = 6;

   public static double spr_u258C__u215A_/* $VF was: spr▌⅚ */(String s, sprcta sprcta) {
      return spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 231, sprcta);
   }

   public static boolean spr_u2021__u2042__uFEFF__u2014_/* $VF was: spr‡⁂﻿— */(String s, String s1, int i, int j) {
      return j - i + 1 == s.length() && sprraia.spr_uFE3B__u222B__uFEFF__u2014_/* $VF was: spr︻∫﻿— */(s, 0, s1, i, s.length()) == 0;
   }

   public static double spr_u25A1__u215A_(java.lang.String arg0, int arg1, com.spire.presentation.packages.sprcta arg2) {
      java.lang.Object recoveredValue0 = null;
      double recoveredValue1 = 0.0D;
      double[] recoveredValue2 = new double[1];
      recoveredValue2[0] = recoveredValue1;
      double[] recoveredValue3 = recoveredValue2;
      java.lang.RuntimeException[] recoveredValue4 = new java.lang.RuntimeException[1];
      ((java.lang.Object[])(recoveredValue4))[0] = recoveredValue0;
      java.lang.RuntimeException[] recoveredValue5 = recoveredValue4;
      boolean recoveredValue6 = com.spire.presentation.packages.sprdhga.spr_u2120__u2042__uFEFF__u2014_((java.lang.String)(arg0), (int)(arg1), (com.spire.presentation.packages.sprcta)(arg2), (boolean)(((0 & 1) != 0)), (double[])(recoveredValue3), (java.lang.RuntimeException[])(recoveredValue5));
      if ((recoveredValue6 ? 1 : 0) != 0) {
         int recoveredValue7 = 0;
         double recoveredValue8 = recoveredValue3[0];
         double recoveredValue9 = recoveredValue8;
         java.lang.RuntimeException recoveredValue10 = recoveredValue5[0];
         java.lang.RuntimeException recoveredValue11 = recoveredValue10;
         if (recoveredValue7 == 0) {
            return (double)(recoveredValue9);
         } else {
            throw recoveredValue11;
         }
      } else {
         int recoveredValue12 = 1;
         double recoveredValue13 = recoveredValue3[0];
         double recoveredValue14 = recoveredValue13;
         java.lang.RuntimeException recoveredValue15 = recoveredValue5[0];
         java.lang.RuntimeException recoveredValue16 = recoveredValue15;
         if (recoveredValue12 == 0) {
            return (double)(recoveredValue14);
         } else {
            throw recoveredValue16;
         }
      }
   }

   public static double spr_u215F__u2159_/* $VF was: spr⅟⅙ */(String s, int i) {
      return spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, null);
   }

   public static boolean spr_u258D__u2042__uFEFF__u2014_/* $VF was: spr▍⁂﻿— */(String s, int i, sprcta sprcta, double[] adouble) {
      Object object = null;
      sprcqq[] asprcqq1 = new sprcqq[1];
      boolean flag1 = true;
      asprcqq1[0] = (sprcqq)object;
      sprcqq[] asprcqq = asprcqq1;
      boolean flag = !spr_u2120__u2042__uFEFF__u2014_/* $VF was: spr℠⁂﻿— */(s, i, sprcta, true, adouble, asprcqq);
      object = asprcqq[0];
      if (flag) {
         adouble[0] = 0.0;
         return false;
      } else {
         return true;
      }
   }

   public static boolean spr_u2120__u2042__uFEFF__u2014_/* $VF was: spr℠⁂﻿— */(String s, int i, sprcta sprcta, boolean j, double[] adouble, RuntimeException[] aruntimeexception) {
      adouble[0] = 0.0;
      aruntimeexception[0] = null;
      if (s == null) {
         if (!j) {
            boolean flag3 = false;
            aruntimeexception[0] = new sprkyja("s");
         }

         return false;
      } else if (s.length() == 0) {
         if (!j) {
            aruntimeexception[0] = new sprrpha();
         }

         return false;
      } else {
         if ((i & 512) != 0) {
            String s8 = sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "6C\u0007N\u001eIRH\u001dI\u0001BUXR_\u0007\\\u0002C\u0000XR\\\u0013^\u0001E\u001cKR[\u001bX\u001a\fUWBQU\u0002"
            );
            Object[] aobject = new Object[1];
            boolean flag2 = true;
            aobject[0] = sprkaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015?8<#\u001b1+\u0007#10=5=6&");
            String s6 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s8, aobject);
            throw new sprquha(s6);
         }

         if (i > 511) {
            if (!j) {
               aruntimeexception[0] = new sprquha();
            }

            return false;
         } else {
            sprxija sprxija;
            if ((sprxija = com.spire.presentation.packages.sprxija.spr_u252D__u232B__uFEFF__u2014_/* $VF was: spr┭⌫﻿— */(sprcta)) == null) {
               throw new sprcqq(sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */(":C\u0005\f\u0016E\u0016\f\u0006D\u001b_RD\u0013\\\u0002I\u001c\u0013"));
            }

            int k = s.length();
            int l = 0;
            int i1 = 0;
            boolean flag = (i & 1) != 0;
            boolean flag1 = (i & 2) != 0;
            if (flag) {
               int i6 = i1;

               while (i6 < k && sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(s.charAt(i1))) {
                  i6 = ++i1;
               }

               if (i1 == k) {
                  if (!j) {
                     aruntimeexception[0] = sprsvda.spr_u2533__u215F_/* $VF was: spr┳⅟ */();
                  }

                  return false;
               }
            }

            int j1 = s.length() - 1;
            if (flag1) {
               for (String s7 = s; sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(s7.charAt(j1)); j1--) {
                  s7 = s;
               }
            }

            if (spr_u2021__u2042__uFEFF__u2014_/* $VF was: spr‡⁂﻿— */(sprxija.spr_u2542__u232C__uFEFF__u2014_/* $VF was: spr╂⌬﻿— */(), s, i1, j1)) {
               adouble[0] = Double.NaN;
               return true;
            }

            if (spr_u2021__u2042__uFEFF__u2014_/* $VF was: spr‡⁂﻿— */(sprxija.spr_u2580__u232B__uFEFF__u2014_/* $VF was: spr▀⌫﻿— */(), s, i1, j1)) {
               adouble[0] = Double.POSITIVE_INFINITY;
               return true;
            }

            if (spr_u2021__u2042__uFEFF__u2014_/* $VF was: spr‡⁂﻿— */(sprxija.spr_u201D__u232C__uFEFF__u2014_/* $VF was: spr”⌬﻿— */(), s, i1, j1)) {
               adouble[0] = Double.NEGATIVE_INFINITY;
               return true;
            }

            byte[] abyte1 = new byte[k + 1];
            byte b3 = 1;
            byte[] abyte = abyte1;
            char[] achar1 = new char[k + 1];
            b3 = 1;
            char[] achar = achar1;
            byte b0 = 1;
            byte b2;
            String s1 = null;
            String s2 = null;
            String s3 = null;
            int k1 = 0;
            int l1 = 0;
            int i2 = 0;
            if ((i & 32) != 0) {
               k1 = (s1 = sprxija.spr_u233C__u232C__uFEFF__u2014_/* $VF was: spr⌼⌬﻿— */()).length();
            }

            if ((i & 64) != 0) {
               l1 = (s2 = sprxija.spr_u2102__u232B__uFEFF__u2014_/* $VF was: sprℂ⌫﻿— */()).length();
            }

            if ((i & 256) != 0) {
               i2 = (s3 = sprxija.spr_u2519__u232B__uFEFF__u2014_/* $VF was: spr┙⌫﻿— */()).length();
            }

            String s4 = sprxija.spr_u253C__u232B__uFEFF__u2014_/* $VF was: spr┼⌫﻿— */();
            String s5 = sprxija.spr_u2579__u232C__uFEFF__u2014_/* $VF was: spr╹⌬﻿— */();
            int j2 = i1;
            int k2 = i1;

            while (true) {
               label524: {
                  if (k2 < k) {
                     char c0;
                     if ((c0 = s.charAt(i1)) == 0) {
                        i1 = k;
                        break label524;
                     }

                     label502: {
                        switch (b0) {
                           case 1:
                           case 2:
                           case 3:

                              if (b0 == 1) {
                                 if ((i & 4) != 0) {
                                    if (c0 == s4.charAt(0)
                                       && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, i1, s4.length()), s4)) {
                                       b0 = 2;
                                       i1 += s4.length() - 1;
                                       break label524;
                                    }

                                    if (c0 == s5.charAt(0)
                                       && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, i1, s5.length()), s5)) {
                                       b0 = 2;
                                       int l5 = l;
                                       int j4 = l++;
                                       achar[l5] = '-';
                                       abyte[j4] = 45;
                                       i1 += s5.length() - 1;
                                       break label524;
                                    }
                                 }

                                 b0 = 2;
                              }

                              if (b0 == 2) {
                                 if (sprmbka.spr_u222E__u25A1_/* $VF was: spr∮□ */(c0)) {
                                    int k5 = l;
                                    int i4 = l++;
                                    achar[k5] = c0;
                                    abyte[i4] = (byte)c0;
                                    b2 = b0;
                                    break label502;
                                 }

                                 if (c0 != 'e' && c0 != 'E') {
                                    if (k1 > 0 && s1.charAt(0) == c0 && sprraia.spr_uFE3B__u222B__uFEFF__u2014_/* $VF was: spr︻∫﻿— */(s, i1, s1, 0, k1) == 0) {
                                       int j5 = l;
                                       int l3 = l++;
                                       achar[j5] = '.';
                                       abyte[l3] = 46;
                                       i1 += k1 - 1;
                                       b2 = b0 = 3;
                                    } else if (l1 > 0
                                       && s2.charAt(0) == c0
                                       && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, i1, l1), s2)) {
                                       i1 += l1 - 1;
                                       b2 = b0 = 2;
                                    } else if (i2 > 0
                                       && s3.charAt(0) == c0
                                       && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, i1, i2), s3)) {
                                       if (i1 != j2 && i1 + i2 - 1 != j1) {
                                          if ((!sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, j2, s4.length()).equals(s4) || i1 != j2 + s4.length())
                                             && (!sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, j2, s5.length()).equals(s5) || i1 != j2 + s5.length())) {
                                             if (!j) {
                                                aruntimeexception[0] = new sprrpha();
                                             }

                                             return false;
                                          }

                                          i1 += i2 - 1;
                                          b2 = b0 = 2;
                                       } else {
                                          i1 += i2 - 1;
                                          b2 = b0 = 2;
                                       }
                                    } else {
                                       if (!sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(c0)) {
                                          if ((i & 4) != 0) {
                                             if (c0 == s4.charAt(0)
                                                && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, i1, s4.length()), s4)) {
                                                b0 = 2;
                                                i1 += s4.length() - 1;
                                                break label524;
                                             }

                                             if (c0 == s5.charAt(0)
                                                && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, i1, s5.length()), s5)) {
                                                b0 = 2;
                                                int i5 = l;
                                                int k3 = l++;
                                                achar[i5] = '-';
                                                abyte[k3] = 45;
                                                i1 += s5.length() - 1;
                                                break label524;
                                             }
                                          }

                                          if (!j) {
                                             Object[] aobject4 = new Object[2];
                                             boolean flag7 = true;
                                             aobject4[0] = sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("'B\u0019B\u001d[\u001c\f\u0011D\u0013^H\f");
                                             aobject4[1] = c0;
                                             aruntimeexception[0] = new sprrpha(sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject4));
                                          }

                                          return false;
                                       }

                                       if (!flag1 || !sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(c0)) {
                                          if (!j) {
                                             aruntimeexception[0] = new sprrpha(sprkaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006:8:<#=t0<2&"));
                                          }

                                          return false;
                                       }

                                       b2 = b0 = 6;
                                    }
                                    break label502;
                                 }

                                 b0 = 3;
                              }

                              if (b0 == 3) {
                                 if (sprmbka.spr_u222E__u25A1_/* $VF was: spr∮□ */(c0)) {
                                    int l4 = l;
                                    int i3 = l++;
                                    achar[l4] = c0;
                                    abyte[i3] = (byte)c0;
                                    b2 = b0;
                                 } else if (c0 != 'e' && c0 != 'E') {
                                    if (i2 > 0
                                       && s3.charAt(0) == c0
                                       && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, i1, i2), s3)) {
                                       if (i1 != j2 && i1 + i2 - 1 != j1) {
                                          if ((!sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, j2, s4.length()).equals(s4) || i1 != j2 + s4.length())
                                             && (!sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, j2, s5.length()).equals(s5) || i1 != j2 + s5.length())) {
                                             if (!j) {
                                                aruntimeexception[0] = new sprrpha();
                                             }

                                             return false;
                                          }

                                          i1 += i2 - 1;
                                          b2 = b0 = 2;
                                       } else {
                                          i1 += i2 - 1;
                                          b2 = b0 = 2;
                                       }
                                    } else {
                                       if (!sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(c0)) {
                                          if (!j) {
                                             Object[] aobject3 = new Object[2];
                                             boolean flag6 = true;
                                             aobject3[0] = sprkaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006:8:<#=t0<2&it");
                                             aobject3[1] = c0;
                                             aruntimeexception[0] = new sprrpha(sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject3));
                                          }

                                          return false;
                                       }

                                       if (!flag1 || !sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(c0)) {
                                          if (!j) {
                                             aruntimeexception[0] = new sprrpha(sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("'B\u0019B\u001d[\u001c\f\u0011D\u0013^"));
                                          }

                                          return false;
                                       }

                                       b2 = b0 = 6;
                                    }
                                 } else {
                                    if ((i & 128) == 0) {
                                       if (!j) {
                                          Object[] aobject2 = new Object[2];
                                          boolean flag5 = true;
                                          aobject2[0] = sprkaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006:8:<#=t0<2&it");
                                          aobject2[1] = c0;
                                          aruntimeexception[0] = new sprrpha(sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject2));
                                       }

                                       return false;
                                    }

                                    achar[l] = c0;
                                    int j3 = l;
                                    b3 = (byte)c0;
                                    l++;
                                    abyte[j3] = b3;
                                    b2 = b0 = 4;
                                 }
                                 break label502;
                              }
                           case 4:
                           case 5:
                              if (b0 == 4) {
                                 if (!sprmbka.spr_u222E__u25A1_/* $VF was: spr∮□ */(c0)) {
                                    if (c0 == s4.charAt(0)
                                       && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, i1, s4.length()), s4)) {
                                       b0 = 2;
                                       i1 += s4.length() - 1;
                                       break label524;
                                    }

                                    if (c0 == s5.charAt(0)
                                       && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, i1, s5.length()), s5)) {
                                       b0 = 2;
                                       int k4 = l;
                                       int l2 = l++;
                                       achar[k4] = '-';
                                       abyte[l2] = 45;
                                       i1 += s5.length() - 1;
                                       break label524;
                                    }

                                    if (!sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(c0)) {
                                       if (!j) {
                                          Object[] aobject1 = new Object[2];
                                          boolean flag4 = true;
                                          aobject1[0] = sprkaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006:8:<#=t0<2&it");
                                          aobject1[1] = c0;
                                          aruntimeexception[0] = new sprrpha(sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject1));
                                       }

                                       return false;
                                    }

                                    if (!flag1 || !sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(c0)) {
                                       if (!j) {
                                          aruntimeexception[0] = new sprrpha(sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("'B\u0019B\u001d[\u001c\f\u0011D\u0013^"));
                                       }

                                       return false;
                                    }

                                    b2 = b0 = 6;
                                    break label502;
                                 }

                                 b0 = 5;
                              }

                              if (b0 == 5) {
                                 if (sprmbka.spr_u222E__u25A1_/* $VF was: spr∮□ */(c0)) {
                                    int k6 = l;
                                    int j6 = l++;
                                    achar[k6] = c0;
                                    abyte[j6] = (byte)c0;
                                    b2 = b0;
                                 } else {
                                    if (!sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(c0)) {
                                       if (!j) {
                                          Object[] aobject5 = new Object[2];
                                          boolean flag8 = true;
                                          aobject5[0] = sprkaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006:8:<#=t0<2&it");
                                          aobject5[1] = c0;
                                          aruntimeexception[0] = new sprrpha(sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject5));
                                       }

                                       return false;
                                    }

                                    if (!flag1 || !sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(c0)) {
                                       if (!j) {
                                          aruntimeexception[0] = new sprrpha(sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("'B\u0019B\u001d[\u001c\f\u0011D\u0013^"));
                                       }

                                       return false;
                                    }

                                    b2 = b0 = 6;
                                 }
                                 break label502;
                              }
                           case 6:
                              break;
                           default:
                              b2 = b0;
                              break label502;
                        }

                        if (flag1 && sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(c0)) {
                           b2 = b0 = 6;
                        } else {
                           if (i2 <= 0 || s3.charAt(0) != c0 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, i1, i2), s3)) {
                              if (!j) {
                                 aruntimeexception[0] = new sprrpha(sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("'B\u0019B\u001d[\u001c\f\u0011D\u0013^"));
                              }

                              return false;
                           }

                           if (i1 != j2 && i1 + i2 - 1 != j1) {
                              if ((!sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, j2, s4.length()).equals(s4) || i1 != j2 + s4.length())
                                 && (!sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, j2, s5.length()).equals(s5) || i1 != j2 + s5.length())) {
                                 if (!j) {
                                    aruntimeexception[0] = new sprrpha();
                                 }

                                 return false;
                              }

                              i1 += i2 - 1;
                              b2 = b0 = 6;
                           } else {
                              i1 += i2 - 1;
                              b2 = b0 = 6;
                           }
                        }
                     }

                     if (b2 != 7) {
                        break label524;
                     }

                     abyte1 = abyte;
                  } else {
                     abyte1 = abyte;
                  }

                  abyte1[l] = 0;
                  char c1 = achar[l] = 0;
                  char c2;
                  double d0 = 0.0;

                  label290: {
                     try {
                        d0 = Double.parseDouble(sprraia.spr_u2159__u21C6__uFEFF__u2014_/* $VF was: spr⅙⇆﻿— */(achar));
                     } catch (RuntimeException runtimeexception) {
                        byte b1;
                        c2 = (char)(b1 = 1);
                        break label290;
                     }

                     c2 = c1;
                  }

                  if (c2 != 0) {
                     if (!j) {
                        aruntimeexception[0] = sprsvda.spr_u2533__u215F_/* $VF was: spr┳⅟ */();
                     }

                     return false;
                  }

                  if (!sprssja.spr_u2159__u233C__uFEFF__u2014_/* $VF was: spr⅙⌼﻿— */(d0) && !sprssja.spr_u2512__u233C__uFEFF__u2014_/* $VF was: spr┒⌼﻿— */(d0)) {
                     adouble[0] = d0;
                     return true;
                  }

                  if (!j) {
                     aruntimeexception[0] = new sprskia();
                  }

                  return false;
               }

               k2 = ++i1;
            }
         }
      }
   }

   public static boolean spr_u2339__u203B__uFEFF__u2014_/* $VF was: spr⌹※﻿— */(String s, double[] adouble) {
      return spr_u258D__u2042__uFEFF__u2014_/* $VF was: spr▍⁂﻿— */(s, 511, null, adouble);
   }

   public static double spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 231, null);
   }
}
