package com.spire.presentation.packages;


import com.spire.presentation.packages.spraqaa;
import com.spire.presentation.packages.sprawha;
import com.spire.presentation.packages.sprcqq;
import com.spire.presentation.packages.sprcta;
import com.spire.presentation.packages.sprfjba;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprgtja;
import com.spire.presentation.packages.spriuha;
import com.spire.presentation.packages.sprmeja;
import com.spire.presentation.packages.sprnhba;
import com.spire.presentation.packages.sprpkja;
import com.spire.presentation.packages.sprqvn;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprriia;
import com.spire.presentation.packages.sprruha;
import com.spire.presentation.packages.sprssja;
import com.spire.presentation.packages.sprusca;
import com.spire.presentation.packages.sprvfia;
import com.spire.presentation.packages.sprvfja;
import com.spire.presentation.packages.sprxwha;
import com.spire.presentation.packages.spryhba;
import com.spire.presentation.packages.sprzbp;
import java.util.Iterator;
public final class sprrbba {
   private static final sprusca spr_u201D_;
   public static String spr_u2031_ = "MMM|DD|YYYY|M/|/M|D/|D\\\\|/D|Y/|/Y|-M|M-|-D|D-|-Y|Y-|MM|M/D|D/M|M-D|D-M|^D$|\\[H\\]|H:MM|MM:SS|Дк|ФВ|ИХ|К±|·Ц|Гл";

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static String spr_u252E__u322F__u20E0_/* $VF was: spr┮㈯⃠ */(Object object, String s, boolean i) {
      if (object == null) {
         return null;
      }

      int a;
      switch (a = Integer.parseInt(String.valueOf(sprvfia.spr_u2547__u222F__uFEFF__u2014_/* $VF was: spr╇∯﻿— */(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(object))))) {
         case 3:

            if ((Boolean)object) {
               return sprzbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("yVxA");
            }

            return sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("SOY]P");
         case 18:
            return (String)object;
         default:
            label70: {
               label75: {
                  try {
                     switch (a) {
                        case 9:
                           break;
                        case 14:
                           return spr_u250D__u322B__u20E1_/* $VF was: spr┍㈫⃡ */(s, (Double)object);
                        case 16:
                           break label70;
                        default:
                           break label75;
                     }
                  } catch (sprcqq sprcqq) {
                     spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(sprcqq);
                     return object.toString();
                  }

                  String s1;
                  try {
                     s1 = s;
                  } catch (sprcqq sprcqqxxx) {
                     spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(sprcqqxxx);
                     return object.toString();
                  }

                  while (true) {
                     try {
                        if (true) {
                           return spr_u250D__u322B__u20E1_/* $VF was: spr┍㈫⃡ */(s1, ((Integer)object).intValue());
                        }
                     } catch (sprcqq sprcqqx) {
                        spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(sprcqqx);
                        return object.toString();
                     }
                  }
               }

               try {
                  return object.toString();
               } catch (sprcqq sprcqqxx) {
                  spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(sprcqqxx);
                  return object.toString();
               }
            }

            try {
               return spr_u2102__u322B__u20E1_/* $VF was: sprℂ㈫⃡ */(s.replace("\\", ""), (sprgtja)object, (boolean)i);
            } catch (sprcqq sprcqqxxxx) {
               spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(sprcqqxxxx);
               return object.toString();
            }
      }
   }

   public static String spr_u2521__u21C6_/* $VF was: spr┡⇆ */(String s) {
      int i = s.length();
      StringBuilder stringbuilder = new StringBuilder(i);
      int a;
      int i1 = a = 0;

      while (i1 < i) {
         if (s.charAt(a) == 'm') {
            int ax;
            i1 = ax = a + 1;

            while (i1 < i && s.charAt(ax) == 'm') {
               i1 = ++ax;
            }

            int l = (a <= 0 || !spr_u257A__u322F__u20E0_/* $VF was: spr╺㈯⃠ */(s.charAt(a - 1))) && (ax >= i || !spr_u257A__u322F__u20E0_/* $VF was: spr╺㈯⃠ */(s.charAt(ax))) ? 77 : 109;
            sprghha.spr_u203B__u21C6__uFEFF__u2014_/* $VF was: spr※⇆﻿— */(stringbuilder, (char)l, ax - a);
            a = ax;
            i1 = a;
         } else {
            if (s.charAt(a) == '_') {
               if (a != i - 1) {
                  a++;
               }
            } else if (s.charAt(a) != '*') {
               if (s.charAt(a) == 'h') {
                  if ((a == 0 || s.charAt(a - 1) != 'h') && a < s.length() - 1 && s.charAt(a + 1) == ':') {
                     stringbuilder.append('H');
                  }
               } else {
                  stringbuilder.append(s.charAt(a));
               }
            }

            i1 = ++a;
         }
      }

      return stringbuilder.toString().equals("General") ? "" : stringbuilder.toString();
   }

   static {
      String[] astring = new String[6];
      boolean flag = true;
      astring[0] = "=";
      astring[1] = "<";
      astring[2] = ">";
      astring[3] = sprzbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00119");
      astring[4] = sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("0(");
      astring[5] = sprzbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011:");
      spr_u201D_ = new sprusca(astring);
   }

   private static java.lang.String spr_u250D__u322B__u20E1_(java.lang.String arg0, double arg1) {
      java.lang.String recoveredValue0 = arg0;
      if (arg0 == null) {
         java.lang.String recoveredValue1 = com.spire.presentation.packages.sprssja.spr_u250F__u06E9__uFEFF__u2014_((double)(arg1));
         return (java.lang.String)(recoveredValue1);
      } else {
         java.lang.String recoveredValue2 = "";
         boolean recoveredValue3 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue0));
         if ((recoveredValue3 ? 1 : 0) != 0) {
            java.lang.String recoveredValue4 = com.spire.presentation.packages.sprssja.spr_u250F__u06E9__uFEFF__u2014_((double)(arg1));
            return (java.lang.String)(recoveredValue4);
         } else {
            java.lang.String recoveredValue5 = "General";
            boolean recoveredValue6 = ((java.lang.String)(recoveredValue5)).equals((java.lang.Object)(recoveredValue0));
            if ((recoveredValue6 ? 1 : 0) != 0) {
               java.lang.String recoveredValue7 = com.spire.presentation.packages.sprssja.spr_u250F__u06E9__uFEFF__u2014_((double)(arg1));
               return (java.lang.String)(recoveredValue7);
            } else {
               java.lang.String recoveredValue8 = "I:\u9014\u753d\u6832\u5f1a";
               java.lang.String recoveredValue9 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue8));
               boolean recoveredValue10 = ((java.lang.String)(recoveredValue0)).startsWith((java.lang.String)(recoveredValue9));
               if (!((recoveredValue10 ? 1 : 0) == 0)) {
                  java.lang.String recoveredValue11 = com.spire.presentation.packages.sprssja.spr_u250F__u06E9__uFEFF__u2014_((double)(arg1));
                  return (java.lang.String)(recoveredValue11);
               }
               java.lang.String recoveredValue12 = "General";
               boolean recoveredValue13 = ((java.lang.String)(recoveredValue0)).startsWith((java.lang.String)(recoveredValue12));
               if (!((recoveredValue13 ? 1 : 0) == 0)) {
                  java.lang.String recoveredValue14 = "\\";
                  java.lang.String recoveredValue15 = ((java.lang.String)(recoveredValue0)).replace((java.lang.CharSequence)(recoveredValue14), (java.lang.CharSequence)(null));
                  java.lang.String recoveredValue16 = recoveredValue15;
                  java.lang.StringBuilder recoveredValue18 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue19 = ((java.lang.StringBuilder)(recoveredValue18)).append((double)(arg1));
                  java.lang.String recoveredValue20 = ((java.lang.String)(recoveredValue16)).substring((int)(7));
                  java.lang.StringBuilder recoveredValue21 = ((java.lang.StringBuilder)(recoveredValue19)).append((java.lang.String)(recoveredValue20));
                  java.lang.String recoveredValue22 = ((java.lang.StringBuilder)(recoveredValue21)).toString();
                  return (java.lang.String)(recoveredValue22);
               }
               java.lang.String recoveredValue23 = com.spire.presentation.packages.sprrbba.spr_u2544__u322F__u20E0_((java.lang.String)(recoveredValue0), (double)(arg1), (boolean)(((0 & 1) != 0)));
               return (java.lang.String)(recoveredValue23);
            }
         }
      }
   }

   private static /* synthetic */ boolean spr_u257A__u322F__u20E0_(char ch) {
        return ch == 'h' || ch == 's' || ch == ':';
    }

   private static java.lang.String spr_u2102__u322B__u20E1_(java.lang.String arg0, com.spire.presentation.packages.sprgtja arg1, boolean arg2) {
      java.lang.String[] recoveredValue0 = com.spire.presentation.packages.sprraia.spr_u224C__u201D_((java.lang.String)(arg0), (char)((char)59));
      java.lang.String[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue0.length;
      if (recoveredValue2 != 1) {
         java.lang.String recoveredValue3 = recoveredValue1[0];
         java.lang.String recoveredValue4 = com.spire.presentation.packages.sprrbba.spr_u251C__u322B__u20E1_((java.lang.String)(recoveredValue3), (com.spire.presentation.packages.sprgtja)(arg1), (boolean)(arg2));
         return (java.lang.String)(recoveredValue4);
      } else {
         java.lang.String recoveredValue5 = com.spire.presentation.packages.sprrbba.spr_u251C__u322B__u20E1_((java.lang.String)(arg0), (com.spire.presentation.packages.sprgtja)(arg1), (boolean)(arg2));
         return (java.lang.String)(recoveredValue5);
      }
   }

   private static java.lang.String spr_u251C__u322B__u20E1_(java.lang.String arg0, com.spire.presentation.packages.sprgtja arg1, boolean arg2) {
      if (arg0 == null) {
         if (!((arg2 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprmeja recoveredValue0 = com.spire.presentation.packages.sprmeja.spr_u2550__u232C__uFEFF__u2014_();
            java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprgtja)(arg1)).spr_u2586__u201C_((com.spire.presentation.packages.sprcta)(recoveredValue0));
            return (java.lang.String)(recoveredValue1);
         }
         java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprgtja)(arg1)).toString();
         return (java.lang.String)(recoveredValue2);
      } else {
         java.lang.String recoveredValue3 = "";
         boolean recoveredValue4 = ((java.lang.String)(recoveredValue3)).equals((java.lang.Object)(arg0));
         if ((recoveredValue4 ? 1 : 0) != 0) {
            if (!((arg2 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprmeja recoveredValue5 = com.spire.presentation.packages.sprmeja.spr_u2550__u232C__uFEFF__u2014_();
               java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprgtja)(arg1)).spr_u2586__u201C_((com.spire.presentation.packages.sprcta)(recoveredValue5));
               return (java.lang.String)(recoveredValue6);
            }
            java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprgtja)(arg1)).toString();
            return (java.lang.String)(recoveredValue7);
         } else {
            java.lang.String recoveredValue8 = "j+\u9037\u752c\u6811\u5f0b";
            java.lang.String recoveredValue9 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue8));
            boolean recoveredValue10 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue9));
            if (!((recoveredValue10 ? 1 : 0) == 0)) {
               if (!((arg2 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprmeja recoveredValue11 = com.spire.presentation.packages.sprmeja.spr_u2550__u232C__uFEFF__u2014_();
                  java.lang.String recoveredValue12 = ((com.spire.presentation.packages.sprgtja)(arg1)).spr_u2586__u201C_((com.spire.presentation.packages.sprcta)(recoveredValue11));
                  return (java.lang.String)(recoveredValue12);
               }
               java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprgtja)(arg1)).toString();
               return (java.lang.String)(recoveredValue13);
            }
            java.lang.String recoveredValue14 = com.spire.presentation.packages.sprrbba.spr_u2521__u21C6_((java.lang.String)(arg0));
            java.lang.String recoveredValue15 = recoveredValue14;
            java.lang.String recoveredValue16 = "[";
            int recoveredValue17 = ((java.lang.String)(recoveredValue14)).indexOf((java.lang.String)(recoveredValue16));
            int recoveredValue18 = recoveredValue17;
            if (!(recoveredValue17 != -1)) {
               if (!((arg2 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprmeja recoveredValue19 = com.spire.presentation.packages.sprmeja.spr_u2550__u232C__uFEFF__u2014_();
                  java.lang.String recoveredValue20 = ((com.spire.presentation.packages.sprgtja)(arg1)).spr_u21A1__u00A7_((java.lang.String)(recoveredValue15), (com.spire.presentation.packages.sprcta)(recoveredValue19));
                  return (java.lang.String)(recoveredValue20);
               }
               java.lang.String recoveredValue21 = ((com.spire.presentation.packages.sprgtja)(arg1)).spr_u21C6__u2030_((java.lang.String)(recoveredValue15));
               return (java.lang.String)(recoveredValue21);
            }
            java.lang.String recoveredValue22 = "]";
            int recoveredValue23 = ((java.lang.String)(recoveredValue15)).indexOf((java.lang.String)(recoveredValue22));
            int recoveredValue24 = recoveredValue23;
            if (!(recoveredValue23 != -1)) {
               java.lang.String recoveredValue25 = ((com.spire.presentation.packages.sprgtja)(arg1)).toString();
               return (java.lang.String)(recoveredValue25);
            }
            int recoveredValue26 = (recoveredValue24 - recoveredValue18);
            int recoveredValue27 = (recoveredValue26 + 1);
            java.lang.String recoveredValue28 = com.spire.presentation.packages.sprraia.spr_u00A7__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue15), (int)(recoveredValue18), (int)(recoveredValue27));
            java.lang.String recoveredValue29 = recoveredValue28;
            if (!((arg2 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprmeja recoveredValue30 = com.spire.presentation.packages.sprmeja.spr_u2550__u232C__uFEFF__u2014_();
               java.lang.String recoveredValue31 = ((com.spire.presentation.packages.sprgtja)(arg1)).spr_u21A1__u00A7_((java.lang.String)(recoveredValue29), (com.spire.presentation.packages.sprcta)(recoveredValue30));
               java.lang.String recoveredValue32 = recoveredValue31;
               return (java.lang.String)(recoveredValue31);
            }
            java.lang.String recoveredValue33 = ((com.spire.presentation.packages.sprgtja)(arg1)).spr_u21C6__u2030_((java.lang.String)(recoveredValue29));
            java.lang.String recoveredValue34 = recoveredValue33;
            java.lang.String recoveredValue35 = "XCXCX";
            java.lang.String recoveredValue36 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue35));
            boolean recoveredValue37 = ((java.lang.String)(recoveredValue36)).equals((java.lang.Object)(recoveredValue29));
            if ((recoveredValue37 ? 1 : 0) == 0) {
               return (java.lang.String)(recoveredValue34);
            } else {
               java.lang.String recoveredValue38 = ((java.lang.String)(recoveredValue34)).substring((int)(0), (int)(1));
               java.lang.String recoveredValue39 = recoveredValue38;
               return (java.lang.String)(recoveredValue39);
            }
         }
      }
   }

   private static java.lang.String spr_u2544__u322F__u20E0_(java.lang.String arg0, double arg1, boolean arg2) {
      java.lang.String[] recoveredValue0 = com.spire.presentation.packages.sprraia.spr_u224C__u201D_((java.lang.String)(arg0), (char)((char)(59)));
      java.lang.String[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue0.length;
      if (!(recoveredValue2 != 1)) {
         java.lang.String recoveredValue3 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(arg0), (double)(arg1), (boolean)(arg2));
         return (java.lang.String)(recoveredValue3);
      }
      int recoveredValue4 = ((java.lang.String)(arg0)).length();
      if (recoveredValue4 <= 2) {
         int recoveredValue5 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
         if (!(recoveredValue5 <= 0)) {
            java.lang.String recoveredValue6 = recoveredValue1[0];
            java.lang.String recoveredValue7 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue6), (double)(arg1), (boolean)(arg2));
            return (java.lang.String)(recoveredValue7);
         }
         int recoveredValue8 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
         if (!(recoveredValue8 >= 0)) {
            java.lang.String recoveredValue9 = recoveredValue1[1];
            double recoveredValue10 = java.lang.Math.abs((double)(arg1));
            java.lang.String recoveredValue11 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue9), (double)(recoveredValue10), (boolean)(arg2));
            return (java.lang.String)(recoveredValue11);
         }
         int recoveredValue12 = recoveredValue1.length;
         if (!(recoveredValue12 >= 3)) {
            java.lang.String recoveredValue13 = recoveredValue1[0];
            java.lang.String recoveredValue14 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue13), (double)(arg1), (boolean)(arg2));
            return (java.lang.String)(recoveredValue14);
         }
         java.lang.String recoveredValue15 = recoveredValue1[2];
         java.lang.String recoveredValue16 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue15), (double)(arg1), (boolean)(arg2));
         return (java.lang.String)(recoveredValue16);
      } else {
         char recoveredValue17 = ((java.lang.String)(arg0)).charAt((int)(0));
         if (recoveredValue17 != 91) {
            int recoveredValue18 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
            if (!(recoveredValue18 <= 0)) {
               java.lang.String recoveredValue19 = recoveredValue1[0];
               java.lang.String recoveredValue20 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue19), (double)(arg1), (boolean)(arg2));
               return (java.lang.String)(recoveredValue20);
            }
            int recoveredValue21 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
            if (!(recoveredValue21 >= 0)) {
               java.lang.String recoveredValue22 = recoveredValue1[1];
               double recoveredValue23 = java.lang.Math.abs((double)(arg1));
               java.lang.String recoveredValue24 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue22), (double)(recoveredValue23), (boolean)(arg2));
               return (java.lang.String)(recoveredValue24);
            }
            int recoveredValue25 = recoveredValue1.length;
            if (!(recoveredValue25 >= 3)) {
               java.lang.String recoveredValue26 = recoveredValue1[0];
               java.lang.String recoveredValue27 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue26), (double)(arg1), (boolean)(arg2));
               return (java.lang.String)(recoveredValue27);
            }
            java.lang.String recoveredValue28 = recoveredValue1[2];
            java.lang.String recoveredValue29 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue28), (double)(arg1), (boolean)(arg2));
            return (java.lang.String)(recoveredValue29);
         } else {
            java.lang.Object recoveredValue30 = null;
            char recoveredValue31 = ((java.lang.String)(arg0)).charAt((int)(1));
            switch (recoveredValue31) {
               case 60: {
               if (0 != 0) {
                  java.lang.String recoveredValue32 = (java.lang.String)(arg0);
                  looprecoveredValue33: while (true) {
                     if (0 != 0) {
                        java.lang.String recoveredValue34 = (java.lang.String)(recoveredValue32);
                        recoveredValue32 = recoveredValue34;
                        continue looprecoveredValue33;
                     } else {
                        char recoveredValue35 = ((java.lang.String)(recoveredValue32)).charAt((int)(2));
                        switch (recoveredValue35) {
                           case 61: {
                           java.lang.String recoveredValue36 = "2(";
                           java.lang.Object recoveredValue37 = (java.lang.Object)((java.lang.Object)(recoveredValue30));
                           java.lang.String recoveredValue38 = (java.lang.String)(recoveredValue36);
                           looprecoveredValue39: while (true) {
                              if (0 != 0) {
                                 java.lang.Object recoveredValue40 = (java.lang.Object)((java.lang.Object)(recoveredValue37));
                                 java.lang.String recoveredValue41 = (java.lang.String)(recoveredValue38);
                                 recoveredValue37 = recoveredValue40;
                                 recoveredValue38 = recoveredValue41;
                                 continue looprecoveredValue39;
                              } else {
                                 java.lang.String recoveredValue42 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue38));
                                 java.lang.String recoveredValue43 = recoveredValue42;
                                 if (recoveredValue42 == null) {
                                    int recoveredValue44 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                                    if (!(recoveredValue44 <= 0)) {
                                       java.lang.String recoveredValue45 = recoveredValue1[0];
                                       java.lang.String recoveredValue46 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue45), (double)(arg1), (boolean)(arg2));
                                       return (java.lang.String)(recoveredValue46);
                                    }
                                    int recoveredValue47 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                                    if (!(recoveredValue47 >= 0)) {
                                       java.lang.String recoveredValue48 = recoveredValue1[1];
                                       double recoveredValue49 = java.lang.Math.abs((double)(arg1));
                                       java.lang.String recoveredValue50 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue48), (double)(recoveredValue49), (boolean)(arg2));
                                       return (java.lang.String)(recoveredValue50);
                                    }
                                    int recoveredValue51 = recoveredValue1.length;
                                    if (!(recoveredValue51 >= 3)) {
                                       java.lang.String recoveredValue52 = recoveredValue1[0];
                                       java.lang.String recoveredValue53 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue52), (double)(arg1), (boolean)(arg2));
                                       return (java.lang.String)(recoveredValue53);
                                    }
                                    java.lang.String recoveredValue54 = recoveredValue1[2];
                                    java.lang.String recoveredValue55 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue54), (double)(arg1), (boolean)(arg2));
                                    return (java.lang.String)(recoveredValue55);
                                 } else {
                                    int recoveredValue56 = ((java.lang.String)(arg0)).indexOf((int)(93));
                                    int recoveredValue57 = recoveredValue56;
                                    int recoveredValue58 = ((java.lang.String)(recoveredValue43)).length();
                                    int recoveredValue59 = (recoveredValue58 + 1);
                                    int recoveredValue60 = ((java.lang.String)(recoveredValue43)).length();
                                    int recoveredValue61 = (recoveredValue60 + 1);
                                    int recoveredValue62 = ((java.lang.String)(recoveredValue43)).length();
                                    int recoveredValue63 = (recoveredValue62 + 1);
                                    int recoveredValue64 = (recoveredValue57 - recoveredValue63);
                                    int recoveredValue65 = (recoveredValue61 + recoveredValue64);
                                    java.lang.String recoveredValue66 = ((java.lang.String)(arg0)).substring((int)(recoveredValue59), (int)(recoveredValue65));
                                    java.lang.String recoveredValue67 = recoveredValue66;
                                    boolean recoveredValue68 = com.spire.presentation.packages.sprrbba.spr_u257B__u25A7_((java.lang.String)(recoveredValue66));
                                    if (!((recoveredValue68 ? 1 : 0) == 0)) {
                                       try {
                                          com.spire.presentation.packages.sprvfja recoveredValue69 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                                          double recoveredValue70 = com.spire.presentation.packages.sprpkja.spr_u2476__u2446__uFEFF__u2014_((java.lang.String)(recoveredValue67), (com.spire.presentation.packages.sprcta)(recoveredValue69));
                                          double recoveredValue71 = recoveredValue70;
                                          boolean recoveredValue72 = com.spire.presentation.packages.sprrbba.spr_u203B__u322B__u20E1_((double)(arg1), (double)(recoveredValue71), (java.lang.String)(recoveredValue43));
                                          if (!((recoveredValue72 ? 1 : 0) == 0)) {
                                             java.lang.String recoveredValue73 = recoveredValue1[0];
                                             java.lang.String recoveredValue74 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue73), (double)(arg1), (boolean)(arg2));
                                             return (java.lang.String)(recoveredValue74);
                                          }
                                          java.lang.String recoveredValue75 = recoveredValue1[1];
                                          java.lang.String recoveredValue76 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue75), (double)(arg1), (boolean)(arg2));
                                          return (java.lang.String)(recoveredValue76);
                                       } catch (com.spire.presentation.packages.sprcqq recoveredValue77) {
                                          com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue77));
                                          int recoveredValue78 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                                          if (!(recoveredValue78 <= 0)) {
                                             java.lang.String recoveredValue79 = recoveredValue1[0];
                                             java.lang.String recoveredValue80 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue79), (double)(arg1), (boolean)(arg2));
                                             return (java.lang.String)(recoveredValue80);
                                          }
                                          int recoveredValue81 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                                          if (!(recoveredValue81 >= 0)) {
                                             java.lang.String recoveredValue82 = recoveredValue1[1];
                                             double recoveredValue83 = java.lang.Math.abs((double)(arg1));
                                             java.lang.String recoveredValue84 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue82), (double)(recoveredValue83), (boolean)(arg2));
                                             return (java.lang.String)(recoveredValue84);
                                          }
                                          int recoveredValue85 = recoveredValue1.length;
                                          if (!(recoveredValue85 >= 3)) {
                                             java.lang.String recoveredValue86 = recoveredValue1[0];
                                             java.lang.String recoveredValue87 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue86), (double)(arg1), (boolean)(arg2));
                                             return (java.lang.String)(recoveredValue87);
                                          }
                                          java.lang.String recoveredValue88 = recoveredValue1[2];
                                          java.lang.String recoveredValue89 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue88), (double)(arg1), (boolean)(arg2));
                                          return (java.lang.String)(recoveredValue89);
                                       }
                                    }
                                    int recoveredValue90 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                                    if (!(recoveredValue90 <= 0)) {
                                       java.lang.String recoveredValue91 = recoveredValue1[0];
                                       java.lang.String recoveredValue92 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue91), (double)(arg1), (boolean)(arg2));
                                       return (java.lang.String)(recoveredValue92);
                                    }
                                    int recoveredValue93 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                                    if (!(recoveredValue93 >= 0)) {
                                       java.lang.String recoveredValue94 = recoveredValue1[1];
                                       double recoveredValue95 = java.lang.Math.abs((double)(arg1));
                                       java.lang.String recoveredValue96 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue94), (double)(recoveredValue95), (boolean)(arg2));
                                       return (java.lang.String)(recoveredValue96);
                                    }
                                    int recoveredValue97 = recoveredValue1.length;
                                    if (!(recoveredValue97 >= 3)) {
                                       java.lang.String recoveredValue98 = recoveredValue1[0];
                                       java.lang.String recoveredValue99 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue98), (double)(arg1), (boolean)(arg2));
                                       return (java.lang.String)(recoveredValue99);
                                    }
                                    java.lang.String recoveredValue100 = recoveredValue1[2];
                                    java.lang.String recoveredValue101 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue100), (double)(arg1), (boolean)(arg2));
                                    return (java.lang.String)(recoveredValue101);
                                 }
                              }
                           }
                           }
                           case 62: {
                           java.lang.String recoveredValue102 = ">";
                           java.lang.String recoveredValue103 = recoveredValue102;
                           if (recoveredValue102 == null) {
                              int recoveredValue104 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                              if (!(recoveredValue104 <= 0)) {
                                 java.lang.String recoveredValue105 = recoveredValue1[0];
                                 java.lang.String recoveredValue106 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue105), (double)(arg1), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue106);
                              }
                              int recoveredValue107 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                              if (!(recoveredValue107 >= 0)) {
                                 java.lang.String recoveredValue108 = recoveredValue1[1];
                                 double recoveredValue109 = java.lang.Math.abs((double)(arg1));
                                 java.lang.String recoveredValue110 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue108), (double)(recoveredValue109), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue110);
                              }
                              int recoveredValue111 = recoveredValue1.length;
                              if (!(recoveredValue111 >= 3)) {
                                 java.lang.String recoveredValue112 = recoveredValue1[0];
                                 java.lang.String recoveredValue113 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue112), (double)(arg1), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue113);
                              }
                              java.lang.String recoveredValue114 = recoveredValue1[2];
                              java.lang.String recoveredValue115 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue114), (double)(arg1), (boolean)(arg2));
                              return (java.lang.String)(recoveredValue115);
                           } else {
                              int recoveredValue116 = ((java.lang.String)(arg0)).indexOf((int)(93));
                              int recoveredValue117 = recoveredValue116;
                              int recoveredValue118 = ((java.lang.String)(recoveredValue103)).length();
                              int recoveredValue119 = (recoveredValue118 + 1);
                              int recoveredValue120 = ((java.lang.String)(recoveredValue103)).length();
                              int recoveredValue121 = (recoveredValue120 + 1);
                              int recoveredValue122 = ((java.lang.String)(recoveredValue103)).length();
                              int recoveredValue123 = (recoveredValue122 + 1);
                              int recoveredValue124 = (recoveredValue117 - recoveredValue123);
                              int recoveredValue125 = (recoveredValue121 + recoveredValue124);
                              java.lang.String recoveredValue126 = ((java.lang.String)(arg0)).substring((int)(recoveredValue119), (int)(recoveredValue125));
                              java.lang.String recoveredValue127 = recoveredValue126;
                              boolean recoveredValue128 = com.spire.presentation.packages.sprrbba.spr_u257B__u25A7_((java.lang.String)(recoveredValue126));
                              if (!((recoveredValue128 ? 1 : 0) == 0)) {
                                 try {
                                    com.spire.presentation.packages.sprvfja recoveredValue129 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                                    double recoveredValue130 = com.spire.presentation.packages.sprpkja.spr_u2476__u2446__uFEFF__u2014_((java.lang.String)(recoveredValue127), (com.spire.presentation.packages.sprcta)(recoveredValue129));
                                    double recoveredValue131 = recoveredValue130;
                                    boolean recoveredValue132 = com.spire.presentation.packages.sprrbba.spr_u203B__u322B__u20E1_((double)(arg1), (double)(recoveredValue131), (java.lang.String)(recoveredValue103));
                                    if (!((recoveredValue132 ? 1 : 0) == 0)) {
                                       java.lang.String recoveredValue133 = recoveredValue1[0];
                                       java.lang.String recoveredValue134 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue133), (double)(arg1), (boolean)(arg2));
                                       return (java.lang.String)(recoveredValue134);
                                    }
                                    java.lang.String recoveredValue135 = recoveredValue1[1];
                                    java.lang.String recoveredValue136 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue135), (double)(arg1), (boolean)(arg2));
                                    return (java.lang.String)(recoveredValue136);
                                 } catch (com.spire.presentation.packages.sprcqq recoveredValue137) {
                                    com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue137));
                                    int recoveredValue138 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                                    if (!(recoveredValue138 <= 0)) {
                                       java.lang.String recoveredValue139 = recoveredValue1[0];
                                       java.lang.String recoveredValue140 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue139), (double)(arg1), (boolean)(arg2));
                                       return (java.lang.String)(recoveredValue140);
                                    }
                                    int recoveredValue141 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                                    if (!(recoveredValue141 >= 0)) {
                                       java.lang.String recoveredValue142 = recoveredValue1[1];
                                       double recoveredValue143 = java.lang.Math.abs((double)(arg1));
                                       java.lang.String recoveredValue144 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue142), (double)(recoveredValue143), (boolean)(arg2));
                                       return (java.lang.String)(recoveredValue144);
                                    }
                                    int recoveredValue145 = recoveredValue1.length;
                                    if (!(recoveredValue145 >= 3)) {
                                       java.lang.String recoveredValue146 = recoveredValue1[0];
                                       java.lang.String recoveredValue147 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue146), (double)(arg1), (boolean)(arg2));
                                       return (java.lang.String)(recoveredValue147);
                                    }
                                    java.lang.String recoveredValue148 = recoveredValue1[2];
                                    java.lang.String recoveredValue149 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue148), (double)(arg1), (boolean)(arg2));
                                    return (java.lang.String)(recoveredValue149);
                                 }
                              }
                              int recoveredValue150 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                              if (!(recoveredValue150 <= 0)) {
                                 java.lang.String recoveredValue151 = recoveredValue1[0];
                                 java.lang.String recoveredValue152 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue151), (double)(arg1), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue152);
                              }
                              int recoveredValue153 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                              if (!(recoveredValue153 >= 0)) {
                                 java.lang.String recoveredValue154 = recoveredValue1[1];
                                 double recoveredValue155 = java.lang.Math.abs((double)(arg1));
                                 java.lang.String recoveredValue156 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue154), (double)(recoveredValue155), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue156);
                              }
                              int recoveredValue157 = recoveredValue1.length;
                              if (!(recoveredValue157 >= 3)) {
                                 java.lang.String recoveredValue158 = recoveredValue1[0];
                                 java.lang.String recoveredValue159 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue158), (double)(arg1), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue159);
                              }
                              java.lang.String recoveredValue160 = recoveredValue1[2];
                              java.lang.String recoveredValue161 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue160), (double)(arg1), (boolean)(arg2));
                              return (java.lang.String)(recoveredValue161);
                           }
                           }
                           default: {
                           java.lang.String recoveredValue162 = "<";
                           java.lang.String recoveredValue163 = recoveredValue162;
                           if (recoveredValue163 == null) {
                              int recoveredValue164 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                              if (!(recoveredValue164 <= 0)) {
                                 java.lang.String recoveredValue165 = recoveredValue1[0];
                                 java.lang.String recoveredValue166 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue165), (double)(arg1), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue166);
                              }
                              int recoveredValue167 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                              if (!(recoveredValue167 >= 0)) {
                                 java.lang.String recoveredValue168 = recoveredValue1[1];
                                 double recoveredValue169 = java.lang.Math.abs((double)(arg1));
                                 java.lang.String recoveredValue170 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue168), (double)(recoveredValue169), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue170);
                              }
                              int recoveredValue171 = recoveredValue1.length;
                              if (!(recoveredValue171 >= 3)) {
                                 java.lang.String recoveredValue172 = recoveredValue1[0];
                                 java.lang.String recoveredValue173 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue172), (double)(arg1), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue173);
                              }
                              java.lang.String recoveredValue174 = recoveredValue1[2];
                              java.lang.String recoveredValue175 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue174), (double)(arg1), (boolean)(arg2));
                              return (java.lang.String)(recoveredValue175);
                           } else {
                              int recoveredValue176 = ((java.lang.String)(arg0)).indexOf((int)(93));
                              int recoveredValue177 = recoveredValue176;
                              int recoveredValue178 = ((java.lang.String)(recoveredValue163)).length();
                              int recoveredValue179 = (recoveredValue178 + 1);
                              int recoveredValue180 = ((java.lang.String)(recoveredValue163)).length();
                              int recoveredValue181 = (recoveredValue180 + 1);
                              int recoveredValue182 = ((java.lang.String)(recoveredValue163)).length();
                              int recoveredValue183 = (recoveredValue182 + 1);
                              int recoveredValue184 = (recoveredValue177 - recoveredValue183);
                              int recoveredValue185 = (recoveredValue181 + recoveredValue184);
                              java.lang.String recoveredValue186 = ((java.lang.String)(arg0)).substring((int)(recoveredValue179), (int)(recoveredValue185));
                              java.lang.String recoveredValue187 = recoveredValue186;
                              boolean recoveredValue188 = com.spire.presentation.packages.sprrbba.spr_u257B__u25A7_((java.lang.String)(recoveredValue186));
                              if (!((recoveredValue188 ? 1 : 0) == 0)) {
                                 try {
                                    com.spire.presentation.packages.sprvfja recoveredValue189 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                                    double recoveredValue190 = com.spire.presentation.packages.sprpkja.spr_u2476__u2446__uFEFF__u2014_((java.lang.String)(recoveredValue187), (com.spire.presentation.packages.sprcta)(recoveredValue189));
                                    double recoveredValue191 = recoveredValue190;
                                    boolean recoveredValue192 = com.spire.presentation.packages.sprrbba.spr_u203B__u322B__u20E1_((double)(arg1), (double)(recoveredValue191), (java.lang.String)(recoveredValue163));
                                    if (!((recoveredValue192 ? 1 : 0) == 0)) {
                                       java.lang.String recoveredValue193 = recoveredValue1[0];
                                       java.lang.String recoveredValue194 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue193), (double)(arg1), (boolean)(arg2));
                                       return (java.lang.String)(recoveredValue194);
                                    }
                                    java.lang.String recoveredValue195 = recoveredValue1[1];
                                    java.lang.String recoveredValue196 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue195), (double)(arg1), (boolean)(arg2));
                                    return (java.lang.String)(recoveredValue196);
                                 } catch (com.spire.presentation.packages.sprcqq recoveredValue197) {
                                    com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue197));
                                    int recoveredValue198 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                                    if (!(recoveredValue198 <= 0)) {
                                       java.lang.String recoveredValue199 = recoveredValue1[0];
                                       java.lang.String recoveredValue200 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue199), (double)(arg1), (boolean)(arg2));
                                       return (java.lang.String)(recoveredValue200);
                                    }
                                    int recoveredValue201 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                                    if (!(recoveredValue201 >= 0)) {
                                       java.lang.String recoveredValue202 = recoveredValue1[1];
                                       double recoveredValue203 = java.lang.Math.abs((double)(arg1));
                                       java.lang.String recoveredValue204 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue202), (double)(recoveredValue203), (boolean)(arg2));
                                       return (java.lang.String)(recoveredValue204);
                                    }
                                    int recoveredValue205 = recoveredValue1.length;
                                    if (!(recoveredValue205 >= 3)) {
                                       java.lang.String recoveredValue206 = recoveredValue1[0];
                                       java.lang.String recoveredValue207 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue206), (double)(arg1), (boolean)(arg2));
                                       return (java.lang.String)(recoveredValue207);
                                    }
                                    java.lang.String recoveredValue208 = recoveredValue1[2];
                                    java.lang.String recoveredValue209 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue208), (double)(arg1), (boolean)(arg2));
                                    return (java.lang.String)(recoveredValue209);
                                 }
                              }
                              int recoveredValue210 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                              if (!(recoveredValue210 <= 0)) {
                                 java.lang.String recoveredValue211 = recoveredValue1[0];
                                 java.lang.String recoveredValue212 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue211), (double)(arg1), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue212);
                              }
                              int recoveredValue213 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                              if (!(recoveredValue213 >= 0)) {
                                 java.lang.String recoveredValue214 = recoveredValue1[1];
                                 double recoveredValue215 = java.lang.Math.abs((double)(arg1));
                                 java.lang.String recoveredValue216 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue214), (double)(recoveredValue215), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue216);
                              }
                              int recoveredValue217 = recoveredValue1.length;
                              if (!(recoveredValue217 >= 3)) {
                                 java.lang.String recoveredValue218 = recoveredValue1[0];
                                 java.lang.String recoveredValue219 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue218), (double)(arg1), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue219);
                              }
                              java.lang.String recoveredValue220 = recoveredValue1[2];
                              java.lang.String recoveredValue221 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue220), (double)(arg1), (boolean)(arg2));
                              return (java.lang.String)(recoveredValue221);
                           }
                           }
                        }
                     }
                  }
               } else {
                  char recoveredValue222 = ((java.lang.String)(arg0)).charAt((int)(2));
                  switch (recoveredValue222) {
                     case 61: {
                     java.lang.String recoveredValue223 = "2(";
                     java.lang.Object recoveredValue224 = (java.lang.Object)((java.lang.Object)(recoveredValue30));
                     java.lang.String recoveredValue225 = (java.lang.String)(recoveredValue223);
                     looprecoveredValue226: while (true) {
                        if (0 != 0) {
                           java.lang.Object recoveredValue227 = (java.lang.Object)((java.lang.Object)(recoveredValue224));
                           java.lang.String recoveredValue228 = (java.lang.String)(recoveredValue225);
                           recoveredValue224 = recoveredValue227;
                           recoveredValue225 = recoveredValue228;
                           continue looprecoveredValue226;
                        } else {
                           java.lang.String recoveredValue229 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue225));
                           java.lang.String recoveredValue230 = recoveredValue229;
                           if (recoveredValue229 == null) {
                              int recoveredValue231 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                              if (!(recoveredValue231 <= 0)) {
                                 java.lang.String recoveredValue232 = recoveredValue1[0];
                                 java.lang.String recoveredValue233 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue232), (double)(arg1), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue233);
                              }
                              int recoveredValue234 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                              if (!(recoveredValue234 >= 0)) {
                                 java.lang.String recoveredValue235 = recoveredValue1[1];
                                 double recoveredValue236 = java.lang.Math.abs((double)(arg1));
                                 java.lang.String recoveredValue237 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue235), (double)(recoveredValue236), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue237);
                              }
                              int recoveredValue238 = recoveredValue1.length;
                              if (!(recoveredValue238 >= 3)) {
                                 java.lang.String recoveredValue239 = recoveredValue1[0];
                                 java.lang.String recoveredValue240 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue239), (double)(arg1), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue240);
                              }
                              java.lang.String recoveredValue241 = recoveredValue1[2];
                              java.lang.String recoveredValue242 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue241), (double)(arg1), (boolean)(arg2));
                              return (java.lang.String)(recoveredValue242);
                           } else {
                              int recoveredValue243 = ((java.lang.String)(arg0)).indexOf((int)(93));
                              int recoveredValue244 = recoveredValue243;
                              int recoveredValue245 = ((java.lang.String)(recoveredValue230)).length();
                              int recoveredValue246 = (recoveredValue245 + 1);
                              int recoveredValue247 = ((java.lang.String)(recoveredValue230)).length();
                              int recoveredValue248 = (recoveredValue247 + 1);
                              int recoveredValue249 = ((java.lang.String)(recoveredValue230)).length();
                              int recoveredValue250 = (recoveredValue249 + 1);
                              int recoveredValue251 = (recoveredValue244 - recoveredValue250);
                              int recoveredValue252 = (recoveredValue248 + recoveredValue251);
                              java.lang.String recoveredValue253 = ((java.lang.String)(arg0)).substring((int)(recoveredValue246), (int)(recoveredValue252));
                              java.lang.String recoveredValue254 = recoveredValue253;
                              boolean recoveredValue255 = com.spire.presentation.packages.sprrbba.spr_u257B__u25A7_((java.lang.String)(recoveredValue253));
                              if (!((recoveredValue255 ? 1 : 0) == 0)) {
                                 try {
                                    com.spire.presentation.packages.sprvfja recoveredValue256 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                                    double recoveredValue257 = com.spire.presentation.packages.sprpkja.spr_u2476__u2446__uFEFF__u2014_((java.lang.String)(recoveredValue254), (com.spire.presentation.packages.sprcta)(recoveredValue256));
                                    double recoveredValue258 = recoveredValue257;
                                    boolean recoveredValue259 = com.spire.presentation.packages.sprrbba.spr_u203B__u322B__u20E1_((double)(arg1), (double)(recoveredValue258), (java.lang.String)(recoveredValue230));
                                    if (!((recoveredValue259 ? 1 : 0) == 0)) {
                                       java.lang.String recoveredValue260 = recoveredValue1[0];
                                       java.lang.String recoveredValue261 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue260), (double)(arg1), (boolean)(arg2));
                                       return (java.lang.String)(recoveredValue261);
                                    }
                                    java.lang.String recoveredValue262 = recoveredValue1[1];
                                    java.lang.String recoveredValue263 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue262), (double)(arg1), (boolean)(arg2));
                                    return (java.lang.String)(recoveredValue263);
                                 } catch (com.spire.presentation.packages.sprcqq recoveredValue264) {
                                    com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue264));
                                    int recoveredValue265 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                                    if (!(recoveredValue265 <= 0)) {
                                       java.lang.String recoveredValue266 = recoveredValue1[0];
                                       java.lang.String recoveredValue267 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue266), (double)(arg1), (boolean)(arg2));
                                       return (java.lang.String)(recoveredValue267);
                                    }
                                    int recoveredValue268 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                                    if (!(recoveredValue268 >= 0)) {
                                       java.lang.String recoveredValue269 = recoveredValue1[1];
                                       double recoveredValue270 = java.lang.Math.abs((double)(arg1));
                                       java.lang.String recoveredValue271 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue269), (double)(recoveredValue270), (boolean)(arg2));
                                       return (java.lang.String)(recoveredValue271);
                                    }
                                    int recoveredValue272 = recoveredValue1.length;
                                    if (!(recoveredValue272 >= 3)) {
                                       java.lang.String recoveredValue273 = recoveredValue1[0];
                                       java.lang.String recoveredValue274 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue273), (double)(arg1), (boolean)(arg2));
                                       return (java.lang.String)(recoveredValue274);
                                    }
                                    java.lang.String recoveredValue275 = recoveredValue1[2];
                                    java.lang.String recoveredValue276 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue275), (double)(arg1), (boolean)(arg2));
                                    return (java.lang.String)(recoveredValue276);
                                 }
                              }
                              int recoveredValue277 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                              if (!(recoveredValue277 <= 0)) {
                                 java.lang.String recoveredValue278 = recoveredValue1[0];
                                 java.lang.String recoveredValue279 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue278), (double)(arg1), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue279);
                              }
                              int recoveredValue280 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                              if (!(recoveredValue280 >= 0)) {
                                 java.lang.String recoveredValue281 = recoveredValue1[1];
                                 double recoveredValue282 = java.lang.Math.abs((double)(arg1));
                                 java.lang.String recoveredValue283 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue281), (double)(recoveredValue282), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue283);
                              }
                              int recoveredValue284 = recoveredValue1.length;
                              if (!(recoveredValue284 >= 3)) {
                                 java.lang.String recoveredValue285 = recoveredValue1[0];
                                 java.lang.String recoveredValue286 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue285), (double)(arg1), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue286);
                              }
                              java.lang.String recoveredValue287 = recoveredValue1[2];
                              java.lang.String recoveredValue288 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue287), (double)(arg1), (boolean)(arg2));
                              return (java.lang.String)(recoveredValue288);
                           }
                        }
                     }
                     }
                     case 62: {
                     java.lang.String recoveredValue289 = ">";
                     java.lang.String recoveredValue290 = recoveredValue289;
                     if (recoveredValue289 == null) {
                        int recoveredValue291 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                        if (!(recoveredValue291 <= 0)) {
                           java.lang.String recoveredValue292 = recoveredValue1[0];
                           java.lang.String recoveredValue293 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue292), (double)(arg1), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue293);
                        }
                        int recoveredValue294 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                        if (!(recoveredValue294 >= 0)) {
                           java.lang.String recoveredValue295 = recoveredValue1[1];
                           double recoveredValue296 = java.lang.Math.abs((double)(arg1));
                           java.lang.String recoveredValue297 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue295), (double)(recoveredValue296), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue297);
                        }
                        int recoveredValue298 = recoveredValue1.length;
                        if (!(recoveredValue298 >= 3)) {
                           java.lang.String recoveredValue299 = recoveredValue1[0];
                           java.lang.String recoveredValue300 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue299), (double)(arg1), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue300);
                        }
                        java.lang.String recoveredValue301 = recoveredValue1[2];
                        java.lang.String recoveredValue302 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue301), (double)(arg1), (boolean)(arg2));
                        return (java.lang.String)(recoveredValue302);
                     } else {
                        int recoveredValue303 = ((java.lang.String)(arg0)).indexOf((int)(93));
                        int recoveredValue304 = recoveredValue303;
                        int recoveredValue305 = ((java.lang.String)(recoveredValue290)).length();
                        int recoveredValue306 = (recoveredValue305 + 1);
                        int recoveredValue307 = ((java.lang.String)(recoveredValue290)).length();
                        int recoveredValue308 = (recoveredValue307 + 1);
                        int recoveredValue309 = ((java.lang.String)(recoveredValue290)).length();
                        int recoveredValue310 = (recoveredValue309 + 1);
                        int recoveredValue311 = (recoveredValue304 - recoveredValue310);
                        int recoveredValue312 = (recoveredValue308 + recoveredValue311);
                        java.lang.String recoveredValue313 = ((java.lang.String)(arg0)).substring((int)(recoveredValue306), (int)(recoveredValue312));
                        java.lang.String recoveredValue314 = recoveredValue313;
                        boolean recoveredValue315 = com.spire.presentation.packages.sprrbba.spr_u257B__u25A7_((java.lang.String)(recoveredValue313));
                        if (!((recoveredValue315 ? 1 : 0) == 0)) {
                           try {
                              com.spire.presentation.packages.sprvfja recoveredValue316 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                              double recoveredValue317 = com.spire.presentation.packages.sprpkja.spr_u2476__u2446__uFEFF__u2014_((java.lang.String)(recoveredValue314), (com.spire.presentation.packages.sprcta)(recoveredValue316));
                              double recoveredValue318 = recoveredValue317;
                              boolean recoveredValue319 = com.spire.presentation.packages.sprrbba.spr_u203B__u322B__u20E1_((double)(arg1), (double)(recoveredValue318), (java.lang.String)(recoveredValue290));
                              if (!((recoveredValue319 ? 1 : 0) == 0)) {
                                 java.lang.String recoveredValue320 = recoveredValue1[0];
                                 java.lang.String recoveredValue321 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue320), (double)(arg1), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue321);
                              }
                              java.lang.String recoveredValue322 = recoveredValue1[1];
                              java.lang.String recoveredValue323 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue322), (double)(arg1), (boolean)(arg2));
                              return (java.lang.String)(recoveredValue323);
                           } catch (com.spire.presentation.packages.sprcqq recoveredValue324) {
                              com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue324));
                              int recoveredValue325 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                              if (!(recoveredValue325 <= 0)) {
                                 java.lang.String recoveredValue326 = recoveredValue1[0];
                                 java.lang.String recoveredValue327 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue326), (double)(arg1), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue327);
                              }
                              int recoveredValue328 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                              if (!(recoveredValue328 >= 0)) {
                                 java.lang.String recoveredValue329 = recoveredValue1[1];
                                 double recoveredValue330 = java.lang.Math.abs((double)(arg1));
                                 java.lang.String recoveredValue331 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue329), (double)(recoveredValue330), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue331);
                              }
                              int recoveredValue332 = recoveredValue1.length;
                              if (!(recoveredValue332 >= 3)) {
                                 java.lang.String recoveredValue333 = recoveredValue1[0];
                                 java.lang.String recoveredValue334 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue333), (double)(arg1), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue334);
                              }
                              java.lang.String recoveredValue335 = recoveredValue1[2];
                              java.lang.String recoveredValue336 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue335), (double)(arg1), (boolean)(arg2));
                              return (java.lang.String)(recoveredValue336);
                           }
                        }
                        int recoveredValue337 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                        if (!(recoveredValue337 <= 0)) {
                           java.lang.String recoveredValue338 = recoveredValue1[0];
                           java.lang.String recoveredValue339 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue338), (double)(arg1), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue339);
                        }
                        int recoveredValue340 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                        if (!(recoveredValue340 >= 0)) {
                           java.lang.String recoveredValue341 = recoveredValue1[1];
                           double recoveredValue342 = java.lang.Math.abs((double)(arg1));
                           java.lang.String recoveredValue343 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue341), (double)(recoveredValue342), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue343);
                        }
                        int recoveredValue344 = recoveredValue1.length;
                        if (!(recoveredValue344 >= 3)) {
                           java.lang.String recoveredValue345 = recoveredValue1[0];
                           java.lang.String recoveredValue346 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue345), (double)(arg1), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue346);
                        }
                        java.lang.String recoveredValue347 = recoveredValue1[2];
                        java.lang.String recoveredValue348 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue347), (double)(arg1), (boolean)(arg2));
                        return (java.lang.String)(recoveredValue348);
                     }
                     }
                     default: {
                     java.lang.String recoveredValue349 = "<";
                     java.lang.String recoveredValue350 = recoveredValue349;
                     if (recoveredValue350 == null) {
                        int recoveredValue351 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                        if (!(recoveredValue351 <= 0)) {
                           java.lang.String recoveredValue352 = recoveredValue1[0];
                           java.lang.String recoveredValue353 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue352), (double)(arg1), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue353);
                        }
                        int recoveredValue354 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                        if (!(recoveredValue354 >= 0)) {
                           java.lang.String recoveredValue355 = recoveredValue1[1];
                           double recoveredValue356 = java.lang.Math.abs((double)(arg1));
                           java.lang.String recoveredValue357 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue355), (double)(recoveredValue356), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue357);
                        }
                        int recoveredValue358 = recoveredValue1.length;
                        if (!(recoveredValue358 >= 3)) {
                           java.lang.String recoveredValue359 = recoveredValue1[0];
                           java.lang.String recoveredValue360 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue359), (double)(arg1), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue360);
                        }
                        java.lang.String recoveredValue361 = recoveredValue1[2];
                        java.lang.String recoveredValue362 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue361), (double)(arg1), (boolean)(arg2));
                        return (java.lang.String)(recoveredValue362);
                     } else {
                        int recoveredValue363 = ((java.lang.String)(arg0)).indexOf((int)(93));
                        int recoveredValue364 = recoveredValue363;
                        int recoveredValue365 = ((java.lang.String)(recoveredValue350)).length();
                        int recoveredValue366 = (recoveredValue365 + 1);
                        int recoveredValue367 = ((java.lang.String)(recoveredValue350)).length();
                        int recoveredValue368 = (recoveredValue367 + 1);
                        int recoveredValue369 = ((java.lang.String)(recoveredValue350)).length();
                        int recoveredValue370 = (recoveredValue369 + 1);
                        int recoveredValue371 = (recoveredValue364 - recoveredValue370);
                        int recoveredValue372 = (recoveredValue368 + recoveredValue371);
                        java.lang.String recoveredValue373 = ((java.lang.String)(arg0)).substring((int)(recoveredValue366), (int)(recoveredValue372));
                        java.lang.String recoveredValue374 = recoveredValue373;
                        boolean recoveredValue375 = com.spire.presentation.packages.sprrbba.spr_u257B__u25A7_((java.lang.String)(recoveredValue373));
                        if (!((recoveredValue375 ? 1 : 0) == 0)) {
                           try {
                              com.spire.presentation.packages.sprvfja recoveredValue376 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                              double recoveredValue377 = com.spire.presentation.packages.sprpkja.spr_u2476__u2446__uFEFF__u2014_((java.lang.String)(recoveredValue374), (com.spire.presentation.packages.sprcta)(recoveredValue376));
                              double recoveredValue378 = recoveredValue377;
                              boolean recoveredValue379 = com.spire.presentation.packages.sprrbba.spr_u203B__u322B__u20E1_((double)(arg1), (double)(recoveredValue378), (java.lang.String)(recoveredValue350));
                              if (!((recoveredValue379 ? 1 : 0) == 0)) {
                                 java.lang.String recoveredValue380 = recoveredValue1[0];
                                 java.lang.String recoveredValue381 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue380), (double)(arg1), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue381);
                              }
                              java.lang.String recoveredValue382 = recoveredValue1[1];
                              java.lang.String recoveredValue383 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue382), (double)(arg1), (boolean)(arg2));
                              return (java.lang.String)(recoveredValue383);
                           } catch (com.spire.presentation.packages.sprcqq recoveredValue384) {
                              com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue384));
                              int recoveredValue385 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                              if (!(recoveredValue385 <= 0)) {
                                 java.lang.String recoveredValue386 = recoveredValue1[0];
                                 java.lang.String recoveredValue387 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue386), (double)(arg1), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue387);
                              }
                              int recoveredValue388 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                              if (!(recoveredValue388 >= 0)) {
                                 java.lang.String recoveredValue389 = recoveredValue1[1];
                                 double recoveredValue390 = java.lang.Math.abs((double)(arg1));
                                 java.lang.String recoveredValue391 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue389), (double)(recoveredValue390), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue391);
                              }
                              int recoveredValue392 = recoveredValue1.length;
                              if (!(recoveredValue392 >= 3)) {
                                 java.lang.String recoveredValue393 = recoveredValue1[0];
                                 java.lang.String recoveredValue394 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue393), (double)(arg1), (boolean)(arg2));
                                 return (java.lang.String)(recoveredValue394);
                              }
                              java.lang.String recoveredValue395 = recoveredValue1[2];
                              java.lang.String recoveredValue396 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue395), (double)(arg1), (boolean)(arg2));
                              return (java.lang.String)(recoveredValue396);
                           }
                        }
                        int recoveredValue397 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                        if (!(recoveredValue397 <= 0)) {
                           java.lang.String recoveredValue398 = recoveredValue1[0];
                           java.lang.String recoveredValue399 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue398), (double)(arg1), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue399);
                        }
                        int recoveredValue400 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                        if (!(recoveredValue400 >= 0)) {
                           java.lang.String recoveredValue401 = recoveredValue1[1];
                           double recoveredValue402 = java.lang.Math.abs((double)(arg1));
                           java.lang.String recoveredValue403 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue401), (double)(recoveredValue402), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue403);
                        }
                        int recoveredValue404 = recoveredValue1.length;
                        if (!(recoveredValue404 >= 3)) {
                           java.lang.String recoveredValue405 = recoveredValue1[0];
                           java.lang.String recoveredValue406 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue405), (double)(arg1), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue406);
                        }
                        java.lang.String recoveredValue407 = recoveredValue1[2];
                        java.lang.String recoveredValue408 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue407), (double)(arg1), (boolean)(arg2));
                        return (java.lang.String)(recoveredValue408);
                     }
                     }
                  }
               }
               }
               case 61: {
               java.lang.String recoveredValue409 = "=";
               java.lang.String recoveredValue410 = recoveredValue409;
               if (recoveredValue409 == null) {
                  int recoveredValue411 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                  if (!(recoveredValue411 <= 0)) {
                     java.lang.String recoveredValue412 = recoveredValue1[0];
                     java.lang.String recoveredValue413 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue412), (double)(arg1), (boolean)(arg2));
                     return (java.lang.String)(recoveredValue413);
                  }
                  int recoveredValue414 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                  if (!(recoveredValue414 >= 0)) {
                     java.lang.String recoveredValue415 = recoveredValue1[1];
                     double recoveredValue416 = java.lang.Math.abs((double)(arg1));
                     java.lang.String recoveredValue417 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue415), (double)(recoveredValue416), (boolean)(arg2));
                     return (java.lang.String)(recoveredValue417);
                  }
                  int recoveredValue418 = recoveredValue1.length;
                  if (!(recoveredValue418 >= 3)) {
                     java.lang.String recoveredValue419 = recoveredValue1[0];
                     java.lang.String recoveredValue420 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue419), (double)(arg1), (boolean)(arg2));
                     return (java.lang.String)(recoveredValue420);
                  }
                  java.lang.String recoveredValue421 = recoveredValue1[2];
                  java.lang.String recoveredValue422 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue421), (double)(arg1), (boolean)(arg2));
                  return (java.lang.String)(recoveredValue422);
               } else {
                  int recoveredValue423 = ((java.lang.String)(arg0)).indexOf((int)(93));
                  int recoveredValue424 = recoveredValue423;
                  int recoveredValue425 = ((java.lang.String)(recoveredValue410)).length();
                  int recoveredValue426 = (recoveredValue425 + 1);
                  int recoveredValue427 = ((java.lang.String)(recoveredValue410)).length();
                  int recoveredValue428 = (recoveredValue427 + 1);
                  int recoveredValue429 = ((java.lang.String)(recoveredValue410)).length();
                  int recoveredValue430 = (recoveredValue429 + 1);
                  int recoveredValue431 = (recoveredValue424 - recoveredValue430);
                  int recoveredValue432 = (recoveredValue428 + recoveredValue431);
                  java.lang.String recoveredValue433 = ((java.lang.String)(arg0)).substring((int)(recoveredValue426), (int)(recoveredValue432));
                  java.lang.String recoveredValue434 = recoveredValue433;
                  boolean recoveredValue435 = com.spire.presentation.packages.sprrbba.spr_u257B__u25A7_((java.lang.String)(recoveredValue433));
                  if (!((recoveredValue435 ? 1 : 0) == 0)) {
                     try {
                        com.spire.presentation.packages.sprvfja recoveredValue436 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                        double recoveredValue437 = com.spire.presentation.packages.sprpkja.spr_u2476__u2446__uFEFF__u2014_((java.lang.String)(recoveredValue434), (com.spire.presentation.packages.sprcta)(recoveredValue436));
                        double recoveredValue438 = recoveredValue437;
                        boolean recoveredValue439 = com.spire.presentation.packages.sprrbba.spr_u203B__u322B__u20E1_((double)(arg1), (double)(recoveredValue438), (java.lang.String)(recoveredValue410));
                        if (!((recoveredValue439 ? 1 : 0) == 0)) {
                           java.lang.String recoveredValue440 = recoveredValue1[0];
                           java.lang.String recoveredValue441 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue440), (double)(arg1), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue441);
                        }
                        java.lang.String recoveredValue442 = recoveredValue1[1];
                        java.lang.String recoveredValue443 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue442), (double)(arg1), (boolean)(arg2));
                        return (java.lang.String)(recoveredValue443);
                     } catch (com.spire.presentation.packages.sprcqq recoveredValue444) {
                        com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue444));
                        int recoveredValue445 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                        if (!(recoveredValue445 <= 0)) {
                           java.lang.String recoveredValue446 = recoveredValue1[0];
                           java.lang.String recoveredValue447 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue446), (double)(arg1), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue447);
                        }
                        int recoveredValue448 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                        if (!(recoveredValue448 >= 0)) {
                           java.lang.String recoveredValue449 = recoveredValue1[1];
                           double recoveredValue450 = java.lang.Math.abs((double)(arg1));
                           java.lang.String recoveredValue451 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue449), (double)(recoveredValue450), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue451);
                        }
                        int recoveredValue452 = recoveredValue1.length;
                        if (!(recoveredValue452 >= 3)) {
                           java.lang.String recoveredValue453 = recoveredValue1[0];
                           java.lang.String recoveredValue454 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue453), (double)(arg1), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue454);
                        }
                        java.lang.String recoveredValue455 = recoveredValue1[2];
                        java.lang.String recoveredValue456 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue455), (double)(arg1), (boolean)(arg2));
                        return (java.lang.String)(recoveredValue456);
                     }
                  }
                  int recoveredValue457 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                  if (!(recoveredValue457 <= 0)) {
                     java.lang.String recoveredValue458 = recoveredValue1[0];
                     java.lang.String recoveredValue459 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue458), (double)(arg1), (boolean)(arg2));
                     return (java.lang.String)(recoveredValue459);
                  }
                  int recoveredValue460 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                  if (!(recoveredValue460 >= 0)) {
                     java.lang.String recoveredValue461 = recoveredValue1[1];
                     double recoveredValue462 = java.lang.Math.abs((double)(arg1));
                     java.lang.String recoveredValue463 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue461), (double)(recoveredValue462), (boolean)(arg2));
                     return (java.lang.String)(recoveredValue463);
                  }
                  int recoveredValue464 = recoveredValue1.length;
                  if (!(recoveredValue464 >= 3)) {
                     java.lang.String recoveredValue465 = recoveredValue1[0];
                     java.lang.String recoveredValue466 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue465), (double)(arg1), (boolean)(arg2));
                     return (java.lang.String)(recoveredValue466);
                  }
                  java.lang.String recoveredValue467 = recoveredValue1[2];
                  java.lang.String recoveredValue468 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue467), (double)(arg1), (boolean)(arg2));
                  return (java.lang.String)(recoveredValue468);
               }
               }
               case 62: {
               char recoveredValue469 = ((java.lang.String)(arg0)).charAt((int)(2));
               java.lang.String recoveredValue478;
               java.lang.String recoveredValue479;
               joinrecoveredValue470: {
         if (recoveredValue469 != 61) {
                  java.lang.String recoveredValue471 = ">";
                  java.lang.String recoveredValue472 = recoveredValue471;
                  recoveredValue478 = (java.lang.String)(recoveredValue472);
         recoveredValue479 = (java.lang.String)(recoveredValue471);
                  break joinrecoveredValue470;
               } else {
                  java.lang.String recoveredValue474 = "\u00139";
                  java.lang.String recoveredValue475 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue474));
                  java.lang.String recoveredValue476 = recoveredValue475;
                  recoveredValue478 = (java.lang.String)(recoveredValue476);
         recoveredValue479 = (java.lang.String)(recoveredValue475);
                  break joinrecoveredValue470;
               }
               }
               if (recoveredValue479 == null) {
                  int recoveredValue480 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                  if (!(recoveredValue480 <= 0)) {
                     java.lang.String recoveredValue481 = recoveredValue1[0];
                     java.lang.String recoveredValue482 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue481), (double)(arg1), (boolean)(arg2));
                     return (java.lang.String)(recoveredValue482);
                  }
                  int recoveredValue483 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                  if (!(recoveredValue483 >= 0)) {
                     java.lang.String recoveredValue484 = recoveredValue1[1];
                     double recoveredValue485 = java.lang.Math.abs((double)(arg1));
                     java.lang.String recoveredValue486 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue484), (double)(recoveredValue485), (boolean)(arg2));
                     return (java.lang.String)(recoveredValue486);
                  }
                  int recoveredValue487 = recoveredValue1.length;
                  if (!(recoveredValue487 >= 3)) {
                     java.lang.String recoveredValue488 = recoveredValue1[0];
                     java.lang.String recoveredValue489 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue488), (double)(arg1), (boolean)(arg2));
                     return (java.lang.String)(recoveredValue489);
                  }
                  java.lang.String recoveredValue490 = recoveredValue1[2];
                  java.lang.String recoveredValue491 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue490), (double)(arg1), (boolean)(arg2));
                  return (java.lang.String)(recoveredValue491);
               } else {
                  int recoveredValue492 = ((java.lang.String)(arg0)).indexOf((int)(93));
                  int recoveredValue493 = recoveredValue492;
                  int recoveredValue494 = ((java.lang.String)(recoveredValue478)).length();
                  int recoveredValue495 = (recoveredValue494 + 1);
                  int recoveredValue496 = ((java.lang.String)(recoveredValue478)).length();
                  int recoveredValue497 = (recoveredValue496 + 1);
                  int recoveredValue498 = ((java.lang.String)(recoveredValue478)).length();
                  int recoveredValue499 = (recoveredValue498 + 1);
                  int recoveredValue500 = (recoveredValue493 - recoveredValue499);
                  int recoveredValue501 = (recoveredValue497 + recoveredValue500);
                  java.lang.String recoveredValue502 = ((java.lang.String)(arg0)).substring((int)(recoveredValue495), (int)(recoveredValue501));
                  java.lang.String recoveredValue503 = recoveredValue502;
                  boolean recoveredValue504 = com.spire.presentation.packages.sprrbba.spr_u257B__u25A7_((java.lang.String)(recoveredValue502));
                  if (!((recoveredValue504 ? 1 : 0) == 0)) {
                     try {
                        com.spire.presentation.packages.sprvfja recoveredValue505 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                        double recoveredValue506 = com.spire.presentation.packages.sprpkja.spr_u2476__u2446__uFEFF__u2014_((java.lang.String)(recoveredValue503), (com.spire.presentation.packages.sprcta)(recoveredValue505));
                        double recoveredValue507 = recoveredValue506;
                        boolean recoveredValue508 = com.spire.presentation.packages.sprrbba.spr_u203B__u322B__u20E1_((double)(arg1), (double)(recoveredValue507), (java.lang.String)(recoveredValue478));
                        if (!((recoveredValue508 ? 1 : 0) == 0)) {
                           java.lang.String recoveredValue509 = recoveredValue1[0];
                           java.lang.String recoveredValue510 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue509), (double)(arg1), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue510);
                        }
                        java.lang.String recoveredValue511 = recoveredValue1[1];
                        java.lang.String recoveredValue512 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue511), (double)(arg1), (boolean)(arg2));
                        return (java.lang.String)(recoveredValue512);
                     } catch (com.spire.presentation.packages.sprcqq recoveredValue513) {
                        com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue513));
                        int recoveredValue514 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                        if (!(recoveredValue514 <= 0)) {
                           java.lang.String recoveredValue515 = recoveredValue1[0];
                           java.lang.String recoveredValue516 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue515), (double)(arg1), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue516);
                        }
                        int recoveredValue517 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                        if (!(recoveredValue517 >= 0)) {
                           java.lang.String recoveredValue518 = recoveredValue1[1];
                           double recoveredValue519 = java.lang.Math.abs((double)(arg1));
                           java.lang.String recoveredValue520 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue518), (double)(recoveredValue519), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue520);
                        }
                        int recoveredValue521 = recoveredValue1.length;
                        if (!(recoveredValue521 >= 3)) {
                           java.lang.String recoveredValue522 = recoveredValue1[0];
                           java.lang.String recoveredValue523 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue522), (double)(arg1), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue523);
                        }
                        java.lang.String recoveredValue524 = recoveredValue1[2];
                        java.lang.String recoveredValue525 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue524), (double)(arg1), (boolean)(arg2));
                        return (java.lang.String)(recoveredValue525);
                     }
                  }
                  int recoveredValue526 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                  if (!(recoveredValue526 <= 0)) {
                     java.lang.String recoveredValue527 = recoveredValue1[0];
                     java.lang.String recoveredValue528 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue527), (double)(arg1), (boolean)(arg2));
                     return (java.lang.String)(recoveredValue528);
                  }
                  int recoveredValue529 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                  if (!(recoveredValue529 >= 0)) {
                     java.lang.String recoveredValue530 = recoveredValue1[1];
                     double recoveredValue531 = java.lang.Math.abs((double)(arg1));
                     java.lang.String recoveredValue532 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue530), (double)(recoveredValue531), (boolean)(arg2));
                     return (java.lang.String)(recoveredValue532);
                  }
                  int recoveredValue533 = recoveredValue1.length;
                  if (!(recoveredValue533 >= 3)) {
                     java.lang.String recoveredValue534 = recoveredValue1[0];
                     java.lang.String recoveredValue535 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue534), (double)(arg1), (boolean)(arg2));
                     return (java.lang.String)(recoveredValue535);
                  }
                  java.lang.String recoveredValue536 = recoveredValue1[2];
                  java.lang.String recoveredValue537 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue536), (double)(arg1), (boolean)(arg2));
                  return (java.lang.String)(recoveredValue537);
               }
               }
               default: {
               if (recoveredValue30 == null) {
                  int recoveredValue538 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                  if (!(recoveredValue538 <= 0)) {
                     java.lang.String recoveredValue539 = recoveredValue1[0];
                     java.lang.String recoveredValue540 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue539), (double)(arg1), (boolean)(arg2));
                     return (java.lang.String)(recoveredValue540);
                  }
                  int recoveredValue541 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                  if (!(recoveredValue541 >= 0)) {
                     java.lang.String recoveredValue542 = recoveredValue1[1];
                     double recoveredValue543 = java.lang.Math.abs((double)(arg1));
                     java.lang.String recoveredValue544 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue542), (double)(recoveredValue543), (boolean)(arg2));
                     return (java.lang.String)(recoveredValue544);
                  }
                  int recoveredValue545 = recoveredValue1.length;
                  if (!(recoveredValue545 >= 3)) {
                     java.lang.String recoveredValue546 = recoveredValue1[0];
                     java.lang.String recoveredValue547 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue546), (double)(arg1), (boolean)(arg2));
                     return (java.lang.String)(recoveredValue547);
                  }
                  java.lang.String recoveredValue548 = recoveredValue1[2];
                  java.lang.String recoveredValue549 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue548), (double)(arg1), (boolean)(arg2));
                  return (java.lang.String)(recoveredValue549);
               } else {
                  int recoveredValue550 = ((java.lang.String)(arg0)).indexOf((int)(93));
                  int recoveredValue551 = recoveredValue550;
                  int recoveredValue552 = ((java.lang.String)(recoveredValue30)).length();
                  int recoveredValue553 = (recoveredValue552 + 1);
                  int recoveredValue554 = ((java.lang.String)(recoveredValue30)).length();
                  int recoveredValue555 = (recoveredValue554 + 1);
                  int recoveredValue556 = ((java.lang.String)(recoveredValue30)).length();
                  int recoveredValue557 = (recoveredValue556 + 1);
                  int recoveredValue558 = (recoveredValue551 - recoveredValue557);
                  int recoveredValue559 = (recoveredValue555 + recoveredValue558);
                  java.lang.String recoveredValue560 = ((java.lang.String)(arg0)).substring((int)(recoveredValue553), (int)(recoveredValue559));
                  java.lang.String recoveredValue561 = recoveredValue560;
                  boolean recoveredValue562 = com.spire.presentation.packages.sprrbba.spr_u257B__u25A7_((java.lang.String)(recoveredValue560));
                  if (!((recoveredValue562 ? 1 : 0) == 0)) {
                     try {
                        com.spire.presentation.packages.sprvfja recoveredValue563 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                        double recoveredValue564 = com.spire.presentation.packages.sprpkja.spr_u2476__u2446__uFEFF__u2014_((java.lang.String)(recoveredValue561), (com.spire.presentation.packages.sprcta)(recoveredValue563));
                        double recoveredValue565 = recoveredValue564;
                        boolean recoveredValue566 = com.spire.presentation.packages.sprrbba.spr_u203B__u322B__u20E1_((double)(arg1), (double)(recoveredValue565), (java.lang.String)((java.lang.String)(recoveredValue30)));
                        if (!((recoveredValue566 ? 1 : 0) == 0)) {
                           java.lang.String recoveredValue567 = recoveredValue1[0];
                           java.lang.String recoveredValue568 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue567), (double)(arg1), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue568);
                        }
                        java.lang.String recoveredValue569 = recoveredValue1[1];
                        java.lang.String recoveredValue570 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue569), (double)(arg1), (boolean)(arg2));
                        return (java.lang.String)(recoveredValue570);
                     } catch (com.spire.presentation.packages.sprcqq recoveredValue571) {
                        com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue571));
                        int recoveredValue572 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                        if (!(recoveredValue572 <= 0)) {
                           java.lang.String recoveredValue573 = recoveredValue1[0];
                           java.lang.String recoveredValue574 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue573), (double)(arg1), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue574);
                        }
                        int recoveredValue575 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                        if (!(recoveredValue575 >= 0)) {
                           java.lang.String recoveredValue576 = recoveredValue1[1];
                           double recoveredValue577 = java.lang.Math.abs((double)(arg1));
                           java.lang.String recoveredValue578 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue576), (double)(recoveredValue577), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue578);
                        }
                        int recoveredValue579 = recoveredValue1.length;
                        if (!(recoveredValue579 >= 3)) {
                           java.lang.String recoveredValue580 = recoveredValue1[0];
                           java.lang.String recoveredValue581 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue580), (double)(arg1), (boolean)(arg2));
                           return (java.lang.String)(recoveredValue581);
                        }
                        java.lang.String recoveredValue582 = recoveredValue1[2];
                        java.lang.String recoveredValue583 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue582), (double)(arg1), (boolean)(arg2));
                        return (java.lang.String)(recoveredValue583);
                     }
                  }
                  int recoveredValue584 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
                  if (!(recoveredValue584 <= 0)) {
                     java.lang.String recoveredValue585 = recoveredValue1[0];
                     java.lang.String recoveredValue586 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue585), (double)(arg1), (boolean)(arg2));
                     return (java.lang.String)(recoveredValue586);
                  }
                  int recoveredValue587 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                  if (!(recoveredValue587 >= 0)) {
                     java.lang.String recoveredValue588 = recoveredValue1[1];
                     double recoveredValue589 = java.lang.Math.abs((double)(arg1));
                     java.lang.String recoveredValue590 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue588), (double)(recoveredValue589), (boolean)(arg2));
                     return (java.lang.String)(recoveredValue590);
                  }
                  int recoveredValue591 = recoveredValue1.length;
                  if (!(recoveredValue591 >= 3)) {
                     java.lang.String recoveredValue592 = recoveredValue1[0];
                     java.lang.String recoveredValue593 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue592), (double)(arg1), (boolean)(arg2));
                     return (java.lang.String)(recoveredValue593);
                  }
                  java.lang.String recoveredValue594 = recoveredValue1[2];
                  java.lang.String recoveredValue595 = com.spire.presentation.packages.sprrbba.spr_u232D__u322B__u20E1_((java.lang.String)(recoveredValue594), (double)(arg1), (boolean)(arg2));
                  return (java.lang.String)(recoveredValue595);
               }
               }
            }
         }
      }
   }

   private static boolean spr_u203B__u322B__u20E1_(double arg0, double arg1, java.lang.String arg2) {
      com.spire.presentation.packages.sprusca recoveredValue0 = com.spire.presentation.packages.sprrbba.spr_u201D_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprusca)(recoveredValue0)).spr_u2327__u2157_((java.lang.String)(arg2));
      switch ((int)(recoveredValue1)) {
         case 0: {
         double recoveredValue2 = (double)(arg0);
         looprecoveredValue3: while (true) {
            if (!(0 != 0)) {
               boolean recoveredValue4 = com.spire.presentation.packages.sprrbba.spr_u215C__u322F__u20E0_((double)(recoveredValue2), (double)(arg1));
               if (!((recoveredValue4 ? 1 : 0) == 0)) {
                  return ((1 & 1) != 0);
               }
               double recoveredValue5 = (arg0 - arg1);
               double recoveredValue6 = java.lang.Math.abs((double)(recoveredValue5));
               int recoveredValue7 = (recoveredValue6 < 1e-16D ? -1 : recoveredValue6 == 1e-16D ? 0 : 1);
               if (!(recoveredValue7 > 0)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            }
            double recoveredValue8 = (double)(recoveredValue2);
            recoveredValue2 = recoveredValue8;
            continue looprecoveredValue3;
         }
         }
         case 1: {
         boolean recoveredValue9 = com.spire.presentation.packages.sprrbba.spr_u215C__u322F__u20E0_((double)(arg0), (double)(arg1));
         if (!((recoveredValue9 ? 1 : 0) == 0)) {
            return ((0 & 1) != 0);
         }
         int recoveredValue10 = (arg0 < arg1 ? -1 : arg0 == arg1 ? 0 : 1);
         if (!(recoveredValue10 >= 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
         }
         case 2: {
         boolean recoveredValue11 = com.spire.presentation.packages.sprrbba.spr_u215C__u322F__u20E0_((double)(arg0), (double)(arg1));
         if (!((recoveredValue11 ? 1 : 0) == 0)) {
            return ((0 & 1) != 0);
         }
         int recoveredValue12 = (arg0 > arg1 ? 1 : arg0 == arg1 ? 0 : -1);
         if (!(recoveredValue12 <= 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
         }
         case 3: {
         int recoveredValue13 = (arg0 < arg1 ? -1 : arg0 == arg1 ? 0 : 1);
         if (recoveredValue13 < 0) {
            return ((1 & 1) != 0);
         } else {
            double recoveredValue14 = (arg0 - arg1);
            double recoveredValue15 = java.lang.Math.abs((double)(recoveredValue14));
            int recoveredValue16 = (recoveredValue15 < 1e-16D ? -1 : recoveredValue15 == 1e-16D ? 0 : 1);
            if (!(recoveredValue16 > 0)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
         }
         case 4: {
         int recoveredValue17 = (arg0 > arg1 ? 1 : arg0 == arg1 ? 0 : -1);
         if (recoveredValue17 > 0) {
            return ((1 & 1) != 0);
         } else {
            double recoveredValue18 = (arg0 - arg1);
            double recoveredValue19 = java.lang.Math.abs((double)(recoveredValue18));
            int recoveredValue20 = (recoveredValue19 < 1e-16D ? -1 : recoveredValue19 == 1e-16D ? 0 : 1);
            if (!(recoveredValue20 > 0)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
         }
         case 5: {
         double recoveredValue21 = (arg0 - arg1);
         double recoveredValue22 = java.lang.Math.abs((double)(recoveredValue21));
         int recoveredValue23 = (recoveredValue22 < 5e-324D ? -1 : recoveredValue22 == 5e-324D ? 0 : 1);
         if (!(recoveredValue23 > 0)) {
            return ((0 & 1) != 0);
         }
         return ((1 & 1) != 0);
         }
         default: {
         return ((0 & 1) != 0);
         }
      }
   }

   private static java.lang.String spr_u232D__u322B__u20E1_(java.lang.String arg0, double arg1, boolean arg2) {
      if (arg0 == null) {
         java.lang.String recoveredValue0 = "";
         return (java.lang.String)(recoveredValue0);
      } else {
         java.lang.String recoveredValue1 = "";
         boolean recoveredValue2 = ((java.lang.String)(recoveredValue1)).equals((java.lang.Object)(arg0));
         if (!((recoveredValue2 ? 1 : 0) == 0)) {
            java.lang.String recoveredValue3 = "";
            return (java.lang.String)(recoveredValue3);
         }
         java.lang.String recoveredValue4 = "=PI1>*<r=PI1>!I1>*<";
         java.lang.String recoveredValue5 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
         com.spire.presentation.packages.sprxwha recoveredValue6 = com.spire.presentation.packages.sprruha.spr_u25A2__u215C_((java.lang.String)(arg0), (java.lang.String)(recoveredValue5));
         com.spire.presentation.packages.sprxwha recoveredValue7 = recoveredValue6;
         boolean recoveredValue8 = ((com.spire.presentation.packages.sprxwha)(recoveredValue6)).spr_u2587__u2019__uFEFF__u2014_();
         if (!((recoveredValue8 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.spriuha recoveredValue9 = ((com.spire.presentation.packages.sprxwha)(recoveredValue7)).spr_u2120__uFE34__uFEFF__u2014_();
            com.spire.presentation.packages.sprisha recoveredValue10 = ((com.spire.presentation.packages.spriuha)(recoveredValue9)).spr_u232C__u00A9_((int)(1));
            boolean recoveredValue11 = ((com.spire.presentation.packages.sprisha)(recoveredValue10)).spr_u2587__u2019__uFEFF__u2014_();
            if (!((recoveredValue11 ? 1 : 0) == 0)) {
               java.lang.String recoveredValue12 = "0";
               java.lang.String recoveredValue13 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(arg1), (java.lang.String)(recoveredValue12));
               return (java.lang.String)(recoveredValue13);
            }
            java.lang.String recoveredValue14 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(arg1), (java.lang.String)(arg0));
            return (java.lang.String)(recoveredValue14);
         }
         java.lang.String recoveredValue15 = arg0;
         java.lang.String recoveredValue16 = "r,";
         java.lang.String recoveredValue17 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue16));
         java.lang.String recoveredValue18 = "";
         java.lang.String recoveredValue19 = ((java.lang.String)(arg0)).replace((java.lang.CharSequence)(recoveredValue17), (java.lang.CharSequence)(recoveredValue18));
         java.lang.String recoveredValue20 = recoveredValue19;
         com.spire.presentation.packages.spryhba recoveredValue21 = com.spire.presentation.packages.spryhba.spr_u2046_;
         java.lang.String recoveredValue22 = com.spire.presentation.packages.sprrbba.spr_u257C__u322B__u20E1_((java.lang.String)(recoveredValue19), (com.spire.presentation.packages.spryhba)(recoveredValue21));
         java.lang.String recoveredValue23 = recoveredValue22;
         java.lang.String recoveredValue24 = "[";
         int recoveredValue25 = ((java.lang.String)(recoveredValue22)).indexOf((java.lang.String)(recoveredValue24));
         int recoveredValue26 = recoveredValue25;
         if (recoveredValue25 != -1) {
            java.lang.String recoveredValue27 = "]";
            int recoveredValue28 = ((java.lang.String)(recoveredValue23)).indexOf((java.lang.String)(recoveredValue27));
            int recoveredValue29 = recoveredValue28;
            if (!(recoveredValue28 != -1)) {
               java.lang.StringBuilder recoveredValue31 = new java.lang.StringBuilder();
               java.lang.StringBuilder recoveredValue32 = ((java.lang.StringBuilder)(recoveredValue31)).append((double)(arg1));
               java.lang.String recoveredValue33 = "";
               java.lang.StringBuilder recoveredValue34 = ((java.lang.StringBuilder)(recoveredValue32)).append((java.lang.String)(recoveredValue33));
               java.lang.String recoveredValue35 = ((java.lang.StringBuilder)(recoveredValue34)).toString();
               return (java.lang.String)(recoveredValue35);
            }
            int recoveredValue36 = (recoveredValue26 + 1);
            char recoveredValue37 = ((java.lang.String)(recoveredValue23)).charAt((int)(recoveredValue36));
            if (recoveredValue37 != 36) {
               int recoveredValue38 = (recoveredValue29 - recoveredValue26);
               int recoveredValue39 = (recoveredValue38 + 1);
               java.lang.String recoveredValue40 = com.spire.presentation.packages.sprraia.spr_u00A7__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue23), (int)(recoveredValue26), (int)(recoveredValue39));
               java.lang.String recoveredValue41 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue40));
               java.lang.String recoveredValue42 = recoveredValue41;
               java.lang.String recoveredValue43 = "[";
               int recoveredValue44 = ((java.lang.String)(recoveredValue41)).indexOf((java.lang.String)(recoveredValue43));
               int recoveredValue45 = recoveredValue44;
               java.lang.String recoveredValue46 = "]";
               int recoveredValue47 = ((java.lang.String)(recoveredValue41)).indexOf((java.lang.String)(recoveredValue46));
               int recoveredValue48 = recoveredValue47;
               if (recoveredValue45 == -1) {
                  int recoveredValue49 = com.spire.presentation.packages.sprrbba.spr_u2539__u322B__u20E1_((java.lang.String)(recoveredValue42), (char)((char)(44)));
                  int recoveredValue50 = recoveredValue49;
                  double recoveredValue57;
                  joinrecoveredValue51: {
            if (recoveredValue49 <= 1) {
                     recoveredValue57 = (double)(arg1);
                     break joinrecoveredValue51;
                  } else {
                     double recoveredValue53 = (double)(recoveredValue50);
                     double recoveredValue54 = (arg1 / recoveredValue53);
                     double recoveredValue55 = recoveredValue54;
                     recoveredValue57 = (double)(recoveredValue55);
                     break joinrecoveredValue51;
                  }
                  }
                  java.lang.String recoveredValue58 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue57), (java.lang.String)(recoveredValue42));
                  return (java.lang.String)(recoveredValue58);
               } else {
                  int recoveredValue59 = (recoveredValue45 + 1);
                  char recoveredValue60 = ((java.lang.String)(recoveredValue42)).charAt((int)(recoveredValue59));
                  if (recoveredValue60 != 36) {
                     int recoveredValue61 = com.spire.presentation.packages.sprrbba.spr_u2539__u322B__u20E1_((java.lang.String)(recoveredValue42), (char)((char)(44)));
                     int recoveredValue62 = recoveredValue61;
                     double recoveredValue69;
                     joinrecoveredValue63: {
               if (recoveredValue61 <= 1) {
                        recoveredValue69 = (double)(arg1);
                        break joinrecoveredValue63;
                     } else {
                        double recoveredValue65 = (double)(recoveredValue62);
                        double recoveredValue66 = (arg1 / recoveredValue65);
                        double recoveredValue67 = recoveredValue66;
                        recoveredValue69 = (double)(recoveredValue67);
                        break joinrecoveredValue63;
                     }
                     }
                     java.lang.String recoveredValue70 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue69), (java.lang.String)(recoveredValue42));
                     return (java.lang.String)(recoveredValue70);
                  } else {
                     if (recoveredValue45 != 0) {
                        char recoveredValue71 = ((java.lang.String)(recoveredValue42)).charAt((int)(0));
                        if (recoveredValue71 != 40) {
                           java.lang.StringBuilder recoveredValue73 = new java.lang.StringBuilder();
                           int recoveredValue74 = (0 + recoveredValue45);
                           java.lang.String recoveredValue75 = ((java.lang.String)(recoveredValue42)).substring((int)(0), (int)(recoveredValue74));
                           java.lang.String recoveredValue76 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(arg1), (java.lang.String)(recoveredValue75));
                           java.lang.StringBuilder recoveredValue77 = ((java.lang.StringBuilder)(recoveredValue73)).insert((int)(0), (java.lang.String)(recoveredValue76));
                           int recoveredValue78 = (recoveredValue45 + 2);
                           int recoveredValue79 = (recoveredValue45 + 2);
                           int recoveredValue80 = (recoveredValue48 - recoveredValue45);
                           int recoveredValue81 = (recoveredValue80 - 2);
                           int recoveredValue82 = (recoveredValue79 + recoveredValue81);
                           java.lang.String recoveredValue83 = ((java.lang.String)(recoveredValue42)).substring((int)(recoveredValue78), (int)(recoveredValue82));
                           java.lang.StringBuilder recoveredValue84 = ((java.lang.StringBuilder)(recoveredValue77)).append((java.lang.String)(recoveredValue83));
                           java.lang.String recoveredValue85 = ((java.lang.StringBuilder)(recoveredValue84)).toString();
                           return (java.lang.String)(recoveredValue85);
                        } else {
                           int recoveredValue86 = ((java.lang.String)(recoveredValue42)).length();
                           int recoveredValue87 = (recoveredValue86 - 1);
                           char recoveredValue88 = ((java.lang.String)(recoveredValue42)).charAt((int)(recoveredValue87));
                           if (recoveredValue88 != 41) {
                              java.lang.StringBuilder recoveredValue90 = new java.lang.StringBuilder();
                              int recoveredValue91 = (0 + recoveredValue45);
                              java.lang.String recoveredValue92 = ((java.lang.String)(recoveredValue42)).substring((int)(0), (int)(recoveredValue91));
                              java.lang.String recoveredValue93 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(arg1), (java.lang.String)(recoveredValue92));
                              java.lang.StringBuilder recoveredValue94 = ((java.lang.StringBuilder)(recoveredValue90)).insert((int)(0), (java.lang.String)(recoveredValue93));
                              int recoveredValue95 = (recoveredValue45 + 2);
                              int recoveredValue96 = (recoveredValue45 + 2);
                              int recoveredValue97 = (recoveredValue48 - recoveredValue45);
                              int recoveredValue98 = (recoveredValue97 - 2);
                              int recoveredValue99 = (recoveredValue96 + recoveredValue98);
                              java.lang.String recoveredValue100 = ((java.lang.String)(recoveredValue42)).substring((int)(recoveredValue95), (int)(recoveredValue99));
                              java.lang.StringBuilder recoveredValue101 = ((java.lang.StringBuilder)(recoveredValue94)).append((java.lang.String)(recoveredValue100));
                              java.lang.String recoveredValue102 = ((java.lang.StringBuilder)(recoveredValue101)).toString();
                              return (java.lang.String)(recoveredValue102);
                           } else {
                              java.lang.String recoveredValue103 = "&NUHR1RF$8RF$NSH'=U5S?'=RF%<R<";
                              java.lang.String recoveredValue104 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue103));
                              java.lang.String recoveredValue105 = recoveredValue104;
                              com.spire.presentation.packages.sprruha recoveredValue107 = new com.spire.presentation.packages.sprruha((java.lang.String)(recoveredValue105), (int)(66));
                              com.spire.presentation.packages.sprruha recoveredValue108 = recoveredValue107;
                              com.spire.presentation.packages.sprxwha recoveredValue109 = ((com.spire.presentation.packages.sprruha)(recoveredValue107)).spr_u215A__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue42));
                              com.spire.presentation.packages.sprxwha recoveredValue110 = recoveredValue109;
                              com.spire.presentation.packages.spriuha recoveredValue111 = ((com.spire.presentation.packages.sprxwha)(recoveredValue109)).spr_u2120__uFE34__uFEFF__u2014_();
                              com.spire.presentation.packages.spriuha recoveredValue112 = recoveredValue111;
                              int recoveredValue113 = ((com.spire.presentation.packages.spriuha)(recoveredValue111)).spr_u2593__u00AC_();
                              if (!(recoveredValue113 != 1)) {
                                 java.lang.StringBuilder recoveredValue115 = new java.lang.StringBuilder();
                                 java.lang.String recoveredValue116 = "(";
                                 java.lang.StringBuilder recoveredValue117 = ((java.lang.StringBuilder)(recoveredValue115)).insert((int)(0), (java.lang.String)(recoveredValue116));
                                 int recoveredValue118 = ((java.lang.String)(recoveredValue42)).length();
                                 int recoveredValue119 = (recoveredValue118 - 2);
                                 int recoveredValue120 = (1 + recoveredValue119);
                                 java.lang.String recoveredValue121 = ((java.lang.String)(recoveredValue42)).substring((int)(1), (int)(recoveredValue120));
                                 java.lang.String recoveredValue122 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(arg1), (java.lang.String)(recoveredValue121));
                                 java.lang.StringBuilder recoveredValue123 = ((java.lang.StringBuilder)(recoveredValue117)).append((java.lang.String)(recoveredValue122));
                                 java.lang.String recoveredValue124 = ")";
                                 java.lang.StringBuilder recoveredValue125 = ((java.lang.StringBuilder)(recoveredValue123)).append((java.lang.String)(recoveredValue124));
                                 java.lang.String recoveredValue126 = ((java.lang.StringBuilder)(recoveredValue125)).toString();
                                 return (java.lang.String)(recoveredValue126);
                              }
                              java.lang.String recoveredValue127 = "";
                              java.lang.String recoveredValue128 = recoveredValue127;
                              int recoveredValue129 = 1;
                              java.lang.String recoveredValue130 = (java.lang.String)(recoveredValue128);
                              int recoveredValue131 = (int)(recoveredValue129);
                              int recoveredValue132 = (int)(1);
                              looprecoveredValue133: while (true) {
                                 int recoveredValue134 = ((com.spire.presentation.packages.spriuha)(recoveredValue112)).spr_u2593__u00AC_();
                                 if (recoveredValue132 >= recoveredValue134) {
                                    java.lang.StringBuilder recoveredValue136 = new java.lang.StringBuilder();
                                    java.lang.String recoveredValue137 = "(";
                                    java.lang.StringBuilder recoveredValue138 = ((java.lang.StringBuilder)(recoveredValue136)).insert((int)(0), (java.lang.String)(recoveredValue137));
                                    java.lang.StringBuilder recoveredValue139 = ((java.lang.StringBuilder)(recoveredValue138)).append((java.lang.String)(recoveredValue130));
                                    java.lang.String recoveredValue140 = ")";
                                    java.lang.StringBuilder recoveredValue141 = ((java.lang.StringBuilder)(recoveredValue139)).append((java.lang.String)(recoveredValue140));
                                    java.lang.String recoveredValue142 = ((java.lang.StringBuilder)(recoveredValue141)).toString();
                                    return (java.lang.String)(recoveredValue142);
                                 } else {
                                    com.spire.presentation.packages.sprisha recoveredValue143 = ((com.spire.presentation.packages.spriuha)(recoveredValue112)).spr_u232C__u00A9_((int)(recoveredValue131));
                                    java.lang.String recoveredValue144 = ((com.spire.presentation.packages.sprisha)(recoveredValue143)).spr_u2540_();
                                    java.lang.String recoveredValue145 = recoveredValue144;
                                    java.lang.String recoveredValue146 = " ";
                                    java.lang.String recoveredValue147 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue146));
                                    int recoveredValue148 = ((java.lang.String)(recoveredValue144)).indexOf((java.lang.String)(recoveredValue147));
                                    java.lang.String recoveredValue177;
                                    joinrecoveredValue149: {
                              if (recoveredValue148 == -1) {
                                       java.lang.String recoveredValue150 = "";
                                       java.lang.String recoveredValue151 = " ";
                                       java.lang.String recoveredValue152 = ((java.lang.String)(recoveredValue145)).replace((java.lang.CharSequence)(recoveredValue151), (java.lang.CharSequence)(null));
                                       boolean recoveredValue153 = ((java.lang.String)(recoveredValue150)).equals((java.lang.Object)(recoveredValue152));
                                       if ((recoveredValue153 ? 1 : 0) == 0) {
                                          java.lang.String recoveredValue154 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(arg1), (java.lang.String)(recoveredValue145));
                                          java.lang.String recoveredValue155 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue130), (java.lang.String)(recoveredValue154));
                                          java.lang.String recoveredValue156 = recoveredValue155;
                                          recoveredValue177 = (java.lang.String)(recoveredValue156);
                                          break joinrecoveredValue149;
                                       } else {
                                          java.lang.String recoveredValue158 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue130), (java.lang.String)(recoveredValue145));
                                          java.lang.String recoveredValue159 = recoveredValue158;
                                          recoveredValue177 = (java.lang.String)(recoveredValue159);
                                          break joinrecoveredValue149;
                                       }
                                    } else {
                                       int recoveredValue161 = ((java.lang.String)(recoveredValue145)).length();
                                       if (recoveredValue161 == 3) {
                                          java.lang.String recoveredValue162 = "1";
                                          java.lang.String recoveredValue163 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue162));
                                          java.lang.String recoveredValue164 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue130), (java.lang.String)(recoveredValue163));
                                          java.lang.String recoveredValue165 = recoveredValue164;
                                          recoveredValue177 = (java.lang.String)(recoveredValue165);
                                          break joinrecoveredValue149;
                                       } else {
                                          char recoveredValue167 = ((java.lang.String)(recoveredValue145)).charAt((int)(2));
                                          if (recoveredValue167 != 45) {
                                             char recoveredValue168 = ((java.lang.String)(recoveredValue145)).charAt((int)(2));
                                             java.lang.String recoveredValue169 = com.spire.presentation.packages.sprraia.spr_u2501__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue130), (char)(recoveredValue168));
                                             java.lang.String recoveredValue170 = recoveredValue169;
                                             recoveredValue177 = (java.lang.String)(recoveredValue170);
                                             break joinrecoveredValue149;
                                          } else {
                                             java.lang.String recoveredValue172 = "1";
                                             java.lang.String recoveredValue173 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue172));
                                             java.lang.String recoveredValue174 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue130), (java.lang.String)(recoveredValue173));
                                             java.lang.String recoveredValue175 = recoveredValue174;
                                             recoveredValue177 = (java.lang.String)(recoveredValue175);
                                             break joinrecoveredValue149;
                                          }
                                       }
                                    }
                                    }
                                    int recoveredValue178 = recoveredValue131 + (1);
                                    java.lang.String recoveredValue179 = (java.lang.String)(recoveredValue177);
                                    int recoveredValue180 = (int)(recoveredValue178);
                                    int recoveredValue181 = (int)(recoveredValue178);
                                    recoveredValue130 = recoveredValue179;
                                    recoveredValue131 = recoveredValue180;
                                    recoveredValue132 = recoveredValue181;
                                    continue looprecoveredValue133;
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue182 = (recoveredValue48 - 2);
                        int recoveredValue183 = (2 + recoveredValue182);
                        java.lang.String recoveredValue184 = ((java.lang.String)(recoveredValue42)).substring((int)(2), (int)(recoveredValue183));
                        java.lang.String recoveredValue185 = recoveredValue184;
                        java.lang.String recoveredValue186 = "-";
                        int recoveredValue187 = ((java.lang.String)(recoveredValue184)).indexOf((java.lang.String)(recoveredValue186));
                        int recoveredValue188 = recoveredValue187;
                        java.lang.String recoveredValue195;
                        joinrecoveredValue189: {
                  if (recoveredValue187 == -1) {
                           recoveredValue195 = (java.lang.String)(recoveredValue185);
                           break joinrecoveredValue189;
                        } else {
                           int recoveredValue191 = (0 + recoveredValue188);
                           java.lang.String recoveredValue192 = ((java.lang.String)(recoveredValue185)).substring((int)(0), (int)(recoveredValue191));
                           java.lang.String recoveredValue193 = recoveredValue192;
                           recoveredValue195 = (java.lang.String)(recoveredValue193);
                           break joinrecoveredValue189;
                        }
                        }
                        int recoveredValue196 = (recoveredValue48 + 1);
                        java.lang.String recoveredValue197 = ((java.lang.String)(recoveredValue42)).substring((int)(recoveredValue196));
                        java.lang.String recoveredValue198 = recoveredValue197;
                        char recoveredValue199 = ((java.lang.String)(recoveredValue197)).charAt((int)(0));
                        java.lang.String recoveredValue206;
                        joinrecoveredValue200: {
                  if (recoveredValue199 != 42) {
                           recoveredValue206 = (java.lang.String)(recoveredValue198);
                           break joinrecoveredValue200;
                        } else {
                           java.lang.String recoveredValue202 = ((java.lang.String)(recoveredValue198)).substring((int)(1));
                           java.lang.String recoveredValue203 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue202));
                           java.lang.String recoveredValue204 = recoveredValue203;
                           recoveredValue206 = (java.lang.String)(recoveredValue204);
                           break joinrecoveredValue200;
                        }
                        }
                        java.lang.String recoveredValue207 = "_";
                        boolean recoveredValue208 = ((java.lang.String)(recoveredValue206)).endsWith((java.lang.String)(recoveredValue207));
                        java.lang.String recoveredValue217;
                        joinrecoveredValue209: {
                  if ((recoveredValue208 ? 1 : 0) == 0) {
                           recoveredValue217 = (java.lang.String)(recoveredValue206);
                           break joinrecoveredValue209;
                        } else {
                           int recoveredValue211 = ((java.lang.String)(recoveredValue206)).length();
                           int recoveredValue212 = (recoveredValue211 - 1);
                           int recoveredValue213 = (0 + recoveredValue212);
                           java.lang.String recoveredValue214 = ((java.lang.String)(recoveredValue206)).substring((int)(0), (int)(recoveredValue213));
                           java.lang.String recoveredValue215 = recoveredValue214;
                           recoveredValue217 = (java.lang.String)(recoveredValue215);
                           break joinrecoveredValue209;
                        }
                        }
                        java.lang.String recoveredValue218 = "M";
                        int recoveredValue219 = com.spire.presentation.packages.sprraia.spr_u322C__u20DD__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue218), (java.lang.String)(recoveredValue217), (boolean)(((1 & 1) != 0)));
                        if (recoveredValue219 != 0) {
                           java.lang.String recoveredValue220 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(arg1), (java.lang.String)(recoveredValue217));
                           java.lang.String recoveredValue221 = recoveredValue220;
                           java.lang.String recoveredValue222 = "r-";
                           java.lang.String recoveredValue223 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue222));
                           boolean recoveredValue224 = ((java.lang.String)(recoveredValue220)).endsWith((java.lang.String)(recoveredValue223));
                           java.lang.String recoveredValue233;
                           joinrecoveredValue225: {
                     if ((recoveredValue224 ? 1 : 0) == 0) {
                              recoveredValue233 = (java.lang.String)(recoveredValue221);
                              break joinrecoveredValue225;
                           } else {
                              int recoveredValue227 = ((java.lang.String)(recoveredValue221)).length();
                              int recoveredValue228 = (recoveredValue227 - 2);
                              int recoveredValue229 = (0 + recoveredValue228);
                              java.lang.String recoveredValue230 = ((java.lang.String)(recoveredValue221)).substring((int)(0), (int)(recoveredValue229));
                              java.lang.String recoveredValue231 = recoveredValue230;
                              recoveredValue233 = (java.lang.String)(recoveredValue231);
                              break joinrecoveredValue225;
                           }
                           }
                           java.lang.StringBuilder recoveredValue235 = new java.lang.StringBuilder();
                           java.lang.StringBuilder recoveredValue236 = ((java.lang.StringBuilder)(recoveredValue235)).insert((int)(0), (java.lang.String)(recoveredValue195));
                           java.lang.StringBuilder recoveredValue237 = ((java.lang.StringBuilder)(recoveredValue236)).append((java.lang.String)(recoveredValue233));
                           java.lang.String recoveredValue238 = ((java.lang.StringBuilder)(recoveredValue237)).toString();
                           return (java.lang.String)(recoveredValue238);
                        } else {
                           com.spire.presentation.packages.sprgtja recoveredValue239 = com.spire.presentation.packages.sprrbba.spr_u257D__u322B__u20E1_((double)(arg1), (boolean)(arg2));
                           int recoveredValue240 = ((com.spire.presentation.packages.sprgtja)(recoveredValue239)).spr_u2122__u233E__uFEFF__u2014_();
                           int recoveredValue241 = recoveredValue240;
                           java.lang.String recoveredValue242 = "UQL[{x?H";
                           java.lang.String recoveredValue243 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue242));
                           boolean recoveredValue244 = ((java.lang.String)(recoveredValue15)).startsWith((java.lang.String)(recoveredValue243));
                           if ((recoveredValue244 ? 1 : 0) == 0) {
                              java.lang.String recoveredValue245 = java.lang.Integer.toString((int)(recoveredValue241));
                              return (java.lang.String)(recoveredValue245);
                           } else {
                              switch ((int)(recoveredValue241)) {
                                 case 1: {
                                 java.lang.String recoveredValue246 = "\u040f\u00bf";
                                 java.lang.String recoveredValue247 = (java.lang.String)(recoveredValue246);
                                 looprecoveredValue248: while (true) {
                                    if (!(0 != 0)) {
                                       java.lang.String recoveredValue249 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue247));
                                       return (java.lang.String)(recoveredValue249);
                                    }
                                    java.lang.String recoveredValue250 = (java.lang.String)(recoveredValue247);
                                    recoveredValue247 = recoveredValue250;
                                    continue looprecoveredValue248;
                                 }
                                 }
                                 case 2: {
                                 java.lang.String recoveredValue251 = "\u00b8\u045b";
                                 java.lang.String recoveredValue252 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue251));
                                 return (java.lang.String)(recoveredValue252);
                                 }
                                 case 3: {
                                 java.lang.String recoveredValue253 = "\u0435\u0449";
                                 java.lang.String recoveredValue254 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue253));
                                 return (java.lang.String)(recoveredValue254);
                                 }
                                 case 4: {
                                 java.lang.String recoveredValue255 = "\u0415\u0401";
                                 java.lang.String recoveredValue256 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue255));
                                 return (java.lang.String)(recoveredValue256);
                                 }
                                 case 5: {
                                 java.lang.String recoveredValue257 = "\u0433\u0431";
                                 java.lang.String recoveredValue258 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue257));
                                 return (java.lang.String)(recoveredValue258);
                                 }
                                 case 6: {
                                 java.lang.String recoveredValue259 = "\u041f\u045c";
                                 java.lang.String recoveredValue260 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue259));
                                 return (java.lang.String)(recoveredValue260);
                                 }
                                 case 7: {
                                 java.lang.String recoveredValue261 = "\u043b\u042b";
                                 java.lang.String recoveredValue262 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue261));
                                 return (java.lang.String)(recoveredValue262);
                                 }
                                 case 8: {
                                 java.lang.String recoveredValue263 = "\u00be\u040e";
                                 java.lang.String recoveredValue264 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue263));
                                 return (java.lang.String)(recoveredValue264);
                                 }
                                 case 9: {
                                 java.lang.String recoveredValue265 = "\u0478\u0411";
                                 java.lang.String recoveredValue266 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue265));
                                 return (java.lang.String)(recoveredValue266);
                                 }
                                 case 10: {
                                 java.lang.String recoveredValue267 = "\u0414\u00bb";
                                 java.lang.String recoveredValue268 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue267));
                                 return (java.lang.String)(recoveredValue268);
                                 }
                                 case 11: {
                                 java.lang.String recoveredValue269 = "\u0437\u00aa\u040f\u00bf";
                                 java.lang.String recoveredValue270 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue269));
                                 return (java.lang.String)(recoveredValue270);
                                 }
                                 case 12: {
                                 java.lang.String recoveredValue271 = "\u0414\u00bb\u00b8\u045b";
                                 java.lang.String recoveredValue272 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue271));
                                 return (java.lang.String)(recoveredValue272);
                                 }
                                 default: {
                                 java.lang.String recoveredValue273 = java.lang.Integer.toString((int)(recoveredValue241));
                                 return (java.lang.String)(recoveredValue273);
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               if (!(recoveredValue26 != 0)) {
                  int recoveredValue274 = (recoveredValue29 - 2);
                  int recoveredValue275 = (2 + recoveredValue274);
                  java.lang.String recoveredValue276 = ((java.lang.String)(recoveredValue23)).substring((int)(2), (int)(recoveredValue275));
                  java.lang.String recoveredValue277 = recoveredValue276;
                  java.lang.String recoveredValue278 = "-";
                  int recoveredValue279 = ((java.lang.String)(recoveredValue276)).indexOf((java.lang.String)(recoveredValue278));
                  int recoveredValue280 = recoveredValue279;
                  java.lang.String recoveredValue287;
                  joinrecoveredValue281: {
            if (recoveredValue279 == -1) {
                     recoveredValue287 = (java.lang.String)(recoveredValue277);
                     break joinrecoveredValue281;
                  } else {
                     int recoveredValue283 = (0 + recoveredValue280);
                     java.lang.String recoveredValue284 = ((java.lang.String)(recoveredValue277)).substring((int)(0), (int)(recoveredValue283));
                     java.lang.String recoveredValue285 = recoveredValue284;
                     recoveredValue287 = (java.lang.String)(recoveredValue285);
                     break joinrecoveredValue281;
                  }
                  }
                  int recoveredValue288 = (recoveredValue29 + 1);
                  java.lang.String recoveredValue289 = ((java.lang.String)(recoveredValue23)).substring((int)(recoveredValue288));
                  java.lang.String recoveredValue290 = recoveredValue289;
                  java.lang.String recoveredValue291 = "cHjHvLh";
                  java.lang.String recoveredValue292 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue291));
                  java.lang.String recoveredValue293 = ((java.lang.String)(recoveredValue290)).toLowerCase();
                  boolean recoveredValue294 = ((java.lang.String)(recoveredValue292)).equals((java.lang.Object)(recoveredValue293));
                  if (!((recoveredValue294 ? 1 : 0) == 0)) {
                     java.lang.StringBuilder recoveredValue296 = new java.lang.StringBuilder();
                     java.lang.StringBuilder recoveredValue297 = ((java.lang.StringBuilder)(recoveredValue296)).append((double)(arg1));
                     java.lang.String recoveredValue298 = "";
                     java.lang.StringBuilder recoveredValue299 = ((java.lang.StringBuilder)(recoveredValue297)).append((java.lang.String)(recoveredValue298));
                     java.lang.String recoveredValue300 = ((java.lang.StringBuilder)(recoveredValue299)).toString();
                     return (java.lang.String)(recoveredValue300);
                  }
                  com.spire.presentation.packages.spryhba recoveredValue301 = com.spire.presentation.packages.spryhba.spr_u203B_;
                  java.lang.String recoveredValue302 = com.spire.presentation.packages.sprrbba.spr_u257C__u322B__u20E1_((java.lang.String)(recoveredValue290), (com.spire.presentation.packages.spryhba)(recoveredValue301));
                  java.lang.String recoveredValue303 = recoveredValue302;
                  java.lang.String recoveredValue304 = "*";
                  java.lang.String recoveredValue305 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue304));
                  java.lang.String recoveredValue306 = "";
                  java.lang.String recoveredValue307 = ((java.lang.String)(recoveredValue302)).replace((java.lang.CharSequence)(recoveredValue305), (java.lang.CharSequence)(recoveredValue306));
                  java.lang.String recoveredValue308 = recoveredValue307;
                  int recoveredValue309 = com.spire.presentation.packages.sprrbba.spr_u2539__u322B__u20E1_((java.lang.String)(recoveredValue307), (char)((char)(44)));
                  int recoveredValue310 = recoveredValue309;
                  double recoveredValue317;
                  joinrecoveredValue311: {
            if (recoveredValue309 <= 1) {
                     recoveredValue317 = (double)(arg1);
                     break joinrecoveredValue311;
                  } else {
                     double recoveredValue313 = (double)(recoveredValue310);
                     double recoveredValue314 = (arg1 / recoveredValue313);
                     double recoveredValue315 = recoveredValue314;
                     recoveredValue317 = (double)(recoveredValue315);
                     break joinrecoveredValue311;
                  }
                  }
                  java.lang.String recoveredValue318 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue317), (java.lang.String)(recoveredValue308));
                  java.lang.String recoveredValue319 = recoveredValue318;
                  java.lang.StringBuilder recoveredValue321 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue322 = ((java.lang.StringBuilder)(recoveredValue321)).insert((int)(0), (java.lang.String)(recoveredValue287));
                  java.lang.StringBuilder recoveredValue323 = ((java.lang.StringBuilder)(recoveredValue322)).append((java.lang.String)(recoveredValue319));
                  java.lang.String recoveredValue324 = ((java.lang.StringBuilder)(recoveredValue323)).toString();
                  return (java.lang.String)(recoveredValue324);
               }
               char recoveredValue325 = ((java.lang.String)(recoveredValue23)).charAt((int)(0));
               if (recoveredValue325 != 40) {
                  java.lang.StringBuilder recoveredValue327 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue328 = recoveredValue327;
                  int recoveredValue329 = 0;
                  java.lang.String recoveredValue330 = "NUHR1RF$8RF$NSH";
                  java.lang.String recoveredValue331 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue330));
                  java.lang.String recoveredValue332 = recoveredValue331;
                  com.spire.presentation.packages.sprawha recoveredValue333 = com.spire.presentation.packages.sprruha.spr_u253F__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue23), (java.lang.String)(recoveredValue332), (int)(66));
                  com.spire.presentation.packages.sprawha recoveredValue334 = recoveredValue333;
                  java.util.Iterator recoveredValue335 = ((java.lang.Iterable)(recoveredValue333)).iterator();
                  java.util.Iterator recoveredValue336 = recoveredValue335;
                  int recoveredValue337 = (int)(recoveredValue26);
                  int recoveredValue338 = (int)(recoveredValue329);
                  looprecoveredValue339: while (true) {
                     boolean recoveredValue340 = ((java.util.Iterator)(recoveredValue336)).hasNext();
                     if ((recoveredValue340 ? 1 : 0) == 0) {
                        int recoveredValue367;
                        joinrecoveredValue341: {
                  if (recoveredValue338 == 0) {
                           recoveredValue367 = (int)(recoveredValue338);
                           break joinrecoveredValue341;
                        } else {
                           int recoveredValue343 = ((java.lang.String)(recoveredValue23)).length();
                           int recoveredValue344 = (recoveredValue343 - 1);
                           int recoveredValue351;
                           joinrecoveredValue345: {
                     if (recoveredValue338 >= recoveredValue344) {
                              recoveredValue351 = (int)(recoveredValue338);
                              break joinrecoveredValue345;
                           } else {
                              char recoveredValue347 = ((java.lang.String)(recoveredValue23)).charAt((int)(recoveredValue338));
                              if (recoveredValue347 != 42) {
                                 recoveredValue351 = (int)(recoveredValue338);
                                 break joinrecoveredValue345;
                              } else {
                                 int recoveredValue349 = recoveredValue338 + (1);
                                 recoveredValue351 = (int)(recoveredValue349);
                                 break joinrecoveredValue345;
                              }
                           }
                           }
                           int recoveredValue352 = ((java.lang.String)(recoveredValue23)).length();
                           int recoveredValue353 = (recoveredValue352 - recoveredValue351);
                           int recoveredValue354 = recoveredValue353;
                           java.lang.String recoveredValue355 = "r)";
                           java.lang.String recoveredValue356 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue355));
                           boolean recoveredValue357 = ((java.lang.String)(recoveredValue23)).endsWith((java.lang.String)(recoveredValue356));
                           int recoveredValue362;
                           joinrecoveredValue358: {
                     if ((recoveredValue357 ? 1 : 0) == 0) {
                              recoveredValue362 = (int)(recoveredValue354);
                              break joinrecoveredValue358;
                           } else {
                              int recoveredValue360 = recoveredValue354 + (-2);
                              recoveredValue362 = (int)(recoveredValue360);
                              break joinrecoveredValue358;
                           }
                           }
                           int recoveredValue363 = (recoveredValue351 + recoveredValue362);
                           java.lang.String recoveredValue364 = ((java.lang.String)(recoveredValue23)).substring((int)(recoveredValue351), (int)(recoveredValue363));
                           java.lang.StringBuilder recoveredValue365 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue328), (java.lang.String)(recoveredValue364));
                           recoveredValue367 = (int)(recoveredValue351);
                           break joinrecoveredValue341;
                        }
                        }
                        int recoveredValue368 = ((java.lang.StringBuilder)(recoveredValue328)).length();
                        if (!(recoveredValue368 == 0)) {
                           java.lang.String recoveredValue369 = ((java.lang.StringBuilder)(recoveredValue328)).toString();
                           java.lang.String recoveredValue370 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(arg1), (java.lang.String)(recoveredValue369));
                           return (java.lang.String)(recoveredValue370);
                        }
                        java.lang.StringBuilder recoveredValue372 = new java.lang.StringBuilder();
                        int recoveredValue373 = (0 + recoveredValue337);
                        java.lang.String recoveredValue374 = ((java.lang.String)(recoveredValue23)).substring((int)(0), (int)(recoveredValue373));
                        java.lang.String recoveredValue375 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(arg1), (java.lang.String)(recoveredValue374));
                        java.lang.StringBuilder recoveredValue376 = ((java.lang.StringBuilder)(recoveredValue372)).insert((int)(0), (java.lang.String)(recoveredValue375));
                        int recoveredValue377 = (recoveredValue337 + 2);
                        int recoveredValue378 = (recoveredValue337 + 2);
                        int recoveredValue379 = (recoveredValue29 - recoveredValue337);
                        int recoveredValue380 = (recoveredValue379 - 2);
                        int recoveredValue381 = (recoveredValue378 + recoveredValue380);
                        java.lang.String recoveredValue382 = ((java.lang.String)(recoveredValue23)).substring((int)(recoveredValue377), (int)(recoveredValue381));
                        java.lang.StringBuilder recoveredValue383 = ((java.lang.StringBuilder)(recoveredValue376)).append((java.lang.String)(recoveredValue382));
                        java.lang.String recoveredValue384 = ((java.lang.StringBuilder)(recoveredValue383)).toString();
                        return (java.lang.String)(recoveredValue384);
                     } else {
                        java.lang.Object recoveredValue385 = ((java.util.Iterator)(recoveredValue336)).next();
                        com.spire.presentation.packages.sprxwha recoveredValue386 = (com.spire.presentation.packages.sprxwha)((java.lang.Object)(recoveredValue385));
                        com.spire.presentation.packages.sprxwha recoveredValue387 = recoveredValue386;
                        boolean recoveredValue388 = ((com.spire.presentation.packages.sprxwha)(recoveredValue386)).spr_u2587__u2019__uFEFF__u2014_();
                        if ((recoveredValue388 ? 1 : 0) == 0) {
                           int recoveredValue389 = (int)(recoveredValue337);
                           int recoveredValue390 = (int)(recoveredValue338);
                           recoveredValue337 = recoveredValue389;
                           recoveredValue338 = recoveredValue390;
                           continue looprecoveredValue339;
                        } else {
                           int recoveredValue391 = ((com.spire.presentation.packages.sprxwha)(recoveredValue387)).spr_u250D__uFEFF__u2014_();
                           int recoveredValue392 = recoveredValue391;
                           int recoveredValue393 = ((com.spire.presentation.packages.sprxwha)(recoveredValue387)).spr_u2031__u2013_();
                           int recoveredValue394 = (recoveredValue393 + recoveredValue392);
                           int recoveredValue395 = recoveredValue394;
                           int recoveredValue396 = (recoveredValue338 + recoveredValue392);
                           java.lang.String recoveredValue397 = ((java.lang.String)(recoveredValue23)).substring((int)(recoveredValue338), (int)(recoveredValue396));
                           java.lang.StringBuilder recoveredValue398 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue328), (java.lang.String)(recoveredValue397));
                           int recoveredValue399 = (recoveredValue392 + 2);
                           int recoveredValue400 = recoveredValue399;
                           int recoveredValue401 = (int)(recoveredValue400);
                           int recoveredValue402 = (int)(recoveredValue400);
                           looprecoveredValue403: while (true) {
                              if (recoveredValue402 >= recoveredValue395) {
                                 int recoveredValue404 = recoveredValue395;
                                 int recoveredValue405 = (int)(recoveredValue392);
                                 int recoveredValue406 = (int)(recoveredValue404);
                                 recoveredValue337 = recoveredValue405;
                                 recoveredValue338 = recoveredValue406;
                                 continue looprecoveredValue339;
                              } else {
                                 char recoveredValue407 = ((java.lang.String)(recoveredValue23)).charAt((int)(recoveredValue401));
                                 if (recoveredValue407 == 45) {
                                    int recoveredValue408 = recoveredValue395;
                                    int recoveredValue409 = (int)(recoveredValue392);
                                    int recoveredValue410 = (int)(recoveredValue408);
                                    recoveredValue337 = recoveredValue409;
                                    recoveredValue338 = recoveredValue410;
                                    continue looprecoveredValue339;
                                 } else {
                                    int recoveredValue411 = recoveredValue401 + (1);
                                    char recoveredValue412 = ((java.lang.String)(recoveredValue23)).charAt((int)(recoveredValue401));
                                    java.lang.StringBuilder recoveredValue413 = ((java.lang.StringBuilder)(recoveredValue328)).append((char)(recoveredValue412));
                                    int recoveredValue414 = (int)(recoveredValue411);
                                    int recoveredValue415 = (int)(recoveredValue411);
                                    recoveredValue401 = recoveredValue414;
                                    recoveredValue402 = recoveredValue415;
                                    continue looprecoveredValue403;
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue416 = ((java.lang.String)(recoveredValue23)).length();
                  int recoveredValue417 = (recoveredValue416 - 1);
                  char recoveredValue418 = ((java.lang.String)(recoveredValue23)).charAt((int)(recoveredValue417));
                  if (recoveredValue418 != 41) {
                     java.lang.StringBuilder recoveredValue420 = new java.lang.StringBuilder();
                     java.lang.StringBuilder recoveredValue421 = recoveredValue420;
                     int recoveredValue422 = 0;
                     java.lang.String recoveredValue423 = "NUHR1RF$8RF$NSH";
                     java.lang.String recoveredValue424 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue423));
                     java.lang.String recoveredValue425 = recoveredValue424;
                     com.spire.presentation.packages.sprawha recoveredValue426 = com.spire.presentation.packages.sprruha.spr_u253F__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue23), (java.lang.String)(recoveredValue425), (int)(66));
                     com.spire.presentation.packages.sprawha recoveredValue427 = recoveredValue426;
                     java.util.Iterator recoveredValue428 = ((java.lang.Iterable)(recoveredValue426)).iterator();
                     java.util.Iterator recoveredValue429 = recoveredValue428;
                     int recoveredValue430 = (int)(recoveredValue26);
                     int recoveredValue431 = (int)(recoveredValue422);
                     looprecoveredValue432: while (true) {
                        boolean recoveredValue433 = ((java.util.Iterator)(recoveredValue429)).hasNext();
                        if ((recoveredValue433 ? 1 : 0) == 0) {
                           int recoveredValue460;
                           joinrecoveredValue434: {
                     if (recoveredValue431 == 0) {
                              recoveredValue460 = (int)(recoveredValue431);
                              break joinrecoveredValue434;
                           } else {
                              int recoveredValue436 = ((java.lang.String)(recoveredValue23)).length();
                              int recoveredValue437 = (recoveredValue436 - 1);
                              int recoveredValue444;
                              joinrecoveredValue438: {
                        if (recoveredValue431 >= recoveredValue437) {
                                 recoveredValue444 = (int)(recoveredValue431);
                                 break joinrecoveredValue438;
                              } else {
                                 char recoveredValue440 = ((java.lang.String)(recoveredValue23)).charAt((int)(recoveredValue431));
                                 if (recoveredValue440 != 42) {
                                    recoveredValue444 = (int)(recoveredValue431);
                                    break joinrecoveredValue438;
                                 } else {
                                    int recoveredValue442 = recoveredValue431 + (1);
                                    recoveredValue444 = (int)(recoveredValue442);
                                    break joinrecoveredValue438;
                                 }
                              }
                              }
                              int recoveredValue445 = ((java.lang.String)(recoveredValue23)).length();
                              int recoveredValue446 = (recoveredValue445 - recoveredValue444);
                              int recoveredValue447 = recoveredValue446;
                              java.lang.String recoveredValue448 = "r)";
                              java.lang.String recoveredValue449 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue448));
                              boolean recoveredValue450 = ((java.lang.String)(recoveredValue23)).endsWith((java.lang.String)(recoveredValue449));
                              int recoveredValue455;
                              joinrecoveredValue451: {
                        if ((recoveredValue450 ? 1 : 0) == 0) {
                                 recoveredValue455 = (int)(recoveredValue447);
                                 break joinrecoveredValue451;
                              } else {
                                 int recoveredValue453 = recoveredValue447 + (-2);
                                 recoveredValue455 = (int)(recoveredValue453);
                                 break joinrecoveredValue451;
                              }
                              }
                              int recoveredValue456 = (recoveredValue444 + recoveredValue455);
                              java.lang.String recoveredValue457 = ((java.lang.String)(recoveredValue23)).substring((int)(recoveredValue444), (int)(recoveredValue456));
                              java.lang.StringBuilder recoveredValue458 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue421), (java.lang.String)(recoveredValue457));
                              recoveredValue460 = (int)(recoveredValue444);
                              break joinrecoveredValue434;
                           }
                           }
                           int recoveredValue461 = ((java.lang.StringBuilder)(recoveredValue421)).length();
                           if (!(recoveredValue461 == 0)) {
                              java.lang.String recoveredValue462 = ((java.lang.StringBuilder)(recoveredValue421)).toString();
                              java.lang.String recoveredValue463 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(arg1), (java.lang.String)(recoveredValue462));
                              return (java.lang.String)(recoveredValue463);
                           }
                           java.lang.StringBuilder recoveredValue465 = new java.lang.StringBuilder();
                           int recoveredValue466 = (0 + recoveredValue430);
                           java.lang.String recoveredValue467 = ((java.lang.String)(recoveredValue23)).substring((int)(0), (int)(recoveredValue466));
                           java.lang.String recoveredValue468 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(arg1), (java.lang.String)(recoveredValue467));
                           java.lang.StringBuilder recoveredValue469 = ((java.lang.StringBuilder)(recoveredValue465)).insert((int)(0), (java.lang.String)(recoveredValue468));
                           int recoveredValue470 = (recoveredValue430 + 2);
                           int recoveredValue471 = (recoveredValue430 + 2);
                           int recoveredValue472 = (recoveredValue29 - recoveredValue430);
                           int recoveredValue473 = (recoveredValue472 - 2);
                           int recoveredValue474 = (recoveredValue471 + recoveredValue473);
                           java.lang.String recoveredValue475 = ((java.lang.String)(recoveredValue23)).substring((int)(recoveredValue470), (int)(recoveredValue474));
                           java.lang.StringBuilder recoveredValue476 = ((java.lang.StringBuilder)(recoveredValue469)).append((java.lang.String)(recoveredValue475));
                           java.lang.String recoveredValue477 = ((java.lang.StringBuilder)(recoveredValue476)).toString();
                           return (java.lang.String)(recoveredValue477);
                        } else {
                           java.lang.Object recoveredValue478 = ((java.util.Iterator)(recoveredValue429)).next();
                           com.spire.presentation.packages.sprxwha recoveredValue479 = (com.spire.presentation.packages.sprxwha)((java.lang.Object)(recoveredValue478));
                           com.spire.presentation.packages.sprxwha recoveredValue480 = recoveredValue479;
                           boolean recoveredValue481 = ((com.spire.presentation.packages.sprxwha)(recoveredValue479)).spr_u2587__u2019__uFEFF__u2014_();
                           if ((recoveredValue481 ? 1 : 0) == 0) {
                              int recoveredValue482 = (int)(recoveredValue430);
                              int recoveredValue483 = (int)(recoveredValue431);
                              recoveredValue430 = recoveredValue482;
                              recoveredValue431 = recoveredValue483;
                              continue looprecoveredValue432;
                           } else {
                              int recoveredValue484 = ((com.spire.presentation.packages.sprxwha)(recoveredValue480)).spr_u250D__uFEFF__u2014_();
                              int recoveredValue485 = recoveredValue484;
                              int recoveredValue486 = ((com.spire.presentation.packages.sprxwha)(recoveredValue480)).spr_u2031__u2013_();
                              int recoveredValue487 = (recoveredValue486 + recoveredValue485);
                              int recoveredValue488 = recoveredValue487;
                              int recoveredValue489 = (recoveredValue431 + recoveredValue485);
                              java.lang.String recoveredValue490 = ((java.lang.String)(recoveredValue23)).substring((int)(recoveredValue431), (int)(recoveredValue489));
                              java.lang.StringBuilder recoveredValue491 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue421), (java.lang.String)(recoveredValue490));
                              int recoveredValue492 = (recoveredValue485 + 2);
                              int recoveredValue493 = recoveredValue492;
                              int recoveredValue494 = (int)(recoveredValue493);
                              int recoveredValue495 = (int)(recoveredValue493);
                              looprecoveredValue496: while (true) {
                                 if (recoveredValue495 >= recoveredValue488) {
                                    int recoveredValue497 = recoveredValue488;
                                    int recoveredValue498 = (int)(recoveredValue485);
                                    int recoveredValue499 = (int)(recoveredValue497);
                                    recoveredValue430 = recoveredValue498;
                                    recoveredValue431 = recoveredValue499;
                                    continue looprecoveredValue432;
                                 } else {
                                    char recoveredValue500 = ((java.lang.String)(recoveredValue23)).charAt((int)(recoveredValue494));
                                    if (recoveredValue500 == 45) {
                                       int recoveredValue501 = recoveredValue488;
                                       int recoveredValue502 = (int)(recoveredValue485);
                                       int recoveredValue503 = (int)(recoveredValue501);
                                       recoveredValue430 = recoveredValue502;
                                       recoveredValue431 = recoveredValue503;
                                       continue looprecoveredValue432;
                                    } else {
                                       int recoveredValue504 = recoveredValue494 + (1);
                                       char recoveredValue505 = ((java.lang.String)(recoveredValue23)).charAt((int)(recoveredValue494));
                                       java.lang.StringBuilder recoveredValue506 = ((java.lang.StringBuilder)(recoveredValue421)).append((char)(recoveredValue505));
                                       int recoveredValue507 = (int)(recoveredValue504);
                                       int recoveredValue508 = (int)(recoveredValue504);
                                       recoveredValue494 = recoveredValue507;
                                       recoveredValue495 = recoveredValue508;
                                       continue looprecoveredValue496;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     java.lang.String recoveredValue509 = "\u0005_vYq qW\u0007)qW\u0007_pY\u0004,v$p.\u0004,qW\u0006-q-";
                     java.lang.String recoveredValue510 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue509));
                     java.lang.String recoveredValue511 = recoveredValue510;
                     com.spire.presentation.packages.sprruha recoveredValue513 = new com.spire.presentation.packages.sprruha((java.lang.String)(recoveredValue511), (int)(66));
                     com.spire.presentation.packages.sprruha recoveredValue514 = recoveredValue513;
                     com.spire.presentation.packages.sprxwha recoveredValue515 = ((com.spire.presentation.packages.sprruha)(recoveredValue513)).spr_u215A__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue23));
                     com.spire.presentation.packages.sprxwha recoveredValue516 = recoveredValue515;
                     com.spire.presentation.packages.spriuha recoveredValue517 = ((com.spire.presentation.packages.sprxwha)(recoveredValue515)).spr_u2120__uFE34__uFEFF__u2014_();
                     com.spire.presentation.packages.spriuha recoveredValue518 = recoveredValue517;
                     int recoveredValue519 = ((com.spire.presentation.packages.spriuha)(recoveredValue517)).spr_u2593__u00AC_();
                     if (!(recoveredValue519 != 1)) {
                        java.lang.StringBuilder recoveredValue521 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue522 = "(";
                        java.lang.StringBuilder recoveredValue523 = ((java.lang.StringBuilder)(recoveredValue521)).insert((int)(0), (java.lang.String)(recoveredValue522));
                        int recoveredValue524 = ((java.lang.String)(recoveredValue23)).length();
                        int recoveredValue525 = (recoveredValue524 - 2);
                        int recoveredValue526 = (1 + recoveredValue525);
                        java.lang.String recoveredValue527 = ((java.lang.String)(recoveredValue23)).substring((int)(1), (int)(recoveredValue526));
                        java.lang.String recoveredValue528 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(arg1), (java.lang.String)(recoveredValue527));
                        java.lang.StringBuilder recoveredValue529 = ((java.lang.StringBuilder)(recoveredValue523)).append((java.lang.String)(recoveredValue528));
                        java.lang.String recoveredValue530 = ")";
                        java.lang.StringBuilder recoveredValue531 = ((java.lang.StringBuilder)(recoveredValue529)).append((java.lang.String)(recoveredValue530));
                        java.lang.String recoveredValue532 = ((java.lang.StringBuilder)(recoveredValue531)).toString();
                        return (java.lang.String)(recoveredValue532);
                     }
                     java.lang.String recoveredValue533 = "";
                     java.lang.String recoveredValue534 = recoveredValue533;
                     int recoveredValue535 = 1;
                     java.lang.String recoveredValue536 = (java.lang.String)(recoveredValue534);
                     int recoveredValue537 = (int)(recoveredValue535);
                     int recoveredValue538 = (int)(1);
                     looprecoveredValue539: while (true) {
                        int recoveredValue540 = ((com.spire.presentation.packages.spriuha)(recoveredValue518)).spr_u2593__u00AC_();
                        if (recoveredValue538 >= recoveredValue540) {
                           java.lang.StringBuilder recoveredValue542 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue543 = "(";
                           java.lang.StringBuilder recoveredValue544 = ((java.lang.StringBuilder)(recoveredValue542)).insert((int)(0), (java.lang.String)(recoveredValue543));
                           java.lang.StringBuilder recoveredValue545 = ((java.lang.StringBuilder)(recoveredValue544)).append((java.lang.String)(recoveredValue536));
                           java.lang.String recoveredValue546 = ")";
                           java.lang.StringBuilder recoveredValue547 = ((java.lang.StringBuilder)(recoveredValue545)).append((java.lang.String)(recoveredValue546));
                           java.lang.String recoveredValue548 = ((java.lang.StringBuilder)(recoveredValue547)).toString();
                           return (java.lang.String)(recoveredValue548);
                        } else {
                           com.spire.presentation.packages.sprisha recoveredValue549 = ((com.spire.presentation.packages.spriuha)(recoveredValue518)).spr_u232C__u00A9_((int)(recoveredValue537));
                           java.lang.String recoveredValue550 = ((com.spire.presentation.packages.sprisha)(recoveredValue549)).spr_u2540_();
                           java.lang.String recoveredValue551 = recoveredValue550;
                           java.lang.String recoveredValue584;
                           joinrecoveredValue552: {
                     if (recoveredValue537 != 1) {
                              java.lang.String recoveredValue553 = "";
                              java.lang.String recoveredValue554 = " ";
                              java.lang.String recoveredValue555 = ((java.lang.String)(recoveredValue551)).replace((java.lang.CharSequence)(recoveredValue554), (java.lang.CharSequence)(null));
                              boolean recoveredValue556 = ((java.lang.String)(recoveredValue553)).equals((java.lang.Object)(recoveredValue555));
                              if ((recoveredValue556 ? 1 : 0) == 0) {
                                 java.lang.String recoveredValue557 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(arg1), (java.lang.String)(recoveredValue551));
                                 java.lang.String recoveredValue558 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue536), (java.lang.String)(recoveredValue557));
                                 java.lang.String recoveredValue559 = recoveredValue558;
                                 recoveredValue584 = (java.lang.String)(recoveredValue559);
                                 break joinrecoveredValue552;
                              } else {
                                 java.lang.String recoveredValue561 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue536), (java.lang.String)(recoveredValue551));
                                 java.lang.String recoveredValue562 = recoveredValue561;
                                 recoveredValue584 = (java.lang.String)(recoveredValue562);
                                 break joinrecoveredValue552;
                              }
                           } else {
                              char recoveredValue564 = ((java.lang.String)(recoveredValue551)).charAt((int)(1));
                              if (recoveredValue564 != 36) {
                                 java.lang.String recoveredValue565 = "";
                                 java.lang.String recoveredValue566 = " ";
                                 java.lang.String recoveredValue567 = ((java.lang.String)(recoveredValue551)).replace((java.lang.CharSequence)(recoveredValue566), (java.lang.CharSequence)(null));
                                 boolean recoveredValue568 = ((java.lang.String)(recoveredValue565)).equals((java.lang.Object)(recoveredValue567));
                                 if ((recoveredValue568 ? 1 : 0) == 0) {
                                    java.lang.String recoveredValue569 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(arg1), (java.lang.String)(recoveredValue551));
                                    java.lang.String recoveredValue570 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue536), (java.lang.String)(recoveredValue569));
                                    java.lang.String recoveredValue571 = recoveredValue570;
                                    recoveredValue584 = (java.lang.String)(recoveredValue571);
                                    break joinrecoveredValue552;
                                 } else {
                                    java.lang.String recoveredValue573 = com.spire.presentation.packages.sprraia.spr_u2519__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue536), (java.lang.String)(recoveredValue551));
                                    java.lang.String recoveredValue574 = recoveredValue573;
                                    recoveredValue584 = (java.lang.String)(recoveredValue574);
                                    break joinrecoveredValue552;
                                 }
                              } else {
                                 int recoveredValue576 = ((java.lang.String)(recoveredValue551)).length();
                                 if (recoveredValue576 <= 3) {
                                    recoveredValue584 = (java.lang.String)(recoveredValue536);
                                    break joinrecoveredValue552;
                                 } else {
                                    char recoveredValue578 = ((java.lang.String)(recoveredValue551)).charAt((int)(3));
                                    if (recoveredValue578 != 45) {
                                       recoveredValue584 = (java.lang.String)(recoveredValue536);
                                       break joinrecoveredValue552;
                                    } else {
                                       char recoveredValue580 = ((java.lang.String)(recoveredValue551)).charAt((int)(2));
                                       java.lang.String recoveredValue581 = com.spire.presentation.packages.sprraia.spr_u2501__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue536), (char)(recoveredValue580));
                                       java.lang.String recoveredValue582 = recoveredValue581;
                                       recoveredValue584 = (java.lang.String)(recoveredValue582);
                                       break joinrecoveredValue552;
                                    }
                                 }
                              }
                           }
                           }
                           int recoveredValue585 = recoveredValue537 + (1);
                           java.lang.String recoveredValue586 = (java.lang.String)(recoveredValue584);
                           int recoveredValue587 = (int)(recoveredValue585);
                           int recoveredValue588 = (int)(recoveredValue585);
                           recoveredValue536 = recoveredValue586;
                           recoveredValue537 = recoveredValue587;
                           recoveredValue538 = recoveredValue588;
                           continue looprecoveredValue539;
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue589 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
            java.lang.String recoveredValue598;
            joinrecoveredValue590: {
      if (recoveredValue589 != 0) {
               recoveredValue598 = (java.lang.String)(recoveredValue23);
               break joinrecoveredValue590;
            } else {
               java.lang.String recoveredValue592 = "*";
               java.lang.String recoveredValue593 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue592));
               java.lang.String recoveredValue594 = "";
               java.lang.String recoveredValue595 = ((java.lang.String)(recoveredValue23)).replace((java.lang.CharSequence)(recoveredValue593), (java.lang.CharSequence)(recoveredValue594));
               java.lang.String recoveredValue596 = recoveredValue595;
               recoveredValue598 = (java.lang.String)(recoveredValue596);
               break joinrecoveredValue590;
            }
            }
            java.lang.String recoveredValue599 = com.spire.presentation.packages.sprrbba.spr_u2583__u322B__u20E1_((java.lang.String)(recoveredValue598));
            java.lang.String recoveredValue600 = recoveredValue599;
            java.lang.String recoveredValue601 = com.spire.presentation.packages.sprrbba.spr_u2031_;
            boolean recoveredValue602 = com.spire.presentation.packages.sprruha.spr_u250B__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue599), (java.lang.String)(recoveredValue601), (int)(66));
            if (!((recoveredValue602 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprgtja recoveredValue603 = com.spire.presentation.packages.sprrbba.spr_u257D__u322B__u20E1_((double)(arg1), (boolean)(arg2));
               com.spire.presentation.packages.sprgtja recoveredValue604 = recoveredValue603;
               java.lang.String recoveredValue605 = ((com.spire.presentation.packages.sprgtja)(recoveredValue603)).spr_u21C6__u2030_((java.lang.String)(recoveredValue598));
               return (java.lang.String)(recoveredValue605);
            }
            java.lang.String recoveredValue606 = "ChJhVlH";
            java.lang.String recoveredValue607 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue606));
            java.lang.String recoveredValue608 = ((java.lang.String)(recoveredValue598)).toUpperCase();
            boolean recoveredValue609 = ((java.lang.String)(recoveredValue607)).equals((java.lang.Object)(recoveredValue608));
            if ((recoveredValue609 ? 1 : 0) != 0) {
               java.lang.StringBuilder recoveredValue611 = new java.lang.StringBuilder();
               java.lang.StringBuilder recoveredValue612 = ((java.lang.StringBuilder)(recoveredValue611)).append((double)(arg1));
               java.lang.String recoveredValue613 = "";
               java.lang.StringBuilder recoveredValue614 = ((java.lang.StringBuilder)(recoveredValue612)).append((java.lang.String)(recoveredValue613));
               java.lang.String recoveredValue615 = ((java.lang.StringBuilder)(recoveredValue614)).toString();
               return (java.lang.String)(recoveredValue615);
            } else {
               java.lang.String recoveredValue616 = "U";
               java.lang.String recoveredValue617 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue616));
               boolean recoveredValue618 = ((java.lang.String)(recoveredValue617)).equals((java.lang.Object)(recoveredValue598));
               if (!((recoveredValue618 ? 1 : 0) == 0)) {
                  java.lang.StringBuilder recoveredValue620 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue621 = ((java.lang.StringBuilder)(recoveredValue620)).append((double)(arg1));
                  java.lang.String recoveredValue622 = "";
                  java.lang.StringBuilder recoveredValue623 = ((java.lang.StringBuilder)(recoveredValue621)).append((java.lang.String)(recoveredValue622));
                  java.lang.String recoveredValue624 = ((java.lang.StringBuilder)(recoveredValue623)).toString();
                  return (java.lang.String)(recoveredValue624);
               }
               java.lang.String recoveredValue625 = "\u000f#";
               java.lang.String recoveredValue626 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue625));
               int recoveredValue627 = ((java.lang.String)(recoveredValue598)).indexOf((java.lang.String)(recoveredValue626));
               if (!(recoveredValue627 == -1)) {
                  java.lang.String recoveredValue628 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(arg1), (java.lang.String)(recoveredValue598));
                  return (java.lang.String)(recoveredValue628);
               }
               java.lang.String recoveredValue629 = "7";
               java.lang.String recoveredValue630 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue629));
               int recoveredValue631 = ((java.lang.String)(recoveredValue598)).indexOf((java.lang.String)(recoveredValue630));
               int recoveredValue632 = recoveredValue631;
               if (recoveredValue631 == -1) {
                  java.lang.String recoveredValue633 = com.spire.presentation.packages.sprrbba.spr_u2018__u322B__u20E1_((java.lang.String)(recoveredValue598), (double)(arg1));
                  return (java.lang.String)(recoveredValue633);
               } else {
                  java.lang.StringBuilder recoveredValue635 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue636 = recoveredValue635;
                  int recoveredValue637 = 0;
                  int recoveredValue638 = 0;
                  int recoveredValue639 = (int)(recoveredValue637);
                  int recoveredValue640 = (int)(recoveredValue638);
                  int recoveredValue641 = (int)(0);
                  looprecoveredValue642: while (true) {
                     int recoveredValue643 = ((java.lang.String)(recoveredValue598)).length();
                     if (recoveredValue641 >= recoveredValue643) {
                        int recoveredValue644 = ((java.lang.String)(recoveredValue598)).length();
                        joinrecoveredValue645: {
                  if (recoveredValue639 >= recoveredValue644) {
                           
                           break joinrecoveredValue645;
                        } else {
                           int recoveredValue647 = (arg1 < 0.0D ? -1 : arg1 == 0.0D ? 0 : 1);
                           if (recoveredValue647 >= 0) {
                              java.lang.String recoveredValue648 = ((java.lang.String)(recoveredValue598)).substring((int)(recoveredValue639));
                              java.lang.String recoveredValue649 = com.spire.presentation.packages.sprrbba.spr_u2018__u322B__u20E1_((java.lang.String)(recoveredValue648), (double)(arg1));
                              java.lang.StringBuilder recoveredValue650 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue636), (java.lang.String)(recoveredValue649));
                              
                              break joinrecoveredValue645;
                           } else {
                              java.lang.StringBuilder recoveredValue652 = ((java.lang.StringBuilder)(recoveredValue636)).insert((int)(0), (char)((char)(45)));
                              java.lang.String recoveredValue653 = ((java.lang.String)(recoveredValue598)).substring((int)(recoveredValue639));
                              double recoveredValue654 = -(arg1);
                              java.lang.String recoveredValue655 = com.spire.presentation.packages.sprrbba.spr_u2018__u322B__u20E1_((java.lang.String)(recoveredValue653), (double)(recoveredValue654));
                              java.lang.StringBuilder recoveredValue656 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue636), (java.lang.String)(recoveredValue655));
                              
                              break joinrecoveredValue645;
                           }
                        }
                        }
                        java.lang.String recoveredValue658 = ((java.lang.StringBuilder)(recoveredValue636)).toString();
                        return (java.lang.String)(recoveredValue658);
                     } else {
                        char recoveredValue659 = ((java.lang.String)(recoveredValue598)).charAt((int)(recoveredValue640));
                        if (recoveredValue659 != 34) {
                           int recoveredValue660 = recoveredValue640 + (1);
                           int recoveredValue661 = (int)(recoveredValue639);
                           int recoveredValue662 = (int)(recoveredValue660);
                           int recoveredValue663 = (int)(recoveredValue660);
                           recoveredValue639 = recoveredValue661;
                           recoveredValue640 = recoveredValue662;
                           recoveredValue641 = recoveredValue663;
                           continue looprecoveredValue642;
                        } else {
                           joinrecoveredValue664: {
                     if (recoveredValue639 >= recoveredValue640) {
                              
                              break joinrecoveredValue664;
                           } else {
                              int recoveredValue666 = (recoveredValue640 - recoveredValue639);
                              int recoveredValue667 = (recoveredValue639 + recoveredValue666);
                              java.lang.String recoveredValue668 = ((java.lang.String)(recoveredValue598)).substring((int)(recoveredValue639), (int)(recoveredValue667));
                              java.lang.String recoveredValue669 = com.spire.presentation.packages.sprrbba.spr_u2018__u322B__u20E1_((java.lang.String)(recoveredValue668), (double)(arg1));
                              java.lang.StringBuilder recoveredValue670 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue636), (java.lang.String)(recoveredValue669));
                              
                              break joinrecoveredValue664;
                           }
                           }
                           int recoveredValue672 = recoveredValue640 + (1);
                           int recoveredValue673 = (int)(recoveredValue639);
                           int recoveredValue674 = (int)(recoveredValue672);
                           int recoveredValue675 = (int)(recoveredValue672);
                           looprecoveredValue676: while (true) {
                              int recoveredValue677 = ((java.lang.String)(recoveredValue598)).length();
                              if (recoveredValue675 >= recoveredValue677) {
                                 int recoveredValue678 = recoveredValue674 + (1);
                                 int recoveredValue679 = (int)(recoveredValue673);
                                 int recoveredValue680 = (int)(recoveredValue678);
                                 int recoveredValue681 = (int)(recoveredValue678);
                                 recoveredValue639 = recoveredValue679;
                                 recoveredValue640 = recoveredValue680;
                                 recoveredValue641 = recoveredValue681;
                                 continue looprecoveredValue642;
                              } else {
                                 char recoveredValue682 = ((java.lang.String)(recoveredValue598)).charAt((int)(recoveredValue674));
                                 if (recoveredValue682 != 34) {
                                    int recoveredValue683 = recoveredValue674 + (1);
                                    char recoveredValue684 = ((java.lang.String)(recoveredValue598)).charAt((int)(recoveredValue674));
                                    java.lang.StringBuilder recoveredValue685 = ((java.lang.StringBuilder)(recoveredValue636)).append((char)(recoveredValue684));
                                    int recoveredValue686 = (int)(recoveredValue673);
                                    int recoveredValue687 = (int)(recoveredValue683);
                                    int recoveredValue688 = (int)(recoveredValue683);
                                    recoveredValue673 = recoveredValue686;
                                    recoveredValue674 = recoveredValue687;
                                    recoveredValue675 = recoveredValue688;
                                    continue looprecoveredValue676;
                                 } else {
                                    int recoveredValue689 = (recoveredValue674 + 1);
                                    int recoveredValue690 = recoveredValue689;
                                    int recoveredValue691 = recoveredValue674 + (1);
                                    int recoveredValue692 = (int)(recoveredValue690);
                                    int recoveredValue693 = (int)(recoveredValue691);
                                    int recoveredValue694 = (int)(recoveredValue691);
                                    recoveredValue639 = recoveredValue692;
                                    recoveredValue640 = recoveredValue693;
                                    recoveredValue641 = recoveredValue694;
                                    continue looprecoveredValue642;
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

   private static boolean spr_u257B__u25A7_(java.lang.String arg0) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         java.lang.String recoveredValue0 = "";
         boolean recoveredValue1 = ((java.lang.String)(recoveredValue0)).equals((java.lang.Object)(arg0));
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            return ((0 & 1) != 0);
         }
         java.lang.String recoveredValue2 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(arg0));
         java.lang.String recoveredValue3 = recoveredValue2;
         int recoveredValue4 = ((java.lang.String)(recoveredValue2)).length();
         if (!(recoveredValue4 != 0)) {
            return ((0 & 1) != 0);
         }
         int recoveredValue5 = 0;
         int recoveredValue6 = 0;
         int recoveredValue7 = 0;
         com.spire.presentation.packages.sprvfja recoveredValue8 = com.spire.presentation.packages.sprnhba.spr_u2583__u322F__u20E0_();
         com.spire.presentation.packages.sprxija recoveredValue9 = ((com.spire.presentation.packages.sprvfja)(recoveredValue8)).spr_u2156__u322C__u20DD_();
         java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprxija)(recoveredValue9)).spr_u233C__u232C__uFEFF__u2014_();
         char recoveredValue11 = ((java.lang.String)(recoveredValue10)).charAt((int)(0));
         char recoveredValue12 = recoveredValue11;
         int recoveredValue13 = -1;
         int recoveredValue14 = 0;
         int recoveredValue15 = (int)(recoveredValue5);
         int recoveredValue16 = (int)(recoveredValue6);
         int recoveredValue17 = (int)(recoveredValue7);
         int recoveredValue18 = (int)(recoveredValue13);
         int recoveredValue19 = (int)(recoveredValue14);
         int recoveredValue20 = (int)(0);
         looprecoveredValue21: while (true) {
            int recoveredValue22 = ((java.lang.String)(recoveredValue3)).length();
            if (recoveredValue20 >= recoveredValue22) {
               return ((recoveredValue17 & 1) != 0);
            } else {
               char recoveredValue23 = ((java.lang.String)(recoveredValue3)).charAt((int)(recoveredValue19));
               if (recoveredValue23 < 48) {
                  char recoveredValue24 = ((java.lang.String)(recoveredValue3)).charAt((int)(recoveredValue19));
                  if (recoveredValue24 == recoveredValue12) {
                     int recoveredValue25 = recoveredValue15 + (1);
                     if (recoveredValue25 > 1) {
                        return ((0 & 1) != 0);
                     } else {
                        int recoveredValue26 = ((java.lang.String)(recoveredValue3)).length();
                        if (!(recoveredValue26 != 1)) {
                           return ((0 & 1) != 0);
                        }
                        int recoveredValue27 = recoveredValue19 + (1);
                        int recoveredValue28 = (int)(recoveredValue25);
                        int recoveredValue29 = (int)(recoveredValue16);
                        int recoveredValue30 = (int)(recoveredValue17);
                        int recoveredValue31 = (int)(recoveredValue18);
                        int recoveredValue32 = (int)(recoveredValue27);
                        int recoveredValue33 = (int)(recoveredValue27);
                        recoveredValue15 = recoveredValue28;
                        recoveredValue16 = recoveredValue29;
                        recoveredValue17 = recoveredValue30;
                        recoveredValue18 = recoveredValue31;
                        recoveredValue19 = recoveredValue32;
                        recoveredValue20 = recoveredValue33;
                        continue looprecoveredValue21;
                     }
                  } else {
                     char recoveredValue34 = ((java.lang.String)(recoveredValue3)).charAt((int)(recoveredValue19));
                     if (recoveredValue34 != 46) {
                        char recoveredValue35 = ((java.lang.String)(recoveredValue3)).charAt((int)(recoveredValue19));
                        switch ((int)(recoveredValue35)) {
                           case 43: case 45: {
                           int recoveredValue36 = (int)(recoveredValue19);
                           looprecoveredValue37: while (true) {
                              if (0 != 0) {
                                 int recoveredValue38 = (int)(recoveredValue36);
                                 recoveredValue36 = recoveredValue38;
                                 continue looprecoveredValue37;
                              } else {
                                 if (recoveredValue36 != 0) {
                                    return ((0 & 1) != 0);
                                 } else {
                                    int recoveredValue39 = ((java.lang.String)(recoveredValue3)).length();
                                    if (!(recoveredValue39 != 1)) {
                                       return ((0 & 1) != 0);
                                    }
                                    int recoveredValue40 = recoveredValue19 + (1);
                                    int recoveredValue41 = (int)(recoveredValue15);
                                    int recoveredValue42 = (int)(recoveredValue16);
                                    int recoveredValue43 = (int)(recoveredValue17);
                                    int recoveredValue44 = (int)(recoveredValue18);
                                    int recoveredValue45 = (int)(recoveredValue40);
                                    int recoveredValue46 = (int)(recoveredValue40);
                                    recoveredValue15 = recoveredValue41;
                                    recoveredValue16 = recoveredValue42;
                                    recoveredValue17 = recoveredValue43;
                                    recoveredValue18 = recoveredValue44;
                                    recoveredValue19 = recoveredValue45;
                                    recoveredValue20 = recoveredValue46;
                                    continue looprecoveredValue21;
                                 }
                              }
                           }
                           }
                           case 69: {
                           int recoveredValue47 = ((java.lang.String)(recoveredValue3)).length();
                           if (recoveredValue47 == 1) {
                              return ((0 & 1) != 0);
                           } else {
                              if (recoveredValue19 == 0) {
                                 return ((0 & 1) != 0);
                              } else {
                                 int recoveredValue48 = ((java.lang.String)(recoveredValue3)).length();
                                 int recoveredValue49 = (recoveredValue48 - 3);
                                 if (!(recoveredValue19 <= recoveredValue49)) {
                                    return ((0 & 1) != 0);
                                 }
                                 int recoveredValue50 = (recoveredValue19 + 1);
                                 char recoveredValue51 = ((java.lang.String)(recoveredValue3)).charAt((int)(recoveredValue50));
                                 if (recoveredValue51 == 43) {
                                    int recoveredValue52 = recoveredValue16 + (1);
                                    if (!(recoveredValue52 <= 1)) {
                                       return ((0 & 1) != 0);
                                    }
                                    int recoveredValue53 = recoveredValue19 + (1);
                                    int recoveredValue54 = recoveredValue53 + (1);
                                    int recoveredValue55 = (int)(recoveredValue15);
                                    int recoveredValue56 = (int)(recoveredValue52);
                                    int recoveredValue57 = (int)(recoveredValue17);
                                    int recoveredValue58 = (int)(recoveredValue18);
                                    int recoveredValue59 = (int)(recoveredValue54);
                                    int recoveredValue60 = (int)(recoveredValue54);
                                    recoveredValue15 = recoveredValue55;
                                    recoveredValue16 = recoveredValue56;
                                    recoveredValue17 = recoveredValue57;
                                    recoveredValue18 = recoveredValue58;
                                    recoveredValue19 = recoveredValue59;
                                    recoveredValue20 = recoveredValue60;
                                    continue looprecoveredValue21;
                                 } else {
                                    int recoveredValue61 = (recoveredValue19 + 1);
                                    char recoveredValue62 = ((java.lang.String)(recoveredValue3)).charAt((int)(recoveredValue61));
                                    if (!(recoveredValue62 == 45)) {
                                       return ((0 & 1) != 0);
                                    }
                                    int recoveredValue63 = recoveredValue16 + (1);
                                    if (!(recoveredValue63 <= 1)) {
                                       return ((0 & 1) != 0);
                                    }
                                    int recoveredValue64 = recoveredValue19 + (1);
                                    int recoveredValue65 = recoveredValue64 + (1);
                                    int recoveredValue66 = (int)(recoveredValue15);
                                    int recoveredValue67 = (int)(recoveredValue63);
                                    int recoveredValue68 = (int)(recoveredValue17);
                                    int recoveredValue69 = (int)(recoveredValue18);
                                    int recoveredValue70 = (int)(recoveredValue65);
                                    int recoveredValue71 = (int)(recoveredValue65);
                                    recoveredValue15 = recoveredValue66;
                                    recoveredValue16 = recoveredValue67;
                                    recoveredValue17 = recoveredValue68;
                                    recoveredValue18 = recoveredValue69;
                                    recoveredValue19 = recoveredValue70;
                                    recoveredValue20 = recoveredValue71;
                                    continue looprecoveredValue21;
                                 }
                              }
                           }
                           }
                           default: {
                           if (!(recoveredValue15 == 0)) {
                              return ((0 & 1) != 0);
                           }
                           char recoveredValue72 = ((java.lang.String)(recoveredValue3)).charAt((int)(recoveredValue19));
                           com.spire.presentation.packages.sprvfja recoveredValue73 = com.spire.presentation.packages.sprvfja.spr_u25A9__u2528_();
                           com.spire.presentation.packages.sprxija recoveredValue74 = ((com.spire.presentation.packages.sprvfja)(recoveredValue73)).spr_u2156__u322C__u20DD_();
                           java.lang.String recoveredValue75 = ((com.spire.presentation.packages.sprxija)(recoveredValue74)).spr_u2031__u232C__uFEFF__u2014_();
                           char recoveredValue76 = ((java.lang.String)(recoveredValue75)).charAt((int)(0));
                           if (recoveredValue72 != recoveredValue76) {
                              return ((0 & 1) != 0);
                           } else {
                              if (recoveredValue18 == -1) {
                                 int recoveredValue77 = recoveredValue19;
                                 int recoveredValue78 = (recoveredValue19 + 3);
                                 int recoveredValue79 = ((java.lang.String)(recoveredValue3)).length();
                                 if (!(recoveredValue78 < recoveredValue79)) {
                                    return ((0 & 1) != 0);
                                 }
                                 int recoveredValue80 = recoveredValue19 + (1);
                                 int recoveredValue81 = (int)(recoveredValue15);
                                 int recoveredValue82 = (int)(recoveredValue16);
                                 int recoveredValue83 = (int)(recoveredValue17);
                                 int recoveredValue84 = (int)(recoveredValue77);
                                 int recoveredValue85 = (int)(recoveredValue80);
                                 int recoveredValue86 = (int)(recoveredValue80);
                                 recoveredValue15 = recoveredValue81;
                                 recoveredValue16 = recoveredValue82;
                                 recoveredValue17 = recoveredValue83;
                                 recoveredValue18 = recoveredValue84;
                                 recoveredValue19 = recoveredValue85;
                                 recoveredValue20 = recoveredValue86;
                                 continue looprecoveredValue21;
                              } else {
                                 int recoveredValue87 = (recoveredValue19 - recoveredValue18);
                                 if (!(recoveredValue87 > 3)) {
                                    return ((0 & 1) != 0);
                                 }
                                 int recoveredValue88 = recoveredValue19;
                                 int recoveredValue89 = (recoveredValue19 + 3);
                                 int recoveredValue90 = ((java.lang.String)(recoveredValue3)).length();
                                 if (!(recoveredValue89 < recoveredValue90)) {
                                    return ((0 & 1) != 0);
                                 }
                                 int recoveredValue91 = recoveredValue19 + (1);
                                 int recoveredValue92 = (int)(recoveredValue15);
                                 int recoveredValue93 = (int)(recoveredValue16);
                                 int recoveredValue94 = (int)(recoveredValue17);
                                 int recoveredValue95 = (int)(recoveredValue88);
                                 int recoveredValue96 = (int)(recoveredValue91);
                                 int recoveredValue97 = (int)(recoveredValue91);
                                 recoveredValue15 = recoveredValue92;
                                 recoveredValue16 = recoveredValue93;
                                 recoveredValue17 = recoveredValue94;
                                 recoveredValue18 = recoveredValue95;
                                 recoveredValue19 = recoveredValue96;
                                 recoveredValue20 = recoveredValue97;
                                 continue looprecoveredValue21;
                              }
                           }
                           }
                        }
                     } else {
                        int recoveredValue98 = recoveredValue15 + (1);
                        if (recoveredValue98 > 1) {
                           return ((0 & 1) != 0);
                        } else {
                           int recoveredValue99 = ((java.lang.String)(recoveredValue3)).length();
                           if (!(recoveredValue99 != 1)) {
                              return ((0 & 1) != 0);
                           }
                           int recoveredValue100 = recoveredValue19 + (1);
                           int recoveredValue101 = (int)(recoveredValue98);
                           int recoveredValue102 = (int)(recoveredValue16);
                           int recoveredValue103 = (int)(recoveredValue17);
                           int recoveredValue104 = (int)(recoveredValue18);
                           int recoveredValue105 = (int)(recoveredValue100);
                           int recoveredValue106 = (int)(recoveredValue100);
                           recoveredValue15 = recoveredValue101;
                           recoveredValue16 = recoveredValue102;
                           recoveredValue17 = recoveredValue103;
                           recoveredValue18 = recoveredValue104;
                           recoveredValue19 = recoveredValue105;
                           recoveredValue20 = recoveredValue106;
                           continue looprecoveredValue21;
                        }
                     }
                  }
               } else {
                  char recoveredValue107 = ((java.lang.String)(recoveredValue3)).charAt((int)(recoveredValue19));
                  if (recoveredValue107 <= 57) {
                     int recoveredValue108 = 1;
                     int recoveredValue109 = recoveredValue19 + (1);
                     int recoveredValue110 = (int)(recoveredValue15);
                     int recoveredValue111 = (int)(recoveredValue16);
                     int recoveredValue112 = (int)(recoveredValue108);
                     int recoveredValue113 = (int)(recoveredValue18);
                     int recoveredValue114 = (int)(recoveredValue109);
                     int recoveredValue115 = (int)(recoveredValue109);
                     recoveredValue15 = recoveredValue110;
                     recoveredValue16 = recoveredValue111;
                     recoveredValue17 = recoveredValue112;
                     recoveredValue18 = recoveredValue113;
                     recoveredValue19 = recoveredValue114;
                     recoveredValue20 = recoveredValue115;
                     continue looprecoveredValue21;
                  } else {
                     char recoveredValue116 = ((java.lang.String)(recoveredValue3)).charAt((int)(recoveredValue19));
                     if (recoveredValue116 == recoveredValue12) {
                        int recoveredValue117 = recoveredValue15 + (1);
                        if (recoveredValue117 > 1) {
                           return ((0 & 1) != 0);
                        } else {
                           int recoveredValue118 = ((java.lang.String)(recoveredValue3)).length();
                           if (!(recoveredValue118 != 1)) {
                              return ((0 & 1) != 0);
                           }
                           int recoveredValue119 = recoveredValue19 + (1);
                           int recoveredValue120 = (int)(recoveredValue117);
                           int recoveredValue121 = (int)(recoveredValue16);
                           int recoveredValue122 = (int)(recoveredValue17);
                           int recoveredValue123 = (int)(recoveredValue18);
                           int recoveredValue124 = (int)(recoveredValue119);
                           int recoveredValue125 = (int)(recoveredValue119);
                           recoveredValue15 = recoveredValue120;
                           recoveredValue16 = recoveredValue121;
                           recoveredValue17 = recoveredValue122;
                           recoveredValue18 = recoveredValue123;
                           recoveredValue19 = recoveredValue124;
                           recoveredValue20 = recoveredValue125;
                           continue looprecoveredValue21;
                        }
                     } else {
                        char recoveredValue126 = ((java.lang.String)(recoveredValue3)).charAt((int)(recoveredValue19));
                        if (recoveredValue126 != 46) {
                           char recoveredValue127 = ((java.lang.String)(recoveredValue3)).charAt((int)(recoveredValue19));
                           switch ((int)(recoveredValue127)) {
                              case 43: case 45: {
                              int recoveredValue128 = (int)(recoveredValue19);
                              looprecoveredValue129: while (true) {
                                 if (0 != 0) {
                                    int recoveredValue130 = (int)(recoveredValue128);
                                    recoveredValue128 = recoveredValue130;
                                    continue looprecoveredValue129;
                                 } else {
                                    if (recoveredValue128 != 0) {
                                       return ((0 & 1) != 0);
                                    } else {
                                       int recoveredValue131 = ((java.lang.String)(recoveredValue3)).length();
                                       if (!(recoveredValue131 != 1)) {
                                          return ((0 & 1) != 0);
                                       }
                                       int recoveredValue132 = recoveredValue19 + (1);
                                       int recoveredValue133 = (int)(recoveredValue15);
                                       int recoveredValue134 = (int)(recoveredValue16);
                                       int recoveredValue135 = (int)(recoveredValue17);
                                       int recoveredValue136 = (int)(recoveredValue18);
                                       int recoveredValue137 = (int)(recoveredValue132);
                                       int recoveredValue138 = (int)(recoveredValue132);
                                       recoveredValue15 = recoveredValue133;
                                       recoveredValue16 = recoveredValue134;
                                       recoveredValue17 = recoveredValue135;
                                       recoveredValue18 = recoveredValue136;
                                       recoveredValue19 = recoveredValue137;
                                       recoveredValue20 = recoveredValue138;
                                       continue looprecoveredValue21;
                                    }
                                 }
                              }
                              }
                              case 69: {
                              int recoveredValue139 = ((java.lang.String)(recoveredValue3)).length();
                              if (recoveredValue139 == 1) {
                                 return ((0 & 1) != 0);
                              } else {
                                 if (recoveredValue19 == 0) {
                                    return ((0 & 1) != 0);
                                 } else {
                                    int recoveredValue140 = ((java.lang.String)(recoveredValue3)).length();
                                    int recoveredValue141 = (recoveredValue140 - 3);
                                    if (!(recoveredValue19 <= recoveredValue141)) {
                                       return ((0 & 1) != 0);
                                    }
                                    int recoveredValue142 = (recoveredValue19 + 1);
                                    char recoveredValue143 = ((java.lang.String)(recoveredValue3)).charAt((int)(recoveredValue142));
                                    if (recoveredValue143 == 43) {
                                       int recoveredValue144 = recoveredValue16 + (1);
                                       if (!(recoveredValue144 <= 1)) {
                                          return ((0 & 1) != 0);
                                       }
                                       int recoveredValue145 = recoveredValue19 + (1);
                                       int recoveredValue146 = recoveredValue145 + (1);
                                       int recoveredValue147 = (int)(recoveredValue15);
                                       int recoveredValue148 = (int)(recoveredValue144);
                                       int recoveredValue149 = (int)(recoveredValue17);
                                       int recoveredValue150 = (int)(recoveredValue18);
                                       int recoveredValue151 = (int)(recoveredValue146);
                                       int recoveredValue152 = (int)(recoveredValue146);
                                       recoveredValue15 = recoveredValue147;
                                       recoveredValue16 = recoveredValue148;
                                       recoveredValue17 = recoveredValue149;
                                       recoveredValue18 = recoveredValue150;
                                       recoveredValue19 = recoveredValue151;
                                       recoveredValue20 = recoveredValue152;
                                       continue looprecoveredValue21;
                                    } else {
                                       int recoveredValue153 = (recoveredValue19 + 1);
                                       char recoveredValue154 = ((java.lang.String)(recoveredValue3)).charAt((int)(recoveredValue153));
                                       if (!(recoveredValue154 == 45)) {
                                          return ((0 & 1) != 0);
                                       }
                                       int recoveredValue155 = recoveredValue16 + (1);
                                       if (!(recoveredValue155 <= 1)) {
                                          return ((0 & 1) != 0);
                                       }
                                       int recoveredValue156 = recoveredValue19 + (1);
                                       int recoveredValue157 = recoveredValue156 + (1);
                                       int recoveredValue158 = (int)(recoveredValue15);
                                       int recoveredValue159 = (int)(recoveredValue155);
                                       int recoveredValue160 = (int)(recoveredValue17);
                                       int recoveredValue161 = (int)(recoveredValue18);
                                       int recoveredValue162 = (int)(recoveredValue157);
                                       int recoveredValue163 = (int)(recoveredValue157);
                                       recoveredValue15 = recoveredValue158;
                                       recoveredValue16 = recoveredValue159;
                                       recoveredValue17 = recoveredValue160;
                                       recoveredValue18 = recoveredValue161;
                                       recoveredValue19 = recoveredValue162;
                                       recoveredValue20 = recoveredValue163;
                                       continue looprecoveredValue21;
                                    }
                                 }
                              }
                              }
                              default: {
                              if (!(recoveredValue15 == 0)) {
                                 return ((0 & 1) != 0);
                              }
                              char recoveredValue164 = ((java.lang.String)(recoveredValue3)).charAt((int)(recoveredValue19));
                              com.spire.presentation.packages.sprvfja recoveredValue165 = com.spire.presentation.packages.sprvfja.spr_u25A9__u2528_();
                              com.spire.presentation.packages.sprxija recoveredValue166 = ((com.spire.presentation.packages.sprvfja)(recoveredValue165)).spr_u2156__u322C__u20DD_();
                              java.lang.String recoveredValue167 = ((com.spire.presentation.packages.sprxija)(recoveredValue166)).spr_u2031__u232C__uFEFF__u2014_();
                              char recoveredValue168 = ((java.lang.String)(recoveredValue167)).charAt((int)(0));
                              if (recoveredValue164 != recoveredValue168) {
                                 return ((0 & 1) != 0);
                              } else {
                                 if (recoveredValue18 == -1) {
                                    int recoveredValue169 = recoveredValue19;
                                    int recoveredValue170 = (recoveredValue19 + 3);
                                    int recoveredValue171 = ((java.lang.String)(recoveredValue3)).length();
                                    if (!(recoveredValue170 < recoveredValue171)) {
                                       return ((0 & 1) != 0);
                                    }
                                    int recoveredValue172 = recoveredValue19 + (1);
                                    int recoveredValue173 = (int)(recoveredValue15);
                                    int recoveredValue174 = (int)(recoveredValue16);
                                    int recoveredValue175 = (int)(recoveredValue17);
                                    int recoveredValue176 = (int)(recoveredValue169);
                                    int recoveredValue177 = (int)(recoveredValue172);
                                    int recoveredValue178 = (int)(recoveredValue172);
                                    recoveredValue15 = recoveredValue173;
                                    recoveredValue16 = recoveredValue174;
                                    recoveredValue17 = recoveredValue175;
                                    recoveredValue18 = recoveredValue176;
                                    recoveredValue19 = recoveredValue177;
                                    recoveredValue20 = recoveredValue178;
                                    continue looprecoveredValue21;
                                 } else {
                                    int recoveredValue179 = (recoveredValue19 - recoveredValue18);
                                    if (!(recoveredValue179 > 3)) {
                                       return ((0 & 1) != 0);
                                    }
                                    int recoveredValue180 = recoveredValue19;
                                    int recoveredValue181 = (recoveredValue19 + 3);
                                    int recoveredValue182 = ((java.lang.String)(recoveredValue3)).length();
                                    if (!(recoveredValue181 < recoveredValue182)) {
                                       return ((0 & 1) != 0);
                                    }
                                    int recoveredValue183 = recoveredValue19 + (1);
                                    int recoveredValue184 = (int)(recoveredValue15);
                                    int recoveredValue185 = (int)(recoveredValue16);
                                    int recoveredValue186 = (int)(recoveredValue17);
                                    int recoveredValue187 = (int)(recoveredValue180);
                                    int recoveredValue188 = (int)(recoveredValue183);
                                    int recoveredValue189 = (int)(recoveredValue183);
                                    recoveredValue15 = recoveredValue184;
                                    recoveredValue16 = recoveredValue185;
                                    recoveredValue17 = recoveredValue186;
                                    recoveredValue18 = recoveredValue187;
                                    recoveredValue19 = recoveredValue188;
                                    recoveredValue20 = recoveredValue189;
                                    continue looprecoveredValue21;
                                 }
                              }
                              }
                           }
                        } else {
                           int recoveredValue190 = recoveredValue15 + (1);
                           if (recoveredValue190 > 1) {
                              return ((0 & 1) != 0);
                           } else {
                              int recoveredValue191 = ((java.lang.String)(recoveredValue3)).length();
                              if (!(recoveredValue191 != 1)) {
                                 return ((0 & 1) != 0);
                              }
                              int recoveredValue192 = recoveredValue19 + (1);
                              int recoveredValue193 = (int)(recoveredValue190);
                              int recoveredValue194 = (int)(recoveredValue16);
                              int recoveredValue195 = (int)(recoveredValue17);
                              int recoveredValue196 = (int)(recoveredValue18);
                              int recoveredValue197 = (int)(recoveredValue192);
                              int recoveredValue198 = (int)(recoveredValue192);
                              recoveredValue15 = recoveredValue193;
                              recoveredValue16 = recoveredValue194;
                              recoveredValue17 = recoveredValue195;
                              recoveredValue18 = recoveredValue196;
                              recoveredValue19 = recoveredValue197;
                              recoveredValue20 = recoveredValue198;
                              continue looprecoveredValue21;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean spr_u215C__u322F__u20E0_(double arg0, double arg1) {
      double recoveredValue0 = (arg0 - arg1);
      double recoveredValue1 = java.lang.Math.abs((double)(recoveredValue0));
      int recoveredValue2 = (recoveredValue1 < 5e-324D ? -1 : recoveredValue1 == 5e-324D ? 0 : 1);
      if (!(recoveredValue2 >= 0)) {
         return ((1 & 1) != 0);
      }
      int recoveredValue3 = (arg0 > arg1 ? 1 : arg0 == arg1 ? 0 : -1);
      if (!(recoveredValue3 != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }

   private static com.spire.presentation.packages.sprgtja spr_u257D__u322B__u20E1_(double arg0, boolean arg1) {
      int recoveredValue0 = (arg0 > 2958465.99D ? 1 : arg0 == 2958465.99D ? 0 : -1);
      if (!(recoveredValue0 <= 0)) {
         com.spire.presentation.packages.sprgtja recoveredValue1 = com.spire.presentation.packages.sprgtja.spr_u250C_;
         return (com.spire.presentation.packages.sprgtja)(recoveredValue1);
      }
      if ((arg1 ? 1 : 0) == 0) {
         int recoveredValue2 = (arg0 < 60.0D ? -1 : arg0 == 60.0D ? 0 : 1);
         if (recoveredValue2 >= 0) {
            com.spire.presentation.packages.sprgtja recoveredValue3 = com.spire.presentation.packages.sprgtja.spr_u2551__u2440__uFEFF__u2014_((double)(arg0));
            return (com.spire.presentation.packages.sprgtja)(recoveredValue3);
         } else {
            double recoveredValue4 = (arg0 + 1.0D);
            double recoveredValue5 = recoveredValue4;
            com.spire.presentation.packages.sprgtja recoveredValue6 = com.spire.presentation.packages.sprgtja.spr_u2551__u2440__uFEFF__u2014_((double)(recoveredValue5));
            return (com.spire.presentation.packages.sprgtja)(recoveredValue6);
         }
      } else {
         double recoveredValue7 = (arg0 + 1462.0D);
         double recoveredValue8 = recoveredValue7;
         int recoveredValue9 = (recoveredValue8 < 60.0D ? -1 : recoveredValue8 == 60.0D ? 0 : 1);
         if (recoveredValue9 >= 0) {
            com.spire.presentation.packages.sprgtja recoveredValue10 = com.spire.presentation.packages.sprgtja.spr_u2551__u2440__uFEFF__u2014_((double)(recoveredValue8));
            return (com.spire.presentation.packages.sprgtja)(recoveredValue10);
         } else {
            double recoveredValue11 = (recoveredValue8 + 1.0D);
            double recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprgtja recoveredValue13 = com.spire.presentation.packages.sprgtja.spr_u2551__u2440__uFEFF__u2014_((double)(recoveredValue12));
            return (com.spire.presentation.packages.sprgtja)(recoveredValue13);
         }
      }
   }

   private static java.lang.String spr_u2018__u322B__u20E1_(java.lang.String arg0, double arg1) {
      java.lang.String recoveredValue0 = ",";
      boolean recoveredValue1 = ((java.lang.String)(arg0)).endsWith((java.lang.String)(recoveredValue0));
      if ((recoveredValue1 ? 1 : 0) != 0) {
         int recoveredValue2 = 0;
         int recoveredValue3 = ((java.lang.String)(arg0)).length();
         int recoveredValue4 = (recoveredValue3 - 1);
         int recoveredValue5 = recoveredValue4;
         char recoveredValue6 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue4));
         int recoveredValue11;
         joinrecoveredValue7: {
   if (recoveredValue6 != 41) {
            recoveredValue11 = (int)(recoveredValue5);
            break joinrecoveredValue7;
         } else {
            int recoveredValue9 = recoveredValue5 + (-1);
            recoveredValue11 = (int)(recoveredValue9);
            break joinrecoveredValue7;
         }
         }
         int recoveredValue12 = recoveredValue11;
         int recoveredValue13 = (int)(recoveredValue2);
         int recoveredValue14 = (int)(recoveredValue12);
         int recoveredValue15 = (int)(recoveredValue11);
         looprecoveredValue16: while (true) {
            if (recoveredValue15 < 0) {
               double recoveredValue17 = (double)(recoveredValue13);
               double recoveredValue18 = java.lang.Math.pow((double)(1000.0D), (double)(recoveredValue17));
               double recoveredValue19 = (arg1 / recoveredValue18);
               double recoveredValue20 = recoveredValue19;
               int recoveredValue21 = (recoveredValue11 - recoveredValue13);
               int recoveredValue22 = (recoveredValue21 + 1);
               java.lang.String recoveredValue23 = com.spire.presentation.packages.sprraia.spr_u00A7__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue22), (int)(recoveredValue13));
               java.lang.String recoveredValue24 = recoveredValue23;
               java.lang.String recoveredValue25 = "!*";
               java.lang.String recoveredValue26 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue25));
               int recoveredValue27 = ((java.lang.String)(recoveredValue23)).indexOf((java.lang.String)(recoveredValue26));
               if (recoveredValue27 != -1) {
                  java.lang.String recoveredValue28 = com.spire.presentation.packages.sprrbba.spr_u2505__u322B__u20E1_((java.lang.String)(recoveredValue24), (double)(recoveredValue20));
                  return (java.lang.String)(recoveredValue28);
               } else {
                  java.lang.String recoveredValue29 = "\u0012+";
                  java.lang.String recoveredValue30 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue29));
                  int recoveredValue31 = ((java.lang.String)(recoveredValue24)).indexOf((java.lang.String)(recoveredValue30));
                  if (!(recoveredValue31 == -1)) {
                     java.lang.String recoveredValue32 = com.spire.presentation.packages.sprrbba.spr_u2505__u322B__u20E1_((java.lang.String)(recoveredValue24), (double)(recoveredValue20));
                     return (java.lang.String)(recoveredValue32);
                  }
                  int recoveredValue33 = ((java.lang.String)(recoveredValue24)).indexOf((int)(34));
                  if (!(recoveredValue33 == -1)) {
                     java.lang.String recoveredValue34 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue20), (java.lang.String)(recoveredValue24));
                     return (java.lang.String)(recoveredValue34);
                  }
                  int recoveredValue35 = ((java.lang.String)(recoveredValue24)).indexOf((int)(69));
                  if (recoveredValue35 != -1) {
                     java.lang.String recoveredValue36 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue20), (java.lang.String)(recoveredValue24));
                     return (java.lang.String)(recoveredValue36);
                  } else {
                     int recoveredValue37 = ((java.lang.String)(recoveredValue24)).indexOf((int)(101));
                     if (!(recoveredValue37 == -1)) {
                        java.lang.String recoveredValue38 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue20), (java.lang.String)(recoveredValue24));
                        return (java.lang.String)(recoveredValue38);
                     }
                     java.lang.String recoveredValue39 = "\\";
                     boolean recoveredValue40 = ((java.lang.String)(recoveredValue24)).startsWith((java.lang.String)(recoveredValue39));
                     java.lang.String recoveredValue48;
                     joinrecoveredValue41: {
               if ((recoveredValue40 ? 1 : 0) == 0) {
                        recoveredValue48 = (java.lang.String)(recoveredValue24);
                        break joinrecoveredValue41;
                     } else {
                        java.lang.String recoveredValue43 = "\\";
                        java.lang.String recoveredValue44 = "";
                        java.lang.String recoveredValue45 = ((java.lang.String)(recoveredValue24)).replace((java.lang.CharSequence)(recoveredValue43), (java.lang.CharSequence)(recoveredValue44));
                        java.lang.String recoveredValue46 = recoveredValue45;
                        recoveredValue48 = (java.lang.String)(recoveredValue46);
                        break joinrecoveredValue41;
                     }
                     }
                     com.spire.presentation.packages.sprruha recoveredValue52 = new com.spire.presentation.packages.sprruha((java.lang.String)((com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(("K&No8tiO8Ti&H$<&NPt#orT#OS>'=Ut#orT#Or<S?'1"))))));
                     com.spire.presentation.packages.sprruha recoveredValue53 = recoveredValue52;
                     com.spire.presentation.packages.sprxwha recoveredValue54 = ((com.spire.presentation.packages.sprruha)(recoveredValue52)).spr_u215A__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue48));
                     com.spire.presentation.packages.sprxwha recoveredValue55 = recoveredValue54;
                     boolean recoveredValue56 = ((com.spire.presentation.packages.sprxwha)(recoveredValue54)).spr_u2587__u2019__uFEFF__u2014_();
                     if (!((recoveredValue56 ? 1 : 0) == 0)) {
                        java.lang.StringBuilder recoveredValue58 = new java.lang.StringBuilder();
                        com.spire.presentation.packages.spriuha recoveredValue59 = ((com.spire.presentation.packages.sprxwha)(recoveredValue55)).spr_u2120__uFE34__uFEFF__u2014_();
                        com.spire.presentation.packages.sprisha recoveredValue60 = ((com.spire.presentation.packages.spriuha)(recoveredValue59)).spr_u232C__u00A9_((int)(1));
                        java.lang.String recoveredValue61 = ((com.spire.presentation.packages.sprisha)(recoveredValue60)).spr_u2540_();
                        java.lang.StringBuilder recoveredValue62 = ((java.lang.StringBuilder)(recoveredValue58)).insert((int)(0), (java.lang.String)(recoveredValue61));
                        com.spire.presentation.packages.spriuha recoveredValue63 = ((com.spire.presentation.packages.sprxwha)(recoveredValue55)).spr_u2120__uFE34__uFEFF__u2014_();
                        com.spire.presentation.packages.sprisha recoveredValue64 = ((com.spire.presentation.packages.spriuha)(recoveredValue63)).spr_u232C__u00A9_((int)(2));
                        java.lang.String recoveredValue65 = ((com.spire.presentation.packages.sprisha)(recoveredValue64)).spr_u2540_();
                        java.lang.String recoveredValue66 = ";";
                        java.lang.String recoveredValue67 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue66));
                        java.lang.String recoveredValue68 = "";
                        java.lang.String recoveredValue69 = ((java.lang.String)(recoveredValue65)).replace((java.lang.CharSequence)(recoveredValue67), (java.lang.CharSequence)(recoveredValue68));
                        java.lang.String recoveredValue70 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue20), (java.lang.String)(recoveredValue69));
                        java.lang.StringBuilder recoveredValue71 = ((java.lang.StringBuilder)(recoveredValue62)).append((java.lang.String)(recoveredValue70));
                        com.spire.presentation.packages.spriuha recoveredValue72 = ((com.spire.presentation.packages.sprxwha)(recoveredValue55)).spr_u2120__uFE34__uFEFF__u2014_();
                        com.spire.presentation.packages.sprisha recoveredValue73 = ((com.spire.presentation.packages.spriuha)(recoveredValue72)).spr_u232C__u00A9_((int)(3));
                        java.lang.String recoveredValue74 = ((com.spire.presentation.packages.sprisha)(recoveredValue73)).spr_u2540_();
                        java.lang.StringBuilder recoveredValue75 = ((java.lang.StringBuilder)(recoveredValue71)).append((java.lang.String)(recoveredValue74));
                        java.lang.String recoveredValue76 = ((java.lang.StringBuilder)(recoveredValue75)).toString();
                        return (java.lang.String)(recoveredValue76);
                     }
                     java.lang.String recoveredValue77 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue20), (java.lang.String)(recoveredValue48));
                     return (java.lang.String)(recoveredValue77);
                  }
               }
            } else {
               char recoveredValue78 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue14));
               if (recoveredValue78 != 44) {
                  double recoveredValue79 = (double)(recoveredValue13);
                  double recoveredValue80 = java.lang.Math.pow((double)(1000.0D), (double)(recoveredValue79));
                  double recoveredValue81 = (arg1 / recoveredValue80);
                  double recoveredValue82 = recoveredValue81;
                  int recoveredValue83 = (recoveredValue11 - recoveredValue13);
                  int recoveredValue84 = (recoveredValue83 + 1);
                  java.lang.String recoveredValue85 = com.spire.presentation.packages.sprraia.spr_u00A7__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue84), (int)(recoveredValue13));
                  java.lang.String recoveredValue86 = recoveredValue85;
                  java.lang.String recoveredValue87 = "!*";
                  java.lang.String recoveredValue88 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue87));
                  int recoveredValue89 = ((java.lang.String)(recoveredValue85)).indexOf((java.lang.String)(recoveredValue88));
                  if (recoveredValue89 != -1) {
                     java.lang.String recoveredValue90 = com.spire.presentation.packages.sprrbba.spr_u2505__u322B__u20E1_((java.lang.String)(recoveredValue86), (double)(recoveredValue82));
                     return (java.lang.String)(recoveredValue90);
                  } else {
                     java.lang.String recoveredValue91 = "\u0012+";
                     java.lang.String recoveredValue92 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue91));
                     int recoveredValue93 = ((java.lang.String)(recoveredValue86)).indexOf((java.lang.String)(recoveredValue92));
                     if (!(recoveredValue93 == -1)) {
                        java.lang.String recoveredValue94 = com.spire.presentation.packages.sprrbba.spr_u2505__u322B__u20E1_((java.lang.String)(recoveredValue86), (double)(recoveredValue82));
                        return (java.lang.String)(recoveredValue94);
                     }
                     int recoveredValue95 = ((java.lang.String)(recoveredValue86)).indexOf((int)(34));
                     if (!(recoveredValue95 == -1)) {
                        java.lang.String recoveredValue96 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue82), (java.lang.String)(recoveredValue86));
                        return (java.lang.String)(recoveredValue96);
                     }
                     int recoveredValue97 = ((java.lang.String)(recoveredValue86)).indexOf((int)(69));
                     if (recoveredValue97 != -1) {
                        java.lang.String recoveredValue98 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue82), (java.lang.String)(recoveredValue86));
                        return (java.lang.String)(recoveredValue98);
                     } else {
                        int recoveredValue99 = ((java.lang.String)(recoveredValue86)).indexOf((int)(101));
                        if (!(recoveredValue99 == -1)) {
                           java.lang.String recoveredValue100 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue82), (java.lang.String)(recoveredValue86));
                           return (java.lang.String)(recoveredValue100);
                        }
                        java.lang.String recoveredValue101 = "\\";
                        boolean recoveredValue102 = ((java.lang.String)(recoveredValue86)).startsWith((java.lang.String)(recoveredValue101));
                        java.lang.String recoveredValue110;
                        joinrecoveredValue103: {
                  if ((recoveredValue102 ? 1 : 0) == 0) {
                           recoveredValue110 = (java.lang.String)(recoveredValue86);
                           break joinrecoveredValue103;
                        } else {
                           java.lang.String recoveredValue105 = "\\";
                           java.lang.String recoveredValue106 = "";
                           java.lang.String recoveredValue107 = ((java.lang.String)(recoveredValue86)).replace((java.lang.CharSequence)(recoveredValue105), (java.lang.CharSequence)(recoveredValue106));
                           java.lang.String recoveredValue108 = recoveredValue107;
                           recoveredValue110 = (java.lang.String)(recoveredValue108);
                           break joinrecoveredValue103;
                        }
                        }
                        com.spire.presentation.packages.sprruha recoveredValue114 = new com.spire.presentation.packages.sprruha((java.lang.String)((com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(("K&No8tiO8Ti&H$<&NPt#orT#OS>'=Ut#orT#Or<S?'1"))))));
                        com.spire.presentation.packages.sprruha recoveredValue115 = recoveredValue114;
                        com.spire.presentation.packages.sprxwha recoveredValue116 = ((com.spire.presentation.packages.sprruha)(recoveredValue114)).spr_u215A__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue110));
                        com.spire.presentation.packages.sprxwha recoveredValue117 = recoveredValue116;
                        boolean recoveredValue118 = ((com.spire.presentation.packages.sprxwha)(recoveredValue116)).spr_u2587__u2019__uFEFF__u2014_();
                        if (!((recoveredValue118 ? 1 : 0) == 0)) {
                           java.lang.StringBuilder recoveredValue120 = new java.lang.StringBuilder();
                           com.spire.presentation.packages.spriuha recoveredValue121 = ((com.spire.presentation.packages.sprxwha)(recoveredValue117)).spr_u2120__uFE34__uFEFF__u2014_();
                           com.spire.presentation.packages.sprisha recoveredValue122 = ((com.spire.presentation.packages.spriuha)(recoveredValue121)).spr_u232C__u00A9_((int)(1));
                           java.lang.String recoveredValue123 = ((com.spire.presentation.packages.sprisha)(recoveredValue122)).spr_u2540_();
                           java.lang.StringBuilder recoveredValue124 = ((java.lang.StringBuilder)(recoveredValue120)).insert((int)(0), (java.lang.String)(recoveredValue123));
                           com.spire.presentation.packages.spriuha recoveredValue125 = ((com.spire.presentation.packages.sprxwha)(recoveredValue117)).spr_u2120__uFE34__uFEFF__u2014_();
                           com.spire.presentation.packages.sprisha recoveredValue126 = ((com.spire.presentation.packages.spriuha)(recoveredValue125)).spr_u232C__u00A9_((int)(2));
                           java.lang.String recoveredValue127 = ((com.spire.presentation.packages.sprisha)(recoveredValue126)).spr_u2540_();
                           java.lang.String recoveredValue128 = ";";
                           java.lang.String recoveredValue129 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue128));
                           java.lang.String recoveredValue130 = "";
                           java.lang.String recoveredValue131 = ((java.lang.String)(recoveredValue127)).replace((java.lang.CharSequence)(recoveredValue129), (java.lang.CharSequence)(recoveredValue130));
                           java.lang.String recoveredValue132 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue82), (java.lang.String)(recoveredValue131));
                           java.lang.StringBuilder recoveredValue133 = ((java.lang.StringBuilder)(recoveredValue124)).append((java.lang.String)(recoveredValue132));
                           com.spire.presentation.packages.spriuha recoveredValue134 = ((com.spire.presentation.packages.sprxwha)(recoveredValue117)).spr_u2120__uFE34__uFEFF__u2014_();
                           com.spire.presentation.packages.sprisha recoveredValue135 = ((com.spire.presentation.packages.spriuha)(recoveredValue134)).spr_u232C__u00A9_((int)(3));
                           java.lang.String recoveredValue136 = ((com.spire.presentation.packages.sprisha)(recoveredValue135)).spr_u2540_();
                           java.lang.StringBuilder recoveredValue137 = ((java.lang.StringBuilder)(recoveredValue133)).append((java.lang.String)(recoveredValue136));
                           java.lang.String recoveredValue138 = ((java.lang.StringBuilder)(recoveredValue137)).toString();
                           return (java.lang.String)(recoveredValue138);
                        }
                        java.lang.String recoveredValue139 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue82), (java.lang.String)(recoveredValue110));
                        return (java.lang.String)(recoveredValue139);
                     }
                  }
               } else {
                  int recoveredValue140 = recoveredValue14 + (-1);
                  int recoveredValue141 = recoveredValue13 + (1);
                  int recoveredValue142 = (int)(recoveredValue141);
                  int recoveredValue143 = (int)(recoveredValue140);
                  int recoveredValue144 = (int)(recoveredValue140);
                  recoveredValue13 = recoveredValue142;
                  recoveredValue14 = recoveredValue143;
                  recoveredValue15 = recoveredValue144;
                  continue looprecoveredValue16;
               }
            }
         }
      } else {
         java.lang.String recoveredValue145 = "\u0001-";
         java.lang.String recoveredValue146 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue145));
         boolean recoveredValue147 = ((java.lang.String)(arg0)).endsWith((java.lang.String)(recoveredValue146));
         if ((recoveredValue147 ? 1 : 0) == 0) {
            int recoveredValue148 = 0;
            int recoveredValue149 = ((java.lang.String)(arg0)).length();
            int recoveredValue150 = (recoveredValue149 - 1);
            int recoveredValue151 = recoveredValue150;
            int recoveredValue152 = recoveredValue150;
            int recoveredValue153 = (int)(recoveredValue148);
            int recoveredValue154 = (int)(recoveredValue152);
            int recoveredValue155 = (int)(recoveredValue152);
            looprecoveredValue156: while (true) {
               if (recoveredValue155 < 0) {
                  java.lang.String recoveredValue170;
                  double recoveredValue171;
                  java.lang.String recoveredValue172;
                  joinrecoveredValue157: {
            if (recoveredValue153 <= 0) {
                     recoveredValue170 = (java.lang.String)(arg0);
            recoveredValue171 = (double)(arg1);
            recoveredValue172 = (java.lang.String)(arg0);
                     break joinrecoveredValue157;
                  } else {
                     double recoveredValue159 = (double)(recoveredValue153);
                     double recoveredValue160 = java.lang.Math.pow((double)(1000.0D), (double)(recoveredValue159));
                     double recoveredValue161 = (arg1 / recoveredValue160);
                     double recoveredValue162 = recoveredValue161;
                     if (recoveredValue154 >= 0) {
                        int recoveredValue163 = (recoveredValue154 + 1);
                        java.lang.String recoveredValue164 = com.spire.presentation.packages.sprraia.spr_u00A7__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue163), (int)(recoveredValue153));
                        java.lang.String recoveredValue165 = recoveredValue164;
                        recoveredValue170 = (java.lang.String)(recoveredValue165);
            recoveredValue171 = (double)(recoveredValue162);
            recoveredValue172 = (java.lang.String)(recoveredValue165);
                        break joinrecoveredValue157;
                     } else {
                        java.lang.String recoveredValue167 = ((java.lang.String)(arg0)).substring((int)(recoveredValue153));
                        java.lang.String recoveredValue168 = recoveredValue167;
                        recoveredValue170 = (java.lang.String)(recoveredValue168);
            recoveredValue171 = (double)(recoveredValue162);
            recoveredValue172 = (java.lang.String)(recoveredValue167);
                        break joinrecoveredValue157;
                     }
                  }
                  }
                  java.lang.String recoveredValue173 = "!*";
                  java.lang.String recoveredValue174 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue173));
                  int recoveredValue175 = ((java.lang.String)(recoveredValue172)).indexOf((java.lang.String)(recoveredValue174));
                  if (recoveredValue175 != -1) {
                     java.lang.String recoveredValue176 = com.spire.presentation.packages.sprrbba.spr_u2505__u322B__u20E1_((java.lang.String)(recoveredValue170), (double)(recoveredValue171));
                     return (java.lang.String)(recoveredValue176);
                  } else {
                     java.lang.String recoveredValue177 = "\u0012+";
                     java.lang.String recoveredValue178 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue177));
                     int recoveredValue179 = ((java.lang.String)(recoveredValue170)).indexOf((java.lang.String)(recoveredValue178));
                     if (!(recoveredValue179 == -1)) {
                        java.lang.String recoveredValue180 = com.spire.presentation.packages.sprrbba.spr_u2505__u322B__u20E1_((java.lang.String)(recoveredValue170), (double)(recoveredValue171));
                        return (java.lang.String)(recoveredValue180);
                     }
                     int recoveredValue181 = ((java.lang.String)(recoveredValue170)).indexOf((int)(34));
                     if (!(recoveredValue181 == -1)) {
                        java.lang.String recoveredValue182 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue171), (java.lang.String)(recoveredValue170));
                        return (java.lang.String)(recoveredValue182);
                     }
                     int recoveredValue183 = ((java.lang.String)(recoveredValue170)).indexOf((int)(69));
                     if (recoveredValue183 != -1) {
                        java.lang.String recoveredValue184 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue171), (java.lang.String)(recoveredValue170));
                        return (java.lang.String)(recoveredValue184);
                     } else {
                        int recoveredValue185 = ((java.lang.String)(recoveredValue170)).indexOf((int)(101));
                        if (!(recoveredValue185 == -1)) {
                           java.lang.String recoveredValue186 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue171), (java.lang.String)(recoveredValue170));
                           return (java.lang.String)(recoveredValue186);
                        }
                        java.lang.String recoveredValue187 = "\\";
                        boolean recoveredValue188 = ((java.lang.String)(recoveredValue170)).startsWith((java.lang.String)(recoveredValue187));
                        java.lang.String recoveredValue196;
                        joinrecoveredValue189: {
                  if ((recoveredValue188 ? 1 : 0) == 0) {
                           recoveredValue196 = (java.lang.String)(recoveredValue170);
                           break joinrecoveredValue189;
                        } else {
                           java.lang.String recoveredValue191 = "\\";
                           java.lang.String recoveredValue192 = "";
                           java.lang.String recoveredValue193 = ((java.lang.String)(recoveredValue170)).replace((java.lang.CharSequence)(recoveredValue191), (java.lang.CharSequence)(recoveredValue192));
                           java.lang.String recoveredValue194 = recoveredValue193;
                           recoveredValue196 = (java.lang.String)(recoveredValue194);
                           break joinrecoveredValue189;
                        }
                        }
                        com.spire.presentation.packages.sprruha recoveredValue200 = new com.spire.presentation.packages.sprruha((java.lang.String)((com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(("K&No8tiO8Ti&H$<&NPt#orT#OS>'=Ut#orT#Or<S?'1"))))));
                        com.spire.presentation.packages.sprruha recoveredValue201 = recoveredValue200;
                        com.spire.presentation.packages.sprxwha recoveredValue202 = ((com.spire.presentation.packages.sprruha)(recoveredValue200)).spr_u215A__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue196));
                        com.spire.presentation.packages.sprxwha recoveredValue203 = recoveredValue202;
                        boolean recoveredValue204 = ((com.spire.presentation.packages.sprxwha)(recoveredValue202)).spr_u2587__u2019__uFEFF__u2014_();
                        if (!((recoveredValue204 ? 1 : 0) == 0)) {
                           java.lang.StringBuilder recoveredValue206 = new java.lang.StringBuilder();
                           com.spire.presentation.packages.spriuha recoveredValue207 = ((com.spire.presentation.packages.sprxwha)(recoveredValue203)).spr_u2120__uFE34__uFEFF__u2014_();
                           com.spire.presentation.packages.sprisha recoveredValue208 = ((com.spire.presentation.packages.spriuha)(recoveredValue207)).spr_u232C__u00A9_((int)(1));
                           java.lang.String recoveredValue209 = ((com.spire.presentation.packages.sprisha)(recoveredValue208)).spr_u2540_();
                           java.lang.StringBuilder recoveredValue210 = ((java.lang.StringBuilder)(recoveredValue206)).insert((int)(0), (java.lang.String)(recoveredValue209));
                           com.spire.presentation.packages.spriuha recoveredValue211 = ((com.spire.presentation.packages.sprxwha)(recoveredValue203)).spr_u2120__uFE34__uFEFF__u2014_();
                           com.spire.presentation.packages.sprisha recoveredValue212 = ((com.spire.presentation.packages.spriuha)(recoveredValue211)).spr_u232C__u00A9_((int)(2));
                           java.lang.String recoveredValue213 = ((com.spire.presentation.packages.sprisha)(recoveredValue212)).spr_u2540_();
                           java.lang.String recoveredValue214 = ";";
                           java.lang.String recoveredValue215 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue214));
                           java.lang.String recoveredValue216 = "";
                           java.lang.String recoveredValue217 = ((java.lang.String)(recoveredValue213)).replace((java.lang.CharSequence)(recoveredValue215), (java.lang.CharSequence)(recoveredValue216));
                           java.lang.String recoveredValue218 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue171), (java.lang.String)(recoveredValue217));
                           java.lang.StringBuilder recoveredValue219 = ((java.lang.StringBuilder)(recoveredValue210)).append((java.lang.String)(recoveredValue218));
                           com.spire.presentation.packages.spriuha recoveredValue220 = ((com.spire.presentation.packages.sprxwha)(recoveredValue203)).spr_u2120__uFE34__uFEFF__u2014_();
                           com.spire.presentation.packages.sprisha recoveredValue221 = ((com.spire.presentation.packages.spriuha)(recoveredValue220)).spr_u232C__u00A9_((int)(3));
                           java.lang.String recoveredValue222 = ((com.spire.presentation.packages.sprisha)(recoveredValue221)).spr_u2540_();
                           java.lang.StringBuilder recoveredValue223 = ((java.lang.StringBuilder)(recoveredValue219)).append((java.lang.String)(recoveredValue222));
                           java.lang.String recoveredValue224 = ((java.lang.StringBuilder)(recoveredValue223)).toString();
                           return (java.lang.String)(recoveredValue224);
                        }
                        java.lang.String recoveredValue225 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue171), (java.lang.String)(recoveredValue196));
                        return (java.lang.String)(recoveredValue225);
                     }
                  }
               } else {
                  char recoveredValue226 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue154));
                  char recoveredValue227 = recoveredValue226;
                  boolean recoveredValue228 = java.lang.Character.isDigit((char)(recoveredValue226));
                  if ((recoveredValue228 ? 1 : 0) != 0) {
                     java.lang.String recoveredValue242;
                     double recoveredValue243;
                     java.lang.String recoveredValue244;
                     joinrecoveredValue229: {
               if (recoveredValue153 <= 0) {
                        recoveredValue242 = (java.lang.String)(arg0);
               recoveredValue243 = (double)(arg1);
               recoveredValue244 = (java.lang.String)(arg0);
                        break joinrecoveredValue229;
                     } else {
                        double recoveredValue231 = (double)(recoveredValue153);
                        double recoveredValue232 = java.lang.Math.pow((double)(1000.0D), (double)(recoveredValue231));
                        double recoveredValue233 = (arg1 / recoveredValue232);
                        double recoveredValue234 = recoveredValue233;
                        if (recoveredValue154 >= 0) {
                           int recoveredValue235 = (recoveredValue154 + 1);
                           java.lang.String recoveredValue236 = com.spire.presentation.packages.sprraia.spr_u00A7__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue235), (int)(recoveredValue153));
                           java.lang.String recoveredValue237 = recoveredValue236;
                           recoveredValue242 = (java.lang.String)(recoveredValue237);
               recoveredValue243 = (double)(recoveredValue234);
               recoveredValue244 = (java.lang.String)(recoveredValue237);
                           break joinrecoveredValue229;
                        } else {
                           java.lang.String recoveredValue239 = ((java.lang.String)(arg0)).substring((int)(recoveredValue153));
                           java.lang.String recoveredValue240 = recoveredValue239;
                           recoveredValue242 = (java.lang.String)(recoveredValue240);
               recoveredValue243 = (double)(recoveredValue234);
               recoveredValue244 = (java.lang.String)(recoveredValue239);
                           break joinrecoveredValue229;
                        }
                     }
                     }
                     java.lang.String recoveredValue245 = "!*";
                     java.lang.String recoveredValue246 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue245));
                     int recoveredValue247 = ((java.lang.String)(recoveredValue244)).indexOf((java.lang.String)(recoveredValue246));
                     if (recoveredValue247 != -1) {
                        java.lang.String recoveredValue248 = com.spire.presentation.packages.sprrbba.spr_u2505__u322B__u20E1_((java.lang.String)(recoveredValue242), (double)(recoveredValue243));
                        return (java.lang.String)(recoveredValue248);
                     } else {
                        java.lang.String recoveredValue249 = "\u0012+";
                        java.lang.String recoveredValue250 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue249));
                        int recoveredValue251 = ((java.lang.String)(recoveredValue242)).indexOf((java.lang.String)(recoveredValue250));
                        if (!(recoveredValue251 == -1)) {
                           java.lang.String recoveredValue252 = com.spire.presentation.packages.sprrbba.spr_u2505__u322B__u20E1_((java.lang.String)(recoveredValue242), (double)(recoveredValue243));
                           return (java.lang.String)(recoveredValue252);
                        }
                        int recoveredValue253 = ((java.lang.String)(recoveredValue242)).indexOf((int)(34));
                        if (!(recoveredValue253 == -1)) {
                           java.lang.String recoveredValue254 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue243), (java.lang.String)(recoveredValue242));
                           return (java.lang.String)(recoveredValue254);
                        }
                        int recoveredValue255 = ((java.lang.String)(recoveredValue242)).indexOf((int)(69));
                        if (recoveredValue255 != -1) {
                           java.lang.String recoveredValue256 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue243), (java.lang.String)(recoveredValue242));
                           return (java.lang.String)(recoveredValue256);
                        } else {
                           int recoveredValue257 = ((java.lang.String)(recoveredValue242)).indexOf((int)(101));
                           if (!(recoveredValue257 == -1)) {
                              java.lang.String recoveredValue258 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue243), (java.lang.String)(recoveredValue242));
                              return (java.lang.String)(recoveredValue258);
                           }
                           java.lang.String recoveredValue259 = "\\";
                           boolean recoveredValue260 = ((java.lang.String)(recoveredValue242)).startsWith((java.lang.String)(recoveredValue259));
                           java.lang.String recoveredValue268;
                           joinrecoveredValue261: {
                     if ((recoveredValue260 ? 1 : 0) == 0) {
                              recoveredValue268 = (java.lang.String)(recoveredValue242);
                              break joinrecoveredValue261;
                           } else {
                              java.lang.String recoveredValue263 = "\\";
                              java.lang.String recoveredValue264 = "";
                              java.lang.String recoveredValue265 = ((java.lang.String)(recoveredValue242)).replace((java.lang.CharSequence)(recoveredValue263), (java.lang.CharSequence)(recoveredValue264));
                              java.lang.String recoveredValue266 = recoveredValue265;
                              recoveredValue268 = (java.lang.String)(recoveredValue266);
                              break joinrecoveredValue261;
                           }
                           }
                           com.spire.presentation.packages.sprruha recoveredValue272 = new com.spire.presentation.packages.sprruha((java.lang.String)((com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(("K&No8tiO8Ti&H$<&NPt#orT#OS>'=Ut#orT#Or<S?'1"))))));
                           com.spire.presentation.packages.sprruha recoveredValue273 = recoveredValue272;
                           com.spire.presentation.packages.sprxwha recoveredValue274 = ((com.spire.presentation.packages.sprruha)(recoveredValue272)).spr_u215A__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue268));
                           com.spire.presentation.packages.sprxwha recoveredValue275 = recoveredValue274;
                           boolean recoveredValue276 = ((com.spire.presentation.packages.sprxwha)(recoveredValue274)).spr_u2587__u2019__uFEFF__u2014_();
                           if (!((recoveredValue276 ? 1 : 0) == 0)) {
                              java.lang.StringBuilder recoveredValue278 = new java.lang.StringBuilder();
                              com.spire.presentation.packages.spriuha recoveredValue279 = ((com.spire.presentation.packages.sprxwha)(recoveredValue275)).spr_u2120__uFE34__uFEFF__u2014_();
                              com.spire.presentation.packages.sprisha recoveredValue280 = ((com.spire.presentation.packages.spriuha)(recoveredValue279)).spr_u232C__u00A9_((int)(1));
                              java.lang.String recoveredValue281 = ((com.spire.presentation.packages.sprisha)(recoveredValue280)).spr_u2540_();
                              java.lang.StringBuilder recoveredValue282 = ((java.lang.StringBuilder)(recoveredValue278)).insert((int)(0), (java.lang.String)(recoveredValue281));
                              com.spire.presentation.packages.spriuha recoveredValue283 = ((com.spire.presentation.packages.sprxwha)(recoveredValue275)).spr_u2120__uFE34__uFEFF__u2014_();
                              com.spire.presentation.packages.sprisha recoveredValue284 = ((com.spire.presentation.packages.spriuha)(recoveredValue283)).spr_u232C__u00A9_((int)(2));
                              java.lang.String recoveredValue285 = ((com.spire.presentation.packages.sprisha)(recoveredValue284)).spr_u2540_();
                              java.lang.String recoveredValue286 = ";";
                              java.lang.String recoveredValue287 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue286));
                              java.lang.String recoveredValue288 = "";
                              java.lang.String recoveredValue289 = ((java.lang.String)(recoveredValue285)).replace((java.lang.CharSequence)(recoveredValue287), (java.lang.CharSequence)(recoveredValue288));
                              java.lang.String recoveredValue290 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue243), (java.lang.String)(recoveredValue289));
                              java.lang.StringBuilder recoveredValue291 = ((java.lang.StringBuilder)(recoveredValue282)).append((java.lang.String)(recoveredValue290));
                              com.spire.presentation.packages.spriuha recoveredValue292 = ((com.spire.presentation.packages.sprxwha)(recoveredValue275)).spr_u2120__uFE34__uFEFF__u2014_();
                              com.spire.presentation.packages.sprisha recoveredValue293 = ((com.spire.presentation.packages.spriuha)(recoveredValue292)).spr_u232C__u00A9_((int)(3));
                              java.lang.String recoveredValue294 = ((com.spire.presentation.packages.sprisha)(recoveredValue293)).spr_u2540_();
                              java.lang.StringBuilder recoveredValue295 = ((java.lang.StringBuilder)(recoveredValue291)).append((java.lang.String)(recoveredValue294));
                              java.lang.String recoveredValue296 = ((java.lang.StringBuilder)(recoveredValue295)).toString();
                              return (java.lang.String)(recoveredValue296);
                           }
                           java.lang.String recoveredValue297 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue243), (java.lang.String)(recoveredValue268));
                           return (java.lang.String)(recoveredValue297);
                        }
                     }
                  } else {
                     if (recoveredValue227 == 35) {
                        java.lang.String recoveredValue311;
                        double recoveredValue312;
                        java.lang.String recoveredValue313;
                        joinrecoveredValue298: {
                  if (recoveredValue153 <= 0) {
                           recoveredValue311 = (java.lang.String)(arg0);
                  recoveredValue312 = (double)(arg1);
                  recoveredValue313 = (java.lang.String)(arg0);
                           break joinrecoveredValue298;
                        } else {
                           double recoveredValue300 = (double)(recoveredValue153);
                           double recoveredValue301 = java.lang.Math.pow((double)(1000.0D), (double)(recoveredValue300));
                           double recoveredValue302 = (arg1 / recoveredValue301);
                           double recoveredValue303 = recoveredValue302;
                           if (recoveredValue154 >= 0) {
                              int recoveredValue304 = (recoveredValue154 + 1);
                              java.lang.String recoveredValue305 = com.spire.presentation.packages.sprraia.spr_u00A7__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue304), (int)(recoveredValue153));
                              java.lang.String recoveredValue306 = recoveredValue305;
                              recoveredValue311 = (java.lang.String)(recoveredValue306);
                  recoveredValue312 = (double)(recoveredValue303);
                  recoveredValue313 = (java.lang.String)(recoveredValue306);
                              break joinrecoveredValue298;
                           } else {
                              java.lang.String recoveredValue308 = ((java.lang.String)(arg0)).substring((int)(recoveredValue153));
                              java.lang.String recoveredValue309 = recoveredValue308;
                              recoveredValue311 = (java.lang.String)(recoveredValue309);
                  recoveredValue312 = (double)(recoveredValue303);
                  recoveredValue313 = (java.lang.String)(recoveredValue308);
                              break joinrecoveredValue298;
                           }
                        }
                        }
                        java.lang.String recoveredValue314 = "!*";
                        java.lang.String recoveredValue315 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue314));
                        int recoveredValue316 = ((java.lang.String)(recoveredValue313)).indexOf((java.lang.String)(recoveredValue315));
                        if (recoveredValue316 != -1) {
                           java.lang.String recoveredValue317 = com.spire.presentation.packages.sprrbba.spr_u2505__u322B__u20E1_((java.lang.String)(recoveredValue311), (double)(recoveredValue312));
                           return (java.lang.String)(recoveredValue317);
                        } else {
                           java.lang.String recoveredValue318 = "\u0012+";
                           java.lang.String recoveredValue319 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue318));
                           int recoveredValue320 = ((java.lang.String)(recoveredValue311)).indexOf((java.lang.String)(recoveredValue319));
                           if (!(recoveredValue320 == -1)) {
                              java.lang.String recoveredValue321 = com.spire.presentation.packages.sprrbba.spr_u2505__u322B__u20E1_((java.lang.String)(recoveredValue311), (double)(recoveredValue312));
                              return (java.lang.String)(recoveredValue321);
                           }
                           int recoveredValue322 = ((java.lang.String)(recoveredValue311)).indexOf((int)(34));
                           if (!(recoveredValue322 == -1)) {
                              java.lang.String recoveredValue323 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue312), (java.lang.String)(recoveredValue311));
                              return (java.lang.String)(recoveredValue323);
                           }
                           int recoveredValue324 = ((java.lang.String)(recoveredValue311)).indexOf((int)(69));
                           if (recoveredValue324 != -1) {
                              java.lang.String recoveredValue325 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue312), (java.lang.String)(recoveredValue311));
                              return (java.lang.String)(recoveredValue325);
                           } else {
                              int recoveredValue326 = ((java.lang.String)(recoveredValue311)).indexOf((int)(101));
                              if (!(recoveredValue326 == -1)) {
                                 java.lang.String recoveredValue327 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue312), (java.lang.String)(recoveredValue311));
                                 return (java.lang.String)(recoveredValue327);
                              }
                              java.lang.String recoveredValue328 = "\\";
                              boolean recoveredValue329 = ((java.lang.String)(recoveredValue311)).startsWith((java.lang.String)(recoveredValue328));
                              java.lang.String recoveredValue337;
                              joinrecoveredValue330: {
                        if ((recoveredValue329 ? 1 : 0) == 0) {
                                 recoveredValue337 = (java.lang.String)(recoveredValue311);
                                 break joinrecoveredValue330;
                              } else {
                                 java.lang.String recoveredValue332 = "\\";
                                 java.lang.String recoveredValue333 = "";
                                 java.lang.String recoveredValue334 = ((java.lang.String)(recoveredValue311)).replace((java.lang.CharSequence)(recoveredValue332), (java.lang.CharSequence)(recoveredValue333));
                                 java.lang.String recoveredValue335 = recoveredValue334;
                                 recoveredValue337 = (java.lang.String)(recoveredValue335);
                                 break joinrecoveredValue330;
                              }
                              }
                              com.spire.presentation.packages.sprruha recoveredValue341 = new com.spire.presentation.packages.sprruha((java.lang.String)((com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(("K&No8tiO8Ti&H$<&NPt#orT#OS>'=Ut#orT#Or<S?'1"))))));
                              com.spire.presentation.packages.sprruha recoveredValue342 = recoveredValue341;
                              com.spire.presentation.packages.sprxwha recoveredValue343 = ((com.spire.presentation.packages.sprruha)(recoveredValue341)).spr_u215A__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue337));
                              com.spire.presentation.packages.sprxwha recoveredValue344 = recoveredValue343;
                              boolean recoveredValue345 = ((com.spire.presentation.packages.sprxwha)(recoveredValue343)).spr_u2587__u2019__uFEFF__u2014_();
                              if (!((recoveredValue345 ? 1 : 0) == 0)) {
                                 java.lang.StringBuilder recoveredValue347 = new java.lang.StringBuilder();
                                 com.spire.presentation.packages.spriuha recoveredValue348 = ((com.spire.presentation.packages.sprxwha)(recoveredValue344)).spr_u2120__uFE34__uFEFF__u2014_();
                                 com.spire.presentation.packages.sprisha recoveredValue349 = ((com.spire.presentation.packages.spriuha)(recoveredValue348)).spr_u232C__u00A9_((int)(1));
                                 java.lang.String recoveredValue350 = ((com.spire.presentation.packages.sprisha)(recoveredValue349)).spr_u2540_();
                                 java.lang.StringBuilder recoveredValue351 = ((java.lang.StringBuilder)(recoveredValue347)).insert((int)(0), (java.lang.String)(recoveredValue350));
                                 com.spire.presentation.packages.spriuha recoveredValue352 = ((com.spire.presentation.packages.sprxwha)(recoveredValue344)).spr_u2120__uFE34__uFEFF__u2014_();
                                 com.spire.presentation.packages.sprisha recoveredValue353 = ((com.spire.presentation.packages.spriuha)(recoveredValue352)).spr_u232C__u00A9_((int)(2));
                                 java.lang.String recoveredValue354 = ((com.spire.presentation.packages.sprisha)(recoveredValue353)).spr_u2540_();
                                 java.lang.String recoveredValue355 = ";";
                                 java.lang.String recoveredValue356 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue355));
                                 java.lang.String recoveredValue357 = "";
                                 java.lang.String recoveredValue358 = ((java.lang.String)(recoveredValue354)).replace((java.lang.CharSequence)(recoveredValue356), (java.lang.CharSequence)(recoveredValue357));
                                 java.lang.String recoveredValue359 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue312), (java.lang.String)(recoveredValue358));
                                 java.lang.StringBuilder recoveredValue360 = ((java.lang.StringBuilder)(recoveredValue351)).append((java.lang.String)(recoveredValue359));
                                 com.spire.presentation.packages.spriuha recoveredValue361 = ((com.spire.presentation.packages.sprxwha)(recoveredValue344)).spr_u2120__uFE34__uFEFF__u2014_();
                                 com.spire.presentation.packages.sprisha recoveredValue362 = ((com.spire.presentation.packages.spriuha)(recoveredValue361)).spr_u232C__u00A9_((int)(3));
                                 java.lang.String recoveredValue363 = ((com.spire.presentation.packages.sprisha)(recoveredValue362)).spr_u2540_();
                                 java.lang.StringBuilder recoveredValue364 = ((java.lang.StringBuilder)(recoveredValue360)).append((java.lang.String)(recoveredValue363));
                                 java.lang.String recoveredValue365 = ((java.lang.StringBuilder)(recoveredValue364)).toString();
                                 return (java.lang.String)(recoveredValue365);
                              }
                              java.lang.String recoveredValue366 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue312), (java.lang.String)(recoveredValue337));
                              return (java.lang.String)(recoveredValue366);
                           }
                        }
                     } else {
                        if (recoveredValue227 != 46) {
                           int recoveredValue371;
                           joinrecoveredValue367: {
                     if (recoveredValue227 != 44) {
                              recoveredValue371 = (int)(recoveredValue153);
                              break joinrecoveredValue367;
                           } else {
                              int recoveredValue369 = recoveredValue153 + (1);
                              recoveredValue371 = (int)(recoveredValue369);
                              break joinrecoveredValue367;
                           }
                           }
                           int recoveredValue372 = recoveredValue154 + (-1);
                           int recoveredValue373 = (int)(recoveredValue371);
                           int recoveredValue374 = (int)(recoveredValue372);
                           int recoveredValue375 = (int)(recoveredValue372);
                           recoveredValue153 = recoveredValue373;
                           recoveredValue154 = recoveredValue374;
                           recoveredValue155 = recoveredValue375;
                           continue looprecoveredValue156;
                        } else {
                           java.lang.String recoveredValue389;
                           double recoveredValue390;
                           java.lang.String recoveredValue391;
                           joinrecoveredValue376: {
                     if (recoveredValue153 <= 0) {
                              recoveredValue389 = (java.lang.String)(arg0);
                     recoveredValue390 = (double)(arg1);
                     recoveredValue391 = (java.lang.String)(arg0);
                              break joinrecoveredValue376;
                           } else {
                              double recoveredValue378 = (double)(recoveredValue153);
                              double recoveredValue379 = java.lang.Math.pow((double)(1000.0D), (double)(recoveredValue378));
                              double recoveredValue380 = (arg1 / recoveredValue379);
                              double recoveredValue381 = recoveredValue380;
                              if (recoveredValue154 >= 0) {
                                 int recoveredValue382 = (recoveredValue154 + 1);
                                 java.lang.String recoveredValue383 = com.spire.presentation.packages.sprraia.spr_u00A7__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue382), (int)(recoveredValue153));
                                 java.lang.String recoveredValue384 = recoveredValue383;
                                 recoveredValue389 = (java.lang.String)(recoveredValue384);
                     recoveredValue390 = (double)(recoveredValue381);
                     recoveredValue391 = (java.lang.String)(recoveredValue384);
                                 break joinrecoveredValue376;
                              } else {
                                 java.lang.String recoveredValue386 = ((java.lang.String)(arg0)).substring((int)(recoveredValue153));
                                 java.lang.String recoveredValue387 = recoveredValue386;
                                 recoveredValue389 = (java.lang.String)(recoveredValue387);
                     recoveredValue390 = (double)(recoveredValue381);
                     recoveredValue391 = (java.lang.String)(recoveredValue386);
                                 break joinrecoveredValue376;
                              }
                           }
                           }
                           java.lang.String recoveredValue392 = "!*";
                           java.lang.String recoveredValue393 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue392));
                           int recoveredValue394 = ((java.lang.String)(recoveredValue391)).indexOf((java.lang.String)(recoveredValue393));
                           if (recoveredValue394 != -1) {
                              java.lang.String recoveredValue395 = com.spire.presentation.packages.sprrbba.spr_u2505__u322B__u20E1_((java.lang.String)(recoveredValue389), (double)(recoveredValue390));
                              return (java.lang.String)(recoveredValue395);
                           } else {
                              java.lang.String recoveredValue396 = "\u0012+";
                              java.lang.String recoveredValue397 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue396));
                              int recoveredValue398 = ((java.lang.String)(recoveredValue389)).indexOf((java.lang.String)(recoveredValue397));
                              if (!(recoveredValue398 == -1)) {
                                 java.lang.String recoveredValue399 = com.spire.presentation.packages.sprrbba.spr_u2505__u322B__u20E1_((java.lang.String)(recoveredValue389), (double)(recoveredValue390));
                                 return (java.lang.String)(recoveredValue399);
                              }
                              int recoveredValue400 = ((java.lang.String)(recoveredValue389)).indexOf((int)(34));
                              if (!(recoveredValue400 == -1)) {
                                 java.lang.String recoveredValue401 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue390), (java.lang.String)(recoveredValue389));
                                 return (java.lang.String)(recoveredValue401);
                              }
                              int recoveredValue402 = ((java.lang.String)(recoveredValue389)).indexOf((int)(69));
                              if (recoveredValue402 != -1) {
                                 java.lang.String recoveredValue403 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue390), (java.lang.String)(recoveredValue389));
                                 return (java.lang.String)(recoveredValue403);
                              } else {
                                 int recoveredValue404 = ((java.lang.String)(recoveredValue389)).indexOf((int)(101));
                                 if (!(recoveredValue404 == -1)) {
                                    java.lang.String recoveredValue405 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue390), (java.lang.String)(recoveredValue389));
                                    return (java.lang.String)(recoveredValue405);
                                 }
                                 java.lang.String recoveredValue406 = "\\";
                                 boolean recoveredValue407 = ((java.lang.String)(recoveredValue389)).startsWith((java.lang.String)(recoveredValue406));
                                 java.lang.String recoveredValue415;
                                 joinrecoveredValue408: {
                           if ((recoveredValue407 ? 1 : 0) == 0) {
                                    recoveredValue415 = (java.lang.String)(recoveredValue389);
                                    break joinrecoveredValue408;
                                 } else {
                                    java.lang.String recoveredValue410 = "\\";
                                    java.lang.String recoveredValue411 = "";
                                    java.lang.String recoveredValue412 = ((java.lang.String)(recoveredValue389)).replace((java.lang.CharSequence)(recoveredValue410), (java.lang.CharSequence)(recoveredValue411));
                                    java.lang.String recoveredValue413 = recoveredValue412;
                                    recoveredValue415 = (java.lang.String)(recoveredValue413);
                                    break joinrecoveredValue408;
                                 }
                                 }
                                 com.spire.presentation.packages.sprruha recoveredValue419 = new com.spire.presentation.packages.sprruha((java.lang.String)((com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(("K&No8tiO8Ti&H$<&NPt#orT#OS>'=Ut#orT#Or<S?'1"))))));
                                 com.spire.presentation.packages.sprruha recoveredValue420 = recoveredValue419;
                                 com.spire.presentation.packages.sprxwha recoveredValue421 = ((com.spire.presentation.packages.sprruha)(recoveredValue419)).spr_u215A__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue415));
                                 com.spire.presentation.packages.sprxwha recoveredValue422 = recoveredValue421;
                                 boolean recoveredValue423 = ((com.spire.presentation.packages.sprxwha)(recoveredValue421)).spr_u2587__u2019__uFEFF__u2014_();
                                 if (!((recoveredValue423 ? 1 : 0) == 0)) {
                                    java.lang.StringBuilder recoveredValue425 = new java.lang.StringBuilder();
                                    com.spire.presentation.packages.spriuha recoveredValue426 = ((com.spire.presentation.packages.sprxwha)(recoveredValue422)).spr_u2120__uFE34__uFEFF__u2014_();
                                    com.spire.presentation.packages.sprisha recoveredValue427 = ((com.spire.presentation.packages.spriuha)(recoveredValue426)).spr_u232C__u00A9_((int)(1));
                                    java.lang.String recoveredValue428 = ((com.spire.presentation.packages.sprisha)(recoveredValue427)).spr_u2540_();
                                    java.lang.StringBuilder recoveredValue429 = ((java.lang.StringBuilder)(recoveredValue425)).insert((int)(0), (java.lang.String)(recoveredValue428));
                                    com.spire.presentation.packages.spriuha recoveredValue430 = ((com.spire.presentation.packages.sprxwha)(recoveredValue422)).spr_u2120__uFE34__uFEFF__u2014_();
                                    com.spire.presentation.packages.sprisha recoveredValue431 = ((com.spire.presentation.packages.spriuha)(recoveredValue430)).spr_u232C__u00A9_((int)(2));
                                    java.lang.String recoveredValue432 = ((com.spire.presentation.packages.sprisha)(recoveredValue431)).spr_u2540_();
                                    java.lang.String recoveredValue433 = ";";
                                    java.lang.String recoveredValue434 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue433));
                                    java.lang.String recoveredValue435 = "";
                                    java.lang.String recoveredValue436 = ((java.lang.String)(recoveredValue432)).replace((java.lang.CharSequence)(recoveredValue434), (java.lang.CharSequence)(recoveredValue435));
                                    java.lang.String recoveredValue437 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue390), (java.lang.String)(recoveredValue436));
                                    java.lang.StringBuilder recoveredValue438 = ((java.lang.StringBuilder)(recoveredValue429)).append((java.lang.String)(recoveredValue437));
                                    com.spire.presentation.packages.spriuha recoveredValue439 = ((com.spire.presentation.packages.sprxwha)(recoveredValue422)).spr_u2120__uFE34__uFEFF__u2014_();
                                    com.spire.presentation.packages.sprisha recoveredValue440 = ((com.spire.presentation.packages.spriuha)(recoveredValue439)).spr_u232C__u00A9_((int)(3));
                                    java.lang.String recoveredValue441 = ((com.spire.presentation.packages.sprisha)(recoveredValue440)).spr_u2540_();
                                    java.lang.StringBuilder recoveredValue442 = ((java.lang.StringBuilder)(recoveredValue438)).append((java.lang.String)(recoveredValue441));
                                    java.lang.String recoveredValue443 = ((java.lang.StringBuilder)(recoveredValue442)).toString();
                                    return (java.lang.String)(recoveredValue443);
                                 }
                                 java.lang.String recoveredValue444 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue390), (java.lang.String)(recoveredValue415));
                                 return (java.lang.String)(recoveredValue444);
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue445 = 0;
            int recoveredValue446 = ((java.lang.String)(arg0)).length();
            int recoveredValue447 = (recoveredValue446 - 1);
            int recoveredValue448 = recoveredValue447;
            char recoveredValue449 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue447));
            int recoveredValue454;
            joinrecoveredValue450: {
      if (recoveredValue449 != 41) {
               recoveredValue454 = (int)(recoveredValue448);
               break joinrecoveredValue450;
            } else {
               int recoveredValue452 = recoveredValue448 + (-1);
               recoveredValue454 = (int)(recoveredValue452);
               break joinrecoveredValue450;
            }
            }
            int recoveredValue455 = recoveredValue454;
            int recoveredValue456 = (int)(recoveredValue445);
            int recoveredValue457 = (int)(recoveredValue455);
            int recoveredValue458 = (int)(recoveredValue454);
            looprecoveredValue459: while (true) {
               if (recoveredValue458 < 0) {
                  double recoveredValue460 = (double)(recoveredValue456);
                  double recoveredValue461 = java.lang.Math.pow((double)(1000.0D), (double)(recoveredValue460));
                  double recoveredValue462 = (arg1 / recoveredValue461);
                  double recoveredValue463 = recoveredValue462;
                  int recoveredValue464 = (recoveredValue454 - recoveredValue456);
                  int recoveredValue465 = (recoveredValue464 + 1);
                  java.lang.String recoveredValue466 = com.spire.presentation.packages.sprraia.spr_u00A7__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue465), (int)(recoveredValue456));
                  java.lang.String recoveredValue467 = recoveredValue466;
                  java.lang.String recoveredValue468 = "!*";
                  java.lang.String recoveredValue469 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue468));
                  int recoveredValue470 = ((java.lang.String)(recoveredValue466)).indexOf((java.lang.String)(recoveredValue469));
                  if (recoveredValue470 != -1) {
                     java.lang.String recoveredValue471 = com.spire.presentation.packages.sprrbba.spr_u2505__u322B__u20E1_((java.lang.String)(recoveredValue467), (double)(recoveredValue463));
                     return (java.lang.String)(recoveredValue471);
                  } else {
                     java.lang.String recoveredValue472 = "\u0012+";
                     java.lang.String recoveredValue473 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue472));
                     int recoveredValue474 = ((java.lang.String)(recoveredValue467)).indexOf((java.lang.String)(recoveredValue473));
                     if (!(recoveredValue474 == -1)) {
                        java.lang.String recoveredValue475 = com.spire.presentation.packages.sprrbba.spr_u2505__u322B__u20E1_((java.lang.String)(recoveredValue467), (double)(recoveredValue463));
                        return (java.lang.String)(recoveredValue475);
                     }
                     int recoveredValue476 = ((java.lang.String)(recoveredValue467)).indexOf((int)(34));
                     if (!(recoveredValue476 == -1)) {
                        java.lang.String recoveredValue477 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue463), (java.lang.String)(recoveredValue467));
                        return (java.lang.String)(recoveredValue477);
                     }
                     int recoveredValue478 = ((java.lang.String)(recoveredValue467)).indexOf((int)(69));
                     if (recoveredValue478 != -1) {
                        java.lang.String recoveredValue479 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue463), (java.lang.String)(recoveredValue467));
                        return (java.lang.String)(recoveredValue479);
                     } else {
                        int recoveredValue480 = ((java.lang.String)(recoveredValue467)).indexOf((int)(101));
                        if (!(recoveredValue480 == -1)) {
                           java.lang.String recoveredValue481 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue463), (java.lang.String)(recoveredValue467));
                           return (java.lang.String)(recoveredValue481);
                        }
                        java.lang.String recoveredValue482 = "\\";
                        boolean recoveredValue483 = ((java.lang.String)(recoveredValue467)).startsWith((java.lang.String)(recoveredValue482));
                        java.lang.String recoveredValue491;
                        joinrecoveredValue484: {
                  if ((recoveredValue483 ? 1 : 0) == 0) {
                           recoveredValue491 = (java.lang.String)(recoveredValue467);
                           break joinrecoveredValue484;
                        } else {
                           java.lang.String recoveredValue486 = "\\";
                           java.lang.String recoveredValue487 = "";
                           java.lang.String recoveredValue488 = ((java.lang.String)(recoveredValue467)).replace((java.lang.CharSequence)(recoveredValue486), (java.lang.CharSequence)(recoveredValue487));
                           java.lang.String recoveredValue489 = recoveredValue488;
                           recoveredValue491 = (java.lang.String)(recoveredValue489);
                           break joinrecoveredValue484;
                        }
                        }
                        com.spire.presentation.packages.sprruha recoveredValue495 = new com.spire.presentation.packages.sprruha((java.lang.String)((com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(("K&No8tiO8Ti&H$<&NPt#orT#OS>'=Ut#orT#Or<S?'1"))))));
                        com.spire.presentation.packages.sprruha recoveredValue496 = recoveredValue495;
                        com.spire.presentation.packages.sprxwha recoveredValue497 = ((com.spire.presentation.packages.sprruha)(recoveredValue495)).spr_u215A__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue491));
                        com.spire.presentation.packages.sprxwha recoveredValue498 = recoveredValue497;
                        boolean recoveredValue499 = ((com.spire.presentation.packages.sprxwha)(recoveredValue497)).spr_u2587__u2019__uFEFF__u2014_();
                        if (!((recoveredValue499 ? 1 : 0) == 0)) {
                           java.lang.StringBuilder recoveredValue501 = new java.lang.StringBuilder();
                           com.spire.presentation.packages.spriuha recoveredValue502 = ((com.spire.presentation.packages.sprxwha)(recoveredValue498)).spr_u2120__uFE34__uFEFF__u2014_();
                           com.spire.presentation.packages.sprisha recoveredValue503 = ((com.spire.presentation.packages.spriuha)(recoveredValue502)).spr_u232C__u00A9_((int)(1));
                           java.lang.String recoveredValue504 = ((com.spire.presentation.packages.sprisha)(recoveredValue503)).spr_u2540_();
                           java.lang.StringBuilder recoveredValue505 = ((java.lang.StringBuilder)(recoveredValue501)).insert((int)(0), (java.lang.String)(recoveredValue504));
                           com.spire.presentation.packages.spriuha recoveredValue506 = ((com.spire.presentation.packages.sprxwha)(recoveredValue498)).spr_u2120__uFE34__uFEFF__u2014_();
                           com.spire.presentation.packages.sprisha recoveredValue507 = ((com.spire.presentation.packages.spriuha)(recoveredValue506)).spr_u232C__u00A9_((int)(2));
                           java.lang.String recoveredValue508 = ((com.spire.presentation.packages.sprisha)(recoveredValue507)).spr_u2540_();
                           java.lang.String recoveredValue509 = ";";
                           java.lang.String recoveredValue510 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue509));
                           java.lang.String recoveredValue511 = "";
                           java.lang.String recoveredValue512 = ((java.lang.String)(recoveredValue508)).replace((java.lang.CharSequence)(recoveredValue510), (java.lang.CharSequence)(recoveredValue511));
                           java.lang.String recoveredValue513 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue463), (java.lang.String)(recoveredValue512));
                           java.lang.StringBuilder recoveredValue514 = ((java.lang.StringBuilder)(recoveredValue505)).append((java.lang.String)(recoveredValue513));
                           com.spire.presentation.packages.spriuha recoveredValue515 = ((com.spire.presentation.packages.sprxwha)(recoveredValue498)).spr_u2120__uFE34__uFEFF__u2014_();
                           com.spire.presentation.packages.sprisha recoveredValue516 = ((com.spire.presentation.packages.spriuha)(recoveredValue515)).spr_u232C__u00A9_((int)(3));
                           java.lang.String recoveredValue517 = ((com.spire.presentation.packages.sprisha)(recoveredValue516)).spr_u2540_();
                           java.lang.StringBuilder recoveredValue518 = ((java.lang.StringBuilder)(recoveredValue514)).append((java.lang.String)(recoveredValue517));
                           java.lang.String recoveredValue519 = ((java.lang.StringBuilder)(recoveredValue518)).toString();
                           return (java.lang.String)(recoveredValue519);
                        }
                        java.lang.String recoveredValue520 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue463), (java.lang.String)(recoveredValue491));
                        return (java.lang.String)(recoveredValue520);
                     }
                  }
               } else {
                  char recoveredValue521 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue457));
                  if (recoveredValue521 != 44) {
                     double recoveredValue522 = (double)(recoveredValue456);
                     double recoveredValue523 = java.lang.Math.pow((double)(1000.0D), (double)(recoveredValue522));
                     double recoveredValue524 = (arg1 / recoveredValue523);
                     double recoveredValue525 = recoveredValue524;
                     int recoveredValue526 = (recoveredValue454 - recoveredValue456);
                     int recoveredValue527 = (recoveredValue526 + 1);
                     java.lang.String recoveredValue528 = com.spire.presentation.packages.sprraia.spr_u00A7__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue527), (int)(recoveredValue456));
                     java.lang.String recoveredValue529 = recoveredValue528;
                     java.lang.String recoveredValue530 = "!*";
                     java.lang.String recoveredValue531 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue530));
                     int recoveredValue532 = ((java.lang.String)(recoveredValue528)).indexOf((java.lang.String)(recoveredValue531));
                     if (recoveredValue532 != -1) {
                        java.lang.String recoveredValue533 = com.spire.presentation.packages.sprrbba.spr_u2505__u322B__u20E1_((java.lang.String)(recoveredValue529), (double)(recoveredValue525));
                        return (java.lang.String)(recoveredValue533);
                     } else {
                        java.lang.String recoveredValue534 = "\u0012+";
                        java.lang.String recoveredValue535 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue534));
                        int recoveredValue536 = ((java.lang.String)(recoveredValue529)).indexOf((java.lang.String)(recoveredValue535));
                        if (!(recoveredValue536 == -1)) {
                           java.lang.String recoveredValue537 = com.spire.presentation.packages.sprrbba.spr_u2505__u322B__u20E1_((java.lang.String)(recoveredValue529), (double)(recoveredValue525));
                           return (java.lang.String)(recoveredValue537);
                        }
                        int recoveredValue538 = ((java.lang.String)(recoveredValue529)).indexOf((int)(34));
                        if (!(recoveredValue538 == -1)) {
                           java.lang.String recoveredValue539 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue525), (java.lang.String)(recoveredValue529));
                           return (java.lang.String)(recoveredValue539);
                        }
                        int recoveredValue540 = ((java.lang.String)(recoveredValue529)).indexOf((int)(69));
                        if (recoveredValue540 != -1) {
                           java.lang.String recoveredValue541 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue525), (java.lang.String)(recoveredValue529));
                           return (java.lang.String)(recoveredValue541);
                        } else {
                           int recoveredValue542 = ((java.lang.String)(recoveredValue529)).indexOf((int)(101));
                           if (!(recoveredValue542 == -1)) {
                              java.lang.String recoveredValue543 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue525), (java.lang.String)(recoveredValue529));
                              return (java.lang.String)(recoveredValue543);
                           }
                           java.lang.String recoveredValue544 = "\\";
                           boolean recoveredValue545 = ((java.lang.String)(recoveredValue529)).startsWith((java.lang.String)(recoveredValue544));
                           java.lang.String recoveredValue553;
                           joinrecoveredValue546: {
                     if ((recoveredValue545 ? 1 : 0) == 0) {
                              recoveredValue553 = (java.lang.String)(recoveredValue529);
                              break joinrecoveredValue546;
                           } else {
                              java.lang.String recoveredValue548 = "\\";
                              java.lang.String recoveredValue549 = "";
                              java.lang.String recoveredValue550 = ((java.lang.String)(recoveredValue529)).replace((java.lang.CharSequence)(recoveredValue548), (java.lang.CharSequence)(recoveredValue549));
                              java.lang.String recoveredValue551 = recoveredValue550;
                              recoveredValue553 = (java.lang.String)(recoveredValue551);
                              break joinrecoveredValue546;
                           }
                           }
                           com.spire.presentation.packages.sprruha recoveredValue557 = new com.spire.presentation.packages.sprruha((java.lang.String)((com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(("K&No8tiO8Ti&H$<&NPt#orT#OS>'=Ut#orT#Or<S?'1"))))));
                           com.spire.presentation.packages.sprruha recoveredValue558 = recoveredValue557;
                           com.spire.presentation.packages.sprxwha recoveredValue559 = ((com.spire.presentation.packages.sprruha)(recoveredValue557)).spr_u215A__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue553));
                           com.spire.presentation.packages.sprxwha recoveredValue560 = recoveredValue559;
                           boolean recoveredValue561 = ((com.spire.presentation.packages.sprxwha)(recoveredValue559)).spr_u2587__u2019__uFEFF__u2014_();
                           if (!((recoveredValue561 ? 1 : 0) == 0)) {
                              java.lang.StringBuilder recoveredValue563 = new java.lang.StringBuilder();
                              com.spire.presentation.packages.spriuha recoveredValue564 = ((com.spire.presentation.packages.sprxwha)(recoveredValue560)).spr_u2120__uFE34__uFEFF__u2014_();
                              com.spire.presentation.packages.sprisha recoveredValue565 = ((com.spire.presentation.packages.spriuha)(recoveredValue564)).spr_u232C__u00A9_((int)(1));
                              java.lang.String recoveredValue566 = ((com.spire.presentation.packages.sprisha)(recoveredValue565)).spr_u2540_();
                              java.lang.StringBuilder recoveredValue567 = ((java.lang.StringBuilder)(recoveredValue563)).insert((int)(0), (java.lang.String)(recoveredValue566));
                              com.spire.presentation.packages.spriuha recoveredValue568 = ((com.spire.presentation.packages.sprxwha)(recoveredValue560)).spr_u2120__uFE34__uFEFF__u2014_();
                              com.spire.presentation.packages.sprisha recoveredValue569 = ((com.spire.presentation.packages.spriuha)(recoveredValue568)).spr_u232C__u00A9_((int)(2));
                              java.lang.String recoveredValue570 = ((com.spire.presentation.packages.sprisha)(recoveredValue569)).spr_u2540_();
                              java.lang.String recoveredValue571 = ";";
                              java.lang.String recoveredValue572 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue571));
                              java.lang.String recoveredValue573 = "";
                              java.lang.String recoveredValue574 = ((java.lang.String)(recoveredValue570)).replace((java.lang.CharSequence)(recoveredValue572), (java.lang.CharSequence)(recoveredValue573));
                              java.lang.String recoveredValue575 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue525), (java.lang.String)(recoveredValue574));
                              java.lang.StringBuilder recoveredValue576 = ((java.lang.StringBuilder)(recoveredValue567)).append((java.lang.String)(recoveredValue575));
                              com.spire.presentation.packages.spriuha recoveredValue577 = ((com.spire.presentation.packages.sprxwha)(recoveredValue560)).spr_u2120__uFE34__uFEFF__u2014_();
                              com.spire.presentation.packages.sprisha recoveredValue578 = ((com.spire.presentation.packages.spriuha)(recoveredValue577)).spr_u232C__u00A9_((int)(3));
                              java.lang.String recoveredValue579 = ((com.spire.presentation.packages.sprisha)(recoveredValue578)).spr_u2540_();
                              java.lang.StringBuilder recoveredValue580 = ((java.lang.StringBuilder)(recoveredValue576)).append((java.lang.String)(recoveredValue579));
                              java.lang.String recoveredValue581 = ((java.lang.StringBuilder)(recoveredValue580)).toString();
                              return (java.lang.String)(recoveredValue581);
                           }
                           java.lang.String recoveredValue582 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue525), (java.lang.String)(recoveredValue553));
                           return (java.lang.String)(recoveredValue582);
                        }
                     }
                  } else {
                     int recoveredValue583 = recoveredValue457 + (-1);
                     int recoveredValue584 = recoveredValue456 + (1);
                     int recoveredValue585 = (int)(recoveredValue584);
                     int recoveredValue586 = (int)(recoveredValue583);
                     int recoveredValue587 = (int)(recoveredValue583);
                     recoveredValue456 = recoveredValue585;
                     recoveredValue457 = recoveredValue586;
                     recoveredValue458 = recoveredValue587;
                     continue looprecoveredValue459;
                  }
               }
            }
         }
      }
   }

   private static java.lang.String spr_u2583__u322B__u20E1_(java.lang.String arg0) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      int recoveredValue1 = recoveredValue0;
      java.lang.StringBuilder recoveredValue3 = new java.lang.StringBuilder((int)(recoveredValue1));
      java.lang.StringBuilder recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 >= recoveredValue1) {
            java.lang.String recoveredValue9 = ((java.lang.StringBuilder)(recoveredValue4)).toString();
            return (java.lang.String)(recoveredValue9);
         } else {
            char recoveredValue10 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
            switch ((int)(recoveredValue10)) {
               case 34: {
               int recoveredValue11 = recoveredValue6 + (1);
               looprecoveredValue12: while (true) {
                  if (0 != 0) {
                     continue looprecoveredValue12;
                  } else {
                     int recoveredValue13 = (int)(recoveredValue11);
                     int recoveredValue14 = (int)(recoveredValue11);
                     looprecoveredValue15: while (true) {
                        if (recoveredValue14 >= recoveredValue1) {
                           int recoveredValue16 = recoveredValue13 + (1);
                           int recoveredValue17 = (int)(recoveredValue16);
                           int recoveredValue18 = (int)(recoveredValue16);
                           recoveredValue6 = recoveredValue17;
                           recoveredValue7 = recoveredValue18;
                           continue looprecoveredValue8;
                        } else {
                           char recoveredValue19 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue13));
                           if (recoveredValue19 != 34) {
                              int recoveredValue20 = recoveredValue13 + (1);
                              int recoveredValue21 = (int)(recoveredValue20);
                              int recoveredValue22 = (int)(recoveredValue20);
                              recoveredValue13 = recoveredValue21;
                              recoveredValue14 = recoveredValue22;
                              continue looprecoveredValue15;
                           } else {
                              int recoveredValue23 = recoveredValue13 + (1);
                              int recoveredValue24 = (int)(recoveredValue23);
                              int recoveredValue25 = (int)(recoveredValue23);
                              recoveredValue6 = recoveredValue24;
                              recoveredValue7 = recoveredValue25;
                              continue looprecoveredValue8;
                           }
                        }
                     }
                  }
               }
               }
               default: {
               char recoveredValue26 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
               java.lang.StringBuilder recoveredValue27 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)(recoveredValue26));
               int recoveredValue28 = recoveredValue6 + (1);
               int recoveredValue29 = (int)(recoveredValue28);
               int recoveredValue30 = (int)(recoveredValue28);
               recoveredValue6 = recoveredValue29;
               recoveredValue7 = recoveredValue30;
               continue looprecoveredValue8;
               }
            }
         }
      }
   }

   private static java.lang.String spr_u257C__u322B__u20E1_(java.lang.String arg0, com.spire.presentation.packages.spryhba arg1) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      int recoveredValue1 = recoveredValue0;
      java.lang.StringBuilder recoveredValue3 = new java.lang.StringBuilder((int)(recoveredValue1));
      java.lang.StringBuilder recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 >= recoveredValue1) {
            java.lang.String recoveredValue9 = ((java.lang.StringBuilder)(recoveredValue4)).toString();
            java.lang.String recoveredValue10 = recoveredValue9;
            int[] recoveredValue11 = com.spire.presentation.packages.sprfjba.spr_u2031_;
            int recoveredValue12 = ((com.spire.presentation.packages.spryhba)(arg1)).ordinal();
            int recoveredValue13 = recoveredValue11[recoveredValue12];
            switch ((int)(recoveredValue13)) {
               case 2: {
               java.lang.String recoveredValue14 = (java.lang.String)(recoveredValue10);
               looprecoveredValue15: while (true) {
                  if (0 != 0) {
                     java.lang.String recoveredValue16 = (java.lang.String)(recoveredValue14);
                     recoveredValue14 = recoveredValue16;
                     continue looprecoveredValue15;
                  } else {
                     java.lang.String recoveredValue17 = "v \u0000B\u00154\u001dY";
                     java.lang.String recoveredValue18 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
                     boolean recoveredValue19 = ((java.lang.String)(recoveredValue14)).startsWith((java.lang.String)(recoveredValue18));
                     java.lang.String recoveredValue29;
                     joinrecoveredValue20: {
               if ((recoveredValue19 ? 1 : 0) == 0) {
                        recoveredValue29 = (java.lang.String)(recoveredValue10);
                        break joinrecoveredValue20;
                     } else {
                        java.lang.String recoveredValue22 = "CXCXR5jqR9";
                        java.lang.String recoveredValue23 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue22));
                        java.lang.String recoveredValue24 = "I`\u0003$`I`I";
                        java.lang.String recoveredValue25 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue24));
                        java.lang.String recoveredValue26 = ((java.lang.String)(recoveredValue10)).replace((java.lang.CharSequence)(recoveredValue23), (java.lang.CharSequence)(recoveredValue25));
                        java.lang.String recoveredValue27 = recoveredValue26;
                        recoveredValue29 = (java.lang.String)(recoveredValue27);
                        break joinrecoveredValue20;
                     }
                     }
                     return (java.lang.String)(recoveredValue29);
                  }
               }
               }
               default: {
               return (java.lang.String)(recoveredValue10);
               }
            }
         } else {
            char recoveredValue30 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
            switch ((int)(recoveredValue30)) {
               case 34: {
               int recoveredValue31 = (int)(recoveredValue6);
               java.lang.StringBuilder recoveredValue32 = (java.lang.StringBuilder)(recoveredValue4);
               looprecoveredValue33: while (true) {
                  if (0 != 0) {
                     int recoveredValue34 = (int)(recoveredValue31);
                     java.lang.StringBuilder recoveredValue35 = (java.lang.StringBuilder)(recoveredValue32);
                     recoveredValue31 = recoveredValue34;
                     recoveredValue32 = recoveredValue35;
                     continue looprecoveredValue33;
                  } else {
                     int recoveredValue36 = recoveredValue31 + (1);
                     char recoveredValue37 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue31));
                     java.lang.StringBuilder recoveredValue38 = ((java.lang.StringBuilder)(recoveredValue32)).append((char)(recoveredValue37));
                     int recoveredValue39 = (int)(recoveredValue36);
                     int recoveredValue40 = (int)(recoveredValue36);
                     looprecoveredValue41: while (true) {
                        if (recoveredValue40 >= recoveredValue1) {
                           int recoveredValue42 = recoveredValue39 + (1);
                           int recoveredValue43 = (int)(recoveredValue42);
                           int recoveredValue44 = (int)(recoveredValue42);
                           recoveredValue6 = recoveredValue43;
                           recoveredValue7 = recoveredValue44;
                           continue looprecoveredValue8;
                        } else {
                           char recoveredValue45 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue39));
                           java.lang.StringBuilder recoveredValue46 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)(recoveredValue45));
                           char recoveredValue47 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue39));
                           if (recoveredValue47 != 34) {
                              int recoveredValue48 = recoveredValue39 + (1);
                              int recoveredValue49 = (int)(recoveredValue48);
                              int recoveredValue50 = (int)(recoveredValue48);
                              recoveredValue39 = recoveredValue49;
                              recoveredValue40 = recoveredValue50;
                              continue looprecoveredValue41;
                           } else {
                              int recoveredValue51 = recoveredValue39 + (1);
                              int recoveredValue52 = (int)(recoveredValue51);
                              int recoveredValue53 = (int)(recoveredValue51);
                              recoveredValue6 = recoveredValue52;
                              recoveredValue7 = recoveredValue53;
                              continue looprecoveredValue8;
                           }
                        }
                     }
                  }
               }
               }
               case 35: case 36: case 37: case 38: case 40: case 41: case 44: case 45: case 46: case 47: case 48: case 49: case 50: case 51: case 52: case 53: case 54: case 55: case 56: case 57: case 58: case 59: case 60: case 61: case 62: case 63: case 64: case 66: case 67: case 69: case 70: case 73: case 75: case 76: case 78: case 79: case 80: case 81: case 82: case 83: case 85: case 86: case 87: case 88: case 90: case 91: case 93: case 94: case 96: case 98: case 99: case 101: case 102: case 105: case 106: case 107: case 108: case 110: case 111: case 112: case 113: case 114: case 115: case 116: case 117: case 118: case 119: case 120: default: {
               char recoveredValue54 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
               java.lang.StringBuilder recoveredValue55 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)(recoveredValue54));
               int recoveredValue56 = recoveredValue6 + (1);
               int recoveredValue57 = (int)(recoveredValue56);
               int recoveredValue58 = (int)(recoveredValue56);
               recoveredValue6 = recoveredValue57;
               recoveredValue7 = recoveredValue58;
               continue looprecoveredValue8;
               }
               case 39: {
               java.lang.String recoveredValue59 = ",2";
               java.lang.String recoveredValue60 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue59));
               java.lang.StringBuilder recoveredValue61 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue4), (java.lang.String)(recoveredValue60));
               int recoveredValue62 = (int)(recoveredValue6);
               looprecoveredValue63: while (true) {
                  int recoveredValue64 = recoveredValue62 + (1);
                  if (recoveredValue64 >= recoveredValue1) {
                     java.lang.StringBuilder recoveredValue65 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)((char)(34)));
                     int recoveredValue66 = recoveredValue64 + (1);
                     int recoveredValue67 = (int)(recoveredValue66);
                     int recoveredValue68 = (int)(recoveredValue66);
                     recoveredValue6 = recoveredValue67;
                     recoveredValue7 = recoveredValue68;
                     continue looprecoveredValue8;
                  } else {
                     char recoveredValue69 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue64));
                     if (recoveredValue69 != 39) {
                        char recoveredValue70 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue64));
                        if (recoveredValue70 != 92) {
                           int recoveredValue71 = recoveredValue64 + (-1);
                           java.lang.StringBuilder recoveredValue72 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)((char)(34)));
                           int recoveredValue73 = recoveredValue71 + (1);
                           int recoveredValue74 = (int)(recoveredValue73);
                           int recoveredValue75 = (int)(recoveredValue73);
                           recoveredValue6 = recoveredValue74;
                           recoveredValue7 = recoveredValue75;
                           continue looprecoveredValue8;
                        } else {
                           int recoveredValue76 = recoveredValue64 + (1);
                           int recoveredValue77 = (recoveredValue64 + 1);
                           char recoveredValue78 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue77));
                           java.lang.StringBuilder recoveredValue79 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)(recoveredValue78));
                           int recoveredValue80 = (int)(recoveredValue76);
                           recoveredValue62 = recoveredValue80;
                           continue looprecoveredValue63;
                        }
                     } else {
                        java.lang.StringBuilder recoveredValue81 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)((char)(39)));
                        int recoveredValue82 = (int)(recoveredValue64);
                        recoveredValue62 = recoveredValue82;
                        continue looprecoveredValue63;
                     }
                  }
               }
               }
               case 42: {
               int recoveredValue83 = recoveredValue6 + (1);
               int recoveredValue84 = (int)(recoveredValue83);
               int recoveredValue85 = (int)(recoveredValue83);
               recoveredValue6 = recoveredValue84;
               recoveredValue7 = recoveredValue85;
               continue looprecoveredValue8;
               }
               case 43: {
               if (recoveredValue6 == 0) {
                  char recoveredValue86 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
                  java.lang.StringBuilder recoveredValue87 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)(recoveredValue86));
                  int recoveredValue88 = recoveredValue6 + (1);
                  int recoveredValue89 = (int)(recoveredValue88);
                  int recoveredValue90 = (int)(recoveredValue88);
                  recoveredValue6 = recoveredValue89;
                  recoveredValue7 = recoveredValue90;
                  continue looprecoveredValue8;
               } else {
                  int recoveredValue91 = (recoveredValue6 - 1);
                  char recoveredValue92 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue91));
                  if (recoveredValue92 != 69) {
                     char recoveredValue93 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
                     java.lang.StringBuilder recoveredValue94 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)(recoveredValue93));
                     int recoveredValue95 = recoveredValue6 + (1);
                     int recoveredValue96 = (int)(recoveredValue95);
                     int recoveredValue97 = (int)(recoveredValue95);
                     recoveredValue6 = recoveredValue96;
                     recoveredValue7 = recoveredValue97;
                     continue looprecoveredValue8;
                  } else {
                     int recoveredValue98 = recoveredValue6 + (1);
                     int recoveredValue99 = (int)(recoveredValue98);
                     int recoveredValue100 = (int)(recoveredValue98);
                     recoveredValue6 = recoveredValue99;
                     recoveredValue7 = recoveredValue100;
                     continue looprecoveredValue8;
                  }
               }
               }
               case 65: case 97: {
               int recoveredValue101 = ((java.lang.String)(arg0)).length();
               int recoveredValue102 = (recoveredValue101 - recoveredValue6);
               if (recoveredValue102 < 3) {
                  int recoveredValue103 = ((java.lang.String)(arg0)).length();
                  int recoveredValue104 = (recoveredValue6 + 4);
                  if (recoveredValue103 <= recoveredValue104) {
                     int[] recoveredValue105 = com.spire.presentation.packages.sprfjba.spr_u2031_;
                     int recoveredValue106 = ((com.spire.presentation.packages.spryhba)(arg1)).ordinal();
                     int recoveredValue107 = recoveredValue105[recoveredValue106];
                     switch ((int)(recoveredValue107)) {
                        case 1: {
                        java.lang.StringBuilder recoveredValue108 = (java.lang.StringBuilder)(recoveredValue4);
                        looprecoveredValue109: while (true) {
                           if (0 != 0) {
                              java.lang.StringBuilder recoveredValue110 = (java.lang.StringBuilder)(recoveredValue108);
                              recoveredValue108 = recoveredValue110;
                              continue looprecoveredValue109;
                           } else {
                              java.lang.StringBuilder recoveredValue111 = ((java.lang.StringBuilder)(recoveredValue108)).append((char)((char)(121)));
                              int recoveredValue112 = recoveredValue6 + (1);
                              int recoveredValue113 = (int)(recoveredValue112);
                              int recoveredValue114 = (int)(recoveredValue112);
                              recoveredValue6 = recoveredValue113;
                              recoveredValue7 = recoveredValue114;
                              continue looprecoveredValue8;
                           }
                        }
                        }
                        default: {
                        char recoveredValue115 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
                        java.lang.StringBuilder recoveredValue116 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)(recoveredValue115));
                        int recoveredValue117 = recoveredValue6 + (1);
                        int recoveredValue118 = (int)(recoveredValue117);
                        int recoveredValue119 = (int)(recoveredValue117);
                        recoveredValue6 = recoveredValue118;
                        recoveredValue7 = recoveredValue119;
                        continue looprecoveredValue8;
                        }
                     }
                  } else {
                     int recoveredValue120 = (recoveredValue6 + 1);
                     char recoveredValue121 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue120));
                     if (recoveredValue121 != 77) {
                        int[] recoveredValue122 = com.spire.presentation.packages.sprfjba.spr_u2031_;
                        int recoveredValue123 = ((com.spire.presentation.packages.spryhba)(arg1)).ordinal();
                        int recoveredValue124 = recoveredValue122[recoveredValue123];
                        switch ((int)(recoveredValue124)) {
                           case 1: {
                           java.lang.StringBuilder recoveredValue125 = (java.lang.StringBuilder)(recoveredValue4);
                           looprecoveredValue126: while (true) {
                              if (0 != 0) {
                                 java.lang.StringBuilder recoveredValue127 = (java.lang.StringBuilder)(recoveredValue125);
                                 recoveredValue125 = recoveredValue127;
                                 continue looprecoveredValue126;
                              } else {
                                 java.lang.StringBuilder recoveredValue128 = ((java.lang.StringBuilder)(recoveredValue125)).append((char)((char)(121)));
                                 int recoveredValue129 = recoveredValue6 + (1);
                                 int recoveredValue130 = (int)(recoveredValue129);
                                 int recoveredValue131 = (int)(recoveredValue129);
                                 recoveredValue6 = recoveredValue130;
                                 recoveredValue7 = recoveredValue131;
                                 continue looprecoveredValue8;
                              }
                           }
                           }
                           default: {
                           char recoveredValue132 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
                           java.lang.StringBuilder recoveredValue133 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)(recoveredValue132));
                           int recoveredValue134 = recoveredValue6 + (1);
                           int recoveredValue135 = (int)(recoveredValue134);
                           int recoveredValue136 = (int)(recoveredValue134);
                           recoveredValue6 = recoveredValue135;
                           recoveredValue7 = recoveredValue136;
                           continue looprecoveredValue8;
                           }
                        }
                     } else {
                        int recoveredValue137 = (recoveredValue6 + 2);
                        char recoveredValue138 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue137));
                        if (recoveredValue138 != 47) {
                           int[] recoveredValue139 = com.spire.presentation.packages.sprfjba.spr_u2031_;
                           int recoveredValue140 = ((com.spire.presentation.packages.spryhba)(arg1)).ordinal();
                           int recoveredValue141 = recoveredValue139[recoveredValue140];
                           switch ((int)(recoveredValue141)) {
                              case 1: {
                              java.lang.StringBuilder recoveredValue142 = (java.lang.StringBuilder)(recoveredValue4);
                              looprecoveredValue143: while (true) {
                                 if (0 != 0) {
                                    java.lang.StringBuilder recoveredValue144 = (java.lang.StringBuilder)(recoveredValue142);
                                    recoveredValue142 = recoveredValue144;
                                    continue looprecoveredValue143;
                                 } else {
                                    java.lang.StringBuilder recoveredValue145 = ((java.lang.StringBuilder)(recoveredValue142)).append((char)((char)(121)));
                                    int recoveredValue146 = recoveredValue6 + (1);
                                    int recoveredValue147 = (int)(recoveredValue146);
                                    int recoveredValue148 = (int)(recoveredValue146);
                                    recoveredValue6 = recoveredValue147;
                                    recoveredValue7 = recoveredValue148;
                                    continue looprecoveredValue8;
                                 }
                              }
                              }
                              default: {
                              char recoveredValue149 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
                              java.lang.StringBuilder recoveredValue150 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)(recoveredValue149));
                              int recoveredValue151 = recoveredValue6 + (1);
                              int recoveredValue152 = (int)(recoveredValue151);
                              int recoveredValue153 = (int)(recoveredValue151);
                              recoveredValue6 = recoveredValue152;
                              recoveredValue7 = recoveredValue153;
                              continue looprecoveredValue8;
                              }
                           }
                        } else {
                           int recoveredValue154 = (recoveredValue6 + 3);
                           char recoveredValue155 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue154));
                           if (recoveredValue155 != 80) {
                              int[] recoveredValue156 = com.spire.presentation.packages.sprfjba.spr_u2031_;
                              int recoveredValue157 = ((com.spire.presentation.packages.spryhba)(arg1)).ordinal();
                              int recoveredValue158 = recoveredValue156[recoveredValue157];
                              switch ((int)(recoveredValue158)) {
                                 case 1: {
                                 java.lang.StringBuilder recoveredValue159 = (java.lang.StringBuilder)(recoveredValue4);
                                 looprecoveredValue160: while (true) {
                                    if (0 != 0) {
                                       java.lang.StringBuilder recoveredValue161 = (java.lang.StringBuilder)(recoveredValue159);
                                       recoveredValue159 = recoveredValue161;
                                       continue looprecoveredValue160;
                                    } else {
                                       java.lang.StringBuilder recoveredValue162 = ((java.lang.StringBuilder)(recoveredValue159)).append((char)((char)(121)));
                                       int recoveredValue163 = recoveredValue6 + (1);
                                       int recoveredValue164 = (int)(recoveredValue163);
                                       int recoveredValue165 = (int)(recoveredValue163);
                                       recoveredValue6 = recoveredValue164;
                                       recoveredValue7 = recoveredValue165;
                                       continue looprecoveredValue8;
                                    }
                                 }
                                 }
                                 default: {
                                 char recoveredValue166 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
                                 java.lang.StringBuilder recoveredValue167 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)(recoveredValue166));
                                 int recoveredValue168 = recoveredValue6 + (1);
                                 int recoveredValue169 = (int)(recoveredValue168);
                                 int recoveredValue170 = (int)(recoveredValue168);
                                 recoveredValue6 = recoveredValue169;
                                 recoveredValue7 = recoveredValue170;
                                 continue looprecoveredValue8;
                                 }
                              }
                           } else {
                              int recoveredValue171 = (recoveredValue6 + 4);
                              char recoveredValue172 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue171));
                              if (recoveredValue172 != 77) {
                                 int[] recoveredValue173 = com.spire.presentation.packages.sprfjba.spr_u2031_;
                                 int recoveredValue174 = ((com.spire.presentation.packages.spryhba)(arg1)).ordinal();
                                 int recoveredValue175 = recoveredValue173[recoveredValue174];
                                 switch ((int)(recoveredValue175)) {
                                    case 1: {
                                    java.lang.StringBuilder recoveredValue176 = (java.lang.StringBuilder)(recoveredValue4);
                                    looprecoveredValue177: while (true) {
                                       if (0 != 0) {
                                          java.lang.StringBuilder recoveredValue178 = (java.lang.StringBuilder)(recoveredValue176);
                                          recoveredValue176 = recoveredValue178;
                                          continue looprecoveredValue177;
                                       } else {
                                          java.lang.StringBuilder recoveredValue179 = ((java.lang.StringBuilder)(recoveredValue176)).append((char)((char)(121)));
                                          int recoveredValue180 = recoveredValue6 + (1);
                                          int recoveredValue181 = (int)(recoveredValue180);
                                          int recoveredValue182 = (int)(recoveredValue180);
                                          recoveredValue6 = recoveredValue181;
                                          recoveredValue7 = recoveredValue182;
                                          continue looprecoveredValue8;
                                       }
                                    }
                                    }
                                    default: {
                                    char recoveredValue183 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
                                    java.lang.StringBuilder recoveredValue184 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)(recoveredValue183));
                                    int recoveredValue185 = recoveredValue6 + (1);
                                    int recoveredValue186 = (int)(recoveredValue185);
                                    int recoveredValue187 = (int)(recoveredValue185);
                                    recoveredValue6 = recoveredValue186;
                                    recoveredValue7 = recoveredValue187;
                                    continue looprecoveredValue8;
                                    }
                                 }
                              } else {
                                 int[] recoveredValue188 = com.spire.presentation.packages.sprfjba.spr_u2031_;
                                 int recoveredValue189 = ((com.spire.presentation.packages.spryhba)(arg1)).ordinal();
                                 int recoveredValue190 = recoveredValue188[recoveredValue189];
                                 switch ((int)(recoveredValue190)) {
                                    case 2: {
                                    java.lang.String recoveredValue191 = (java.lang.String)(arg0);
                                    looprecoveredValue192: while (true) {
                                       if (0 != 0) {
                                          java.lang.String recoveredValue193 = (java.lang.String)(recoveredValue191);
                                          recoveredValue191 = recoveredValue193;
                                          continue looprecoveredValue192;
                                       } else {
                                          java.lang.String recoveredValue194 = "v \u0000B\u00194\u001dY";
                                          java.lang.String recoveredValue195 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue194));
                                          boolean recoveredValue196 = ((java.lang.String)(recoveredValue191)).startsWith((java.lang.String)(recoveredValue195));
                                          joinrecoveredValue197: {
                                    if ((recoveredValue196 ? 1 : 0) != 0) {
                                             
                                             break joinrecoveredValue197;
                                          } else {
                                             java.lang.String recoveredValue199 = "za";
                                             java.lang.String recoveredValue200 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue199));
                                             java.lang.StringBuilder recoveredValue201 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue4), (java.lang.String)(recoveredValue200));
                                             java.lang.StringBuilder recoveredValue202 = com.spire.presentation.packages.sprghha.spr_u21C7__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue4), (char)((char)(72)), (char)((char)(104)));
                                             
                                             break joinrecoveredValue197;
                                          }
                                          }
                                          int recoveredValue204 = recoveredValue6 + (4);
                                          int recoveredValue205 = recoveredValue204 + (1);
                                          int recoveredValue206 = (int)(recoveredValue205);
                                          int recoveredValue207 = (int)(recoveredValue205);
                                          recoveredValue6 = recoveredValue206;
                                          recoveredValue7 = recoveredValue207;
                                          continue looprecoveredValue8;
                                       }
                                    }
                                    }
                                    default: {
                                    java.lang.String recoveredValue208 = "Yp";
                                    java.lang.String recoveredValue209 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue208));
                                    java.lang.StringBuilder recoveredValue210 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue4), (java.lang.String)(recoveredValue209));
                                    java.lang.StringBuilder recoveredValue211 = com.spire.presentation.packages.sprghha.spr_u21C7__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue4), (char)((char)(72)), (char)((char)(104)));
                                    int recoveredValue212 = recoveredValue6 + (4);
                                    int recoveredValue213 = recoveredValue212 + (1);
                                    int recoveredValue214 = (int)(recoveredValue213);
                                    int recoveredValue215 = (int)(recoveredValue213);
                                    recoveredValue6 = recoveredValue214;
                                    recoveredValue7 = recoveredValue215;
                                    continue looprecoveredValue8;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue216 = 1;
                  int recoveredValue217 = (recoveredValue6 + 1);
                  int recoveredValue218 = recoveredValue217;
                  int recoveredValue219 = (int)(recoveredValue216);
                  int recoveredValue220 = (int)(recoveredValue218);
                  int recoveredValue221 = (int)(recoveredValue217);
                  looprecoveredValue222: while (true) {
                     int recoveredValue223 = ((java.lang.String)(arg0)).length();
                     if (recoveredValue221 >= recoveredValue223) {
                        if (recoveredValue219 < 3) {
                           int recoveredValue224 = ((java.lang.String)(arg0)).length();
                           int recoveredValue225 = (recoveredValue6 + 4);
                           if (recoveredValue224 <= recoveredValue225) {
                              int[] recoveredValue226 = com.spire.presentation.packages.sprfjba.spr_u2031_;
                              int recoveredValue227 = ((com.spire.presentation.packages.spryhba)(arg1)).ordinal();
                              int recoveredValue228 = recoveredValue226[recoveredValue227];
                              switch ((int)(recoveredValue228)) {
                                 case 1: {
                                 java.lang.StringBuilder recoveredValue229 = (java.lang.StringBuilder)(recoveredValue4);
                                 looprecoveredValue230: while (true) {
                                    if (0 != 0) {
                                       java.lang.StringBuilder recoveredValue231 = (java.lang.StringBuilder)(recoveredValue229);
                                       recoveredValue229 = recoveredValue231;
                                       continue looprecoveredValue230;
                                    } else {
                                       java.lang.StringBuilder recoveredValue232 = ((java.lang.StringBuilder)(recoveredValue229)).append((char)((char)(121)));
                                       int recoveredValue233 = recoveredValue6 + (1);
                                       int recoveredValue234 = (int)(recoveredValue233);
                                       int recoveredValue235 = (int)(recoveredValue233);
                                       recoveredValue6 = recoveredValue234;
                                       recoveredValue7 = recoveredValue235;
                                       continue looprecoveredValue8;
                                    }
                                 }
                                 }
                                 default: {
                                 char recoveredValue236 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
                                 java.lang.StringBuilder recoveredValue237 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)(recoveredValue236));
                                 int recoveredValue238 = recoveredValue6 + (1);
                                 int recoveredValue239 = (int)(recoveredValue238);
                                 int recoveredValue240 = (int)(recoveredValue238);
                                 recoveredValue6 = recoveredValue239;
                                 recoveredValue7 = recoveredValue240;
                                 continue looprecoveredValue8;
                                 }
                              }
                           } else {
                              int recoveredValue241 = (recoveredValue6 + 1);
                              char recoveredValue242 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue241));
                              if (recoveredValue242 != 77) {
                                 int[] recoveredValue243 = com.spire.presentation.packages.sprfjba.spr_u2031_;
                                 int recoveredValue244 = ((com.spire.presentation.packages.spryhba)(arg1)).ordinal();
                                 int recoveredValue245 = recoveredValue243[recoveredValue244];
                                 switch ((int)(recoveredValue245)) {
                                    case 1: {
                                    java.lang.StringBuilder recoveredValue246 = (java.lang.StringBuilder)(recoveredValue4);
                                    looprecoveredValue247: while (true) {
                                       if (0 != 0) {
                                          java.lang.StringBuilder recoveredValue248 = (java.lang.StringBuilder)(recoveredValue246);
                                          recoveredValue246 = recoveredValue248;
                                          continue looprecoveredValue247;
                                       } else {
                                          java.lang.StringBuilder recoveredValue249 = ((java.lang.StringBuilder)(recoveredValue246)).append((char)((char)(121)));
                                          int recoveredValue250 = recoveredValue6 + (1);
                                          int recoveredValue251 = (int)(recoveredValue250);
                                          int recoveredValue252 = (int)(recoveredValue250);
                                          recoveredValue6 = recoveredValue251;
                                          recoveredValue7 = recoveredValue252;
                                          continue looprecoveredValue8;
                                       }
                                    }
                                    }
                                    default: {
                                    char recoveredValue253 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
                                    java.lang.StringBuilder recoveredValue254 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)(recoveredValue253));
                                    int recoveredValue255 = recoveredValue6 + (1);
                                    int recoveredValue256 = (int)(recoveredValue255);
                                    int recoveredValue257 = (int)(recoveredValue255);
                                    recoveredValue6 = recoveredValue256;
                                    recoveredValue7 = recoveredValue257;
                                    continue looprecoveredValue8;
                                    }
                                 }
                              } else {
                                 int recoveredValue258 = (recoveredValue6 + 2);
                                 char recoveredValue259 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue258));
                                 if (recoveredValue259 != 47) {
                                    int[] recoveredValue260 = com.spire.presentation.packages.sprfjba.spr_u2031_;
                                    int recoveredValue261 = ((com.spire.presentation.packages.spryhba)(arg1)).ordinal();
                                    int recoveredValue262 = recoveredValue260[recoveredValue261];
                                    switch ((int)(recoveredValue262)) {
                                       case 1: {
                                       java.lang.StringBuilder recoveredValue263 = (java.lang.StringBuilder)(recoveredValue4);
                                       looprecoveredValue264: while (true) {
                                          if (0 != 0) {
                                             java.lang.StringBuilder recoveredValue265 = (java.lang.StringBuilder)(recoveredValue263);
                                             recoveredValue263 = recoveredValue265;
                                             continue looprecoveredValue264;
                                          } else {
                                             java.lang.StringBuilder recoveredValue266 = ((java.lang.StringBuilder)(recoveredValue263)).append((char)((char)(121)));
                                             int recoveredValue267 = recoveredValue6 + (1);
                                             int recoveredValue268 = (int)(recoveredValue267);
                                             int recoveredValue269 = (int)(recoveredValue267);
                                             recoveredValue6 = recoveredValue268;
                                             recoveredValue7 = recoveredValue269;
                                             continue looprecoveredValue8;
                                          }
                                       }
                                       }
                                       default: {
                                       char recoveredValue270 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
                                       java.lang.StringBuilder recoveredValue271 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)(recoveredValue270));
                                       int recoveredValue272 = recoveredValue6 + (1);
                                       int recoveredValue273 = (int)(recoveredValue272);
                                       int recoveredValue274 = (int)(recoveredValue272);
                                       recoveredValue6 = recoveredValue273;
                                       recoveredValue7 = recoveredValue274;
                                       continue looprecoveredValue8;
                                       }
                                    }
                                 } else {
                                    int recoveredValue275 = (recoveredValue6 + 3);
                                    char recoveredValue276 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue275));
                                    if (recoveredValue276 != 80) {
                                       int[] recoveredValue277 = com.spire.presentation.packages.sprfjba.spr_u2031_;
                                       int recoveredValue278 = ((com.spire.presentation.packages.spryhba)(arg1)).ordinal();
                                       int recoveredValue279 = recoveredValue277[recoveredValue278];
                                       switch ((int)(recoveredValue279)) {
                                          case 1: {
                                          java.lang.StringBuilder recoveredValue280 = (java.lang.StringBuilder)(recoveredValue4);
                                          looprecoveredValue281: while (true) {
                                             if (0 != 0) {
                                                java.lang.StringBuilder recoveredValue282 = (java.lang.StringBuilder)(recoveredValue280);
                                                recoveredValue280 = recoveredValue282;
                                                continue looprecoveredValue281;
                                             } else {
                                                java.lang.StringBuilder recoveredValue283 = ((java.lang.StringBuilder)(recoveredValue280)).append((char)((char)(121)));
                                                int recoveredValue284 = recoveredValue6 + (1);
                                                int recoveredValue285 = (int)(recoveredValue284);
                                                int recoveredValue286 = (int)(recoveredValue284);
                                                recoveredValue6 = recoveredValue285;
                                                recoveredValue7 = recoveredValue286;
                                                continue looprecoveredValue8;
                                             }
                                          }
                                          }
                                          default: {
                                          char recoveredValue287 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
                                          java.lang.StringBuilder recoveredValue288 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)(recoveredValue287));
                                          int recoveredValue289 = recoveredValue6 + (1);
                                          int recoveredValue290 = (int)(recoveredValue289);
                                          int recoveredValue291 = (int)(recoveredValue289);
                                          recoveredValue6 = recoveredValue290;
                                          recoveredValue7 = recoveredValue291;
                                          continue looprecoveredValue8;
                                          }
                                       }
                                    } else {
                                       int recoveredValue292 = (recoveredValue6 + 4);
                                       char recoveredValue293 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue292));
                                       if (recoveredValue293 != 77) {
                                          int[] recoveredValue294 = com.spire.presentation.packages.sprfjba.spr_u2031_;
                                          int recoveredValue295 = ((com.spire.presentation.packages.spryhba)(arg1)).ordinal();
                                          int recoveredValue296 = recoveredValue294[recoveredValue295];
                                          switch ((int)(recoveredValue296)) {
                                             case 1: {
                                             java.lang.StringBuilder recoveredValue297 = (java.lang.StringBuilder)(recoveredValue4);
                                             looprecoveredValue298: while (true) {
                                                if (0 != 0) {
                                                   java.lang.StringBuilder recoveredValue299 = (java.lang.StringBuilder)(recoveredValue297);
                                                   recoveredValue297 = recoveredValue299;
                                                   continue looprecoveredValue298;
                                                } else {
                                                   java.lang.StringBuilder recoveredValue300 = ((java.lang.StringBuilder)(recoveredValue297)).append((char)((char)(121)));
                                                   int recoveredValue301 = recoveredValue6 + (1);
                                                   int recoveredValue302 = (int)(recoveredValue301);
                                                   int recoveredValue303 = (int)(recoveredValue301);
                                                   recoveredValue6 = recoveredValue302;
                                                   recoveredValue7 = recoveredValue303;
                                                   continue looprecoveredValue8;
                                                }
                                             }
                                             }
                                             default: {
                                             char recoveredValue304 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
                                             java.lang.StringBuilder recoveredValue305 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)(recoveredValue304));
                                             int recoveredValue306 = recoveredValue6 + (1);
                                             int recoveredValue307 = (int)(recoveredValue306);
                                             int recoveredValue308 = (int)(recoveredValue306);
                                             recoveredValue6 = recoveredValue307;
                                             recoveredValue7 = recoveredValue308;
                                             continue looprecoveredValue8;
                                             }
                                          }
                                       } else {
                                          int[] recoveredValue309 = com.spire.presentation.packages.sprfjba.spr_u2031_;
                                          int recoveredValue310 = ((com.spire.presentation.packages.spryhba)(arg1)).ordinal();
                                          int recoveredValue311 = recoveredValue309[recoveredValue310];
                                          switch ((int)(recoveredValue311)) {
                                             case 2: {
                                             java.lang.String recoveredValue312 = (java.lang.String)(arg0);
                                             looprecoveredValue313: while (true) {
                                                if (0 != 0) {
                                                   java.lang.String recoveredValue314 = (java.lang.String)(recoveredValue312);
                                                   recoveredValue312 = recoveredValue314;
                                                   continue looprecoveredValue313;
                                                } else {
                                                   java.lang.String recoveredValue315 = "v \u0000B\u00194\u001dY";
                                                   java.lang.String recoveredValue316 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue315));
                                                   boolean recoveredValue317 = ((java.lang.String)(recoveredValue312)).startsWith((java.lang.String)(recoveredValue316));
                                                   joinrecoveredValue318: {
                                             if ((recoveredValue317 ? 1 : 0) != 0) {
                                                      
                                                      break joinrecoveredValue318;
                                                   } else {
                                                      java.lang.String recoveredValue320 = "za";
                                                      java.lang.String recoveredValue321 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue320));
                                                      java.lang.StringBuilder recoveredValue322 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue4), (java.lang.String)(recoveredValue321));
                                                      java.lang.StringBuilder recoveredValue323 = com.spire.presentation.packages.sprghha.spr_u21C7__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue4), (char)((char)(72)), (char)((char)(104)));
                                                      
                                                      break joinrecoveredValue318;
                                                   }
                                                   }
                                                   int recoveredValue325 = recoveredValue6 + (4);
                                                   int recoveredValue326 = recoveredValue325 + (1);
                                                   int recoveredValue327 = (int)(recoveredValue326);
                                                   int recoveredValue328 = (int)(recoveredValue326);
                                                   recoveredValue6 = recoveredValue327;
                                                   recoveredValue7 = recoveredValue328;
                                                   continue looprecoveredValue8;
                                                }
                                             }
                                             }
                                             default: {
                                             java.lang.String recoveredValue329 = "Yp";
                                             java.lang.String recoveredValue330 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue329));
                                             java.lang.StringBuilder recoveredValue331 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue4), (java.lang.String)(recoveredValue330));
                                             java.lang.StringBuilder recoveredValue332 = com.spire.presentation.packages.sprghha.spr_u21C7__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue4), (char)((char)(72)), (char)((char)(104)));
                                             int recoveredValue333 = recoveredValue6 + (4);
                                             int recoveredValue334 = recoveredValue333 + (1);
                                             int recoveredValue335 = (int)(recoveredValue334);
                                             int recoveredValue336 = (int)(recoveredValue334);
                                             recoveredValue6 = recoveredValue335;
                                             recoveredValue7 = recoveredValue336;
                                             continue looprecoveredValue8;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           joinrecoveredValue337: {
                     if (recoveredValue219 != 3) {
                              java.lang.String recoveredValue338 = "jqjq";
                              java.lang.String recoveredValue339 = com.spire.presentation.packages.sprqvn.spr_u2156__u201C_((java.lang.String)(recoveredValue338));
                              java.lang.StringBuilder recoveredValue340 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue4), (java.lang.String)(recoveredValue339));
                              
                              break joinrecoveredValue337;
                           } else {
                              java.lang.String recoveredValue342 = "`I`";
                              java.lang.String recoveredValue343 = com.spire.presentation.packages.sprzbp.spr_u2156__u201C_((java.lang.String)(recoveredValue342));
                              java.lang.StringBuilder recoveredValue344 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue4), (java.lang.String)(recoveredValue343));
                              
                              break joinrecoveredValue337;
                           }
                           }
                           int recoveredValue346 = (recoveredValue219 - 1);
                           int recoveredValue347 = (recoveredValue6 + recoveredValue346);
                           int recoveredValue348 = recoveredValue347;
                           int recoveredValue349 = recoveredValue348 + (1);
                           int recoveredValue350 = (int)(recoveredValue349);
                           int recoveredValue351 = (int)(recoveredValue349);
                           recoveredValue6 = recoveredValue350;
                           recoveredValue7 = recoveredValue351;
                           continue looprecoveredValue8;
                        }
                     } else {
                        char recoveredValue352 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue220));
                        int recoveredValue357;
                        joinrecoveredValue353: {
                  if (recoveredValue352 != 97) {
                           recoveredValue357 = (int)(recoveredValue219);
                           break joinrecoveredValue353;
                        } else {
                           int recoveredValue355 = recoveredValue219 + (1);
                           recoveredValue357 = (int)(recoveredValue355);
                           break joinrecoveredValue353;
                        }
                        }
                        int recoveredValue358 = recoveredValue220 + (1);
                        int recoveredValue359 = (int)(recoveredValue357);
                        int recoveredValue360 = (int)(recoveredValue358);
                        int recoveredValue361 = (int)(recoveredValue358);
                        recoveredValue219 = recoveredValue359;
                        recoveredValue220 = recoveredValue360;
                        recoveredValue221 = recoveredValue361;
                        continue looprecoveredValue222;
                     }
                  }
               }
               }
               case 68: case 100: {
               java.lang.StringBuilder recoveredValue362 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)((char)(100)));
               int recoveredValue363 = recoveredValue6 + (1);
               int recoveredValue364 = (int)(recoveredValue363);
               int recoveredValue365 = (int)(recoveredValue363);
               recoveredValue6 = recoveredValue364;
               recoveredValue7 = recoveredValue365;
               continue looprecoveredValue8;
               }
               case 71: case 103: {
               int[] recoveredValue366 = com.spire.presentation.packages.sprfjba.spr_u2031_;
               int recoveredValue367 = ((com.spire.presentation.packages.spryhba)(arg1)).ordinal();
               int recoveredValue368 = recoveredValue366[recoveredValue367];
               switch ((int)(recoveredValue368)) {
                  case 1: {
                  java.lang.StringBuilder recoveredValue369 = (java.lang.StringBuilder)(recoveredValue4);
                  looprecoveredValue370: while (true) {
                     if (0 != 0) {
                        java.lang.StringBuilder recoveredValue371 = (java.lang.StringBuilder)(recoveredValue369);
                        recoveredValue369 = recoveredValue371;
                        continue looprecoveredValue370;
                     } else {
                        java.lang.StringBuilder recoveredValue372 = ((java.lang.StringBuilder)(recoveredValue369)).append((char)((char)(100)));
                        int recoveredValue373 = recoveredValue6 + (1);
                        int recoveredValue374 = (int)(recoveredValue373);
                        int recoveredValue375 = (int)(recoveredValue373);
                        recoveredValue6 = recoveredValue374;
                        recoveredValue7 = recoveredValue375;
                        continue looprecoveredValue8;
                     }
                  }
                  }
                  default: {
                  char recoveredValue376 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
                  java.lang.StringBuilder recoveredValue377 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)(recoveredValue376));
                  int recoveredValue378 = recoveredValue6 + (1);
                  int recoveredValue379 = (int)(recoveredValue378);
                  int recoveredValue380 = (int)(recoveredValue378);
                  recoveredValue6 = recoveredValue379;
                  recoveredValue7 = recoveredValue380;
                  continue looprecoveredValue8;
                  }
               }
               }
               case 72: case 104: {
               joinrecoveredValue381: {
         if (recoveredValue6 == 0) {
                  java.lang.StringBuilder recoveredValue382 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)((char)(72)));
                  
                  break joinrecoveredValue381;
               } else {
                  int recoveredValue384 = (recoveredValue6 - 1);
                  char recoveredValue385 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue384));
                  if (recoveredValue385 != 104) {
                     java.lang.StringBuilder recoveredValue386 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)((char)(72)));
                     
                     break joinrecoveredValue381;
                  } else {
                     int recoveredValue388 = ((java.lang.String)(arg0)).length();
                     int recoveredValue389 = (recoveredValue388 - 1);
                     if (recoveredValue6 >= recoveredValue389) {
                        
                        break joinrecoveredValue381;
                     } else {
                        int recoveredValue391 = (recoveredValue6 + 1);
                        char recoveredValue392 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue391));
                        if (recoveredValue392 != 58) {
                           
                           break joinrecoveredValue381;
                        } else {
                           java.lang.StringBuilder recoveredValue394 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)((char)(72)));
                           
                           break joinrecoveredValue381;
                        }
                     }
                  }
               }
               }
               int recoveredValue396 = recoveredValue6 + (1);
               int recoveredValue397 = (int)(recoveredValue396);
               int recoveredValue398 = (int)(recoveredValue396);
               recoveredValue6 = recoveredValue397;
               recoveredValue7 = recoveredValue398;
               continue looprecoveredValue8;
               }
               case 74: {
               com.spire.presentation.packages.spryhba recoveredValue399 = com.spire.presentation.packages.spryhba.spr_u00B6_;
               joinrecoveredValue400: {
         if (((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue399))) {
                  java.lang.StringBuilder recoveredValue401 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)((char)(74)));
                  
                  break joinrecoveredValue400;
               } else {
                  java.lang.StringBuilder recoveredValue403 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)((char)(121)));
                  
                  break joinrecoveredValue400;
               }
               }
               int recoveredValue405 = recoveredValue6 + (1);
               int recoveredValue406 = (int)(recoveredValue405);
               int recoveredValue407 = (int)(recoveredValue405);
               recoveredValue6 = recoveredValue406;
               recoveredValue7 = recoveredValue407;
               continue looprecoveredValue8;
               }
               case 77: case 109: {
               int recoveredValue408 = (recoveredValue6 + 1);
               int recoveredValue409 = recoveredValue408;
               int recoveredValue410 = (int)(recoveredValue409);
               int recoveredValue411 = (int)(recoveredValue408);
               looprecoveredValue412: while (true) {
                  if (recoveredValue411 >= recoveredValue1) {
                     int recoveredValue428;
                     joinrecoveredValue413: {
               if (recoveredValue6 <= 0) {
                        if (recoveredValue410 >= recoveredValue1) {
                           recoveredValue428 = (int)(77);
                           break joinrecoveredValue413;
                        } else {
                           char recoveredValue415 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue410));
                           boolean recoveredValue416 = com.spire.presentation.packages.sprrbba.spr_u257A__u322F__u20E0_((char)(recoveredValue415));
                           if ((recoveredValue416 ? 1 : 0) == 0) {
                              recoveredValue428 = (int)(77);
                              break joinrecoveredValue413;
                           } else {
                              recoveredValue428 = (int)(109);
                              break joinrecoveredValue413;
                           }
                        }
                     } else {
                        int recoveredValue419 = (recoveredValue6 - 1);
                        char recoveredValue420 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue419));
                        boolean recoveredValue421 = com.spire.presentation.packages.sprrbba.spr_u257A__u322F__u20E0_((char)(recoveredValue420));
                        if ((recoveredValue421 ? 1 : 0) != 0) {
                           recoveredValue428 = (int)(109);
                           break joinrecoveredValue413;
                        } else {
                           if (recoveredValue410 >= recoveredValue1) {
                              recoveredValue428 = (int)(77);
                              break joinrecoveredValue413;
                           } else {
                              char recoveredValue424 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue410));
                              boolean recoveredValue425 = com.spire.presentation.packages.sprrbba.spr_u257A__u322F__u20E0_((char)(recoveredValue424));
                              if ((recoveredValue425 ? 1 : 0) == 0) {
                                 recoveredValue428 = (int)(77);
                                 break joinrecoveredValue413;
                              } else {
                                 recoveredValue428 = (int)(109);
                                 break joinrecoveredValue413;
                              }
                           }
                        }
                     }
                     }
                     int recoveredValue429 = recoveredValue428;
                     int recoveredValue430 = (recoveredValue410 - recoveredValue6);
                     java.lang.StringBuilder recoveredValue431 = com.spire.presentation.packages.sprghha.spr_u203B__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue4), (char)((char)(recoveredValue429)), (int)(recoveredValue430));
                     int recoveredValue432 = recoveredValue410;
                     int recoveredValue433 = (int)(recoveredValue432);
                     int recoveredValue434 = (int)(recoveredValue432);
                     recoveredValue6 = recoveredValue433;
                     recoveredValue7 = recoveredValue434;
                     continue looprecoveredValue8;
                  } else {
                     char recoveredValue435 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue410));
                     if (recoveredValue435 != 109) {
                        int recoveredValue451;
                        joinrecoveredValue436: {
                  if (recoveredValue6 <= 0) {
                           if (recoveredValue410 >= recoveredValue1) {
                              recoveredValue451 = (int)(77);
                              break joinrecoveredValue436;
                           } else {
                              char recoveredValue438 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue410));
                              boolean recoveredValue439 = com.spire.presentation.packages.sprrbba.spr_u257A__u322F__u20E0_((char)(recoveredValue438));
                              if ((recoveredValue439 ? 1 : 0) == 0) {
                                 recoveredValue451 = (int)(77);
                                 break joinrecoveredValue436;
                              } else {
                                 recoveredValue451 = (int)(109);
                                 break joinrecoveredValue436;
                              }
                           }
                        } else {
                           int recoveredValue442 = (recoveredValue6 - 1);
                           char recoveredValue443 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue442));
                           boolean recoveredValue444 = com.spire.presentation.packages.sprrbba.spr_u257A__u322F__u20E0_((char)(recoveredValue443));
                           if ((recoveredValue444 ? 1 : 0) != 0) {
                              recoveredValue451 = (int)(109);
                              break joinrecoveredValue436;
                           } else {
                              if (recoveredValue410 >= recoveredValue1) {
                                 recoveredValue451 = (int)(77);
                                 break joinrecoveredValue436;
                              } else {
                                 char recoveredValue447 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue410));
                                 boolean recoveredValue448 = com.spire.presentation.packages.sprrbba.spr_u257A__u322F__u20E0_((char)(recoveredValue447));
                                 if ((recoveredValue448 ? 1 : 0) == 0) {
                                    recoveredValue451 = (int)(77);
                                    break joinrecoveredValue436;
                                 } else {
                                    recoveredValue451 = (int)(109);
                                    break joinrecoveredValue436;
                                 }
                              }
                           }
                        }
                        }
                        int recoveredValue452 = recoveredValue451;
                        int recoveredValue453 = (recoveredValue410 - recoveredValue6);
                        java.lang.StringBuilder recoveredValue454 = com.spire.presentation.packages.sprghha.spr_u203B__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue4), (char)((char)(recoveredValue452)), (int)(recoveredValue453));
                        int recoveredValue455 = recoveredValue410;
                        int recoveredValue456 = (int)(recoveredValue455);
                        int recoveredValue457 = (int)(recoveredValue455);
                        recoveredValue6 = recoveredValue456;
                        recoveredValue7 = recoveredValue457;
                        continue looprecoveredValue8;
                     } else {
                        int recoveredValue458 = recoveredValue410 + (1);
                        int recoveredValue459 = (int)(recoveredValue458);
                        int recoveredValue460 = (int)(recoveredValue458);
                        recoveredValue410 = recoveredValue459;
                        recoveredValue411 = recoveredValue460;
                        continue looprecoveredValue412;
                     }
                  }
               }
               }
               case 84: {
               com.spire.presentation.packages.spryhba recoveredValue461 = com.spire.presentation.packages.spryhba.spr_u00B6_;
               joinrecoveredValue462: {
         if (((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue461))) {
                  java.lang.StringBuilder recoveredValue463 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)((char)(84)));
                  
                  break joinrecoveredValue462;
               } else {
                  java.lang.StringBuilder recoveredValue465 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)((char)(100)));
                  
                  break joinrecoveredValue462;
               }
               }
               int recoveredValue467 = recoveredValue6 + (1);
               int recoveredValue468 = (int)(recoveredValue467);
               int recoveredValue469 = (int)(recoveredValue467);
               recoveredValue6 = recoveredValue468;
               recoveredValue7 = recoveredValue469;
               continue looprecoveredValue8;
               }
               case 89: case 121: {
               java.lang.StringBuilder recoveredValue470 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)((char)(121)));
               int recoveredValue471 = recoveredValue6 + (1);
               int recoveredValue472 = (int)(recoveredValue471);
               int recoveredValue473 = (int)(recoveredValue471);
               recoveredValue6 = recoveredValue472;
               recoveredValue7 = recoveredValue473;
               continue looprecoveredValue8;
               }
               case 92: {
               int recoveredValue474 = (recoveredValue6 + 1);
               joinrecoveredValue475: {
         if (recoveredValue474 >= recoveredValue1) {
                  
                  break joinrecoveredValue475;
               } else {
                  int recoveredValue477 = (recoveredValue6 + 1);
                  char recoveredValue478 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue477));
                  switch ((int)(recoveredValue478)) {
                     case 32: case 39: case 45: case 47: {
                     
                     break joinrecoveredValue475;
                     }
                     default: {
                     char recoveredValue480 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
                     java.lang.StringBuilder recoveredValue481 = ((java.lang.StringBuilder)(recoveredValue4)).append((char)(recoveredValue480));
                     
                     break joinrecoveredValue475;
                     }
                  }
               }
               }
               int recoveredValue483 = recoveredValue6 + (1);
               int recoveredValue484 = (int)(recoveredValue483);
               int recoveredValue485 = (int)(recoveredValue483);
               recoveredValue6 = recoveredValue484;
               recoveredValue7 = recoveredValue485;
               continue looprecoveredValue8;
               }
               case 95: {
               int recoveredValue486 = (recoveredValue1 - 1);
               int recoveredValue491;
               joinrecoveredValue487: {
         if (recoveredValue6 == recoveredValue486) {
                  recoveredValue491 = (int)(recoveredValue6);
                  break joinrecoveredValue487;
               } else {
                  int recoveredValue489 = recoveredValue6 + (1);
                  recoveredValue491 = (int)(recoveredValue489);
                  break joinrecoveredValue487;
               }
               }
               int recoveredValue492 = recoveredValue491 + (1);
               int recoveredValue493 = (int)(recoveredValue492);
               int recoveredValue494 = (int)(recoveredValue492);
               recoveredValue6 = recoveredValue493;
               recoveredValue7 = recoveredValue494;
               continue looprecoveredValue8;
               }
            }
         }
      }
   }

   private static int spr_u2539__u322B__u20E1_(java.lang.String arg0, char arg1) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 1;
      int recoveredValue3 = (recoveredValue1 - 1);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (int)(recoveredValue2);
      int recoveredValue6 = (int)(recoveredValue4);
      int recoveredValue7 = (int)(recoveredValue3);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 < 0) {
            return (int)(recoveredValue5);
         } else {
            char recoveredValue9 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue6));
            char recoveredValue10 = recoveredValue9;
            switch ((int)(recoveredValue9)) {
               case 34: {
               int recoveredValue11 = recoveredValue6 + (-1);
               looprecoveredValue12: while (true) {
                  if (0 != 0) {
                     continue looprecoveredValue12;
                  } else {
                     int recoveredValue13 = (int)(recoveredValue11);
                     int recoveredValue14 = (int)(recoveredValue11);
                     looprecoveredValue15: while (true) {
                        if (recoveredValue14 < 0) {
                           int recoveredValue16 = recoveredValue13 + (-1);
                           int recoveredValue17 = (int)(recoveredValue5);
                           int recoveredValue18 = (int)(recoveredValue16);
                           int recoveredValue19 = (int)(recoveredValue16);
                           recoveredValue5 = recoveredValue17;
                           recoveredValue6 = recoveredValue18;
                           recoveredValue7 = recoveredValue19;
                           continue looprecoveredValue8;
                        } else {
                           char recoveredValue20 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue13));
                           if (recoveredValue20 != 34) {
                              int recoveredValue21 = recoveredValue13 + (-1);
                              int recoveredValue22 = (int)(recoveredValue21);
                              int recoveredValue23 = (int)(recoveredValue21);
                              recoveredValue13 = recoveredValue22;
                              recoveredValue14 = recoveredValue23;
                              continue looprecoveredValue15;
                           } else {
                              int recoveredValue24 = recoveredValue13 + (-1);
                              int recoveredValue25 = (int)(recoveredValue5);
                              int recoveredValue26 = (int)(recoveredValue24);
                              int recoveredValue27 = (int)(recoveredValue24);
                              recoveredValue5 = recoveredValue25;
                              recoveredValue6 = recoveredValue26;
                              recoveredValue7 = recoveredValue27;
                              continue looprecoveredValue8;
                           }
                        }
                     }
                  }
               }
               }
               case 35: case 48: {
               return (int)(1);
               }
               default: {
               if (recoveredValue10 != arg1) {
                  int recoveredValue28 = recoveredValue6 + (-1);
                  int recoveredValue29 = (int)(recoveredValue5);
                  int recoveredValue30 = (int)(recoveredValue28);
                  int recoveredValue31 = (int)(recoveredValue28);
                  recoveredValue5 = recoveredValue29;
                  recoveredValue6 = recoveredValue30;
                  recoveredValue7 = recoveredValue31;
                  continue looprecoveredValue8;
               } else {
                  int recoveredValue32 = recoveredValue6 + (-1);
                  int recoveredValue33 = 0;
                  int recoveredValue34 = 1000;
                  int recoveredValue35 = (int)(recoveredValue34);
                  int recoveredValue36 = (int)(recoveredValue32);
                  int recoveredValue37 = (int)(recoveredValue10);
                  int recoveredValue38 = (int)(recoveredValue33);
                  int recoveredValue39 = (int)(recoveredValue32);
                  looprecoveredValue40: while (true) {
                     if (recoveredValue39 < 0) {
                        int recoveredValue41 = recoveredValue36 + (-1);
                        int recoveredValue42 = (int)(recoveredValue35);
                        int recoveredValue43 = (int)(recoveredValue41);
                        int recoveredValue44 = (int)(recoveredValue41);
                        recoveredValue5 = recoveredValue42;
                        recoveredValue6 = recoveredValue43;
                        recoveredValue7 = recoveredValue44;
                        continue looprecoveredValue8;
                     } else {
                        char recoveredValue45 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue36));
                        char recoveredValue46 = recoveredValue45;
                        switch ((int)(recoveredValue45)) {
                           case 35: case 48: {
                           int recoveredValue47 = (int)(recoveredValue35);
                           looprecoveredValue48: while (true) {
                              if (0 != 0) {
                                 int recoveredValue49 = (int)(recoveredValue47);
                                 recoveredValue47 = recoveredValue49;
                                 continue looprecoveredValue48;
                              } else {
                                 return (int)(recoveredValue47);
                              }
                           }
                           }
                           default: {
                           int recoveredValue57;
                           int recoveredValue58;
                           int recoveredValue59;
                           joinrecoveredValue50: {
                     if (recoveredValue46 != arg1) {
                              int recoveredValue51 = 0;
                              recoveredValue57 = (int)(recoveredValue35);
                     recoveredValue58 = (int)(recoveredValue51);
                     recoveredValue59 = (int)(0);
                              break joinrecoveredValue50;
                           } else {
                              int recoveredValue53 = (recoveredValue35 * 1000);
                              int recoveredValue54 = recoveredValue53;
                              int recoveredValue55 = 1;
                              recoveredValue57 = (int)(recoveredValue54);
                     recoveredValue58 = (int)(recoveredValue55);
                     recoveredValue59 = (int)(1);
                              break joinrecoveredValue50;
                           }
                           }
                           if (recoveredValue59 != 0) {
                              int recoveredValue60 = recoveredValue36 + (-1);
                              int recoveredValue61 = (int)(recoveredValue57);
                              int recoveredValue62 = (int)(recoveredValue60);
                              int recoveredValue63 = (int)(recoveredValue46);
                              int recoveredValue64 = (int)(recoveredValue58);
                              int recoveredValue65 = (int)(recoveredValue60);
                              recoveredValue35 = recoveredValue61;
                              recoveredValue36 = recoveredValue62;
                              recoveredValue37 = recoveredValue63;
                              recoveredValue38 = recoveredValue64;
                              recoveredValue39 = recoveredValue65;
                              continue looprecoveredValue40;
                           } else {
                              int recoveredValue66 = 1;
                              int recoveredValue67 = recoveredValue36 + (1);
                              int recoveredValue68 = recoveredValue67 + (-1);
                              int recoveredValue69 = (int)(recoveredValue66);
                              int recoveredValue70 = (int)(recoveredValue68);
                              int recoveredValue71 = (int)(recoveredValue68);
                              recoveredValue5 = recoveredValue69;
                              recoveredValue6 = recoveredValue70;
                              recoveredValue7 = recoveredValue71;
                              continue looprecoveredValue8;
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

   private static java.lang.String spr_u2505__u322B__u20E1_(java.lang.String arg0, double arg1) {
      int recoveredValue0 = ((java.lang.String)(arg0)).indexOf((int)(32));
      int recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = null;
      double recoveredValue3 = java.lang.Math.floor((double)(arg1));
      double recoveredValue4 = recoveredValue3;
      double recoveredValue5 = (arg1 - recoveredValue4);
      double recoveredValue6 = recoveredValue5;
      java.lang.String recoveredValue16;
      java.lang.String recoveredValue17;
      joinrecoveredValue7: {
if (recoveredValue1 == -1) {
         recoveredValue16 = (java.lang.String)(arg0);
recoveredValue17 = (java.lang.String)((java.lang.String)(recoveredValue2));
         break joinrecoveredValue7;
      } else {
         int recoveredValue9 = (0 + recoveredValue1);
         java.lang.String recoveredValue10 = ((java.lang.String)(arg0)).substring((int)(0), (int)(recoveredValue9));
         java.lang.String recoveredValue11 = recoveredValue10;
         int recoveredValue12 = (recoveredValue1 + 1);
         java.lang.String recoveredValue13 = ((java.lang.String)(arg0)).substring((int)(recoveredValue12));
         java.lang.String recoveredValue14 = recoveredValue13;
         recoveredValue16 = (java.lang.String)(recoveredValue14);
recoveredValue17 = (java.lang.String)(recoveredValue11);
         break joinrecoveredValue7;
      }
      }
      java.lang.StringBuilder recoveredValue19 = new java.lang.StringBuilder();
      java.lang.StringBuilder recoveredValue20 = recoveredValue19;
      int recoveredValue21 = (recoveredValue4 > arg1 ? 1 : recoveredValue4 == arg1 ? 0 : -1);
      if (!(recoveredValue21 != 0)) {
         if (!(recoveredValue17 == null)) {
            java.lang.String recoveredValue22 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(arg1), (java.lang.String)(recoveredValue17));
            return (java.lang.String)(recoveredValue22);
         }
         java.lang.String recoveredValue23 = "0";
         java.lang.String recoveredValue24 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(arg1), (java.lang.String)(recoveredValue23));
         return (java.lang.String)(recoveredValue24);
      }
      double recoveredValue33;
      joinrecoveredValue25: {
if (recoveredValue17 == null) {
         recoveredValue33 = (double)(arg1);
         break joinrecoveredValue25;
      } else {
         java.lang.String recoveredValue27 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue4), (java.lang.String)(recoveredValue17));
         java.lang.StringBuilder recoveredValue28 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue20), (java.lang.String)(recoveredValue27));
         java.lang.StringBuilder recoveredValue29 = ((java.lang.StringBuilder)(recoveredValue20)).append((char)((char)(32)));
         double recoveredValue30 = (arg1 - recoveredValue4);
         double recoveredValue31 = recoveredValue30;
         recoveredValue33 = (double)(recoveredValue31);
         break joinrecoveredValue25;
      }
      }
      java.lang.String[] recoveredValue34 = com.spire.presentation.packages.sprraia.spr_u224C__u201D_((java.lang.String)(recoveredValue16), (char)((char)(47)));
      java.lang.String[] recoveredValue35 = recoveredValue34;
      int recoveredValue36 = recoveredValue34.length;
      if (!(recoveredValue36 != 1)) {
         java.lang.String recoveredValue37 = ((java.lang.StringBuilder)(recoveredValue20)).toString();
         return (java.lang.String)(recoveredValue37);
      }
      int recoveredValue38 = 0;
      int recoveredValue39 = 2;
      java.lang.String recoveredValue40 = recoveredValue35[1];
      int recoveredValue41 = ((java.lang.String)(recoveredValue40)).indexOf((int)(63));
      if (!(recoveredValue41 != -1)) {
         java.lang.String recoveredValue42 = recoveredValue35[1];
         int recoveredValue43 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue42));
         int recoveredValue44 = recoveredValue43;
         double recoveredValue45 = (double)(recoveredValue44);
         double recoveredValue46 = (recoveredValue33 * recoveredValue45);
         double recoveredValue47 = (recoveredValue46 + 0.5D);
         int recoveredValue48 = (int)(recoveredValue47);
         int recoveredValue49 = recoveredValue48;
         if (!(recoveredValue48 != recoveredValue44)) {
            double recoveredValue50 = (recoveredValue4 + 1.0D);
            java.lang.String recoveredValue51 = com.spire.presentation.packages.sprssja.spr_u2517__u233C__uFEFF__u2014_((double)(recoveredValue50), (java.lang.String)(recoveredValue17));
            return (java.lang.String)(recoveredValue51);
         }
         if (!(recoveredValue49 != 0)) {
            java.lang.String recoveredValue52 = ((java.lang.StringBuilder)(recoveredValue20)).toString();
            return (java.lang.String)(recoveredValue52);
         }
         java.lang.StringBuilder recoveredValue53 = ((java.lang.StringBuilder)(recoveredValue20)).append((int)(recoveredValue49));
         java.lang.String recoveredValue54 = "/";
         java.lang.StringBuilder recoveredValue55 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue20), (java.lang.String)(recoveredValue54));
         java.lang.String recoveredValue56 = recoveredValue35[1];
         java.lang.StringBuilder recoveredValue57 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue20), (java.lang.String)(recoveredValue56));
         java.lang.String recoveredValue58 = ((java.lang.StringBuilder)(recoveredValue20)).toString();
         return (java.lang.String)(recoveredValue58);
      }
      java.lang.String recoveredValue59 = recoveredValue35[1];
      int recoveredValue60 = ((java.lang.String)(recoveredValue59)).length();
      double recoveredValue61 = (double)(recoveredValue60);
      double recoveredValue62 = java.lang.Math.pow((double)(10.0D), (double)(recoveredValue61));
      int recoveredValue63 = (int)(recoveredValue62);
      int recoveredValue64 = recoveredValue63;
      double recoveredValue65 = 1.0D;
      double recoveredValue66 = 1.0D;
      int recoveredValue67 = 2;
      int recoveredValue68 = (int)(recoveredValue39);
      double recoveredValue69 = (double)(recoveredValue65);
      double recoveredValue70 = (double)(recoveredValue66);
      int recoveredValue71 = (int)(recoveredValue67);
      int recoveredValue72 = (int)(2);
      looprecoveredValue73: while (true) {
         if (recoveredValue72 >= recoveredValue64) {
            double recoveredValue74 = (double)(recoveredValue68);
            double recoveredValue75 = (recoveredValue33 * recoveredValue74);
            double recoveredValue76 = (recoveredValue75 + 0.5D);
            int recoveredValue77 = (int)(recoveredValue76);
            int recoveredValue78 = recoveredValue77;
            if (!(recoveredValue77 != 0)) {
               java.lang.String recoveredValue79 = "0";
               return (java.lang.String)(recoveredValue79);
            }
            java.lang.StringBuilder recoveredValue80 = ((java.lang.StringBuilder)(recoveredValue20)).append((int)(recoveredValue78));
            java.lang.String recoveredValue81 = "/";
            java.lang.StringBuilder recoveredValue82 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue20), (java.lang.String)(recoveredValue81));
            java.lang.StringBuilder recoveredValue83 = ((java.lang.StringBuilder)(recoveredValue20)).append((int)(recoveredValue68));
            java.lang.String recoveredValue84 = ((java.lang.StringBuilder)(recoveredValue20)).toString();
            return (java.lang.String)(recoveredValue84);
         } else {
            double recoveredValue85 = (double)(recoveredValue71);
            double recoveredValue86 = (recoveredValue6 * recoveredValue85);
            double recoveredValue87 = recoveredValue86;
            int recoveredValue88 = (int)(recoveredValue86);
            double recoveredValue89 = (double)(recoveredValue88);
            double recoveredValue90 = (recoveredValue86 - recoveredValue89);
            double recoveredValue91 = recoveredValue90;
            int recoveredValue92 = (recoveredValue90 < 0.5D ? -1 : recoveredValue90 == 0.5D ? 0 : 1);
            int recoveredValue106;
            double recoveredValue107;
            double recoveredValue108;
            joinrecoveredValue93: {
      if (recoveredValue92 >= 0) {
               double recoveredValue94 = (1.0D - recoveredValue91);
               double recoveredValue95 = recoveredValue94;
               int recoveredValue96 = (recoveredValue94 < recoveredValue69 ? -1 : recoveredValue94 == recoveredValue69 ? 0 : 1);
               if (recoveredValue96 >= 0) {
                  recoveredValue106 = (int)(recoveredValue68);
      recoveredValue107 = (double)(recoveredValue69);
      recoveredValue108 = (double)(recoveredValue95);
                  break joinrecoveredValue93;
               } else {
                  double recoveredValue98 = recoveredValue95;
                  int recoveredValue99 = recoveredValue71;
                  recoveredValue106 = (int)(recoveredValue99);
      recoveredValue107 = (double)(recoveredValue98);
      recoveredValue108 = (double)(recoveredValue95);
                  break joinrecoveredValue93;
               }
            } else {
               int recoveredValue101 = (recoveredValue91 < recoveredValue69 ? -1 : recoveredValue91 == recoveredValue69 ? 0 : 1);
               if (recoveredValue101 >= 0) {
                  recoveredValue106 = (int)(recoveredValue68);
      recoveredValue107 = (double)(recoveredValue69);
      recoveredValue108 = (double)(recoveredValue91);
                  break joinrecoveredValue93;
               } else {
                  double recoveredValue103 = recoveredValue91;
                  int recoveredValue104 = recoveredValue71;
                  recoveredValue106 = (int)(recoveredValue104);
      recoveredValue107 = (double)(recoveredValue103);
      recoveredValue108 = (double)(recoveredValue91);
                  break joinrecoveredValue93;
               }
            }
            }
            int recoveredValue109 = recoveredValue71 + (1);
            int recoveredValue110 = (int)(recoveredValue106);
            double recoveredValue111 = (double)(recoveredValue107);
            double recoveredValue112 = (double)(recoveredValue108);
            int recoveredValue113 = (int)(recoveredValue109);
            int recoveredValue114 = (int)(recoveredValue109);
            recoveredValue68 = recoveredValue110;
            recoveredValue69 = recoveredValue111;
            recoveredValue70 = recoveredValue112;
            recoveredValue71 = recoveredValue113;
            recoveredValue72 = recoveredValue114;
            continue looprecoveredValue73;
         }
      }
   }
}
