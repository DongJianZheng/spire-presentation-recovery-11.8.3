package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprlgp {
   private static final sprusca spr_u2031_;

   @sprtea
   public static byte[] spr_u2546__u251E_/* $VF was: spr╆┞ */(byte[] abyte, int i, int j, spryro spryro) {
      sprpdja sprpdjax = new sprpdja(abyte);

      try {
         sprmto sprmto = com.spire.presentation.packages.sprmto.spr_uFE34__u251D_/* $VF was: spr︴┝ */(new sprmzo(sprpdjax), i & 65535);
         sprpdja sprpdjax__local15_18 = new sprpdja();

         try {
            sprruo sprruo = new sprruo(sprpdjax__local15_18);
            int l2 = 0;
            sprmto.spr_u2023__u2524_/* $VF was: spr‣┤ */(sprruo);

            for (int k = 0; l2 < sprmto.spr_u203C_.length; l2 = k) {
               sprmto.spr_u203C_[k++].spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo);
            }

            sprsep sprsep = new sprsep(sprpdjax__local15_18);
            int l = 0;

            int i1;
            for (int j2 = i1 = 0; j2 < sprmto.spr_u203C_.length; j2 = ++i1) {
               spruqo spruqo = sprmto.spr_u203C_[i1];

               int j1;
               for (int k2 = j1 = 0; k2 < spruqo.spr_u203C_.length; k2 = j1) {
                  int k1 = spruqo.spr_u203C_[j1] & 255;
                  int l1 = sprdcp.spr_u2519__u2526_/* $VF was: spr┙┦ */(sprmto.spr_u203C_[i1], spryro.spr_u2102__u251D_/* $VF was: sprℂ┝ */(j1), j);
                  int i2 = k1 - l1;
                  if (8 + (l + sprrgga.spr_u2538__u224B_/* $VF was: spr┸≋ */(i2) + 2 + 7) / 8 > abyte.length) {
                     return sprdcp.spr_u25A4__u251E_/* $VF was: spr▤┞ */(abyte, 65535 - (sprmto.spr_u2031_ & 65535));
                  }

                  short short1 = (short)i2;
                  j1++;
                  l += sprsep.spr_u25A6__u251E_/* $VF was: spr▦┞ */(short1);
               }
            }

            sprsep.spr_u222D__u00AE_/* $VF was: spr∭® */();
            return sprpdjax__local15_18.spr_u2584__u222B_/* $VF was: spr▄∫ */();
         } finally {
            if (sprpdjax__local15_18 != null) {
               sprpdjax__local15_18.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      } finally {
         if (sprpdjax != null) {
            sprpdjax.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   @sprtea
   public static byte[] spr_u25A0__u2526_/* $VF was: spr■┦ */(byte[] abyte) {
      sprpdja sprpdjax = new sprpdja(abyte);

      try {
         sprmzo sprmzo = new sprmzo(sprpdjax);
         sprpdja sprpdjax__local68_18 = new sprpdja();

         try {
            sprruo sprruo = new sprruo(sprpdjax__local68_18);
            int i = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
            int j = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
            int k = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
            sprruo.spr_u251B__u2517_/* $VF was: spr┛┗ */(i & 65535);
            sprruo.spr_u251B__u2517_/* $VF was: spr┛┗ */(j & 65535);
            sprruo.spr_u251B__u2517_/* $VF was: spr┛┗ */(k & 65535);
            sprruo.spr_u2551__u2444_/* $VF was: spr║⑄ */(sprmzo.spr_u2046__u2514_/* $VF was: spr⁆└ */(4 * (k & 65535)));
            int[] aint1 = new int[k];
            boolean flag = true;
            int[] aint = aint1;

            int l;
            for (int j1 = l = 0; j1 < (k & 65535); j1 = l) {
               aint[l] = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
               int j2 = aint[l];
               l++;
               sprruo.spr_u251B__u2517_/* $VF was: spr┛┗ */(j2 & 65535);
            }

            spraqo[] aspraqo1 = new spraqo[k];
            flag = true;
            spraqo[] aspraqo = aspraqo1;

            int i1;
            for (int k1 = i1 = 0; k1 < (k & 65535); k1 = i1) {
               spreen spreen = sprmzo.spr_u251A__u250B_/* $VF was: spr┚┋ */();
               int i2 = i1;
               spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(aint[i1]);
               spraqo spraqo = com.spire.presentation.packages.spraqo.spr_u2530__u251A_/* $VF was: spr┰┚ */(sprmzo);
               i1++;
               aspraqo[i2] = spraqo;
            }

            for (int l1 = i1 = 0; l1 < (k & 65535); l1 = ++i1) {
               spr_u2586__u2526_/* $VF was: spr▆┦ */(sprruo, aspraqo[i1]);
               if (sprpdjax__local68_18.spr_u25A6_/* $VF was: spr▦ */() > abyte.length) {
                  return sprdcp.spr_u25A4__u251E_/* $VF was: spr▤┞ */(abyte, 65535 - (i & 65535));
               }
            }

            return sprpdjax__local68_18.spr_u2584__u222B_/* $VF was: spr▄∫ */();
         } finally {
            if (sprpdjax__local68_18 != null) {
               sprpdjax__local68_18.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      } finally {
         if (sprpdjax != null) {
            sprpdjax.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   @sprtea
   public static byte[] spr_u2506__u2526_/* $VF was: spr┆┦ */(byte[] abyte) {
      sprpdja sprpdjax = new sprpdja(abyte);

      try {
         sprmzo sprmzo = new sprmzo(sprpdjax);
         sprpdja sprpdjax__local131_18 = new sprpdja();

         try {
            sprruo sprruo = new sprruo(sprpdjax__local131_18);
            int i = abyte.length / 2;
            sprruo.spr_u2501__u2517_/* $VF was: spr━┗ */(i);
            short short1 = 0;

            int j;
            for (int i2 = j = 0; i2 < i; i2 = ++j) {
               short short2;
               int k = (short2 = sprmzo.spr_u2592__u2503_/* $VF was: spr▒┃ */()) - short1;
               short1 = short2;
               boolean flag = k < 0;
               int l = flag ? 0 - k : k;
               int i1;
               if ((i1 = l / 238) > 8 || k == -32768) {
                  sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-18);
                  sprruo.spr_u2501__u2517_/* $VF was: spr━┗ */(k);
               } else if (flag) {
                  int j1 = 239 + i1;
                  sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)j1);
                  int k1;
                  sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(k1 = l - i1 * 238));
               } else {
                  if (i1 > 0) {
                     int l1 = 248 + i1 - 1;
                     sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)l1);
                     l -= i1 * 238;
                  }

                  sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)l);
               }
            }

            return sprpdjax__local131_18.spr_u2584__u222B_/* $VF was: spr▄∫ */();
         } finally {
            if (sprpdjax__local131_18 != null) {
               sprpdjax__local131_18.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      } finally {
         if (sprpdjax != null) {
            sprpdjax.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   @sprtea
   public static sprmep spr_u251C__u201D_/* $VF was: spr├” */(byte[] abyte) {
      sprpdja sprpdja = new sprpdja(abyte);

      try {
         sprhyo sprhyo;
         if (!(sprhyo = new sprhyo(sprpdja)).spr_u215B__u251C_/* $VF was: spr⅛├ */()) {
            return null;
         }

         sprhyo.spr_u2046__u251D_/* $VF was: spr⁆┝ */("head");
         sprnuo sprnuo = com.spire.presentation.packages.sprnuo.spr_u2530__u251A_/* $VF was: spr┰┚ */(sprhyo.spr_u2513__u251D_/* $VF was: spr┓┝ */());
         sprhyo.spr_u2046__u251D_/* $VF was: spr⁆┝ */("maxp");
         sprtap sprtap = new sprtap(sprhyo.spr_u2513__u251D_/* $VF was: spr┓┝ */());
         sprhyo.spr_u2046__u251D_/* $VF was: spr⁆┝ */("hhea");
         sprvvo sprvvo = new sprvvo(sprhyo.spr_u2513__u251D_/* $VF was: spr┓┝ */());
         sprhyo.spr_u2046__u251D_/* $VF was: spr⁆┝ */("hmtx");
         spryro spryro = new spryro(sprhyo.spr_u2513__u251D_/* $VF was: spr┓┝ */(), sprvvo.spr_u2018_ & 65535, sprtap.spr_u00AE_ & 65535);
         sprfso sprfso = new sprfso(sprhyo.spr_u2019__u2525_/* $VF was: spr’┥ */().spr_u203C_);
         sprmep sprmep = new sprmep();
         Iterator iterator = sprhyo.spr_u257F__u251D_/* $VF was: spr╿┝ */().spr_u2517__u251F_/* $VF was: spr┗┟ */().iterator();

         while (iterator.hasNext()) {
            String s = ((sprkto)iterator.next()).spr_u2020_;
            switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
               case 0:

                  byte[] abyte1 = spr_u2546__u251E_/* $VF was: spr╆┞ */(sprhyo.spr_u258A__u251D_/* $VF was: spr▊┝ */(s), sprtap.spr_u00AE_, sprnuo.spr_u2018_, spryro);
                  sprfso.spr_u250A__u00AC_/* $VF was: spr┊¬ */(s, abyte1);
                  break;
               case 1:
                  sprfso.spr_u250A__u00AC_/* $VF was: spr┊¬ */(s, spr_u25A0__u2526_/* $VF was: spr■┦ */(sprhyo.spr_u258A__u251D_/* $VF was: spr▊┝ */(s)));
                  break;
               case 2:
                  sprfso.spr_u250A__u00AC_/* $VF was: spr┊¬ */(s, spr_u2506__u2526_/* $VF was: spr┆┦ */(sprhyo.spr_u258A__u251D_/* $VF was: spr▊┝ */(s)));
                  break;
               case 3:
                  byte[] abyte2 = new byte[0];
                  boolean flag = true;
                  sprfso.spr_u250A__u00AC_/* $VF was: spr┊¬ */(s, abyte2);
                  break;
               case 4:
                  sprmep = sprhep.spr_u2547__u2526_/* $VF was: spr╇┦ */(sprhyo, sprnuo.spr_u2505__u251C_/* $VF was: spr┅├ */());
                  sprfso.spr_u250A__u00AC_/* $VF was: spr┊¬ */(s, sprmep.spr_u2583__u251E_/* $VF was: spr▃┞ */());
                  break;
               default:
                  sprfso.spr_u250A__u00AC_/* $VF was: spr┊¬ */(s, sprhyo.spr_u258A__u251D_/* $VF was: spr▊┝ */(s));
            }
         }

         sprmep.spr_u2551__u251E_/* $VF was: spr║┞ */(sprfso.spr_u2519__u00A9_/* $VF was: spr┙© */());
         return sprmep;
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "hdmx";
      astring[1] = "VDMX";
      astring[2] = "cvt ";
      astring[3] = "loca";
      astring[4] = "glyf";
      spr_u2031_ = new sprusca(astring);
   }

   private static void spr_u2586__u2526_(com.spire.presentation.packages.sprruo arg0, com.spire.presentation.packages.spraqo arg1) {
      com.spire.presentation.packages.sprwxo[] recoveredValue0 = ((com.spire.presentation.packages.spraqo)(arg1)).spr_u203C_;
      int recoveredValue1 = recoveredValue0.length;
      ((com.spire.presentation.packages.sprruo)(arg0)).spr_u251B__u2517_((int)(recoveredValue1));
      int recoveredValue2 = ((com.spire.presentation.packages.spraqo)(arg1)).spr_u2512__u2524_();
      ((com.spire.presentation.packages.sprruo)(arg0)).spr_u2501__u2517_((int)(recoveredValue2));
      int recoveredValue3 = ((com.spire.presentation.packages.spraqo)(arg1)).spr_u2503__u2524_();
      ((com.spire.presentation.packages.sprruo)(arg0)).spr_u2501__u2517_((int)(recoveredValue3));
      int recoveredValue4 = 8;
      com.spire.presentation.packages.spreen recoveredValue5 = ((com.spire.presentation.packages.sprruo)(arg0)).spr_u251A__u250B_();
      com.spire.presentation.packages.sprpdja recoveredValue6 = (com.spire.presentation.packages.sprpdja)(recoveredValue5);
      com.spire.presentation.packages.sprpdja recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprsep recoveredValue9 = new com.spire.presentation.packages.sprsep((com.spire.presentation.packages.sprpdja)(recoveredValue7));
      com.spire.presentation.packages.sprsep recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprwxo[] recoveredValue11 = ((com.spire.presentation.packages.spraqo)(arg1)).spr_u203C_;
      com.spire.presentation.packages.sprwxo[] recoveredValue12 = recoveredValue11;
      int recoveredValue13 = recoveredValue11.length;
      int recoveredValue14 = recoveredValue13;
      int recoveredValue15 = 0;
      int recoveredValue16 = (int)(recoveredValue4);
      int recoveredValue17 = (int)(recoveredValue15);
      int recoveredValue18 = (int)(0);
      looprecoveredValue19: while (true) {
         if (recoveredValue18 >= recoveredValue14) {
            ((com.spire.presentation.packages.sprsep)(recoveredValue10)).spr_u222D__u00AE_();
            return;
         } else {
            com.spire.presentation.packages.sprwxo recoveredValue20 = recoveredValue12[recoveredValue17];
            com.spire.presentation.packages.sprwxo recoveredValue21 = recoveredValue20;
            int recoveredValue22 = recoveredValue16 + (1);
            int recoveredValue23 = (recoveredValue16 & 65535);
            com.spire.presentation.packages.sprlgp.spr_u2538__u251E_((com.spire.presentation.packages.sprsep)(recoveredValue10), (com.spire.presentation.packages.sprwxo)(recoveredValue21), (com.spire.presentation.packages.spraqo)(arg1), (int)(recoveredValue23));
            int recoveredValue24 = recoveredValue17 + (1);
            int recoveredValue25 = (int)(recoveredValue22);
            int recoveredValue26 = (int)(recoveredValue24);
            int recoveredValue27 = (int)(recoveredValue24);
            recoveredValue16 = recoveredValue25;
            recoveredValue17 = recoveredValue26;
            recoveredValue18 = recoveredValue27;
            continue looprecoveredValue19;
         }
      }
   }

   private static void spr_u2538__u251E_(com.spire.presentation.packages.sprsep arg0, com.spire.presentation.packages.sprwxo arg1, com.spire.presentation.packages.spraqo arg2, int arg3) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprwxo)(arg1)).spr_u2031_;
      int recoveredValue1 = (recoveredValue0 & 65535);
      int recoveredValue2 = ((com.spire.presentation.packages.spraqo)(arg2)).spr_u2512__u2524_();
      int recoveredValue3 = (recoveredValue1 * recoveredValue2);
      int recoveredValue4 = (recoveredValue3 + 1024);
      int recoveredValue5 = (recoveredValue4 / 2048);
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = ((com.spire.presentation.packages.sprwxo)(arg1)).spr_u2031_;
      int recoveredValue8 = (recoveredValue7 & 65535);
      int recoveredValue9 = ((com.spire.presentation.packages.spraqo)(arg2)).spr_u2503__u2524_();
      int recoveredValue10 = (recoveredValue8 * recoveredValue9);
      int recoveredValue11 = (recoveredValue10 + 1024);
      int recoveredValue12 = -(recoveredValue11);
      int recoveredValue13 = (recoveredValue12 / 2048);
      int recoveredValue14 = recoveredValue13;
      int recoveredValue15 = ((com.spire.presentation.packages.sprwxo)(arg1)).spr_u2031_;
      int recoveredValue16 = (recoveredValue15 & 65535);
      int recoveredValue17 = (recoveredValue16 - arg3);
      int recoveredValue18 = recoveredValue17;
      short recoveredValue19 = ((com.spire.presentation.packages.sprwxo)(arg1)).spr_u203C_;
      int recoveredValue20 = (recoveredValue19 - recoveredValue6);
      int recoveredValue21 = recoveredValue20;
      short recoveredValue22 = ((com.spire.presentation.packages.sprwxo)(arg1)).spr_u201D_;
      int recoveredValue23 = (recoveredValue22 - recoveredValue14);
      int recoveredValue24 = recoveredValue23;
      short recoveredValue25 = (short)(recoveredValue18);
      int recoveredValue26 = ((com.spire.presentation.packages.sprsep)(arg0)).spr_u25A6__u251E_((short)(recoveredValue25));
      short recoveredValue27 = (short)(recoveredValue21);
      int recoveredValue28 = ((com.spire.presentation.packages.sprsep)(arg0)).spr_u25A6__u251E_((short)(recoveredValue27));
      short recoveredValue29 = (short)(recoveredValue24);
      int recoveredValue30 = ((com.spire.presentation.packages.sprsep)(arg0)).spr_u25A6__u251E_((short)(recoveredValue29));
      return;
   }
}
