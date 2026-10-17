package com.spire.presentation.packages;

import java.math.BigDecimal;
import java.math.BigInteger;

public final class sprwxca {
   public static boolean spr_u222F__u215A_/* $VF was: spr∯⅚ */(String s, int i, sprcta sprcta, long[] along) {
      Object object = null;
      RuntimeException[] aruntimeexception1 = new RuntimeException[1];
      boolean flag1 = true;
      aruntimeexception1[0] = (RuntimeException)object;
      RuntimeException[] aruntimeexception = aruntimeexception1;
      boolean flag = !spr_u2103__u215A_/* $VF was: spr℃⅚ */(s, i, sprcta, true, along, aruntimeexception);
      object = aruntimeexception[0];
      if (flag) {
         along[0] = 0L;
         return false;
      } else {
         return true;
      }
   }

   public static long spr_u258C__u215A_/* $VF was: spr▌⅚ */(String s, sprcta sprcta) {
      return spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprcta);
   }

   public static long spr_u251E__u2512_(java.lang.String arg0) {
      java.lang.Object recoveredValue0 = null;
      long recoveredValue1 = 0L;
      long[] recoveredValue2 = new long[1];
      recoveredValue2[0] = recoveredValue1;
      long[] recoveredValue3 = recoveredValue2;
      java.lang.RuntimeException[] recoveredValue4 = new java.lang.RuntimeException[1];
      ((java.lang.Object[])(recoveredValue4))[0] = recoveredValue0;
      java.lang.RuntimeException[] recoveredValue5 = recoveredValue4;
      boolean recoveredValue6 = com.spire.presentation.packages.sprwxca.spr_u2154__u2159_((java.lang.String)(arg0), (boolean)(((0 & 1) != 0)), (long[])(recoveredValue3), (java.lang.RuntimeException[])(recoveredValue5));
      if ((recoveredValue6 ? 1 : 0) != 0) {
         int recoveredValue7 = 0;
         long recoveredValue8 = recoveredValue3[0];
         long recoveredValue9 = recoveredValue8;
         java.lang.RuntimeException recoveredValue10 = recoveredValue5[0];
         java.lang.RuntimeException recoveredValue11 = recoveredValue10;
         if (recoveredValue7 == 0) {
            return (long)(recoveredValue9);
         } else {
            throw recoveredValue11;
         }
      } else {
         int recoveredValue12 = 1;
         long recoveredValue13 = recoveredValue3[0];
         long recoveredValue14 = recoveredValue13;
         java.lang.RuntimeException recoveredValue15 = recoveredValue5[0];
         java.lang.RuntimeException recoveredValue16 = recoveredValue15;
         if (recoveredValue12 == 0) {
            return (long)(recoveredValue14);
         } else {
            throw recoveredValue16;
         }
      }
   }

   public static long spr_u25A1__u215A_(java.lang.String arg0, int arg1, com.spire.presentation.packages.sprcta arg2) {
      java.lang.Object recoveredValue0 = null;
      long recoveredValue1 = 0L;
      long[] recoveredValue2 = new long[1];
      recoveredValue2[0] = recoveredValue1;
      long[] recoveredValue3 = recoveredValue2;
      java.lang.RuntimeException[] recoveredValue4 = new java.lang.RuntimeException[1];
      ((java.lang.Object[])(recoveredValue4))[0] = recoveredValue0;
      java.lang.RuntimeException[] recoveredValue5 = recoveredValue4;
      boolean recoveredValue6 = com.spire.presentation.packages.sprwxca.spr_u2103__u215A_((java.lang.String)(arg0), (int)(arg1), (com.spire.presentation.packages.sprcta)(arg2), (boolean)(((0 & 1) != 0)), (long[])(recoveredValue3), (java.lang.RuntimeException[])(recoveredValue5));
      if ((recoveredValue6 ? 1 : 0) != 0) {
         int recoveredValue7 = 0;
         long recoveredValue8 = recoveredValue3[0];
         long recoveredValue9 = recoveredValue8;
         java.lang.RuntimeException recoveredValue10 = recoveredValue5[0];
         java.lang.RuntimeException recoveredValue11 = recoveredValue10;
         if (recoveredValue7 == 0) {
            return (long)(recoveredValue9);
         } else {
            throw recoveredValue11;
         }
      } else {
         int recoveredValue12 = 1;
         long recoveredValue13 = recoveredValue3[0];
         long recoveredValue14 = recoveredValue13;
         java.lang.RuntimeException recoveredValue15 = recoveredValue5[0];
         java.lang.RuntimeException recoveredValue16 = recoveredValue15;
         if (recoveredValue12 == 0) {
            return (long)(recoveredValue14);
         } else {
            throw recoveredValue16;
         }
      }
   }

   public static long spr_u215F__u2159_/* $VF was: spr⅟⅙ */(String s, int i) {
      return spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, null);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 5;
      int k1 = (2 ^ 5) << 4 ^ 2 << 1;
      int l1 = 5 << 4 ^ 2 << 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static boolean spr_u2103__u215A_(java.lang.String arg0, int arg1, com.spire.presentation.packages.sprcta arg2, boolean arg3, long[] arg4, java.lang.RuntimeException[] arg5) {
      arg4[0] = 0L;
      ((java.lang.Object[])(arg5))[0] = null;
      if (!(arg0 != null)) {
         joinrecoveredValue0: {
   if ((arg3 ? 1 : 0) != 0) {
            
            break joinrecoveredValue0;
         } else {
            com.spire.presentation.packages.sprkyja recoveredValue4 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("s")));
            ((java.lang.Object[])(arg5))[0] = recoveredValue4;
            
            break joinrecoveredValue0;
         }
         }
         return ((0 & 1) != 0);
      }
      int recoveredValue6 = ((java.lang.String)(arg0)).length();
      if (!(recoveredValue6 != 0)) {
         joinrecoveredValue7: {
   if ((arg3 ? 1 : 0) != 0) {
            
            break joinrecoveredValue7;
         } else {
            com.spire.presentation.packages.sprrpha recoveredValue10 = new com.spire.presentation.packages.sprrpha();
            ((java.lang.Object[])(arg5))[0] = recoveredValue10;
            
            break joinrecoveredValue7;
         }
         }
         return ((0 & 1) != 0);
      }
      java.lang.Object recoveredValue12 = null;
      com.spire.presentation.packages.sprxija recoveredValue18;
      joinrecoveredValue13: {
if (arg2 == null) {
         recoveredValue18 = (com.spire.presentation.packages.sprxija)((com.spire.presentation.packages.sprxija)(recoveredValue12));
         break joinrecoveredValue13;
      } else {
         com.spire.presentation.packages.sprxija recoveredValue15 = com.spire.presentation.packages.sprxija.spr_u252D__u232B__uFEFF__u2014_((com.spire.presentation.packages.sprcta)(arg2));
         com.spire.presentation.packages.sprxija recoveredValue16 = recoveredValue15;
         recoveredValue18 = (com.spire.presentation.packages.sprxija)(recoveredValue16);
         break joinrecoveredValue13;
      }
      }
      com.spire.presentation.packages.sprxija recoveredValue25;
      joinrecoveredValue19: {
if (recoveredValue18 != null) {
         recoveredValue25 = (com.spire.presentation.packages.sprxija)(recoveredValue18);
         break joinrecoveredValue19;
      } else {
         com.spire.presentation.packages.sprvfja recoveredValue21 = com.spire.presentation.packages.sprvfja.spr_u25A9__u2528_();
         com.spire.presentation.packages.sprxija recoveredValue22 = ((com.spire.presentation.packages.sprvfja)(recoveredValue21)).spr_u2156__u322C__u20DD_();
         com.spire.presentation.packages.sprxija recoveredValue23 = recoveredValue22;
         recoveredValue25 = (com.spire.presentation.packages.sprxija)(recoveredValue23);
         break joinrecoveredValue19;
      }
      }
      boolean recoveredValue26 = com.spire.presentation.packages.sprsvda.spr_u25A1__u2122_((int)(arg1), (boolean)(arg3), (java.lang.RuntimeException[])(arg5));
      if (!((recoveredValue26 ? 1 : 0) != 0)) {
         return ((0 & 1) != 0);
      }
      int recoveredValue27 = (arg1 & 256);
      int recoveredValue31;
      joinrecoveredValue28: {
if (recoveredValue27 == 0) {
         recoveredValue31 = (int)(0);
         break joinrecoveredValue28;
      } else {
         recoveredValue31 = (int)(1);
         break joinrecoveredValue28;
      }
      }
      int recoveredValue32 = recoveredValue31;
      int recoveredValue33 = (arg1 & 512);
      int recoveredValue37;
      joinrecoveredValue34: {
if (recoveredValue33 == 0) {
         recoveredValue37 = (int)(0);
         break joinrecoveredValue34;
      } else {
         recoveredValue37 = (int)(1);
         break joinrecoveredValue34;
      }
      }
      int recoveredValue38 = recoveredValue37;
      int recoveredValue39 = (arg1 & 64);
      int recoveredValue43;
      joinrecoveredValue40: {
if (recoveredValue39 == 0) {
         recoveredValue43 = (int)(0);
         break joinrecoveredValue40;
      } else {
         recoveredValue43 = (int)(1);
         break joinrecoveredValue40;
      }
      }
      int recoveredValue44 = recoveredValue43;
      int recoveredValue45 = (arg1 & 32);
      int recoveredValue49;
      joinrecoveredValue46: {
if (recoveredValue45 == 0) {
         recoveredValue49 = (int)(0);
         break joinrecoveredValue46;
      } else {
         recoveredValue49 = (int)(1);
         break joinrecoveredValue46;
      }
      }
      int recoveredValue50 = recoveredValue49;
      int recoveredValue51 = (arg1 & 16);
      int recoveredValue55;
      joinrecoveredValue52: {
if (recoveredValue51 == 0) {
         recoveredValue55 = (int)(0);
         break joinrecoveredValue52;
      } else {
         recoveredValue55 = (int)(1);
         break joinrecoveredValue52;
      }
      }
      int recoveredValue56 = recoveredValue55;
      int recoveredValue57 = (arg1 & 8);
      int recoveredValue61;
      joinrecoveredValue58: {
if (recoveredValue57 == 0) {
         recoveredValue61 = (int)(0);
         break joinrecoveredValue58;
      } else {
         recoveredValue61 = (int)(1);
         break joinrecoveredValue58;
      }
      }
      int recoveredValue62 = recoveredValue61;
      int recoveredValue63 = (arg1 & 4);
      int recoveredValue67;
      joinrecoveredValue64: {
if (recoveredValue63 == 0) {
         recoveredValue67 = (int)(0);
         break joinrecoveredValue64;
      } else {
         recoveredValue67 = (int)(1);
         break joinrecoveredValue64;
      }
      }
      int recoveredValue68 = recoveredValue67;
      int recoveredValue69 = (arg1 & 2);
      int recoveredValue73;
      joinrecoveredValue70: {
if (recoveredValue69 == 0) {
         recoveredValue73 = (int)(0);
         break joinrecoveredValue70;
      } else {
         recoveredValue73 = (int)(1);
         break joinrecoveredValue70;
      }
      }
      int recoveredValue74 = recoveredValue73;
      int recoveredValue75 = (arg1 & 1);
      int recoveredValue79;
      joinrecoveredValue76: {
if (recoveredValue75 == 0) {
         recoveredValue79 = (int)(0);
         break joinrecoveredValue76;
      } else {
         recoveredValue79 = (int)(1);
         break joinrecoveredValue76;
      }
      }
      int recoveredValue80 = recoveredValue79;
      int recoveredValue81 = (arg1 & 128);
      int recoveredValue85;
      joinrecoveredValue82: {
if (recoveredValue81 == 0) {
         recoveredValue85 = (int)(0);
         break joinrecoveredValue82;
      } else {
         recoveredValue85 = (int)(1);
         break joinrecoveredValue82;
      }
      }
      int recoveredValue86 = recoveredValue85;
      int recoveredValue87 = 0;
      int[] recoveredValue88 = new int[1];
      recoveredValue88[0] = recoveredValue87;
      int[] recoveredValue89 = recoveredValue88;
      int recoveredValue95;
      joinrecoveredValue90: {
if (recoveredValue80 == 0) {
         recoveredValue95 = (int)(0);
         break joinrecoveredValue90;
      } else {
         boolean recoveredValue92 = com.spire.presentation.packages.sprsvda.spr_u252A__u2122_((int[])(recoveredValue89), (java.lang.String)(arg0), (boolean)(((1 & 1) != 0)), (boolean)(arg3), (java.lang.RuntimeException[])(arg5));
         if ((recoveredValue92 ? 1 : 0) != 0) {
            recoveredValue95 = (int)(0);
            break joinrecoveredValue90;
         } else {
            recoveredValue95 = (int)(1);
            break joinrecoveredValue90;
         }
      }
      }
      int recoveredValue96 = recoveredValue95;
      int recoveredValue97 = recoveredValue89[0];
      int recoveredValue98 = recoveredValue97;
      if (!(recoveredValue96 == 0)) {
         return ((0 & 1) != 0);
      }
      int recoveredValue99 = 0;
      int recoveredValue100 = 0;
      int recoveredValue101 = 0;
      int recoveredValue102 = 0;
      int recoveredValue139;
      int recoveredValue140;
      int recoveredValue141;
      int recoveredValue142;
      joinrecoveredValue103: {
if (recoveredValue56 == 0) {
         recoveredValue139 = (int)(recoveredValue98);
recoveredValue140 = (int)(recoveredValue99);
recoveredValue141 = (int)(recoveredValue100);
recoveredValue142 = (int)(recoveredValue101);
         break joinrecoveredValue103;
      } else {
         char recoveredValue105 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue98));
         if (recoveredValue105 != 40) {
            recoveredValue139 = (int)(recoveredValue98);
recoveredValue140 = (int)(recoveredValue99);
recoveredValue141 = (int)(recoveredValue100);
recoveredValue142 = (int)(recoveredValue101);
            break joinrecoveredValue103;
         } else {
            int recoveredValue107 = 1;
            int recoveredValue108 = recoveredValue98 + (1);
            int recoveredValue109 = 1;
            int recoveredValue110 = 1;
            recoveredValue89[0] = recoveredValue108;
            int recoveredValue116;
            joinrecoveredValue111: {
      if (recoveredValue80 == 0) {
               recoveredValue116 = (int)(0);
               break joinrecoveredValue111;
            } else {
               boolean recoveredValue113 = com.spire.presentation.packages.sprsvda.spr_u252A__u2122_((int[])(recoveredValue89), (java.lang.String)(arg0), (boolean)(((1 & 1) != 0)), (boolean)(arg3), (java.lang.RuntimeException[])(arg5));
               if ((recoveredValue113 ? 1 : 0) != 0) {
                  recoveredValue116 = (int)(0);
                  break joinrecoveredValue111;
               } else {
                  recoveredValue116 = (int)(1);
                  break joinrecoveredValue111;
               }
            }
            }
            int recoveredValue117 = recoveredValue116;
            int recoveredValue118 = recoveredValue89[0];
            int recoveredValue119 = recoveredValue118;
            if (!(recoveredValue117 == 0)) {
               return ((0 & 1) != 0);
            }
            java.lang.String recoveredValue120 = ((com.spire.presentation.packages.sprxija)(recoveredValue25)).spr_u2579__u232C__uFEFF__u2014_();
            int recoveredValue121 = ((java.lang.String)(recoveredValue120)).length();
            java.lang.String recoveredValue122 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue119), (int)(recoveredValue121));
            java.lang.String recoveredValue123 = ((com.spire.presentation.packages.sprxija)(recoveredValue25)).spr_u2579__u232C__uFEFF__u2014_();
            boolean recoveredValue124 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue122), (java.lang.String)(recoveredValue123));
            if (!((recoveredValue124 ? 1 : 0) == 0)) {
               joinrecoveredValue125: {
         if ((arg3 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue125;
               } else {
                  com.spire.presentation.packages.sprcqq recoveredValue127 = com.spire.presentation.packages.sprsvda.spr_u2533__u215F_();
                  ((java.lang.Object[])(arg5))[0] = recoveredValue127;
                  
                  break joinrecoveredValue125;
               }
               }
               return ((0 & 1) != 0);
            }
            java.lang.String recoveredValue129 = ((com.spire.presentation.packages.sprxija)(recoveredValue25)).spr_u253C__u232B__uFEFF__u2014_();
            int recoveredValue130 = ((java.lang.String)(recoveredValue129)).length();
            java.lang.String recoveredValue131 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue119), (int)(recoveredValue130));
            java.lang.String recoveredValue132 = ((com.spire.presentation.packages.sprxija)(recoveredValue25)).spr_u253C__u232B__uFEFF__u2014_();
            boolean recoveredValue133 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue131), (java.lang.String)(recoveredValue132));
            if (!((recoveredValue133 ? 1 : 0) == 0)) {
               joinrecoveredValue134: {
         if ((arg3 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue134;
               } else {
                  com.spire.presentation.packages.sprcqq recoveredValue136 = com.spire.presentation.packages.sprsvda.spr_u2533__u215F_();
                  ((java.lang.Object[])(arg5))[0] = recoveredValue136;
                  
                  break joinrecoveredValue134;
               }
               }
               return ((0 & 1) != 0);
            }
            recoveredValue139 = (int)(recoveredValue119);
recoveredValue140 = (int)(recoveredValue107);
recoveredValue141 = (int)(recoveredValue110);
recoveredValue142 = (int)(recoveredValue109);
            break joinrecoveredValue103;
         }
      }
      }
      int recoveredValue184;
      int recoveredValue185;
      int recoveredValue186;
      int recoveredValue187;
      joinrecoveredValue143: {
if (recoveredValue68 == 0) {
         recoveredValue184 = (int)(recoveredValue139);
recoveredValue185 = (int)(recoveredValue141);
recoveredValue186 = (int)(recoveredValue142);
recoveredValue187 = (int)(recoveredValue102);
         break joinrecoveredValue143;
      } else {
         if (recoveredValue142 != 0) {
            recoveredValue184 = (int)(recoveredValue139);
recoveredValue185 = (int)(recoveredValue141);
recoveredValue186 = (int)(recoveredValue142);
recoveredValue187 = (int)(recoveredValue102);
            break joinrecoveredValue143;
         } else {
            recoveredValue89[0] = recoveredValue139;
            boolean[] recoveredValue146 = new boolean[1];
            recoveredValue146[0] = ((recoveredValue142 & 1) != 0);
            boolean[] recoveredValue147 = recoveredValue146;
            boolean[] recoveredValue148 = new boolean[1];
            recoveredValue148[0] = ((recoveredValue141 & 1) != 0);
            boolean[] recoveredValue149 = recoveredValue148;
            com.spire.presentation.packages.sprsvda.spr_u2589__u215F_((int[])(recoveredValue89), (java.lang.String)(arg0), (com.spire.presentation.packages.sprxija)(recoveredValue25), (boolean[])(recoveredValue147), (boolean[])(recoveredValue149));
            int recoveredValue150 = recoveredValue89[0];
            int recoveredValue151 = recoveredValue150;
            boolean recoveredValue152 = recoveredValue147[0];
            boolean recoveredValue153 = recoveredValue152;
            boolean recoveredValue154 = recoveredValue149[0];
            boolean recoveredValue155 = recoveredValue154;
            if ((recoveredValue153 ? 1 : 0) == 0) {
               recoveredValue184 = (int)(recoveredValue151);
recoveredValue185 = (int)((recoveredValue155 ? 1 : 0));
recoveredValue186 = (int)((recoveredValue153 ? 1 : 0));
recoveredValue187 = (int)(recoveredValue102);
               break joinrecoveredValue143;
            } else {
               recoveredValue89[0] = recoveredValue151;
               int recoveredValue162;
               joinrecoveredValue157: {
         if (recoveredValue80 == 0) {
                  recoveredValue162 = (int)(0);
                  break joinrecoveredValue157;
               } else {
                  boolean recoveredValue159 = com.spire.presentation.packages.sprsvda.spr_u252A__u2122_((int[])(recoveredValue89), (java.lang.String)(arg0), (boolean)(((1 & 1) != 0)), (boolean)(arg3), (java.lang.RuntimeException[])(arg5));
                  if ((recoveredValue159 ? 1 : 0) != 0) {
                     recoveredValue162 = (int)(0);
                     break joinrecoveredValue157;
                  } else {
                     recoveredValue162 = (int)(1);
                     break joinrecoveredValue157;
                  }
               }
               }
               int recoveredValue163 = recoveredValue162;
               int recoveredValue164 = recoveredValue89[0];
               int recoveredValue165 = recoveredValue164;
               if (!(recoveredValue163 == 0)) {
                  return ((0 & 1) != 0);
               }
               if (recoveredValue32 == 0) {
                  recoveredValue184 = (int)(recoveredValue165);
recoveredValue185 = (int)((recoveredValue155 ? 1 : 0));
recoveredValue186 = (int)((recoveredValue153 ? 1 : 0));
recoveredValue187 = (int)(recoveredValue102);
                  break joinrecoveredValue143;
               } else {
                  recoveredValue89[0] = recoveredValue165;
                  boolean[] recoveredValue167 = new boolean[1];
                  recoveredValue167[0] = ((recoveredValue102 & 1) != 0);
                  boolean[] recoveredValue168 = recoveredValue167;
                  com.spire.presentation.packages.sprsvda.spr_u2534__u215F_((int[])(recoveredValue89), (java.lang.String)(arg0), (com.spire.presentation.packages.sprxija)(recoveredValue25), (boolean[])(recoveredValue168));
                  int recoveredValue169 = recoveredValue89[0];
                  int recoveredValue170 = recoveredValue169;
                  boolean recoveredValue171 = recoveredValue168[0];
                  boolean recoveredValue172 = recoveredValue171;
                  recoveredValue89[0] = recoveredValue170;
                  int recoveredValue179;
                  joinrecoveredValue173: {
            if ((recoveredValue172 ? 1 : 0) == 0) {
                     recoveredValue179 = (int)(0);
                     break joinrecoveredValue173;
                  } else {
                     if (recoveredValue80 == 0) {
                        recoveredValue179 = (int)(0);
                        break joinrecoveredValue173;
                     } else {
                        boolean recoveredValue176 = com.spire.presentation.packages.sprsvda.spr_u252A__u2122_((int[])(recoveredValue89), (java.lang.String)(arg0), (boolean)(((1 & 1) != 0)), (boolean)(arg3), (java.lang.RuntimeException[])(arg5));
                        if ((recoveredValue176 ? 1 : 0) != 0) {
                           recoveredValue179 = (int)(0);
                           break joinrecoveredValue173;
                        } else {
                           recoveredValue179 = (int)(1);
                           break joinrecoveredValue173;
                        }
                     }
                  }
                  }
                  int recoveredValue180 = recoveredValue179;
                  int recoveredValue181 = recoveredValue89[0];
                  int recoveredValue182 = recoveredValue181;
                  if (!(recoveredValue180 == 0)) {
                     return ((0 & 1) != 0);
                  }
                  recoveredValue184 = (int)(recoveredValue182);
recoveredValue185 = (int)((recoveredValue155 ? 1 : 0));
recoveredValue186 = (int)((recoveredValue153 ? 1 : 0));
recoveredValue187 = (int)((recoveredValue172 ? 1 : 0));
                  break joinrecoveredValue143;
               }
            }
         }
      }
      }
      int recoveredValue231;
      int recoveredValue232;
      int recoveredValue233;
      int recoveredValue234;
      joinrecoveredValue188: {
if (recoveredValue32 == 0) {
         recoveredValue231 = (int)(recoveredValue184);
recoveredValue232 = (int)(recoveredValue185);
recoveredValue233 = (int)(recoveredValue186);
recoveredValue234 = (int)(recoveredValue187);
         break joinrecoveredValue188;
      } else {
         if (recoveredValue187 != 0) {
            recoveredValue231 = (int)(recoveredValue184);
recoveredValue232 = (int)(recoveredValue185);
recoveredValue233 = (int)(recoveredValue186);
recoveredValue234 = (int)(recoveredValue187);
            break joinrecoveredValue188;
         } else {
            recoveredValue89[0] = recoveredValue184;
            boolean[] recoveredValue191 = new boolean[1];
            recoveredValue191[0] = ((recoveredValue187 & 1) != 0);
            boolean[] recoveredValue192 = recoveredValue191;
            com.spire.presentation.packages.sprsvda.spr_u2534__u215F_((int[])(recoveredValue89), (java.lang.String)(arg0), (com.spire.presentation.packages.sprxija)(recoveredValue25), (boolean[])(recoveredValue192));
            int recoveredValue193 = recoveredValue89[0];
            int recoveredValue194 = recoveredValue193;
            boolean recoveredValue195 = recoveredValue192[0];
            boolean recoveredValue196 = recoveredValue195;
            if ((recoveredValue195 ? 1 : 0) == 0) {
               recoveredValue231 = (int)(recoveredValue194);
recoveredValue232 = (int)(recoveredValue185);
recoveredValue233 = (int)(recoveredValue186);
recoveredValue234 = (int)((recoveredValue196 ? 1 : 0));
               break joinrecoveredValue188;
            } else {
               recoveredValue89[0] = recoveredValue194;
               int recoveredValue203;
               joinrecoveredValue198: {
         if (recoveredValue80 == 0) {
                  recoveredValue203 = (int)(0);
                  break joinrecoveredValue198;
               } else {
                  boolean recoveredValue200 = com.spire.presentation.packages.sprsvda.spr_u252A__u2122_((int[])(recoveredValue89), (java.lang.String)(arg0), (boolean)(((1 & 1) != 0)), (boolean)(arg3), (java.lang.RuntimeException[])(arg5));
                  if ((recoveredValue200 ? 1 : 0) != 0) {
                     recoveredValue203 = (int)(0);
                     break joinrecoveredValue198;
                  } else {
                     recoveredValue203 = (int)(1);
                     break joinrecoveredValue198;
                  }
               }
               }
               int recoveredValue204 = recoveredValue203;
               int recoveredValue205 = recoveredValue89[0];
               int recoveredValue206 = recoveredValue205;
               if (!(recoveredValue204 == 0)) {
                  return ((0 & 1) != 0);
               }
               if ((recoveredValue196 ? 1 : 0) == 0) {
                  recoveredValue231 = (int)(recoveredValue206);
recoveredValue232 = (int)(recoveredValue185);
recoveredValue233 = (int)(recoveredValue186);
recoveredValue234 = (int)((recoveredValue196 ? 1 : 0));
                  break joinrecoveredValue188;
               } else {
                  if (recoveredValue186 != 0) {
                     recoveredValue231 = (int)(recoveredValue206);
recoveredValue232 = (int)(recoveredValue185);
recoveredValue233 = (int)(recoveredValue186);
recoveredValue234 = (int)((recoveredValue196 ? 1 : 0));
                     break joinrecoveredValue188;
                  } else {
                     if (recoveredValue68 == 0) {
                        recoveredValue231 = (int)(recoveredValue206);
recoveredValue232 = (int)(recoveredValue185);
recoveredValue233 = (int)(recoveredValue186);
recoveredValue234 = (int)((recoveredValue196 ? 1 : 0));
                        break joinrecoveredValue188;
                     } else {
                        recoveredValue89[0] = recoveredValue206;
                        boolean[] recoveredValue210 = new boolean[1];
                        recoveredValue210[0] = ((recoveredValue186 & 1) != 0);
                        boolean[] recoveredValue211 = recoveredValue210;
                        boolean[] recoveredValue212 = new boolean[1];
                        recoveredValue212[0] = ((recoveredValue185 & 1) != 0);
                        boolean[] recoveredValue213 = recoveredValue212;
                        com.spire.presentation.packages.sprsvda.spr_u2589__u215F_((int[])(recoveredValue89), (java.lang.String)(arg0), (com.spire.presentation.packages.sprxija)(recoveredValue25), (boolean[])(recoveredValue211), (boolean[])(recoveredValue213));
                        int recoveredValue214 = recoveredValue89[0];
                        int recoveredValue215 = recoveredValue214;
                        boolean recoveredValue216 = recoveredValue211[0];
                        boolean recoveredValue217 = recoveredValue216;
                        boolean recoveredValue218 = recoveredValue213[0];
                        boolean recoveredValue219 = recoveredValue218;
                        recoveredValue89[0] = recoveredValue215;
                        int recoveredValue226;
                        joinrecoveredValue220: {
                  if ((recoveredValue217 ? 1 : 0) == 0) {
                           recoveredValue226 = (int)(0);
                           break joinrecoveredValue220;
                        } else {
                           if (recoveredValue80 == 0) {
                              recoveredValue226 = (int)(0);
                              break joinrecoveredValue220;
                           } else {
                              boolean recoveredValue223 = com.spire.presentation.packages.sprsvda.spr_u252A__u2122_((int[])(recoveredValue89), (java.lang.String)(arg0), (boolean)(((1 & 1) != 0)), (boolean)(arg3), (java.lang.RuntimeException[])(arg5));
                              if ((recoveredValue223 ? 1 : 0) != 0) {
                                 recoveredValue226 = (int)(0);
                                 break joinrecoveredValue220;
                              } else {
                                 recoveredValue226 = (int)(1);
                                 break joinrecoveredValue220;
                              }
                           }
                        }
                        }
                        int recoveredValue227 = recoveredValue226;
                        int recoveredValue228 = recoveredValue89[0];
                        int recoveredValue229 = recoveredValue228;
                        if (!(recoveredValue227 == 0)) {
                           return ((0 & 1) != 0);
                        }
                        recoveredValue231 = (int)(recoveredValue229);
recoveredValue232 = (int)((recoveredValue219 ? 1 : 0));
recoveredValue233 = (int)((recoveredValue217 ? 1 : 0));
recoveredValue234 = (int)((recoveredValue196 ? 1 : 0));
                        break joinrecoveredValue188;
                     }
                  }
               }
            }
         }
      }
      }
      com.spire.presentation.packages.sprvfha recoveredValue236 = new com.spire.presentation.packages.sprvfha((int)(0));
      com.spire.presentation.packages.sprvfha recoveredValue237 = recoveredValue236;
      int recoveredValue238 = 0;
      int recoveredValue239 = 0;
      int recoveredValue240 = 0;
      int recoveredValue242 = (int)(recoveredValue231);
      com.spire.presentation.packages.sprvfha recoveredValue243 = (com.spire.presentation.packages.sprvfha)(recoveredValue237);
      int recoveredValue244 = (int)(recoveredValue238);
      int recoveredValue245 = (int)(recoveredValue239);
      int recoveredValue414;
      com.spire.presentation.packages.sprvfha recoveredValue415;
      int recoveredValue416;
      int recoveredValue417;
      loopExitrecoveredValue241: {
looprecoveredValue246: while (true) {
         char recoveredValue247 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue242));
         boolean recoveredValue248 = com.spire.presentation.packages.sprsvda.spr_u2541__u2122_((char)(recoveredValue247), (boolean)(((recoveredValue38 & 1) != 0)));
         int recoveredValue403;
         com.spire.presentation.packages.sprvfha recoveredValue404;
         int recoveredValue405;
         int recoveredValue406;
         int recoveredValue407;
         joinrecoveredValue249: {
   if ((recoveredValue248 ? 1 : 0) != 0) {
            if (recoveredValue38 == 0) {
               int recoveredValue301;
               com.spire.presentation.packages.sprvfha recoveredValue302;
               int recoveredValue303;
               joinrecoveredValue250: {
         if (recoveredValue245 == 0) {
                  int recoveredValue251 = recoveredValue244 + (1);
                  java.math.BigInteger recoveredValue254 = new java.math.BigInteger((java.lang.String)((((com.spire.presentation.packages.sprvfha)(recoveredValue243)).toString())));
                  java.math.BigInteger recoveredValue255 = recoveredValue254;
                  java.math.BigInteger recoveredValue256 = java.math.BigInteger.valueOf((long)(10L));
                  java.math.BigInteger recoveredValue257 = ((java.math.BigInteger)(recoveredValue254)).multiply((java.math.BigInteger)(recoveredValue256));
                  char recoveredValue258 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue242));
                  int recoveredValue259 = (recoveredValue258 - 48);
                  int recoveredValue260 = recoveredValue242 + (1);
                  long recoveredValue261 = (long)(recoveredValue259);
                  java.math.BigInteger recoveredValue262 = java.math.BigInteger.valueOf((long)(recoveredValue261));
                  java.math.BigInteger recoveredValue263 = ((java.math.BigInteger)(recoveredValue257)).add((java.math.BigInteger)(recoveredValue262));
                  java.math.BigInteger recoveredValue264 = recoveredValue263;
                  java.math.BigInteger recoveredValue267 = new java.math.BigInteger((java.lang.String)(("18446744073709551615")));
                  int recoveredValue268 = ((java.math.BigInteger)(recoveredValue263)).compareTo((java.math.BigInteger)(recoveredValue267));
                  if (recoveredValue268 > 0) {
                     joinrecoveredValue269: {
               if ((arg3 ? 1 : 0) != 0) {
                        
                        break joinrecoveredValue269;
                     } else {
                        com.spire.presentation.packages.sprskia recoveredValue274 = new com.spire.presentation.packages.sprskia((java.lang.String)((com.spire.presentation.packages.sprztf.spr_u2156__u201C_((java.lang.String)(("1\u0005\u000b\u0011\u0002D\u0013\u000b\bD\u000b\u0005\u0015\u0003\u0002D\b\u0016G\u0010\b\u000bG\u0017\n\u0005\u000b\bI"))))));
                        ((java.lang.Object[])(arg5))[0] = recoveredValue274;
                        
                        break joinrecoveredValue269;
                     }
                     }
                     return ((0 & 1) != 0);
                  } else {
                     java.math.BigInteger recoveredValue276 = java.math.BigInteger.ZERO;
                     int recoveredValue277 = ((java.math.BigInteger)(recoveredValue264)).compareTo((java.math.BigInteger)(recoveredValue276));
                     if (!(recoveredValue277 >= 0)) {
                        joinrecoveredValue278: {
                  if ((arg3 ? 1 : 0) != 0) {
                           
                           break joinrecoveredValue278;
                        } else {
                           com.spire.presentation.packages.sprskia recoveredValue283 = new com.spire.presentation.packages.sprskia((java.lang.String)((com.spire.presentation.packages.sprztf.spr_u2156__u201C_((java.lang.String)(("1\u0005\u000b\u0011\u0002D\u0013\u000b\bD\u000b\u0005\u0015\u0003\u0002D\b\u0016G\u0010\b\u000bG\u0017\n\u0005\u000b\bI"))))));
                           ((java.lang.Object[])(arg5))[0] = recoveredValue283;
                           
                           break joinrecoveredValue278;
                        }
                        }
                        return ((0 & 1) != 0);
                     }
                     com.spire.presentation.packages.sprvfha recoveredValue287 = new com.spire.presentation.packages.sprvfha((long)((((java.math.BigInteger)(recoveredValue264)).longValue())));
                     com.spire.presentation.packages.sprvfha recoveredValue288 = recoveredValue287;
                     recoveredValue301 = (int)(recoveredValue260);
         recoveredValue302 = (com.spire.presentation.packages.sprvfha)(recoveredValue288);
         recoveredValue303 = (int)(recoveredValue251);
                     break joinrecoveredValue250;
                  }
               } else {
                  int recoveredValue290 = recoveredValue242 + (1);
                  int recoveredValue291 = recoveredValue244 + (1);
                  char recoveredValue292 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue242));
                  if (!(recoveredValue292 == 48)) {
                     joinrecoveredValue293: {
               if ((arg3 ? 1 : 0) != 0) {
                        
                        break joinrecoveredValue293;
                     } else {
                        com.spire.presentation.packages.sprskia recoveredValue298 = new com.spire.presentation.packages.sprskia((java.lang.String)((com.spire.presentation.packages.sprjfd.spr_u2156__u201C_((java.lang.String)(("\u007f+E?Lj]%FjE+[-LjF8\t>F%\t9D+E&\u0007"))))));
                        ((java.lang.Object[])(arg5))[0] = recoveredValue298;
                        
                        break joinrecoveredValue293;
                     }
                     }
                     return ((0 & 1) != 0);
                  }
                  recoveredValue301 = (int)(recoveredValue290);
         recoveredValue302 = (com.spire.presentation.packages.sprvfha)(recoveredValue243);
         recoveredValue303 = (int)(recoveredValue291);
                  break joinrecoveredValue250;
               }
               }
               recoveredValue403 = (int)(recoveredValue301);
   recoveredValue404 = (com.spire.presentation.packages.sprvfha)(recoveredValue302);
   recoveredValue405 = (int)(recoveredValue303);
   recoveredValue406 = (int)(recoveredValue245);
   recoveredValue407 = (int)(recoveredValue301);
               break joinrecoveredValue249;
            } else {
               int recoveredValue305 = recoveredValue242 + (1);
               int recoveredValue306 = recoveredValue244 + (1);
               char recoveredValue307 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue242));
               char recoveredValue308 = recoveredValue307;
               boolean recoveredValue309 = com.spire.presentation.packages.sprmbka.spr_u222E__u25A1_((char)(recoveredValue307));
               com.spire.presentation.packages.sprvfha recoveredValue328;
               joinrecoveredValue310: {
         if ((recoveredValue309 ? 1 : 0) == 0) {
                  boolean recoveredValue311 = com.spire.presentation.packages.sprmbka.spr_u3028__u2446__uFEFF__u2014_((char)(recoveredValue308));
                  if ((recoveredValue311 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprvfha recoveredValue315 = new com.spire.presentation.packages.sprvfha((int)(((((recoveredValue308 - 65)) + 10))));
                     com.spire.presentation.packages.sprvfha recoveredValue316 = recoveredValue315;
                     recoveredValue328 = (com.spire.presentation.packages.sprvfha)(recoveredValue316);
                     break joinrecoveredValue310;
                  } else {
                     com.spire.presentation.packages.sprvfha recoveredValue320 = new com.spire.presentation.packages.sprvfha((int)(((((recoveredValue308 - 97)) + 10))));
                     com.spire.presentation.packages.sprvfha recoveredValue321 = recoveredValue320;
                     recoveredValue328 = (com.spire.presentation.packages.sprvfha)(recoveredValue321);
                     break joinrecoveredValue310;
                  }
               } else {
                  com.spire.presentation.packages.sprvfha recoveredValue325 = new com.spire.presentation.packages.sprvfha((int)(((recoveredValue308 - 48))));
                  com.spire.presentation.packages.sprvfha recoveredValue326 = recoveredValue325;
                  recoveredValue328 = (com.spire.presentation.packages.sprvfha)(recoveredValue326);
                  break joinrecoveredValue310;
               }
               }
               if ((arg3 ? 1 : 0) == 0) {
                  java.math.BigInteger recoveredValue331 = new java.math.BigInteger((java.lang.String)((((com.spire.presentation.packages.sprvfha)(recoveredValue243)).toString())));
                  java.math.BigInteger recoveredValue332 = java.math.BigInteger.valueOf((long)(16L));
                  java.math.BigInteger recoveredValue333 = ((java.math.BigInteger)(recoveredValue331)).multiply((java.math.BigInteger)(recoveredValue332));
                  java.math.BigInteger recoveredValue336 = new java.math.BigInteger((java.lang.String)((((com.spire.presentation.packages.sprvfha)(recoveredValue328)).toString())));
                  java.math.BigInteger recoveredValue337 = ((java.math.BigInteger)(recoveredValue333)).add((java.math.BigInteger)(recoveredValue336));
                  java.math.BigInteger recoveredValue338 = recoveredValue337;
                  java.math.BigInteger recoveredValue341 = new java.math.BigInteger((java.lang.String)(("18446744073709551615")));
                  int recoveredValue342 = ((java.math.BigInteger)(recoveredValue337)).compareTo((java.math.BigInteger)(recoveredValue341));
                  if (recoveredValue342 > 0) {
                     com.spire.presentation.packages.sprskia recoveredValue344 = new com.spire.presentation.packages.sprskia();
                     throw recoveredValue344;
                  } else {
                     java.math.BigInteger recoveredValue345 = java.math.BigInteger.ZERO;
                     int recoveredValue346 = ((java.math.BigInteger)(recoveredValue338)).compareTo((java.math.BigInteger)(recoveredValue345));
                     if (!(recoveredValue346 >= 0)) {
                        com.spire.presentation.packages.sprskia recoveredValue348 = new com.spire.presentation.packages.sprskia();
                        throw recoveredValue348;
                     }
                     com.spire.presentation.packages.sprvfha recoveredValue351 = new com.spire.presentation.packages.sprvfha((long)((((java.math.BigInteger)(recoveredValue338)).longValue())));
                     com.spire.presentation.packages.sprvfha recoveredValue352 = recoveredValue351;
                     recoveredValue403 = (int)(recoveredValue305);
   recoveredValue404 = (com.spire.presentation.packages.sprvfha)(recoveredValue352);
   recoveredValue405 = (int)(recoveredValue306);
   recoveredValue406 = (int)(recoveredValue245);
   recoveredValue407 = (int)(recoveredValue305);
                     break joinrecoveredValue249;
                  }
               } else {
                  com.spire.presentation.packages.sprvfha recoveredValue355 = new com.spire.presentation.packages.sprvfha((int)(65535));
                  int recoveredValue356 = ((com.spire.presentation.packages.sprvfha)(recoveredValue243)).spr_u250B__u21AE__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue355));
                  int recoveredValue360;
                  joinrecoveredValue357: {
            if (recoveredValue356 <= 0) {
                     recoveredValue360 = (int)(0);
                     break joinrecoveredValue357;
                  } else {
                     recoveredValue360 = (int)(1);
                     break joinrecoveredValue357;
                  }
                  }
                  int recoveredValue361 = recoveredValue360;
                  com.spire.presentation.packages.sprvfha recoveredValue363 = new com.spire.presentation.packages.sprvfha((int)(16));
                  com.spire.presentation.packages.sprvfha recoveredValue364 = com.spire.presentation.packages.sprvfha.spr_u2585__u21A0__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue243), (com.spire.presentation.packages.sprvfha)(recoveredValue363));
                  com.spire.presentation.packages.sprvfha recoveredValue365 = com.spire.presentation.packages.sprvfha.spr_u252C__u21AE__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue364), (com.spire.presentation.packages.sprvfha)(recoveredValue328));
                  com.spire.presentation.packages.sprvfha recoveredValue366 = recoveredValue365;
                  if (recoveredValue361 == 0) {
                     recoveredValue403 = (int)(recoveredValue305);
   recoveredValue404 = (com.spire.presentation.packages.sprvfha)(recoveredValue366);
   recoveredValue405 = (int)(recoveredValue306);
   recoveredValue406 = (int)(recoveredValue245);
   recoveredValue407 = (int)(recoveredValue305);
                     break joinrecoveredValue249;
                  } else {
                     com.spire.presentation.packages.sprvfha recoveredValue369 = new com.spire.presentation.packages.sprvfha((int)(16));
                     int recoveredValue370 = ((com.spire.presentation.packages.sprvfha)(recoveredValue366)).spr_u250B__u21AE__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue369));
                     if (!(recoveredValue370 >= 0)) {
                        return ((0 & 1) != 0);
                     }
                     recoveredValue403 = (int)(recoveredValue305);
   recoveredValue404 = (com.spire.presentation.packages.sprvfha)(recoveredValue366);
   recoveredValue405 = (int)(recoveredValue306);
   recoveredValue406 = (int)(recoveredValue245);
   recoveredValue407 = (int)(recoveredValue305);
                     break joinrecoveredValue249;
                  }
               }
            }
         } else {
            recoveredValue89[0] = recoveredValue242;
            int recoveredValue381;
            joinrecoveredValue372: {
      if (recoveredValue44 == 0) {
               recoveredValue381 = (int)(0);
               break joinrecoveredValue372;
            } else {
               java.lang.String recoveredValue374 = ((com.spire.presentation.packages.sprxija)(recoveredValue25)).spr_u2102__u232B__uFEFF__u2014_();
               boolean recoveredValue375 = com.spire.presentation.packages.sprsvda.spr_u25A8__u215F_((int[])(recoveredValue89), (java.lang.String)(arg0), (java.lang.String)(recoveredValue374));
               if ((recoveredValue375 ? 1 : 0) != 0) {
                  recoveredValue381 = (int)(1);
                  break joinrecoveredValue372;
               } else {
                  java.lang.String recoveredValue377 = ((com.spire.presentation.packages.sprxija)(recoveredValue25)).spr_u2545__u232B__uFEFF__u2014_();
                  boolean recoveredValue378 = com.spire.presentation.packages.sprsvda.spr_u25A8__u215F_((int[])(recoveredValue89), (java.lang.String)(arg0), (java.lang.String)(recoveredValue377));
                  if ((recoveredValue378 ? 1 : 0) == 0) {
                     recoveredValue381 = (int)(0);
                     break joinrecoveredValue372;
                  } else {
                     recoveredValue381 = (int)(1);
                     break joinrecoveredValue372;
                  }
               }
            }
            }
            int recoveredValue382 = recoveredValue381;
            int recoveredValue383 = recoveredValue89[0];
            int recoveredValue384 = recoveredValue383;
            if (recoveredValue382 == 0) {
               recoveredValue89[0] = recoveredValue384;
               int recoveredValue395;
               joinrecoveredValue385: {
         if (recoveredValue245 != 0) {
                  recoveredValue395 = (int)(0);
                  break joinrecoveredValue385;
               } else {
                  if (recoveredValue50 == 0) {
                     recoveredValue395 = (int)(0);
                     break joinrecoveredValue385;
                  } else {
                     java.lang.String recoveredValue388 = ((com.spire.presentation.packages.sprxija)(recoveredValue25)).spr_u233C__u232C__uFEFF__u2014_();
                     boolean recoveredValue389 = com.spire.presentation.packages.sprsvda.spr_u25A8__u215F_((int[])(recoveredValue89), (java.lang.String)(arg0), (java.lang.String)(recoveredValue388));
                     if ((recoveredValue389 ? 1 : 0) != 0) {
                        recoveredValue395 = (int)(1);
                        break joinrecoveredValue385;
                     } else {
                        java.lang.String recoveredValue391 = ((com.spire.presentation.packages.sprxija)(recoveredValue25)).spr_u2031__u232C__uFEFF__u2014_();
                        boolean recoveredValue392 = com.spire.presentation.packages.sprsvda.spr_u25A8__u215F_((int[])(recoveredValue89), (java.lang.String)(arg0), (java.lang.String)(recoveredValue391));
                        if ((recoveredValue392 ? 1 : 0) == 0) {
                           recoveredValue395 = (int)(0);
                           break joinrecoveredValue385;
                        } else {
                           recoveredValue395 = (int)(1);
                           break joinrecoveredValue385;
                        }
                     }
                  }
               }
               }
               int recoveredValue396 = recoveredValue395;
               int recoveredValue397 = recoveredValue89[0];
               int recoveredValue398 = recoveredValue397;
               if (recoveredValue396 == 0) {
                  recoveredValue414 = (int)(recoveredValue398);
recoveredValue415 = (com.spire.presentation.packages.sprvfha)(recoveredValue243);
recoveredValue416 = (int)(recoveredValue244);
recoveredValue417 = (int)(recoveredValue245);
                  break loopExitrecoveredValue241;
               } else {
                  int recoveredValue400 = 1;
                  recoveredValue403 = (int)(recoveredValue398);
   recoveredValue404 = (com.spire.presentation.packages.sprvfha)(recoveredValue243);
   recoveredValue405 = (int)(recoveredValue244);
   recoveredValue406 = (int)(recoveredValue400);
   recoveredValue407 = (int)(recoveredValue398);
                  break joinrecoveredValue249;
               }
            } else {
               recoveredValue403 = (int)(recoveredValue384);
   recoveredValue404 = (com.spire.presentation.packages.sprvfha)(recoveredValue243);
   recoveredValue405 = (int)(recoveredValue244);
   recoveredValue406 = (int)(recoveredValue245);
   recoveredValue407 = (int)(recoveredValue384);
               break joinrecoveredValue249;
            }
         }
         }
         int recoveredValue408 = ((java.lang.String)(arg0)).length();
         if (recoveredValue407 < recoveredValue408) {
            int recoveredValue409 = (int)(recoveredValue403);
            com.spire.presentation.packages.sprvfha recoveredValue410 = (com.spire.presentation.packages.sprvfha)(recoveredValue404);
            int recoveredValue411 = (int)(recoveredValue405);
            int recoveredValue412 = (int)(recoveredValue406);
            recoveredValue242 = recoveredValue409;
            recoveredValue243 = recoveredValue410;
            recoveredValue244 = recoveredValue411;
            recoveredValue245 = recoveredValue412;
            continue looprecoveredValue246;
         } else {
            recoveredValue414 = (int)(recoveredValue403);
recoveredValue415 = (com.spire.presentation.packages.sprvfha)(recoveredValue404);
recoveredValue416 = (int)(recoveredValue405);
recoveredValue417 = (int)(recoveredValue406);
            break loopExitrecoveredValue241;
         }
      }
      }
      if (!(recoveredValue416 != 0)) {
         joinrecoveredValue418: {
   if ((arg3 ? 1 : 0) != 0) {
            
            break joinrecoveredValue418;
         } else {
            com.spire.presentation.packages.sprcqq recoveredValue420 = com.spire.presentation.packages.sprsvda.spr_u2533__u215F_();
            ((java.lang.Object[])(arg5))[0] = recoveredValue420;
            
            break joinrecoveredValue418;
         }
         }
         return ((0 & 1) != 0);
      }
      int recoveredValue439;
      int recoveredValue440;
      joinrecoveredValue422: {
if (recoveredValue86 == 0) {
         recoveredValue439 = (int)(recoveredValue414);
recoveredValue440 = (int)(recoveredValue240);
         break joinrecoveredValue422;
      } else {
         recoveredValue89[0] = recoveredValue414;
         int[] recoveredValue424 = new int[1];
         recoveredValue424[0] = recoveredValue240;
         int[] recoveredValue425 = recoveredValue424;
         boolean recoveredValue426 = com.spire.presentation.packages.sprsvda.spr_u00AE__u2122_((int[])(recoveredValue89), (java.lang.String)(arg0), (int[])(recoveredValue425), (boolean)(arg3), (java.lang.RuntimeException[])(arg5));
         int recoveredValue432;
         joinrecoveredValue427: {
   if ((recoveredValue426 ? 1 : 0) == 0) {
            recoveredValue432 = (int)(0);
            break joinrecoveredValue427;
         } else {
            java.lang.RuntimeException recoveredValue429 = arg5[0];
            if (recoveredValue429 == null) {
               recoveredValue432 = (int)(0);
               break joinrecoveredValue427;
            } else {
               recoveredValue432 = (int)(1);
               break joinrecoveredValue427;
            }
         }
         }
         int recoveredValue433 = recoveredValue432;
         int recoveredValue434 = recoveredValue89[0];
         int recoveredValue435 = recoveredValue434;
         int recoveredValue436 = recoveredValue425[0];
         int recoveredValue437 = recoveredValue436;
         if (!(recoveredValue433 == 0)) {
            return ((0 & 1) != 0);
         }
         recoveredValue439 = (int)(recoveredValue435);
recoveredValue440 = (int)(recoveredValue437);
         break joinrecoveredValue422;
      }
      }
      int recoveredValue467;
      int recoveredValue468;
      int recoveredValue469;
      joinrecoveredValue441: {
if (recoveredValue62 == 0) {
         recoveredValue467 = (int)(recoveredValue439);
recoveredValue468 = (int)(recoveredValue232);
recoveredValue469 = (int)(recoveredValue233);
         break joinrecoveredValue441;
      } else {
         if (recoveredValue233 != 0) {
            recoveredValue467 = (int)(recoveredValue439);
recoveredValue468 = (int)(recoveredValue232);
recoveredValue469 = (int)(recoveredValue233);
            break joinrecoveredValue441;
         } else {
            recoveredValue89[0] = recoveredValue439;
            boolean[] recoveredValue444 = new boolean[1];
            recoveredValue444[0] = ((recoveredValue233 & 1) != 0);
            boolean[] recoveredValue445 = recoveredValue444;
            boolean[] recoveredValue446 = new boolean[1];
            recoveredValue446[0] = ((recoveredValue232 & 1) != 0);
            boolean[] recoveredValue447 = recoveredValue446;
            com.spire.presentation.packages.sprsvda.spr_u2589__u215F_((int[])(recoveredValue89), (java.lang.String)(arg0), (com.spire.presentation.packages.sprxija)(recoveredValue25), (boolean[])(recoveredValue445), (boolean[])(recoveredValue447));
            int recoveredValue448 = recoveredValue89[0];
            int recoveredValue449 = recoveredValue448;
            boolean recoveredValue450 = recoveredValue445[0];
            boolean recoveredValue451 = recoveredValue450;
            boolean recoveredValue452 = recoveredValue447[0];
            boolean recoveredValue453 = recoveredValue452;
            if ((recoveredValue451 ? 1 : 0) == 0) {
               recoveredValue467 = (int)(recoveredValue449);
recoveredValue468 = (int)((recoveredValue453 ? 1 : 0));
recoveredValue469 = (int)((recoveredValue451 ? 1 : 0));
               break joinrecoveredValue441;
            } else {
               int recoveredValue455 = ((java.lang.String)(arg0)).length();
               if (recoveredValue449 >= recoveredValue455) {
                  recoveredValue467 = (int)(recoveredValue449);
recoveredValue468 = (int)((recoveredValue453 ? 1 : 0));
recoveredValue469 = (int)((recoveredValue451 ? 1 : 0));
                  break joinrecoveredValue441;
               } else {
                  recoveredValue89[0] = recoveredValue449;
                  int recoveredValue462;
                  joinrecoveredValue457: {
            if (recoveredValue74 == 0) {
                     recoveredValue462 = (int)(0);
                     break joinrecoveredValue457;
                  } else {
                     boolean recoveredValue459 = com.spire.presentation.packages.sprsvda.spr_u252A__u2122_((int[])(recoveredValue89), (java.lang.String)(arg0), (boolean)(((1 & 1) != 0)), (boolean)(arg3), (java.lang.RuntimeException[])(arg5));
                     if ((recoveredValue459 ? 1 : 0) != 0) {
                        recoveredValue462 = (int)(0);
                        break joinrecoveredValue457;
                     } else {
                        recoveredValue462 = (int)(1);
                        break joinrecoveredValue457;
                     }
                  }
                  }
                  int recoveredValue463 = recoveredValue462;
                  int recoveredValue464 = recoveredValue89[0];
                  int recoveredValue465 = recoveredValue464;
                  if (!(recoveredValue463 == 0)) {
                     return ((0 & 1) != 0);
                  }
                  recoveredValue467 = (int)(recoveredValue465);
recoveredValue468 = (int)((recoveredValue453 ? 1 : 0));
recoveredValue469 = (int)((recoveredValue451 ? 1 : 0));
                  break joinrecoveredValue441;
               }
            }
         }
      }
      }
      int recoveredValue515;
      int recoveredValue516;
      int recoveredValue517;
      int recoveredValue518;
      joinrecoveredValue470: {
if (recoveredValue32 == 0) {
         recoveredValue515 = (int)(recoveredValue467);
recoveredValue516 = (int)(recoveredValue468);
recoveredValue517 = (int)(recoveredValue469);
recoveredValue518 = (int)(recoveredValue234);
         break joinrecoveredValue470;
      } else {
         if (recoveredValue234 != 0) {
            recoveredValue515 = (int)(recoveredValue467);
recoveredValue516 = (int)(recoveredValue468);
recoveredValue517 = (int)(recoveredValue469);
recoveredValue518 = (int)(recoveredValue234);
            break joinrecoveredValue470;
         } else {
            recoveredValue89[0] = recoveredValue467;
            int recoveredValue480;
            joinrecoveredValue473: {
      if (recoveredValue74 == 0) {
               recoveredValue480 = (int)(0);
               break joinrecoveredValue473;
            } else {
               int recoveredValue475 = ((java.lang.String)(arg0)).length();
               if (recoveredValue467 >= recoveredValue475) {
                  recoveredValue480 = (int)(0);
                  break joinrecoveredValue473;
               } else {
                  boolean recoveredValue477 = com.spire.presentation.packages.sprsvda.spr_u252A__u2122_((int[])(recoveredValue89), (java.lang.String)(arg0), (boolean)(((0 & 1) != 0)), (boolean)(arg3), (java.lang.RuntimeException[])(arg5));
                  if ((recoveredValue477 ? 1 : 0) != 0) {
                     recoveredValue480 = (int)(0);
                     break joinrecoveredValue473;
                  } else {
                     recoveredValue480 = (int)(1);
                     break joinrecoveredValue473;
                  }
               }
            }
            }
            int recoveredValue481 = recoveredValue480;
            int recoveredValue482 = recoveredValue89[0];
            int recoveredValue483 = recoveredValue482;
            if (!(recoveredValue481 == 0)) {
               return ((0 & 1) != 0);
            }
            recoveredValue89[0] = recoveredValue483;
            boolean[] recoveredValue484 = new boolean[1];
            recoveredValue484[0] = ((recoveredValue234 & 1) != 0);
            boolean[] recoveredValue485 = recoveredValue484;
            com.spire.presentation.packages.sprsvda.spr_u2534__u215F_((int[])(recoveredValue89), (java.lang.String)(arg0), (com.spire.presentation.packages.sprxija)(recoveredValue25), (boolean[])(recoveredValue485));
            int recoveredValue486 = recoveredValue89[0];
            int recoveredValue487 = recoveredValue486;
            boolean recoveredValue488 = recoveredValue485[0];
            boolean recoveredValue489 = recoveredValue488;
            if ((recoveredValue488 ? 1 : 0) == 0) {
               recoveredValue515 = (int)(recoveredValue487);
recoveredValue516 = (int)(recoveredValue468);
recoveredValue517 = (int)(recoveredValue469);
recoveredValue518 = (int)((recoveredValue489 ? 1 : 0));
               break joinrecoveredValue470;
            } else {
               int recoveredValue491 = ((java.lang.String)(arg0)).length();
               if (recoveredValue487 >= recoveredValue491) {
                  recoveredValue515 = (int)(recoveredValue487);
recoveredValue516 = (int)(recoveredValue468);
recoveredValue517 = (int)(recoveredValue469);
recoveredValue518 = (int)((recoveredValue489 ? 1 : 0));
                  break joinrecoveredValue470;
               } else {
                  recoveredValue89[0] = recoveredValue487;
                  int recoveredValue498;
                  joinrecoveredValue493: {
            if (recoveredValue74 == 0) {
                     recoveredValue498 = (int)(0);
                     break joinrecoveredValue493;
                  } else {
                     boolean recoveredValue495 = com.spire.presentation.packages.sprsvda.spr_u252A__u2122_((int[])(recoveredValue89), (java.lang.String)(arg0), (boolean)(((1 & 1) != 0)), (boolean)(arg3), (java.lang.RuntimeException[])(arg5));
                     if ((recoveredValue495 ? 1 : 0) != 0) {
                        recoveredValue498 = (int)(0);
                        break joinrecoveredValue493;
                     } else {
                        recoveredValue498 = (int)(1);
                        break joinrecoveredValue493;
                     }
                  }
                  }
                  int recoveredValue499 = recoveredValue498;
                  int recoveredValue500 = recoveredValue89[0];
                  int recoveredValue501 = recoveredValue500;
                  if (!(recoveredValue499 == 0)) {
                     return ((0 & 1) != 0);
                  }
                  if (recoveredValue469 != 0) {
                     recoveredValue515 = (int)(recoveredValue501);
recoveredValue516 = (int)(recoveredValue468);
recoveredValue517 = (int)(recoveredValue469);
recoveredValue518 = (int)((recoveredValue489 ? 1 : 0));
                     break joinrecoveredValue470;
                  } else {
                     if (recoveredValue62 == 0) {
                        recoveredValue515 = (int)(recoveredValue501);
recoveredValue516 = (int)(recoveredValue468);
recoveredValue517 = (int)(recoveredValue469);
recoveredValue518 = (int)((recoveredValue489 ? 1 : 0));
                        break joinrecoveredValue470;
                     } else {
                        recoveredValue89[0] = recoveredValue501;
                        boolean[] recoveredValue504 = new boolean[1];
                        recoveredValue504[0] = ((recoveredValue469 & 1) != 0);
                        boolean[] recoveredValue505 = recoveredValue504;
                        boolean[] recoveredValue506 = new boolean[1];
                        recoveredValue506[0] = ((recoveredValue468 & 1) != 0);
                        boolean[] recoveredValue507 = recoveredValue506;
                        com.spire.presentation.packages.sprsvda.spr_u2589__u215F_((int[])(recoveredValue89), (java.lang.String)(arg0), (com.spire.presentation.packages.sprxija)(recoveredValue25), (boolean[])(recoveredValue505), (boolean[])(recoveredValue507));
                        int recoveredValue508 = recoveredValue89[0];
                        int recoveredValue509 = recoveredValue508;
                        boolean recoveredValue510 = recoveredValue505[0];
                        boolean recoveredValue511 = recoveredValue510;
                        boolean recoveredValue512 = recoveredValue507[0];
                        boolean recoveredValue513 = recoveredValue512;
                        recoveredValue515 = (int)(recoveredValue509);
recoveredValue516 = (int)((recoveredValue513 ? 1 : 0));
recoveredValue517 = (int)((recoveredValue511 ? 1 : 0));
recoveredValue518 = (int)((recoveredValue489 ? 1 : 0));
                        break joinrecoveredValue470;
                     }
                  }
               }
            }
         }
      }
      }
      recoveredValue89[0] = recoveredValue515;
      int recoveredValue526;
      joinrecoveredValue519: {
if (recoveredValue74 == 0) {
         recoveredValue526 = (int)(0);
         break joinrecoveredValue519;
      } else {
         int recoveredValue521 = ((java.lang.String)(arg0)).length();
         if (recoveredValue515 >= recoveredValue521) {
            recoveredValue526 = (int)(0);
            break joinrecoveredValue519;
         } else {
            boolean recoveredValue523 = com.spire.presentation.packages.sprsvda.spr_u252A__u2122_((int[])(recoveredValue89), (java.lang.String)(arg0), (boolean)(((0 & 1) != 0)), (boolean)(arg3), (java.lang.RuntimeException[])(arg5));
            if ((recoveredValue523 ? 1 : 0) != 0) {
               recoveredValue526 = (int)(0);
               break joinrecoveredValue519;
            } else {
               recoveredValue526 = (int)(1);
               break joinrecoveredValue519;
            }
         }
      }
      }
      int recoveredValue527 = recoveredValue526;
      int recoveredValue528 = recoveredValue89[0];
      int recoveredValue529 = recoveredValue528;
      if (!(recoveredValue527 == 0)) {
         return ((0 & 1) != 0);
      }
      int recoveredValue561;
      joinrecoveredValue530: {
if (recoveredValue140 == 0) {
         recoveredValue561 = (int)(recoveredValue529);
         break joinrecoveredValue530;
      } else {
         int recoveredValue532 = ((java.lang.String)(arg0)).length();
         int recoveredValue556;
         joinrecoveredValue533: {
   if (recoveredValue529 >= recoveredValue532) {
            recoveredValue556 = (int)(recoveredValue529);
            break joinrecoveredValue533;
         } else {
            char recoveredValue535 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue529));
            int recoveredValue536 = recoveredValue529 + (1);
            if (!(recoveredValue535 == 41)) {
               recoveredValue556 = (int)(recoveredValue536);
               break joinrecoveredValue533;
            }
            recoveredValue89[0] = recoveredValue536;
            if (recoveredValue74 == 0) {
               int recoveredValue538 = 0;
               int recoveredValue539 = recoveredValue89[0];
               int recoveredValue540 = recoveredValue539;
               if (!(recoveredValue538 == 0)) {
                  return ((0 & 1) != 0);
               }
               recoveredValue561 = (int)(recoveredValue540);
               break joinrecoveredValue530;
            } else {
               int recoveredValue542 = ((java.lang.String)(arg0)).length();
               if (recoveredValue536 >= recoveredValue542) {
                  int recoveredValue543 = 0;
                  int recoveredValue544 = recoveredValue89[0];
                  int recoveredValue545 = recoveredValue544;
                  if (!(recoveredValue543 == 0)) {
                     return ((0 & 1) != 0);
                  }
                  recoveredValue561 = (int)(recoveredValue545);
                  break joinrecoveredValue530;
               } else {
                  boolean recoveredValue547 = com.spire.presentation.packages.sprsvda.spr_u252A__u2122_((int[])(recoveredValue89), (java.lang.String)(arg0), (boolean)(((0 & 1) != 0)), (boolean)(arg3), (java.lang.RuntimeException[])(arg5));
                  if ((recoveredValue547 ? 1 : 0) != 0) {
                     int recoveredValue548 = 0;
                     int recoveredValue549 = recoveredValue89[0];
                     int recoveredValue550 = recoveredValue549;
                     if (!(recoveredValue548 == 0)) {
                        return ((0 & 1) != 0);
                     }
                     recoveredValue561 = (int)(recoveredValue550);
                     break joinrecoveredValue530;
                  } else {
                     int recoveredValue552 = 1;
                     int recoveredValue553 = recoveredValue89[0];
                     int recoveredValue554 = recoveredValue553;
                     if (!(recoveredValue552 == 0)) {
                        return ((0 & 1) != 0);
                     }
                     recoveredValue561 = (int)(recoveredValue554);
                     break joinrecoveredValue530;
                  }
               }
            }
         }
         }
         joinrecoveredValue557: {
   if ((arg3 ? 1 : 0) != 0) {
            
            break joinrecoveredValue557;
         } else {
            com.spire.presentation.packages.sprcqq recoveredValue559 = com.spire.presentation.packages.sprsvda.spr_u2533__u215F_();
            ((java.lang.Object[])(arg5))[0] = recoveredValue559;
            
            break joinrecoveredValue557;
         }
         }
         return ((0 & 1) != 0);
      }
      }
      int recoveredValue562 = ((java.lang.String)(arg0)).length();
      joinrecoveredValue563: {
if (recoveredValue561 >= recoveredValue562) {
         
         break joinrecoveredValue563;
      } else {
         char recoveredValue565 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue561));
         if (!(recoveredValue565 == 0)) {
            joinrecoveredValue566: {
      if ((arg3 ? 1 : 0) != 0) {
               
               break joinrecoveredValue566;
            } else {
               com.spire.presentation.packages.sprcqq recoveredValue568 = com.spire.presentation.packages.sprsvda.spr_u2533__u215F_();
               ((java.lang.Object[])(arg5))[0] = recoveredValue568;
               
               break joinrecoveredValue566;
            }
            }
            return ((0 & 1) != 0);
         }
         
         break joinrecoveredValue563;
      }
      }
      joinrecoveredValue571: {
if (recoveredValue516 == 0) {
         
         break joinrecoveredValue571;
      } else {
         com.spire.presentation.packages.sprvfha recoveredValue574 = new com.spire.presentation.packages.sprvfha((int)(0));
         int recoveredValue575 = ((com.spire.presentation.packages.sprvfha)(recoveredValue415)).spr_u250B__u21AE__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue574));
         if (!(recoveredValue575 <= 0)) {
            joinrecoveredValue576: {
      if ((arg3 ? 1 : 0) != 0) {
               
               break joinrecoveredValue576;
            } else {
               com.spire.presentation.packages.sprskia recoveredValue581 = new com.spire.presentation.packages.sprskia((java.lang.String)((com.spire.presentation.packages.sprjfd.spr_u2156__u201C_((java.lang.String)(("g/N+]#_/\t$\\'K/["))))));
               ((java.lang.Object[])(arg5))[0] = recoveredValue581;
               
               break joinrecoveredValue576;
            }
            }
            return ((0 & 1) != 0);
         }
         
         break joinrecoveredValue571;
      }
      }
      com.spire.presentation.packages.sprvfha recoveredValue619;
      joinrecoveredValue584: {
if (recoveredValue440 <= 0) {
         recoveredValue619 = (com.spire.presentation.packages.sprvfha)(recoveredValue415);
         break joinrecoveredValue584;
      } else {
         double recoveredValue586 = (double)(recoveredValue440);
         double recoveredValue587 = java.lang.Math.pow((double)(10.0D), (double)(recoveredValue586));
         java.math.BigDecimal recoveredValue588 = java.math.BigDecimal.valueOf((double)(recoveredValue587));
         java.math.BigDecimal recoveredValue591 = new java.math.BigDecimal((java.lang.String)((((com.spire.presentation.packages.sprvfha)(recoveredValue415)).toString())));
         java.math.BigDecimal recoveredValue592 = ((java.math.BigDecimal)(recoveredValue588)).multiply((java.math.BigDecimal)(recoveredValue591));
         java.math.BigDecimal recoveredValue593 = recoveredValue592;
         java.math.BigDecimal recoveredValue595 = new java.math.BigDecimal((int)(-2147483648));
         int recoveredValue596 = ((java.math.BigDecimal)(recoveredValue592)).compareTo((java.math.BigDecimal)(recoveredValue595));
         if (recoveredValue596 < 0) {
            joinrecoveredValue597: {
      if ((arg3 ? 1 : 0) != 0) {
               
               break joinrecoveredValue597;
            } else {
               com.spire.presentation.packages.sprskia recoveredValue602 = new com.spire.presentation.packages.sprskia((java.lang.String)((com.spire.presentation.packages.sprztf.spr_u2156__u201C_((java.lang.String)(("1\u0005\u000b\u0011\u0002D\u0013\u000b\bD\u000b\u0005\u0015\u0003\u0002D\b\u0016G\u0010\b\u000bG\u0017\n\u0005\u000b\bI"))))));
               ((java.lang.Object[])(arg5))[0] = recoveredValue602;
               
               break joinrecoveredValue597;
            }
            }
            return ((0 & 1) != 0);
         } else {
            java.math.BigDecimal recoveredValue605 = new java.math.BigDecimal((int)(2147483647));
            int recoveredValue606 = ((java.math.BigDecimal)(recoveredValue593)).compareTo((java.math.BigDecimal)(recoveredValue605));
            if (!(recoveredValue606 <= 0)) {
               joinrecoveredValue607: {
         if ((arg3 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue607;
               } else {
                  com.spire.presentation.packages.sprskia recoveredValue612 = new com.spire.presentation.packages.sprskia((java.lang.String)((com.spire.presentation.packages.sprztf.spr_u2156__u201C_((java.lang.String)(("1\u0005\u000b\u0011\u0002D\u0013\u000b\bD\u000b\u0005\u0015\u0003\u0002D\b\u0016G\u0010\b\u000bG\u0017\n\u0005\u000b\bI"))))));
                  ((java.lang.Object[])(arg5))[0] = recoveredValue612;
                  
                  break joinrecoveredValue607;
               }
               }
               return ((0 & 1) != 0);
            }
            com.spire.presentation.packages.sprvfha recoveredValue616 = new com.spire.presentation.packages.sprvfha((long)((((java.math.BigDecimal)(recoveredValue593)).longValue())));
            com.spire.presentation.packages.sprvfha recoveredValue617 = recoveredValue616;
            recoveredValue619 = (com.spire.presentation.packages.sprvfha)(recoveredValue617);
            break joinrecoveredValue584;
         }
      }
      }
      long recoveredValue620 = ((com.spire.presentation.packages.sprvfha)(recoveredValue619)).longValue();
      arg4[0] = recoveredValue620;
      return ((1 & 1) != 0);
   }

   public static boolean spr_u2154__u2159_/* $VF was: spr⅔⅙ */(String s, boolean i, long[] along, RuntimeException[] aruntimeexception) {
      long j = 0L;
      boolean flag = false;
      boolean flag1 = false;
      aruntimeexception[0] = null;
      along[0] = 0L;
      if (s == null) {
         if (!i) {
            boolean flag2 = false;
            aruntimeexception[0] = new sprkyja("s");
         }

         return false;
      } else {
         int k = s.length();
         int l;
         int j1 = l = 0;

         while (true) {
            if (j1 >= k) {
               j1 = l;
               break;
            }

            if (!sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(s.charAt(l))) {
               j1 = l;
               break;
            }

            j1 = ++l;
         }

         if (j1 == k) {
            if (!i) {
               aruntimeexception[0] = new sprrpha();
            }

            return false;
         } else {
            if (s.charAt(l) == '+') {
               j1 = ++l;
            } else {
               if (s.charAt(l) == '-') {
                  flag1 = true;
                  l++;
               }

               j1 = l;
            }

            for (; j1 < k; j1 = ++l) {
               char c0;
               if ((c0 = s.charAt(l)) >= '0' && c0 <= '9') {
                  long i1 = c0 - '0';
                  sprvfha sprvfhax = new sprvfha(j);
                  sprvfha sprvfhax__local601_27 = new sprvfha(i1);
                  if (sprvfhax__local601_27.spr_u250B__u21AE__uFEFF__u2014_/* $VF was: spr┋↮﻿— */(sprvfha.spr_u2023__u21C6__uFEFF__u2014_/* $VF was: spr‣⇆﻿— */(sprvfha.spr_u201C_, new sprvfha(10))) > 0
                     || sprvfhax__local601_27.spr_u2508__u21C7__uFEFF__u2014_/* $VF was: spr┈⇇﻿— */(sprvfha.spr_u2023__u21C6__uFEFF__u2014_/* $VF was: spr‣⇆﻿— */(sprvfha.spr_u201C_, new sprvfha(10)))
                        && sprvfhax__local601_27.spr_u250B__u21AE__uFEFF__u2014_/* $VF was: spr┋↮﻿— */(sprvfha.spr_u2327__u21AE__uFEFF__u2014_/* $VF was: spr⌧↮﻿— */(sprvfha.spr_u201C_, new sprvfha(10))) > 0) {
                     if (!i) {
                        aruntimeexception[0] = new sprskia(sprjfd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f+E?Lj@9\t>F%\t&H8N/\u0007"));
                     }

                     return false;
                  }

                  j = j * 10L + (i1 & 4294967295L);
                  flag = true;
               } else if (!sprsvda.spr_u2242__u2122_/* $VF was: spr≂™ */((boolean)i, s, l, aruntimeexception)) {
                  return false;
               }
            }

            if (!flag) {
               if (!i) {
                  aruntimeexception[0] = new sprrpha();
               }

               return false;
            } else if (flag1 && j > 0L) {
               if (!i) {
                  aruntimeexception[0] = new sprskia(
                     sprztf.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u0002\u0003\u0006\u0010\u000e\u0012\u0002D\t\u0011\n\u0006\u0002\u0016I")
                  );
               }

               return false;
            } else {
               along[0] = j;
               return true;
            }
         }
      }
   }

   public static boolean spr_u222D__u215A_/* $VF was: spr∭⅚ */(String s, long[] along) {
      Object object = null;
      RuntimeException[] aruntimeexception1 = new RuntimeException[1];
      boolean flag1 = true;
      aruntimeexception1[0] = (RuntimeException)object;
      RuntimeException[] aruntimeexception = aruntimeexception1;
      boolean flag = !spr_u2154__u2159_/* $VF was: spr⅔⅙ */(s, true, along, aruntimeexception);
      object = aruntimeexception[0];
      if (flag) {
         along[0] = 0L;
         return false;
      } else {
         return true;
      }
   }


   public sprwxca() {
      super();
      return;
   }
}
