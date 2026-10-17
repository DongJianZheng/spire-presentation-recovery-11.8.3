package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprqtb {
   public static final byte[][] spr_u2019_;
   private static final BigInteger spr_u00B6_ = sprpb.spr_u2020_.negate();
   private static final BigInteger spr_u201C_ = sprpb.spr_u201D_.negate();
   public static final byte[][] spr_u2018_;
   public static final sprfpb[] spr_u2020_;
   private static final BigInteger spr_u2026_ = sprpb.spr_u2031_.negate();
   public static final byte spr_u203C_ = 16;
   public static final byte spr_u201D_ = 4;
   public static final sprfpb[] spr_u2031_;

   public static int spr_u00B6__u2030_/* $VF was: spr¶‰ */(BigInteger biginteger) {
      if (biginteger != null) {
         if (biginteger.equals(sprpb.spr_u2031_)) {
            return 1;
         }

         if (biginteger.equals(sprpb.spr_u203C_)) {
            return 2;
         }
      }

      throw new IllegalArgumentException(sprlxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u001ahy/\\!Y4U2\u0013`W5I4\u001a\"_`\b`U2\u001at"));
   }

   public static byte spr_u222C__u203C_/* $VF was: spr∬‼ */(sprktb sprktb) {
      if (!sprktb.spr_u2440__u2030_/* $VF was: spr⑀‰ */()) {
         throw new IllegalArgumentException(
            spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015%{\u00014(7#/0{).8-/{b\u001a\b\u0018cwj\u000f\u0004\u001a\f{'.&/#+&2):>2%5j5%/j+%(92(7/")
         );
      } else {
         return (byte)(sprktb.spr_u2026__u00A9_/* $VF was: spr…© */().spr_u21AE_/* $VF was: spr↮ */() ? -1 : 1);
      }
   }

   public static BigInteger[] spr_u2544__u203C_/* $VF was: spr╄‼ */(sprktb sprktb) {
      if (!sprktb.spr_u2440__u2030_/* $VF was: spr⑀‰ */()) {
         throw new IllegalArgumentException(sprlxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("3S`S3\u001a$_&S._$\u001a&U2\u001a\u000bU\"V)N:\u001a#O2L%I`U.V9"));
      }

      int i = sprktb.spr_u21AE__u2042_/* $VF was: spr↮⁂ */();
      int j = sprktb.spr_u2026__u00A9_/* $VF was: spr…© */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().intValue();
      byte b0 = sprktb.spr_u2516__u2031_/* $VF was: spr┖‱ */();
      int k = spr_u00B6__u2030_/* $VF was: spr¶‰ */(sprktb.spr_u322D__u20DF__u203C_/* $VF was: spr㈭⃟‼ */());
      int l = i + 3 - j;
      BigInteger[] abiginteger = spr_u2156__u203C_/* $VF was: spr⅖‼ */(b0, l, false);
      if (b0 == 1) {
         abiginteger[0] = abiginteger[0].negate();
         abiginteger[1] = abiginteger[1].negate();
      }

      BigInteger biginteger = sprpb.spr_u2020_.add(abiginteger[1]).shiftRight(k);
      BigInteger biginteger1 = sprpb.spr_u2020_.add(abiginteger[0]).shiftRight(k).negate();
      BigInteger[] abiginteger1 = new BigInteger[2];
      boolean flag = true;
      abiginteger1[0] = biginteger;
      abiginteger1[1] = biginteger1;
      return abiginteger1;
   }

   public static sprdkb spr_u2157__u203B_/* $VF was: spr⅗※ */(sprdkb sprdkb, BigInteger biginteger) {
      sprktb sprktb = (sprktb)sprdkb.spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      int i = sprktb.spr_u21AE__u2042_/* $VF was: spr↮⁂ */();
      byte b0 = (byte)sprktb.spr_u2026__u00A9_/* $VF was: spr…© */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().intValue();
      byte b1 = sprktb.spr_u2516__u2031_/* $VF was: spr┖‱ */();
      BigInteger[] abiginteger = sprktb.spr_u251B__u2031_/* $VF was: spr┛‱ */();
      sprfpb sprfpb = spr_u25A5__u203B_/* $VF was: spr▥※ */(biginteger, i, b0, abiginteger, b1, (byte)10);
      return spr_u2532__u203C_/* $VF was: spr┲‼ */(sprdkb, sprfpb);
   }

      public static com.spire.presentation.packages.sprekb spr_u2122__u203B_(byte arg0, com.spire.presentation.packages.sprekb arg1, com.spire.presentation.packages.sprekb arg2) {
      com.spire.presentation.packages.sprekb recoveredValue0 = ((com.spire.presentation.packages.sprekb)(arg1)).spr_u2582__u203C_((com.spire.presentation.packages.sprekb)(arg1));
      com.spire.presentation.packages.sprekb recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprekb recoveredValue2 = ((com.spire.presentation.packages.sprekb)(arg1)).spr_u2582__u203C_((com.spire.presentation.packages.sprekb)(arg2));
      com.spire.presentation.packages.sprekb recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprekb recoveredValue4 = ((com.spire.presentation.packages.sprekb)(arg2)).spr_u2582__u203C_((com.spire.presentation.packages.sprekb)(arg2));
      com.spire.presentation.packages.sprekb recoveredValue5 = ((com.spire.presentation.packages.sprekb)(recoveredValue4)).spr_u252A__u2021_((int)(1));
      com.spire.presentation.packages.sprekb recoveredValue6 = recoveredValue5;
      if (!(arg0 != 1)) {
         com.spire.presentation.packages.sprekb recoveredValue7 = ((com.spire.presentation.packages.sprekb)(recoveredValue1)).spr_u233C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue3));
         com.spire.presentation.packages.sprekb recoveredValue8 = ((com.spire.presentation.packages.sprekb)(recoveredValue7)).spr_u233C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue6));
         com.spire.presentation.packages.sprekb recoveredValue9 = recoveredValue8;
         return (com.spire.presentation.packages.sprekb)(recoveredValue8);
      }
      if (!(arg0 != -1)) {
         com.spire.presentation.packages.sprekb recoveredValue10 = ((com.spire.presentation.packages.sprekb)(recoveredValue1)).spr_u224C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue3));
         com.spire.presentation.packages.sprekb recoveredValue11 = ((com.spire.presentation.packages.sprekb)(recoveredValue10)).spr_u233C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue6));
         com.spire.presentation.packages.sprekb recoveredValue12 = recoveredValue11;
         return (com.spire.presentation.packages.sprekb)(recoveredValue11);
      }
      java.lang.IllegalArgumentException recoveredValue16 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spraie.spr_u2156__u201C_((java.lang.String)(("6?{'.9/j9/{{{%)jv{"))))));
      throw recoveredValue16;
   }


      public static com.spire.presentation.packages.sprfpb spr_u215C__u203C_(com.spire.presentation.packages.sprekb arg0, com.spire.presentation.packages.sprekb arg1, byte arg2) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprekb)(arg0)).spr_u25A8__u203C_();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprekb)(arg1)).spr_u25A8__u203C_();
      if (!(recoveredValue2 == recoveredValue1)) {
         java.lang.IllegalArgumentException recoveredValue6 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprlxg.spr_u2156__u201C_((java.lang.String)(("V!W\"^!\n`[.^`V!W\"^!\u000b`^/\u001a.U4\u001a([6_`I!W%\u001a3Y!V%"))))));
         throw recoveredValue6;
      }
      if (arg2 == 1) {
         java.math.BigInteger recoveredValue7 = ((com.spire.presentation.packages.sprekb)(arg0)).spr_u2153__u2021_();
         java.math.BigInteger recoveredValue8 = recoveredValue7;
         java.math.BigInteger recoveredValue9 = ((com.spire.presentation.packages.sprekb)(arg1)).spr_u2153__u2021_();
         java.math.BigInteger recoveredValue10 = recoveredValue9;
         com.spire.presentation.packages.sprekb recoveredValue11 = ((com.spire.presentation.packages.sprekb)(arg0)).spr_u2539__u203C_((java.math.BigInteger)(recoveredValue8));
         com.spire.presentation.packages.sprekb recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.sprekb recoveredValue13 = ((com.spire.presentation.packages.sprekb)(arg1)).spr_u2539__u203C_((java.math.BigInteger)(recoveredValue10));
         com.spire.presentation.packages.sprekb recoveredValue14 = recoveredValue13;
         com.spire.presentation.packages.sprekb recoveredValue15 = ((com.spire.presentation.packages.sprekb)(recoveredValue12)).spr_u233C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue12));
         com.spire.presentation.packages.sprekb recoveredValue16 = recoveredValue15;
         com.spire.presentation.packages.sprekb recoveredValue24;
         joinrecoveredValue17: {
   if (arg2 != 1) {
            com.spire.presentation.packages.sprekb recoveredValue18 = ((com.spire.presentation.packages.sprekb)(recoveredValue16)).spr_u224C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue14));
            com.spire.presentation.packages.sprekb recoveredValue19 = recoveredValue18;
            recoveredValue24 = (com.spire.presentation.packages.sprekb)(recoveredValue19);
            break joinrecoveredValue17;
         } else {
            com.spire.presentation.packages.sprekb recoveredValue21 = ((com.spire.presentation.packages.sprekb)(recoveredValue16)).spr_u233C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue14));
            com.spire.presentation.packages.sprekb recoveredValue22 = recoveredValue21;
            recoveredValue24 = (com.spire.presentation.packages.sprekb)(recoveredValue22);
            break joinrecoveredValue17;
         }
         }
         com.spire.presentation.packages.sprekb recoveredValue25 = ((com.spire.presentation.packages.sprekb)(recoveredValue14)).spr_u233C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue14));
         com.spire.presentation.packages.sprekb recoveredValue26 = ((com.spire.presentation.packages.sprekb)(recoveredValue25)).spr_u233C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue14));
         com.spire.presentation.packages.sprekb recoveredValue27 = recoveredValue26;
         com.spire.presentation.packages.sprekb recoveredValue28 = ((com.spire.presentation.packages.sprekb)(recoveredValue26)).spr_u233C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue14));
         com.spire.presentation.packages.sprekb recoveredValue29 = recoveredValue28;
         com.spire.presentation.packages.sprekb recoveredValue41;
         com.spire.presentation.packages.sprekb recoveredValue42;
         joinrecoveredValue30: {
   if (arg2 != 1) {
            com.spire.presentation.packages.sprekb recoveredValue31 = ((com.spire.presentation.packages.sprekb)(recoveredValue12)).spr_u233C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue27));
            com.spire.presentation.packages.sprekb recoveredValue32 = recoveredValue31;
            com.spire.presentation.packages.sprekb recoveredValue33 = ((com.spire.presentation.packages.sprekb)(recoveredValue12)).spr_u224C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue29));
            com.spire.presentation.packages.sprekb recoveredValue34 = recoveredValue33;
            recoveredValue41 = (com.spire.presentation.packages.sprekb)(recoveredValue32);
   recoveredValue42 = (com.spire.presentation.packages.sprekb)(recoveredValue34);
            break joinrecoveredValue30;
         } else {
            com.spire.presentation.packages.sprekb recoveredValue36 = ((com.spire.presentation.packages.sprekb)(recoveredValue12)).spr_u224C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue27));
            com.spire.presentation.packages.sprekb recoveredValue37 = recoveredValue36;
            com.spire.presentation.packages.sprekb recoveredValue38 = ((com.spire.presentation.packages.sprekb)(recoveredValue12)).spr_u233C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue29));
            com.spire.presentation.packages.sprekb recoveredValue39 = recoveredValue38;
            recoveredValue41 = (com.spire.presentation.packages.sprekb)(recoveredValue37);
   recoveredValue42 = (com.spire.presentation.packages.sprekb)(recoveredValue39);
            break joinrecoveredValue30;
         }
         }
         int recoveredValue43 = 0;
         int recoveredValue44 = 0;
         java.math.BigInteger recoveredValue45 = com.spire.presentation.packages.sprpb.spr_u2020_;
         int recoveredValue46 = ((com.spire.presentation.packages.sprekb)(recoveredValue24)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue45));
         int recoveredValue62;
         int recoveredValue63;
         joinrecoveredValue47: {
   if (recoveredValue46 < 0) {
            java.math.BigInteger recoveredValue48 = com.spire.presentation.packages.sprpb.spr_u2031_;
            int recoveredValue49 = ((com.spire.presentation.packages.sprekb)(recoveredValue42)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue48));
            int recoveredValue54;
            joinrecoveredValue50: {
      if (recoveredValue49 < 0) {
               recoveredValue54 = (int)(recoveredValue44);
               break joinrecoveredValue50;
            } else {
               byte recoveredValue52 = arg2;
               recoveredValue54 = (int)(recoveredValue52);
               break joinrecoveredValue50;
            }
            }
            recoveredValue62 = (int)(recoveredValue43);
   recoveredValue63 = (int)(recoveredValue54);
            break joinrecoveredValue47;
         } else {
            java.math.BigInteger recoveredValue56 = com.spire.presentation.packages.sprqtb.spr_u00B6_;
            int recoveredValue57 = ((com.spire.presentation.packages.sprekb)(recoveredValue41)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue56));
            if (recoveredValue57 >= 0) {
               int recoveredValue58 = 1;
               recoveredValue62 = (int)(recoveredValue58);
   recoveredValue63 = (int)(recoveredValue44);
               break joinrecoveredValue47;
            } else {
               byte recoveredValue60 = arg2;
               recoveredValue62 = (int)(recoveredValue43);
   recoveredValue63 = (int)(recoveredValue60);
               break joinrecoveredValue47;
            }
         }
         }
         java.math.BigInteger recoveredValue64 = com.spire.presentation.packages.sprqtb.spr_u00B6_;
         int recoveredValue65 = ((com.spire.presentation.packages.sprekb)(recoveredValue24)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue64));
         int recoveredValue85;
         int recoveredValue86;
         joinrecoveredValue66: {
   if (recoveredValue65 >= 0) {
            java.math.BigInteger recoveredValue67 = com.spire.presentation.packages.sprqtb.spr_u2026_;
            int recoveredValue68 = ((com.spire.presentation.packages.sprekb)(recoveredValue42)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue67));
            int recoveredValue75;
            joinrecoveredValue69: {
      if (recoveredValue68 >= 0) {
               recoveredValue75 = (int)(recoveredValue63);
               break joinrecoveredValue69;
            } else {
               int recoveredValue71 = -(arg2);
               byte recoveredValue72 = (byte)(recoveredValue71);
               byte recoveredValue73 = recoveredValue72;
               recoveredValue75 = (int)(recoveredValue73);
               break joinrecoveredValue69;
            }
            }
            recoveredValue85 = (int)(recoveredValue62);
   recoveredValue86 = (int)(recoveredValue75);
            break joinrecoveredValue66;
         } else {
            java.math.BigInteger recoveredValue77 = com.spire.presentation.packages.sprpb.spr_u2020_;
            int recoveredValue78 = ((com.spire.presentation.packages.sprekb)(recoveredValue41)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue77));
            if (recoveredValue78 < 0) {
               int recoveredValue79 = -1;
               recoveredValue85 = (int)(recoveredValue79);
   recoveredValue86 = (int)(recoveredValue63);
               break joinrecoveredValue66;
            } else {
               int recoveredValue81 = -(arg2);
               byte recoveredValue82 = (byte)(recoveredValue81);
               byte recoveredValue83 = recoveredValue82;
               recoveredValue85 = (int)(recoveredValue62);
   recoveredValue86 = (int)(recoveredValue83);
               break joinrecoveredValue66;
            }
         }
         }
         long recoveredValue87 = (long)(recoveredValue85);
         java.math.BigInteger recoveredValue88 = java.math.BigInteger.valueOf((long)(recoveredValue87));
         java.math.BigInteger recoveredValue89 = ((java.math.BigInteger)(recoveredValue8)).add((java.math.BigInteger)(recoveredValue88));
         java.math.BigInteger recoveredValue90 = recoveredValue89;
         long recoveredValue91 = (long)(recoveredValue86);
         java.math.BigInteger recoveredValue92 = java.math.BigInteger.valueOf((long)(recoveredValue91));
         java.math.BigInteger recoveredValue93 = ((java.math.BigInteger)(recoveredValue10)).add((java.math.BigInteger)(recoveredValue92));
         java.math.BigInteger recoveredValue94 = recoveredValue93;
         com.spire.presentation.packages.sprfpb recoveredValue96 = new com.spire.presentation.packages.sprfpb((java.math.BigInteger)(recoveredValue90), (java.math.BigInteger)(recoveredValue94));
         return (com.spire.presentation.packages.sprfpb)(recoveredValue96);
      } else {
         if (!(arg2 == -1)) {
            java.lang.IllegalArgumentException recoveredValue100 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spraie.spr_u2156__u201C_((java.lang.String)(("6?{'.9/j9/{{{%)jv{"))))));
            throw recoveredValue100;
         }
         java.math.BigInteger recoveredValue101 = ((com.spire.presentation.packages.sprekb)(arg0)).spr_u2153__u2021_();
         java.math.BigInteger recoveredValue102 = recoveredValue101;
         java.math.BigInteger recoveredValue103 = ((com.spire.presentation.packages.sprekb)(arg1)).spr_u2153__u2021_();
         java.math.BigInteger recoveredValue104 = recoveredValue103;
         com.spire.presentation.packages.sprekb recoveredValue105 = ((com.spire.presentation.packages.sprekb)(arg0)).spr_u2539__u203C_((java.math.BigInteger)(recoveredValue102));
         com.spire.presentation.packages.sprekb recoveredValue106 = recoveredValue105;
         com.spire.presentation.packages.sprekb recoveredValue107 = ((com.spire.presentation.packages.sprekb)(arg1)).spr_u2539__u203C_((java.math.BigInteger)(recoveredValue104));
         com.spire.presentation.packages.sprekb recoveredValue108 = recoveredValue107;
         com.spire.presentation.packages.sprekb recoveredValue109 = ((com.spire.presentation.packages.sprekb)(recoveredValue106)).spr_u233C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue106));
         com.spire.presentation.packages.sprekb recoveredValue110 = recoveredValue109;
         com.spire.presentation.packages.sprekb recoveredValue118;
         joinrecoveredValue111: {
   if (arg2 != 1) {
            com.spire.presentation.packages.sprekb recoveredValue112 = ((com.spire.presentation.packages.sprekb)(recoveredValue110)).spr_u224C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue108));
            com.spire.presentation.packages.sprekb recoveredValue113 = recoveredValue112;
            recoveredValue118 = (com.spire.presentation.packages.sprekb)(recoveredValue113);
            break joinrecoveredValue111;
         } else {
            com.spire.presentation.packages.sprekb recoveredValue115 = ((com.spire.presentation.packages.sprekb)(recoveredValue110)).spr_u233C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue108));
            com.spire.presentation.packages.sprekb recoveredValue116 = recoveredValue115;
            recoveredValue118 = (com.spire.presentation.packages.sprekb)(recoveredValue116);
            break joinrecoveredValue111;
         }
         }
         com.spire.presentation.packages.sprekb recoveredValue119 = ((com.spire.presentation.packages.sprekb)(recoveredValue108)).spr_u233C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue108));
         com.spire.presentation.packages.sprekb recoveredValue120 = ((com.spire.presentation.packages.sprekb)(recoveredValue119)).spr_u233C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue108));
         com.spire.presentation.packages.sprekb recoveredValue121 = recoveredValue120;
         com.spire.presentation.packages.sprekb recoveredValue122 = ((com.spire.presentation.packages.sprekb)(recoveredValue120)).spr_u233C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue108));
         com.spire.presentation.packages.sprekb recoveredValue123 = recoveredValue122;
         com.spire.presentation.packages.sprekb recoveredValue135;
         com.spire.presentation.packages.sprekb recoveredValue136;
         joinrecoveredValue124: {
   if (arg2 != 1) {
            com.spire.presentation.packages.sprekb recoveredValue125 = ((com.spire.presentation.packages.sprekb)(recoveredValue106)).spr_u233C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue121));
            com.spire.presentation.packages.sprekb recoveredValue126 = recoveredValue125;
            com.spire.presentation.packages.sprekb recoveredValue127 = ((com.spire.presentation.packages.sprekb)(recoveredValue106)).spr_u224C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue123));
            com.spire.presentation.packages.sprekb recoveredValue128 = recoveredValue127;
            recoveredValue135 = (com.spire.presentation.packages.sprekb)(recoveredValue126);
   recoveredValue136 = (com.spire.presentation.packages.sprekb)(recoveredValue128);
            break joinrecoveredValue124;
         } else {
            com.spire.presentation.packages.sprekb recoveredValue130 = ((com.spire.presentation.packages.sprekb)(recoveredValue106)).spr_u224C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue121));
            com.spire.presentation.packages.sprekb recoveredValue131 = recoveredValue130;
            com.spire.presentation.packages.sprekb recoveredValue132 = ((com.spire.presentation.packages.sprekb)(recoveredValue106)).spr_u233C__u203C_((com.spire.presentation.packages.sprekb)(recoveredValue123));
            com.spire.presentation.packages.sprekb recoveredValue133 = recoveredValue132;
            recoveredValue135 = (com.spire.presentation.packages.sprekb)(recoveredValue131);
   recoveredValue136 = (com.spire.presentation.packages.sprekb)(recoveredValue133);
            break joinrecoveredValue124;
         }
         }
         int recoveredValue137 = 0;
         int recoveredValue138 = 0;
         java.math.BigInteger recoveredValue139 = com.spire.presentation.packages.sprpb.spr_u2020_;
         int recoveredValue140 = ((com.spire.presentation.packages.sprekb)(recoveredValue118)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue139));
         int recoveredValue156;
         int recoveredValue157;
         joinrecoveredValue141: {
   if (recoveredValue140 < 0) {
            java.math.BigInteger recoveredValue142 = com.spire.presentation.packages.sprpb.spr_u2031_;
            int recoveredValue143 = ((com.spire.presentation.packages.sprekb)(recoveredValue136)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue142));
            int recoveredValue148;
            joinrecoveredValue144: {
      if (recoveredValue143 < 0) {
               recoveredValue148 = (int)(recoveredValue138);
               break joinrecoveredValue144;
            } else {
               byte recoveredValue146 = arg2;
               recoveredValue148 = (int)(recoveredValue146);
               break joinrecoveredValue144;
            }
            }
            recoveredValue156 = (int)(recoveredValue137);
   recoveredValue157 = (int)(recoveredValue148);
            break joinrecoveredValue141;
         } else {
            java.math.BigInteger recoveredValue150 = com.spire.presentation.packages.sprqtb.spr_u00B6_;
            int recoveredValue151 = ((com.spire.presentation.packages.sprekb)(recoveredValue135)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue150));
            if (recoveredValue151 >= 0) {
               int recoveredValue152 = 1;
               recoveredValue156 = (int)(recoveredValue152);
   recoveredValue157 = (int)(recoveredValue138);
               break joinrecoveredValue141;
            } else {
               byte recoveredValue154 = arg2;
               recoveredValue156 = (int)(recoveredValue137);
   recoveredValue157 = (int)(recoveredValue154);
               break joinrecoveredValue141;
            }
         }
         }
         java.math.BigInteger recoveredValue158 = com.spire.presentation.packages.sprqtb.spr_u00B6_;
         int recoveredValue159 = ((com.spire.presentation.packages.sprekb)(recoveredValue118)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue158));
         int recoveredValue179;
         int recoveredValue180;
         joinrecoveredValue160: {
   if (recoveredValue159 >= 0) {
            java.math.BigInteger recoveredValue161 = com.spire.presentation.packages.sprqtb.spr_u2026_;
            int recoveredValue162 = ((com.spire.presentation.packages.sprekb)(recoveredValue136)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue161));
            int recoveredValue169;
            joinrecoveredValue163: {
      if (recoveredValue162 >= 0) {
               recoveredValue169 = (int)(recoveredValue157);
               break joinrecoveredValue163;
            } else {
               int recoveredValue165 = -(arg2);
               byte recoveredValue166 = (byte)(recoveredValue165);
               byte recoveredValue167 = recoveredValue166;
               recoveredValue169 = (int)(recoveredValue167);
               break joinrecoveredValue163;
            }
            }
            recoveredValue179 = (int)(recoveredValue156);
   recoveredValue180 = (int)(recoveredValue169);
            break joinrecoveredValue160;
         } else {
            java.math.BigInteger recoveredValue171 = com.spire.presentation.packages.sprpb.spr_u2020_;
            int recoveredValue172 = ((com.spire.presentation.packages.sprekb)(recoveredValue135)).spr_u233E__u203C_((java.math.BigInteger)(recoveredValue171));
            if (recoveredValue172 < 0) {
               int recoveredValue173 = -1;
               recoveredValue179 = (int)(recoveredValue173);
   recoveredValue180 = (int)(recoveredValue157);
               break joinrecoveredValue160;
            } else {
               int recoveredValue175 = -(arg2);
               byte recoveredValue176 = (byte)(recoveredValue175);
               byte recoveredValue177 = recoveredValue176;
               recoveredValue179 = (int)(recoveredValue156);
   recoveredValue180 = (int)(recoveredValue177);
               break joinrecoveredValue160;
            }
         }
         }
         long recoveredValue181 = (long)(recoveredValue179);
         java.math.BigInteger recoveredValue182 = java.math.BigInteger.valueOf((long)(recoveredValue181));
         java.math.BigInteger recoveredValue183 = ((java.math.BigInteger)(recoveredValue102)).add((java.math.BigInteger)(recoveredValue182));
         java.math.BigInteger recoveredValue184 = recoveredValue183;
         long recoveredValue185 = (long)(recoveredValue180);
         java.math.BigInteger recoveredValue186 = java.math.BigInteger.valueOf((long)(recoveredValue185));
         java.math.BigInteger recoveredValue187 = ((java.math.BigInteger)(recoveredValue104)).add((java.math.BigInteger)(recoveredValue186));
         java.math.BigInteger recoveredValue188 = recoveredValue187;
         com.spire.presentation.packages.sprfpb recoveredValue190 = new com.spire.presentation.packages.sprfpb((java.math.BigInteger)(recoveredValue184), (java.math.BigInteger)(recoveredValue188));
         return (com.spire.presentation.packages.sprfpb)(recoveredValue190);
      }
   }


   public static byte[] spr_u215F__u203B_/* $VF was: spr⅟※ */(byte i, sprfpb sprfpb) {
      if (i != 1 && i != -1) {
         throw new IllegalArgumentException(sprlxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("W5\u001a-O3N`X%\u001aq\u001a/H`\u0017q"));
      }

      int j;
      int k = (j = spr_u2447__u203C_/* $VF was: spr⑇‼ */((byte)i, sprfpb).bitLength()) > 30 ? j + 4 : 34;
      byte[] abyte2 = new byte[k];
      boolean flag = true;
      byte[] abyte = abyte2;
      int l = 0;
      int i1 = 0;
      BigInteger biginteger = sprfpb.spr_u201D_;
      BigInteger biginteger1 = sprfpb.spr_u2031_;

      for (BigInteger biginteger4 = biginteger; !biginteger4.equals(sprpb.spr_u2026_) || !biginteger1.equals(sprpb.spr_u2026_); biginteger4 = biginteger) {
         BigInteger biginteger5;
         if (biginteger.testBit(0)) {
            abyte[l] = (byte)sprpb.spr_u2031_.subtract(biginteger.subtract(biginteger1.shiftLeft(1)).mod(sprpb.spr_u203C_)).intValue();
            int j1;
            if (abyte[l] == 1) {
               biginteger = biginteger.clearBit(0);
               j1 = l;
            } else {
               biginteger = biginteger.add(sprpb.spr_u2020_);
               j1 = l;
            }

            i1 = j1;
            biginteger5 = biginteger;
         } else {
            abyte[l] = 0;
            biginteger5 = biginteger;
         }

         BigInteger biginteger2 = biginteger5;
         BigInteger biginteger3 = biginteger.shiftRight(1);
         BigInteger biginteger6;
         if (i == 1) {
            biginteger = biginteger1.add(biginteger3);
            biginteger6 = biginteger2;
         } else {
            biginteger = biginteger1.subtract(biginteger3);
            biginteger6 = biginteger2;
         }

         l++;
         biginteger1 = biginteger6.shiftRight(1).negate();
      }

      abyte2 = new byte[++i1];
      flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, 0, abyte1, 0, i1);
      return abyte1;
   }

   public static sprfpb spr_u25A5__u203B_/* $VF was: spr▥※ */(BigInteger biginteger, int i, byte j, BigInteger[] abiginteger, byte k, byte l) {
      BigInteger biginteger1;
      byte b0;
      if (k == 1) {
         biginteger1 = abiginteger[0].add(abiginteger[1]);
         b0 = (byte)k;
      } else {
         biginteger1 = abiginteger[0].subtract(abiginteger[1]);
         b0 = (byte)k;
      }

      BigInteger biginteger2 = spr_u2156__u203C_/* $VF was: spr⅖‼ */(b0, i, true)[1];
      sprekb sprekbx = spr_u257C__u203B_/* $VF was: spr╼※ */(biginteger, abiginteger[0], biginteger2, (byte)j, i, l);
      sprekb sprekbx__local235_14 = spr_u257C__u203B_/* $VF was: spr╼※ */(biginteger, abiginteger[1], biginteger2, (byte)j, i, l);
      sprfpb sprfpb = spr_u215C__u203C_/* $VF was: spr⅜‼ */(sprekbx__local235_14, sprekbx__local235_14, (byte)k);
      BigInteger biginteger3 = biginteger.subtract(biginteger1.multiply(sprfpb.spr_u201D_))
         .subtract(BigInteger.valueOf(2L).multiply(abiginteger[1]).multiply(sprfpb.spr_u2031_));
      BigInteger biginteger4 = abiginteger[1].multiply(sprfpb.spr_u201D_).subtract(abiginteger[0].multiply(sprfpb.spr_u2031_));
      return new sprfpb(biginteger3, biginteger4);
   }

   public static sprdkb[] spr_u25CD__u203B_/* $VF was: spr◍※ */(sprdkb sprdkb, byte i) {
      sprdkb[] asprdkb1 = new sprdkb[16];
      boolean flag = true;
      sprdkb[] asprdkb = asprdkb1;
      asprdkb[1] = sprdkb;
      byte[][] abyte;
      int j = (i == 0 ? (abyte = spr_u2018_) : (abyte = spr_u2019_)).length;

      byte b0;
      for (byte b1 = b0 = 3; b1 < j; b1 = b0 += 2) {
         asprdkb[b0] = spr_u215F__u203C_/* $VF was: spr⅟‼ */(sprdkb, abyte[b0]);
      }

      sprdkb.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u222B__u203C_/* $VF was: spr∫‼ */(asprdkb);
      return asprdkb;
   }

   public static sprdkb spr_u215F__u203C_/* $VF was: spr⅟‼ */(sprdkb sprdkb, byte[] abyte) {
      sprdkb sprdkbx = (sprdkb)((sprktb)sprdkb.spr_u00AC__u203C_/* $VF was: spr¬‼ */()).spr_u252D__u203C_/* $VF was: spr┭‼ */();

      int i;
      for (int j = i = abyte.length - 1; j >= 0; j = --i) {
         sprdkbx = spr_u25A9__u203C_/* $VF was: spr▩‼ */(sprdkbx);
         if (abyte[i] == 1) {
            sprdkbx = sprdkbx.spr_u25A1__u2030_/* $VF was: spr□‰ */(sprdkb);
         } else if (abyte[i] == -1) {
            sprdkbx = sprdkbx.spr_u00B6__u2031_/* $VF was: spr¶‱ */(sprdkb);
         }
      }

      return sprdkbx;
   }

   public static sprdkb spr_u2532__u203C_/* $VF was: spr┲‼ */(sprdkb sprdkb, sprfpb sprfpb) {
      byte[] abyte = spr_u215F__u203B_/* $VF was: spr⅟※ */(((sprktb)sprdkb.spr_u00AC__u203C_/* $VF was: spr¬‼ */()).spr_u2516__u2031_/* $VF was: spr┖‱ */(), sprfpb);
      return spr_u215F__u203C_/* $VF was: spr⅟‼ */(sprdkb, abyte);
   }

   public static sprdkb spr_u25A9__u203C_/* $VF was: spr▩‼ */(sprdkb sprdkb) {
      return sprdkb.spr_u2018__u2031_/* $VF was: spr‘‱ */();
   }

   public static BigInteger spr_u2530__u203C_/* $VF was: spr┰‼ */(byte i, int j) {
      if (j == 4) {
         return i == 1 ? BigInteger.valueOf(6L) : BigInteger.valueOf(10L);
      }

      BigInteger[] abiginteger = spr_u2156__u203C_/* $VF was: spr⅖‼ */((byte)i, j, false);
      BigInteger biginteger = sprpb.spr_u2026_.setBit(j);
      BigInteger biginteger1 = abiginteger[1].modInverse(biginteger);
      return sprpb.spr_u2031_.multiply(abiginteger[0]).multiply(biginteger1).mod(biginteger);
   }

   public static sprekb spr_u257C__u203B_/* $VF was: spr╼※ */(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, byte i, int j, int k) {
      int l = (j + 5) / 2 + k;
      BigInteger biginteger3 = biginteger.shiftRight(j - l - 2 + i);
      BigInteger biginteger6 = biginteger1.multiply(biginteger3);
      BigInteger biginteger4 = biginteger6.shiftRight(j);
      biginteger6 = biginteger6.add(biginteger2.multiply(biginteger4));
      BigInteger biginteger5 = biginteger6.shiftRight(l - k);
      if (biginteger6.testBit(l - k - 1)) {
         biginteger5 = biginteger5.add(sprpb.spr_u2020_);
      }

      return new sprekb(biginteger5, k);
   }

   public static byte[] spr_u2590__u203C_/* $VF was: spr▐‼ */(byte i, sprfpb sprfpb, byte j, BigInteger biginteger, BigInteger biginteger1, sprfpb[] asprfpb) {
      if (i != 1 && i != -1) {
         throw new IllegalArgumentException(spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("6?{'.9/j9/{{{%)jv{"));
      }

      int k;
      int l = (k = spr_u2447__u203C_/* $VF was: spr⑇‼ */((byte)i, sprfpb).bitLength()) > 30 ? k + 4 + j : 34 + j;
      byte[] abyte1 = new byte[l];
      boolean flag1 = true;
      byte[] abyte = abyte1;
      BigInteger biginteger2 = biginteger.shiftRight(1);
      BigInteger biginteger3 = sprfpb.spr_u201D_;
      BigInteger biginteger4 = sprfpb.spr_u2031_;
      int i1 = 0;

      for (BigInteger biginteger7 = biginteger3; !biginteger7.equals(sprpb.spr_u2026_) || !biginteger4.equals(sprpb.spr_u2026_); biginteger7 = biginteger3) {
         if (biginteger3.testBit(0)) {
            BigInteger biginteger5;
            byte b0;
            if ((biginteger5 = biginteger3.add(biginteger4.multiply(biginteger1)).mod(biginteger)).compareTo(biginteger2) >= 0) {
               abyte1 = abyte;
               b0 = (byte)biginteger5.subtract(biginteger).intValue();
            } else {
               b0 = (byte)biginteger5.intValue();
               abyte1 = abyte;
            }

            abyte1[i1] = b0;
            boolean flag = true;
            if (b0 < 0) {
               flag = false;
               b0 = (byte)(-b0);
            }

            if (flag) {
               biginteger3 = biginteger3.subtract(asprfpb[b0].spr_u201D_);
               biginteger4 = biginteger4.subtract(asprfpb[b0].spr_u2031_);
            } else {
               biginteger3 = biginteger3.add(asprfpb[b0].spr_u201D_);
               biginteger4 = biginteger4.add(asprfpb[b0].spr_u2031_);
            }
         } else {
            abyte[i1] = 0;
         }

         BigInteger biginteger6 = biginteger3;
         BigInteger biginteger8;
         if (i == 1) {
            biginteger3 = biginteger4.add(biginteger3.shiftRight(1));
            biginteger8 = biginteger6;
         } else {
            biginteger3 = biginteger4.subtract(biginteger3.shiftRight(1));
            biginteger8 = biginteger6;
         }

         i1++;
         biginteger4 = biginteger8.shiftRight(1).negate();
      }

      return abyte;
   }

   public static BigInteger[] spr_u2156__u203C_/* $VF was: spr⅖‼ */(byte i, int j, boolean k) {
      if (i != 1 && i != -1) {
         throw new IllegalArgumentException(sprlxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("W5\u001a-O3N`X%\u001aq\u001a/H`\u0017q"));
      }

      BigInteger biginteger;
      BigInteger biginteger1;
      if (k) {
         biginteger = sprpb.spr_u2031_;
         biginteger1 = BigInteger.valueOf(i);
      } else {
         biginteger = sprpb.spr_u2026_;
         biginteger1 = sprpb.spr_u2020_;
      }

      int l;
      for (int i1 = l = 1; i1 < j; i1 = l) {
         Object object = null;
         BigInteger biginteger2 = (i == 1 ? biginteger1 : biginteger1.negate()).subtract(biginteger.shiftLeft(1));
         l++;
         biginteger = biginteger1;
         biginteger1 = biginteger2;
      }

      BigInteger[] abiginteger = new BigInteger[2];
      boolean flag = true;
      abiginteger[0] = biginteger;
      abiginteger[1] = biginteger1;
      return abiginteger;
   }

   static {
      sprfpb[] asprfpb = new sprfpb[9];
      boolean flag = true;
      asprfpb[0] = null;
      boolean flag1 = true;
      asprfpb[1] = new sprfpb(sprpb.spr_u2020_, sprpb.spr_u2026_);
      asprfpb[2] = null;
      asprfpb[3] = new sprfpb(spr_u201C_, spr_u00B6_);
      asprfpb[4] = null;
      asprfpb[5] = new sprfpb(spr_u00B6_, spr_u00B6_);
      asprfpb[6] = null;
      asprfpb[7] = new sprfpb(sprpb.spr_u2020_, spr_u00B6_);
      asprfpb[8] = null;
      spr_u2031_ = asprfpb;
      byte[][] abyte = new byte[8][];
      flag = true;
      abyte[0] = null;
      abyte[1] = new byte[]{1};
      abyte[2] = null;
      byte[] abyte2 = new byte[3];
      flag1 = true;
      abyte2[0] = -1;
      abyte2[1] = 0;
      abyte2[2] = 1;
      abyte[3] = abyte2;
      abyte[4] = null;
      abyte[5] = new byte[]{1, 0, 1};
      abyte[6] = null;
      abyte2 = new byte[4];
      flag1 = true;
      abyte2[0] = -1;
      abyte2[1] = 0;
      abyte2[2] = 0;
      abyte2[3] = 1;
      abyte[7] = abyte2;
      spr_u2018_ = abyte;
      asprfpb = new sprfpb[9];
      flag = true;
      asprfpb[0] = null;
      asprfpb[1] = new sprfpb(sprpb.spr_u2020_, sprpb.spr_u2026_);
      asprfpb[2] = null;
      asprfpb[3] = new sprfpb(spr_u201C_, sprpb.spr_u2020_);
      asprfpb[4] = null;
      asprfpb[5] = new sprfpb(spr_u00B6_, sprpb.spr_u2020_);
      asprfpb[6] = null;
      asprfpb[7] = new sprfpb(sprpb.spr_u2020_, sprpb.spr_u2020_);
      asprfpb[8] = null;
      spr_u2020_ = asprfpb;
      byte[][] abyte1 = new byte[8][];
      flag = true;
      abyte1[0] = null;
      abyte1[1] = new byte[]{1};
      abyte1[2] = null;
      abyte2 = new byte[3];
      flag1 = true;
      abyte2[0] = -1;
      abyte2[1] = 0;
      abyte2[2] = 1;
      abyte1[3] = abyte2;
      abyte1[4] = null;
      abyte1[5] = new byte[]{1, 0, 1};
      abyte1[6] = null;
      abyte2 = new byte[4];
      flag1 = true;
      abyte2[0] = -1;
      abyte2[1] = 0;
      abyte2[2] = 0;
      abyte2[3] = -1;
      abyte1[7] = abyte2;
      spr_u2019_ = abyte1;
   }

   public static BigInteger spr_u2447__u203C_/* $VF was: spr⑇‼ */(byte i, sprfpb sprfpb) {
      BigInteger biginteger = sprfpb.spr_u201D_.multiply(sprfpb.spr_u201D_);
      BigInteger biginteger1 = sprfpb.spr_u201D_.multiply(sprfpb.spr_u2031_);
      BigInteger biginteger2 = sprfpb.spr_u2031_.multiply(sprfpb.spr_u2031_).shiftLeft(1);
      if (i == 1) {
         return biginteger.add(biginteger1).add(biginteger2);
      } else if (i == -1) {
         return biginteger.subtract(biginteger1).add(biginteger2);
      } else {
         throw new IllegalArgumentException(spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("6?{'.9/j9/{{{%)jv{"));
      }
   }
}
