package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprazga;
import com.spire.presentation.packages.sprcqq;
import com.spire.presentation.packages.sprcta;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfoha;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprgtja;
import com.spire.presentation.packages.sprhjha;
import com.spire.presentation.packages.sprhsd;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprljn;
import com.spire.presentation.packages.sprlyja;
import com.spire.presentation.packages.sprlzia;
import com.spire.presentation.packages.sprmbka;
import com.spire.presentation.packages.sprmeja;
import com.spire.presentation.packages.sprmija;
import com.spire.presentation.packages.sprmkia;
import com.spire.presentation.packages.sprnuja;
import com.spire.presentation.packages.sprpaia;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprraja;
import com.spire.presentation.packages.sprrbja;
import com.spire.presentation.packages.sprrpha;
import com.spire.presentation.packages.sprspga;
import com.spire.presentation.packages.sprssja;
import com.spire.presentation.packages.sprtbja;
import com.spire.presentation.packages.sprusca;
import com.spire.presentation.packages.sprvfja;
import com.spire.presentation.packages.sprvgja;
import com.spire.presentation.packages.sprwhha;
import com.spire.presentation.packages.sprwqa;
import com.spire.presentation.packages.sprxija;
import com.spire.presentation.packages.sprxrja;
import com.spire.presentation.packages.spryjha;
import com.spire.presentation.packages.spryyga;
public class spruwga {
   public static final String[] spr_u00AE_;
   public static final String[] spr_u00A9_;
   public static final String[] spr_u2019_;
   public static final String[] spr_u00B6_;
   private static final String spr_u201C_ = "_x003A_";
   public static final String[] spr_u2018_;
   public static final String[] spr_u2020_;
   private static final int spr_u2026_ = 423;
   private static final int spr_u203C_ = 7;
   public static int spr_u201D_ = 3;
   private static final sprusca spr_u2031_;

   public static String spr_u201C__u21A1__uFEFF__u2014_/* $VF was: spr“↡﻿— */(byte i) {
      return sprlyja.spr_u2534__u222E__uFEFF__u2014_/* $VF was: spr┴∮﻿— */((byte)i, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   public static sprnuja spr_u2120__uFE3C__uFEFF__u2014_/* $VF was: spr℠︼﻿— */(String s, String[] astring) {
      byte b0 = 67;
      return sprnuja.spr_u2018__u2444__uFEFF__u2014_/* $VF was: spr‘⑄﻿— */(s, astring, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */(), b0);
   }

   public static sprfoha spr_u2121__uFE3C__uFEFF__u2014_/* $VF was: spr℡︼﻿— */(String s) {
      if ((s = sprraia.spr_u250E__u222B__uFEFF__u2014_/* $VF was: spr┎∫﻿— */(s, sprazga.spr_u203C_)).length() == 0) {
         throw new sprrpha(
            sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "9^\u0006Q\u001cY\u0014\u0010\u0016_\u0002]\u0011DPC\u0004B\u0019^\u0017\u0010\u0016_\u0002\u0010\u0014E\u0002Q\u0004Y\u001f^PC\u0013X\u0015]\u0011\u0010\u0014Q\u0004Q\u0004I\u0000U^"
            )
         );
      }

      int i = 0;
      if (s.charAt(0) == '-') {
         i = 1;
      }

      boolean flag = i == 1;
      if (s.charAt(i) != 'P') {
         throw new sprrpha(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f2 =:52|03$17(v/\".?21|03$|2)$=\"592v/54317|2=\"=\"%&9x"));
      }

      i++;
      byte b0 = 0;
      int j = 0;
      boolean flag1 = false;
      int k = 0;
      int l = 0;
      int i1 = 0;
      long j1 = 0L;
      int k1 = 0;
      boolean flag2 = false;
      int l1;
      int l2 = l1 = i;

      while (true) {
         if (l2 >= s.length()) {
            /* same verifier local as flag2 */
            break;
         }

         if (s.charAt(l1) == 'T') {
            l1++;
            flag1 = true;
            b0 = 4;
            i = l1;
            l2 = l1;
         } else {
            l2 = l1;

            while (true) {
               if (l2 >= s.length() || s.charAt(l1) < '0') {
                  /* same verifier local as b0 */
                  break;
               }

               if ('9' < s.charAt(l1)) {
                  /* same verifier local as b0 */
                  break;
               }

               l2 = ++l1;
            }

            if (b0 == 7) {
               k1 = l1 - i;
            }

            int i2 = sprmija.spr_u258C__u215A_/* $VF was: spr▌⅚ */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, i, l1 - i), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
            if (b0 == 7) {
               for (int j2 = k1; j2 > 7; j2 = k1) {
                  k1--;
                  i2 /= 10;
               }

               for (int k2 = k1; k2 < 7; k2 = k1) {
                  k1++;
                  i2 *= 10;
               }
            }

            boolean flag3;
            switch (s.charAt(l1)) {
               case '.':

                  if (b0 > 7) {
                     flag2 = true;
                  }

                  i1 = i2;
                  b0 = 7;
                  flag3 = flag2;
                  break;
               case 'D':
                  j += i2;
                  if (b0 > 2) {
                     flag3 = flag2 = true;
                  } else {
                     b0 = 3;
                     flag3 = flag2;
                  }
                  break;
               case 'H':
                  k = i2;
                  if (flag1 && b0 <= 4) {
                     b0 = 5;
                     flag3 = flag2;
                  } else {
                     flag3 = flag2 = true;
                  }
                  break;
               case 'M':
                  if (b0 < 2) {
                     j += 365 * (i2 / 12) + 30 * (i2 % 12);
                     b0 = 2;
                     flag3 = flag2;
                  } else if (flag1 && b0 < 6) {
                     l = i2;
                     b0 = 6;
                     flag3 = flag2;
                  } else {
                     flag3 = flag2 = true;
                  }
                  break;
               case 'S':
                  if (b0 == 7) {
                     j1 = i2;
                     flag3 = flag1;
                  } else {
                     i1 = i2;
                     flag3 = flag1;
                  }

                  if (flag3 && b0 <= 7) {
                     b0 = 8;
                     flag3 = flag2;
                  } else {
                     flag3 = flag2 = true;
                  }
                  break;
               case 'Y':
                  j += i2 * 365;
                  flag3 = true;
                  if (b0 > 0) {
                     flag2 = true;
                  } else {
                     b0 = 1;
                     flag3 = flag2;
                  }
                  break;
               default:
                  flag3 = flag2 = true;
            }

            if (flag3) {
               /* same verifier local as flag2 */
               break;
            }

            i = ++l1;
            l2 = l1;
         }
      }

      if (flag2) {
         throw new sprrpha(
            sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "9^\u0006Q\u001cY\u0014\u0010\u0016_\u0002]\u0011DPC\u0004B\u0019^\u0017\u0010\u0016_\u0002\u0010\u0014E\u0002Q\u0004Y\u001f^PC\u0013X\u0015]\u0011\u0010\u0014Q\u0004Q\u0004I\u0000U^"
            )
         );
      }

      sprfoha sprfoha = new sprfoha(j, k, l, i1);
      return flag
         ? sprfoha.spr_u2042__u21C6__uFEFF__u2014_/* $VF was: spr⁂⇆﻿— */(-(sprfoha.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() + j1))
         : sprfoha.spr_u2042__u21C6__uFEFF__u2014_/* $VF was: spr⁂⇆﻿— */(sprfoha.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() + j1);
   }

   public static boolean spr_u2021__u2042__uFEFF__u2014_/* $VF was: spr‡⁂﻿— */(String s, String s1, int i, int j) {
      return j - i + 1 == s.length() && sprraia.spr_uFE3B__u222B__uFEFF__u2014_/* $VF was: spr︻∫﻿— */(s, 0, s1, i, s.length()) == 0;
   }

   public static String spr_u2521__u06E9__uFEFF__u2014_/* $VF was: spr┡۩﻿— */(String s) {
      if (s == null) {
         return s;
      }

      String s1;
      return sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s1 = spr_u2550__u06E9__uFEFF__u2014_/* $VF was: spr═۩﻿— */(s), ':') == -1
         ? s1
         : sprraia.spr_u224C__u222B__uFEFF__u2014_/* $VF was: spr≌∫﻿— */(s1, ":", "_x003A_");
   }

   public static sprgtja spr_u2539__u06E9__uFEFF__u2014_/* $VF was: spr┹۩﻿— */(String s, int i) {
      sprgtja sprgtja = new sprgtja();
      switch (i) {
         case 0:

            spr_u258C__u06E9__uFEFF__u2014_/* $VF was: spr▌۩﻿— */(s, spr_u00B6_).spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(sprgtja);
            return new sprgtja(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 2L);
         case 1:
            spr_u258C__u06E9__uFEFF__u2014_/* $VF was: spr▌۩﻿— */(s, spr_u2018_).spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(sprgtja);
            return new sprgtja(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 1L);
         case 2:
            return spr_u258C__u06E9__uFEFF__u2014_/* $VF was: spr▌۩﻿— */(s, spr_u00A9_);
         case 3:
            return spr_u2544__u06E9__uFEFF__u2014_/* $VF was: spr╄۩﻿— */(s, spr_u00AE_, spr_u201D_ | 128);
         default:
            return spr_u258C__u06E9__uFEFF__u2014_/* $VF was: spr▌۩﻿— */(s, spr_u2020_);
      }
   }

   public static String spr_u2018__u21A1__uFEFF__u2014_/* $VF was: spr‘↡﻿— */(sprlzia sprlzia) {
      return sprlzia.spr_u2243__u232B__uFEFF__u2014_/* $VF was: spr≃⌫﻿— */(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012"), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   @sprwqa(spr_u2022__u201C_ = false)
   public static String spr_u2023__u06E9__uFEFF__u2014_/* $VF was: spr‣۩﻿— */(long i) {
      return sprhjha.spr_u2500__u21AE__uFEFF__u2014_/* $VF was: spr─↮﻿— */(i, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   public static String spr_u2109__uFE3C__uFEFF__u2014_/* $VF was: spr℉︼﻿— */(sprgtja sprgtja, int i) {
      switch (i) {
         case 0:

            return (sprgtja.spr_u25D0__u2440__uFEFF__u2014_/* $VF was: spr◐⑀﻿— */(sprgtja, sprgtja.spr_u2042_)
                  ? sprgtja.spr_u2042_
                  : (sprgtja.spr_u25D0__u2440__uFEFF__u2014_/* $VF was: spr◐⑀﻿— */(sprgtja, sprgtja.spr_u250C_) ? sprgtja : sprgtja.spr_u3181__u233E__uFEFF__u2014_/* $VF was: sprㆁ⌾﻿— */()))
               .spr_u21A1__u00A7_/* $VF was: spr↡§ */(
                  sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\tI\t\u001d=}]T\u0014d8xJ]\u001d\n\u0003C^v6v6v6v\nJ\n"), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()
               );
         case 1:
            return (sprgtja.spr_u25D0__u2440__uFEFF__u2014_/* $VF was: spr◐⑀﻿— */(sprgtja, sprgtja.spr_u2042_)
                  ? sprgtja.spr_u2042_
                  : (sprgtja.spr_u25D0__u2440__uFEFF__u2014_/* $VF was: spr◐⑀﻿— */(sprgtja, sprgtja.spr_u250C_) ? sprgtja : sprgtja.spr_u25A5__u2440__uFEFF__u2014_/* $VF was: spr▥⑀﻿— */()))
               .spr_u21A1__u00A7_/* $VF was: spr↡§ */(
                  sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%/%/q\u001b\u0011{82\b\u001e\u0014l1;f%/x\u001a\u0010\u001a\u0010\u001a\u0010\u001a\f"),
                  sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()
               );
         case 2:
            return sprgtja.spr_u21A1__u00A7_/* $VF was: spr↡§ */(
               sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tI\tI]}=\u001d\u0014T$x8\n\u001d]JC\u0003\u001e6v6v6v6"), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()
            );
         case 3:
            return sprgtja.spr_u21A1__u00A7_/* $VF was: spr↡§ */(
               sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%/%/q\u001b\u0011{82\b\u001e\u0014l1;f%/x\u001a\u0010\u001a\u0010\u001a\u0010\u001a\u001d"),
               sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()
            );
         default:
            return sprgtja.spr_u21A1__u00A7_/* $VF was: spr↡§ */(
               sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\tI\t\u001d=}]T\u0014d8xJ]\u001d\n\u0003C^v6v6v6v\nJ\n"), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()
            );
      }
   }

   public static sprlzia spr_u2476__u06E9__uFEFF__u2014_/* $VF was: spr⑶۩﻿— */(String s) {
      try {
         return new sprlzia(s);
      } catch (sprrpha sprrpha) {
         String s1 = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00158*70?8v\u001b#52|?2&)\"|q'f!q");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = sprrpha.spr_u2156__u252E_/* $VF was: spr⅖┮ */();
         throw new sprrpha(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject));
      }
   }

   public static boolean spr_u257B__u06E9__uFEFF__u2014_/* $VF was: spr╻۩﻿— */(char i, boolean j) {
      if (i == 58) {
         return false;
      } else {
         return j ? !sprazga.spr_u222C__u06E9__uFEFF__u2014_/* $VF was: spr∬۩﻿— */(i) : !sprazga.spr_u25CD__uFE3C__uFEFF__u2014_/* $VF was: spr◍︼﻿— */(i);
      }
   }

   public static String spr_u2578__u06E9__uFEFF__u2014_/* $VF was: spr╸۩﻿— */(sprxrja sprxrja) {
      return sprxrja.spr_u2586__u201C_/* $VF was: spr▆“ */(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   public static String spr_u2527__u06E9__uFEFF__u2014_/* $VF was: spr┧۩﻿— */(int i) {
      return sprmija.spr_u2525__u21C7__uFEFF__u2014_/* $VF was: spr┥⇇﻿— */(i, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   @Deprecated
   public static sprgtja spr_u322F__u20E0__u2023__uFEFF__u2014_/* $VF was: spr㈯⃠‣﻿— */(String s) {
      return spr_u258C__u06E9__uFEFF__u2014_/* $VF was: spr▌۩﻿— */(s, spr_u2019_);
   }

   public static int spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(String s) {
      return sprmija.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   public static String spr_u21AE__u21A1__uFEFF__u2014_/* $VF was: spr↮↡﻿— */(sprgtja sprgtja, String s) {
      return sprgtja.spr_u21A1__u00A7_/* $VF was: spr↡§ */(s, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   public static sprnuja spr_u2522__u06E9__uFEFF__u2014_/* $VF was: spr┢۩﻿— */(String s, String s1) {
      return sprnuja.spr_u3027__u233E__uFEFF__u2014_/* $VF was: spr〧⌾﻿— */(s, s1, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */(), 64);
   }

   public static String spr_u2021__u06E9__uFEFF__u2014_/* $VF was: spr‡۩﻿— */(String s) {
      if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, sprraia.spr_u201D_)) {
         throw new spryyga(sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("9^\u0006Q\u001cY\u0014\u0010>]$_\u001bU\u001e\nP\u0017W"));
      } else {
         return spr_u2545__u06E9__uFEFF__u2014_/* $VF was: spr╅۩﻿— */(s, true);
      }
   }

   public static float spr_u25A9__uFE3C__uFEFF__u2014_/* $VF was: spr▩︼﻿— */(String s) {
      if (s == null) {
         throw new sprkyja();
      }

      float f;
      return (f = spr_u25CF__u06E9__uFEFF__u2014_/* $VF was: spr●۩﻿— */(s)) != 0.0F ? f : sprpaia.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 423, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   @sprwqa(spr_u2022__u201C_ = false)
   public static int spr_u25A5__uFE3C__uFEFF__u2014_/* $VF was: spr▥︼﻿— */(String s) {
      return sprwhha.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   public static java.lang.String spr_u2042__u06E9__uFEFF__u2014_(java.lang.String arg0) {
      if (arg0 == null) {
         return (java.lang.String)(arg0);
      } else {
         int recoveredValue0 = ((java.lang.String)(arg0)).length();
         if (recoveredValue0 != 0) {
            int recoveredValue1 = com.spire.presentation.packages.sprraia.spr_u2522__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (char)((char)(95)));
            int recoveredValue2 = recoveredValue1;
            if (recoveredValue1 == -1) {
               return (java.lang.String)(arg0);
            } else {
               int recoveredValue3 = (recoveredValue2 + 6);
               int recoveredValue4 = ((java.lang.String)(arg0)).length();
               if (recoveredValue3 < recoveredValue4) {
                  int recoveredValue5 = (recoveredValue2 + 1);
                  char recoveredValue6 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue5));
                  if (recoveredValue6 == 88) {
                     int recoveredValue7 = (recoveredValue2 + 6);
                     char recoveredValue8 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue7));
                     if (recoveredValue8 == 95) {
                        java.lang.String[] recoveredValue9 = new java.lang.String[2];
                        java.lang.String recoveredValue10 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(0), (int)(recoveredValue2));
                        ((java.lang.Object[])(recoveredValue9))[0] = recoveredValue10;
                        int recoveredValue11 = (recoveredValue2 + 1);
                        java.lang.String recoveredValue12 = com.spire.presentation.packages.sprraia.spr_u2545__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue11));
                        java.lang.String recoveredValue13 = com.spire.presentation.packages.spruwga.spr_u2155__uFE3C__uFEFF__u2014_((java.lang.String)(recoveredValue12));
                        ((java.lang.Object[])(recoveredValue9))[1] = recoveredValue13;
                        java.lang.String recoveredValue14 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue9));
                        return (java.lang.String)(recoveredValue14);
                     } else {
                        java.lang.Object[] recoveredValue15 = new java.lang.Object[2];
                        char recoveredValue16 = ((java.lang.String)(arg0)).charAt((int)(0));
                        java.lang.Character recoveredValue17 = java.lang.Character.valueOf((char)(recoveredValue16));
                        ((java.lang.Object[])(recoveredValue15))[0] = recoveredValue17;
                        java.lang.String recoveredValue18 = com.spire.presentation.packages.sprraia.spr_u2545__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(1));
                        java.lang.String recoveredValue19 = com.spire.presentation.packages.spruwga.spr_u2042__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue18));
                        ((java.lang.Object[])(recoveredValue15))[1] = recoveredValue19;
                        java.lang.String recoveredValue20 = com.spire.presentation.packages.sprraia.spr_u2531__u21C6__uFEFF__u2014_((java.lang.Object[])(recoveredValue15));
                        return (java.lang.String)(recoveredValue20);
                     }
                  } else {
                     int recoveredValue21 = (recoveredValue2 + 1);
                     char recoveredValue22 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue21));
                     if (recoveredValue22 != 120) {
                        java.lang.Object[] recoveredValue23 = new java.lang.Object[2];
                        char recoveredValue24 = ((java.lang.String)(arg0)).charAt((int)(0));
                        java.lang.Character recoveredValue25 = java.lang.Character.valueOf((char)(recoveredValue24));
                        ((java.lang.Object[])(recoveredValue23))[0] = recoveredValue25;
                        java.lang.String recoveredValue26 = com.spire.presentation.packages.sprraia.spr_u2545__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(1));
                        java.lang.String recoveredValue27 = com.spire.presentation.packages.spruwga.spr_u2042__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue26));
                        ((java.lang.Object[])(recoveredValue23))[1] = recoveredValue27;
                        java.lang.String recoveredValue28 = com.spire.presentation.packages.sprraia.spr_u2531__u21C6__uFEFF__u2014_((java.lang.Object[])(recoveredValue23));
                        return (java.lang.String)(recoveredValue28);
                     } else {
                        int recoveredValue29 = (recoveredValue2 + 6);
                        char recoveredValue30 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue29));
                        if (recoveredValue30 == 95) {
                           java.lang.String[] recoveredValue31 = new java.lang.String[2];
                           java.lang.String recoveredValue32 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(0), (int)(recoveredValue2));
                           ((java.lang.Object[])(recoveredValue31))[0] = recoveredValue32;
                           int recoveredValue33 = (recoveredValue2 + 1);
                           java.lang.String recoveredValue34 = com.spire.presentation.packages.sprraia.spr_u2545__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(recoveredValue33));
                           java.lang.String recoveredValue35 = com.spire.presentation.packages.spruwga.spr_u2155__uFE3C__uFEFF__u2014_((java.lang.String)(recoveredValue34));
                           ((java.lang.Object[])(recoveredValue31))[1] = recoveredValue35;
                           java.lang.String recoveredValue36 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue31));
                           return (java.lang.String)(recoveredValue36);
                        } else {
                           java.lang.Object[] recoveredValue37 = new java.lang.Object[2];
                           char recoveredValue38 = ((java.lang.String)(arg0)).charAt((int)(0));
                           java.lang.Character recoveredValue39 = java.lang.Character.valueOf((char)(recoveredValue38));
                           ((java.lang.Object[])(recoveredValue37))[0] = recoveredValue39;
                           java.lang.String recoveredValue40 = com.spire.presentation.packages.sprraia.spr_u2545__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(1));
                           java.lang.String recoveredValue41 = com.spire.presentation.packages.spruwga.spr_u2042__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue40));
                           ((java.lang.Object[])(recoveredValue37))[1] = recoveredValue41;
                           java.lang.String recoveredValue42 = com.spire.presentation.packages.sprraia.spr_u2531__u21C6__uFEFF__u2014_((java.lang.Object[])(recoveredValue37));
                           return (java.lang.String)(recoveredValue42);
                        }
                     }
                  }
               } else {
                  return (java.lang.String)(arg0);
               }
            }
         } else {
            return (java.lang.String)(arg0);
         }
      }
   }

   public static String spr_u222C__u21A1__uFEFF__u2014_/* $VF was: spr∬↡﻿— */(short i) {
      return sprrbja.spr_u2158__u2326__uFEFF__u2014_/* $VF was: spr⅘⌦﻿— */((short)i, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   public static String spr_u00AE__u06E9__uFEFF__u2014_/* $VF was: spr®۩﻿— */(byte[] abyte) {
      sprvgja sprvgja = new sprvgja();
      spr_u25A1__uFE3C__uFEFF__u2014_/* $VF was: spr□︼﻿— */(abyte, 0, abyte.length, sprvgja);
      return sprvgja.toString();
   }

   public static String spr_u252F__u06E9__uFEFF__u2014_/* $VF was: spr┯۩﻿— */(float f) {
      if (sprpaia.spr_u25CF__u21C6__uFEFF__u2014_/* $VF was: spr●⇆﻿— */(f)) {
         return sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u001f\u0012\u0010");
      } else if (sprpaia.spr_u2517__u222B__uFEFF__u2014_/* $VF was: spr┗∫﻿— */(f)) {
         return sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("9~6");
      } else {
         return sprpaia.spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(f)
            ? "NaN"
            : sprpaia.spr_u252F__u21C6__uFEFF__u2014_/* $VF was: spr┯⇆﻿— */(f, sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004"), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
      }
   }

   public static String spr_u2102__u06E9__uFEFF__u2014_/* $VF was: sprℂ۩﻿— */(String s) {
      if (s == null || s.length() == 0) {
         throw new sprkyja(sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u0013^\u0011]\u0015"));
      } else if (!sprazga.spr_u00A9__u21A1__uFEFF__u2014_/* $VF was: spr©↡﻿— */(s)) {
         String[] astring = new String[3];
         boolean flag = true;
         astring[0] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("q");
         astring[1] = s;
         astring[2] = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0010\u0019CP^\u001fDPQPF\u0011\\\u0019TPh=|P~3~\u0011]\u0015");
         throw new spryyga(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
      } else {
         return s;
      }
   }

   public static String spr_u215B__uFE3C__uFEFF__u2014_/* $VF was: spr⅛︼﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("name");
      } else if (!sprazga.spr_u253C__u06E9__uFEFF__u2014_/* $VF was: spr┼۩﻿— */(s)) {
         String[] astring = new String[3];
         boolean flag = true;
         astring[0] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("q");
         astring[1] = s;
         astring[2] = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017PY\u0003\u0010\u001e_\u0004\u0010\u0011\u0010\u0006Q\u001cY\u0014\u0010(}<\u0010>}$\u007f;u>");
         throw new spryyga(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
      } else {
         return s;
      }
   }

   @Deprecated
   public static String spr_u2502__u06E9__uFEFF__u2014_/* $VF was: spr│۩﻿— */(sprgtja sprgtja) {
      return sprgtja.spr_u21A1__u00A7_/* $VF was: spr↡§ */(
         sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%/%/q\u001b\u0011{82\b\u001e\u0014l1;f%/x:0:0:0:,&,"), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()
      );
   }

   @sprwqa(spr_u2022__u201C_ = false)
   public static long spr_u257D__u06E9__uFEFF__u2014_/* $VF was: spr╽۩﻿— */(String s) {
      return spryjha.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   @sprwqa(spr_u2022__u201C_ = false)
   public static String spr_u3028__u06E9__uFEFF__u2014_/* $VF was: spr〨۩﻿— */(long i) {
      return spryjha.spr_u2500__u21AE__uFEFF__u2014_/* $VF was: spr─↮﻿— */(i, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   @sprwqa(spr_u2022__u201C_ = false)
   public static String spr_u2158__uFE3C__uFEFF__u2014_/* $VF was: spr⅘︼﻿— */(int i) {
      return sprwhha.spr_u2525__u21C7__uFEFF__u2014_/* $VF was: spr┥⇇﻿— */(i, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   public static sprxrja spr_u2592__u06E9__uFEFF__u2014_/* $VF was: spr▒۩﻿— */(String s) {
      return sprxrja.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprxija.spr_u2550__u232C__uFEFF__u2014_/* $VF was: spr═⌬﻿— */());
   }

   public static int spr_u2525__u06E9__uFEFF__u2014_/* $VF was: spr┥۩﻿— */(char[] achar, int i, int j, byte[] abyte) {
      int k = i;

      byte b0;
      for (byte b1 = b0 = 0; b1 < j - 1; b1 = b0) {
         abyte[k] = achar[b0] > '9' ? spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(achar[b0] - 'A' + 10, 9) : spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(achar[b0] - '0', 9);
         abyte[k] = (byte)(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[k], 6) << 4);
         int l = k;
         byte b2 = (byte)(
            spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[k], 6)
               + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(
                  achar[b0 + 1] > '9'
                     ? spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(achar[b0 + 1] - 'A' + 10, 9)
                     : spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(achar[b0 + 1] - '0', 9),
                  6
               )
         );
         k++;
         abyte[l] = b2;
         b0 += 2;
      }

      if (j % 2 != 0) {
         abyte[k++] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(
            spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(
                  achar[j - 1] > '9' ? spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(achar[j - 1] - 'A' + 10, 9) : spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(achar[j - 1] - '0', 9),
                  6
               )
               << 4,
            9
         );
      }

      return k - i;
   }

   public static String spr_u2585__u06E9__uFEFF__u2014_/* $VF was: spr▅۩﻿— */(sprnuja sprnuja, String s) {
      return sprnuja.spr_u21A1__u00A7_/* $VF was: spr↡§ */(s, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   public static float spr_u25CF__u06E9__uFEFF__u2014_/* $VF was: spr●۩﻿— */(String s) {
      int i;
      int k = i = 0;

      while (k < s.length() && sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(s.charAt(i))) {
         k = ++i;
      }

      if (i == s.length()) {
         throw new sprrpha();
      }

      String s1 = s;

      int j;
      for (j = s.length() - 1; sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(s1.charAt(j)); j--) {
         s1 = s;
      }

      if (spr_u2021__u2042__uFEFF__u2014_/* $VF was: spr‡⁂﻿— */("NaN", s, i, j)) {
         return Float.NaN;
      } else if (spr_u2021__u2042__uFEFF__u2014_/* $VF was: spr‡⁂﻿— */(sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("9~6"), s, i, j)) {
         return Float.POSITIVE_INFINITY;
      } else if (spr_u2021__u2042__uFEFF__u2014_/* $VF was: spr‡⁂﻿— */(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u001f\u0012\u0010"), s, i, j)) {
         return Float.NEGATIVE_INFINITY;
      } else if (spr_u2021__u2042__uFEFF__u2014_/* $VF was: spr‡⁂﻿— */("Infinity", s, i, j)) {
         return Float.POSITIVE_INFINITY;
      } else {
         return spr_u2021__u2042__uFEFF__u2014_/* $VF was: spr‡⁂﻿— */("-Infinity", s, i, j) ? Float.NEGATIVE_INFINITY : 0.0F;
      }
   }

   public static byte[] spr_u215D__uFE3C__uFEFF__u2014_/* $VF was: spr⅝︼﻿— */(String s) {
      char[] achar;
      byte[] abyte1 = new byte[(achar = sprraia.spr_u2553__u21C6__uFEFF__u2014_/* $VF was: spr╓⇆﻿— */(s)).length / 2 + achar.length % 2];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u2525__u06E9__uFEFF__u2014_/* $VF was: spr┥۩﻿— */(achar, 0, achar.length, abyte);
      return abyte;
   }

   public static long spr_u25A9__u06E9__uFEFF__u2014_/* $VF was: spr▩۩﻿— */(String s) {
      return sprraja.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   public static sprgtja spr_u215B__u06E9__uFEFF__u2014_/* $VF was: spr⅛۩﻿— */(String s, String s1) {
      byte b0 = 3;
      return sprgtja.spr_u3027__u233E__uFEFF__u2014_/* $VF was: spr〧⌾﻿— */(s, s1, sprmeja.spr_u2550__u232C__uFEFF__u2014_/* $VF was: spr═⌬﻿— */(), b0);
   }

   public static sprxrja spr_u3028__uFE3C__uFEFF__u2014_/* $VF was: spr〨︼﻿— */(String s) {
      return sprxrja.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   public static boolean spr_u250E__u3020_/* $VF was: spr┎〠 */(String s) {
      s = sprraia.spr_u250E__u222B__uFEFF__u2014_/* $VF was: spr┎∫﻿— */(s, sprazga.spr_u203C_);
      switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:

            return true;
         case 1:
            return true;
         case 2:
            return false;
         case 3:
            return false;
         default:
            String[] astring = new String[2];
            boolean flag = true;
            astring[0] = s;
            astring[1] = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "PY\u0003\u0010\u001e_\u0004\u0010\u0011\u0010\u0006Q\u001cY\u0014\u0010\u0012_\u001f\\\u0015Q\u001e\u0010\u0006Q\u001cE\u0015"
            );
            throw new sprrpha(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
      }
   }

   public static sprspga spr_u224B__u21A1__uFEFF__u2014_/* $VF was: spr≋↡﻿— */(String s) {
      return new sprspga(s, 0);
   }

   public static String spr_u25A6__u06E9__uFEFF__u2014_/* $VF was: spr▦۩﻿— */(char i) {
      return sprmbka.spr_u253F__u2447__uFEFF__u2014_/* $VF was: spr┿⑇﻿— */((char)i, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   public static String spr_u322D__u20DF__uFE3C__uFEFF__u2014_/* $VF was: spr㈭⃟︼﻿— */(sprlzia sprlzia) {
      return sprlzia.toString();
   }

   public static String spr_u250F__u06E9__uFEFF__u2014_/* $VF was: spr┏۩﻿— */(double d0) {
      return String.valueOf(d0);
   }

   public static String spr_u25A5__u06E9__uFEFF__u2014_/* $VF was: spr▥۩﻿— */(long i) {
      return sprraja.spr_u2500__u21AE__uFEFF__u2014_/* $VF was: spr─↮﻿— */(i, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   public static String spr_u2030__u21A1__uFEFF__u2014_/* $VF was: spr‰↡﻿— */(double d0) {
      if (sprssja.spr_u2512__u233C__uFEFF__u2014_/* $VF was: spr┒⌼﻿— */(d0)) {
         return sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u001f\u0012\u0010");
      } else if (sprssja.spr_u2159__u233C__uFEFF__u2014_/* $VF was: spr⅙⌼﻿— */(d0)) {
         return sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("9~6");
      } else {
         return sprssja.spr_u2122__u233C__uFEFF__u2014_/* $VF was: spr™⌼﻿— */(d0)
            ? "NaN"
            : sprssja.spr_u2506__u233E__uFEFF__u2014_/* $VF was: spr┆⌾﻿— */(d0, sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004"), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
      }
   }

   @sprwqa(spr_u2022__u201C_ = false)
   public static byte spr_u3020__uFE3C__uFEFF__u2014_/* $VF was: spr〠︼﻿— */(String s) {
      return sprmkia.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   public static short spr_u2103__uFE3C__uFEFF__u2014_/* $VF was: spr℃︼﻿— */(String s) {
      return sprrbja.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   public static String spr_u2534__u06E9__uFEFF__u2014_/* $VF was: spr┴۩﻿— */(sprnuja sprnuja) {
      return spr_u2585__u06E9__uFEFF__u2014_/* $VF was: spr▅۩﻿— */(
         sprnuja.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\tI\t\u001d=}]T\u0014d8xJ]\u001d\n\u0003C^v6v6v6v\nJ\n")
      );
   }

   public static byte spr_u2243__u06E9__uFEFF__u2014_/* $VF was: spr≃۩﻿— */(String s) {
      return sprlyja.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   public static String spr_u2583__u2515_/* $VF was: spr▃┕ */(long i) {
      return String.valueOf(i);
   }

   public static String spr_u25A4__uFE3C__uFEFF__u2014_/* $VF was: spr▤︼﻿— */(sprfoha sprfoha) {
      if (sprfoha.spr_u00AC__u21C6__uFEFF__u2014_/* $VF was: spr¬⇆﻿— */(sprfoha, sprfoha.spr_u201D_)) {
         return sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\u0002l\u0005");
      }

      sprghha sprghhaxxx = new sprghha();
      if (sprfoha.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() < 0L) {
         if (sprfoha.spr_u00AC__u21C6__uFEFF__u2014_/* $VF was: spr¬⇆﻿— */(sprfoha, sprfoha.spr_u2031_)) {
            return sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("]`A\u0000F\u0007E\u0001I\t4dBxD\b=\u0005^\u0004G\u0007E\b@\b#");
         }

         sprghhaxxx.spr_u257D__u2523_/* $VF was: spr╽┣ */('-');
         sprfoha.spr_u00AE__u2030_/* $VF was: spr®‰ */().spr_uFE3B__u21C6__uFEFF__u2014_/* $VF was: spr︻⇆﻿— */(sprfoha);
      }

      sprghhaxxx.spr_u257D__u2523_/* $VF was: spr╽┣ */('P');
      if (sprfoha.spr_u215F__u21C7__uFEFF__u2014_/* $VF was: spr⅟⇇﻿— */() > 0) {
         sprghhaxxx.spr_u06E9__u21C6__uFEFF__u2014_/* $VF was: spr۩⇆﻿— */(sprfoha.spr_u215F__u21C7__uFEFF__u2014_/* $VF was: spr⅟⇇﻿— */()).spr_u257D__u2523_/* $VF was: spr╽┣ */('D');
      }

      long i = sprfoha.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() % 10000L;
      if (sprfoha.spr_u215F__u21C7__uFEFF__u2014_/* $VF was: spr⅟⇇﻿— */() > 0
         || sprfoha.spr_u2581__u21C7__uFEFF__u2014_/* $VF was: spr▁⇇﻿— */() > 0
         || sprfoha.spr_u2440__u21C7__uFEFF__u2014_/* $VF was: spr⑀⇇﻿— */() > 0
         || sprfoha.spr_u252C__u201D_/* $VF was: spr┬” */() > 0
         || sprfoha.spr_u00A7__u21C6__uFEFF__u2014_/* $VF was: spr§⇆﻿— */() > 0
         || i > 0L) {
         sprghhaxxx.spr_u257D__u2523_/* $VF was: spr╽┣ */('T');
         if (sprfoha.spr_u2581__u21C7__uFEFF__u2014_/* $VF was: spr▁⇇﻿— */() > 0) {
            sprghhaxxx.spr_u06E9__u21C6__uFEFF__u2014_/* $VF was: spr۩⇆﻿— */(sprfoha.spr_u2581__u21C7__uFEFF__u2014_/* $VF was: spr▁⇇﻿— */()).spr_u257D__u2523_/* $VF was: spr╽┣ */('H');
         }

         if (sprfoha.spr_u2440__u21C7__uFEFF__u2014_/* $VF was: spr⑀⇇﻿— */() > 0) {
            sprghhaxxx.spr_u06E9__u21C6__uFEFF__u2014_/* $VF was: spr۩⇆﻿— */(sprfoha.spr_u2440__u21C7__uFEFF__u2014_/* $VF was: spr⑀⇇﻿— */()).spr_u257D__u2523_/* $VF was: spr╽┣ */('M');
         }

         if (sprfoha.spr_u252C__u201D_/* $VF was: spr┬” */() > 0 || sprfoha.spr_u00A7__u21C6__uFEFF__u2014_/* $VF was: spr§⇆﻿— */() > 0 || i > 0L) {
            sprghhaxxx.spr_u06E9__u21C6__uFEFF__u2014_/* $VF was: spr۩⇆﻿— */(sprfoha.spr_u252C__u201D_/* $VF was: spr┬” */());
            boolean flag = true;
            boolean flag1;
            if (i > 0L) {
               sprghha sprghhax = sprghhaxxx.spr_u257D__u2523_/* $VF was: spr╽┣ */('.');
               String s1 = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("-lllflflfl+");
               Object[] aobject1 = new Object[1];
               boolean flag3 = true;
               aobject1[0] = sprfoha.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() % 10000000L;
               sprghhax.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s1, aobject1);
               flag1 = flag;
            } else if (sprfoha.spr_u00A7__u21C6__uFEFF__u2014_/* $VF was: spr§⇆﻿— */() > 0) {
               sprghha sprghhax = sprghhaxxx.spr_u257D__u2523_/* $VF was: spr╽┣ */('.');
               String s = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0000J\u0000@\u0000\r");
               Object[] aobject = new Object[1];
               boolean flag2 = true;
               aobject[0] = sprfoha.spr_u00A7__u21C6__uFEFF__u2014_/* $VF was: spr§⇆﻿— */();
               sprghhax.spr_u2447__u21C7__uFEFF__u2014_/* $VF was: spr⑇⇇﻿— */(s, aobject);
               flag1 = flag;
            } else {
               flag1 = flag = false;
            }

            if (flag1) {
               sprghha sprghhax = sprghhaxxx;

               while (sprghhax.spr_u2326__u21C7__uFEFF__u2014_/* $VF was: spr⌦⇇﻿— */(sprghhaxxx.spr_u2031__u2013_/* $VF was: spr‱– */() - 1) == '0') {
                  sprghhax = sprghhaxxx;
                  sprghhaxxx.spr_u2532__u21C7__uFEFF__u2014_/* $VF was: spr┲⇇﻿— */(sprghhaxxx.spr_u2031__u2013_/* $VF was: spr‱– */() - 1, 1);
               }
            }

            sprghhaxxx.spr_u257D__u2523_/* $VF was: spr╽┣ */('S');
         }
      }

      return sprghhaxxx.toString();
   }

   @sprwqa(spr_u2022__u201C_ = false)
   public static String spr_u322D__u20DF__u06E9__uFEFF__u2014_/* $VF was: spr㈭⃟۩﻿— */(byte i) {
      return sprmkia.spr_u2534__u222E__uFEFF__u2014_/* $VF was: spr┴∮﻿— */((byte)i, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   public static String spr_u253E__u06E9__uFEFF__u2014_/* $VF was: spr┾۩﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("name");
      }

      if (s.length() == 0) {
         return s;
      }

      if (!sprazga.spr_u2538__u215C_/* $VF was: spr┸⅜ */(s.charAt(0)) && !sprazga.spr_u2538__u215C_/* $VF was: spr┸⅜ */(s.charAt(s.length() - 1))) {
         int i;
         for (int j = i = 0; j < s.length(); j = ++i) {
            if (sprazga.spr_u2538__u215C_/* $VF was: spr┸⅜ */(s.charAt(i)) && s.charAt(i) != ' ') {
               throw new spryyga(
                  sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "5Y\u0004X\u0015BP\u0013\bq\\\u0010SH4\u0010\u001fBP\u0013\b\tPQ\u0002UP^\u001fDPQ\u001c\\\u001fG\u0015TPY\u001eC\u0019T\u0015\u0010\bCJD\u001f[\u0015^^"
                  )
               );
            }
         }

         return s;
      } else {
         throw new spryyga(
            sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u00014?(3/&=59v?>=$=5(3.%|~\u007f.\u001dz|u$\u0012pv\u007f.ez|u$dl\u007f|7.3|83\"|70:3!92|7/v03=258;v3$|\".75:58;v+>5\"9%,7?3/v30|./l(9732x"
            )
         );
      }
   }

   public static String spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(float f) {
      return String.valueOf(f);
   }

   public static char spr_u2103__u2022__uFEFF__u2014_/* $VF was: spr℃•﻿— */(String s) {
      return sprmbka.spr_u251E__u2512_/* $VF was: spr┞┒ */(s);
   }

   public static void spr_u25A1__uFE3C__uFEFF__u2014_/* $VF was: spr□︼﻿— */(byte[] abyte, int i, int j, sprtbja sprtbja) {
      if (abyte == null) {
         throw new sprkyja(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */(">#:09$"));
      }

      if (i < 0) {
         throw new sprawja(
            "index",
            i,
            sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0019^\u0014U\b\u0010\u001dE\u0003DPR\u0015\u0010\u001e_\u001e\u0010\u001eU\u0017Q\u0004Y\u0006UPY\u001eD\u0015W\u0015B^"
            )
         );
      }

      if (j < 0) {
         throw new sprawja("count", j, sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("53#2\"|;)%(v>3|838|891=\"5 9v58(3;3.x"));
      }

      if (abyte.length < i + j) {
         throw new sprawja(
            sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "Y\u001eT\u0015HPQ\u001eTPS\u001fE\u001eDP]\u0005C\u0004\u0010\u0012UPC\u001dQ\u001c\\\u0015BPD\u0018Q\u001e\u0010\u0004X\u0015\u0010\u001cU\u001eW\u0004XP_\u0016\u0010\u0004X\u0015\u0010\u0012E\u0016V\u0015B^"
            )
         );
      }

      int k = i + j;

      int l;
      for (int l1 = l = i; l1 < k; l1 = ++l) {
         int i1;
         int j1 = (i1 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[l], 6)) >> 4;
         int k1 = i1 & 15;
         if (j1 > 9) {
            l1 = k1;
            sprtbja.spr_u2046__u2326__uFEFF__u2014_/* $VF was: spr⁆⌦﻿— */(spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(j1 + 55, 9));
         } else {
            sprtbja.spr_u2046__u2326__uFEFF__u2014_/* $VF was: spr⁆⌦﻿— */(spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(j1 + 48, 9));
            l1 = k1;
         }

         if (l1 > 9) {
            sprtbja.spr_u2046__u2326__uFEFF__u2014_/* $VF was: spr⁆⌦﻿— */(spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(k1 + 55, 9));
         } else {
            sprtbja.spr_u2046__u2326__uFEFF__u2014_/* $VF was: spr⁆⌦﻿— */(spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(k1 + 48, 9));
         }
      }
   }

   public static String spr_u3027__uFE3C__uFEFF__u2014_/* $VF was: spr〧︼﻿— */(String s, boolean i) {
      if (s == null || s.length() == 0) {
         throw new sprkyja("name");
      } else if (i && !sprazga.spr_u2507__u2030__uFEFF__u2014_/* $VF was: spr┇‰﻿— */(s)) {
         String[] astring = new String[3];
         boolean flag = true;
         astring[0] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("q");
         astring[1] = s;
         astring[2] = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0010\u0019CP^\u001fDPQPF\u0011\\\u0019TPh=|P~\u0011]\u0015");
         throw new spryyga(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
      } else {
         return s;
      }
   }

   public static double spr_u2120__u2530_/* $VF was: spr℠┰ */(String s) {
      if (s == null) {
         throw new sprkyja();
      }

      float f;
      return (f = spr_u25CF__u06E9__uFEFF__u2014_/* $VF was: spr●۩﻿— */(s)) != 0.0F ? f : sprssja.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 423, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   static {
      String[] astring4 = new String[27];
      boolean flag1 = true;
      astring4[0] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%/%/q\u001b\u0011{82\b\u001e\u0014l1;f%/,&,");
      astring4[1] = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\tI\t\u001d=}]T\u0014d8xJ]\u001d\n\u0003C^v6v6v6v\nJ\n");
      astring4[2] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%/%/q\u001b\u0011{82\b\u001e\u0014l1;f%/\f");
      astring4[3] = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\tI\t\u001d=}]T\u0014d8xJ]\u001d\n\u0003C^v6v6v6v*");
      astring4[4] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("/%/%{\u0011\u001bq28\u0002\u0014\u001ef;1l/%");
      astring4[5] = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tI\tI]}=\u001d\u0014T$x8\n\u001d]JC\u0003\u001e6v6v6v6");
      astring4[6] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u001ef;1l/%");
      astring4[7] = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("x8\n\u001d]JC\u0003\u001e6v6v6v6");
      astring4[8] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0014l1;f%/,&,");
      astring4[9] = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("8xJ]\u001d\n\u0003C^v6v6v6v\nJ\n");
      astring4[10] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0014l1;f%/\f");
      astring4[11] = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("8xJ]\u001d\n\u0003C^v6v6v6v*");
      astring4[12] = "yyyy-MM-dd";
      astring4[13] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("/%/%{\u0011\u001bq28,&,");
      astring4[14] = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tI\tI]}=\u001d\u0014T*");
      astring4[15] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("/%/%{\u0011\u001b");
      astring4[16] = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\tI\t\u001d=}\nJ\n");
      astring4[17] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%/%/q\u001b\u0011\f");
      astring4[18] = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\tI\t");
      astring4[19] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("/%/%,&,");
      astring4[20] = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tI\tI*");
      astring4[21] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("{q\u001b\u0011{82");
      astring4[22] = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d]}=\u001d\u0014T\nJ\n");
      astring4[23] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("q{\u0011\u001bq28\f");
      astring4[24] = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u001d]T\u0014");
      astring4[25] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("q{q28,&,");
      astring4[26] = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d]\u001d\u0014T*");
      spr_u2019_ = astring4;
      astring4 = new String[8];
      flag1 = true;
      astring4[0] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("/%/%{\u0011\u001bq28\u0002\u0014\u001ef;1l/%");
      astring4[1] = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tI\tI]}=\u001d\u0014T$x8\n\u001d]JC\u0003\u001e6v6v6v6");
      astring4[2] = "yyyy-MM-dd";
      astring4[3] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u001ef;1l/%");
      astring4[4] = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tI\tI]}=");
      astring4[5] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("%/%/");
      astring4[6] = sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u001d=}]T\u0014");
      astring4[7] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("{q{82");
      spr_u2020_ = astring4;
      int i;
      astring4 = new String[(i = spr_u2020_.length) * 2];
      flag1 = true;
      spr_u00AE_ = astring4;
      astring4 = new String[i * 2];
      flag1 = true;
      spr_u00B6_ = astring4;
      astring4 = new String[i * 3];
      flag1 = true;
      spr_u2018_ = astring4;
      astring4 = new String[i * 5];
      flag1 = true;
      spr_u00A9_ = astring4;

      int j;
      for (int k = j = 0; k < i; k = j) {
         String s = spr_u2020_[j];
         Object[] astring = new Object[2];
         flag1 = true;
         astring[0] = s;
         astring[1] = 'Z';
         String s1 = sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(astring);
         astring = spr_u00B6_;
         int l = j * 2;
         String[] astring1 = new String[2];
         boolean flag2 = true;
         astring1[0] = s;
         astring1[1] = s.charAt(s.length() - 1) != 's' && s.charAt(s.length() - 1) != 'F' ? sprraia.spr_u201D_ : sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nJ\n");
         astring[l] = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring1);
         spr_u00B6_[j * 2 + 1] = s1;
         astring = spr_u00AE_;
         l = j * 2;
         Object[] aobject = new Object[2];
         flag2 = true;
         aobject[0] = s;
         aobject[1] = 'K';
         astring[l] = sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject);
         spr_u00AE_[j * 2 + 1] = s1;
         spr_u2018_[j * 3] = s;
         spr_u2018_[j * 3 + 1] = s1;
         astring = spr_u2018_;
         l = j * 3 + 2;
         String[] astring2 = new String[2];
         flag2 = true;
         astring2[0] = s;
         astring2[1] = sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */(",&,");
         astring[l] = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring2);
         spr_u00A9_[j * 5] = s;
         spr_u00A9_[j * 5 + 1] = s1;
         spr_u00A9_[j * 5 + 2] = spr_u00B6_[j];
         spr_u00A9_[j * 5 + 3] = spr_u00AE_[j];
         l = j * 5 + 4;
         String s2 = spr_u2018_[j];
         j++;
         spr_u00A9_[l] = s2;
      }

      String[] astring3 = new String[4];
      boolean flag = true;
      astring3[0] = "1";
      astring3[1] = "true";
      astring3[2] = "0";
      astring3[3] = "false";
      spr_u2031_ = new sprusca(astring3);
   }

   @sprwqa(spr_u2022__u201C_ = false)
   public static long spr_u222B__u21A1__uFEFF__u2014_/* $VF was: spr∫↡﻿— */(String s) {
      return sprhjha.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   public static String spr_u322E__u20DE__uFE3C__uFEFF__u2014_/* $VF was: spr㈮⃞︼﻿— */(String s) {
      return spr_u3027__uFE3C__uFEFF__u2014_/* $VF was: spr〧︼﻿— */(s, true);
   }

   public static sprgtja spr_u258C__u06E9__uFEFF__u2014_/* $VF was: spr▌۩﻿— */(String s, String[] astring) {
      return spr_u2544__u06E9__uFEFF__u2014_/* $VF was: spr╄۩﻿— */(s, astring, spr_u201D_);
   }

   public static String spr_u2550__u06E9__uFEFF__u2014_/* $VF was: spr═۩﻿— */(String s) {
      return spr_u2545__u06E9__uFEFF__u2014_/* $VF was: spr╅۩﻿— */(s, false);
   }

   public static String spr_u253B__u06E9__uFEFF__u2014_/* $VF was: spr┻۩﻿— */(boolean i) {
      return i ? "true" : "false";
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      return String.valueOf(i);
   }

   public static sprnuja spr_u2243__u21A1__uFEFF__u2014_/* $VF was: spr≃↡﻿— */(String s) {
      return spr_u2120__uFE3C__uFEFF__u2014_/* $VF was: spr℠︼﻿— */(s, spr_u2019_);
   }

   private static /* synthetic */ sprgtja spr_u2544__u06E9__uFEFF__u2014_(String arg0, String[] arg1, int arg2) {
        try {
            return sprgtja.spr_u2018__u2444__uFEFF__u2014_((String)arg0, (String[])arg1, (sprcta)sprmeja.spr_u2550__u232C__uFEFF__u2014_(), (int)arg2);
        }
        catch (sprawja sprawja2) {
            return sprgtja.spr_u2042_;
        }
    }

   private static /* synthetic */ String spr_u2545__u06E9__uFEFF__u2014_(String arg0, boolean arg1) {
        int n;
        if (arg0 == null || arg0.length() == 0) {
            return arg0;
        }
        sprghha sprghha2 = new sprghha();
        int n2 = arg0.length();
        int n3 = n = 0;
        while (n3 < n2) {
            char c = arg0.charAt(n);
            if (spruwga.spr_u257B__u06E9__uFEFF__u2014_(c, n == 0 && !arg1)) {
                Object[] objectArray = new Object[1];
                objectArray[0] = (int)c;
                sprghha2.spr_u2447__u21C7__uFEFF__u2014_(sprljn.spr_u2156__u201C_((String)"/H\u000b\u0000JhDM/"), objectArray);
            } else if (c == '_' && n + 6 < n2 && arg0.charAt(n + 1) == 'x' && arg0.charAt(n + 6) == '_') {
                sprghha2.spr_u253F__u2523_(sprhsd.spr_u2156__u201C_((String)"\t$flc\u001a\t"));
            } else {
                sprghha2.spr_u257D__u2523_(c);
            }
            n3 = ++n;
        }
        return sprghha2.toString();
    }

   private static java.lang.String spr_u2155__uFE3C__uFEFF__u2014_(java.lang.String arg0) {
      if (arg0 == null) {
         return (java.lang.String)(arg0);
      } else {
         int recoveredValue0 = ((java.lang.String)(arg0)).length();
         if (!(recoveredValue0 >= 6)) {
            return (java.lang.String)(arg0);
         }
         int recoveredValue1 = 65535;
         int recoveredValue16;
         tryExitrecoveredValue2: {
   try {
            java.lang.String recoveredValue3 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(1), (int)(4));
            com.spire.presentation.packages.sprvfja recoveredValue4 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
            int recoveredValue5 = com.spire.presentation.packages.sprmija.spr_u25A1__u215A_((java.lang.String)(recoveredValue3), (int)(515), (com.spire.presentation.packages.sprcta)(recoveredValue4));
            char recoveredValue6 = (char)(recoveredValue5);
            char recoveredValue7 = recoveredValue6;
            recoveredValue16 = (int)(recoveredValue7);
            break tryExitrecoveredValue2;
         } catch (com.spire.presentation.packages.sprcqq recoveredValue9) {
            java.lang.Object[] recoveredValue10 = new java.lang.Object[2];
            char recoveredValue11 = ((java.lang.String)(arg0)).charAt((int)(0));
            java.lang.Character recoveredValue12 = java.lang.Character.valueOf((char)(recoveredValue11));
            ((java.lang.Object[])(recoveredValue10))[0] = recoveredValue12;
            java.lang.String recoveredValue13 = com.spire.presentation.packages.sprraia.spr_u2545__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(1));
            java.lang.String recoveredValue14 = com.spire.presentation.packages.spruwga.spr_u2042__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue13));
            ((java.lang.Object[])(recoveredValue10))[1] = recoveredValue14;
            java.lang.String recoveredValue15 = com.spire.presentation.packages.sprraia.spr_u2531__u21C6__uFEFF__u2014_((java.lang.Object[])(recoveredValue10));
            return (java.lang.String)(recoveredValue15);
         }
         }
         int recoveredValue17 = ((java.lang.String)(arg0)).length();
         if (!(recoveredValue17 != 6)) {
            java.lang.String recoveredValue18 = com.spire.presentation.packages.sprmbka.spr_u00A9__u2447__uFEFF__u2014_((char)((char)(recoveredValue16)));
            return (java.lang.String)(recoveredValue18);
         }
         java.lang.Object[] recoveredValue19 = new java.lang.Object[2];
         java.lang.Character recoveredValue20 = java.lang.Character.valueOf((char)((char)(recoveredValue16)));
         ((java.lang.Object[])(recoveredValue19))[0] = recoveredValue20;
         java.lang.String recoveredValue21 = com.spire.presentation.packages.sprraia.spr_u2545__u222B__uFEFF__u2014_((java.lang.String)(arg0), (int)(6));
         java.lang.String recoveredValue22 = com.spire.presentation.packages.spruwga.spr_u2042__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue21));
         ((java.lang.Object[])(recoveredValue19))[1] = recoveredValue22;
         java.lang.String recoveredValue23 = com.spire.presentation.packages.sprraia.spr_u2531__u21C6__uFEFF__u2014_((java.lang.Object[])(recoveredValue19));
         return (java.lang.String)(recoveredValue23);
      }
   }


   public spruwga() {
      super();
      return;
   }
}
