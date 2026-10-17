package com.spire.presentation.packages;

import java.util.Iterator;
import java.util.Map.Entry;

@sprtea
public class sprten {
   private static sprvrx spr_u2031_ = new sprvrx();

   public static void spr_u253D__u2505_/* $VF was: spr┽┅ */(sprlnga sprlnga) {
      if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
         sprlnga sprlngax = sprlnga;

         while (sprlngax.spr_u2586__u2122_/* $VF was: spr▆™ */() == 13) {
            sprlngax = sprlnga;
            sprlnga.spr_u00A7_/* $VF was: spr§ */();
         }
      }
   }

   public static sprnmga spr_u25A7__u2505_/* $VF was: spr▧┅ */(sprtbja sprtbja, boolean i) {
      sprvmga sprvmga = new sprvmga();
      sprvmga.spr_u2583__u2030__uFEFF__u2014_/* $VF was: spr▃‰﻿— */((boolean)i);
      return sprnmga.spr_u2511__u2030__uFEFF__u2014_/* $VF was: spr┑‰﻿— */(sprtbja, sprvmga);
   }

   public static sprnmga spr_u215A__u2504_/* $VF was: spr⅚┄ */(spreen spreen, sprszca sprszca) {
      sprvmga sprvmga = new sprvmga();
      sprvmga.spr_u2585__u2515_/* $VF was: spr▅┕ */(sprszca);
      return sprnmga.spr_u2557__u2030__uFEFF__u2014_/* $VF was: spr╗‰﻿— */(spreen, sprvmga);
   }

   @sprtea
   public static sprniga spr_u2449__u2505_/* $VF was: spr⑉┅ */(spreen spreen, sprcip sprcip) {
      sprylha sprylha = new sprylha();
      sprpiga sprpiga = new sprpiga(sprylha);
      if (sprcip != null) {
         Iterator iterator = sprcip.spr_u257C__u00AC_/* $VF was: spr╼¬ */().iterator();

         label25:
         while (true) {
            Iterator iterator1 = iterator;

            while (true) {
               if (!iterator1.hasNext()) {
                  break label25;
               }

               String s;
               if (!spr_u2586__u2504_/* $VF was: spr▆┄ */(s = (String)iterator.next())) {
                  if (!sprpiga.spr_u2546__u203B__uFEFF__u2014_/* $VF was: spr╆※﻿— */(s)) {
                     sprpiga.spr_u2122__u2591_/* $VF was: spr™░ */(s, sprcip.spr_u251A_/* $VF was: spr┚ */(s));
                  }
                  break;
               }

               iterator1 = iterator;
            }
         }
      }

      sprscha sprscha = new sprscha(sprylha, sprpiga, null, 1);
      sprniga sprniga = new sprniga(spreen, 9, sprscha);
      sprniga.spr_u253F__u253B_/* $VF was: spr┿┻ */(null);
      return sprniga;
   }

   public static sprlnga spr_u2154__u2504_/* $VF was: spr⅔┄ */(spreen spreen, boolean i) {
      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      sprlnga sprlngax = sprlnga.spr_u2546__u2030__uFEFF__u2014_/* $VF was: spr╆‰﻿— */(spreen);
      if (i) {
         sprlnga sprlngax__local72_18 = sprlngax;

         while (sprlngax__local72_18.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
            sprlngax__local72_18 = sprlngax__local72_18;
            sprlngax__local72_18.spr_u00A7_/* $VF was: spr§ */();
         }
      }

      return sprlngax;
   }

   public static sprlnga spr_u3020__u2504_/* $VF was: spr〠┄ */(spreen spreen) {
      return spr_u2154__u2504_/* $VF was: spr⅔┄ */(spreen, true);
   }

   @sprtea
   public static sprniga spr_u2155__u2505_/* $VF was: spr⅕┅ */(spreen spreen, spralq spralq) {
      sprylha sprylha = new sprylha();
      sprpiga sprpiga = new sprpiga(sprylha);
      if (spralq != null) {
         for (Object __recoveredObject92 : spralq.keySet()) { String s = (String)__recoveredObject92;
            if (!sprpiga.spr_u2546__u203B__uFEFF__u2014_/* $VF was: spr╆※﻿— */(s)) {
               sprpiga.spr_u2122__u2591_/* $VF was: spr™░ */(s, (String)spralq.get(s));
            }
         }
      }

      sprscha sprscha = new sprscha(sprylha, sprpiga, null, 1);
      sprniga sprniga = new sprniga(spreen, 9, sprscha);
      sprniga.spr_u253F__u253B_/* $VF was: spr┿┻ */(null);
      return sprniga;
   }

   public static sprqwq spr_u3028__u2504_/* $VF was: spr〨┄ */(sprkgr sprkgr, String s) {
      sprkgr sprkgrx;
      for (sprkgr sprkgrxx = sprkgrx = sprkgr.spr_u2500__u253B_/* $VF was: spr─┻ */(); sprkgrxx != null; sprkgrxx = sprkgrx = sprkgrx.spr_u2122__u250A_/* $VF was: spr™┊ */()) {
         if (sprkgrx.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1 && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprkgrx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), s)) {
            return (sprqwq)sprkgrx;
         }
      }

      return null;
   }

   public static String spr_u2154__u2505_/* $VF was: spr⅔┅ */(sprniga sprniga) {
      return spr_u06E9__u2505_/* $VF was: spr۩┅ */(sprniga, null, null);
   }

   public static boolean spr_u258D__u2504_/* $VF was: spr▍┄ */(int i, sprkgr sprkgr) {
      return sprkgr.spr_u2586__u2122_/* $VF was: spr▆™ */() == i;
   }

   public static sprpdja spr_u250C__u2505_/* $VF was: spr┌┅ */(sprlnga sprlnga) {
      sprpdja sprpdja = new sprpdja();
      sprnmga sprnmga = spr_u215A__u2504_/* $VF was: spr⅚┄ */(sprpdja, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */());
      sprnmga.spr_u2593__u25A8_/* $VF was: spr▓▨ */(sprlnga, false);
      sprnmga.spr_u222D__u00AE_/* $VF was: spr∭® */();
      sprpdja.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      return sprpdja;
   }

   public static String spr_u215C__u2504_/* $VF was: spr⅜┄ */(String s) {
      StringBuilder stringbuilder = new StringBuilder();

      int i;
      for (int j = i = 0; j < s.length(); j = ++i) {
         char c0;
         switch (c0 = s.charAt(i)) {
            case '&':

               sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, spruzf.spr_u2156__u201C_/* $VF was: spr⅖“ */("Qo\u001a~L"));
               break;
            case '<':
               sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, spruzf.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u001bzL"));
               break;
            case '>':
               sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005fW:"));
               break;
            case ' ':
               sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\"[`\u0013:"));
               break;
            default:
               stringbuilder.append(c0);
         }
      }

      return stringbuilder.toString();
   }

   public static java.lang.String spr_u06E9__u2505_(com.spire.presentation.packages.sprniga arg0, com.spire.presentation.packages.sprdu arg1, com.spire.presentation.packages.sprfbn arg2) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2586__u2122_();
      if (!(recoveredValue0 == 1)) {
         java.lang.String recoveredValue1 = "";
         return (java.lang.String)(recoveredValue1);
      }
      if (arg2 != null) {
         java.lang.StringBuilder recoveredValue3 = new java.lang.StringBuilder();
         java.lang.StringBuilder recoveredValue4 = recoveredValue3;
         com.spire.presentation.packages.sprten.spr_u2510__u2505_((com.spire.presentation.packages.sprniga)(arg0), (java.lang.StringBuilder)(recoveredValue4), (com.spire.presentation.packages.sprdu)(arg1), (com.spire.presentation.packages.sprfbn)(arg2));
         boolean recoveredValue5 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u00A7_();
         java.lang.String recoveredValue6 = ((java.lang.StringBuilder)(recoveredValue4)).toString();
         return (java.lang.String)(recoveredValue6);
      } else {
         com.spire.presentation.packages.sprfbn recoveredValue8 = new com.spire.presentation.packages.sprfbn((com.spire.presentation.packages.sprfbn)(null));
         com.spire.presentation.packages.sprfbn recoveredValue9 = recoveredValue8;
         java.lang.StringBuilder recoveredValue11 = new java.lang.StringBuilder();
         java.lang.StringBuilder recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.sprten.spr_u2510__u2505_((com.spire.presentation.packages.sprniga)(arg0), (java.lang.StringBuilder)(recoveredValue12), (com.spire.presentation.packages.sprdu)(arg1), (com.spire.presentation.packages.sprfbn)(recoveredValue9));
         boolean recoveredValue13 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u00A7_();
         java.lang.String recoveredValue14 = ((java.lang.StringBuilder)(recoveredValue12)).toString();
         return (java.lang.String)(recoveredValue14);
      }
   }

   public static sprnmga spr_u2042__u2505_/* $VF was: spr⁂┅ */(sprtbja sprtbja) {
      sprvmga sprvmga = new sprvmga();
      return sprnmga.spr_u2511__u2030__uFEFF__u2014_/* $VF was: spr┑‰﻿— */(sprtbja, sprvmga);
   }

   public static void spr_u253A__u2505_/* $VF was: spr┺┅ */(sprqwq sprqwq, spreen spreen) {
      sprgmga sprgmga = new sprgmga(spreen, new sprkfha(false));
      if (sprqwq.spr_u25D0__u253A_/* $VF was: spr◐┺ */() != null && sprqwq.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2500__u253B_/* $VF was: spr─┻ */() instanceof sprwtga) {
         ((sprwtga)sprqwq.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2500__u253B_/* $VF was: spr─┻ */()).spr_u2589__u253A_/* $VF was: spr▉┺ */(sprgmga);
      }

      sprqwq.spr_u2589__u253A_/* $VF was: spr▉┺ */(sprgmga);
      sprgmga.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   public static void spr_u2539__u2504_/* $VF was: spr┹┄ */(sprywq sprywq, spreen spreen) {
      sprywq.spr_uFE34__u00AC_/* $VF was: spr︴¬ */(spreen);
   }

   public static void spr_u258C__u2505_/* $VF was: spr▌┅ */(String s) {
      sprywq sprywq = new sprywq();
      sprywq.spr_u253F__u253B_/* $VF was: spr┿┻ */(null);
      sprywq.spr_u2584__u253B_/* $VF was: spr▄┻ */(s);
   }

   public static sprywq spr_u2533__u2505_/* $VF was: spr┳┅ */(spreen spreen, boolean i) {
      sprywq sprywq = new sprywq();
      sprywq.spr_u253C__u253B_/* $VF was: spr┼┻ */((boolean)i);
      sprywq.spr_u25D1__u251F_/* $VF was: spr◑┟ */(spreen);
      return sprywq;
   }

   public static sprywq spr_u3004__u2505_/* $VF was: spr〄┅ */(String s, boolean i) {
      sprywq sprywq = new sprywq();
      sprywq.spr_u253C__u253B_/* $VF was: spr┼┻ */((boolean)i);
      sprywq.spr_u224B__u253B_/* $VF was: spr≋┻ */(s);
      return sprywq;
   }

   public static String spr_u322F__u20E0__u2504_/* $VF was: spr㈯⃠┄ */(sprywq sprywq) {
      return sprywq.spr_u2157__u253A_/* $VF was: spr⅗┺ */();
   }

   public static sprvz spr_u2551__u2504_/* $VF was: spr║┄ */(sprqwq sprqwq, String s, spralq spralq) {
      sprpiga sprpiga = new sprpiga(new sprylha());
      Iterator iterator;
      if (spralq != null) {
         for (Iterator iterator3 = iterator = spralq.entrySet().iterator(); iterator3.hasNext(); iterator3 = iterator) {
            sprnyja sprnyja = (sprnyja)iterator.next();
            sprpiga.spr_u2122__u2591_/* $VF was: spr™░ */((String)sprnyja.getKey(), (String)sprnyja.getValue());
         }
      } else {
         spr_u2508__u2505_/* $VF was: spr┈┅ */(sprpiga, sprqwq, s);
      }

      sprnxga sprnxga = sprqwq.spr_u2543__u253B_/* $VF was: spr╃┻ */(s, sprpiga);
      sprwvn sprwvn = new sprwvn();
      Iterator iterator1;
      Iterator iterator2 = iterator1 = sprnxga.iterator();

      while (iterator2.hasNext()) {
         sprkgr sprkgr = (sprkgr)iterator1.next();
         iterator2 = iterator1;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprkgr);
      }

      return sprwvn;
   }

   public static sprgmga spr_u2582__u2505_/* $VF was: spr▂┅ */(spreen spreen, sprszca sprszca) {
      sprmcja sprmcja;
      (sprmcja = new sprmcja(spreen, sprszca)).spr_u224C__u2326__uFEFF__u2014_/* $VF was: spr≌⌦﻿— */("\r\n");
      return new sprgmga(sprmcja);
   }

   public static sprniga spr_u322B__u20E1__u2504_/* $VF was: spr㈫⃡┄ */(String s, spralq spralq) {
      sprylha sprylha = new sprylha();
      sprpiga sprpiga = new sprpiga(sprylha);
      Iterator iterator;
      if (spralq != null) {
         for (Iterator iterator1 = iterator = spralq.entrySet().iterator(); iterator1.hasNext(); iterator1 = iterator) {
            Entry entry = (Entry)iterator.next();
            sprpiga.spr_u2122__u2591_/* $VF was: spr™░ */((String)entry.getKey(), (String)entry.getValue());
         }
      }

      sprscha sprscha = new sprscha(sprylha, sprpiga, null, 1);
      sprniga sprniga = new sprniga(s, 9, sprscha);
      sprniga.spr_u253F__u253B_/* $VF was: spr┿┻ */(null);
      return sprniga;
   }

   public static sprniga spr_u2447__u2505_/* $VF was: spr⑇┅ */(spreen spreen) {
      sprniga sprniga = new sprniga(spreen);
      sprniga.spr_u253F__u253B_/* $VF was: spr┿┻ */(null);
      return sprniga;
   }

   @sprtea
   public static boolean spr_u2586__u2504_/* $VF was: spr▆┄ */(String s) {
      return spr_u2031_.contains(s);
   }

   public static sprkgr spr_u2536__u2505_/* $VF was: spr┶┅ */(sprqwq sprqwq, String s, spralq spralq) {
      if (spralq == null) {
         return sprqwq.spr_u2247__u253B_/* $VF was: spr≇┻ */(s);
      }

      sprpiga sprpiga = new sprpiga(new sprylha());

      Iterator iterator;
      for (Iterator iterator1 = iterator = spralq.entrySet().iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprnyja sprnyja = (sprnyja)iterator.next();
         sprpiga.spr_u2122__u2591_/* $VF was: spr™░ */((String)sprnyja.getKey(), (String)sprnyja.getValue());
      }

      return sprqwq.spr_u2528__u253B_/* $VF was: spr┨┻ */(s, sprpiga);
   }

   public static void spr_u25A1__u2504_/* $VF was: spr□┄ */(sprqwq sprqwq, spreen spreen) {
      sprgmga sprgmga = new sprgmga(spreen, new sprkfha(false));
      sprqwq.spr_u2589__u253A_/* $VF was: spr▉┺ */(sprgmga);
      sprgmga.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   private static void spr_u2508__u2505_(com.spire.presentation.packages.sprpiga arg0, com.spire.presentation.packages.sprqwq arg1, java.lang.String arg2) {
      int recoveredValue0 = 0;
      com.spire.presentation.packages.sprten.spr_u322C__u20DD__u2504_((com.spire.presentation.packages.sprpiga)(arg0), (com.spire.presentation.packages.sprkgr)(arg1), (int)(recoveredValue0));
      java.lang.String recoveredValue1 = "\u000boP]G*\u0019(_)\u007fZ\u007fe\b]~(";
      java.lang.String recoveredValue2 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue1));
      int recoveredValue3 = recoveredValue0 + (1);
      java.lang.String recoveredValue4 = recoveredValue2;
      java.lang.String recoveredValue5 = "";
      java.lang.String recoveredValue6 = com.spire.presentation.packages.sprruha.spr_u224C__u222B__uFEFF__u2014_((java.lang.String)(arg2), (java.lang.String)(recoveredValue4), (java.lang.String)(recoveredValue5));
      char[] recoveredValue7 = new char[1];
      recoveredValue7[0] = (char)(47);
      java.lang.String[] recoveredValue8 = com.spire.presentation.packages.sprraia.spr_u215C__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue6), (char[])(recoveredValue7), (short)((short)(1)));
      java.lang.String[] recoveredValue9 = recoveredValue8;
      int recoveredValue10 = recoveredValue8.length;
      int recoveredValue11 = recoveredValue10;
      int recoveredValue12 = 0;
      int recoveredValue13 = (int)(recoveredValue3);
      int recoveredValue14 = (int)(recoveredValue12);
      int recoveredValue15 = (int)(0);
      looprecoveredValue16: while (true) {
         if (recoveredValue15 >= recoveredValue11) {
            return;
         } else {
            java.lang.String recoveredValue17 = recoveredValue9[recoveredValue14];
            java.lang.String recoveredValue18 = recoveredValue17;
            com.spire.presentation.packages.sprnxga recoveredValue19 = ((com.spire.presentation.packages.sprqwq)(arg1)).spr_u2545__u253B_((java.lang.String)(recoveredValue18));
            com.spire.presentation.packages.sprnxga recoveredValue20 = recoveredValue19;
            int recoveredValue21 = ((com.spire.presentation.packages.sprnxga)(recoveredValue19)).spr_u2593__u00AC_();
            if (recoveredValue21 == 0) {
               int recoveredValue22 = recoveredValue14 + (1);
               int recoveredValue23 = (int)(recoveredValue13);
               int recoveredValue24 = (int)(recoveredValue22);
               int recoveredValue25 = (int)(recoveredValue22);
               recoveredValue13 = recoveredValue23;
               recoveredValue14 = recoveredValue24;
               recoveredValue15 = recoveredValue25;
               continue looprecoveredValue16;
            } else {
               com.spire.presentation.packages.sprkgr recoveredValue26 = ((com.spire.presentation.packages.sprnxga)(recoveredValue20)).spr_uFE3B__uFE3C__uFEFF__u2014_((int)(0));
               com.spire.presentation.packages.sprten.spr_u322C__u20DD__u2504_((com.spire.presentation.packages.sprpiga)(arg0), (com.spire.presentation.packages.sprkgr)(recoveredValue26), (int)(recoveredValue13));
               int recoveredValue27 = recoveredValue13 + (1);
               int recoveredValue28 = recoveredValue14 + (1);
               int recoveredValue29 = (int)(recoveredValue27);
               int recoveredValue30 = (int)(recoveredValue28);
               int recoveredValue31 = (int)(recoveredValue28);
               recoveredValue13 = recoveredValue29;
               recoveredValue14 = recoveredValue30;
               recoveredValue15 = recoveredValue31;
               continue looprecoveredValue16;
            }
         }
      }
   }

   private static void spr_u322C__u20DD__u2504_(com.spire.presentation.packages.sprpiga arg0, com.spire.presentation.packages.sprkgr arg1, int arg2) {
      java.lang.String recoveredValue0 = com.spire.presentation.packages.sprten.spr_u3181__u2505_((com.spire.presentation.packages.sprkgr)(arg1));
      java.lang.String recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = com.spire.presentation.packages.sprznp.spr_u2589__u252A_((java.lang.String)(recoveredValue0));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         return;
      } else {
         java.lang.String recoveredValue3 = "oPz\u0013|";
         java.lang.String recoveredValue4 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
         java.lang.Object[] recoveredValue5 = new java.lang.Object[1];
         java.lang.Integer recoveredValue6 = java.lang.Integer.valueOf((int)(arg2));
         ((java.lang.Object[])(recoveredValue5))[0] = recoveredValue6;
         java.lang.String recoveredValue7 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue4), (java.lang.Object[])(recoveredValue5));
         java.lang.String recoveredValue8 = recoveredValue7;
         ((com.spire.presentation.packages.sprpiga)(arg0)).spr_u2122__u2591_((java.lang.String)(recoveredValue8), (java.lang.String)(recoveredValue1));
         return;
      }
   }

   private static java.lang.String spr_u3181__u2505_(com.spire.presentation.packages.sprkgr arg0) {
      com.spire.presentation.packages.sprntga recoveredValue0 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u2042_();
      if (recoveredValue0 == null) {
         return (java.lang.String)(null);
      } else {
         com.spire.presentation.packages.sprntga recoveredValue1 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u2042_();
         java.lang.String recoveredValue2 = "xmlns";
         com.spire.presentation.packages.sprkgr recoveredValue3 = ((com.spire.presentation.packages.sprntga)(recoveredValue1)).spr_u00B6__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue2));
         com.spire.presentation.packages.sprsuga recoveredValue4 = (com.spire.presentation.packages.sprsuga)((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.sprsuga recoveredValue5 = recoveredValue4;
         if (!(recoveredValue4 == null)) {
            java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprsuga)(recoveredValue5)).spr_u2540_();
            return (java.lang.String)(recoveredValue6);
         }
         return (java.lang.String)(null);
      }
   }

   private static void spr_u2510__u2505_(com.spire.presentation.packages.sprniga arg0, java.lang.StringBuilder arg1, com.spire.presentation.packages.sprdu arg2, com.spire.presentation.packages.sprfbn arg3) {
      com.spire.presentation.packages.sprten.spr_u25D1__u2504_((com.spire.presentation.packages.sprniga)(arg0), (java.lang.StringBuilder)(arg1), (com.spire.presentation.packages.sprfbn)(arg3), (com.spire.presentation.packages.sprdu)(arg2));
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2589__u2542_();
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         return;
      }
      looprecoveredValue1: while (true) {
         com.spire.presentation.packages.sprniga recoveredValue2 = (com.spire.presentation.packages.sprniga)(arg0);
         looprecoveredValue3: while (true) {
            boolean recoveredValue4 = ((com.spire.presentation.packages.sprniga)(recoveredValue2)).spr_u00A7_();
            int recoveredValue5 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2586__u2122_();
            switch (recoveredValue5) {
               case 1: {
               com.spire.presentation.packages.sprniga recoveredValue6 = (com.spire.presentation.packages.sprniga)(arg0);
               looprecoveredValue7: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprniga recoveredValue8 = (com.spire.presentation.packages.sprniga)(recoveredValue6);
                     recoveredValue6 = recoveredValue8;
                     continue looprecoveredValue7;
                  } else {
                     com.spire.presentation.packages.sprfbn recoveredValue10 = new com.spire.presentation.packages.sprfbn((com.spire.presentation.packages.sprfbn)(arg3));
                     com.spire.presentation.packages.sprten.spr_u2510__u2505_((com.spire.presentation.packages.sprniga)(recoveredValue6), (java.lang.StringBuilder)(arg1), (com.spire.presentation.packages.sprdu)(arg2), (com.spire.presentation.packages.sprfbn)(recoveredValue10));
                     com.spire.presentation.packages.sprniga recoveredValue11 = (com.spire.presentation.packages.sprniga)(recoveredValue6);
                     recoveredValue2 = recoveredValue11;
                     continue looprecoveredValue3;
                  }
               }
               }
               case 2: case 5: case 6: case 7: case 9: case 10: case 11: case 12: default: {
               java.lang.IllegalArgumentException recoveredValue25 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(("voFySd@uFe\u0003YnM\u0003oLeF!WxSd\u0019!"))))))))).append((int)((((com.spire.presentation.packages.sprniga)(arg0)).spr_u2586__u2122_())))))).append((java.lang.String)((com.spire.presentation.packages.spruzf.spr_u2156__u201C_((java.lang.String)(("\u0003}^\u0016|\u0016c\u0012z\u0012|W`\u0016c\u00124W"))))))))).append((java.lang.Object)(null))))).toString())));
               throw recoveredValue25;
               }
               case 3: {
               java.lang.String recoveredValue26 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2540_();
               java.lang.String recoveredValue27 = com.spire.presentation.packages.sprlqha.spr_u2534__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue26));
               java.lang.StringBuilder recoveredValue28 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue27));
               com.spire.presentation.packages.sprniga recoveredValue29 = (com.spire.presentation.packages.sprniga)(arg0);
               recoveredValue2 = recoveredValue29;
               continue looprecoveredValue3;
               }
               case 4: {
               java.lang.String recoveredValue30 = "=\u0002Z`EbUbZ";
               java.lang.String recoveredValue31 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue30));
               java.lang.StringBuilder recoveredValue32 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue31));
               java.lang.String recoveredValue33 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2540_();
               java.lang.StringBuilder recoveredValue34 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue32), (java.lang.String)(recoveredValue33));
               java.lang.String recoveredValue35 = "*SI";
               java.lang.String recoveredValue36 = com.spire.presentation.packages.spruzf.spr_u2156__u201C_((java.lang.String)(recoveredValue35));
               java.lang.StringBuilder recoveredValue37 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue34), (java.lang.String)(recoveredValue36));
               com.spire.presentation.packages.sprniga recoveredValue38 = (com.spire.presentation.packages.sprniga)(arg0);
               recoveredValue2 = recoveredValue38;
               continue looprecoveredValue3;
               }
               case 8: {
               continue looprecoveredValue1;
               }
               case 13: case 14: {
               java.lang.String recoveredValue39 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2540_();
               java.lang.StringBuilder recoveredValue40 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue39));
               com.spire.presentation.packages.sprniga recoveredValue41 = (com.spire.presentation.packages.sprniga)(arg0);
               recoveredValue2 = recoveredValue41;
               continue looprecoveredValue3;
               }
               case 15: {
               java.lang.String recoveredValue42 = "2X";
               java.lang.String recoveredValue43 = com.spire.presentation.packages.spruzf.spr_u2156__u201C_((java.lang.String)(recoveredValue42));
               java.lang.StringBuilder recoveredValue44 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue43));
               java.lang.String recoveredValue45 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u232D__uFEFF__u2014_();
               java.lang.StringBuilder recoveredValue46 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue44), (java.lang.String)(recoveredValue45));
               java.lang.String recoveredValue47 = ">";
               java.lang.StringBuilder recoveredValue48 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue46), (java.lang.String)(recoveredValue47));
               return;
               }
            }
         }
      }
   }

   private static void spr_u25D1__u2504_(com.spire.presentation.packages.sprniga arg0, java.lang.StringBuilder arg1, com.spire.presentation.packages.sprfbn arg2, com.spire.presentation.packages.sprdu arg3) {
      java.lang.String recoveredValue0 = "<";
      java.lang.StringBuilder recoveredValue1 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue0));
      java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u232D__uFEFF__u2014_();
      java.lang.StringBuilder recoveredValue3 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue2));
      com.spire.presentation.packages.spravp recoveredValue5 = new com.spire.presentation.packages.spravp();
      com.spire.presentation.packages.spravp recoveredValue6 = recoveredValue5;
      java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u258D__u250F_();
      boolean recoveredValue8 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue7));
      joinrecoveredValue9: {
if ((recoveredValue8 ? 1 : 0) != 0) {
         
         break joinrecoveredValue9;
      } else {
         java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u258D__u250F_();
         boolean recoveredValue12 = ((com.spire.presentation.packages.sprfbn)(arg2)).spr_u253B__u2504_((java.lang.String)(recoveredValue11));
         if ((recoveredValue12 ? 1 : 0) != 0) {
            
            break joinrecoveredValue9;
         } else {
            com.spire.presentation.packages.spravp recoveredValue14 = ((com.spire.presentation.packages.sprfbn)(arg2)).spr_u2535__u2505_();
            java.lang.String recoveredValue15 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u258D__u250F_();
            java.lang.String recoveredValue16 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u25A0__u250E_();
            ((com.spire.presentation.packages.spravp)(recoveredValue14)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue15), (java.lang.Object)(recoveredValue16));
            
            break joinrecoveredValue9;
         }
      }
      }
      boolean recoveredValue18 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u257B__u203B__uFEFF__u2014_();
      if ((recoveredValue18 ? 1 : 0) == 0) {
         int recoveredValue19 = ((com.spire.presentation.packages.spravp)(recoveredValue6)).size();
         if (recoveredValue19 <= 0) {
            com.spire.presentation.packages.spravp recoveredValue20 = ((com.spire.presentation.packages.sprfbn)(arg2)).spr_u2535__u2505_();
            int recoveredValue21 = ((com.spire.presentation.packages.spravp)(recoveredValue20)).size();
            if (recoveredValue21 <= 0) {
               boolean recoveredValue22 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2042__u2542_();
               boolean recoveredValue23 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2589__u2542_();
               if (!((recoveredValue23 ? 1 : 0) == 0)) {
                  java.lang.String recoveredValue24 = "!\f?";
                  java.lang.String recoveredValue25 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue24));
                  java.lang.StringBuilder recoveredValue26 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue25));
                  return;
               }
               java.lang.String recoveredValue27 = ">";
               java.lang.StringBuilder recoveredValue28 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue27));
               return;
            } else {
               com.spire.presentation.packages.spravp recoveredValue29 = ((com.spire.presentation.packages.sprfbn)(arg2)).spr_u2535__u2505_();
               java.util.Iterator recoveredValue30 = ((java.lang.Iterable)(recoveredValue29)).iterator();
               java.util.Iterator recoveredValue31 = recoveredValue30;
               looprecoveredValue32: while (true) {
                  boolean recoveredValue33 = ((java.util.Iterator)(recoveredValue31)).hasNext();
                  if ((recoveredValue33 ? 1 : 0) == 0) {
                     boolean recoveredValue34 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2042__u2542_();
                     boolean recoveredValue35 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2589__u2542_();
                     if (!((recoveredValue35 ? 1 : 0) == 0)) {
                        java.lang.String recoveredValue36 = "!\f?";
                        java.lang.String recoveredValue37 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue36));
                        java.lang.StringBuilder recoveredValue38 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue37));
                        return;
                     }
                     java.lang.String recoveredValue39 = ">";
                     java.lang.StringBuilder recoveredValue40 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue39));
                     return;
                  } else {
                     java.lang.Object recoveredValue41 = ((java.util.Iterator)(recoveredValue31)).next();
                     com.spire.presentation.packages.sprnyja recoveredValue42 = (com.spire.presentation.packages.sprnyja)((java.lang.Object)(recoveredValue41));
                     com.spire.presentation.packages.sprnyja recoveredValue43 = recoveredValue42;
                     java.lang.String recoveredValue52;
                     joinrecoveredValue44: {
               if (arg3 == null) {
                        java.lang.Object recoveredValue45 = ((com.spire.presentation.packages.sprnyja)(recoveredValue43)).getValue();
                        java.lang.String recoveredValue46 = (java.lang.String)((java.lang.Object)(recoveredValue45));
                        recoveredValue52 = (java.lang.String)(recoveredValue46);
                        break joinrecoveredValue44;
                     } else {
                        java.lang.Object recoveredValue48 = ((com.spire.presentation.packages.sprnyja)(recoveredValue43)).getValue();
                        java.lang.String recoveredValue49 = (java.lang.String)((java.lang.Object)(recoveredValue48));
                        java.lang.String recoveredValue50 = ((com.spire.presentation.packages.sprdu)(arg3)).spr_u2578__u2013_((java.lang.String)(recoveredValue49));
                        recoveredValue52 = (java.lang.String)(recoveredValue50);
                        break joinrecoveredValue44;
                     }
                     }
                     java.lang.String recoveredValue53 = recoveredValue52;
                     java.lang.Object recoveredValue54 = ((com.spire.presentation.packages.sprnyja)(recoveredValue43)).getKey();
                     java.lang.String recoveredValue55 = (java.lang.String)((java.lang.Object)(recoveredValue54));
                     boolean recoveredValue56 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue55));
                     if ((recoveredValue56 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue57 = ".\u000fc\u001b`\u00044\f>\n3UuFsU";
                        java.lang.String recoveredValue58 = com.spire.presentation.packages.spruzf.spr_u2156__u201C_((java.lang.String)(recoveredValue57));
                        java.lang.Object[] recoveredValue59 = new java.lang.Object[2];
                        java.lang.Object recoveredValue60 = ((com.spire.presentation.packages.sprnyja)(recoveredValue43)).getKey();
                        ((java.lang.Object[])(recoveredValue59))[0] = recoveredValue60;
                        java.lang.String recoveredValue61 = com.spire.presentation.packages.sprten.spr_u2554__u2504_((java.lang.String)(recoveredValue53));
                        ((java.lang.Object[])(recoveredValue59))[1] = recoveredValue61;
                        java.lang.StringBuilder recoveredValue62 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue58), (java.lang.Object[])(recoveredValue59));
                        continue looprecoveredValue32;
                     } else {
                        java.lang.String recoveredValue63 = "\u0003yNmMr\u001e#X1^#";
                        java.lang.String recoveredValue64 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue63));
                        java.lang.Object[] recoveredValue65 = new java.lang.Object[1];
                        java.lang.String recoveredValue66 = com.spire.presentation.packages.sprten.spr_u2554__u2504_((java.lang.String)(recoveredValue53));
                        ((java.lang.Object[])(recoveredValue65))[0] = recoveredValue66;
                        java.lang.StringBuilder recoveredValue67 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue64), (java.lang.Object[])(recoveredValue65));
                        continue looprecoveredValue32;
                     }
                  }
               }
            }
         } else {
            java.util.Iterator recoveredValue68 = ((java.lang.Iterable)(recoveredValue6)).iterator();
            java.util.Iterator recoveredValue69 = recoveredValue68;
            java.util.Iterator recoveredValue70 = (java.util.Iterator)(recoveredValue68);
            looprecoveredValue71: while (true) {
               boolean recoveredValue72 = ((java.util.Iterator)(recoveredValue70)).hasNext();
               if ((recoveredValue72 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.spravp recoveredValue73 = ((com.spire.presentation.packages.sprfbn)(arg2)).spr_u2535__u2505_();
                  int recoveredValue74 = ((com.spire.presentation.packages.spravp)(recoveredValue73)).size();
                  if (recoveredValue74 <= 0) {
                     boolean recoveredValue75 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2042__u2542_();
                     boolean recoveredValue76 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2589__u2542_();
                     if (!((recoveredValue76 ? 1 : 0) == 0)) {
                        java.lang.String recoveredValue77 = "!\f?";
                        java.lang.String recoveredValue78 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue77));
                        java.lang.StringBuilder recoveredValue79 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue78));
                        return;
                     }
                     java.lang.String recoveredValue80 = ">";
                     java.lang.StringBuilder recoveredValue81 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue80));
                     return;
                  } else {
                     com.spire.presentation.packages.spravp recoveredValue82 = ((com.spire.presentation.packages.sprfbn)(arg2)).spr_u2535__u2505_();
                     java.util.Iterator recoveredValue83 = ((java.lang.Iterable)(recoveredValue82)).iterator();
                     java.util.Iterator recoveredValue84 = recoveredValue83;
                     looprecoveredValue85: while (true) {
                        boolean recoveredValue86 = ((java.util.Iterator)(recoveredValue84)).hasNext();
                        if ((recoveredValue86 ? 1 : 0) == 0) {
                           boolean recoveredValue87 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2042__u2542_();
                           boolean recoveredValue88 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2589__u2542_();
                           if (!((recoveredValue88 ? 1 : 0) == 0)) {
                              java.lang.String recoveredValue89 = "!\f?";
                              java.lang.String recoveredValue90 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue89));
                              java.lang.StringBuilder recoveredValue91 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue90));
                              return;
                           }
                           java.lang.String recoveredValue92 = ">";
                           java.lang.StringBuilder recoveredValue93 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue92));
                           return;
                        } else {
                           java.lang.Object recoveredValue94 = ((java.util.Iterator)(recoveredValue84)).next();
                           com.spire.presentation.packages.sprnyja recoveredValue95 = (com.spire.presentation.packages.sprnyja)((java.lang.Object)(recoveredValue94));
                           com.spire.presentation.packages.sprnyja recoveredValue96 = recoveredValue95;
                           java.lang.String recoveredValue105;
                           joinrecoveredValue97: {
                     if (arg3 == null) {
                              java.lang.Object recoveredValue98 = ((com.spire.presentation.packages.sprnyja)(recoveredValue96)).getValue();
                              java.lang.String recoveredValue99 = (java.lang.String)((java.lang.Object)(recoveredValue98));
                              recoveredValue105 = (java.lang.String)(recoveredValue99);
                              break joinrecoveredValue97;
                           } else {
                              java.lang.Object recoveredValue101 = ((com.spire.presentation.packages.sprnyja)(recoveredValue96)).getValue();
                              java.lang.String recoveredValue102 = (java.lang.String)((java.lang.Object)(recoveredValue101));
                              java.lang.String recoveredValue103 = ((com.spire.presentation.packages.sprdu)(arg3)).spr_u2578__u2013_((java.lang.String)(recoveredValue102));
                              recoveredValue105 = (java.lang.String)(recoveredValue103);
                              break joinrecoveredValue97;
                           }
                           }
                           java.lang.String recoveredValue106 = recoveredValue105;
                           java.lang.Object recoveredValue107 = ((com.spire.presentation.packages.sprnyja)(recoveredValue96)).getKey();
                           java.lang.String recoveredValue108 = (java.lang.String)((java.lang.Object)(recoveredValue107));
                           boolean recoveredValue109 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue108));
                           if ((recoveredValue109 ? 1 : 0) == 0) {
                              java.lang.String recoveredValue110 = ".\u000fc\u001b`\u00044\f>\n3UuFsU";
                              java.lang.String recoveredValue111 = com.spire.presentation.packages.spruzf.spr_u2156__u201C_((java.lang.String)(recoveredValue110));
                              java.lang.Object[] recoveredValue112 = new java.lang.Object[2];
                              java.lang.Object recoveredValue113 = ((com.spire.presentation.packages.sprnyja)(recoveredValue96)).getKey();
                              ((java.lang.Object[])(recoveredValue112))[0] = recoveredValue113;
                              java.lang.String recoveredValue114 = com.spire.presentation.packages.sprten.spr_u2554__u2504_((java.lang.String)(recoveredValue106));
                              ((java.lang.Object[])(recoveredValue112))[1] = recoveredValue114;
                              java.lang.StringBuilder recoveredValue115 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue111), (java.lang.Object[])(recoveredValue112));
                              continue looprecoveredValue85;
                           } else {
                              java.lang.String recoveredValue116 = "\u0003yNmMr\u001e#X1^#";
                              java.lang.String recoveredValue117 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue116));
                              java.lang.Object[] recoveredValue118 = new java.lang.Object[1];
                              java.lang.String recoveredValue119 = com.spire.presentation.packages.sprten.spr_u2554__u2504_((java.lang.String)(recoveredValue106));
                              ((java.lang.Object[])(recoveredValue118))[0] = recoveredValue119;
                              java.lang.StringBuilder recoveredValue120 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue117), (java.lang.Object[])(recoveredValue118));
                              continue looprecoveredValue85;
                           }
                        }
                     }
                  }
               } else {
                  java.lang.Object recoveredValue121 = ((java.util.Iterator)(recoveredValue69)).next();
                  com.spire.presentation.packages.sprnyja recoveredValue122 = (com.spire.presentation.packages.sprnyja)((java.lang.Object)(recoveredValue121));
                  com.spire.presentation.packages.sprnyja recoveredValue123 = recoveredValue122;
                  java.lang.String recoveredValue124 = ".\f>\n3UuFsU";
                  java.lang.String recoveredValue125 = com.spire.presentation.packages.spruzf.spr_u2156__u201C_((java.lang.String)(recoveredValue124));
                  java.lang.Object[] recoveredValue126 = new java.lang.Object[2];
                  java.lang.Object recoveredValue127 = ((com.spire.presentation.packages.sprnyja)(recoveredValue123)).getKey();
                  ((java.lang.Object[])(recoveredValue126))[0] = recoveredValue127;
                  java.lang.Object recoveredValue128 = ((com.spire.presentation.packages.sprnyja)(recoveredValue123)).getValue();
                  java.lang.String recoveredValue129 = (java.lang.String)((java.lang.Object)(recoveredValue128));
                  java.lang.String recoveredValue130 = com.spire.presentation.packages.sprten.spr_u2554__u2504_((java.lang.String)(recoveredValue129));
                  ((java.lang.Object[])(recoveredValue126))[1] = recoveredValue130;
                  java.lang.StringBuilder recoveredValue131 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue125), (java.lang.Object[])(recoveredValue126));
                  java.util.Iterator recoveredValue132 = (java.util.Iterator)(recoveredValue69);
                  recoveredValue70 = recoveredValue132;
                  continue looprecoveredValue71;
               }
            }
         }
      } else {
         looprecoveredValue133: while (true) {
            java.lang.String recoveredValue134 = "xmlns";
            java.lang.String recoveredValue135 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u258D__u250F_();
            boolean recoveredValue136 = ((java.lang.String)(recoveredValue134)).equals((java.lang.Object)(recoveredValue135));
            joinrecoveredValue137: {
      if ((recoveredValue136 ? 1 : 0) == 0) {
               java.lang.String recoveredValue138 = "xmlns";
               java.lang.String recoveredValue139 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u232D__uFEFF__u2014_();
               boolean recoveredValue140 = ((java.lang.String)(recoveredValue138)).equals((java.lang.Object)(recoveredValue139));
               if ((recoveredValue140 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue141 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u232D__uFEFF__u2014_();
                  java.lang.String recoveredValue142 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2540_();
                  ((com.spire.presentation.packages.spravp)(recoveredValue6)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue141), (java.lang.Object)(recoveredValue142));
                  java.lang.String recoveredValue143 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u258D__u250F_();
                  boolean recoveredValue144 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue143));
                  joinrecoveredValue145: {
            if ((recoveredValue144 ? 1 : 0) != 0) {
                     
                     break joinrecoveredValue145;
                  } else {
                     java.lang.String recoveredValue147 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u258D__u250F_();
                     boolean recoveredValue148 = ((com.spire.presentation.packages.sprfbn)(arg2)).spr_u253B__u2504_((java.lang.String)(recoveredValue147));
                     if ((recoveredValue148 ? 1 : 0) != 0) {
                        
                        break joinrecoveredValue145;
                     } else {
                        com.spire.presentation.packages.spravp recoveredValue150 = ((com.spire.presentation.packages.sprfbn)(arg2)).spr_u2535__u2505_();
                        java.lang.String recoveredValue151 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u258D__u250F_();
                        java.lang.String recoveredValue152 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u25A0__u250E_();
                        ((com.spire.presentation.packages.spravp)(recoveredValue150)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue151), (java.lang.Object)(recoveredValue152));
                        
                        break joinrecoveredValue145;
                     }
                  }
                  }
                  
                  break joinrecoveredValue137;
               } else {
                  java.lang.String recoveredValue155 = "";
                  boolean recoveredValue156 = ((com.spire.presentation.packages.sprfbn)(arg2)).spr_u253B__u2504_((java.lang.String)(recoveredValue155));
                  if ((recoveredValue156 ? 1 : 0) != 0) {
                     java.lang.String recoveredValue157 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u232D__uFEFF__u2014_();
                     java.lang.String recoveredValue158 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2540_();
                     ((com.spire.presentation.packages.spravp)(recoveredValue6)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue157), (java.lang.Object)(recoveredValue158));
                     java.lang.String recoveredValue159 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u258D__u250F_();
                     boolean recoveredValue160 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue159));
                     joinrecoveredValue161: {
               if ((recoveredValue160 ? 1 : 0) != 0) {
                        
                        break joinrecoveredValue161;
                     } else {
                        java.lang.String recoveredValue163 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u258D__u250F_();
                        boolean recoveredValue164 = ((com.spire.presentation.packages.sprfbn)(arg2)).spr_u253B__u2504_((java.lang.String)(recoveredValue163));
                        if ((recoveredValue164 ? 1 : 0) != 0) {
                           
                           break joinrecoveredValue161;
                        } else {
                           com.spire.presentation.packages.spravp recoveredValue166 = ((com.spire.presentation.packages.sprfbn)(arg2)).spr_u2535__u2505_();
                           java.lang.String recoveredValue167 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u258D__u250F_();
                           java.lang.String recoveredValue168 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u25A0__u250E_();
                           ((com.spire.presentation.packages.spravp)(recoveredValue166)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue167), (java.lang.Object)(recoveredValue168));
                           
                           break joinrecoveredValue161;
                        }
                     }
                     }
                     
                     break joinrecoveredValue137;
                  } else {
                     com.spire.presentation.packages.spravp recoveredValue171 = ((com.spire.presentation.packages.sprfbn)(arg2)).spr_u2535__u2505_();
                     java.lang.String recoveredValue172 = "";
                     java.lang.String recoveredValue173 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2540_();
                     ((com.spire.presentation.packages.spravp)(recoveredValue171)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue172), (java.lang.Object)(recoveredValue173));
                     
                     break joinrecoveredValue137;
                  }
               }
            } else {
               java.lang.String recoveredValue175 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u25A7__u253B_();
               boolean recoveredValue176 = ((com.spire.presentation.packages.sprfbn)(arg2)).spr_u253B__u2504_((java.lang.String)(recoveredValue175));
               if ((recoveredValue176 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue137;
               } else {
                  com.spire.presentation.packages.spravp recoveredValue178 = ((com.spire.presentation.packages.sprfbn)(arg2)).spr_u2535__u2505_();
                  java.lang.String recoveredValue179 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u25A7__u253B_();
                  java.lang.String recoveredValue180 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2540_();
                  ((com.spire.presentation.packages.spravp)(recoveredValue178)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue179), (java.lang.Object)(recoveredValue180));
                  
                  break joinrecoveredValue137;
               }
            }
            }
            boolean recoveredValue182 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u252D__u2542_();
            if ((recoveredValue182 ? 1 : 0) != 0) {
               continue looprecoveredValue133;
            } else {
               int recoveredValue183 = ((com.spire.presentation.packages.spravp)(recoveredValue6)).size();
               if (recoveredValue183 <= 0) {
                  com.spire.presentation.packages.spravp recoveredValue184 = ((com.spire.presentation.packages.sprfbn)(arg2)).spr_u2535__u2505_();
                  int recoveredValue185 = ((com.spire.presentation.packages.spravp)(recoveredValue184)).size();
                  if (recoveredValue185 <= 0) {
                     boolean recoveredValue186 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2042__u2542_();
                     boolean recoveredValue187 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2589__u2542_();
                     if (!((recoveredValue187 ? 1 : 0) == 0)) {
                        java.lang.String recoveredValue188 = "!\f?";
                        java.lang.String recoveredValue189 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue188));
                        java.lang.StringBuilder recoveredValue190 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue189));
                        return;
                     }
                     java.lang.String recoveredValue191 = ">";
                     java.lang.StringBuilder recoveredValue192 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue191));
                     return;
                  } else {
                     com.spire.presentation.packages.spravp recoveredValue193 = ((com.spire.presentation.packages.sprfbn)(arg2)).spr_u2535__u2505_();
                     java.util.Iterator recoveredValue194 = ((java.lang.Iterable)(recoveredValue193)).iterator();
                     java.util.Iterator recoveredValue195 = recoveredValue194;
                     looprecoveredValue196: while (true) {
                        boolean recoveredValue197 = ((java.util.Iterator)(recoveredValue195)).hasNext();
                        if ((recoveredValue197 ? 1 : 0) == 0) {
                           boolean recoveredValue198 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2042__u2542_();
                           boolean recoveredValue199 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2589__u2542_();
                           if (!((recoveredValue199 ? 1 : 0) == 0)) {
                              java.lang.String recoveredValue200 = "!\f?";
                              java.lang.String recoveredValue201 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue200));
                              java.lang.StringBuilder recoveredValue202 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue201));
                              return;
                           }
                           java.lang.String recoveredValue203 = ">";
                           java.lang.StringBuilder recoveredValue204 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue203));
                           return;
                        } else {
                           java.lang.Object recoveredValue205 = ((java.util.Iterator)(recoveredValue195)).next();
                           com.spire.presentation.packages.sprnyja recoveredValue206 = (com.spire.presentation.packages.sprnyja)((java.lang.Object)(recoveredValue205));
                           com.spire.presentation.packages.sprnyja recoveredValue207 = recoveredValue206;
                           java.lang.String recoveredValue216;
                           joinrecoveredValue208: {
                     if (arg3 == null) {
                              java.lang.Object recoveredValue209 = ((com.spire.presentation.packages.sprnyja)(recoveredValue207)).getValue();
                              java.lang.String recoveredValue210 = (java.lang.String)((java.lang.Object)(recoveredValue209));
                              recoveredValue216 = (java.lang.String)(recoveredValue210);
                              break joinrecoveredValue208;
                           } else {
                              java.lang.Object recoveredValue212 = ((com.spire.presentation.packages.sprnyja)(recoveredValue207)).getValue();
                              java.lang.String recoveredValue213 = (java.lang.String)((java.lang.Object)(recoveredValue212));
                              java.lang.String recoveredValue214 = ((com.spire.presentation.packages.sprdu)(arg3)).spr_u2578__u2013_((java.lang.String)(recoveredValue213));
                              recoveredValue216 = (java.lang.String)(recoveredValue214);
                              break joinrecoveredValue208;
                           }
                           }
                           java.lang.String recoveredValue217 = recoveredValue216;
                           java.lang.Object recoveredValue218 = ((com.spire.presentation.packages.sprnyja)(recoveredValue207)).getKey();
                           java.lang.String recoveredValue219 = (java.lang.String)((java.lang.Object)(recoveredValue218));
                           boolean recoveredValue220 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue219));
                           if ((recoveredValue220 ? 1 : 0) == 0) {
                              java.lang.String recoveredValue221 = ".\u000fc\u001b`\u00044\f>\n3UuFsU";
                              java.lang.String recoveredValue222 = com.spire.presentation.packages.spruzf.spr_u2156__u201C_((java.lang.String)(recoveredValue221));
                              java.lang.Object[] recoveredValue223 = new java.lang.Object[2];
                              java.lang.Object recoveredValue224 = ((com.spire.presentation.packages.sprnyja)(recoveredValue207)).getKey();
                              ((java.lang.Object[])(recoveredValue223))[0] = recoveredValue224;
                              java.lang.String recoveredValue225 = com.spire.presentation.packages.sprten.spr_u2554__u2504_((java.lang.String)(recoveredValue217));
                              ((java.lang.Object[])(recoveredValue223))[1] = recoveredValue225;
                              java.lang.StringBuilder recoveredValue226 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue222), (java.lang.Object[])(recoveredValue223));
                              continue looprecoveredValue196;
                           } else {
                              java.lang.String recoveredValue227 = "\u0003yNmMr\u001e#X1^#";
                              java.lang.String recoveredValue228 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue227));
                              java.lang.Object[] recoveredValue229 = new java.lang.Object[1];
                              java.lang.String recoveredValue230 = com.spire.presentation.packages.sprten.spr_u2554__u2504_((java.lang.String)(recoveredValue217));
                              ((java.lang.Object[])(recoveredValue229))[0] = recoveredValue230;
                              java.lang.StringBuilder recoveredValue231 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue228), (java.lang.Object[])(recoveredValue229));
                              continue looprecoveredValue196;
                           }
                        }
                     }
                  }
               } else {
                  java.util.Iterator recoveredValue232 = ((java.lang.Iterable)(recoveredValue6)).iterator();
                  java.util.Iterator recoveredValue233 = recoveredValue232;
                  java.util.Iterator recoveredValue234 = (java.util.Iterator)(recoveredValue232);
                  looprecoveredValue235: while (true) {
                     boolean recoveredValue236 = ((java.util.Iterator)(recoveredValue234)).hasNext();
                     if ((recoveredValue236 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.spravp recoveredValue237 = ((com.spire.presentation.packages.sprfbn)(arg2)).spr_u2535__u2505_();
                        int recoveredValue238 = ((com.spire.presentation.packages.spravp)(recoveredValue237)).size();
                        if (recoveredValue238 <= 0) {
                           boolean recoveredValue239 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2042__u2542_();
                           boolean recoveredValue240 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2589__u2542_();
                           if (!((recoveredValue240 ? 1 : 0) == 0)) {
                              java.lang.String recoveredValue241 = "!\f?";
                              java.lang.String recoveredValue242 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue241));
                              java.lang.StringBuilder recoveredValue243 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue242));
                              return;
                           }
                           java.lang.String recoveredValue244 = ">";
                           java.lang.StringBuilder recoveredValue245 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue244));
                           return;
                        } else {
                           com.spire.presentation.packages.spravp recoveredValue246 = ((com.spire.presentation.packages.sprfbn)(arg2)).spr_u2535__u2505_();
                           java.util.Iterator recoveredValue247 = ((java.lang.Iterable)(recoveredValue246)).iterator();
                           java.util.Iterator recoveredValue248 = recoveredValue247;
                           looprecoveredValue249: while (true) {
                              boolean recoveredValue250 = ((java.util.Iterator)(recoveredValue248)).hasNext();
                              if ((recoveredValue250 ? 1 : 0) == 0) {
                                 boolean recoveredValue251 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2042__u2542_();
                                 boolean recoveredValue252 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2589__u2542_();
                                 if (!((recoveredValue252 ? 1 : 0) == 0)) {
                                    java.lang.String recoveredValue253 = "!\f?";
                                    java.lang.String recoveredValue254 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue253));
                                    java.lang.StringBuilder recoveredValue255 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue254));
                                    return;
                                 }
                                 java.lang.String recoveredValue256 = ">";
                                 java.lang.StringBuilder recoveredValue257 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue256));
                                 return;
                              } else {
                                 java.lang.Object recoveredValue258 = ((java.util.Iterator)(recoveredValue248)).next();
                                 com.spire.presentation.packages.sprnyja recoveredValue259 = (com.spire.presentation.packages.sprnyja)((java.lang.Object)(recoveredValue258));
                                 com.spire.presentation.packages.sprnyja recoveredValue260 = recoveredValue259;
                                 java.lang.String recoveredValue269;
                                 joinrecoveredValue261: {
                           if (arg3 == null) {
                                    java.lang.Object recoveredValue262 = ((com.spire.presentation.packages.sprnyja)(recoveredValue260)).getValue();
                                    java.lang.String recoveredValue263 = (java.lang.String)((java.lang.Object)(recoveredValue262));
                                    recoveredValue269 = (java.lang.String)(recoveredValue263);
                                    break joinrecoveredValue261;
                                 } else {
                                    java.lang.Object recoveredValue265 = ((com.spire.presentation.packages.sprnyja)(recoveredValue260)).getValue();
                                    java.lang.String recoveredValue266 = (java.lang.String)((java.lang.Object)(recoveredValue265));
                                    java.lang.String recoveredValue267 = ((com.spire.presentation.packages.sprdu)(arg3)).spr_u2578__u2013_((java.lang.String)(recoveredValue266));
                                    recoveredValue269 = (java.lang.String)(recoveredValue267);
                                    break joinrecoveredValue261;
                                 }
                                 }
                                 java.lang.String recoveredValue270 = recoveredValue269;
                                 java.lang.Object recoveredValue271 = ((com.spire.presentation.packages.sprnyja)(recoveredValue260)).getKey();
                                 java.lang.String recoveredValue272 = (java.lang.String)((java.lang.Object)(recoveredValue271));
                                 boolean recoveredValue273 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue272));
                                 if ((recoveredValue273 ? 1 : 0) == 0) {
                                    java.lang.String recoveredValue274 = ".\u000fc\u001b`\u00044\f>\n3UuFsU";
                                    java.lang.String recoveredValue275 = com.spire.presentation.packages.spruzf.spr_u2156__u201C_((java.lang.String)(recoveredValue274));
                                    java.lang.Object[] recoveredValue276 = new java.lang.Object[2];
                                    java.lang.Object recoveredValue277 = ((com.spire.presentation.packages.sprnyja)(recoveredValue260)).getKey();
                                    ((java.lang.Object[])(recoveredValue276))[0] = recoveredValue277;
                                    java.lang.String recoveredValue278 = com.spire.presentation.packages.sprten.spr_u2554__u2504_((java.lang.String)(recoveredValue270));
                                    ((java.lang.Object[])(recoveredValue276))[1] = recoveredValue278;
                                    java.lang.StringBuilder recoveredValue279 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue275), (java.lang.Object[])(recoveredValue276));
                                    continue looprecoveredValue249;
                                 } else {
                                    java.lang.String recoveredValue280 = "\u0003yNmMr\u001e#X1^#";
                                    java.lang.String recoveredValue281 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue280));
                                    java.lang.Object[] recoveredValue282 = new java.lang.Object[1];
                                    java.lang.String recoveredValue283 = com.spire.presentation.packages.sprten.spr_u2554__u2504_((java.lang.String)(recoveredValue270));
                                    ((java.lang.Object[])(recoveredValue282))[0] = recoveredValue283;
                                    java.lang.StringBuilder recoveredValue284 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue281), (java.lang.Object[])(recoveredValue282));
                                    continue looprecoveredValue249;
                                 }
                              }
                           }
                        }
                     } else {
                        java.lang.Object recoveredValue285 = ((java.util.Iterator)(recoveredValue233)).next();
                        com.spire.presentation.packages.sprnyja recoveredValue286 = (com.spire.presentation.packages.sprnyja)((java.lang.Object)(recoveredValue285));
                        com.spire.presentation.packages.sprnyja recoveredValue287 = recoveredValue286;
                        java.lang.String recoveredValue288 = ".\f>\n3UuFsU";
                        java.lang.String recoveredValue289 = com.spire.presentation.packages.spruzf.spr_u2156__u201C_((java.lang.String)(recoveredValue288));
                        java.lang.Object[] recoveredValue290 = new java.lang.Object[2];
                        java.lang.Object recoveredValue291 = ((com.spire.presentation.packages.sprnyja)(recoveredValue287)).getKey();
                        ((java.lang.Object[])(recoveredValue290))[0] = recoveredValue291;
                        java.lang.Object recoveredValue292 = ((com.spire.presentation.packages.sprnyja)(recoveredValue287)).getValue();
                        java.lang.String recoveredValue293 = (java.lang.String)((java.lang.Object)(recoveredValue292));
                        java.lang.String recoveredValue294 = com.spire.presentation.packages.sprten.spr_u2554__u2504_((java.lang.String)(recoveredValue293));
                        ((java.lang.Object[])(recoveredValue290))[1] = recoveredValue294;
                        java.lang.StringBuilder recoveredValue295 = com.spire.presentation.packages.sprghha.spr_u252B__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(arg1), (java.lang.String)(recoveredValue289), (java.lang.Object[])(recoveredValue290));
                        java.util.Iterator recoveredValue296 = (java.util.Iterator)(recoveredValue233);
                        recoveredValue234 = recoveredValue296;
                        continue looprecoveredValue235;
                     }
                  }
               }
            }
         }
      }
   }

   private static java.lang.String spr_u2554__u2504_(java.lang.String arg0) {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.StringBuilder recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = ((java.lang.String)(arg0)).length();
         if (recoveredValue5 >= recoveredValue7) {
            java.lang.String recoveredValue8 = ((java.lang.StringBuilder)(recoveredValue2)).toString();
            return (java.lang.String)(recoveredValue8);
         } else {
            char recoveredValue9 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue4));
            char recoveredValue10 = recoveredValue9;
            switch (recoveredValue9) {
               case 10: {
               if (0 != 0) {
                  java.lang.StringBuilder recoveredValue11 = (java.lang.StringBuilder)(recoveredValue2);
                  looprecoveredValue12: while (true) {
                     if (0 != 0) {
                        java.lang.StringBuilder recoveredValue13 = (java.lang.StringBuilder)(recoveredValue11);
                        recoveredValue11 = recoveredValue13;
                        continue looprecoveredValue12;
                     } else {
                        java.lang.String recoveredValue14 = "Q-\u000fOL";
                        java.lang.String recoveredValue15 = com.spire.presentation.packages.spruzf.spr_u2156__u201C_((java.lang.String)(recoveredValue14));
                        java.lang.StringBuilder recoveredValue16 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue11), (java.lang.String)(recoveredValue15));
                        int recoveredValue17 = recoveredValue4 + (1);
                        int recoveredValue18 = (int)(recoveredValue17);
                        int recoveredValue19 = (int)(recoveredValue17);
                        recoveredValue4 = recoveredValue18;
                        recoveredValue5 = recoveredValue19;
                        continue looprecoveredValue6;
                     }
                  }
               } else {
                  java.lang.String recoveredValue20 = "Q-\u000fOL";
                  java.lang.String recoveredValue21 = com.spire.presentation.packages.spruzf.spr_u2156__u201C_((java.lang.String)(recoveredValue20));
                  java.lang.StringBuilder recoveredValue22 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue21));
                  int recoveredValue23 = recoveredValue4 + (1);
                  int recoveredValue24 = (int)(recoveredValue23);
                  int recoveredValue25 = (int)(recoveredValue23);
                  recoveredValue4 = recoveredValue24;
                  recoveredValue5 = recoveredValue25;
                  continue looprecoveredValue6;
               }
               }
               case 13: {
               java.lang.String recoveredValue26 = "'\u0000yg:";
               java.lang.String recoveredValue27 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue26));
               java.lang.StringBuilder recoveredValue28 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue27));
               int recoveredValue29 = recoveredValue4 + (1);
               int recoveredValue30 = (int)(recoveredValue29);
               int recoveredValue31 = (int)(recoveredValue29);
               recoveredValue4 = recoveredValue30;
               recoveredValue5 = recoveredValue31;
               continue looprecoveredValue6;
               }
               case 34: {
               java.lang.String recoveredValue32 = "(\u0006{\u0018zL";
               java.lang.String recoveredValue33 = com.spire.presentation.packages.spruzf.spr_u2156__u201C_((java.lang.String)(recoveredValue32));
               java.lang.StringBuilder recoveredValue34 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue33));
               int recoveredValue35 = recoveredValue4 + (1);
               int recoveredValue36 = (int)(recoveredValue35);
               int recoveredValue37 = (int)(recoveredValue35);
               recoveredValue4 = recoveredValue36;
               recoveredValue5 = recoveredValue37;
               continue looprecoveredValue6;
               }
               case 38: {
               java.lang.String recoveredValue38 = "Qo\u001a~L";
               java.lang.String recoveredValue39 = com.spire.presentation.packages.spruzf.spr_u2156__u201C_((java.lang.String)(recoveredValue38));
               java.lang.StringBuilder recoveredValue40 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue39));
               int recoveredValue41 = recoveredValue4 + (1);
               int recoveredValue42 = (int)(recoveredValue41);
               int recoveredValue43 = (int)(recoveredValue41);
               recoveredValue4 = recoveredValue42;
               recoveredValue5 = recoveredValue43;
               continue looprecoveredValue6;
               }
               case 39: {
               java.lang.String recoveredValue44 = "\u0005`SnP:";
               java.lang.String recoveredValue45 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue44));
               java.lang.StringBuilder recoveredValue46 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue45));
               int recoveredValue47 = recoveredValue4 + (1);
               int recoveredValue48 = (int)(recoveredValue47);
               int recoveredValue49 = (int)(recoveredValue47);
               recoveredValue4 = recoveredValue48;
               recoveredValue5 = recoveredValue49;
               continue looprecoveredValue6;
               }
               case 60: {
               java.lang.String recoveredValue50 = "\u0005mW:";
               java.lang.String recoveredValue51 = com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(recoveredValue50));
               java.lang.StringBuilder recoveredValue52 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue51));
               int recoveredValue53 = recoveredValue4 + (1);
               int recoveredValue54 = (int)(recoveredValue53);
               int recoveredValue55 = (int)(recoveredValue53);
               recoveredValue4 = recoveredValue54;
               recoveredValue5 = recoveredValue55;
               continue looprecoveredValue6;
               }
               case 62: {
               java.lang.String recoveredValue56 = "(\u0010zL";
               java.lang.String recoveredValue57 = com.spire.presentation.packages.spruzf.spr_u2156__u201C_((java.lang.String)(recoveredValue56));
               java.lang.StringBuilder recoveredValue58 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue57));
               int recoveredValue59 = recoveredValue4 + (1);
               int recoveredValue60 = (int)(recoveredValue59);
               int recoveredValue61 = (int)(recoveredValue59);
               recoveredValue4 = recoveredValue60;
               recoveredValue5 = recoveredValue61;
               continue looprecoveredValue6;
               }
               default: {
               java.lang.StringBuilder recoveredValue62 = ((java.lang.StringBuilder)(recoveredValue2)).append((char)(recoveredValue10));
               int recoveredValue63 = recoveredValue4 + (1);
               int recoveredValue64 = (int)(recoveredValue63);
               int recoveredValue65 = (int)(recoveredValue63);
               recoveredValue4 = recoveredValue64;
               recoveredValue5 = recoveredValue65;
               continue looprecoveredValue6;
               }
            }
         }
      }
   }

   private sprten() {
      super();
      com.spire.presentation.packages.sprvrx recoveredValue0 = com.spire.presentation.packages.sprten.spr_u2031_;
      java.lang.String recoveredValue1 = "xmlns";
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).add((java.lang.Object)(recoveredValue1));
      return;
   }

}
