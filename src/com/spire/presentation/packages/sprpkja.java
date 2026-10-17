package com.spire.presentation.packages;

public class sprpkja {
   private static final int spr_u2026_ = 3;
   public static byte[] spr_u203C_;
   private static final int spr_u201D_ = 57;
   private static final int spr_u2031_ = 4;

   public static double spr_u2530__u2444__uFEFF__u2014_/* $VF was: spr┰⑄﻿— */(Byte obyte) {
      return obyte.byteValue();
   }

   public static byte spr_u25A9__u2444__uFEFF__u2014_/* $VF was: spr▩⑄﻿— */(Double d0) {
      return spr_u21A0__u2440__uFEFF__u2014_/* $VF was: spr↠⑀﻿— */(spr_u2243__u2444__uFEFF__u2014_/* $VF was: spr≃⑄﻿— */(d0));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static sprgtja spr_u21C6__u2446__uFEFF__u2014_/* $VF was: spr⇆⑆﻿— */(Object object, sprcta sprcta) {
      if (object == null) {
         return sprgtja.spr_u2042_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
      }

      switch (sprhmja.spr_u2031_[spr_u233E__u2022_/* $VF was: spr⌾• */(object).ordinal()]) {
         case 1:

            return spr_u25A5__u233E__uFEFF__u2014_/* $VF was: spr▥⌾﻿— */((Boolean)object);
         case 2:
            return spr_u25A0__u2444__uFEFF__u2014_/* $VF was: spr■⑄﻿— */((Character)object);
         case 3:
            return spr_u2543__u2444__uFEFF__u2014_/* $VF was: spr╃⑄﻿— */((Byte)object);
         case 4:
            return spr_u251D__u2440__uFEFF__u2014_/* $VF was: spr┝⑀﻿— */((Short)object);
         case 5:
            return spr_u2536__u2446__uFEFF__u2014_/* $VF was: spr┶⑆﻿— */((Integer)object);
         case 6:
            return spr_u258D__u2444__uFEFF__u2014_/* $VF was: spr▍⑄﻿— */((Long)object);
         case 7:
            return spr_u2592__u233E__uFEFF__u2014_/* $VF was: spr▒⌾﻿— */((Float)object);
         case 8:
            return spr_u2528__u2444__uFEFF__u2014_/* $VF was: spr┨⑄﻿— */((Double)object);
         case 9:
            return spr_u00A7__u2446__uFEFF__u2014_/* $VF was: spr§⑆﻿— */((sprxrja)object);
         case 10:
            return spr_u224C__u2444__uFEFF__u2014_/* $VF was: spr≌⑄﻿— */((sprgtja)object);
         case 11:
            return spr_u322F__u20E0__u2023__uFEFF__u2014_/* $VF was: spr㈯⃠‣﻿— */((String)object);
         default:
            return ((sprdva)object).spr_u2122__u201D_/* $VF was: spr™” */(sprcta);
      }
   }

   public static long spr_u2326__u2444__uFEFF__u2014_/* $VF was: spr⌦⑄﻿— */(String s, int i) {
      if (s == null) {
         return 0L;
      }

      String[] astring1 = new String[1];
      boolean flag = true;
      astring1[0] = s;
      String[] astring = astring1;
      spr_u224B__u2444__uFEFF__u2014_/* $VF was: spr≋⑄﻿— */(astring, i);
      s = astring[0];

      try {
         return Long.parseLong(s, i);
      } catch (NumberFormatException numberformatexception) {
         if (i == 16) {
            try {
               return spryjha.spr_u215F__u2159_/* $VF was: spr⅟⅙ */(s, 515);
            } catch (RuntimeException runtimeexception) {
               throw new sprrpha(numberformatexception.getMessage());
            }
         } else if (i == 10) {
            try {
               return spryjha.spr_u251E__u2512_/* $VF was: spr┞┒ */(s);
            } catch (RuntimeException runtimeexception1) {
               throw new sprrpha(numberformatexception.getMessage());
            }
         } else {
            throw new sprrpha(numberformatexception.getMessage());
         }
      }
   }

   public static double spr_u252A__u2444__uFEFF__u2014_/* $VF was: spr┪⑄﻿— */(Long olong) {
      return olong.longValue();
   }

   public static double spr_u222D__u2446__uFEFF__u2014_/* $VF was: spr∭⑆﻿— */(Double d0) {
      return d0;
   }

   public static sprxrja spr_u2018__u2446__uFEFF__u2014_/* $VF was: spr‘⑆﻿— */(Long olong) {
      return sprxrja.spr_u257E__u2440__uFEFF__u2014_/* $VF was: spr╾⑀﻿— */(olong);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean spr_u2541__u2444__uFEFF__u2014_/* $VF was: spr╁⑄﻿— */(Object object, sprcta sprcta) {
      if (object == null) {
         return false;
      }

      switch (sprhmja.spr_u2031_[spr_u233E__u2022_/* $VF was: spr⌾• */(object).ordinal()]) {
         case 1:

            return spr_u2586__u2440__uFEFF__u2014_/* $VF was: spr▆⑀﻿— */((Boolean)object);
         case 2:
            return spr_u2514__u2446__uFEFF__u2014_/* $VF was: spr└⑆﻿— */((Character)object);
         case 3:
            return spr_u2516__u2446__uFEFF__u2014_/* $VF was: spr┖⑆﻿— */((Byte)object);
         case 4:
            return spr_u251E__u2446__uFEFF__u2014_/* $VF was: spr┞⑆﻿— */((Short)object);
         case 5:
            return spr_u2520__u2444__uFEFF__u2014_/* $VF was: spr┠⑄﻿— */((Integer)object);
         case 6:
            return spr_u00B6__u2444__uFEFF__u2014_/* $VF was: spr¶⑄﻿— */((Long)object);
         case 7:
            return spr_u2154__u233E__uFEFF__u2014_/* $VF was: spr⅔⌾﻿— */((Float)object);
         case 8:
            return spr_u25CF__u233E__uFEFF__u2014_/* $VF was: spr●⌾﻿— */((Double)object);
         case 9:
            return spr_uFEFF__u2014__u2446__uFEFF__u2014_/* $VF was: spr﻿—⑆﻿— */((sprxrja)object);
         case 10:
            return spr_u257E__u2444__uFEFF__u2014_/* $VF was: spr╾⑄﻿— */((sprgtja)object);
         case 11:
            return spr_u252B__u2446__uFEFF__u2014_/* $VF was: spr┫⑆﻿— */((String)object, sprcta);
         default:
            return ((sprdva)object).spr_u322F__u20E0__u2019_/* $VF was: spr㈯⃠’ */(sprcta);
      }
   }

   public static byte[] spr_u246B__u2444__uFEFF__u2014_/* $VF was: spr⑫⑄﻿— */(char[] achar, int i, int j) {
      return spr_u2550__u2444__uFEFF__u2014_/* $VF was: spr═⑄﻿— */(sprraia.spr_u3027__u21C6__uFEFF__u2014_/* $VF was: spr〧⇆﻿— */(achar, i, j));
   }

   public static String spr_u215B__u2444__uFEFF__u2014_/* $VF was: spr⅛⑄﻿— */(Byte obyte, sprcta sprcta) {
      return sprlyja.spr_u2534__u222E__uFEFF__u2014_/* $VF was: spr┴∮﻿— */(obyte, sprcta);
   }

   public static int spr_u2444__u2444__uFEFF__u2014_/* $VF was: spr⑄⑄﻿— */(Integer integer) {
      return integer;
   }

   public static String spr_u2504__u2444__uFEFF__u2014_/* $VF was: spr┄⑄﻿— */(Double d0) {
      return spr_u06E9__u2440__uFEFF__u2014_/* $VF was: spr۩⑀﻿— */(d0, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static Object spr_u2508__u2446__uFEFF__u2014_/* $VF was: spr┈⑆﻿— */(Object object, sprvfia sprvfia, sprcta sprcta) {
      if (object != null && sprvfia == null) {
         throw new sprkyja(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("EXHACEU^IYrNVR"));
      } else {
         return spr_u2528__u2446__uFEFF__u2014_/* $VF was: spr┨⑆﻿— */(object, sprvfia, sprcta, true);
      }
   }

   public static double spr_u2247__u2446__uFEFF__u2014_/* $VF was: spr≇⑆﻿— */(Boolean obool) {
      return obool ? 1 : 0;
   }

   public static byte spr_u222C__u2444__uFEFF__u2014_/* $VF was: spr∬⑄﻿— */(Byte obyte) {
      return obyte;
   }

   public static long spr_u3181__u2440__uFEFF__u2014_/* $VF was: sprㆁ⑀﻿— */(sprxrja sprxrja) {
      return spr_u2538__u2444__uFEFF__u2014_/* $VF was: spr┸⑄﻿— */(sprxrja.spr_u257D__u2440__uFEFF__u2014_/* $VF was: spr╽⑀﻿— */(sprxrja));
   }

   public static sprgtja spr_u2500__u2446__uFEFF__u2014_/* $VF was: spr─⑆﻿— */(String s, sprcta sprcta) {
      return s == null ? new sprgtja(0L) : sprgtja.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s, sprcta);
   }

   public static float spr_u2531__u2444__uFEFF__u2014_/* $VF was: spr┱⑄﻿— */(Byte obyte) {
      return obyte & 0xFF;
   }

   public static sprxrja spr_u253D__u2444__uFEFF__u2014_/* $VF was: spr┽⑄﻿— */(sprgtja sprgtja) {
      throw new sprkfja(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("oYPVJ^B\u0017EVUC\u0006QTXK\u0017\u0001sGCCcOZC\u0010\u0006CI\u0017\u0001sCTOZG[\u0001\u0019"));
   }

   public static byte spr_u2506__u2444__uFEFF__u2014_/* $VF was: spr┆⑄﻿— */(Long olong) {
      if (olong >= -128L && olong <= 127L) {
         return olong.byteValue();
      } else {
         throw new sprskia(
            sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001N;Z2\u000f N$\u000f2F#G2]w[8@wC6]0Jw@%\u000f#@8\u000f$B6C;\u000f1@%\u000f6\u000f$F0A2KwM.[2\u0001")
         );
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static long spr_u2510__u2444__uFEFF__u2014_/* $VF was: spr┐⑄﻿— */(Object object, sprcta sprcta) {
      if (object == null) {
         return 0L;
      }

      switch (sprhmja.spr_u2031_[spr_u233E__u2022_/* $VF was: spr⌾• */(object).ordinal()]) {
         case 1:

            return spr_u233B__u2440__uFEFF__u2014_/* $VF was: spr⌻⑀﻿— */((Boolean)object);
         case 2:
            return spr_u250A__u2446__uFEFF__u2014_/* $VF was: spr┊⑆﻿— */((Character)object);
         case 3:
            return spr_u251E__u2444__uFEFF__u2014_/* $VF was: spr┞⑄﻿— */((Byte)object);
         case 4:
            return spr_u06E9__u2446__uFEFF__u2014_/* $VF was: spr۩⑆﻿— */((Short)object);
         case 5:
            return spr_u2121__u233E__uFEFF__u2014_/* $VF was: spr℡⌾﻿— */((Integer)object);
         case 6:
            return spr_u252C__u2440__uFEFF__u2014_/* $VF was: spr┬⑀﻿— */((Long)object);
         case 7:
            return spr_u2447__u2444__uFEFF__u2014_/* $VF was: spr⑇⑄﻿— */((Float)object);
         case 8:
            return spr_u222B__u2444__uFEFF__u2014_/* $VF was: spr∫⑄﻿— */((Double)object);
         case 9:
            return spr_u2554__u2440__uFEFF__u2014_/* $VF was: spr╔⑀﻿— */((sprxrja)object);
         case 10:
            return spr_u258E__u2444__uFEFF__u2014_/* $VF was: spr▎⑄﻿— */((sprgtja)object);
         case 11:
            return spr_u2539__u2440__uFEFF__u2014_/* $VF was: spr┹⑀﻿— */((String)object, sprcta);
         default:
            return ((sprdva)object).spr_uFE34__u201C_/* $VF was: spr︴“ */(sprcta);
      }
   }

   public static byte spr_u253C__u2444__uFEFF__u2014_/* $VF was: spr┼⑄﻿— */(Character character) {
      if (character > 127) {
         throw new sprskia(
            sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "pVJBC\u0017QVU\u0017C^R_CE\u0006CIX\u0006[GEAR\u0006XT\u0017RXI\u0017UZG[J\u0017@XT\u0017G\u0017U^AYCS\u0006U_CC\u0019"
            )
         );
      } else {
         return (byte)character.charValue();
      }
   }

   public static short spr_u2019__u2446__uFEFF__u2014_/* $VF was: spr’⑆﻿— */(Byte obyte) {
      return (short)(obyte & 0xFF);
   }

   public static long spr_u25A9__u06E9__uFEFF__u2014_(java.lang.String arg0) {
      if (arg0 != null) {
         com.spire.presentation.packages.sprxrja recoveredValue0 = com.spire.presentation.packages.sprxrja.spr_u251E__u2512_((java.lang.String)(arg0));
         com.spire.presentation.packages.sprxrja recoveredValue1 = recoveredValue0;
         com.spire.presentation.packages.sprxrja recoveredValue2 = com.spire.presentation.packages.sprxrja.spr_u2525__u2440__uFEFF__u2014_((long)(9223372036854775807L));
         int recoveredValue3 = com.spire.presentation.packages.sprxrja.spr_u2020__u2444__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue0), (com.spire.presentation.packages.sprxrja)(recoveredValue2));
         if (recoveredValue3 > 0) {
            com.spire.presentation.packages.sprskia recoveredValue5 = new com.spire.presentation.packages.sprskia();
            throw recoveredValue5;
         } else {
            com.spire.presentation.packages.sprxrja recoveredValue6 = com.spire.presentation.packages.sprxrja.spr_u2525__u2440__uFEFF__u2014_((long)(-9223372036854775808L));
            int recoveredValue7 = com.spire.presentation.packages.sprxrja.spr_u2020__u2444__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue1), (com.spire.presentation.packages.sprxrja)(recoveredValue6));
            if (recoveredValue7 >= 0) {
               com.spire.presentation.packages.sprvfja recoveredValue8 = com.spire.presentation.packages.sprvfja.spr_u25A9__u2528_();
               long recoveredValue9 = com.spire.presentation.packages.sprpkja.spr_u2539__u2440__uFEFF__u2014_((java.lang.String)(arg0), (com.spire.presentation.packages.sprcta)(recoveredValue8));
               return (long)(recoveredValue9);
            } else {
               com.spire.presentation.packages.sprskia recoveredValue11 = new com.spire.presentation.packages.sprskia();
               throw recoveredValue11;
            }
         }
      } else {
         return (long)(0L);
      }
   }

   public static byte spr_u322E__u20DE__u2444__uFEFF__u2014_/* $VF was: spr㈮⃞⑄﻿— */(Byte obyte) {
      if ((obyte & 255) > 127) {
         throw new sprskia(
            sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001N;Z2\u000f N$\u000f2F#G2]w[8@wC6]0Jw@%\u000f#@8\u000f$B6C;\u000f1@%\u000f6\u000f$F0A2KwM.[2\u0001")
         );
      } else {
         return obyte;
      }
   }

   public static long spr_u2328__u2444__uFEFF__u2014_/* $VF was: spr⌨⑄﻿— */(Float f) {
      return spr_u215F__u2444__uFEFF__u2014_/* $VF was: spr⅟⑄﻿— */((double)f.floatValue());
   }

   public static short spr_u2502__u2440__uFEFF__u2014_/* $VF was: spr│⑀﻿— */(sprxrja sprxrja) {
      return spr_u2247__u2440__uFEFF__u2014_/* $VF was: spr≇⑀﻿— */(spr_u258B__u233E__uFEFF__u2014_/* $VF was: spr▋⌾﻿— */(sprxrja));
   }

   public static byte spr_u2510__u2446__uFEFF__u2014_/* $VF was: spr┐⑆﻿— */(Byte obyte) {
      if (obyte < 0) {
         throw new sprskia(
            sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "aG[SR\u0006@GD\u0006ROCNRT\u0017RXI\u0017JVTPC\u0017IE\u0006CIX\u0006DKVJ[\u0006QIE\u0006VH\u0017SYU^AYCS\u0006U_CC\u0019"
            )
         );
      } else {
         return obyte;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte spr_u250C__u2444__uFEFF__u2014_/* $VF was: spr┌⑄﻿— */(Object object, sprcta sprcta) {
      if (object == null) {
         return 0;
      }

      switch (sprhmja.spr_u2031_[spr_u233E__u2022_/* $VF was: spr⌾• */(object).ordinal()]) {
         case 1:

            return spr_u2526__u2446__uFEFF__u2014_/* $VF was: spr┦⑆﻿— */((Boolean)object);
         case 2:
            return spr_u2582__u2444__uFEFF__u2014_/* $VF was: spr▂⑄﻿— */((Character)object);
         case 3:
            return spr_u250C__u2446__uFEFF__u2014_/* $VF was: spr┌⑆﻿— */((Byte)object);
         case 4:
            return spr_u2122__u2440__uFEFF__u2014_/* $VF was: spr™⑀﻿— */((Short)object);
         case 5:
            return spr_u250E__u2444__uFEFF__u2014_/* $VF was: spr┎⑄﻿— */((Integer)object);
         case 6:
            return spr_u201C__u2446__uFEFF__u2014_/* $VF was: spr“⑆﻿— */((Long)object);
         case 7:
            return spr_u322E__u20DE__u2440__uFEFF__u2014_/* $VF was: spr㈮⃞⑀﻿— */((Float)object);
         case 8:
            return spr_u25A2__u2444__uFEFF__u2014_/* $VF was: spr▢⑄﻿— */((Double)object);
         case 9:
            return spr_u253C__u2440__uFEFF__u2014_/* $VF was: spr┼⑀﻿— */((sprxrja)object);
         case 10:
            return spr_u253F__u2444__uFEFF__u2014_/* $VF was: spr┿⑄﻿— */((sprgtja)object);
         case 11:
            return spr_u25A6__u2440__uFEFF__u2014_/* $VF was: spr▦⑀﻿— */((String)object, sprcta);
         default:
            return ((sprdva)object).spr_u215B__u201C_/* $VF was: spr⅛“ */(sprcta);
      }
   }

   public static sprgtja spr_u258D__u2444__uFEFF__u2014_/* $VF was: spr▍⑄﻿— */(Long olong) {
      throw new sprkfja(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("f9Y6C>KwL6\\#\u000f1]8Bw\b\u001b@9Hp\u000f#@w\b\u0013N#J\u0003F:Jp\u0001"));
   }

   public static sprxrja spr_u25CD__u2444__uFEFF__u2014_/* $VF was: spr◍⑄﻿— */(Byte obyte) {
      return sprxrja.spr_u2031__u2440__uFEFF__u2014_/* $VF was: spr‱⑀﻿— */(obyte);
   }

   public static String spr_u2030__u2446__uFEFF__u2014_/* $VF was: spr‰⑆﻿— */(Boolean obool) {
      return sprrwja.spr_u2159__u215F_/* $VF was: spr⅙⅟ */(obool);
   }

   public static int spr_uFE34__u2446__uFEFF__u2014_/* $VF was: spr︴⑆﻿— */(String s, int i) {
      if (s == null) {
         return 0;
      }

      String[] astring1 = new String[1];
      boolean flag = true;
      astring1[0] = s;
      String[] astring = astring1;
      spr_u224B__u2444__uFEFF__u2014_/* $VF was: spr≋⑄﻿— */(astring, i);
      s = astring[0];

      try {
         return i == 16 ? sprmija.spr_u215F__u2159_/* $VF was: spr⅟⅙ */(s, 515) : spr_u2242__u2444__uFEFF__u2014_/* $VF was: spr≂⑄﻿— */(s, i);
      } catch (NumberFormatException numberformatexception) {
         throw new sprrpha(numberformatexception.getMessage());
      }
   }

   public static String spr_u2579__u21C7__uFEFF__u2014_/* $VF was: spr╹⇇﻿— */(int i, int j) {
      if (j != 2 && j != 8 && j != 10 && j != 16) {
         throw new sprquha(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("~HAG[OS\u0006uGDC\u0019"));
      }

      String s = Integer.toString(i, j);
      if (j != 10 && s.startsWith("-")) {
         s = s.substring(1);
      }

      return s;
   }

   public static int spr_u2446__u2446__uFEFF__u2014_/* $VF was: spr⑆⑆﻿— */(Byte obyte) {
      return obyte;
   }

   public static sprgtja spr_u2528__u2444__uFEFF__u2014_/* $VF was: spr┨⑄﻿— */(Double d0) {
      throw new sprkfja(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("f9Y6C>KwL6\\#\u000f1]8Bw\b\u0013@\"M;Jp\u000f#@w\b\u0013N#J\u0003F:Jp\u0001"));
   }

   public static double spr_u222B__u2446__uFEFF__u2014_/* $VF was: spr∫⑆﻿— */(Integer integer) {
      return integer.intValue();
   }

   public static byte spr_u201C__u2446__uFEFF__u2014_/* $VF was: spr“⑆﻿— */(Long olong) {
      if (olong >= 0L && olong <= 255L) {
         return (byte)(olong & 255L);
      } else {
         throw new sprskia(
            sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "aG[SR\u0006@GD\u0006ROCNRT\u0017RXI\u0017JVTPC\u0017IE\u0006CIX\u0006DKVJ[\u0006QIE\u0006VH\u0017SYU^AYCS\u0006U_CC\u0019"
            )
         );
      }
   }

   public static int spr_u252F__u2444__uFEFF__u2014_/* $VF was: spr┯⑄﻿— */(Long olong, boolean i) {
      Long olong1;
      if (olong >= -2147483648L && olong <= 2147483647L) {
         olong1 = olong;
      } else {
         if (!i) {
            throw new sprskia(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("y6C\"JwX6\\wJ>[?J%\u000f#@8\u000f;N%H2\u000f8]w[8@w\\:N;CwI8]wN9\u000f\u001eA#\u001ce\u0001"));
         }

         olong1 = olong % 2147483647L;
      }

      return olong1.intValue();
   }

   public static sprxrja spr_u246B__u2446__uFEFF__u2014_/* $VF was: spr⑫⑆﻿— */(Byte obyte) {
      return sprxrja.spr_u2158__u2440__uFEFF__u2014_/* $VF was: spr⅘⑀﻿— */(obyte);
   }

   public static String spr_u2554__u2444__uFEFF__u2014_/* $VF was: spr╔⑄﻿— */(Integer integer) {
      return spr_u2449__u2446__uFEFF__u2014_/* $VF was: spr⑉⑆﻿— */(integer, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static int spr_u2020__u2446__uFEFF__u2014_/* $VF was: spr†⑆﻿— */(Float f) {
      return spr_u00A9__u2444__uFEFF__u2014_/* $VF was: spr©⑄﻿— */((double)f.floatValue());
   }

   public static int spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(String s) {
      return spr_u2521__u2446__uFEFF__u2014_/* $VF was: spr┡⑆﻿— */(s, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static byte spr_u232C__u2019_/* $VF was: spr⌬’ */(Object object) {
      return spr_u21C7__u2446__uFEFF__u2014_/* $VF was: spr⇇⑆﻿— */(object, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static long spr_u233B__u2444__uFEFF__u2014_/* $VF was: spr⌻⑄﻿— */(String s, sprcta sprcta) {
      return s == null ? 0L : sprhjha.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprcta);
   }

   public static int spr_u251C__u2444__uFEFF__u2014_/* $VF was: spr├⑄﻿— */(sprgtja sprgtja) {
      throw new sprkfja(
         sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("~HAG[OS\u0006TGDR\u0017@EIZ\u0006\u0010bVRRr^KR\u0001\u0017RX\u0006\u0010s~HC\u0017\u0001\u0001\u0019")
      );
   }

   public static double spr_u21C6__u2444__uFEFF__u2014_/* $VF was: spr⇆⑄﻿— */(Float f) {
      return f.floatValue();
   }

   public static String spr_u21A0__u2446__uFEFF__u2014_/* $VF was: spr↠⑆﻿— */(Byte obyte, sprcta sprcta) {
      return sprmkia.spr_u2534__u222E__uFEFF__u2014_/* $VF was: spr┴∮﻿— */(obyte, sprcta);
   }

   public static short spr_u25D1__u2444__uFEFF__u2014_/* $VF was: spr◑⑄﻿— */(Long olong) {
      if (spryjha.spr_u232E__u21AE__uFEFF__u2014_/* $VF was: spr⌮↮﻿— */(olong, 32767L) > 0) {
         throw new sprskia(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("y6C\"JwX6\\wJ>[?J%\u000f#@8\u000f;N%H2\u000f8]w[8@w\\:N;CwI8]wN9\u000f\u001eA#\u001ea\u0001"));
      } else {
         return olong.shortValue();
      }
   }

   public static long spr_u2578__u2444__uFEFF__u2014_/* $VF was: spr╸⑄﻿— */(String s, int i) {
      if (s == null) {
         return 0L;
      }

      String[] astring1 = new String[1];
      boolean flag = true;
      astring1[0] = s;
      String[] astring = astring1;
      spr_u224B__u2444__uFEFF__u2014_/* $VF was: spr≋⑄﻿— */(astring, i);
      s = astring[0];

      try {
         return Long.parseLong(s, i);
      } catch (NumberFormatException numberformatexception) {
         if (s.equals(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0007\u0016\u0007\u0016\u0007\u0016\u0007\u0016\u0007\u0016\u0007\u0016\u0007\u0016\u0007"))
            && i == 16) {
            return Long.MIN_VALUE;
         } else {
            throw new sprrpha(numberformatexception.getMessage());
         }
      }
   }

   public static byte spr_u2582__u2444__uFEFF__u2014_/* $VF was: spr▂⑄﻿— */(Character character) {
      if (character > 255) {
         throw new sprskia(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("y6C\"JwX6\\wJ>[?J%\u000f#@8\u000f;N%H2\u000f8]w[8@w\\:N;CwI8]wN9\u000f\"A$F0A2KwM.[2\u0001"));
      } else {
         return (byte)(character & 0xFF);
      }
   }

   public static String spr_uFE3C__u2021_/* $VF was: spr︼‡ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprkyja(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("^HvTEGN"));
      }

      if (i >= 0 && j >= 0) {
         if (i > abyte.length - j) {
            throw new sprawja(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("IQ@DCC\u0006\u001c\u0006[CYACN\u0017\u0018\u0017GETV_\u0019jRHPR_"));
         }

         byte[] abyte1 = spr_u232E__u222C__uFEFF__u2014_/* $VF was: spr⌮∬﻿— */(abyte, i, j);
         return sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte1);
      } else {
         throw new sprawja(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("8I1\\2[w\u0013w\u001fwS+\u000f;J9H#Gw\u0013w\u001f"));
      }
   }

   public static StringBuilder spr_u2157__u2444__uFEFF__u2014_/* $VF was: spr⅗⑄﻿— */(byte[] abyte, int i, int j) {
      StringBuilder stringbuilder = new StringBuilder();
      int k = j / 57;
      int l = j % 57;

      int i1;
      for (int j1 = i1 = 0; j1 < k; j1 = ++i1) {
         byte[] abyte1 = spr_u232E__u222C__uFEFF__u2014_/* $VF was: spr⌮∬﻿— */(abyte, i, 57);
         stringbuilder.append(sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte1));
         i += 57;
         stringbuilder.append("\r\n");
      }

      if (l == 0) {
         i1 = sprbcja.spr_u2026_.length();
         stringbuilder.delete(stringbuilder.length() - i1, stringbuilder.length());
         return stringbuilder;
      } else {
         byte[] abyte2 = spr_u232E__u222C__uFEFF__u2014_/* $VF was: spr⌮∬﻿— */(abyte, i, l);
         stringbuilder.append(sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte2));
         return stringbuilder;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static sprxrja spr_u2519__u2446__uFEFF__u2014_/* $VF was: spr┙⑆﻿— */(Object object, sprcta sprcta) {
      if (object == null) {
         return sprxrja.spr_u00A7_;
      }

      switch (sprhmja.spr_u2031_[spr_u233E__u2022_/* $VF was: spr⌾• */(object).ordinal()]) {
         case 1:

            return spr_u2529__u2444__uFEFF__u2014_/* $VF was: spr┩⑄﻿— */((Boolean)object);
         case 2:
            return spr_u251C__u2446__uFEFF__u2014_/* $VF was: spr├⑆﻿— */((Character)object);
         case 3:
            return spr_u246B__u2446__uFEFF__u2014_/* $VF was: spr⑫⑆﻿— */((Byte)object);
         case 4:
            return spr_u2529__u2446__uFEFF__u2014_/* $VF was: spr┩⑆﻿— */((Short)object);
         case 5:
            return spr_u3180__u233E__uFEFF__u2014_/* $VF was: sprㆀ⌾﻿— */((Integer)object);
         case 6:
            return spr_u2018__u2446__uFEFF__u2014_/* $VF was: spr‘⑆﻿— */((Long)object);
         case 7:
            return spr_u2508__u2444__uFEFF__u2014_/* $VF was: spr┈⑄﻿— */((Float)object);
         case 8:
            return spr_u2503__u2446__uFEFF__u2014_/* $VF was: spr┃⑆﻿— */((Double)object);
         case 9:
            return spr_u21AE__u2440__uFEFF__u2014_/* $VF was: spr↮⑀﻿— */((sprxrja)object);
         case 10:
            return spr_u253D__u2444__uFEFF__u2014_/* $VF was: spr┽⑄﻿— */((sprgtja)object);
         case 11:
            return spr_u2515__u2440__uFEFF__u2014_/* $VF was: spr┕⑀﻿— */((String)object, sprcta);
         default:
            return ((sprdva)object).spr_u2528__u201C_/* $VF was: spr┨“ */(sprcta);
      }
   }

   public static byte spr_u252D__u2444__uFEFF__u2014_/* $VF was: spr┭⑄﻿— */(String s, int i) {
      if (s == null) {
         return 0;
      }

      String[] astring1 = new String[1];
      boolean flag = true;
      astring1[0] = s;
      String[] astring = astring1;
      spr_u224B__u2444__uFEFF__u2014_/* $VF was: spr≋⑄﻿— */(astring, i);
      s = astring[0];

      int j;
      try {
         j = Integer.parseInt(s, i);
      } catch (NumberFormatException numberformatexception) {
         throw new sprrpha(numberformatexception.getMessage());
      }

      if (i != 10 && j <= 255 || j >= -128 && j <= 127) {
         return (byte)j;
      } else {
         throw new sprskia(
            sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001N;Z2\u000f N$\u000f2F#G2]w[8@wC6]0Jw@%\u000f#@8\u000f$B6C;\u000f1@%\u000f6\u000f$F0A2KwM.[2\u0001")
         );
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static long spr_u232E__u2444__uFEFF__u2014_/* $VF was: spr⌮⑄﻿— */(Object object, sprcta sprcta) {
      if (object == null) {
         return 0L;
      }

      switch (sprhmja.spr_u2031_[spr_u233E__u2022_/* $VF was: spr⌾• */(object).ordinal()]) {
         case 1:

            return spr_u233C__u2444__uFEFF__u2014_/* $VF was: spr⌼⑄﻿— */((Boolean)object);
         case 2:
            return spr_u2518__u2446__uFEFF__u2014_/* $VF was: spr┘⑆﻿— */((Character)object);
         case 3:
            return spr_u00AC__u2446__uFEFF__u2014_/* $VF was: spr¬⑆﻿— */((Byte)object);
         case 4:
            return spr_u2505__u2444__uFEFF__u2014_/* $VF was: spr┅⑄﻿— */((Short)object);
         case 5:
            return spr_u2555__u2444__uFEFF__u2014_/* $VF was: spr╕⑄﻿— */((Integer)object);
         case 6:
            return spr_u2022__u2446__uFEFF__u2014_/* $VF was: spr•⑆﻿— */((Long)object);
         case 7:
            return spr_u250D__u2446__uFEFF__u2014_/* $VF was: spr┍⑆﻿— */((Float)object);
         case 8:
            return spr_u2538__u2444__uFEFF__u2014_/* $VF was: spr┸⑄﻿— */((Double)object);
         case 9:
            return spr_u3181__u2440__uFEFF__u2014_/* $VF was: sprㆁ⑀﻿— */((sprxrja)object);
         case 10:
            return spr_u2538__u2440__uFEFF__u2014_/* $VF was: spr┸⑀﻿— */((sprgtja)object);
         case 11:
            return spr_u233B__u2444__uFEFF__u2014_/* $VF was: spr⌻⑄﻿— */((String)object, sprcta);
         default:
            return ((sprdva)object).spr_u215D__u2019_/* $VF was: spr⅝’ */(sprcta);
      }
   }

   public static long spr_u00A9__u2446__uFEFF__u2014_/* $VF was: spr©⑆﻿— */(Integer integer) {
      if (integer < 0) {
         throw new sprskia();
      } else {
         return spr_u2121__u233E__uFEFF__u2014_/* $VF was: spr℡⌾﻿— */(integer);
      }
   }

   public static long spr_u222B__u2444__uFEFF__u2014_/* $VF was: spr∫⑄﻿— */(Double d0) {
      if (!(d0 > 9.223372E18F) && !(d0 < -9.223372E18F)) {
         return Double.valueOf(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d0)).longValue();
      } else {
         throw new sprskia();
      }
   }

   public static long spr_u222F__u2440__uFEFF__u2014_/* $VF was: spr∯⑀﻿— */(sprxrja sprxrja) {
      if (sprxrja.spr_u2020__u2444__uFEFF__u2014_/* $VF was: spr†⑄﻿— */(sprxrja, sprxrja.spr_u00A7_) < 0) {
         throw new sprskia();
      } else {
         return spr_u2554__u2440__uFEFF__u2014_/* $VF was: spr╔⑀﻿— */(sprxrja) & -1L;
      }
   }

   public static String spr_u25A4__u2444__uFEFF__u2014_/* $VF was: spr▤⑄﻿— */(Short oshort) {
      return spr_u244A__u2446__uFEFF__u2014_/* $VF was: spr⑊⑆﻿— */(oshort, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static long spr_u232B__u2444__uFEFF__u2014_/* $VF was: spr⌫⑄﻿— */(Short oshort) {
      if (oshort < 0) {
         throw new sprskia();
      } else {
         return spr_u06E9__u2446__uFEFF__u2014_/* $VF was: spr۩⑆﻿— */(oshort);
      }
   }

   public static char spr_u250A__u2444__uFEFF__u2014_/* $VF was: spr┊⑄﻿— */(Boolean obool) {
      throw new sprkfja(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("oYPVJ^B\u0017EVUC\u0006QTXK\u0017\u0001uIXJRGY\u0001\u0017RX\u0006\u0010e_GE\u0001\u0019"));
   }

   public static byte spr_u250C__u2446__uFEFF__u2014_/* $VF was: spr┌⑆﻿— */(Byte obyte) {
      return obyte;
   }

   public static long spr_u2022__u2446__uFEFF__u2014_/* $VF was: spr•⑆﻿— */(Long olong) {
      if (olong >= 0L && olong <= 4294967295L) {
         return olong;
      } else {
         throw new sprskia(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("y6C\"JwX6\\wJ>[?J%\u000f#@8\u000f;N%H2\u000f8]w[8@w\\:N;CwI8]wNwz\u001eA#\u001ce\u0001"));
      }
   }

   public static long spr_u2556__u2444__uFEFF__u2014_/* $VF was: spr╖⑄﻿— */(Byte obyte) {
      if (obyte < 0) {
         throw new sprskia();
      } else {
         return spr_u251E__u2444__uFEFF__u2014_/* $VF was: spr┞⑄﻿— */(obyte);
      }
   }

   public static long spr_u2538__u2444__uFEFF__u2014_/* $VF was: spr┸⑄﻿— */(Double d0) {
      if (d0 >= -0.5 && d0 < 4.2949672955E9) {
         long i = d0.longValue();
         double d1;
         if ((d1 = d0 - (i & 4294967295L)) > 0.5 || d1 == 0.5 && (i & 4294967295L & 1L) != 0L) {
            i++;
         }

         return i;
      } else {
         throw new sprskia(
            sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "aG[SR\u0006@GD\u0006ROCNRT\u0017RXI\u0017JVTPC\u0017IE\u0006CIX\u0006DKVJ[\u0006QIE\u0006V\u0006boYR\u0004\u0014\u0019"
            )
         );
      }
   }

   public static long spr_u215E__u2444__uFEFF__u2014_/* $VF was: spr⅞⑄﻿— */(Byte obyte) {
      if (obyte < 0) {
         throw new sprskia(
            sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "aG[SR\u0006@GD\u0006ROCNRT\u0017RXI\u0017JVTPC\u0017IE\u0006CIX\u0006DKVJ[\u0006QIE\u0006V\u0006boYR\u0004\u0014\u0019"
            )
         );
      } else {
         return obyte.byteValue();
      }
   }

   public static Object spr_u233A__u2444__uFEFF__u2014_/* $VF was: spr⌺⑄﻿— */(Object object, int i, sprcta sprcta) {
      sprvfia sprvfia = spr_u3020__u222E__uFEFF__u2014_/* $VF was: spr〠∮﻿— */(i);
      return spr_u2528__u2446__uFEFF__u2014_/* $VF was: spr┨⑆﻿— */(object, sprvfia, sprcta, true);
   }

   public static long spr_u322F__u20E0__u2444__uFEFF__u2014_/* $VF was: spr㈯⃠⑄﻿— */(Character character) {
      return spr_u250A__u2446__uFEFF__u2014_/* $VF was: spr┊⑆﻿— */(character);
   }

   public static float spr_u2520__u2446__uFEFF__u2014_/* $VF was: spr┠⑆﻿— */(Double d0) {
      return d0.floatValue();
   }

   public static String spr_u00B6__u2446__uFEFF__u2014_/* $VF was: spr¶⑆﻿— */(long i, int j) {
      if (j != 2 && j != 8 && j != 10 && j != 16) {
         throw new sprquha(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("f9Y6C>Kwm6\\2\u0001"));
      }

      String s = Long.toString(i, j);
      if (j != 10 && s.startsWith("-")) {
         s = s.substring(1);
      }

      return s;
   }

   public static long spr_u2532__u2446__uFEFF__u2014_/* $VF was: spr┲⑆﻿— */(Boolean obool) {
      return spr_u233B__u2440__uFEFF__u2014_/* $VF was: spr⌻⑀﻿— */(obool);
   }

   public static int spr_u2527__u2446__uFEFF__u2014_/* $VF was: spr┧⑆﻿— */(Byte obyte) {
      return obyte & 0xFF;
   }

   public static long spr_u201C__u201D_/* $VF was: spr“” */(Object object) {
      return spr_u2532__u2444__uFEFF__u2014_/* $VF was: spr┲⑄﻿— */(object, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static boolean spr_u2520__u2444__uFEFF__u2014_/* $VF was: spr┠⑄﻿— */(Integer integer) {
      return integer != 0;
   }

   public static sprgtja spr_u2556__u2019_/* $VF was: spr╖’ */(Object object) {
      return spr_u21C6__u2446__uFEFF__u2014_/* $VF was: spr⇆⑆﻿— */(object, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static int spr_u2109__u2444__uFEFF__u2014_/* $VF was: spr℉⑄﻿— */(byte[] abyte, int i, int j, char[] achar, int k, int l) {
      throw new sprrdia();
   }

   public static byte[] spr_u2550__u2444__uFEFF__u2014_/* $VF was: spr═⑄﻿— */(String s) throws sprrpha {
      byte[] abyte;
      if ((abyte = spredga.spr_u250A__u201D_/* $VF was: spr┊” */(s)) == null) {
         throw new sprrpha(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("r_C\u0017UCT^HP\u0006TIYRVOYU\u0017OYPVJ^B\u0017E_GEGTRRTD"));
      } else {
         return abyte;
      }
   }

   public static String spr_u222E__u2444__uFEFF__u2014_/* $VF was: spr∮⑄﻿— */(byte[] abyte, int i) {
      if (abyte == null) {
         throw new sprkyja(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("F9n%]6V"));
      } else {
         return spr_u2507__u2444__uFEFF__u2014_/* $VF was: spr┇⑄﻿— */(abyte, 0, abyte.length, i);
      }
   }

   public static sprxrja spr_u2508__u2444__uFEFF__u2014_/* $VF was: spr┈⑄﻿— */(Float f) {
      return sprxrja.spr_u258F__u233E__uFEFF__u2014_/* $VF was: spr▏⌾﻿— */(f);
   }

   public static String spr_u251D__u2021_/* $VF was: spr┝‡ */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("^HvTEGN"));
      } else {
         return spr_uFE3C__u2021_/* $VF was: spr︼‡ */(abyte, 0, abyte.length);
      }
   }

   public static long spr_u2555__u2444__uFEFF__u2014_/* $VF was: spr╕⑄﻿— */(Integer integer) {
      if (integer < 0) {
         throw new sprskia(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("y6C\"JwX6\\wJ>[?J%\u000f#@8\u000f;N%H2\u000f8]w[8@w\\:N;CwI8]wNwz\u001eA#\u001ce\u0001"));
      } else {
         return integer.intValue();
      }
   }

   public static String spr_u203C__u2446__uFEFF__u2014_/* $VF was: spr‼⑆﻿— */(sprxrja sprxrja, sprcta sprcta) {
      return sprxrja.spr_u21A1__u00A7_/* $VF was: spr↡§ */(null, sprcta);
   }

   public static String spr_u21A1__u00A7_/* $VF was: spr↡§ */(String s, sprcta sprcta) {
      return s;
   }

   public static double spr_u2120__u2530_/* $VF was: spr℠┰ */(String s) {
      return s == null ? 0.0 : sprssja.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static double spr_u2476__u2446__uFEFF__u2014_/* $VF was: spr⑶⑆﻿— */(String s, sprcta sprcta) {
      return s == null ? 0.0 : sprssja.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 231, sprcta);
   }

   public static long spr_u250F__u2446__uFEFF__u2014_/* $VF was: spr┏⑆﻿— */(Byte obyte) {
      return obyte.byteValue();
   }

   public static byte spr_u257A__u2444__uFEFF__u2014_/* $VF was: spr╺⑄﻿— */(String s, int i) {
      if (s == null) {
         return 0;
      }

      String[] astring1 = new String[1];
      boolean flag = true;
      astring1[0] = s;
      String[] astring = astring1;
      spr_u224B__u2444__uFEFF__u2014_/* $VF was: spr≋⑄﻿— */(astring, i);
      s = astring[0];

      int j;
      try {
         j = spr_u2242__u2444__uFEFF__u2014_/* $VF was: spr≂⑄﻿— */(s, i);
      } catch (NumberFormatException numberformatexception) {
         throw new sprrpha(numberformatexception.getMessage());
      }

      if (j >= 0 && j <= 255) {
         return (byte)j;
      } else {
         throw new sprskia(
            sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "aG[SR\u0006@GD\u0006ROCNRT\u0017RXI\u0017JVTPC\u0017IE\u0006CIX\u0006DKVJ[\u0006QIE\u0006VH\u0017SYU^AYCS\u0006U_CC\u0019"
            )
         );
      }
   }

   public static long spr_u233C__u2444__uFEFF__u2014_/* $VF was: spr⌼⑄﻿— */(Boolean obool) {
      return obool ? 1L : 0L;
   }

   public static sprgtja spr_u224C__u2444__uFEFF__u2014_/* $VF was: spr≌⑄﻿— */(sprgtja sprgtja) {
      return sprgtja;
   }

   public static byte spr_u3020__uFE3C__uFEFF__u2014_/* $VF was: spr〠︼﻿— */(String s) {
      return s == null ? 0 : spr_u2026__u2446__uFEFF__u2014_/* $VF was: spr…⑆﻿— */(s, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static long spr_u215F__u2444__uFEFF__u2014_/* $VF was: spr⅟⑄﻿— */(Double d0) {
      if (d0 < 0.0) {
         throw new sprskia();
      } else {
         return spr_u222B__u2444__uFEFF__u2014_/* $VF was: spr∫⑄﻿— */(d0);
      }
   }

   public static double spr_u2525__u2444__uFEFF__u2014_/* $VF was: spr┥⑄﻿— */(Character character) {
      throw new sprkfja(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eA!N;F3\u000f4N$[wI%@:\u000fpl?N%N4[2]p\u000f#@w\b\u0013@\"M;Jp\u0001"));
   }

   public static char spr_u2546__u2444__uFEFF__u2014_/* $VF was: spr╆⑄﻿— */(Float f) {
      throw new sprkfja(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("oYPVJ^B\u0017EVUC\u0006QTXK\u0017\u0001qJXGC\u0001\u0017RX\u0006\u0010e_GE\u0001\u0019"));
   }

   public static sprgtja spr_u2543__u2444__uFEFF__u2014_/* $VF was: spr╃⑄﻿— */(Byte obyte) {
      throw new sprkfja(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("f9Y6C>KwL6\\#\u000f1]8Bw\b\u0015V#Jp\u000f#@w\b\u0013N#J\u0003F:Jp\u0001"));
   }

   public static String spr_u2449__u2446__uFEFF__u2014_/* $VF was: spr⑉⑆﻿— */(Integer integer, sprcta sprcta) {
      return sprmija.spr_u2525__u21C7__uFEFF__u2014_/* $VF was: spr┥⇇﻿— */(integer, sprcta);
   }

   public static short spr_u2339__u2446__uFEFF__u2014_/* $VF was: spr⌹⑆﻿— */(Short oshort) {
      return oshort;
   }

   public static String spr_u2516__u2444__uFEFF__u2014_/* $VF was: spr┖⑄﻿— */(sprxrja sprxrja) {
      return spr_u203C__u2446__uFEFF__u2014_/* $VF was: spr‼⑆﻿— */(sprxrja, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static short spr_u2515__u2444__uFEFF__u2014_/* $VF was: spr┕⑄﻿— */(Float f) {
      return spr_u251F__u2446__uFEFF__u2014_/* $VF was: spr┟⑆﻿— */((double)f.floatValue());
   }

   public static String spr_u2507__u2444__uFEFF__u2014_/* $VF was: spr┇⑄﻿— */(byte[] abyte, int i, int j, int k) {
      if (abyte == null) {
         throw new sprkyja(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("^HvTEGN"));
      }

      if (i >= 0 && j >= 0) {
         if (i > abyte.length - j) {
            throw new sprawja(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("IQ@DCC\u0006\u001c\u0006[CYACN\u0017\u0018\u0017GETV_\u0019jRHPR_"));
         } else if (j == 0) {
            return sprraia.spr_u201D_;
         } else {
            return k == 1
               ? spr_u2157__u2444__uFEFF__u2014_/* $VF was: spr⅗⑄﻿— */(abyte, i, j).toString()
               : sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(spr_u232E__u222C__uFEFF__u2014_/* $VF was: spr⌮∬﻿— */(abyte, i, j));
         }
      } else {
         throw new sprawja(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("8I1\\2[w\u0013w\u001fwS+\u000f;J9H#Gw\u0013w\u001f"));
      }
   }

   public static char spr_u2103__u2022__uFEFF__u2014_/* $VF was: spr℃•﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("value");
      } else if (s.length() != 1) {
         throw new sprrpha();
      } else {
         return s.charAt(0);
      }
   }

   public static float spr_u25A9__uFE3C__uFEFF__u2014_/* $VF was: spr▩︼﻿— */(String s) {
      return spr_u250E__u2440__uFEFF__u2014_/* $VF was: spr┎⑀﻿— */(s, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static byte spr_u2542__u2444__uFEFF__u2014_/* $VF was: spr╂⑄﻿— */(Boolean obool) {
      return (byte)(obool ? 1 : 0);
   }

   public static int spr_u2247__u2444__uFEFF__u2014_/* $VF was: spr≇⑄﻿— */(Long olong) {
      if (olong >= 0L && olong <= 65535L) {
         return olong.intValue();
      } else {
         throw new sprskia(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("y6C\"JwX6\\wJ>[?J%\u000f#@8\u000f;N%H2\u000f8]w[8@w\\:N;CwI8]wNwz\u001eA#\u001ea\u0001"));
      }
   }

   public static int spr_u2521__u2446__uFEFF__u2014_/* $VF was: spr┡⑆﻿— */(String s, sprcta sprcta) {
      return s == null ? 0 : sprmija.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprcta);
   }

   public static java.lang.Object spr_u2551__u2030__uFEFF__u2014_(java.lang.Object arg0, com.spire.presentation.packages.sprvfia arg1) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprvfja recoveredValue0 = com.spire.presentation.packages.sprvfja.spr_u25A9__u2528_();
         com.spire.presentation.packages.sprvfja recoveredValue1 = recoveredValue0;
         java.lang.Class recoveredValue2 = com.spire.presentation.packages.sprgtja.class;
         com.spire.presentation.packages.sprvfia recoveredValue3 = com.spire.presentation.packages.spresca.spr_u258F__u2157_((java.lang.Class)(recoveredValue2));
         if (((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue3))) {
            com.spire.presentation.packages.sprxija recoveredValue4 = ((com.spire.presentation.packages.sprvfja)(recoveredValue1)).spr_u2156__u322C__u20DD_();
            com.spire.presentation.packages.sprxija recoveredValue5 = recoveredValue4;
            java.lang.Object recoveredValue6 = com.spire.presentation.packages.sprpkja.spr_u2528__u2446__uFEFF__u2014_((java.lang.Object)(arg0), (com.spire.presentation.packages.sprvfia)(arg1), (com.spire.presentation.packages.sprcta)(recoveredValue5), (boolean)(((1 & 1) != 0)));
            return (java.lang.Object)(recoveredValue6);
         } else {
            com.spire.presentation.packages.sprmeja recoveredValue7 = ((com.spire.presentation.packages.sprvfja)(recoveredValue1)).spr_u2339__u00AE_();
            com.spire.presentation.packages.sprmeja recoveredValue8 = recoveredValue7;
            java.lang.Object recoveredValue9 = com.spire.presentation.packages.sprpkja.spr_u2528__u2446__uFEFF__u2014_((java.lang.Object)(arg0), (com.spire.presentation.packages.sprvfia)(arg1), (com.spire.presentation.packages.sprcta)(recoveredValue8), (boolean)(((1 & 1) != 0)));
            return (java.lang.Object)(recoveredValue9);
         }
      } else {
         if (!(arg1 != null)) {
            com.spire.presentation.packages.sprkyja recoveredValue13 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprrgo.spr_u2156__u201C_((java.lang.String)(("EXHACEU^IYrNVR"))))));
            throw recoveredValue13;
         }
         com.spire.presentation.packages.sprvfja recoveredValue14 = com.spire.presentation.packages.sprvfja.spr_u25A9__u2528_();
         com.spire.presentation.packages.sprvfja recoveredValue15 = recoveredValue14;
         java.lang.Class recoveredValue16 = com.spire.presentation.packages.sprgtja.class;
         com.spire.presentation.packages.sprvfia recoveredValue17 = com.spire.presentation.packages.spresca.spr_u258F__u2157_((java.lang.Class)(recoveredValue16));
         if (((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue17))) {
            com.spire.presentation.packages.sprxija recoveredValue18 = ((com.spire.presentation.packages.sprvfja)(recoveredValue15)).spr_u2156__u322C__u20DD_();
            com.spire.presentation.packages.sprxija recoveredValue19 = recoveredValue18;
            java.lang.Object recoveredValue20 = com.spire.presentation.packages.sprpkja.spr_u2528__u2446__uFEFF__u2014_((java.lang.Object)(arg0), (com.spire.presentation.packages.sprvfia)(arg1), (com.spire.presentation.packages.sprcta)(recoveredValue19), (boolean)(((1 & 1) != 0)));
            return (java.lang.Object)(recoveredValue20);
         } else {
            com.spire.presentation.packages.sprmeja recoveredValue21 = ((com.spire.presentation.packages.sprvfja)(recoveredValue15)).spr_u2339__u00AE_();
            com.spire.presentation.packages.sprmeja recoveredValue22 = recoveredValue21;
            java.lang.Object recoveredValue23 = com.spire.presentation.packages.sprpkja.spr_u2528__u2446__uFEFF__u2014_((java.lang.Object)(arg0), (com.spire.presentation.packages.sprvfia)(arg1), (com.spire.presentation.packages.sprcta)(recoveredValue22), (boolean)(((1 & 1) != 0)));
            return (java.lang.Object)(recoveredValue23);
         }
      }
   }

   public static float spr_u2587__u2444__uFEFF__u2014_/* $VF was: spr▇⑄﻿— */(Integer integer) {
      return integer.intValue();
   }

   public static boolean spr_uFEFF__u2014__u2446__uFEFF__u2014_/* $VF was: spr﻿—⑆﻿— */(sprxrja sprxrja) {
      return !sprxrja.spr_u2591__u2440__uFEFF__u2014_/* $VF was: spr░⑀﻿— */(sprxrja.spr_u00A7_);
   }

   public static byte spr_u252C__u2018_/* $VF was: spr┬‘ */(Object object) {
      return spr_u250C__u2444__uFEFF__u2014_/* $VF was: spr┌⑄﻿— */(object, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static char spr_u2501__u2446__uFEFF__u2014_/* $VF was: spr━⑆﻿— */(Integer integer) {
      if (integer >= 0 && integer <= 65535) {
         return (char)integer.intValue();
      } else {
         throw new sprskia(
            sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001N;Z2\u000f N$\u000f2F#G2]w[8@wC6]0Jw@%\u000f#@8\u000f$B6C;\u000f1@%\u000f6\u000f4G6]6L#J%\u0001")
         );
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static float spr_u224B__u2446__uFEFF__u2014_/* $VF was: spr≋⑆﻿— */(Object object, sprcta sprcta) {
      if (object == null) {
         return 0.0F;
      }

      switch (sprhmja.spr_u2031_[spr_u233E__u2022_/* $VF was: spr⌾• */(object).ordinal()]) {
         case 1:

            return spr_u232D__u2440__uFEFF__u2014_/* $VF was: spr⌭⑀﻿— */((Boolean)object);
         case 2:
            return spr_u2153__u2440__uFEFF__u2014_/* $VF was: spr⅓⑀﻿— */((Character)object);
         case 3:
            return spr_u2531__u2444__uFEFF__u2014_/* $VF was: spr┱⑄﻿— */((Byte)object);
         case 4:
            return spr_u251B__u2440__uFEFF__u2014_/* $VF was: spr┛⑀﻿— */((Short)object);
         case 5:
            return spr_u2587__u2444__uFEFF__u2014_/* $VF was: spr▇⑄﻿— */((Integer)object);
         case 6:
            return spr_u2156__u2444__uFEFF__u2014_/* $VF was: spr⅖⑄﻿— */((Long)object);
         case 7:
            return spr_u244A__u2444__uFEFF__u2014_/* $VF was: spr⑊⑄﻿— */((Float)object);
         case 8:
            return spr_u2520__u2446__uFEFF__u2014_/* $VF was: spr┠⑆﻿— */((Double)object);
         case 9:
            return spr_u215C__u233E__uFEFF__u2014_/* $VF was: spr⅜⌾﻿— */((sprxrja)object);
         case 10:
            return spr_u2500__u2444__uFEFF__u2014_/* $VF was: spr─⑄﻿— */((sprgtja)object);
         case 11:
            return spr_u250E__u2440__uFEFF__u2014_/* $VF was: spr┎⑀﻿— */((String)object, sprcta);
         default:
            return ((sprdva)object).spr_u2046__u201C_/* $VF was: spr⁆“ */(sprcta);
      }
   }

   public static long spr_u250A__u2446__uFEFF__u2014_/* $VF was: spr┊⑆﻿— */(Character character) {
      return character.charValue();
   }

   public static sprxrja spr_u2503__u2446__uFEFF__u2014_/* $VF was: spr┃⑆﻿— */(Double d0) {
      return sprxrja.spr_u25A9__u233E__uFEFF__u2014_/* $VF was: spr▩⌾﻿— */(d0);
   }

   public static long spr_u2535__u2019_/* $VF was: spr┵’ */(Object object) {
      return spr_u232E__u2444__uFEFF__u2014_/* $VF was: spr⌮⑄﻿— */(object, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static boolean spr_u252B__u2446__uFEFF__u2014_/* $VF was: spr┫⑆﻿— */(String s, sprcta sprcta) {
      return s == null ? false : sprrwja.spr_u251E__u2512_/* $VF was: spr┞┒ */(s);
   }

   public static char spr_u222F__u2019_/* $VF was: spr∯’ */(Object object) {
      return object == null ? '\u0000' : spr_u25A8__u2444__uFEFF__u2014_/* $VF was: spr▨⑄﻿— */(object, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static double spr_u257B__u2444__uFEFF__u2014_/* $VF was: spr╻⑄﻿— */(sprgtja sprgtja) {
      throw new sprkfja(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("~HAG[OS\u0006TGDR\u0017@EIZ\u0006\u0010bVRRr^KR\u0001\u0017RX\u0006\u0010bXSUJR\u0001\u0019"));
   }

   public static sprgtja spr_u25A0__u2444__uFEFF__u2014_/* $VF was: spr■⑄﻿— */(Character character) {
      throw new sprkfja(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eA!N;F3\u000f4N$[wI%@:\u000fpl?N%N4[2]p\u000f#@w\b\u0013N#J\u0003F:Jp\u0001"));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static double spr_u2159__u2444__uFEFF__u2014_/* $VF was: spr⅙⑄﻿— */(Object object, sprcta sprcta) {
      if (object == null) {
         return 0.0;
      }

      switch (sprhmja.spr_u2031_[spr_u233E__u2022_/* $VF was: spr⌾• */(object).ordinal()]) {
         case 1:

            return spr_u2247__u2446__uFEFF__u2014_/* $VF was: spr≇⑆﻿— */((Boolean)object);
         case 2:
            return spr_u2525__u2444__uFEFF__u2014_/* $VF was: spr┥⑄﻿— */((Character)object);
         case 3:
            return spr_u2513__u2440__uFEFF__u2014_/* $VF was: spr┓⑀﻿— */((Byte)object);
         case 4:
            return spr_u2530__u2446__uFEFF__u2014_/* $VF was: spr┰⑆﻿— */((Short)object);
         case 5:
            return spr_u222B__u2446__uFEFF__u2014_/* $VF was: spr∫⑆﻿— */((Integer)object);
         case 6:
            return spr_u252A__u2444__uFEFF__u2014_/* $VF was: spr┪⑄﻿— */((Long)object);
         case 7:
            return spr_u21C6__u2444__uFEFF__u2014_/* $VF was: spr⇆⑄﻿— */((Float)object);
         case 8:
            return spr_u222D__u2446__uFEFF__u2014_/* $VF was: spr∭⑆﻿— */((Double)object);
         case 9:
            return spr_u2021__u2440__uFEFF__u2014_/* $VF was: spr‡⑀﻿— */((sprxrja)object);
         case 10:
            return spr_u257B__u2444__uFEFF__u2014_/* $VF was: spr╻⑄﻿— */((sprgtja)object);
         case 11:
            return spr_u2476__u2446__uFEFF__u2014_/* $VF was: spr⑶⑆﻿— */((String)object, sprcta);
         default:
            return ((sprdva)object).spr_u3028__u201C_/* $VF was: spr〨“ */(sprcta);
      }
   }

   public static int spr_u2243__u2444__uFEFF__u2014_/* $VF was: spr≃⑄﻿— */(Double d0) {
      if (d0 >= 0.0) {
         if (d0 < 2.1474836475E9) {
            int i = d0.intValue();
            double d1;
            if ((d1 = d0 - i) > 0.5 || d1 == 0.5 && (i & 1) != 0) {
               i++;
            }

            return i;
         }
      } else if (d0 >= -2.1474836485E9) {
         int j = d0.intValue();
         double d2;
         if ((d2 = d0 - j) < -0.5 || d2 == -0.5 && (j & 1) != 0) {
            j--;
         }

         return j;
      }

      throw new sprskia(
         sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "aG[SR\u0006@GD\u0006ROCNRT\u0017RXI\u0017JVTPC\u0017IE\u0006CIX\u0006DKVJ[\u0006QIE\u0006VH\u0017oYR\u0004\u0014\u0019"
         )
      );
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static char spr_u25A8__u2444__uFEFF__u2014_/* $VF was: spr▨⑄﻿— */(Object object, sprcta sprcta) {
      if (object == null) {
         return '\u0000';
      }

      switch (sprhmja.spr_u2031_[spr_u233E__u2022_/* $VF was: spr⌾• */(object).ordinal()]) {
         case 1:

            return spr_u250A__u2444__uFEFF__u2014_/* $VF was: spr┊⑄﻿— */((Boolean)object);
         case 2:
            return spr_u2030__u2440__uFEFF__u2014_/* $VF was: spr‰⑀﻿— */((Character)object);
         case 3:
            return spr_u251F__u2440__uFEFF__u2014_/* $VF was: spr┟⑀﻿— */((Byte)object);
         case 4:
            return spr_u233C__u2446__uFEFF__u2014_/* $VF was: spr⌼⑆﻿— */((Short)object);
         case 5:
            return spr_u2501__u2446__uFEFF__u2014_/* $VF was: spr━⑆﻿— */((Integer)object);
         case 6:
            return spr_u258D__u233E__uFEFF__u2014_/* $VF was: spr▍⌾﻿— */((Long)object);
         case 7:
            return spr_u2546__u2444__uFEFF__u2014_/* $VF was: spr╆⑄﻿— */((Float)object);
         case 8:
            return spr_u2514__u2440__uFEFF__u2014_/* $VF was: spr└⑀﻿— */((Double)object);
         case 9:
            return spr_u2510__u2440__uFEFF__u2014_/* $VF was: spr┐⑀﻿— */((sprxrja)object);
         case 10:
            return spr_u252A__u2446__uFEFF__u2014_/* $VF was: spr┪⑆﻿— */((sprgtja)object);
         case 11:
            return spr_u2243__u2446__uFEFF__u2014_/* $VF was: spr≃⑆﻿— */((String)object, sprcta);
         default:
            return ((sprdva)object).spr_u244A__u201C_/* $VF was: spr⑊“ */(sprcta);
      }
   }

   public static long spr_u2518__u2446__uFEFF__u2014_/* $VF was: spr┘⑆﻿— */(Character character) {
      return character.charValue();
   }

   public static short spr_u2511__u2446__uFEFF__u2014_/* $VF was: spr┑⑆﻿— */(Boolean obool) {
      return (short)(obool ? 1 : 0);
   }

   public static int spr_u25A4__u2019_/* $VF was: spr▤’ */(Object object) {
      return spr_u2594__u2440__uFEFF__u2014_/* $VF was: spr▔⑀﻿— */(object, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static short spr_u322B__u20E1__u2444__uFEFF__u2014_/* $VF was: spr㈫⃡⑄﻿— */(Character character) {
      if (character > 32767) {
         throw new sprskia(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("y6C\"JwX6\\wJ>[?J%\u000f#@8\u000f;N%H2\u000f8]w[8@w\\:N;CwI8]wN9\u000f\u001eA#\u001ea\u0001"));
      } else {
         return (short)character.charValue();
      }
   }

   public static float spr_u2500__u2444__uFEFF__u2014_/* $VF was: spr─⑄﻿— */(sprgtja sprgtja) {
      throw new sprkfja(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("~HAG[OS\u0006TGDR\u0017@EIZ\u0006\u0010bVRRr^KR\u0001\u0017RX\u0006\u0010u^HPJR\u0001\u0019"));
   }

   public static int spr_u2540__u2444__uFEFF__u2014_/* $VF was: spr╀⑄﻿— */(Float f) {
      return spr_u2243__u2444__uFEFF__u2014_/* $VF was: spr≃⑄﻿— */((double)f.floatValue());
   }

   public static int spr_u201D__u2446__uFEFF__u2014_/* $VF was: spr”⑆﻿— */(Boolean obool) {
      return obool ? 1 : 0;
   }

   public static long spr_u251E__u2444__uFEFF__u2014_/* $VF was: spr┞⑄﻿— */(Byte obyte) {
      return obyte & 0xFF;
   }

   public static double spr_u2530__u2446__uFEFF__u2014_/* $VF was: spr┰⑆﻿— */(Short oshort) {
      return oshort.shortValue();
   }

   public static long spr_u258E__u2444__uFEFF__u2014_/* $VF was: spr▎⑄﻿— */(sprgtja sprgtja) {
      throw new sprkfja(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eA!N;F3\u000f4N$[wI%@:\u000fpk6[2{>B2\bw[8\u000fpf9[a\u001bp\u0001"));
   }

   public static sprxrja spr_u251C__u2446__uFEFF__u2014_/* $VF was: spr├⑆﻿— */(Character character) {
      throw new sprkfja(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("~HAG[OS\u0006TGDR\u0017@EIZ\u0006\u0010e_GEGTRRT\u0010\u0006CI\u0017\u0001sCTOZG[\u0001\u0019"));
   }

   public static int spr_u2579__u2444__uFEFF__u2014_/* $VF was: spr╹⑄﻿— */(Byte obyte) {
      return obyte & 0xFF;
   }

   public static sprgtja spr_u2536__u2446__uFEFF__u2014_/* $VF was: spr┶⑆﻿— */(Integer integer) {
      throw new sprkfja(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eA!N;F3\u000f4N$[wI%@:\u000fpf9[2H2]p\u000f#@w\b\u0013N#J\u0003F:Jp\u0001"));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte spr_u21C7__u2446__uFEFF__u2014_/* $VF was: spr⇇⑆﻿— */(Object object, sprcta sprcta) {
      if (object == null) {
         return 0;
      }

      switch (sprhmja.spr_u2031_[spr_u233E__u2022_/* $VF was: spr⌾• */(object).ordinal()]) {
         case 1:

            return spr_u2542__u2444__uFEFF__u2014_/* $VF was: spr╂⑄﻿— */((Boolean)object);
         case 2:
            return spr_u253C__u2444__uFEFF__u2014_/* $VF was: spr┼⑄﻿— */((Character)object);
         case 3:
            return spr_u222C__u2444__uFEFF__u2014_/* $VF was: spr∬⑄﻿— */((Byte)object);
         case 4:
            return spr_u2544__u2444__uFEFF__u2014_/* $VF was: spr╄⑄﻿— */((Short)object);
         case 5:
            return spr_u21A0__u2440__uFEFF__u2014_/* $VF was: spr↠⑀﻿— */((Integer)object);
         case 6:
            return spr_u2506__u2444__uFEFF__u2014_/* $VF was: spr┆⑄﻿— */((Long)object);
         case 7:
            return spr_u2444__u2440__uFEFF__u2014_/* $VF was: spr⑄⑀﻿— */((Float)object);
         case 8:
            return spr_u25A9__u2444__uFEFF__u2014_/* $VF was: spr▩⑄﻿— */((Double)object);
         case 9:
            return spr_u2158__u233E__uFEFF__u2014_/* $VF was: spr⅘⌾﻿— */((sprxrja)object);
         case 10:
            return spr_u25A8__u2440__uFEFF__u2014_/* $VF was: spr▨⑀﻿— */((sprgtja)object);
         case 11:
            return spr_u2026__u2446__uFEFF__u2014_/* $VF was: spr…⑆﻿— */((String)object, sprcta);
         default:
            return ((sprdva)object).spr_u2019__u201C_/* $VF was: spr’“ */(sprcta);
      }
   }

   public static sprgtja spr_u322F__u20E0__u2023__uFEFF__u2014_/* $VF was: spr㈯⃠‣﻿— */(String s) {
      return s == null ? new sprgtja(0L) : sprgtja.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static sprxrja spr_u2529__u2444__uFEFF__u2014_/* $VF was: spr┩⑄﻿— */(Boolean obool) {
      return sprxrja.spr_u253A__u2440__uFEFF__u2014_/* $VF was: spr┺⑀﻿— */(obool ? 1 : 0);
   }

   public static int spr_u258B__u233E__uFEFF__u2014_/* $VF was: spr▋⌾﻿— */(sprxrja sprxrja) {
      return spr_u2243__u2444__uFEFF__u2014_/* $VF was: spr≃⑄﻿— */(sprxrja.spr_u257D__u2440__uFEFF__u2014_/* $VF was: spr╽⑀﻿— */(sprxrja));
   }

   public static char spr_u2243__u2446__uFEFF__u2014_/* $VF was: spr≃⑆﻿— */(String s, sprcta sprcta) {
      if (s == null) {
         throw new sprkyja("value");
      } else if (s.length() != 1) {
         throw new sprrpha(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("uCT^HP\u0006ZSDR\u0017DR\u0006R^VECJN\u0006XHR\u0006TNVTVECCE\u0006[IYA\u0019"));
      } else {
         return s.charAt(0);
      }
   }

   public static long spr_u2505__u2444__uFEFF__u2014_/* $VF was: spr┅⑄﻿— */(Short oshort) {
      if (oshort < 0) {
         throw new sprskia(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("y6C\"JwX6\\wJ>[?J%\u000f#@8\u000f;N%H2\u000f8]w[8@w\\:N;CwI8]wNwz\u001eA#\u001ce\u0001"));
      } else {
         return oshort.shortValue();
      }
   }

   public static long spr_u2154__u2444__uFEFF__u2014_/* $VF was: spr⅔⑄﻿— */(Long olong) {
      if (olong < 0L) {
         throw new sprskia();
      } else {
         return spr_u252C__u2440__uFEFF__u2014_/* $VF was: spr┬⑀﻿— */(olong) & -1L;
      }
   }

   public static boolean spr_u2514__u2446__uFEFF__u2014_/* $VF was: spr└⑆﻿— */(Character character) {
      throw new sprkfja(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("~HAG[OS\u0006TGDR\u0017@EIZ\u0006\u0010e_GEGTRRT\u0010\u0006CI\u0017\u0001uIXJRGY\u0001\u0019"));
   }

   public static float spr_u2156__u2444__uFEFF__u2014_/* $VF was: spr⅖⑄﻿— */(Long olong) {
      return (float)olong.longValue();
   }

   public static float spr_u00A7__u2019_/* $VF was: spr§’ */(Object object) {
      return spr_u224B__u2446__uFEFF__u2014_/* $VF was: spr≋⑆﻿— */(object, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static int spr_u2524__u2444__uFEFF__u2014_/* $VF was: spr┤⑄﻿— */(Short oshort) {
      if (oshort < 0) {
         throw new sprskia(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("y6C\"JwX6\\wJ>[?J%\u000f#@8\u000f;N%H2\u000f8]w[8@w\\:N;CwI8]wNwz\u001eA#\u001ea\u0001"));
      } else {
         return oshort;
      }
   }

   public static int spr_u2589__u2444__uFEFF__u2014_/* $VF was: spr▉⑄﻿— */(Integer integer) {
      if (integer >= 0 && integer <= 65535) {
         return integer;
      } else {
         throw new sprskia(
            sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "aG[SR\u0006@GD\u0006ROCNRT\u0017RXI\u0017JVTPC\u0017IE\u0006CIX\u0006DKVJ[\u0006QIE\u0006V\u0006boYR\u0006\u0010\u0019"
            )
         );
      }
   }

   public static byte spr_u2526__u2446__uFEFF__u2014_/* $VF was: spr┦⑆﻿— */(Boolean obool) {
      return (byte)(obool ? 1 : 0);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int spr_u233B__u2446__uFEFF__u2014_/* $VF was: spr⌻⑆﻿— */(Object object, sprcta sprcta) {
      if (object == null) {
         return 0;
      }

      switch (sprhmja.spr_u2031_[spr_u233E__u2022_/* $VF was: spr⌾• */(object).ordinal()]) {
         case 1:

            return spr_u201D__u2446__uFEFF__u2014_/* $VF was: spr”⑆﻿— */((Boolean)object);
         case 2:
            return spr_u233E__u2446__uFEFF__u2014_/* $VF was: spr⌾⑆﻿— */((Character)object);
         case 3:
            return spr_u2527__u2446__uFEFF__u2014_/* $VF was: spr┧⑆﻿— */((Byte)object);
         case 4:
            return spr_u2524__u2444__uFEFF__u2014_/* $VF was: spr┤⑄﻿— */((Short)object);
         case 5:
            return spr_u2589__u2444__uFEFF__u2014_/* $VF was: spr▉⑄﻿— */((Integer)object);
         case 6:
            return spr_u2247__u2444__uFEFF__u2014_/* $VF was: spr≇⑄﻿— */((Long)object);
         case 7:
            return spr_u2020__u2446__uFEFF__u2014_/* $VF was: spr†⑆﻿— */((Float)object);
         case 8:
            return spr_u00A9__u2444__uFEFF__u2014_/* $VF was: spr©⑄﻿— */((Double)object);
         case 9:
            return spr_u2588__u2440__uFEFF__u2014_/* $VF was: spr█⑀﻿— */((sprxrja)object);
         case 10:
            return spr_u251C__u2444__uFEFF__u2014_/* $VF was: spr├⑄﻿— */((sprgtja)object);
         case 11:
            return spr_u258B__u2444__uFEFF__u2014_/* $VF was: spr▋⑄﻿— */((String)object, sprcta);
         default:
            return ((sprdva)object).spr_u257F__u2019_/* $VF was: spr╿’ */(sprcta);
      }
   }

   public static short spr_u2446__u2444__uFEFF__u2014_/* $VF was: spr⑆⑄﻿— */(String s, sprcta sprcta) {
      return s == null ? 0 : sprrbja.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprcta);
   }

   public static int spr_u25A5__uFE3C__uFEFF__u2014_/* $VF was: spr▥︼﻿— */(String s) {
      return spr_u258B__u2444__uFEFF__u2014_/* $VF was: spr▋⑄﻿— */(s, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static float spr_u244A__u2444__uFEFF__u2014_/* $VF was: spr⑊⑄﻿— */(Float f) {
      return f;
   }

   public static byte[] spr_u232E__u222C__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) {
      int recoveredValue0 = 3;
      int recoveredValue1 = 4;
      int recoveredValue2 = (arg2 / recoveredValue0);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (arg2 % recoveredValue0);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue12;
      joinrecoveredValue6: {
if (arg2 == 0) {
         recoveredValue12 = (int)(0);
         break joinrecoveredValue6;
      } else {
         int recoveredValue8 = (arg2 + 2);
         int recoveredValue9 = (recoveredValue8 / recoveredValue0);
         int recoveredValue10 = (recoveredValue9 * recoveredValue1);
         recoveredValue12 = (int)(recoveredValue10);
         break joinrecoveredValue6;
      }
      }
      byte[] recoveredValue13 = new byte[recoveredValue12];
      byte[] recoveredValue14 = recoveredValue13;
      int recoveredValue15 = 0;
      int recoveredValue16 = 0;
      int recoveredValue17 = (int)(arg1);
      int recoveredValue18 = (int)(recoveredValue15);
      int recoveredValue19 = (int)(recoveredValue16);
      int recoveredValue20 = (int)(0);
      looprecoveredValue21: while (true) {
         if (recoveredValue20 >= recoveredValue3) {
            byte[] recoveredValue22 = com.spire.presentation.packages.sprpkja.spr_u203C_;
            byte[] recoveredValue23 = recoveredValue22;
            switch ((int)(recoveredValue5)) {
               case 0: {
               return (byte[])(recoveredValue14);
               }
               case 1: {
               byte[] recoveredValue24 = (byte[])(arg0);
               looprecoveredValue25: while (true) {
                  if (!(0 != 0)) {
                     byte recoveredValue26 = recoveredValue24[recoveredValue17];
                     int recoveredValue27 = (recoveredValue26 & 255);
                     int recoveredValue28 = recoveredValue27;
                     int recoveredValue29 = (recoveredValue28 >> 2);
                     byte recoveredValue30 = recoveredValue23[recoveredValue29];
                     recoveredValue14[recoveredValue18] = recoveredValue30;
                     int recoveredValue31 = (recoveredValue18 + 1);
                     int recoveredValue32 = (recoveredValue28 << 4);
                     int recoveredValue33 = (recoveredValue32 & 48);
                     byte recoveredValue34 = recoveredValue23[recoveredValue33];
                     recoveredValue14[recoveredValue31] = recoveredValue34;
                     int recoveredValue35 = (recoveredValue18 + 2);
                     recoveredValue14[recoveredValue35] = (byte)(61);
                     int recoveredValue36 = (recoveredValue18 + 3);
                     recoveredValue14[recoveredValue36] = (byte)(61);
                     return (byte[])(recoveredValue14);
                  }
                  byte[] recoveredValue37 = (byte[])(recoveredValue24);
                  recoveredValue24 = recoveredValue37;
                  continue looprecoveredValue25;
               }
               }
               case 2: {
               byte recoveredValue38 = arg0[recoveredValue17];
               int recoveredValue39 = (recoveredValue38 & 255);
               int recoveredValue40 = recoveredValue39;
               int recoveredValue41 = (recoveredValue17 + 1);
               byte recoveredValue42 = arg0[recoveredValue41];
               int recoveredValue43 = (recoveredValue42 & 255);
               int recoveredValue44 = recoveredValue43;
               int recoveredValue45 = (recoveredValue40 >> 2);
               byte recoveredValue46 = recoveredValue23[recoveredValue45];
               recoveredValue14[recoveredValue18] = recoveredValue46;
               int recoveredValue47 = (recoveredValue18 + 1);
               int recoveredValue48 = (recoveredValue40 << 4);
               int recoveredValue49 = (recoveredValue48 & 48);
               int recoveredValue50 = (recoveredValue44 >> 4);
               int recoveredValue51 = (recoveredValue49 | recoveredValue50);
               byte recoveredValue52 = recoveredValue23[recoveredValue51];
               recoveredValue14[recoveredValue47] = recoveredValue52;
               int recoveredValue53 = (recoveredValue18 + 2);
               int recoveredValue54 = (recoveredValue44 << 2);
               int recoveredValue55 = (recoveredValue54 & 60);
               byte recoveredValue56 = recoveredValue23[recoveredValue55];
               recoveredValue14[recoveredValue53] = recoveredValue56;
               int recoveredValue57 = (recoveredValue18 + 3);
               recoveredValue14[recoveredValue57] = (byte)(61);
               return (byte[])(recoveredValue14);
               }
               default: {
               return (byte[])(recoveredValue14);
               }
            }
         } else {
            com.spire.presentation.packages.sprpkja.spr_u2109__u215E_((byte[])(arg0), (int)(recoveredValue17), (int)(recoveredValue0), (byte[])(recoveredValue14), (int)(recoveredValue18));
            int recoveredValue58 = (recoveredValue17 + recoveredValue0);
            int recoveredValue59 = recoveredValue58;
            int recoveredValue60 = recoveredValue19 + (1);
            int recoveredValue61 = (recoveredValue18 + recoveredValue1);
            int recoveredValue62 = recoveredValue61;
            int recoveredValue63 = (int)(recoveredValue59);
            int recoveredValue64 = (int)(recoveredValue62);
            int recoveredValue65 = (int)(recoveredValue60);
            int recoveredValue66 = (int)(recoveredValue60);
            recoveredValue17 = recoveredValue63;
            recoveredValue18 = recoveredValue64;
            recoveredValue19 = recoveredValue65;
            recoveredValue20 = recoveredValue66;
            continue looprecoveredValue21;
         }
      }
   }

   public static String spr_u2339__u2444__uFEFF__u2014_/* $VF was: spr⌹⑄﻿— */(Character character) {
      return Character.toString(character);
   }

   public static long spr_u2447__u2444__uFEFF__u2014_/* $VF was: spr⑇⑄﻿— */(Float f) {
      return spr_u222B__u2444__uFEFF__u2014_/* $VF was: spr∫⑄﻿— */((double)f.floatValue());
   }

   public static int spr_u2513__u2446__uFEFF__u2014_/* $VF was: spr┓⑆﻿— */(String s, int i) {
      if (s == null) {
         return 0;
      }

      String[] astring1 = new String[1];
      boolean flag = true;
      astring1[0] = s;
      String[] astring = astring1;
      spr_u224B__u2444__uFEFF__u2014_/* $VF was: spr≋⑄﻿— */(astring, i);
      s = astring[0];

      int j;
      try {
         j = spr_u2242__u2444__uFEFF__u2014_/* $VF was: spr≂⑄﻿— */(s, i);
      } catch (NumberFormatException numberformatexception) {
         throw new sprrpha(numberformatexception.getMessage());
      }

      if (j >= 0 && j <= 65535) {
         return j;
      } else {
         throw new sprskia(
            sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "aG[SR\u0006@GD\u0006ROCNRT\u0017RXI\u0017JVTPC\u0017IE\u0006CIX\u0006DKVJ[\u0006QIE\u0006V\u0006boYR\u0006\u0010\u0019"
            )
         );
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static long spr_u2532__u2444__uFEFF__u2014_/* $VF was: spr┲⑄﻿— */(Object object, sprcta sprcta) {
      if (object == null) {
         return 0L;
      }

      switch (sprhmja.spr_u2031_[spr_u233E__u2022_/* $VF was: spr⌾• */(object).ordinal()]) {
         case 1:

            return spr_u2532__u2446__uFEFF__u2014_/* $VF was: spr┲⑆﻿— */((Boolean)object);
         case 2:
            return spr_u322F__u20E0__u2444__uFEFF__u2014_/* $VF was: spr㈯⃠⑄﻿— */((Character)object);
         case 3:
            return spr_u2103__u2440__uFEFF__u2014_/* $VF was: spr℃⑀﻿— */((Byte)object);
         case 4:
            return spr_u232B__u2444__uFEFF__u2014_/* $VF was: spr⌫⑄﻿— */((Short)object);
         case 5:
            return spr_u00A9__u2446__uFEFF__u2014_/* $VF was: spr©⑆﻿— */((Integer)object);
         case 6:
            return spr_u2154__u2444__uFEFF__u2014_/* $VF was: spr⅔⑄﻿— */((Long)object);
         case 7:
            return spr_u2328__u2444__uFEFF__u2014_/* $VF was: spr⌨⑄﻿— */((Float)object);
         case 8:
            return spr_u215F__u2444__uFEFF__u2014_/* $VF was: spr⅟⑄﻿— */((Double)object);
         case 9:
            return spr_u222F__u2440__uFEFF__u2014_/* $VF was: spr∯⑀﻿— */((sprxrja)object);
         case 10:
            return spr_u2242__u2440__uFEFF__u2014_/* $VF was: spr≂⑀﻿— */((sprgtja)object);
         case 11:
            return spr_u3020__u2440__uFEFF__u2014_/* $VF was: spr〠⑀﻿— */((String)object, sprcta);
         default:
            return ((sprdva)object).spr_u215E__u201C_/* $VF was: spr⅞“ */(sprcta);
      }
   }

   public static String spr_u244A__u2446__uFEFF__u2014_/* $VF was: spr⑊⑆﻿— */(Short oshort, sprcta sprcta) {
      return sprrbja.spr_u2158__u2326__uFEFF__u2014_/* $VF was: spr⅘⌦﻿— */(oshort, sprcta);
   }

   public static long spr_u00AC__u2446__uFEFF__u2014_/* $VF was: spr¬⑆﻿— */(Byte obyte) {
      return obyte & 0xFF;
   }

   public static long spr_u250D__u2446__uFEFF__u2014_/* $VF was: spr┍⑆﻿— */(Float f) {
      return spr_u2538__u2444__uFEFF__u2014_/* $VF was: spr┸⑄﻿— */((double)f.floatValue());
   }

   public static short spr_u251F__u2446__uFEFF__u2014_/* $VF was: spr┟⑆﻿— */(Double d0) {
      return spr_u2247__u2440__uFEFF__u2014_/* $VF was: spr≇⑀﻿— */(spr_u2243__u2444__uFEFF__u2014_/* $VF was: spr≃⑄﻿— */(d0));
   }

   public static boolean spr_u257E__u2444__uFEFF__u2014_/* $VF was: spr╾⑄﻿— */(sprgtja sprgtja) {
      throw new sprkfja(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eA!N;F3\u000f4N$[wI%@:\u000fpk6[2{>B2\bw[8\u000fpm8@;J6Ap\u0001"));
   }

   public static boolean spr_u2516__u2446__uFEFF__u2014_/* $VF was: spr┖⑆﻿— */(Byte obyte) {
      return obyte != 0;
   }

   public static byte spr_u2544__u2444__uFEFF__u2014_/* $VF was: spr╄⑄﻿— */(Short oshort) {
      if (oshort >= -128 && oshort <= 127) {
         return oshort.byteValue();
      } else {
         throw new sprskia(
            sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "pVJBC\u0017QVU\u0017C^R_CE\u0006CIX\u0006[GEAR\u0006XT\u0017RXI\u0017UZG[J\u0017@XT\u0017G\u0017U^AYCS\u0006U_CC\u0019"
            )
         );
      }
   }

   public static int spr_u258B__u2444__uFEFF__u2014_/* $VF was: spr▋⑄﻿— */(String s, sprcta sprcta) {
      return s == null ? 0 : sprwhha.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprcta);
   }

   public static String spr_u2476__u2444__uFEFF__u2014_/* $VF was: spr⑶⑄﻿— */(Long olong) {
      return spr_u2444__u2446__uFEFF__u2014_/* $VF was: spr⑄⑆﻿— */(olong, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static byte spr_u2026__u2446__uFEFF__u2014_/* $VF was: spr…⑆﻿— */(String s, sprcta sprcta) {
      if (s == null) {
         throw new sprkyja("value");
      } else {
         return sprmkia.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprcta);
      }
   }

   public static sprxrja spr_u2529__u2446__uFEFF__u2014_/* $VF was: spr┩⑆﻿— */(Short oshort) {
      return sprxrja.spr_u2587__u2440__uFEFF__u2014_/* $VF was: spr▇⑀﻿— */(oshort);
   }

   public static boolean spr_u2158__u2444__uFEFF__u2014_/* $VF was: spr⅘⑄﻿— */(Object object) {
      throw new sprrdia();
   }

   public static boolean spr_u251E__u2446__uFEFF__u2014_/* $VF was: spr┞⑆﻿— */(Short oshort) {
      return oshort != 0;
   }

   public static byte spr_u253F__u2444__uFEFF__u2014_/* $VF was: spr┿⑄﻿— */(sprgtja sprgtja) {
      throw new sprkfja(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("f9Y6C>KwL6\\#\u000f1]8Bw\b\u0013N#J\u0003F:Jp\u000f#@w\b\u0015V#Jp\u0001"));
   }

   public static byte spr_u2243__u06E9__uFEFF__u2014_/* $VF was: spr≃۩﻿— */(String s) {
      return spr_u25A6__u2440__uFEFF__u2014_/* $VF was: spr▦⑀﻿— */(s, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static char spr_u233C__u2446__uFEFF__u2014_/* $VF was: spr⌼⑆﻿— */(Short oshort) {
      if (oshort < 0) {
         throw new sprskia(
            sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("pVJBC\u0017QVU\u0017C^R_CE\u0006CIX\u0006[GEAR\u0006XT\u0017RXI\u0017UZG[J\u0017@XT\u0017G\u0017E_GEGTRRT\u0019")
         );
      } else {
         return (char)oshort.shortValue();
      }
   }

   public static short spr_u253B__u2444__uFEFF__u2014_/* $VF was: spr┻⑄﻿— */(Long olong) {
      if (olong >= -32768L && olong <= 32767L) {
         return olong.shortValue();
      } else {
         throw new sprskia(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("y6C\"JwX6\\wJ>[?J%\u000f#@8\u000f;N%H2\u000f8]w[8@w\\:N;CwI8]wN9\u000f\u001eA#\u001ea\u0001"));
      }
   }

   public static long spr_u222B__u21A1__uFEFF__u2014_/* $VF was: spr∫↡﻿— */(String s) {
      return spr_u233B__u2444__uFEFF__u2014_/* $VF was: spr⌻⑄﻿— */(s, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static String spr_uFE3B__u2446__uFEFF__u2014_/* $VF was: spr︻⑆﻿— */(byte i, int j) {
      if (j != 2 && j != 8 && j != 10 && j != 16) {
         throw new sprquha(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("~HAG[OS\u0006uGDC\u0019"));
      }

      String s = Integer.toString(i & 0xFF, j);
      if (j != 10 && s.startsWith("-")) {
         s = s.substring(1);
      }

      return s;
   }

   public static sprgtja spr_u00A7__u2446__uFEFF__u2014_/* $VF was: spr§⑆﻿— */(sprxrja sprxrja) {
      throw new sprkfja(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eA!N;F3\u000f4N$[wI%@:\u000fpk2L>B6Cp\u000f#@w\b\u0013N#J\u0003F:Jp\u0001"));
   }

   public static short spr_u233E__u2444__uFEFF__u2014_/* $VF was: spr⌾⑄﻿— */(Byte obyte) {
      return obyte.byteValue();
   }

   public static int spr_u233E__u2446__uFEFF__u2014_/* $VF was: spr⌾⑆﻿— */(Character character) {
      return character;
   }

   public static double spr_u250A__u2019_/* $VF was: spr┊’ */(Object object) {
      return spr_u2159__u2444__uFEFF__u2014_/* $VF was: spr⅙⑄﻿— */(object, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static boolean spr_u250E__u3020_/* $VF was: spr┎〠 */(String s) {
      return s == null ? false : sprrwja.spr_u251E__u2512_/* $VF was: spr┞┒ */(s);
   }

   public static long spr_u06E9__u2446__uFEFF__u2014_/* $VF was: spr۩⑆﻿— */(Short oshort) {
      return oshort.shortValue();
   }

   public static int spr_u25A1__u2444__uFEFF__u2014_/* $VF was: spr□⑄﻿— */(Short oshort) {
      return oshort;
   }

   public static String spr_u222F__u2444__uFEFF__u2014_/* $VF was: spr∯⑄﻿— */(Byte obyte) {
      return spr_u2449__u2446__uFEFF__u2014_/* $VF was: spr⑉⑆﻿— */(obyte & 255, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static byte spr_u25A2__u2444__uFEFF__u2014_/* $VF was: spr▢⑄﻿— */(Double d0) {
      return spr_u250E__u2444__uFEFF__u2014_/* $VF was: spr┎⑄﻿— */(spr_u2243__u2444__uFEFF__u2014_/* $VF was: spr≃⑄﻿— */(d0));
   }

   public static String spr_u222E__u2446__uFEFF__u2014_/* $VF was: spr∮⑆﻿— */(Float f) {
      return spr_u2595__u2440__uFEFF__u2014_/* $VF was: spr▕⑀﻿— */(f, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static char spr_u252A__u2446__uFEFF__u2014_/* $VF was: spr┪⑆﻿— */(sprgtja sprgtja) {
      throw new sprkfja(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("~HAG[OS\u0006TGDR\u0017@EIZ\u0006\u0010bVRRr^KR\u0001\u0017RX\u0006\u0010e_GE\u0001\u0019"));
   }

   public static short spr_u252E__u2446__uFEFF__u2014_/* $VF was: spr┮⑆﻿— */(sprgtja sprgtja) {
      throw new sprkfja(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eA!N;F3\u000f4N$[wI%@:\u000fpk6[2{>B2\bw[8\u000fpf9[f\u0019p\u0001"));
   }

   public static int spr_u2588__u2440__uFEFF__u2014_/* $VF was: spr█⑀﻿— */(sprxrja sprxrja) {
      return spr_u2589__u2444__uFEFF__u2014_/* $VF was: spr▉⑄﻿— */(spr_u258B__u233E__uFEFF__u2014_/* $VF was: spr▋⌾﻿— */(sprxrja));
   }

   public static String spr_u2586__u2444__uFEFF__u2014_/* $VF was: spr▆⑄﻿— */(Character character, sprcta sprcta) {
      return Character.toString(character);
   }

   public static String spr_u2444__u2446__uFEFF__u2014_/* $VF was: spr⑄⑆﻿— */(Long olong, sprcta sprcta) {
      return sprraja.spr_u2500__u21AE__uFEFF__u2014_/* $VF was: spr─↮﻿— */(olong, sprcta);
   }

   public static byte spr_u250E__u2444__uFEFF__u2014_/* $VF was: spr┎⑄﻿— */(Integer integer) {
      if (integer >= 0 && integer <= 255) {
         return (byte)(integer & 0xFF);
      } else {
         throw new sprskia(
            sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "aG[SR\u0006@GD\u0006ROCNRT\u0017RXI\u0017JVTPC\u0017IE\u0006CIX\u0006DKVJ[\u0006QIE\u0006VH\u0017SYU^AYCS\u0006U_CC\u0019"
            )
         );
      }
   }

   public static char spr_u258D__u233E__uFEFF__u2014_/* $VF was: spr▍⌾﻿— */(Long olong) {
      if (olong >= 0L && olong <= 65535L) {
         return (char)olong.longValue();
      } else {
         throw new sprskia(
            sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001N;Z2\u000f N$\u000f2F#G2]w[8@wC6]0Jw@%\u000f#@8\u000f$B6C;\u000f1@%\u000f6\u000f4G6]6L#J%\u0001")
         );
      }
   }

   public static char spr_u2030__u2440__uFEFF__u2014_/* $VF was: spr‰⑀﻿— */(Character character) {
      return character;
   }

   public static short spr_u2247__u2440__uFEFF__u2014_/* $VF was: spr≇⑀﻿— */(Integer integer) {
      if (integer >= -32768 && integer <= 32767) {
         return integer.shortValue();
      } else {
         throw new sprskia(
            sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "aG[SR\u0006@GD\u0006ROCNRT\u0017RXI\u0017JVTPC\u0017IE\u0006CIX\u0006DKVJ[\u0006QIE\u0006VH\u0017oYR\u0006\u0010\u0019"
            )
         );
      }
   }

   public static byte spr_u25A6__u2440__uFEFF__u2014_/* $VF was: spr▦⑀﻿— */(String s, sprcta sprcta) {
      return s == null ? 0 : (byte)(sprlyja.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s, sprcta) & 0xFF);
   }

   public static long spr_u2103__u2440__uFEFF__u2014_/* $VF was: spr℃⑀﻿— */(Byte obyte) {
      return spr_u2121__u233E__uFEFF__u2014_/* $VF was: spr℡⌾﻿— */(obyte & 255);
   }

   public static short spr_u2103__uFE3C__uFEFF__u2014_/* $VF was: spr℃︼﻿— */(String s) {
      return spr_u2446__u2444__uFEFF__u2014_/* $VF was: spr⑆⑄﻿— */(s, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static byte spr_u2122__u2440__uFEFF__u2014_/* $VF was: spr™⑀﻿— */(Short oshort) {
      if (oshort >= 0 && oshort <= 255) {
         return (byte)(oshort & 0xFF);
      } else {
         throw new sprskia(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("y6C\"JwX6\\wJ>[?J%\u000f#@8\u000f;N%H2\u000f8]w[8@w\\:N;CwI8]wN9\u000f\"A$F0A2KwM.[2\u0001"));
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static short spr_u00AE__u2440__uFEFF__u2014_/* $VF was: spr®⑀﻿— */(Object object, sprcta sprcta) {
      if (object == null) {
         return 0;
      }

      switch (sprhmja.spr_u2031_[spr_u233E__u2022_/* $VF was: spr⌾• */(object).ordinal()]) {
         case 1:

            return spr_u2511__u2446__uFEFF__u2014_/* $VF was: spr┑⑆﻿— */((Boolean)object);
         case 2:
            return spr_u322B__u20E1__u2444__uFEFF__u2014_/* $VF was: spr㈫⃡⑄﻿— */((Character)object);
         case 3:
            return spr_u2019__u2446__uFEFF__u2014_/* $VF was: spr’⑆﻿— */((Byte)object);
         case 4:
            return spr_u2339__u2446__uFEFF__u2014_/* $VF was: spr⌹⑆﻿— */((Short)object);
         case 5:
            return spr_u2247__u2440__uFEFF__u2014_/* $VF was: spr≇⑀﻿— */((Integer)object);
         case 6:
            return spr_u253B__u2444__uFEFF__u2014_/* $VF was: spr┻⑄﻿— */((Long)object);
         case 7:
            return spr_u2515__u2444__uFEFF__u2014_/* $VF was: spr┕⑄﻿— */((Float)object);
         case 8:
            return spr_u251F__u2446__uFEFF__u2014_/* $VF was: spr┟⑆﻿— */((Double)object);
         case 9:
            return spr_u2502__u2440__uFEFF__u2014_/* $VF was: spr│⑀﻿— */((sprxrja)object);
         case 10:
            return spr_u252E__u2446__uFEFF__u2014_/* $VF was: spr┮⑆﻿— */((sprgtja)object);
         case 11:
            return spr_u2446__u2444__uFEFF__u2014_/* $VF was: spr⑆⑄﻿— */((String)object, sprcta);
         default:
            return ((sprdva)object).spr_u2501__u201C_/* $VF was: spr━“ */(sprcta);
      }
   }

   public static java.lang.Object spr_u2593__u2440__uFEFF__u2014_(java.lang.Object arg0, int arg1) {
      com.spire.presentation.packages.sprvfja recoveredValue0 = com.spire.presentation.packages.sprvfja.spr_u25A9__u2528_();
      com.spire.presentation.packages.sprvfja recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprvfia recoveredValue2 = com.spire.presentation.packages.sprpkja.spr_u3020__u222E__uFEFF__u2014_((int)(arg1));
      com.spire.presentation.packages.sprvfia recoveredValue3 = recoveredValue2;
      java.lang.Class recoveredValue4 = com.spire.presentation.packages.sprgtja.class;
      com.spire.presentation.packages.sprvfia recoveredValue5 = com.spire.presentation.packages.spresca.spr_u258F__u2157_((java.lang.Class)(recoveredValue4));
      if (((java.lang.Object)(recoveredValue2)) != ((java.lang.Object)(recoveredValue5))) {
         com.spire.presentation.packages.sprxija recoveredValue6 = ((com.spire.presentation.packages.sprvfja)(recoveredValue1)).spr_u2156__u322C__u20DD_();
         com.spire.presentation.packages.sprxija recoveredValue7 = recoveredValue6;
         java.lang.Object recoveredValue8 = com.spire.presentation.packages.sprpkja.spr_u2528__u2446__uFEFF__u2014_((java.lang.Object)(arg0), (com.spire.presentation.packages.sprvfia)(recoveredValue3), (com.spire.presentation.packages.sprcta)(recoveredValue7), (boolean)(((1 & 1) != 0)));
         return (java.lang.Object)(recoveredValue8);
      } else {
         com.spire.presentation.packages.sprmeja recoveredValue9 = ((com.spire.presentation.packages.sprvfja)(recoveredValue1)).spr_u2339__u00AE_();
         com.spire.presentation.packages.sprmeja recoveredValue10 = recoveredValue9;
         java.lang.Object recoveredValue11 = com.spire.presentation.packages.sprpkja.spr_u2528__u2446__uFEFF__u2014_((java.lang.Object)(arg0), (com.spire.presentation.packages.sprvfia)(recoveredValue3), (com.spire.presentation.packages.sprcta)(recoveredValue10), (boolean)(((1 & 1) != 0)));
         return (java.lang.Object)(recoveredValue11);
      }
   }

   public static byte spr_u25A8__u2440__uFEFF__u2014_/* $VF was: spr▨⑀﻿— */(sprgtja sprgtja) {
      throw new sprkfja(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("oYPVJ^B\u0017EVUC\u0006QTXK\u0017\u0001sGCCcOZC\u0010\u0006CI\u0017\u0001ddNRR\u0001\u0019"));
   }

   public static String spr_u2444__u2019_/* $VF was: spr⑄’ */(Object object) {
      return spr_u2534__u2440__uFEFF__u2014_/* $VF was: spr┴⑀﻿— */(object, null);
   }

   public static int spr_u215F__u233E__uFEFF__u2014_/* $VF was: spr⅟⌾﻿— */(Long olong) {
      if (olong >= -2147483648L && olong <= 2147483647L) {
         return olong.intValue();
      } else {
         throw new sprskia(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("y6C\"JwX6\\wJ>[?J%\u000f#@8\u000f;N%H2\u000f8]w[8@w\\:N;CwI8]wN9\u000f\u001eA#\u001ce\u0001"));
      }
   }

   public static long spr_u250B__u2018_/* $VF was: spr┋‘ */(Object object) {
      return spr_u2510__u2444__uFEFF__u2014_/* $VF was: spr┐⑄﻿— */(object, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   static {
      byte[] abyte = new byte[64];
      boolean flag = true;
      abyte[0] = 65;
      abyte[1] = 66;
      abyte[2] = 67;
      abyte[3] = 68;
      abyte[4] = 69;
      abyte[5] = 70;
      abyte[6] = 71;
      abyte[7] = 72;
      abyte[8] = 73;
      abyte[9] = 74;
      abyte[10] = 75;
      abyte[11] = 76;
      abyte[12] = 77;
      abyte[13] = 78;
      abyte[14] = 79;
      abyte[15] = 80;
      abyte[16] = 81;
      abyte[17] = 82;
      abyte[18] = 83;
      abyte[19] = 84;
      abyte[20] = 85;
      abyte[21] = 86;
      abyte[22] = 87;
      abyte[23] = 88;
      abyte[24] = 89;
      abyte[25] = 90;
      abyte[26] = 97;
      abyte[27] = 98;
      abyte[28] = 99;
      abyte[29] = 100;
      abyte[30] = 101;
      abyte[31] = 102;
      abyte[32] = 103;
      abyte[33] = 104;
      abyte[34] = 105;
      abyte[35] = 106;
      abyte[36] = 107;
      abyte[37] = 108;
      abyte[38] = 109;
      abyte[39] = 110;
      abyte[40] = 111;
      abyte[41] = 112;
      abyte[42] = 113;
      abyte[43] = 114;
      abyte[44] = 115;
      abyte[45] = 116;
      abyte[46] = 117;
      abyte[47] = 118;
      abyte[48] = 119;
      abyte[49] = 120;
      abyte[50] = 121;
      abyte[51] = 122;
      abyte[52] = 48;
      abyte[53] = 49;
      abyte[54] = 50;
      abyte[55] = 51;
      abyte[56] = 52;
      abyte[57] = 53;
      abyte[58] = 54;
      abyte[59] = 55;
      abyte[60] = 56;
      abyte[61] = 57;
      abyte[62] = 43;
      abyte[63] = 47;
      spr_u203C_ = abyte;
   }

   public static char spr_u2514__u2440__uFEFF__u2014_/* $VF was: spr└⑀﻿— */(Double d0) {
      throw new sprkfja(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("~HAG[OS\u0006TGDR\u0017@EIZ\u0006\u0010bXSUJR\u0001\u0017RX\u0006\u0010e_GE\u0001\u0019"));
   }

   public static long spr_u2554__u2440__uFEFF__u2014_/* $VF was: spr╔⑀﻿— */(sprxrja sprxrja) {
      if (sprxrja == null) {
         return 0L;
      } else if (sprxrja.spr_u2020__u2444__uFEFF__u2014_/* $VF was: spr†⑄﻿— */(sprxrja, sprxrja.spr_u2525__u2440__uFEFF__u2014_/* $VF was: spr┥⑀﻿— */(Long.MAX_VALUE)) <= 0
         && sprxrja.spr_u2020__u2444__uFEFF__u2014_/* $VF was: spr†⑄﻿— */(sprxrja, sprxrja.spr_u2525__u2440__uFEFF__u2014_/* $VF was: spr┥⑀﻿— */(Long.MIN_VALUE)) >= 0) {
         return spr_u222B__u2444__uFEFF__u2014_/* $VF was: spr∫⑄﻿— */(sprxrja.spr_u257D__u2440__uFEFF__u2014_/* $VF was: spr╽⑀﻿— */(sprxrja));
      } else {
         throw new sprskia();
      }
   }

   public static char spr_u251F__u2440__uFEFF__u2014_/* $VF was: spr┟⑀﻿— */(Byte obyte) {
      return (char)(obyte & 0xFF);
   }

   public static boolean spr_u25CF__u233E__uFEFF__u2014_/* $VF was: spr●⌾﻿— */(Double d0) {
      return d0 != 0.0;
   }

   public static String spr_u06E9__u2440__uFEFF__u2014_/* $VF was: spr۩⑀﻿— */(Double d0, sprcta sprcta) {
      return sprssja.spr_u2508__u233E__uFEFF__u2014_/* $VF was: spr┈⌾﻿— */(d0, sprcta);
   }

   public static sprgtja spr_u25A5__u233E__uFEFF__u2014_/* $VF was: spr▥⌾﻿— */(Boolean obool) {
      throw new sprkfja(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eA!N;F3\u000f4N$[wI%@:\u000fpm8@;J6Ap\u000f#@w\b\u0013N#J\u0003F:Jp\u0001"));
   }

   public static long spr_u3020__u2440__uFEFF__u2014_/* $VF was: spr〠⑀﻿— */(String s, sprcta sprcta) {
      return s == null ? 0L : spryjha.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprcta);
   }

   public static long spr_u2242__u2440__uFEFF__u2014_/* $VF was: spr≂⑀﻿— */(sprgtja sprgtja) {
      throw new sprkfja(
         sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("~HAG[OS\u0006TGDR\u0017@EIZ\u0006\u0010bVRRr^KR\u0001\u0017RX\u0006\u0010s~HC\u0010\u0003\u0001\u0019")
      );
   }

   public static byte spr_u2158__u233E__uFEFF__u2014_/* $VF was: spr⅘⌾﻿— */(sprxrja sprxrja) {
      return spr_u21A0__u2440__uFEFF__u2014_/* $VF was: spr↠⑀﻿— */(spr_u258B__u233E__uFEFF__u2014_/* $VF was: spr▋⌾﻿— */(sprxrja));
   }

   public static byte spr_u21A0__u2440__uFEFF__u2014_/* $VF was: spr↠⑀﻿— */(Integer integer) {
      if (integer >= -128 && integer <= 127) {
         return integer.byteValue();
      } else {
         throw new sprskia(
            sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001N;Z2\u000f N$\u000f2F#G2]w[8@wC6]0Jw@%\u000f#@8\u000f$B6C;\u000f1@%\u000f6\u000f$F0A2KwM.[2\u0001")
         );
      }
   }

   public static long spr_u252C__u2440__uFEFF__u2014_/* $VF was: spr┬⑀﻿— */(Long olong) {
      return olong;
   }

   public static int spr_u246B__u2440__uFEFF__u2014_/* $VF was: spr⑫⑀﻿— */(byte[] abyte, int i, int j, char[] achar, int k) {
      throw new sprrdia();
   }

   public static String spr_u2595__u2440__uFEFF__u2014_/* $VF was: spr▕⑀﻿— */(Float f, sprcta sprcta) {
      return sprxwda.spr_u2584__u215F_/* $VF was: spr▄⅟ */(f, sprcta);
   }

   public static int spr_u2156__u233E__uFEFF__u2014_/* $VF was: spr⅖⌾﻿— */(sprgtja sprgtja) {
      throw new sprkfja(
         sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("oYPVJ^B\u0017EVUC\u0006QTXK\u0017\u0001sGCCcOZC\u0010\u0006CI\u0017\u0001~HC\u0015\u0005\u0001\u0019")
      );
   }

   public static int spr_u00A9__u2444__uFEFF__u2014_/* $VF was: spr©⑄﻿— */(Double d0) {
      return spr_u2589__u2444__uFEFF__u2014_/* $VF was: spr▉⑄﻿— */(spr_u2243__u2444__uFEFF__u2014_/* $VF was: spr≃⑄﻿— */(d0));
   }

   public static short spr_u253F__u2440__uFEFF__u2014_/* $VF was: spr┿⑀﻿— */(String s, int i) {
      if (s == null) {
         return 0;
      }

      String[] astring1 = new String[1];
      boolean flag = true;
      astring1[0] = s;
      String[] astring = astring1;
      spr_u224B__u2444__uFEFF__u2014_/* $VF was: spr≋⑄﻿— */(astring, i);
      s = astring[0];

      int j;
      try {
         j = spr_u2242__u2444__uFEFF__u2014_/* $VF was: spr≂⑄﻿— */(s, i);
      } catch (NumberFormatException numberformatexception) {
         throw new sprrpha(numberformatexception.getMessage());
      }

      if (i != 10 && j <= 65535 || j >= -32768 && j <= 32767) {
         return (short)j;
      } else {
         throw new sprskia(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("y6C\"JwX6\\wJ>[?J%\u000f#@8\u000f;N%H2\u000f8]w[8@w\\:N;CwI8]wN9\u000f\u001eA#\u001ea\u0001"));
      }
   }

   public static int spr_u201C__u2440__uFEFF__u2014_/* $VF was: spr“⑀﻿— */(Character character) {
      return character;
   }

   public static long spr_u257D__u06E9__uFEFF__u2014_/* $VF was: spr╽۩﻿— */(String s) {
      return s == null ? 0L : spryjha.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static String spr_u21C6__u2030_/* $VF was: spr⇆‰ */(String s) {
      return s;
   }

   public static float spr_u232D__u2440__uFEFF__u2014_/* $VF was: spr⌭⑀﻿— */(Boolean obool) {
      return obool ? 1.0F : 0.0F;
   }

   public static int spr_u3004__u2018_/* $VF was: spr〄‘ */(Object object) {
      return spr_u233B__u2446__uFEFF__u2014_/* $VF was: spr⌻⑆﻿— */(object, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static byte spr_u2444__u2440__uFEFF__u2014_/* $VF was: spr⑄⑀﻿— */(Float f) {
      return spr_u25A9__u2444__uFEFF__u2014_/* $VF was: spr▩⑄﻿— */((double)f.floatValue());
   }

   public static short spr_u201C__u2019_/* $VF was: spr“’ */(Object object) {
      return spr_u00AE__u2440__uFEFF__u2014_/* $VF was: spr®⑀﻿— */(object, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static sprxrja spr_u21AE__u2440__uFEFF__u2014_/* $VF was: spr↮⑀﻿— */(sprxrja sprxrja) {
      return sprxrja;
   }

   public static char spr_u2579__u2440__uFEFF__u2014_/* $VF was: spr╹⑀﻿— */(Byte obyte) {
      if (obyte < 0) {
         throw new sprskia(
            sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("pVJBC\u0017QVU\u0017C^R_CE\u0006CIX\u0006[GEAR\u0006XT\u0017RXI\u0017UZG[J\u0017@XT\u0017G\u0017E_GEGTRRT\u0019")
         );
      } else {
         return (char)obyte.byteValue();
      }
   }

   public static byte spr_u322E__u20DE__u2440__uFEFF__u2014_/* $VF was: spr㈮⃞⑀﻿— */(Float f) {
      return spr_u25A2__u2444__uFEFF__u2014_/* $VF was: spr▢⑄﻿— */((double)f.floatValue());
   }

   public static boolean spr_u2586__u2440__uFEFF__u2014_/* $VF was: spr▆⑀﻿— */(Boolean obool) {
      return obool;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int spr_u2594__u2440__uFEFF__u2014_/* $VF was: spr▔⑀﻿— */(Object object, sprcta sprcta) {
      if (object == null) {
         return 0;
      }

      switch (sprhmja.spr_u2031_[spr_u233E__u2022_/* $VF was: spr⌾• */(object).ordinal()]) {
         case 1:

            return spr_u2327__u2440__uFEFF__u2014_/* $VF was: spr⌧⑀﻿— */((Boolean)object);
         case 2:
            return spr_u201C__u2440__uFEFF__u2014_/* $VF was: spr“⑀﻿— */((Character)object);
         case 3:
            return spr_u2579__u2444__uFEFF__u2014_/* $VF was: spr╹⑄﻿— */((Byte)object);
         case 4:
            return spr_u25A1__u2444__uFEFF__u2014_/* $VF was: spr□⑄﻿— */((Short)object);
         case 5:
            return spr_u2444__u2444__uFEFF__u2014_/* $VF was: spr⑄⑄﻿— */((Integer)object);
         case 6:
            return spr_u215F__u233E__uFEFF__u2014_/* $VF was: spr⅟⌾﻿— */((Long)object);
         case 7:
            return spr_u2540__u2444__uFEFF__u2014_/* $VF was: spr╀⑄﻿— */((Float)object);
         case 8:
            return spr_u2243__u2444__uFEFF__u2014_/* $VF was: spr≃⑄﻿— */((Double)object);
         case 9:
            return spr_u258B__u233E__uFEFF__u2014_/* $VF was: spr▋⌾﻿— */((sprxrja)object);
         case 10:
            return spr_u2156__u233E__uFEFF__u2014_/* $VF was: spr⅖⌾﻿— */((sprgtja)object);
         case 11:
            return spr_u2521__u2446__uFEFF__u2014_/* $VF was: spr┡⑆﻿— */((String)object, sprcta);
         default:
            return ((sprdva)object).spr_u203B__u201C_/* $VF was: spr※“ */(sprcta);
      }
   }

   public static sprgtja spr_u2592__u233E__uFEFF__u2014_/* $VF was: spr▒⌾﻿— */(Float f) {
      throw new sprkfja(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eA!N;F3\u000f4N$[wI%@:\u000fpi;@6[p\u000f#@w\b\u0013N#J\u0003F:Jp\u0001"));
   }

   public static long spr_u2121__u233E__uFEFF__u2014_/* $VF was: spr℡⌾﻿— */(Integer integer) {
      return integer.intValue();
   }

   public static long spr_u232B__u2440__uFEFF__u2014_/* $VF was: spr⌫⑀﻿— */(String s, int i) {
      if (s == null) {
         return 0L;
      }

      String[] astring1 = new String[1];
      boolean flag = true;
      astring1[0] = s;
      String[] astring = astring1;
      spr_u224B__u2444__uFEFF__u2014_/* $VF was: spr≋⑄﻿— */(astring, i);
      if ((s = astring[0]).startsWith("-")) {
         throw new sprskia();
      }

      try {
         if (s.startsWith("+")) {
            s = s.substring(1);
         }

         return Long.parseLong(s, i);
      } catch (NumberFormatException numberformatexception) {
         throw new sprrpha(numberformatexception.getMessage());
      }
   }

   public static sprxrja spr_u2515__u2440__uFEFF__u2014_/* $VF was: spr┕⑀﻿— */(String s, sprcta sprcta) {
      return s == null ? sprxrja.spr_u00A7_ : sprxrja.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 111, sprcta);
   }

   public static char spr_u2510__u2440__uFEFF__u2014_/* $VF was: spr┐⑀﻿— */(sprxrja sprxrja) {
      throw new sprkfja(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("oYPVJ^B\u0017EVUC\u0006QTXK\u0017\u0001sCTOZG[\u0001\u0017RX\u0006\u0010e_GE\u0001\u0019"));
   }

   public static float spr_u2153__u2440__uFEFF__u2014_/* $VF was: spr⅓⑀﻿— */(Character character) {
      throw new sprkfja(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eA!N;F3\u000f4N$[wI%@:\u000fpl?N%N4[2]p\u000f#@w\b\u0004F9H;Jp\u0001"));
   }

   public static String spr_u00A7__u2440__uFEFF__u2014_/* $VF was: spr§⑀﻿— */(short i, int j) {
      if (j != 2 && j != 8 && j != 10 && j != 16) {
         throw new sprquha(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("~HAG[OS\u0006uGDC\u0019"));
      }

      String s = Integer.toString(i, j);
      if (j != 10 && s.startsWith("-")) {
         s = s.substring(1);
      }

      return s;
   }

   public static String spr_u2046__u2440__uFEFF__u2014_/* $VF was: spr⁆⑀﻿— */(sprgtja sprgtja, sprcta sprcta) {
      return sprgtja.spr_u21A1__u00A7_/* $VF was: spr↡§ */((String)null, sprcta);
   }

   public static boolean spr_u2154__u233E__uFEFF__u2014_/* $VF was: spr⅔⌾﻿— */(Float f) {
      return f != 0.0F;
   }

   public static boolean spr_u00B6__u2444__uFEFF__u2014_/* $VF was: spr¶⑄﻿— */(Long olong) {
      return olong != 0L;
   }

   public static int spr_u2584__u2440__uFEFF__u2014_/* $VF was: spr▄⑀﻿— */(Byte obyte) {
      if (obyte < 0) {
         throw new sprskia(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("y6C\"JwX6\\wJ>[?J%\u000f#@8\u000f;N%H2\u000f8]w[8@w\\:N;CwI8]wNwz\u001eA#\u001ea\u0001"));
      } else {
         return obyte;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String spr_u2534__u2440__uFEFF__u2014_/* $VF was: spr┴⑀﻿— */(Object object, sprcta sprcta) {
      if (object == null) {
         return sprraia.spr_u201D_;
      }

      switch (sprhmja.spr_u2031_[spr_u233E__u2022_/* $VF was: spr⌾• */(object).ordinal()]) {
         case 1:

            return spr_u253D__u2440__uFEFF__u2014_/* $VF was: spr┽⑀﻿— */((Boolean)object, sprcta);
         case 2:
            return spr_u2586__u2444__uFEFF__u2014_/* $VF was: spr▆⑄﻿— */((Character)object, sprcta);
         case 3:
            return spr_u215B__u2444__uFEFF__u2014_/* $VF was: spr⅛⑄﻿— */((Byte)object, sprcta);
         case 4:
            return spr_u244A__u2446__uFEFF__u2014_/* $VF was: spr⑊⑆﻿— */((Short)object, sprcta);
         case 5:
            return spr_u2449__u2446__uFEFF__u2014_/* $VF was: spr⑉⑆﻿— */((Integer)object, sprcta);
         case 6:
            return spr_u2444__u2446__uFEFF__u2014_/* $VF was: spr⑄⑆﻿— */((Long)object, sprcta);
         case 7:
            return spr_u2595__u2440__uFEFF__u2014_/* $VF was: spr▕⑀﻿— */((Float)object, sprcta);
         case 8:
            return spr_u06E9__u2440__uFEFF__u2014_/* $VF was: spr۩⑀﻿— */((Double)object, sprcta);
         case 9:
            return spr_u203C__u2446__uFEFF__u2014_/* $VF was: spr‼⑆﻿— */((sprxrja)object, sprcta);
         case 10:
            return spr_u2046__u2440__uFEFF__u2014_/* $VF was: spr⁆⑀﻿— */((sprgtja)object, sprcta);
         case 11:
            return spr_u21A1__u00A7_/* $VF was: spr↡§ */((String)object, sprcta);
         default:
            sprdva sprdva;
            if ((sprdva = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprdva.class)) != null) {
               return sprdva.spr_u2586__u201C_/* $VF was: spr▆“ */(sprcta);
            } else {
               sprlda sprlda;
               if ((sprlda = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprlda.class)) != null) {
                  return sprlda.spr_u21A1__u00A7_/* $VF was: spr↡§ */(null, sprcta);
               } else {
                  return object != null ? object.toString() : sprraia.spr_u201D_;
               }
            }
      }
   }

   public static float spr_u251B__u2440__uFEFF__u2014_/* $VF was: spr┛⑀﻿— */(Short oshort) {
      return oshort.shortValue();
   }

   public static void spr_u2109__u215E_(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprpkja.spr_u203C_;
      byte[] recoveredValue1 = recoveredValue0;
      byte recoveredValue2 = arg0[arg1];
      int recoveredValue3 = (recoveredValue2 & 255);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (arg1 + 1);
      byte recoveredValue6 = arg0[recoveredValue5];
      int recoveredValue7 = (recoveredValue6 & 255);
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = (arg1 + 2);
      byte recoveredValue10 = arg0[recoveredValue9];
      int recoveredValue11 = (recoveredValue10 & 255);
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = (recoveredValue4 >> 2);
      byte recoveredValue14 = recoveredValue1[recoveredValue13];
      arg3[arg4] = recoveredValue14;
      int recoveredValue15 = (arg4 + 1);
      int recoveredValue16 = (recoveredValue4 << 4);
      int recoveredValue17 = (recoveredValue16 & 48);
      int recoveredValue18 = (recoveredValue8 >> 4);
      int recoveredValue19 = (recoveredValue17 | recoveredValue18);
      byte recoveredValue20 = recoveredValue1[recoveredValue19];
      arg3[recoveredValue15] = recoveredValue20;
      int recoveredValue21 = (arg4 + 2);
      int recoveredValue22 = (recoveredValue8 << 2);
      int recoveredValue23 = (recoveredValue22 & 60);
      int recoveredValue24 = (recoveredValue12 >> 6);
      int recoveredValue25 = (recoveredValue23 | recoveredValue24);
      byte recoveredValue26 = recoveredValue1[recoveredValue25];
      arg3[recoveredValue21] = recoveredValue26;
      int recoveredValue27 = (arg4 + 3);
      int recoveredValue28 = (recoveredValue12 & 63);
      byte recoveredValue29 = recoveredValue1[recoveredValue28];
      arg3[recoveredValue27] = recoveredValue29;
      return;
   }

   public static double spr_u2021__u2440__uFEFF__u2014_/* $VF was: spr‡⑀﻿— */(sprxrja sprxrja) {
      return sprxrja.spr_u257D__u2440__uFEFF__u2014_/* $VF was: spr╽⑀﻿— */(sprxrja);
   }

   public static byte spr_u2546__u2440__uFEFF__u2014_/* $VF was: spr╆⑀﻿— */(Long olong) {
      if (spryjha.spr_u232E__u21AE__uFEFF__u2014_/* $VF was: spr⌮↮﻿— */(olong, 127L) > 0) {
         throw new sprskia(
            sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "pVJBC\u0017QVU\u0017C^R_CE\u0006CIX\u0006[GEAR\u0006XT\u0017RXI\u0017UZG[J\u0017@XT\u0017G\u0017U^AYCS\u0006U_CC\u0019"
            )
         );
      } else {
         return olong.byteValue();
      }
   }

   public static float spr_u06E9__u2444__uFEFF__u2014_/* $VF was: spr۩⑄﻿— */(Byte obyte) {
      return obyte.byteValue();
   }

   public static long spr_u2555__u2440__uFEFF__u2014_/* $VF was: spr╕⑀﻿— */(Long olong) {
      return olong;
   }

   public static sprgtja spr_u251D__u2440__uFEFF__u2014_/* $VF was: spr┝⑀﻿— */(Short oshort) {
      throw new sprkfja(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eA!N;F3\u000f4N$[wI%@:\u000fp|?@%[p\u000f#@w\b\u0013N#J\u0003F:Jp\u0001"));
   }

   public static boolean spr_u253F__u2018_/* $VF was: spr┿‘ */(Object object) {
      return spr_u2541__u2444__uFEFF__u2014_/* $VF was: spr╁⑄﻿— */(object, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static sprxrja spr_u3180__u233E__uFEFF__u2014_/* $VF was: sprㆀ⌾﻿— */(Integer integer) {
      return sprxrja.spr_u253A__u2440__uFEFF__u2014_/* $VF was: spr┺⑀﻿— */(integer);
   }

   public static sprxrja spr_u252D__u2018_/* $VF was: spr┭‘ */(Object object) {
      return object != null ? spr_u2519__u2446__uFEFF__u2014_/* $VF was: spr┙⑆﻿— */(object, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */()) : sprxrja.spr_u00A7_;
   }

   public static double spr_u2513__u2440__uFEFF__u2014_/* $VF was: spr┓⑀﻿— */(Byte obyte) {
      return obyte & 0xFF;
   }

   public static long spr_u2538__u2440__uFEFF__u2014_/* $VF was: spr┸⑀﻿— */(sprgtja sprgtja) {
      throw new sprkfja(
         sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("~HAG[OS\u0006TGDR\u0017@EIZ\u0006\u0010bVRRr^KR\u0001\u0017RX\u0006\u0010s~HC\u0015\u0005\u0001\u0019")
      );
   }

   public static long spr_u00AC__u2440__uFEFF__u2014_/* $VF was: spr¬⑀﻿— */(Long olong) {
      if (spryjha.spr_u232E__u21AE__uFEFF__u2014_/* $VF was: spr⌮↮﻿— */(olong, Long.MAX_VALUE) > 0) {
         throw new sprskia();
      } else {
         return olong;
      }
   }

   public static String spr_u25CD__u233E__uFEFF__u2014_/* $VF was: spr◍⌾﻿— */(Byte obyte) {
      return spr_u21A0__u2446__uFEFF__u2014_/* $VF was: spr↠⑆﻿— */(obyte, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static float spr_u215C__u233E__uFEFF__u2014_/* $VF was: spr⅜⌾﻿— */(sprxrja sprxrja) {
      return sprxrja.spr_u2556__u2440__uFEFF__u2014_/* $VF was: spr╖⑀﻿— */(sprxrja);
   }

   public static sprxrja spr_u3028__uFE3C__uFEFF__u2014_/* $VF was: spr〨︼﻿— */(String s) {
      return s == null ? sprxrja.spr_u00A7_ : sprxrja.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public static int spr_u2327__u2440__uFEFF__u2014_/* $VF was: spr⌧⑀﻿— */(Boolean obool) {
      return obool ? 1 : 0;
   }

   public static String spr_u253D__u2440__uFEFF__u2014_/* $VF was: spr┽⑀﻿— */(Boolean obool, sprcta sprcta) {
      return sprrwja.spr_u2159__u215F_/* $VF was: spr⅙⅟ */(obool);
   }

   public static long spr_u2539__u2440__uFEFF__u2014_(java.lang.String arg0, com.spire.presentation.packages.sprcta arg1) {
      if (arg0 != null) {
         com.spire.presentation.packages.sprxrja recoveredValue0 = com.spire.presentation.packages.sprxrja.spr_u251E__u2512_((java.lang.String)(arg0));
         com.spire.presentation.packages.sprxrja recoveredValue1 = recoveredValue0;
         com.spire.presentation.packages.sprxrja recoveredValue2 = com.spire.presentation.packages.sprxrja.spr_u2525__u2440__uFEFF__u2014_((long)(9223372036854775807L));
         int recoveredValue3 = com.spire.presentation.packages.sprxrja.spr_u2020__u2444__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue0), (com.spire.presentation.packages.sprxrja)(recoveredValue2));
         if (recoveredValue3 > 0) {
            com.spire.presentation.packages.sprskia recoveredValue5 = new com.spire.presentation.packages.sprskia();
            throw recoveredValue5;
         } else {
            com.spire.presentation.packages.sprxrja recoveredValue6 = com.spire.presentation.packages.sprxrja.spr_u2525__u2440__uFEFF__u2014_((long)(-9223372036854775808L));
            int recoveredValue7 = com.spire.presentation.packages.sprxrja.spr_u2020__u2444__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue1), (com.spire.presentation.packages.sprxrja)(recoveredValue6));
            if (recoveredValue7 >= 0) {
               long recoveredValue8 = com.spire.presentation.packages.sprraja.spr_u25A1__u215A_((java.lang.String)(arg0), (int)(7), (com.spire.presentation.packages.sprcta)(arg1));
               return (long)(recoveredValue8);
            } else {
               com.spire.presentation.packages.sprskia recoveredValue10 = new com.spire.presentation.packages.sprskia();
               throw recoveredValue10;
            }
         }
      } else {
         return (long)(0L);
      }
   }

   public static long spr_u233B__u2440__uFEFF__u2014_/* $VF was: spr⌻⑀﻿— */(Boolean obool) {
      return obool ? 1L : 0L;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int spr_u250A__u2440__uFEFF__u2014_/* $VF was: spr┊⑀﻿— */(Object object) {
      if (object == null) {
         throw new sprkyja("value");
      }

      switch (sprhmja.spr_u2031_[spr_u233E__u2022_/* $VF was: spr⌾• */(object).ordinal()]) {
         case 1:

            return 3;
         case 2:
            return 4;
         case 3:
            return 6;
         case 4:
            return 7;
         case 5:
            return 9;
         case 6:
            return 11;
         case 7:
            return 13;
         case 8:
            return 14;
         case 9:
            return 15;
         case 10:
            return 16;
         case 11:
            return 18;
         case 12:
            return 1;
         default:
            throw new sprrdia();
      }
   }

   public static byte spr_u253C__u2440__uFEFF__u2014_/* $VF was: spr┼⑀﻿— */(sprxrja sprxrja) {
      return spr_u250E__u2444__uFEFF__u2014_/* $VF was: spr┎⑄﻿— */(spr_u258B__u233E__uFEFF__u2014_/* $VF was: spr▋⌾﻿— */(sprxrja));
   }

   public static float spr_u250E__u2440__uFEFF__u2014_/* $VF was: spr┎⑀﻿— */(String s, sprcta sprcta) {
      return s == null ? 0.0F : sprpaia.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 231, sprcta);
   }

   public static String spr_u3028__u233E__uFEFF__u2014_/* $VF was: spr〨⌾﻿— */(sprgtja sprgtja) {
      return spr_u2046__u2440__uFEFF__u2014_/* $VF was: spr⁆⑀﻿— */(sprgtja, sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   private static sprduja spr_u233E__u2022_(Object arg0) {
      sprduja[] var1;
      int var2 = (var1 = sprduja.values()).length;

      int var3;
      for(int var10000 = var3 = 0; var10000 < var2; var10000 = var3) {
         sprduja var4;
         if (sprduja.spr_u2501__u2440__uFEFF__u2014_(var4 = var1[var3]).equals(arg0.getClass())) {
            return var4;
         }

         ++var3;
      }

      return sprduja.spr_u00A9_;
   }

   private static void spr_u224B__u2444__uFEFF__u2014_(String[] arg0, int arg1) {
      if (arg1 != 2 && arg1 != 8 && arg1 != 10 && arg1 != 16) {
         throw new sprquha(sprwfq.spr_u2156__u201C_("f9Y6C>Kwm6\\2\u0001"));
      } else if (arg0[0].equals("")) {
         throw new sprawja("value");
      } else if (arg1 != 10 && arg0[0].startsWith("-")) {
         throw new sprquha("value");
      } else {
         if (arg1 == 16) {
            if (arg0[0].startsWith("+")) {
               arg0[0] = arg0[0].substring(1);
            }

            if (arg0[0].startsWith(sprrgo.spr_u2156__u201C_("\u0016o")) || arg0[0].startsWith(sprwfq.spr_u2156__u201C_("gW"))) {
               arg0[0] = arg0[0].substring(2);
            }
         }

      }
   }

   private static Object spr_u2528__u2446__uFEFF__u2014_(Object arg0, sprvfia arg1, sprcta arg2, boolean arg3) {
      if (arg0 == null) {
         if (arg1 != null && arg1.spr_u233E__u21A1__uFEFF__u2014_()) {
            throw new sprkfja(sprwfq.spr_u2156__u201C_("a\"C;\u000f8M=J4[wL6AwA8[wM2\u000f4@9Y2]#J3\u000f#@wNwY6C\"Jw[._2\u0001"));
         } else {
            return null;
         }
      } else if (arg1 == null) {
         throw new sprkfja(sprrgo.spr_u2156__u201C_("eVHYIC\u0006TGDR\u0017RX\u0006SCDR^HVR^IY\u0006C_GC\u0019"));
      } else if (spresca.spr_u258F__u2157_(arg0.getClass()) == arg1) {
         return arg0;
      } else if (arg1 == null) {
         throw new sprkyja();
      } else if (arg1 == spr_u3020__u222E__uFEFF__u2014_(1)) {
         return arg0;
      } else if (arg1 == spr_u3020__u222E__uFEFF__u2014_(2)) {
         throw new sprkfja(sprwfq.spr_u2156__u201C_("\u0014N9A8[wL6\\#\u000f#@wk\u0015a\"C;\u0003wF#\b$\u000f9@#\u000f\u001el8A!J%[>M;J"));
      } else if (arg1 == spr_u3020__u222E__uFEFF__u2014_(3)) {
         return spr_u253F__u2018_(arg0);
      } else if (arg1 == spr_u3020__u222E__uFEFF__u2014_(4)) {
         return spr_u222F__u2019_(arg0);
      } else if (arg1 == spr_u3020__u222E__uFEFF__u2014_(5)) {
         return spr_u232C__u2019_(arg0);
      } else if (arg1 == spr_u3020__u222E__uFEFF__u2014_(6)) {
         return spr_u252C__u2018_(arg0);
      } else if (arg1 == spr_u3020__u222E__uFEFF__u2014_(7)) {
         return spr_u201C__u2019_(arg0);
      } else if (arg1 == spr_u3020__u222E__uFEFF__u2014_(8)) {
         return spr_u3004__u2018_(arg0);
      } else if (arg1 == spr_u3020__u222E__uFEFF__u2014_(9)) {
         return spr_u25A4__u2019_(arg0);
      } else if (arg1 == spr_u3020__u222E__uFEFF__u2014_(10)) {
         return spr_u2535__u2019_(arg0);
      } else if (arg1 == spr_u3020__u222E__uFEFF__u2014_(11)) {
         return spr_u250B__u2018_(arg0);
      } else if (arg1 == spr_u3020__u222E__uFEFF__u2014_(12)) {
         return spr_u201C__u201D_(arg0);
      } else if (arg1 == spr_u3020__u222E__uFEFF__u2014_(13)) {
         return spr_u00A7__u2019_(arg0);
      } else if (arg1 == spr_u3020__u222E__uFEFF__u2014_(14)) {
         return spr_u250A__u2019_(arg0);
      } else if (arg1 == spr_u3020__u222E__uFEFF__u2014_(15)) {
         return spr_u252D__u2018_(arg0);
      } else if (arg1 == spr_u3020__u222E__uFEFF__u2014_(16)) {
         return spr_u2556__u2019_(arg0);
      } else if (arg1 == spr_u3020__u222E__uFEFF__u2014_(18)) {
         return spr_u2444__u2019_(arg0);
      } else if (arg3) {
         return arg0;
      } else {
         throw new sprkfja((new StringBuilder()).insert(0, sprrgo.spr_u2156__u201C_("aG[SR\u0006^U\u0017HXR\u0017G\u0017EXHACER^D[C\u0017IULREC\u001c\u0017")).append(spresca.spr_u258F__u2157_(arg0.getClass()).toString()).append(sprwfq.spr_u2156__u201C_("w[8\u000f")).append(arg1.spr_u2551__u250C_()).toString());
      }
   }

   private static int spr_u2242__u2444__uFEFF__u2014_(String arg0, int arg1) {
      if (arg0.startsWith("+")) {
         arg0 = arg0.substring(1);
      }

      return Integer.parseInt(arg0, arg1);
   }

   private static sprvfia spr_u3020__u222E__uFEFF__u2014_(int arg0) {
      switch (arg0) {
         case 0:
         case 17:

            return null;
         case 1:
            return spresca.spr_u258F__u2157_(Object.class);
         case 2:
            return spresca.spr_u258F__u2157_(sprvtja.class);
         case 3:
            return spresca.spr_u258F__u2157_(Boolean.class);
         case 4:
            return spresca.spr_u258F__u2157_(sprmbka.class);
         case 5:
         case 6:
            return spresca.spr_u258F__u2157_(Byte.class);
         case 7:
         case 8:
            return spresca.spr_u258F__u2157_(Short.class);
         case 9:
         case 10:
            return spresca.spr_u258F__u2157_(Integer.class);
         case 11:
         case 12:
            return spresca.spr_u258F__u2157_(Long.class);
         case 13:
            return spresca.spr_u258F__u2157_(Float.class);
         case 14:
            return spresca.spr_u258F__u2157_(Double.class);
         case 15:
            return spresca.spr_u258F__u2157_(sprxrja.class);
         case 16:
            return spresca.spr_u258F__u2157_(sprgtja.class);
         case 18:
            return spresca.spr_u258F__u2157_(String.class);
         default:
            throw new sprquha(sprwfq.spr_u2156__u201C_("#V'J\u0014@3J"));
      }
   }
}
