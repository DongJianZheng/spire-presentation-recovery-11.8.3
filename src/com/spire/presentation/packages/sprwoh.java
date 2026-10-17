package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawc;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprhdf;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprtth;
import com.spire.presentation.packages.sprwuh;
import com.spire.presentation.packages.sprxcja;
import java.math.BigInteger;
import java.security.SecureRandom;

public abstract class sprwoh {
   private static final BigInteger spr_u2026_ = BigInteger.valueOf(1L);
   public static final int spr_u203C_ = 211;
   private static final BigInteger spr_u201D_ = BigInteger.valueOf(3L);
   private static final BigInteger spr_u2031_ = BigInteger.valueOf(2L);

   public static boolean spr_u252F__u233B_(java.math.BigInteger arg0) {
      java.lang.String recoveredValue0 = "bBoGhG`Wd";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      com.spire.presentation.packages.sprwoh.spr_u215B__u233B_((java.math.BigInteger)(arg0), (java.lang.String)(recoveredValue1));
      boolean recoveredValue2 = com.spire.presentation.packages.sprwoh.spr_u2019__u233C_((java.math.BigInteger)(arg0));
      return recoveredValue2;
   }

   public static boolean spr_u2516__u233B_/* $VF was: spr┖⌻ */(BigInteger biginteger, BigInteger biginteger1) {
      spr_u215B__u233B_/* $VF was: spr⅛⌻ */(biginteger, sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */(")`$e#e+u/"));
      spr_u215B__u233B_/* $VF was: spr⅛⌻ */(biginteger1, "base");
      if (biginteger1.compareTo(biginteger.subtract(spr_u2026_)) >= 0) {
         throw new IllegalArgumentException(sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004cBrF&\u0003lVrW!Ad\u0003=\u0003)\u0004bBoGhG`Wd\u0004!\u000e!\u0012("));
      }

      if (biginteger.bitLength() == 2) {
         return true;
      }

      BigInteger biginteger2 = biginteger;
      BigInteger biginteger3;
      BigInteger biginteger5 = biginteger3 = biginteger.subtract(spr_u2026_);
      int i;
      BigInteger biginteger4 = biginteger5.shiftRight(i = biginteger5.getLowestSetBit());
      return spr_u252C__u233C_/* $VF was: spr┬⌼ */(biginteger2, biginteger3, biginteger4, i, biginteger1);
   }

   public static boolean spr_u2517__u233B_/* $VF was: spr┗⌻ */(BigInteger biginteger, SecureRandom securerandom, int i) {
      spr_u215B__u233B_/* $VF was: spr⅛⌻ */(biginteger, sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */(")`$e#e+u/"));
      if (securerandom == null) {
         throw new IllegalArgumentException(sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("&Q`MeLl\u0004!@`MoLu\u0003cF!MtOm"));
      }

      if (i < 1) {
         throw new IllegalArgumentException(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("&#u/s+u#n$rm!'t9ujc/!t!z"));
      }

      if (biginteger.bitLength() == 2) {
         return true;
      }

      if (!biginteger.testBit(0)) {
         return false;
      }

      BigInteger biginteger1;
      BigInteger biginteger6 = biginteger1 = biginteger;
      BigInteger biginteger2 = biginteger.subtract(spr_u2026_);
      BigInteger biginteger3 = biginteger6.subtract(spr_u2031_);
      int j;
      BigInteger biginteger4 = biginteger2.shiftRight(j = biginteger2.getLowestSetBit());

      int k;
      for (int l = k = 0; l < i; l = ++k) {
         BigInteger biginteger5 = sprhdf.spr_u2109__u201D_/* $VF was: spr℉” */(spr_u2031_, biginteger3, securerandom);
         if (!spr_u252C__u233C_/* $VF was: spr┬⌼ */(biginteger1, biginteger2, biginteger4, j, biginteger5)) {
            return false;
         }
      }

      return true;
   }

   public static com.spire.presentation.packages.sprwuh spr_u257C__u233B_(com.spire.presentation.packages.sprgf arg0, int arg1, byte[] arg2) {
      if (!(arg0 != null)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(("&K`Pi\u0004!@`MoLu\u0003cF!MtOm"))))));
         throw recoveredValue3;
      }
      if (!(arg1 >= 2)) {
         java.lang.IllegalArgumentException recoveredValue7 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxcja.spr_u2156__u201C_((java.lang.String)(("mm/o-u\"&jl?r>!(dj?w!x"))))));
         throw recoveredValue7;
      }
      if (arg2 == null) {
         java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(("&JoStWRFdG&\u0003bBoMnW!Ad\u0003oVmO!Ls\u0003dNqWx"))))));
         throw recoveredValue11;
      } else {
         int recoveredValue12 = arg2.length;
         if (!(recoveredValue12 != 0)) {
            java.lang.IllegalArgumentException recoveredValue16 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(("&JoStWRFdG&\u0003bBoMnW!Ad\u0003oVmO!Ls\u0003dNqWx"))))));
            throw recoveredValue16;
         }
         byte[] recoveredValue17 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg2));
         com.spire.presentation.packages.sprwuh recoveredValue18 = com.spire.presentation.packages.sprwoh.spr_u203C__u233C_((com.spire.presentation.packages.sprgf)(arg0), (int)(arg1), (byte[])(recoveredValue17));
         return (com.spire.presentation.packages.sprwuh)(recoveredValue18);
      }
   }

   public static sprtth spr_u21A1__u233C_/* $VF was: spr↡⌼ */(BigInteger biginteger, SecureRandom securerandom, int i) {
      spr_u215B__u233B_/* $VF was: spr⅛⌻ */(biginteger, sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */(")`$e#e+u/"));
      if (securerandom == null) {
         throw new IllegalArgumentException(sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("&Q`MeLl\u0004!@`MoLu\u0003cF!MtOm"));
      }

      if (i < 1) {
         throw new IllegalArgumentException(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("&#u/s+u#n$rm!'t9ujc/!t!z"));
      }

      if (biginteger.bitLength() == 2) {
         return sprtth.spr_u2584__u2022_/* $VF was: spr▄• */();
      }

      if (!biginteger.testBit(0)) {
         return sprtth.spr_u253F__u233B_/* $VF was: spr┿⌻ */(spr_u2031_);
      }

      BigInteger biginteger1;
      BigInteger biginteger9 = biginteger1 = biginteger;
      BigInteger biginteger2 = biginteger.subtract(spr_u2026_);
      BigInteger biginteger3 = biginteger9.subtract(spr_u2031_);
      int j;
      BigInteger biginteger4 = biginteger2.shiftRight(j = biginteger2.getLowestSetBit());

      int k;
      for (int i1 = k = 0; i1 < i; i1 = ++k) {
         BigInteger biginteger5;
         BigInteger biginteger6;
         if ((biginteger6 = (biginteger5 = sprhdf.spr_u2109__u201D_/* $VF was: spr℉” */(spr_u2031_, biginteger3, securerandom)).gcd(biginteger1)).compareTo(spr_u2026_) > 0) {
            return sprtth.spr_u253F__u233B_/* $VF was: spr┿⌻ */(biginteger6);
         }

         BigInteger biginteger7;
         if (!(biginteger7 = biginteger5.modPow(biginteger4, biginteger1)).equals(spr_u2026_) && !biginteger7.equals(biginteger2)) {
            boolean flag = false;
      boolean flag1;
            BigInteger biginteger8 = biginteger7;
            int l;
            int j1 = l = 1;

            while (true) {
               if (j1 >= j) {
                  flag1 = flag;
                  break;
               }

               if ((biginteger7 = biginteger7.modPow(spr_u2031_, biginteger1)).equals(biginteger2)) {
                  flag1 = flag = true;
                  break;
               }

               if (biginteger7.equals(spr_u2026_)) {
                  flag1 = flag;
                  break;
               }

               l++;
               biginteger8 = biginteger7;
               j1 = l;
            }

            if (!flag1) {
               if (!biginteger7.equals(spr_u2026_)) {
                  biginteger8 = biginteger7;
                  if (!(biginteger7 = biginteger7.modPow(spr_u2031_, biginteger1)).equals(spr_u2026_)) {
                     biginteger8 = biginteger7;
                  }
               }

               if ((biginteger6 = biginteger8.subtract(spr_u2026_).gcd(biginteger1)).compareTo(spr_u2026_) > 0) {
                  return sprtth.spr_u253F__u233B_/* $VF was: spr┿⌻ */(biginteger6);
               }

               return sprtth.spr_u258A__u2031_/* $VF was: spr▊‱ */();
            }
         }
      }

      return sprtth.spr_u2584__u2022_/* $VF was: spr▄• */();
   }

   private static void spr_u215B__u233B_(BigInteger arg0, String arg1) {
      if (arg0 == null || arg0.signum() < 1 || arg0.bitLength() < 2) {
         throw new IllegalArgumentException((new StringBuilder()).insert(0, sprawc.spr_u2156__u201C_("&")).append(arg1).append(sprxcja.spr_u2156__u201C_("m!'t9ujc/!$n$,$t&mj`$ej?w!x")).toString());
      }
   }

   private static /* synthetic */ boolean spr_u252C__u233C_(BigInteger arg0, BigInteger arg1, BigInteger arg2, int arg3, BigInteger arg4) {
        int n;
        BigInteger bigInteger = arg4.modPow(arg2, arg0);
        if (bigInteger.equals(spr_u2026_) || bigInteger.equals(arg1)) {
            return true;
        }
        boolean bl = false;
        int n2 = n = 1;
        while (n2 < arg3) {
            if ((bigInteger = bigInteger.modPow(spr_u2031_, arg0)).equals(arg1)) {
                bl = true;
                return true;
            }
            if (bigInteger.equals(spr_u2026_)) {
                return false;
            }
            n2 = ++n;
        }
        return bl;
    }

   private static com.spire.presentation.packages.sprwuh spr_u203C__u233C_(com.spire.presentation.packages.sprgf arg0, int arg1, byte[] arg2) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprgf)(arg0)).spr_u2522__uFEFF__u2014_();
      int recoveredValue1 = recoveredValue0;
      if (arg1 >= 33) {
         int recoveredValue2 = (arg1 + 3);
         int recoveredValue3 = (recoveredValue2 / 2);
         com.spire.presentation.packages.sprwuh recoveredValue4 = com.spire.presentation.packages.sprwoh.spr_u203C__u233C_((com.spire.presentation.packages.sprgf)(arg0), (int)(recoveredValue3), (byte[])(arg2));
         com.spire.presentation.packages.sprwuh recoveredValue5 = recoveredValue4;
         java.math.BigInteger recoveredValue6 = ((com.spire.presentation.packages.sprwuh)(recoveredValue4)).spr_u203B__u233C_();
         java.math.BigInteger recoveredValue7 = recoveredValue6;
         byte[] recoveredValue8 = ((com.spire.presentation.packages.sprwuh)(recoveredValue4)).spr_u322E__u20DE__u233B_();
         byte[] recoveredValue9 = recoveredValue8;
         int recoveredValue10 = ((com.spire.presentation.packages.sprwuh)(recoveredValue4)).spr_u251C__u233C_();
         int recoveredValue11 = recoveredValue10;
         int recoveredValue12 = (8 * recoveredValue1);
         int recoveredValue13 = recoveredValue12;
         int recoveredValue14 = (arg1 - 1);
         int recoveredValue15 = (recoveredValue14 / recoveredValue13);
         int recoveredValue16 = recoveredValue15;
         int recoveredValue17 = recoveredValue11;
         int recoveredValue18 = (recoveredValue16 + 1);
         java.math.BigInteger recoveredValue19 = com.spire.presentation.packages.sprwoh.spr_u253A__u233B_((com.spire.presentation.packages.sprgf)(arg0), (byte[])(recoveredValue9), (int)(recoveredValue18));
         java.math.BigInteger recoveredValue20 = recoveredValue19;
         java.math.BigInteger recoveredValue21 = com.spire.presentation.packages.sprwoh.spr_u2026_;
         int recoveredValue22 = (arg1 - 1);
         java.math.BigInteger recoveredValue23 = ((java.math.BigInteger)(recoveredValue21)).shiftLeft((int)(recoveredValue22));
         java.math.BigInteger recoveredValue24 = ((java.math.BigInteger)(recoveredValue19)).mod((java.math.BigInteger)(recoveredValue23));
         int recoveredValue25 = (arg1 - 1);
         java.math.BigInteger recoveredValue26 = ((java.math.BigInteger)(recoveredValue24)).setBit((int)(recoveredValue25));
         java.math.BigInteger recoveredValue27 = recoveredValue26;
         java.math.BigInteger recoveredValue28 = ((java.math.BigInteger)(recoveredValue7)).shiftLeft((int)(1));
         java.math.BigInteger recoveredValue29 = recoveredValue28;
         java.math.BigInteger recoveredValue30 = com.spire.presentation.packages.sprwoh.spr_u2026_;
         java.math.BigInteger recoveredValue31 = ((java.math.BigInteger)(recoveredValue27)).subtract((java.math.BigInteger)(recoveredValue30));
         java.math.BigInteger recoveredValue32 = ((java.math.BigInteger)(recoveredValue31)).divide((java.math.BigInteger)(recoveredValue29));
         java.math.BigInteger recoveredValue33 = com.spire.presentation.packages.sprwoh.spr_u2026_;
         java.math.BigInteger recoveredValue34 = ((java.math.BigInteger)(recoveredValue32)).add((java.math.BigInteger)(recoveredValue33));
         java.math.BigInteger recoveredValue35 = ((java.math.BigInteger)(recoveredValue34)).shiftLeft((int)(1));
         java.math.BigInteger recoveredValue36 = recoveredValue35;
         int recoveredValue37 = 0;
         java.math.BigInteger recoveredValue38 = ((java.math.BigInteger)(recoveredValue36)).multiply((java.math.BigInteger)(recoveredValue7));
         java.math.BigInteger recoveredValue39 = com.spire.presentation.packages.sprwoh.spr_u2026_;
         java.math.BigInteger recoveredValue40 = ((java.math.BigInteger)(recoveredValue38)).add((java.math.BigInteger)(recoveredValue39));
         java.math.BigInteger recoveredValue41 = recoveredValue40;
         int recoveredValue42 = (int)(recoveredValue11);
         java.math.BigInteger recoveredValue43 = (java.math.BigInteger)(recoveredValue36);
         int recoveredValue44 = (int)(recoveredValue37);
         java.math.BigInteger recoveredValue45 = (java.math.BigInteger)(recoveredValue41);
         java.math.BigInteger recoveredValue46 = (java.math.BigInteger)(recoveredValue40);
         looprecoveredValue47: while (true) {
            int recoveredValue48 = ((java.math.BigInteger)(recoveredValue46)).bitLength();
            if (recoveredValue48 <= arg1) {
               int recoveredValue49 = recoveredValue42 + (1);
               boolean recoveredValue50 = com.spire.presentation.packages.sprwoh.spr_u2019__u233C_((java.math.BigInteger)(recoveredValue45));
               if ((recoveredValue50 ? 1 : 0) != 0) {
                  int recoveredValue51 = (recoveredValue16 + 1);
                  com.spire.presentation.packages.sprwoh.spr_u251A__u233C_((byte[])(recoveredValue9), (int)(recoveredValue51));
                  int recoveredValue52 = (4 * arg1);
                  int recoveredValue53 = (recoveredValue52 + recoveredValue17);
                  if (!(recoveredValue49 < recoveredValue53)) {
                     java.lang.IllegalStateException recoveredValue57 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprxcja.spr_u2156__u201C_((java.lang.String)(("U%njl+o3!#u/s+u#n$rjh$!\u0019i+v/,\u001e`3m%sjS+o.n'^\u001as#l/!\u0018n?u#o/"))))));
                     throw recoveredValue57;
                  }
                  int recoveredValue58 = recoveredValue44 + (2);
                  java.math.BigInteger recoveredValue59 = ((java.math.BigInteger)(recoveredValue45)).add((java.math.BigInteger)(recoveredValue29));
                  java.math.BigInteger recoveredValue60 = recoveredValue59;
                  int recoveredValue61 = (int)(recoveredValue49);
                  java.math.BigInteger recoveredValue62 = (java.math.BigInteger)(recoveredValue43);
                  int recoveredValue63 = (int)(recoveredValue58);
                  java.math.BigInteger recoveredValue64 = (java.math.BigInteger)(recoveredValue60);
                  java.math.BigInteger recoveredValue65 = (java.math.BigInteger)(recoveredValue59);
                  recoveredValue42 = recoveredValue61;
                  recoveredValue43 = recoveredValue62;
                  recoveredValue44 = recoveredValue63;
                  recoveredValue45 = recoveredValue64;
                  recoveredValue46 = recoveredValue65;
                  continue looprecoveredValue47;
               } else {
                  int recoveredValue66 = (recoveredValue16 + 1);
                  java.math.BigInteger recoveredValue67 = com.spire.presentation.packages.sprwoh.spr_u253A__u233B_((com.spire.presentation.packages.sprgf)(arg0), (byte[])(recoveredValue9), (int)(recoveredValue66));
                  java.math.BigInteger recoveredValue68 = recoveredValue67;
                  java.math.BigInteger recoveredValue69 = com.spire.presentation.packages.sprwoh.spr_u201D_;
                  java.math.BigInteger recoveredValue70 = ((java.math.BigInteger)(recoveredValue45)).subtract((java.math.BigInteger)(recoveredValue69));
                  java.math.BigInteger recoveredValue71 = ((java.math.BigInteger)(recoveredValue67)).mod((java.math.BigInteger)(recoveredValue70));
                  java.math.BigInteger recoveredValue72 = com.spire.presentation.packages.sprwoh.spr_u2031_;
                  java.math.BigInteger recoveredValue73 = ((java.math.BigInteger)(recoveredValue71)).add((java.math.BigInteger)(recoveredValue72));
                  java.math.BigInteger recoveredValue74 = recoveredValue73;
                  long recoveredValue75 = (long)(recoveredValue44);
                  java.math.BigInteger recoveredValue76 = java.math.BigInteger.valueOf((long)(recoveredValue75));
                  java.math.BigInteger recoveredValue77 = ((java.math.BigInteger)(recoveredValue43)).add((java.math.BigInteger)(recoveredValue76));
                  java.math.BigInteger recoveredValue78 = recoveredValue77;
                  int recoveredValue79 = 0;
                  java.math.BigInteger recoveredValue80 = ((java.math.BigInteger)(recoveredValue74)).modPow((java.math.BigInteger)(recoveredValue78), (java.math.BigInteger)(recoveredValue45));
                  java.math.BigInteger recoveredValue81 = recoveredValue80;
                  java.math.BigInteger recoveredValue82 = com.spire.presentation.packages.sprwoh.spr_u2026_;
                  java.math.BigInteger recoveredValue83 = ((java.math.BigInteger)(recoveredValue81)).subtract((java.math.BigInteger)(recoveredValue82));
                  java.math.BigInteger recoveredValue84 = ((java.math.BigInteger)(recoveredValue45)).gcd((java.math.BigInteger)(recoveredValue83));
                  java.math.BigInteger recoveredValue85 = com.spire.presentation.packages.sprwoh.spr_u2026_;
                  boolean recoveredValue86 = ((java.math.BigInteger)(recoveredValue84)).equals((java.lang.Object)(recoveredValue85));
                  if ((recoveredValue86 ? 1 : 0) == 0) {
                     int recoveredValue87 = (4 * arg1);
                     int recoveredValue88 = (recoveredValue87 + recoveredValue17);
                     if (!(recoveredValue49 < recoveredValue88)) {
                        java.lang.IllegalStateException recoveredValue92 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprxcja.spr_u2156__u201C_((java.lang.String)(("U%njl+o3!#u/s+u#n$rjh$!\u0019i+v/,\u001e`3m%sjS+o.n'^\u001as#l/!\u0018n?u#o/"))))));
                        throw recoveredValue92;
                     }
                     int recoveredValue93 = recoveredValue79 + (2);
                     java.math.BigInteger recoveredValue94 = ((java.math.BigInteger)(recoveredValue45)).add((java.math.BigInteger)(recoveredValue29));
                     java.math.BigInteger recoveredValue95 = recoveredValue94;
                     int recoveredValue96 = (int)(recoveredValue49);
                     java.math.BigInteger recoveredValue97 = (java.math.BigInteger)(recoveredValue78);
                     int recoveredValue98 = (int)(recoveredValue93);
                     java.math.BigInteger recoveredValue99 = (java.math.BigInteger)(recoveredValue95);
                     java.math.BigInteger recoveredValue100 = (java.math.BigInteger)(recoveredValue94);
                     recoveredValue42 = recoveredValue96;
                     recoveredValue43 = recoveredValue97;
                     recoveredValue44 = recoveredValue98;
                     recoveredValue45 = recoveredValue99;
                     recoveredValue46 = recoveredValue100;
                     continue looprecoveredValue47;
                  } else {
                     java.math.BigInteger recoveredValue101 = ((java.math.BigInteger)(recoveredValue81)).modPow((java.math.BigInteger)(recoveredValue7), (java.math.BigInteger)(recoveredValue45));
                     java.math.BigInteger recoveredValue102 = com.spire.presentation.packages.sprwoh.spr_u2026_;
                     boolean recoveredValue103 = ((java.math.BigInteger)(recoveredValue101)).equals((java.lang.Object)(recoveredValue102));
                     if (!((recoveredValue103 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprwuh recoveredValue105 = new com.spire.presentation.packages.sprwuh((java.math.BigInteger)(recoveredValue45), (byte[])(recoveredValue9), (int)(recoveredValue49), (com.spire.presentation.packages.sprrnh)(null));
                        return (com.spire.presentation.packages.sprwuh)(recoveredValue105);
                     }
                     int recoveredValue106 = (4 * arg1);
                     int recoveredValue107 = (recoveredValue106 + recoveredValue17);
                     if (!(recoveredValue49 < recoveredValue107)) {
                        java.lang.IllegalStateException recoveredValue111 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprxcja.spr_u2156__u201C_((java.lang.String)(("U%njl+o3!#u/s+u#n$rjh$!\u0019i+v/,\u001e`3m%sjS+o.n'^\u001as#l/!\u0018n?u#o/"))))));
                        throw recoveredValue111;
                     }
                     int recoveredValue112 = recoveredValue79 + (2);
                     java.math.BigInteger recoveredValue113 = ((java.math.BigInteger)(recoveredValue45)).add((java.math.BigInteger)(recoveredValue29));
                     java.math.BigInteger recoveredValue114 = recoveredValue113;
                     int recoveredValue115 = (int)(recoveredValue49);
                     java.math.BigInteger recoveredValue116 = (java.math.BigInteger)(recoveredValue78);
                     int recoveredValue117 = (int)(recoveredValue112);
                     java.math.BigInteger recoveredValue118 = (java.math.BigInteger)(recoveredValue114);
                     java.math.BigInteger recoveredValue119 = (java.math.BigInteger)(recoveredValue113);
                     recoveredValue42 = recoveredValue115;
                     recoveredValue43 = recoveredValue116;
                     recoveredValue44 = recoveredValue117;
                     recoveredValue45 = recoveredValue118;
                     recoveredValue46 = recoveredValue119;
                     continue looprecoveredValue47;
                  }
               }
            } else {
               java.math.BigInteger recoveredValue120 = com.spire.presentation.packages.sprwoh.spr_u2026_;
               int recoveredValue121 = (arg1 - 1);
               java.math.BigInteger recoveredValue122 = ((java.math.BigInteger)(recoveredValue120)).shiftLeft((int)(recoveredValue121));
               java.math.BigInteger recoveredValue123 = com.spire.presentation.packages.sprwoh.spr_u2026_;
               java.math.BigInteger recoveredValue124 = ((java.math.BigInteger)(recoveredValue122)).subtract((java.math.BigInteger)(recoveredValue123));
               java.math.BigInteger recoveredValue125 = ((java.math.BigInteger)(recoveredValue124)).divide((java.math.BigInteger)(recoveredValue29));
               java.math.BigInteger recoveredValue126 = com.spire.presentation.packages.sprwoh.spr_u2026_;
               java.math.BigInteger recoveredValue127 = ((java.math.BigInteger)(recoveredValue125)).add((java.math.BigInteger)(recoveredValue126));
               java.math.BigInteger recoveredValue128 = ((java.math.BigInteger)(recoveredValue127)).shiftLeft((int)(1));
               java.math.BigInteger recoveredValue129 = recoveredValue128;
               java.math.BigInteger recoveredValue130 = ((java.math.BigInteger)(recoveredValue128)).multiply((java.math.BigInteger)(recoveredValue7));
               java.math.BigInteger recoveredValue131 = com.spire.presentation.packages.sprwoh.spr_u2026_;
               java.math.BigInteger recoveredValue132 = ((java.math.BigInteger)(recoveredValue130)).add((java.math.BigInteger)(recoveredValue131));
               java.math.BigInteger recoveredValue133 = recoveredValue132;
               int recoveredValue134 = recoveredValue42 + (1);
               boolean recoveredValue135 = com.spire.presentation.packages.sprwoh.spr_u2019__u233C_((java.math.BigInteger)(recoveredValue133));
               if ((recoveredValue135 ? 1 : 0) != 0) {
                  int recoveredValue136 = (recoveredValue16 + 1);
                  com.spire.presentation.packages.sprwoh.spr_u251A__u233C_((byte[])(recoveredValue9), (int)(recoveredValue136));
                  int recoveredValue137 = (4 * arg1);
                  int recoveredValue138 = (recoveredValue137 + recoveredValue17);
                  if (!(recoveredValue134 < recoveredValue138)) {
                     java.lang.IllegalStateException recoveredValue142 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprxcja.spr_u2156__u201C_((java.lang.String)(("U%njl+o3!#u/s+u#n$rjh$!\u0019i+v/,\u001e`3m%sjS+o.n'^\u001as#l/!\u0018n?u#o/"))))));
                     throw recoveredValue142;
                  }
                  int recoveredValue143 = recoveredValue44 + (2);
                  java.math.BigInteger recoveredValue144 = ((java.math.BigInteger)(recoveredValue133)).add((java.math.BigInteger)(recoveredValue29));
                  java.math.BigInteger recoveredValue145 = recoveredValue144;
                  int recoveredValue146 = (int)(recoveredValue134);
                  java.math.BigInteger recoveredValue147 = (java.math.BigInteger)(recoveredValue129);
                  int recoveredValue148 = (int)(recoveredValue143);
                  java.math.BigInteger recoveredValue149 = (java.math.BigInteger)(recoveredValue145);
                  java.math.BigInteger recoveredValue150 = (java.math.BigInteger)(recoveredValue144);
                  recoveredValue42 = recoveredValue146;
                  recoveredValue43 = recoveredValue147;
                  recoveredValue44 = recoveredValue148;
                  recoveredValue45 = recoveredValue149;
                  recoveredValue46 = recoveredValue150;
                  continue looprecoveredValue47;
               } else {
                  int recoveredValue151 = (recoveredValue16 + 1);
                  java.math.BigInteger recoveredValue152 = com.spire.presentation.packages.sprwoh.spr_u253A__u233B_((com.spire.presentation.packages.sprgf)(arg0), (byte[])(recoveredValue9), (int)(recoveredValue151));
                  java.math.BigInteger recoveredValue153 = recoveredValue152;
                  java.math.BigInteger recoveredValue154 = com.spire.presentation.packages.sprwoh.spr_u201D_;
                  java.math.BigInteger recoveredValue155 = ((java.math.BigInteger)(recoveredValue133)).subtract((java.math.BigInteger)(recoveredValue154));
                  java.math.BigInteger recoveredValue156 = ((java.math.BigInteger)(recoveredValue152)).mod((java.math.BigInteger)(recoveredValue155));
                  java.math.BigInteger recoveredValue157 = com.spire.presentation.packages.sprwoh.spr_u2031_;
                  java.math.BigInteger recoveredValue158 = ((java.math.BigInteger)(recoveredValue156)).add((java.math.BigInteger)(recoveredValue157));
                  java.math.BigInteger recoveredValue159 = recoveredValue158;
                  long recoveredValue160 = (long)(recoveredValue44);
                  java.math.BigInteger recoveredValue161 = java.math.BigInteger.valueOf((long)(recoveredValue160));
                  java.math.BigInteger recoveredValue162 = ((java.math.BigInteger)(recoveredValue129)).add((java.math.BigInteger)(recoveredValue161));
                  java.math.BigInteger recoveredValue163 = recoveredValue162;
                  int recoveredValue164 = 0;
                  java.math.BigInteger recoveredValue165 = ((java.math.BigInteger)(recoveredValue159)).modPow((java.math.BigInteger)(recoveredValue163), (java.math.BigInteger)(recoveredValue133));
                  java.math.BigInteger recoveredValue166 = recoveredValue165;
                  java.math.BigInteger recoveredValue167 = com.spire.presentation.packages.sprwoh.spr_u2026_;
                  java.math.BigInteger recoveredValue168 = ((java.math.BigInteger)(recoveredValue166)).subtract((java.math.BigInteger)(recoveredValue167));
                  java.math.BigInteger recoveredValue169 = ((java.math.BigInteger)(recoveredValue133)).gcd((java.math.BigInteger)(recoveredValue168));
                  java.math.BigInteger recoveredValue170 = com.spire.presentation.packages.sprwoh.spr_u2026_;
                  boolean recoveredValue171 = ((java.math.BigInteger)(recoveredValue169)).equals((java.lang.Object)(recoveredValue170));
                  if ((recoveredValue171 ? 1 : 0) == 0) {
                     int recoveredValue172 = (4 * arg1);
                     int recoveredValue173 = (recoveredValue172 + recoveredValue17);
                     if (!(recoveredValue134 < recoveredValue173)) {
                        java.lang.IllegalStateException recoveredValue177 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprxcja.spr_u2156__u201C_((java.lang.String)(("U%njl+o3!#u/s+u#n$rjh$!\u0019i+v/,\u001e`3m%sjS+o.n'^\u001as#l/!\u0018n?u#o/"))))));
                        throw recoveredValue177;
                     }
                     int recoveredValue178 = recoveredValue164 + (2);
                     java.math.BigInteger recoveredValue179 = ((java.math.BigInteger)(recoveredValue133)).add((java.math.BigInteger)(recoveredValue29));
                     java.math.BigInteger recoveredValue180 = recoveredValue179;
                     int recoveredValue181 = (int)(recoveredValue134);
                     java.math.BigInteger recoveredValue182 = (java.math.BigInteger)(recoveredValue163);
                     int recoveredValue183 = (int)(recoveredValue178);
                     java.math.BigInteger recoveredValue184 = (java.math.BigInteger)(recoveredValue180);
                     java.math.BigInteger recoveredValue185 = (java.math.BigInteger)(recoveredValue179);
                     recoveredValue42 = recoveredValue181;
                     recoveredValue43 = recoveredValue182;
                     recoveredValue44 = recoveredValue183;
                     recoveredValue45 = recoveredValue184;
                     recoveredValue46 = recoveredValue185;
                     continue looprecoveredValue47;
                  } else {
                     java.math.BigInteger recoveredValue186 = ((java.math.BigInteger)(recoveredValue166)).modPow((java.math.BigInteger)(recoveredValue7), (java.math.BigInteger)(recoveredValue133));
                     java.math.BigInteger recoveredValue187 = com.spire.presentation.packages.sprwoh.spr_u2026_;
                     boolean recoveredValue188 = ((java.math.BigInteger)(recoveredValue186)).equals((java.lang.Object)(recoveredValue187));
                     if (!((recoveredValue188 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprwuh recoveredValue190 = new com.spire.presentation.packages.sprwuh((java.math.BigInteger)(recoveredValue133), (byte[])(recoveredValue9), (int)(recoveredValue134), (com.spire.presentation.packages.sprrnh)(null));
                        return (com.spire.presentation.packages.sprwuh)(recoveredValue190);
                     }
                     int recoveredValue191 = (4 * arg1);
                     int recoveredValue192 = (recoveredValue191 + recoveredValue17);
                     if (!(recoveredValue134 < recoveredValue192)) {
                        java.lang.IllegalStateException recoveredValue196 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprxcja.spr_u2156__u201C_((java.lang.String)(("U%njl+o3!#u/s+u#n$rjh$!\u0019i+v/,\u001e`3m%sjS+o.n'^\u001as#l/!\u0018n?u#o/"))))));
                        throw recoveredValue196;
                     }
                     int recoveredValue197 = recoveredValue164 + (2);
                     java.math.BigInteger recoveredValue198 = ((java.math.BigInteger)(recoveredValue133)).add((java.math.BigInteger)(recoveredValue29));
                     java.math.BigInteger recoveredValue199 = recoveredValue198;
                     int recoveredValue200 = (int)(recoveredValue134);
                     java.math.BigInteger recoveredValue201 = (java.math.BigInteger)(recoveredValue163);
                     int recoveredValue202 = (int)(recoveredValue197);
                     java.math.BigInteger recoveredValue203 = (java.math.BigInteger)(recoveredValue199);
                     java.math.BigInteger recoveredValue204 = (java.math.BigInteger)(recoveredValue198);
                     recoveredValue42 = recoveredValue200;
                     recoveredValue43 = recoveredValue201;
                     recoveredValue44 = recoveredValue202;
                     recoveredValue45 = recoveredValue203;
                     recoveredValue46 = recoveredValue204;
                     continue looprecoveredValue47;
                  }
               }
            }
         }
      } else {
         int recoveredValue205 = 0;
         byte[] recoveredValue206 = new byte[recoveredValue1];
         byte[] recoveredValue207 = recoveredValue206;
         byte[] recoveredValue208 = new byte[recoveredValue1];
         byte[] recoveredValue209 = recoveredValue208;
         int recoveredValue210 = (int)(recoveredValue205);
         looprecoveredValue211: while (true) {
            com.spire.presentation.packages.sprwoh.spr_u2517__u233C_((com.spire.presentation.packages.sprgf)(arg0), (byte[])(arg2), (byte[])(recoveredValue207), (int)(0));
            com.spire.presentation.packages.sprwoh.spr_u251A__u233C_((byte[])(arg2), (int)(1));
            com.spire.presentation.packages.sprwoh.spr_u2517__u233C_((com.spire.presentation.packages.sprgf)(arg0), (byte[])(arg2), (byte[])(recoveredValue209), (int)(0));
            com.spire.presentation.packages.sprwoh.spr_u251A__u233C_((byte[])(arg2), (int)(1));
            int recoveredValue212 = com.spire.presentation.packages.sprwoh.spr_u25A6__u233B_((byte[])(recoveredValue207));
            int recoveredValue213 = com.spire.presentation.packages.sprwoh.spr_u25A6__u233B_((byte[])(recoveredValue209));
            int recoveredValue214 = (recoveredValue212 ^ recoveredValue213);
            int recoveredValue215 = recoveredValue214;
            int recoveredValue216 = (32 - arg1);
            int recoveredValue217 = (-1 >>> recoveredValue216);
            int recoveredValue218 = (recoveredValue214 & recoveredValue217);
            int recoveredValue219 = recoveredValue218;
            int recoveredValue220 = (arg1 - 1);
            int recoveredValue221 = (1 << recoveredValue220);
            int recoveredValue222 = recoveredValue210 + (1);
            int recoveredValue223 = (recoveredValue221 | 1);
            int recoveredValue224 = (recoveredValue218 | recoveredValue223);
            int recoveredValue225 = recoveredValue224;
            long recoveredValue226 = (long)(recoveredValue225);
            long recoveredValue227 = (recoveredValue226 & 4294967295L);
            long recoveredValue228 = recoveredValue227;
            boolean recoveredValue229 = com.spire.presentation.packages.sprwoh.spr_u232E__u233B_((long)(recoveredValue227));
            if (!((recoveredValue229 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprwuh recoveredValue232 = new com.spire.presentation.packages.sprwuh((java.math.BigInteger)((java.math.BigInteger.valueOf((long)(recoveredValue228)))), (byte[])(arg2), (int)(recoveredValue222), (com.spire.presentation.packages.sprrnh)(null));
               return (com.spire.presentation.packages.sprwuh)(recoveredValue232);
            }
            int recoveredValue233 = (4 * arg1);
            if (recoveredValue222 <= recoveredValue233) {
               int recoveredValue234 = (int)(recoveredValue222);
               recoveredValue210 = recoveredValue234;
               continue looprecoveredValue211;
            } else {
               java.lang.IllegalStateException recoveredValue238 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(("wnL!N`Mx\u0003hWdQ`WhLoP!Jo\u0003RK`Td\u000eUBxOnQ!q`MeLl|QQhNd\u0003SLtWhMd"))))));
               throw recoveredValue238;
            }
         }
      }
   }

   private static void spr_u2517__u233C_(com.spire.presentation.packages.sprgf arg0, byte[] arg1, byte[] arg2, int arg3) {
      int recoveredValue0 = arg1.length;
      ((com.spire.presentation.packages.sprgf)(arg0)).spr_u2449_((byte[])(arg1), (int)(0), (int)(recoveredValue0));
      int recoveredValue1 = ((com.spire.presentation.packages.sprgf)(arg0)).spr_u257E_((byte[])(arg2), (int)(arg3));
      return;
   }

   private static boolean spr_u232E__u233B_(long arg0) {
      long recoveredValue0 = (arg0 >>> 32);
      int recoveredValue1 = (recoveredValue0 > 0L ? 1 : recoveredValue0 == 0L ? 0 : -1);
      if (!(recoveredValue1 == 0)) {
         java.lang.IllegalArgumentException recoveredValue5 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxcja.spr_u2156__u201C_((java.lang.String)(("\u0019h0djm#l#ujd2b/d.d."))))));
         throw recoveredValue5;
      }
      int recoveredValue6 = (arg0 > 5L ? 1 : arg0 == 5L ? 0 : -1);
      if (!(recoveredValue6 > 0)) {
         int recoveredValue7 = (arg0 > 2L ? 1 : arg0 == 2L ? 0 : -1);
         if (recoveredValue7 == 0) {
            return ((1 & 1) != 0);
         } else {
            int recoveredValue8 = (arg0 > 3L ? 1 : arg0 == 3L ? 0 : -1);
            if (recoveredValue8 == 0) {
               return ((1 & 1) != 0);
            } else {
               int recoveredValue9 = (arg0 > 5L ? 1 : arg0 == 5L ? 0 : -1);
               if (!(recoveredValue9 != 0)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            }
         }
      }
      long recoveredValue10 = (arg0 & 1L);
      int recoveredValue11 = (recoveredValue10 > 0L ? 1 : recoveredValue10 == 0L ? 0 : -1);
      if (recoveredValue11 == 0) {
         return ((0 & 1) != 0);
      } else {
         long recoveredValue12 = (arg0 % 3L);
         int recoveredValue13 = (recoveredValue12 > 0L ? 1 : recoveredValue12 == 0L ? 0 : -1);
         if (recoveredValue13 == 0) {
            return ((0 & 1) != 0);
         } else {
            long recoveredValue14 = (arg0 % 5L);
            int recoveredValue15 = (recoveredValue14 > 0L ? 1 : recoveredValue14 == 0L ? 0 : -1);
            if (!(recoveredValue15 != 0)) {
               return ((0 & 1) != 0);
            }
            long[] recoveredValue16 = new long[8];
            recoveredValue16[0] = 1L;
            recoveredValue16[1] = 7L;
            recoveredValue16[2] = 11L;
            recoveredValue16[3] = 13L;
            recoveredValue16[4] = 17L;
            recoveredValue16[5] = 19L;
            recoveredValue16[6] = 23L;
            recoveredValue16[7] = 29L;
            long[] recoveredValue17 = recoveredValue16;
            long recoveredValue18 = 0L;
            int recoveredValue19 = 1;
            long recoveredValue20 = (long)(recoveredValue18);
            int recoveredValue21 = (int)(recoveredValue19);
            int recoveredValue22 = (int)(1);
            looprecoveredValue23: while (true) {
               int recoveredValue24 = recoveredValue17.length;
               if (recoveredValue22 >= recoveredValue24) {
                  long recoveredValue25 = (recoveredValue20 + 30L);
                  long recoveredValue26 = recoveredValue25;
                  long recoveredValue27 = (recoveredValue25 * recoveredValue25);
                  int recoveredValue28 = (recoveredValue27 > arg0 ? 1 : recoveredValue27 == arg0 ? 0 : -1);
                  if (!(recoveredValue28 < 0)) {
                     return ((1 & 1) != 0);
                  }
                  int recoveredValue29 = 0;
                  long recoveredValue30 = (long)(recoveredValue26);
                  int recoveredValue31 = (int)(recoveredValue29);
                  int recoveredValue32 = (int)(0);
                  recoveredValue20 = recoveredValue30;
                  recoveredValue21 = recoveredValue31;
                  recoveredValue22 = recoveredValue32;
                  continue looprecoveredValue23;
               } else {
                  long recoveredValue33 = recoveredValue17[recoveredValue21];
                  long recoveredValue34 = (recoveredValue20 + recoveredValue33);
                  long recoveredValue35 = recoveredValue34;
                  long recoveredValue36 = (arg0 % recoveredValue35);
                  int recoveredValue37 = (recoveredValue36 > 0L ? 1 : recoveredValue36 == 0L ? 0 : -1);
                  if (!(recoveredValue37 != 0)) {
                     int recoveredValue38 = (arg0 > 30L ? 1 : arg0 == 30L ? 0 : -1);
                     if (!(recoveredValue38 >= 0)) {
                        return ((1 & 1) != 0);
                     }
                     return ((0 & 1) != 0);
                  }
                  int recoveredValue39 = recoveredValue21 + (1);
                  long recoveredValue40 = (long)(recoveredValue20);
                  int recoveredValue41 = (int)(recoveredValue39);
                  int recoveredValue42 = (int)(recoveredValue39);
                  recoveredValue20 = recoveredValue40;
                  recoveredValue21 = recoveredValue41;
                  recoveredValue22 = recoveredValue42;
                  continue looprecoveredValue23;
               }
            }
         }
      }
   }

   private static void spr_u251A__u233C_(byte[] arg0, int arg1) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (int)(arg1);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(arg1);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 <= 0) {
            return;
         } else {
            int recoveredValue6 = recoveredValue3 + (-1);
            if (recoveredValue6 < 0) {
               return;
            } else {
               byte recoveredValue7 = arg0[recoveredValue6];
               int recoveredValue8 = (recoveredValue7 & 255);
               int recoveredValue9 = (recoveredValue2 + recoveredValue8);
               int recoveredValue10 = recoveredValue9;
               byte recoveredValue11 = (byte)(recoveredValue10);
               arg0[recoveredValue6] = recoveredValue11;
               int recoveredValue12 = (recoveredValue10 >>> 8);
               int recoveredValue13 = recoveredValue12;
               int recoveredValue14 = (int)(recoveredValue13);
               int recoveredValue15 = (int)(recoveredValue6);
               int recoveredValue16 = (int)(recoveredValue12);
               recoveredValue2 = recoveredValue14;
               recoveredValue3 = recoveredValue15;
               recoveredValue4 = recoveredValue16;
               continue looprecoveredValue5;
            }
         }
      }
   }

   private static java.math.BigInteger spr_u253A__u233B_(com.spire.presentation.packages.sprgf arg0, byte[] arg1, int arg2) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprgf)(arg0)).spr_u2522__uFEFF__u2014_();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (arg2 * recoveredValue1);
      int recoveredValue3 = recoveredValue2;
      byte[] recoveredValue4 = new byte[recoveredValue2];
      byte[] recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue3);
      int recoveredValue8 = (int)(recoveredValue6);
      int recoveredValue9 = (int)(0);
      looprecoveredValue10: while (true) {
         if (recoveredValue9 >= arg2) {
            java.math.BigInteger recoveredValue12 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue5));
            return (java.math.BigInteger)(recoveredValue12);
         } else {
            int recoveredValue13 = (recoveredValue7 - recoveredValue1);
            int recoveredValue14 = recoveredValue13;
            int recoveredValue15 = recoveredValue8 + (1);
            com.spire.presentation.packages.sprwoh.spr_u2517__u233C_((com.spire.presentation.packages.sprgf)(arg0), (byte[])(arg1), (byte[])(recoveredValue5), (int)(recoveredValue14));
            com.spire.presentation.packages.sprwoh.spr_u251A__u233C_((byte[])(arg1), (int)(1));
            int recoveredValue16 = (int)(recoveredValue14);
            int recoveredValue17 = (int)(recoveredValue15);
            int recoveredValue18 = (int)(recoveredValue15);
            recoveredValue7 = recoveredValue16;
            recoveredValue8 = recoveredValue17;
            recoveredValue9 = recoveredValue18;
            continue looprecoveredValue10;
         }
      }
   }

   private static int spr_u25A6__u233B_(byte[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = arg0.length;
      int recoveredValue2 = java.lang.Math.min((int)(4), (int)(recoveredValue1));
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue0);
      int recoveredValue6 = (int)(recoveredValue4);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 >= recoveredValue3) {
            return (int)(recoveredValue5);
         } else {
            int recoveredValue9 = arg0.length;
            int recoveredValue10 = (recoveredValue6 + 1);
            int recoveredValue11 = (recoveredValue9 - recoveredValue10);
            byte recoveredValue12 = arg0[recoveredValue11];
            int recoveredValue13 = (recoveredValue12 & 255);
            int recoveredValue14 = recoveredValue13;
            int recoveredValue15 = (8 * recoveredValue6);
            int recoveredValue16 = recoveredValue6 + (1);
            int recoveredValue17 = (recoveredValue14 << recoveredValue15);
            int recoveredValue18 = (recoveredValue5 | recoveredValue17);
            int recoveredValue19 = recoveredValue18;
            int recoveredValue20 = (int)(recoveredValue19);
            int recoveredValue21 = (int)(recoveredValue16);
            int recoveredValue22 = (int)(recoveredValue16);
            recoveredValue5 = recoveredValue20;
            recoveredValue6 = recoveredValue21;
            recoveredValue7 = recoveredValue22;
            continue looprecoveredValue8;
         }
      }
   }

   private static boolean spr_u2019__u233C_(java.math.BigInteger arg0) {
      int recoveredValue0 = 223092870;
      long recoveredValue1 = (long)(recoveredValue0);
      java.math.BigInteger recoveredValue2 = java.math.BigInteger.valueOf((long)(recoveredValue1));
      java.math.BigInteger recoveredValue3 = ((java.math.BigInteger)(arg0)).mod((java.math.BigInteger)(recoveredValue2));
      int recoveredValue4 = ((java.math.BigInteger)(recoveredValue3)).intValue();
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (recoveredValue4 % 2);
      if (recoveredValue6 == 0) {
         return ((1 & 1) != 0);
      } else {
         int recoveredValue7 = (recoveredValue5 % 3);
         if (recoveredValue7 == 0) {
            return ((1 & 1) != 0);
         } else {
            int recoveredValue8 = (recoveredValue5 % 5);
            if (recoveredValue8 == 0) {
               return ((1 & 1) != 0);
            } else {
               int recoveredValue9 = (recoveredValue5 % 7);
               if (recoveredValue9 == 0) {
                  return ((1 & 1) != 0);
               } else {
                  int recoveredValue10 = (recoveredValue5 % 11);
                  if (recoveredValue10 == 0) {
                     return ((1 & 1) != 0);
                  } else {
                     int recoveredValue11 = (recoveredValue5 % 13);
                     if (recoveredValue11 == 0) {
                        return ((1 & 1) != 0);
                     } else {
                        int recoveredValue12 = (recoveredValue5 % 17);
                        if (recoveredValue12 == 0) {
                           return ((1 & 1) != 0);
                        } else {
                           int recoveredValue13 = (recoveredValue5 % 19);
                           if (recoveredValue13 == 0) {
                              return ((1 & 1) != 0);
                           } else {
                              int recoveredValue14 = (recoveredValue5 % 23);
                              if (!(recoveredValue14 != 0)) {
                                 return ((1 & 1) != 0);
                              }
                              int recoveredValue15 = 58642669;
                              long recoveredValue16 = (long)(recoveredValue15);
                              java.math.BigInteger recoveredValue17 = java.math.BigInteger.valueOf((long)(recoveredValue16));
                              java.math.BigInteger recoveredValue18 = ((java.math.BigInteger)(arg0)).mod((java.math.BigInteger)(recoveredValue17));
                              int recoveredValue19 = ((java.math.BigInteger)(recoveredValue18)).intValue();
                              int recoveredValue20 = recoveredValue19;
                              int recoveredValue21 = (recoveredValue19 % 29);
                              if (recoveredValue21 == 0) {
                                 return ((1 & 1) != 0);
                              } else {
                                 int recoveredValue22 = (recoveredValue20 % 31);
                                 if (recoveredValue22 == 0) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    int recoveredValue23 = (recoveredValue20 % 37);
                                    if (recoveredValue23 == 0) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       int recoveredValue24 = (recoveredValue20 % 41);
                                       if (recoveredValue24 == 0) {
                                          return ((1 & 1) != 0);
                                       } else {
                                          int recoveredValue25 = (recoveredValue20 % 43);
                                          if (!(recoveredValue25 != 0)) {
                                             return ((1 & 1) != 0);
                                          }
                                          int recoveredValue26 = 600662303;
                                          long recoveredValue27 = (long)(recoveredValue26);
                                          java.math.BigInteger recoveredValue28 = java.math.BigInteger.valueOf((long)(recoveredValue27));
                                          java.math.BigInteger recoveredValue29 = ((java.math.BigInteger)(arg0)).mod((java.math.BigInteger)(recoveredValue28));
                                          int recoveredValue30 = ((java.math.BigInteger)(recoveredValue29)).intValue();
                                          int recoveredValue31 = recoveredValue30;
                                          int recoveredValue32 = (recoveredValue30 % 47);
                                          if (recoveredValue32 == 0) {
                                             return ((1 & 1) != 0);
                                          } else {
                                             int recoveredValue33 = (recoveredValue31 % 53);
                                             if (recoveredValue33 == 0) {
                                                return ((1 & 1) != 0);
                                             } else {
                                                int recoveredValue34 = (recoveredValue31 % 59);
                                                if (recoveredValue34 == 0) {
                                                   return ((1 & 1) != 0);
                                                } else {
                                                   int recoveredValue35 = (recoveredValue31 % 61);
                                                   if (recoveredValue35 == 0) {
                                                      return ((1 & 1) != 0);
                                                   } else {
                                                      int recoveredValue36 = (recoveredValue31 % 67);
                                                      if (!(recoveredValue36 != 0)) {
                                                         return ((1 & 1) != 0);
                                                      }
                                                      int recoveredValue37 = 33984931;
                                                      long recoveredValue38 = (long)(recoveredValue37);
                                                      java.math.BigInteger recoveredValue39 = java.math.BigInteger.valueOf((long)(recoveredValue38));
                                                      java.math.BigInteger recoveredValue40 = ((java.math.BigInteger)(arg0)).mod((java.math.BigInteger)(recoveredValue39));
                                                      int recoveredValue41 = ((java.math.BigInteger)(recoveredValue40)).intValue();
                                                      int recoveredValue42 = recoveredValue41;
                                                      int recoveredValue43 = (recoveredValue41 % 71);
                                                      if (recoveredValue43 == 0) {
                                                         return ((1 & 1) != 0);
                                                      } else {
                                                         int recoveredValue44 = (recoveredValue42 % 73);
                                                         if (recoveredValue44 == 0) {
                                                            return ((1 & 1) != 0);
                                                         } else {
                                                            int recoveredValue45 = (recoveredValue42 % 79);
                                                            if (recoveredValue45 == 0) {
                                                               return ((1 & 1) != 0);
                                                            } else {
                                                               int recoveredValue46 = (recoveredValue42 % 83);
                                                               if (!(recoveredValue46 != 0)) {
                                                                  return ((1 & 1) != 0);
                                                               }
                                                               int recoveredValue47 = 89809099;
                                                               long recoveredValue48 = (long)(recoveredValue47);
                                                               java.math.BigInteger recoveredValue49 = java.math.BigInteger.valueOf((long)(recoveredValue48));
                                                               java.math.BigInteger recoveredValue50 = ((java.math.BigInteger)(arg0)).mod((java.math.BigInteger)(recoveredValue49));
                                                               int recoveredValue51 = ((java.math.BigInteger)(recoveredValue50)).intValue();
                                                               int recoveredValue52 = recoveredValue51;
                                                               int recoveredValue53 = (recoveredValue51 % 89);
                                                               if (recoveredValue53 == 0) {
                                                                  return ((1 & 1) != 0);
                                                               } else {
                                                                  int recoveredValue54 = (recoveredValue52 % 97);
                                                                  if (recoveredValue54 == 0) {
                                                                     return ((1 & 1) != 0);
                                                                  } else {
                                                                     int recoveredValue55 = (recoveredValue52 % 101);
                                                                     if (recoveredValue55 == 0) {
                                                                        return ((1 & 1) != 0);
                                                                     } else {
                                                                        int recoveredValue56 = (recoveredValue52 % 103);
                                                                        if (!(recoveredValue56 != 0)) {
                                                                           return ((1 & 1) != 0);
                                                                        }
                                                                        int recoveredValue57 = 167375713;
                                                                        long recoveredValue58 = (long)(recoveredValue57);
                                                                        java.math.BigInteger recoveredValue59 = java.math.BigInteger.valueOf((long)(recoveredValue58));
                                                                        java.math.BigInteger recoveredValue60 = ((java.math.BigInteger)(arg0)).mod((java.math.BigInteger)(recoveredValue59));
                                                                        int recoveredValue61 = ((java.math.BigInteger)(recoveredValue60)).intValue();
                                                                        int recoveredValue62 = recoveredValue61;
                                                                        int recoveredValue63 = (recoveredValue61 % 107);
                                                                        if (recoveredValue63 == 0) {
                                                                           return ((1 & 1) != 0);
                                                                        } else {
                                                                           int recoveredValue64 = (recoveredValue62 % 109);
                                                                           if (recoveredValue64 == 0) {
                                                                              return ((1 & 1) != 0);
                                                                           } else {
                                                                              int recoveredValue65 = (recoveredValue62 % 113);
                                                                              if (recoveredValue65 == 0) {
                                                                                 return ((1 & 1) != 0);
                                                                              } else {
                                                                                 int recoveredValue66 = (recoveredValue62 % 127);
                                                                                 if (!(recoveredValue66 != 0)) {
                                                                                    return ((1 & 1) != 0);
                                                                                 }
                                                                                 int recoveredValue67 = 371700317;
                                                                                 long recoveredValue68 = (long)(recoveredValue67);
                                                                                 java.math.BigInteger recoveredValue69 = java.math.BigInteger.valueOf((long)(recoveredValue68));
                                                                                 java.math.BigInteger recoveredValue70 = ((java.math.BigInteger)(arg0)).mod((java.math.BigInteger)(recoveredValue69));
                                                                                 int recoveredValue71 = ((java.math.BigInteger)(recoveredValue70)).intValue();
                                                                                 int recoveredValue72 = recoveredValue71;
                                                                                 int recoveredValue73 = (recoveredValue71 % 131);
                                                                                 if (recoveredValue73 == 0) {
                                                                                    return ((1 & 1) != 0);
                                                                                 } else {
                                                                                    int recoveredValue74 = (recoveredValue72 % 137);
                                                                                    if (recoveredValue74 == 0) {
                                                                                       return ((1 & 1) != 0);
                                                                                    } else {
                                                                                       int recoveredValue75 = (recoveredValue72 % 139);
                                                                                       if (recoveredValue75 == 0) {
                                                                                          return ((1 & 1) != 0);
                                                                                       } else {
                                                                                          int recoveredValue76 = (recoveredValue72 % 149);
                                                                                          if (!(recoveredValue76 != 0)) {
                                                                                             return ((1 & 1) != 0);
                                                                                          }
                                                                                          int recoveredValue77 = 645328247;
                                                                                          long recoveredValue78 = (long)(recoveredValue77);
                                                                                          java.math.BigInteger recoveredValue79 = java.math.BigInteger.valueOf((long)(recoveredValue78));
                                                                                          java.math.BigInteger recoveredValue80 = ((java.math.BigInteger)(arg0)).mod((java.math.BigInteger)(recoveredValue79));
                                                                                          int recoveredValue81 = ((java.math.BigInteger)(recoveredValue80)).intValue();
                                                                                          int recoveredValue82 = recoveredValue81;
                                                                                          int recoveredValue83 = (recoveredValue81 % 151);
                                                                                          if (recoveredValue83 == 0) {
                                                                                             return ((1 & 1) != 0);
                                                                                          } else {
                                                                                             int recoveredValue84 = (recoveredValue82 % 157);
                                                                                             if (recoveredValue84 == 0) {
                                                                                                return ((1 & 1) != 0);
                                                                                             } else {
                                                                                                int recoveredValue85 = (recoveredValue82 % 163);
                                                                                                if (recoveredValue85 == 0) {
                                                                                                   return ((1 & 1) != 0);
                                                                                                } else {
                                                                                                   int recoveredValue86 = (recoveredValue82 % 167);
                                                                                                   if (!(recoveredValue86 != 0)) {
                                                                                                      return ((1 & 1) != 0);
                                                                                                   }
                                                                                                   int recoveredValue87 = 1070560157;
                                                                                                   long recoveredValue88 = (long)(recoveredValue87);
                                                                                                   java.math.BigInteger recoveredValue89 = java.math.BigInteger.valueOf((long)(recoveredValue88));
                                                                                                   java.math.BigInteger recoveredValue90 = ((java.math.BigInteger)(arg0)).mod((java.math.BigInteger)(recoveredValue89));
                                                                                                   int recoveredValue91 = ((java.math.BigInteger)(recoveredValue90)).intValue();
                                                                                                   int recoveredValue92 = recoveredValue91;
                                                                                                   int recoveredValue93 = (recoveredValue91 % 173);
                                                                                                   if (recoveredValue93 == 0) {
                                                                                                      return ((1 & 1) != 0);
                                                                                                   } else {
                                                                                                      int recoveredValue94 = (recoveredValue92 % 179);
                                                                                                      if (recoveredValue94 == 0) {
                                                                                                         return ((1 & 1) != 0);
                                                                                                      } else {
                                                                                                         int recoveredValue95 = (recoveredValue92 % 181);
                                                                                                         if (recoveredValue95 == 0) {
                                                                                                            return ((1 & 1) != 0);
                                                                                                         } else {
                                                                                                            int recoveredValue96 = (recoveredValue92 % 191);
                                                                                                            if (!(recoveredValue96 != 0)) {
                                                                                                               return ((1 & 1) != 0);
                                                                                                            }
                                                                                                            int recoveredValue97 = 1596463769;
                                                                                                            long recoveredValue98 = (long)(recoveredValue97);
                                                                                                            java.math.BigInteger recoveredValue99 = java.math.BigInteger.valueOf((long)(recoveredValue98));
                                                                                                            java.math.BigInteger recoveredValue100 = ((java.math.BigInteger)(arg0)).mod((java.math.BigInteger)(recoveredValue99));
                                                                                                            int recoveredValue101 = ((java.math.BigInteger)(recoveredValue100)).intValue();
                                                                                                            int recoveredValue102 = recoveredValue101;
                                                                                                            int recoveredValue103 = (recoveredValue101 % 193);
                                                                                                            if (recoveredValue103 == 0) {
                                                                                                               return ((1 & 1) != 0);
                                                                                                            } else {
                                                                                                               int recoveredValue104 = (recoveredValue102 % 197);
                                                                                                               if (recoveredValue104 == 0) {
                                                                                                                  return ((1 & 1) != 0);
                                                                                                               } else {
                                                                                                                  int recoveredValue105 = (recoveredValue102 % 199);
                                                                                                                  if (recoveredValue105 == 0) {
                                                                                                                     return ((1 & 1) != 0);
                                                                                                                  } else {
                                                                                                                     int recoveredValue106 = (recoveredValue102 % 211);
                                                                                                                     if (!(recoveredValue106 != 0)) {
                                                                                                                        return ((1 & 1) != 0);
                                                                                                                     }
                                                                                                                     return ((0 & 1) != 0);
                                                                                                                  }
                                                                                                               }
                                                                                                            }
                                                                                                         }
                                                                                                      }
                                                                                                   }
                                                                                                }
                                                                                             }
                                                                                          }
                                                                                       }
                                                                                    }
                                                                                 }
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
