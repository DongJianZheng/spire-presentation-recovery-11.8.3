package com.spire.presentation.packages;

public class sprwcea implements sprjfa {
   private sprtcfa spr_u2031_;

   public static boolean spr_u3020__u00A9__uFEFF__u2014_/* $VF was: spr〠©﻿— */(sprvsea sprvsea) {
      boolean flag = false;
      sprvsea sprvseax = sprvsea;

      while (sprvseax.spr_u25A6_/* $VF was: spr▦ */() < sprvsea.spr_u2031__u2013_/* $VF was: spr‱– */()) {
         if (spr_u252D__u00AE__uFEFF__u2014_/* $VF was: spr┭®﻿— */(sprvsea) == -38) {
            flag = true;
            return true;
         }

         sprvseax = sprvsea;
         sprvsea.spr_u2509__u2502_/* $VF was: spr┉│ */((sprvsea.spr_u2501__u00A9_/* $VF was: spr━© */() << 8 | sprvsea.spr_u2501__u00A9_/* $VF was: spr━© */()) - 2, 1);
      }

      return flag;
   }

   public static byte spr_u252D__u00AE__uFEFF__u2014_/* $VF was: spr┭®﻿— */(sprvsea sprvsea) {
      byte b0 = 0;
      byte[] abyte1 = new byte[1];
      boolean flag3 = true;
      abyte1[0] = b0;
      byte[] abyte = abyte1;
      boolean flag = !spr_u250D__u00AE__uFEFF__u2014_/* $VF was: spr┍®﻿— */(sprvsea, abyte);
      b0 = abyte[0];
      if (flag) {
         return -1;
      }

      while ((b0 & 255) != 255) {
         abyte[0] = b0;
         boolean flag1 = !spr_u250D__u00AE__uFEFF__u2014_/* $VF was: spr┍®﻿— */(sprvsea, abyte);
         b0 = abyte[0];
         if (flag1) {
            return -1;
         }
      }

      do {
         abyte[0] = b0;
         boolean flag2 = !spr_u250D__u00AE__uFEFF__u2014_/* $VF was: spr┍®﻿— */(sprvsea, abyte);
         b0 = abyte[0];
         if (flag2) {
            return -1;
         }
      } while ((b0 & 255) == 255);

      return sprjeq.spr_u257B__u2530_/* $VF was: spr╻┰ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprngfa.class), spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(b0)) ? b0 : -1;
   }

   @Override
   public sprmsea spr_u250C__u2019_/* $VF was: spr┌’ */(sprvsea sprvsea, sprofea sprofea) {
      return spr_u251F__u00AE__uFEFF__u2014_/* $VF was: spr┟®﻿— */(sprvsea, sprofea);
   }

   public static boolean spr_u2590__u00A9__uFEFF__u2014_/* $VF was: spr▐©﻿— */(sprvsea sprvsea) {
      int i = sprvsea.spr_u2501__u00A9_/* $VF was: spr━© */();
      int j = sprvsea.spr_u2501__u00A9_/* $VF was: spr━© */();
      return i == 255 || j == 216;
   }

   public sprtcfa spr_u251C__u00AE__uFEFF__u2014_/* $VF was: spr├®﻿— */() {
      return this.spr_u2031_;
   }

   public static sprpzea spr_u251F__u00AE__uFEFF__u2014_/* $VF was: spr┟®﻿— */(sprvsea sprvsea, sprofea sprofea) {
      sprzjea sprzjea = null;

      try {
         sprzjea = spr_u253C__u00AE__uFEFF__u2014_/* $VF was: spr┼®﻿— */(sprvsea, sprofea);
      } catch (sprfifa sprfifa) {
         return new sprpzea(1, 1);
      }

      sprpzea sprpzea = new sprpzea(
         sprzjea.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
         sprzjea.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
         sprzjea.spr_u2582__u2517_/* $VF was: spr▂┗ */(),
         sprzjea.spr_u215C__u00A9__uFEFF__u2014_/* $VF was: spr⅜©﻿— */()
      );
      sprpzea.spr_u2158__u00A9__uFEFF__u2014_/* $VF was: spr⅘©﻿— */(sprzjea.spr_u2326__u00AE__uFEFF__u2014_/* $VF was: spr⌦®﻿— */());
      sprpzea.spr_u257D__u00AE__uFEFF__u2014_/* $VF was: spr╽®﻿— */(sprzjea.spr_u232D__u00AE__uFEFF__u2014_/* $VF was: spr⌭®﻿— */());
      sprzjea.spr_u215C__u00A9__uFEFF__u2014_/* $VF was: spr⅜©﻿— */().spr_u250F__u00A9__uFEFF__u2014_/* $VF was: spr┏©﻿— */(sprpzea);
      sprpzea.spr_u252B__u00AE__uFEFF__u2014_/* $VF was: spr┫®﻿— */(sprzjea.spr_u2524__u00AE__uFEFF__u2014_/* $VF was: spr┤®﻿— */());
      sprpzea.spr_u222F__u00AE__uFEFF__u2014_/* $VF was: spr∯®﻿— */(sprzjea.spr_u2018__u00AE__uFEFF__u2014_/* $VF was: spr‘®﻿— */());
      sprpzea.spr_u2328__u2503_/* $VF was: spr⌨┃ */(sprzjea.spr_u2120__u2500_/* $VF was: spr℠─ */());
      return sprpzea;
   }

   public static sprbkfa spr_u2153__u00A9__uFEFF__u2014_/* $VF was: spr⅓©﻿— */(spregfa spregfa) {
      int i = 0;
      int[] aint1 = new int[1];
      boolean flag = true;
      aint1[0] = i;
      int[] aint = aint1;
      spregfa.spr_u2440__u00B6__uFEFF__u2014_/* $VF was: spr⑀¶﻿— */(aint);
      i = aint[0];
      i -= 2;
      int j = i;
      sprpdja sprpdja = new sprpdja();
      int l = j;

      while (l > 0) {
         byte[] abyte2 = new byte[i];
         flag = true;
         byte[] abyte = abyte2;
         if (!spregfa.spr_u2339__u00B6__uFEFF__u2014_/* $VF was: spr⌹¶﻿— */()) {
            throw new sprfifa(
               sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("%9\b6\t,F(\u0007*\u0015=F>\u000f4\u0003v"),
               new sprxifa(sprbhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\"wmf#l8d%#)b9bmj##>w?f,nc"))
            );
         }

         int k = spregfa.spr_u2511__u00A7__uFEFF__u2014_/* $VF was: spr┑§﻿— */(abyte, j);
         sprpdja.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, k);
         l = j -= k;
      }

      sprpdja.spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 0);
      byte[] abyte3 = new byte[6];
      boolean flag1 = true;
      byte[] abyte1 = abyte3;
      sprpdja.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte1, 0, abyte1.length);
      String s = sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte1, 0, abyte1.length);
      sprbkfa sprbkfa = null;
      if (sprraia.spr_u2521__u21C6__uFEFF__u2014_/* $VF was: spr┡⇆﻿— */(s, sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("# \u000f>"))) {
         try {
            sprbsea sprbsea;
            (sprbkfa = sprrlea.spr_u2243__u00AE__uFEFF__u2014_/* $VF was: spr≃®﻿— */(sprbsea = sprrlea.spr_u222E__u00AE__uFEFF__u2014_/* $VF was: spr∮®﻿— */(sprpdja)))
               .spr_u250C__u2019__uFEFF__u2014_/* $VF was: spr┌’﻿— */(spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprbsea, sprzqea.class));
            return sprbkfa;
         } catch (RuntimeException runtimeexception) {
            return null;
         }
      } else {
         return sprbkfa;
      }
   }

   public static void spr_u2520__u00A9__uFEFF__u2014_/* $VF was: spr┠©﻿— */(spregfa spregfa) {
      int i = 0;
      int[] aint1 = new int[1];
      boolean flag = true;
      aint1[0] = i;
      int[] aint = aint1;
      if (spregfa.spr_u2440__u00B6__uFEFF__u2014_/* $VF was: spr⑀¶﻿— */(aint)) {
         spregfa.spr_u233E__u00A7__uFEFF__u2014_/* $VF was: spr⌾§﻿— */((i = aint[0]) - 2);
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static com.spire.presentation.packages.sprzjea spr_u253C__u00AE__uFEFF__u2014_(com.spire.presentation.packages.sprvsea arg0, com.spire.presentation.packages.sprofea arg1) {
      com.spire.presentation.packages.sprzjea recoveredValue1 = new com.spire.presentation.packages.sprzjea();
      com.spire.presentation.packages.sprzjea recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.spryffa recoveredValue4 = new com.spire.presentation.packages.spryffa();
      com.spire.presentation.packages.spryffa recoveredValue5 = recoveredValue4;
      long recoveredValue6 = ((com.spire.presentation.packages.sprvsea)(arg0)).spr_u2509__u2502_((long)(0L), (int)(0));
      boolean recoveredValue7 = com.spire.presentation.packages.sprwcea.spr_u2590__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprvsea)(arg0));
      if (!((recoveredValue7 ? 1 : 0) != 0)) {
         com.spire.presentation.packages.sprfifa recoveredValue15 = new com.spire.presentation.packages.sprfifa((java.lang.String)((com.spire.presentation.packages.sprbhea.spr_u2156__u201C_((java.lang.String)(("@,m#l9#=b?p(#+j!fc"))))), (com.spire.presentation.packages.sprcqq)((new com.spire.presentation.packages.sprxifa((java.lang.String)((com.spire.presentation.packages.sprmnja.spr_u2156__u201C_((java.lang.String)(("(7\u0012x\u0007x\f(\u0003?F<\u0007,\u0007v")))))))));
         throw recoveredValue15;
      }
      com.spire.presentation.packages.spriifa recoveredValue17 = new com.spire.presentation.packages.spriifa();
      com.spire.presentation.packages.spriifa recoveredValue18 = recoveredValue17;
      java.lang.Class recoveredValue19 = com.spire.presentation.packages.sprwmea.class;
      com.spire.presentation.packages.sprjjfa recoveredValue21 = new com.spire.presentation.packages.sprjjfa((com.spire.presentation.packages.sprvsea)(arg0));
      ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u2449__u00B6__uFEFF__u2014_((com.spire.presentation.packages.sprjjfa)(recoveredValue21));
      boolean recoveredValue22 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(arg1), (java.lang.Class)(recoveredValue19));
      joinrecoveredValue23: {
if ((recoveredValue22 ? 1 : 0) == 0) {
         
         break joinrecoveredValue23;
      } else {
         com.spire.presentation.packages.sprjjfa recoveredValue25 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
         java.lang.Class recoveredValue26 = com.spire.presentation.packages.sprwmea.class;
         java.lang.Object recoveredValue27 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(arg1), (java.lang.Class)(recoveredValue26));
         com.spire.presentation.packages.sprwmea recoveredValue28 = (com.spire.presentation.packages.sprwmea)((java.lang.Object)(recoveredValue27));
         ((com.spire.presentation.packages.sprjjfa)(recoveredValue25)).spr_u2540__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprwmea)(recoveredValue28));
         
         break joinrecoveredValue23;
      }
      }
      com.spire.presentation.packages.sprjjfa recoveredValue30 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
      com.spire.presentation.packages.sprpdja recoveredValue31 = ((com.spire.presentation.packages.spryffa)(recoveredValue5)).spr_u2578__u2026__uFEFF__u2014_();
      ((com.spire.presentation.packages.sprjjfa)(recoveredValue30)).spr_u25A2__u00B6__uFEFF__u2014_((com.spire.presentation.packages.sprpdja)(recoveredValue31));
      long recoveredValue32 = ((com.spire.presentation.packages.sprvsea)(arg0)).spr_u25A6_();
      ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u2515__u00A7__uFEFF__u2014_((long)(recoveredValue32));
      java.lang.Object recoveredValue33 = null;
      java.lang.Object recoveredValue34 = null;
      java.lang.Object recoveredValue35 = null;
      int recoveredValue36 = 0;
      int recoveredValue37 = 0;
      int recoveredValue38 = 0;
      java.lang.Object recoveredValue39 = null;
      com.spire.presentation.packages.sprbkfa recoveredValue41 = (com.spire.presentation.packages.sprbkfa)((com.spire.presentation.packages.sprbkfa)(recoveredValue33));
      com.spire.presentation.packages.sprtcfa recoveredValue42 = (com.spire.presentation.packages.sprtcfa)((com.spire.presentation.packages.sprtcfa)(recoveredValue34));
      com.spire.presentation.packages.sprpgfa recoveredValue43 = (com.spire.presentation.packages.sprpgfa)((com.spire.presentation.packages.sprpgfa)(recoveredValue35));
      int recoveredValue44 = (int)(recoveredValue36);
      int recoveredValue45 = (int)(recoveredValue37);
      int recoveredValue46 = (int)(recoveredValue38);
      char[] recoveredValue47 = (char[])((char[])(recoveredValue39));
      com.spire.presentation.packages.sprbkfa recoveredValue540;
      com.spire.presentation.packages.sprtcfa recoveredValue541;
      com.spire.presentation.packages.sprpgfa recoveredValue542;
      int recoveredValue543;
      int recoveredValue544;
      int recoveredValue545;
      char[] recoveredValue546;
      loopExitrecoveredValue40: {
looprecoveredValue48: while (true) {
         if (recoveredValue46 != 0) {
            recoveredValue540 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
recoveredValue541 = (com.spire.presentation.packages.sprtcfa)(recoveredValue42);
recoveredValue542 = (com.spire.presentation.packages.sprpgfa)(recoveredValue43);
recoveredValue543 = (int)(recoveredValue44);
recoveredValue544 = (int)(recoveredValue45);
recoveredValue545 = (int)(recoveredValue46);
recoveredValue546 = (char[])(recoveredValue47);
            break loopExitrecoveredValue40;
         } else {
            com.spire.presentation.packages.sprjjfa recoveredValue50 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
            com.spire.presentation.packages.spregfa recoveredValue51 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue50)).spr_u2528__u2026__uFEFF__u2014_();
            byte recoveredValue52 = ((com.spire.presentation.packages.spregfa)(recoveredValue51)).spr_u232B__u00B6__uFEFF__u2014_();
            byte recoveredValue53 = recoveredValue52;
            switch ((int)(recoveredValue52)) {
               case -64: case -63: case -62: {
               com.spire.presentation.packages.sprtcfa recoveredValue54 = (com.spire.presentation.packages.sprtcfa)(recoveredValue42);
               com.spire.presentation.packages.sprpgfa recoveredValue55 = (com.spire.presentation.packages.sprpgfa)(recoveredValue43);
               int recoveredValue56 = (int)(recoveredValue45);
               char[] recoveredValue57 = (char[])(recoveredValue47);
               int recoveredValue58 = (int)(recoveredValue53);
               looprecoveredValue59: while (true) {
                  int recoveredValue63;
                  joinrecoveredValue60: {
            if (recoveredValue58 != -62) {
                     recoveredValue63 = (int)(-64);
                     break joinrecoveredValue60;
                  } else {
                     recoveredValue63 = (int)(-62);
                     break joinrecoveredValue60;
                  }
                  }
                  int recoveredValue64 = recoveredValue63;
                  com.spire.presentation.packages.sprjjfa recoveredValue65 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                  com.spire.presentation.packages.spregfa recoveredValue66 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue65)).spr_u2528__u2026__uFEFF__u2014_();
                  com.spire.presentation.packages.sprsafa recoveredValue67 = com.spire.presentation.packages.sprsafa.spr_u25A5__u00B6__uFEFF__u2014_((com.spire.presentation.packages.spregfa)(recoveredValue66), (byte)((byte)(recoveredValue64)));
                  com.spire.presentation.packages.sprsafa recoveredValue68 = recoveredValue67;
                  java.lang.Class recoveredValue69 = com.spire.presentation.packages.sprwmea.class;
                  ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u2583__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprsafa)(recoveredValue68));
                  boolean recoveredValue70 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(arg1), (java.lang.Class)(recoveredValue69));
                  int recoveredValue94;
                  joinrecoveredValue71: {
            if ((recoveredValue70 ? 1 : 0) == 0) {
                     int recoveredValue72 = com.spire.presentation.packages.sprwcea.spr_u252C__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprsafa)(recoveredValue68), (com.spire.presentation.packages.sprpgfa)(recoveredValue55), (com.spire.presentation.packages.sprtcfa)(recoveredValue54));
                     int recoveredValue73 = recoveredValue72;
                     recoveredValue94 = (int)(recoveredValue73);
                     break joinrecoveredValue71;
                  } else {
                     java.lang.Class recoveredValue75 = com.spire.presentation.packages.sprwmea.class;
                     java.lang.Object recoveredValue76 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(arg1), (java.lang.Class)(recoveredValue75));
                     com.spire.presentation.packages.sprwmea recoveredValue77 = (com.spire.presentation.packages.sprwmea)((java.lang.Object)(recoveredValue76));
                     int recoveredValue78 = ((com.spire.presentation.packages.sprwmea)(recoveredValue77)).spr_u258A__u251B_();
                     int recoveredValue79 = recoveredValue78;
                     switch ((int)(recoveredValue78)) {
                        case 0: {
                        int recoveredValue80 = (int)(0);
                        looprecoveredValue81: while (true) {
                           int recoveredValue82 = recoveredValue80;
                           recoveredValue94 = (int)(recoveredValue82);
                           break joinrecoveredValue71;
                        }
                        }
                        case 1: {
                        int recoveredValue84 = 3;
                        recoveredValue94 = (int)(recoveredValue84);
                        break joinrecoveredValue71;
                        }
                        case 2: {
                        int recoveredValue86 = 4;
                        recoveredValue94 = (int)(recoveredValue86);
                        break joinrecoveredValue71;
                        }
                        case 3: {
                        int recoveredValue88 = 5;
                        recoveredValue94 = (int)(recoveredValue88);
                        break joinrecoveredValue71;
                        }
                        case 4: {
                        int recoveredValue90 = 2;
                        recoveredValue94 = (int)(recoveredValue90);
                        break joinrecoveredValue71;
                        }
                        default: {
                        int recoveredValue92 = 1;
                        recoveredValue94 = (int)(recoveredValue92);
                        break joinrecoveredValue71;
                        }
                     }
                  }
                  }
                  switch ((int)(recoveredValue94)) {
                     case 0: {
                     com.spire.presentation.packages.sprkmfa recoveredValue95 = com.spire.presentation.packages.sprkmfa.spr_u222F__u201C__uFEFF__u2014_();
                     int recoveredValue96 = (int)(recoveredValue94);
                     com.spire.presentation.packages.sprkmfa recoveredValue97 = (com.spire.presentation.packages.sprkmfa)(recoveredValue95);
                     looprecoveredValue98: while (true) {
                        com.spire.presentation.packages.sprkmfa recoveredValue99 = recoveredValue97;
                        ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u3027__u00A9__uFEFF__u2014_((int)(recoveredValue96));
                        ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u2550__u00A7__uFEFF__u2014_((int)(recoveredValue96));
                        com.spire.presentation.packages.sprfpfa recoveredValue101 = new com.spire.presentation.packages.sprfpfa();
                        ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u2157__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprfpfa)(recoveredValue101));
                        com.spire.presentation.packages.sprfpfa recoveredValue102 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                        ((com.spire.presentation.packages.sprfpfa)(recoveredValue102)).spr_u2327__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(null));
                        com.spire.presentation.packages.sprfpfa recoveredValue103 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                        ((com.spire.presentation.packages.sprfpfa)(recoveredValue103)).spr_u3028__u2019__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprfpfa recoveredValue104 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                        ((com.spire.presentation.packages.sprfpfa)(recoveredValue104)).spr_u2520__u2019__uFEFF__u2014_((com.spire.presentation.packages.sprwaa)(null));
                        com.spire.presentation.packages.sprfpfa recoveredValue105 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                        byte recoveredValue106 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u215A__u250A_();
                        int recoveredValue107 = (recoveredValue106 & 255);
                        com.spire.presentation.packages.sprgffa[] recoveredValue108 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u2026__u2026__uFEFF__u2014_();
                        int recoveredValue109 = recoveredValue108.length;
                        int recoveredValue110 = (recoveredValue107 * recoveredValue109);
                        int recoveredValue111 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u2546__uFEFF__u2014_();
                        int recoveredValue112 = (recoveredValue111 & 65535);
                        int recoveredValue113 = (recoveredValue110 * recoveredValue112);
                        ((com.spire.presentation.packages.sprfpfa)(recoveredValue105)).spr_u322C__u20DD__u2019__uFEFF__u2014_((int)(recoveredValue113));
                        com.spire.presentation.packages.sprfpfa recoveredValue114 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                        ((com.spire.presentation.packages.sprfpfa)(recoveredValue114)).spr_u222E__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprkmfa)(recoveredValue99));
                        com.spire.presentation.packages.sprjjfa recoveredValue115 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprjjfa)(recoveredValue115)).spr_u25CF__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprsafa)(recoveredValue68));
                        int recoveredValue116 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u2546__uFEFF__u2014_();
                        int recoveredValue117 = (recoveredValue116 & 65535);
                        ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u2504__u00A7_((int)(recoveredValue117));
                        int recoveredValue118 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u3181_();
                        int recoveredValue119 = (recoveredValue118 & 65535);
                        ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u2519__u00A7_((int)(recoveredValue119));
                        com.spire.presentation.packages.sprxeea recoveredValue121 = new com.spire.presentation.packages.sprxeea((com.spire.presentation.packages.spriifa)(recoveredValue18));
                        ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u215E__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprxeea)(recoveredValue121));
                        com.spire.presentation.packages.sprjjfa recoveredValue122 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                        com.spire.presentation.packages.sprpdja recoveredValue123 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue122)).spr_u2550__u00A9__uFEFF__u2014_();
                        long recoveredValue124 = ((com.spire.presentation.packages.sprpdja)(recoveredValue123)).spr_u2031__u2013_();
                        int recoveredValue125 = (recoveredValue124 > 0L ? 1 : recoveredValue124 == 0L ? 0 : -1);
                        if (recoveredValue125 <= 0) {
                           com.spire.presentation.packages.sprbkfa recoveredValue126 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
                           com.spire.presentation.packages.sprtcfa recoveredValue127 = (com.spire.presentation.packages.sprtcfa)(recoveredValue54);
                           com.spire.presentation.packages.sprpgfa recoveredValue128 = (com.spire.presentation.packages.sprpgfa)(recoveredValue55);
                           int recoveredValue129 = (int)(recoveredValue44);
                           int recoveredValue130 = (int)(recoveredValue56);
                           int recoveredValue131 = (int)(recoveredValue46);
                           char[] recoveredValue132 = (char[])(recoveredValue57);
                           recoveredValue41 = recoveredValue126;
                           recoveredValue42 = recoveredValue127;
                           recoveredValue43 = recoveredValue128;
                           recoveredValue44 = recoveredValue129;
                           recoveredValue45 = recoveredValue130;
                           recoveredValue46 = recoveredValue131;
                           recoveredValue47 = recoveredValue132;
                           continue looprecoveredValue48;
                        } else {
                           com.spire.presentation.packages.sprjjfa recoveredValue133 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                           com.spire.presentation.packages.sprpdja recoveredValue134 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue133)).spr_u2550__u00A9__uFEFF__u2014_();
                           long recoveredValue135 = ((com.spire.presentation.packages.sprpdja)(recoveredValue134)).spr_u2509__u2502_((long)(0L), (int)(0));
                           com.spire.presentation.packages.sprbfea recoveredValue139 = new com.spire.presentation.packages.sprbfea((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprjjfa)((((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_()))).spr_u2550__u00A9__uFEFF__u2014_())));
                           ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u215A__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprbfea)(recoveredValue139));
                           com.spire.presentation.packages.sprbfea recoveredValue140 = com.spire.presentation.packages.sprpmfa.spr_u2013__u201C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u2551__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprbfea)(recoveredValue140));
                           com.spire.presentation.packages.sprbkfa recoveredValue141 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
                           com.spire.presentation.packages.sprtcfa recoveredValue142 = (com.spire.presentation.packages.sprtcfa)(recoveredValue54);
                           com.spire.presentation.packages.sprpgfa recoveredValue143 = (com.spire.presentation.packages.sprpgfa)(recoveredValue55);
                           int recoveredValue144 = (int)(recoveredValue44);
                           int recoveredValue145 = (int)(recoveredValue56);
                           int recoveredValue146 = (int)(recoveredValue46);
                           char[] recoveredValue147 = (char[])(recoveredValue57);
                           recoveredValue41 = recoveredValue141;
                           recoveredValue42 = recoveredValue142;
                           recoveredValue43 = recoveredValue143;
                           recoveredValue44 = recoveredValue144;
                           recoveredValue45 = recoveredValue145;
                           recoveredValue46 = recoveredValue146;
                           recoveredValue47 = recoveredValue147;
                           continue looprecoveredValue48;
                        }
                     }
                     }
                     case 1: case 2: {
                     int recoveredValue148 = 1;
                     com.spire.presentation.packages.sprkmfa recoveredValue149 = com.spire.presentation.packages.sprkmfa.spr_u2539__u2019__uFEFF__u2014_();
                     com.spire.presentation.packages.sprkmfa recoveredValue150 = recoveredValue149;
                     ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u3027__u00A9__uFEFF__u2014_((int)(recoveredValue148));
                     ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u2550__u00A7__uFEFF__u2014_((int)(recoveredValue148));
                     com.spire.presentation.packages.sprfpfa recoveredValue152 = new com.spire.presentation.packages.sprfpfa();
                     ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u2157__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprfpfa)(recoveredValue152));
                     com.spire.presentation.packages.sprfpfa recoveredValue153 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                     ((com.spire.presentation.packages.sprfpfa)(recoveredValue153)).spr_u2327__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(null));
                     com.spire.presentation.packages.sprfpfa recoveredValue154 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                     ((com.spire.presentation.packages.sprfpfa)(recoveredValue154)).spr_u3028__u2019__uFEFF__u2014_((int)(0));
                     com.spire.presentation.packages.sprfpfa recoveredValue155 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                     ((com.spire.presentation.packages.sprfpfa)(recoveredValue155)).spr_u2520__u2019__uFEFF__u2014_((com.spire.presentation.packages.sprwaa)(null));
                     com.spire.presentation.packages.sprfpfa recoveredValue156 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                     byte recoveredValue157 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u215A__u250A_();
                     int recoveredValue158 = (recoveredValue157 & 255);
                     com.spire.presentation.packages.sprgffa[] recoveredValue159 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u2026__u2026__uFEFF__u2014_();
                     int recoveredValue160 = recoveredValue159.length;
                     int recoveredValue161 = (recoveredValue158 * recoveredValue160);
                     int recoveredValue162 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue163 = (recoveredValue162 & 65535);
                     int recoveredValue164 = (recoveredValue161 * recoveredValue163);
                     ((com.spire.presentation.packages.sprfpfa)(recoveredValue156)).spr_u322C__u20DD__u2019__uFEFF__u2014_((int)(recoveredValue164));
                     com.spire.presentation.packages.sprfpfa recoveredValue165 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                     ((com.spire.presentation.packages.sprfpfa)(recoveredValue165)).spr_u222E__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprkmfa)(recoveredValue150));
                     com.spire.presentation.packages.sprjjfa recoveredValue166 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprjjfa)(recoveredValue166)).spr_u25CF__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprsafa)(recoveredValue68));
                     int recoveredValue167 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue168 = (recoveredValue167 & 65535);
                     ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u2504__u00A7_((int)(recoveredValue168));
                     int recoveredValue169 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u3181_();
                     int recoveredValue170 = (recoveredValue169 & 65535);
                     ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u2519__u00A7_((int)(recoveredValue170));
                     com.spire.presentation.packages.sprxeea recoveredValue172 = new com.spire.presentation.packages.sprxeea((com.spire.presentation.packages.spriifa)(recoveredValue18));
                     ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u215E__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprxeea)(recoveredValue172));
                     com.spire.presentation.packages.sprjjfa recoveredValue173 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                     com.spire.presentation.packages.sprpdja recoveredValue174 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue173)).spr_u2550__u00A9__uFEFF__u2014_();
                     long recoveredValue175 = ((com.spire.presentation.packages.sprpdja)(recoveredValue174)).spr_u2031__u2013_();
                     int recoveredValue176 = (recoveredValue175 > 0L ? 1 : recoveredValue175 == 0L ? 0 : -1);
                     if (recoveredValue176 <= 0) {
                        com.spire.presentation.packages.sprbkfa recoveredValue177 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
                        com.spire.presentation.packages.sprtcfa recoveredValue178 = (com.spire.presentation.packages.sprtcfa)(recoveredValue54);
                        com.spire.presentation.packages.sprpgfa recoveredValue179 = (com.spire.presentation.packages.sprpgfa)(recoveredValue55);
                        int recoveredValue180 = (int)(recoveredValue44);
                        int recoveredValue181 = (int)(recoveredValue56);
                        int recoveredValue182 = (int)(recoveredValue46);
                        char[] recoveredValue183 = (char[])(recoveredValue57);
                        recoveredValue41 = recoveredValue177;
                        recoveredValue42 = recoveredValue178;
                        recoveredValue43 = recoveredValue179;
                        recoveredValue44 = recoveredValue180;
                        recoveredValue45 = recoveredValue181;
                        recoveredValue46 = recoveredValue182;
                        recoveredValue47 = recoveredValue183;
                        continue looprecoveredValue48;
                     } else {
                        com.spire.presentation.packages.sprjjfa recoveredValue184 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                        com.spire.presentation.packages.sprpdja recoveredValue185 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue184)).spr_u2550__u00A9__uFEFF__u2014_();
                        long recoveredValue186 = ((com.spire.presentation.packages.sprpdja)(recoveredValue185)).spr_u2509__u2502_((long)(0L), (int)(0));
                        com.spire.presentation.packages.sprbfea recoveredValue190 = new com.spire.presentation.packages.sprbfea((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprjjfa)((((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_()))).spr_u2550__u00A9__uFEFF__u2014_())));
                        ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u215A__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprbfea)(recoveredValue190));
                        com.spire.presentation.packages.sprbfea recoveredValue191 = com.spire.presentation.packages.sprpmfa.spr_u2013__u201C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u2551__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprbfea)(recoveredValue191));
                        com.spire.presentation.packages.sprbkfa recoveredValue192 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
                        com.spire.presentation.packages.sprtcfa recoveredValue193 = (com.spire.presentation.packages.sprtcfa)(recoveredValue54);
                        com.spire.presentation.packages.sprpgfa recoveredValue194 = (com.spire.presentation.packages.sprpgfa)(recoveredValue55);
                        int recoveredValue195 = (int)(recoveredValue44);
                        int recoveredValue196 = (int)(recoveredValue56);
                        int recoveredValue197 = (int)(recoveredValue46);
                        char[] recoveredValue198 = (char[])(recoveredValue57);
                        recoveredValue41 = recoveredValue192;
                        recoveredValue42 = recoveredValue193;
                        recoveredValue43 = recoveredValue194;
                        recoveredValue44 = recoveredValue195;
                        recoveredValue45 = recoveredValue196;
                        recoveredValue46 = recoveredValue197;
                        recoveredValue47 = recoveredValue198;
                        continue looprecoveredValue48;
                     }
                     }
                     case 3: {
                     com.spire.presentation.packages.sprkmfa recoveredValue199 = com.spire.presentation.packages.sprkmfa.spr_u25CD__u201C__uFEFF__u2014_();
                     com.spire.presentation.packages.sprkmfa recoveredValue200 = recoveredValue199;
                     ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u3027__u00A9__uFEFF__u2014_((int)(recoveredValue94));
                     ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u2550__u00A7__uFEFF__u2014_((int)(recoveredValue94));
                     com.spire.presentation.packages.sprfpfa recoveredValue202 = new com.spire.presentation.packages.sprfpfa();
                     ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u2157__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprfpfa)(recoveredValue202));
                     com.spire.presentation.packages.sprfpfa recoveredValue203 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                     ((com.spire.presentation.packages.sprfpfa)(recoveredValue203)).spr_u2327__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(null));
                     com.spire.presentation.packages.sprfpfa recoveredValue204 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                     ((com.spire.presentation.packages.sprfpfa)(recoveredValue204)).spr_u3028__u2019__uFEFF__u2014_((int)(0));
                     com.spire.presentation.packages.sprfpfa recoveredValue205 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                     ((com.spire.presentation.packages.sprfpfa)(recoveredValue205)).spr_u2520__u2019__uFEFF__u2014_((com.spire.presentation.packages.sprwaa)(null));
                     com.spire.presentation.packages.sprfpfa recoveredValue206 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                     byte recoveredValue207 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u215A__u250A_();
                     int recoveredValue208 = (recoveredValue207 & 255);
                     com.spire.presentation.packages.sprgffa[] recoveredValue209 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u2026__u2026__uFEFF__u2014_();
                     int recoveredValue210 = recoveredValue209.length;
                     int recoveredValue211 = (recoveredValue208 * recoveredValue210);
                     int recoveredValue212 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue213 = (recoveredValue212 & 65535);
                     int recoveredValue214 = (recoveredValue211 * recoveredValue213);
                     ((com.spire.presentation.packages.sprfpfa)(recoveredValue206)).spr_u322C__u20DD__u2019__uFEFF__u2014_((int)(recoveredValue214));
                     com.spire.presentation.packages.sprfpfa recoveredValue215 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                     ((com.spire.presentation.packages.sprfpfa)(recoveredValue215)).spr_u222E__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprkmfa)(recoveredValue200));
                     com.spire.presentation.packages.sprjjfa recoveredValue216 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprjjfa)(recoveredValue216)).spr_u25CF__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprsafa)(recoveredValue68));
                     int recoveredValue217 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue218 = (recoveredValue217 & 65535);
                     ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u2504__u00A7_((int)(recoveredValue218));
                     int recoveredValue219 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u3181_();
                     int recoveredValue220 = (recoveredValue219 & 65535);
                     ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u2519__u00A7_((int)(recoveredValue220));
                     com.spire.presentation.packages.sprxeea recoveredValue222 = new com.spire.presentation.packages.sprxeea((com.spire.presentation.packages.spriifa)(recoveredValue18));
                     ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u215E__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprxeea)(recoveredValue222));
                     com.spire.presentation.packages.sprjjfa recoveredValue223 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                     com.spire.presentation.packages.sprpdja recoveredValue224 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue223)).spr_u2550__u00A9__uFEFF__u2014_();
                     long recoveredValue225 = ((com.spire.presentation.packages.sprpdja)(recoveredValue224)).spr_u2031__u2013_();
                     int recoveredValue226 = (recoveredValue225 > 0L ? 1 : recoveredValue225 == 0L ? 0 : -1);
                     if (recoveredValue226 <= 0) {
                        com.spire.presentation.packages.sprbkfa recoveredValue227 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
                        com.spire.presentation.packages.sprtcfa recoveredValue228 = (com.spire.presentation.packages.sprtcfa)(recoveredValue54);
                        com.spire.presentation.packages.sprpgfa recoveredValue229 = (com.spire.presentation.packages.sprpgfa)(recoveredValue55);
                        int recoveredValue230 = (int)(recoveredValue44);
                        int recoveredValue231 = (int)(recoveredValue56);
                        int recoveredValue232 = (int)(recoveredValue46);
                        char[] recoveredValue233 = (char[])(recoveredValue57);
                        recoveredValue41 = recoveredValue227;
                        recoveredValue42 = recoveredValue228;
                        recoveredValue43 = recoveredValue229;
                        recoveredValue44 = recoveredValue230;
                        recoveredValue45 = recoveredValue231;
                        recoveredValue46 = recoveredValue232;
                        recoveredValue47 = recoveredValue233;
                        continue looprecoveredValue48;
                     } else {
                        com.spire.presentation.packages.sprjjfa recoveredValue234 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                        com.spire.presentation.packages.sprpdja recoveredValue235 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue234)).spr_u2550__u00A9__uFEFF__u2014_();
                        long recoveredValue236 = ((com.spire.presentation.packages.sprpdja)(recoveredValue235)).spr_u2509__u2502_((long)(0L), (int)(0));
                        com.spire.presentation.packages.sprbfea recoveredValue240 = new com.spire.presentation.packages.sprbfea((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprjjfa)((((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_()))).spr_u2550__u00A9__uFEFF__u2014_())));
                        ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u215A__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprbfea)(recoveredValue240));
                        com.spire.presentation.packages.sprbfea recoveredValue241 = com.spire.presentation.packages.sprpmfa.spr_u2013__u201C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u2551__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprbfea)(recoveredValue241));
                        com.spire.presentation.packages.sprbkfa recoveredValue242 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
                        com.spire.presentation.packages.sprtcfa recoveredValue243 = (com.spire.presentation.packages.sprtcfa)(recoveredValue54);
                        com.spire.presentation.packages.sprpgfa recoveredValue244 = (com.spire.presentation.packages.sprpgfa)(recoveredValue55);
                        int recoveredValue245 = (int)(recoveredValue44);
                        int recoveredValue246 = (int)(recoveredValue56);
                        int recoveredValue247 = (int)(recoveredValue46);
                        char[] recoveredValue248 = (char[])(recoveredValue57);
                        recoveredValue41 = recoveredValue242;
                        recoveredValue42 = recoveredValue243;
                        recoveredValue43 = recoveredValue244;
                        recoveredValue44 = recoveredValue245;
                        recoveredValue45 = recoveredValue246;
                        recoveredValue46 = recoveredValue247;
                        recoveredValue47 = recoveredValue248;
                        continue looprecoveredValue48;
                     }
                     }
                     case 4: {
                     com.spire.presentation.packages.sprkmfa recoveredValue249 = com.spire.presentation.packages.sprkmfa.spr_u253D__u201C__uFEFF__u2014_();
                     com.spire.presentation.packages.sprkmfa recoveredValue250 = recoveredValue249;
                     ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u3027__u00A9__uFEFF__u2014_((int)(recoveredValue94));
                     ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u2550__u00A7__uFEFF__u2014_((int)(recoveredValue94));
                     com.spire.presentation.packages.sprfpfa recoveredValue252 = new com.spire.presentation.packages.sprfpfa();
                     ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u2157__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprfpfa)(recoveredValue252));
                     com.spire.presentation.packages.sprfpfa recoveredValue253 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                     ((com.spire.presentation.packages.sprfpfa)(recoveredValue253)).spr_u2327__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(null));
                     com.spire.presentation.packages.sprfpfa recoveredValue254 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                     ((com.spire.presentation.packages.sprfpfa)(recoveredValue254)).spr_u3028__u2019__uFEFF__u2014_((int)(0));
                     com.spire.presentation.packages.sprfpfa recoveredValue255 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                     ((com.spire.presentation.packages.sprfpfa)(recoveredValue255)).spr_u2520__u2019__uFEFF__u2014_((com.spire.presentation.packages.sprwaa)(null));
                     com.spire.presentation.packages.sprfpfa recoveredValue256 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                     byte recoveredValue257 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u215A__u250A_();
                     int recoveredValue258 = (recoveredValue257 & 255);
                     com.spire.presentation.packages.sprgffa[] recoveredValue259 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u2026__u2026__uFEFF__u2014_();
                     int recoveredValue260 = recoveredValue259.length;
                     int recoveredValue261 = (recoveredValue258 * recoveredValue260);
                     int recoveredValue262 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue263 = (recoveredValue262 & 65535);
                     int recoveredValue264 = (recoveredValue261 * recoveredValue263);
                     ((com.spire.presentation.packages.sprfpfa)(recoveredValue256)).spr_u322C__u20DD__u2019__uFEFF__u2014_((int)(recoveredValue264));
                     com.spire.presentation.packages.sprfpfa recoveredValue265 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                     ((com.spire.presentation.packages.sprfpfa)(recoveredValue265)).spr_u222E__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprkmfa)(recoveredValue250));
                     com.spire.presentation.packages.sprjjfa recoveredValue266 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprjjfa)(recoveredValue266)).spr_u25CF__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprsafa)(recoveredValue68));
                     int recoveredValue267 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue268 = (recoveredValue267 & 65535);
                     ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u2504__u00A7_((int)(recoveredValue268));
                     int recoveredValue269 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u3181_();
                     int recoveredValue270 = (recoveredValue269 & 65535);
                     ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u2519__u00A7_((int)(recoveredValue270));
                     com.spire.presentation.packages.sprxeea recoveredValue272 = new com.spire.presentation.packages.sprxeea((com.spire.presentation.packages.spriifa)(recoveredValue18));
                     ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u215E__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprxeea)(recoveredValue272));
                     com.spire.presentation.packages.sprjjfa recoveredValue273 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                     com.spire.presentation.packages.sprpdja recoveredValue274 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue273)).spr_u2550__u00A9__uFEFF__u2014_();
                     long recoveredValue275 = ((com.spire.presentation.packages.sprpdja)(recoveredValue274)).spr_u2031__u2013_();
                     int recoveredValue276 = (recoveredValue275 > 0L ? 1 : recoveredValue275 == 0L ? 0 : -1);
                     if (recoveredValue276 <= 0) {
                        com.spire.presentation.packages.sprbkfa recoveredValue277 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
                        com.spire.presentation.packages.sprtcfa recoveredValue278 = (com.spire.presentation.packages.sprtcfa)(recoveredValue54);
                        com.spire.presentation.packages.sprpgfa recoveredValue279 = (com.spire.presentation.packages.sprpgfa)(recoveredValue55);
                        int recoveredValue280 = (int)(recoveredValue44);
                        int recoveredValue281 = (int)(recoveredValue56);
                        int recoveredValue282 = (int)(recoveredValue46);
                        char[] recoveredValue283 = (char[])(recoveredValue57);
                        recoveredValue41 = recoveredValue277;
                        recoveredValue42 = recoveredValue278;
                        recoveredValue43 = recoveredValue279;
                        recoveredValue44 = recoveredValue280;
                        recoveredValue45 = recoveredValue281;
                        recoveredValue46 = recoveredValue282;
                        recoveredValue47 = recoveredValue283;
                        continue looprecoveredValue48;
                     } else {
                        com.spire.presentation.packages.sprjjfa recoveredValue284 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                        com.spire.presentation.packages.sprpdja recoveredValue285 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue284)).spr_u2550__u00A9__uFEFF__u2014_();
                        long recoveredValue286 = ((com.spire.presentation.packages.sprpdja)(recoveredValue285)).spr_u2509__u2502_((long)(0L), (int)(0));
                        com.spire.presentation.packages.sprbfea recoveredValue290 = new com.spire.presentation.packages.sprbfea((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprjjfa)((((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_()))).spr_u2550__u00A9__uFEFF__u2014_())));
                        ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u215A__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprbfea)(recoveredValue290));
                        com.spire.presentation.packages.sprbfea recoveredValue291 = com.spire.presentation.packages.sprpmfa.spr_u2013__u201C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u2551__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprbfea)(recoveredValue291));
                        com.spire.presentation.packages.sprbkfa recoveredValue292 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
                        com.spire.presentation.packages.sprtcfa recoveredValue293 = (com.spire.presentation.packages.sprtcfa)(recoveredValue54);
                        com.spire.presentation.packages.sprpgfa recoveredValue294 = (com.spire.presentation.packages.sprpgfa)(recoveredValue55);
                        int recoveredValue295 = (int)(recoveredValue44);
                        int recoveredValue296 = (int)(recoveredValue56);
                        int recoveredValue297 = (int)(recoveredValue46);
                        char[] recoveredValue298 = (char[])(recoveredValue57);
                        recoveredValue41 = recoveredValue292;
                        recoveredValue42 = recoveredValue293;
                        recoveredValue43 = recoveredValue294;
                        recoveredValue44 = recoveredValue295;
                        recoveredValue45 = recoveredValue296;
                        recoveredValue46 = recoveredValue297;
                        recoveredValue47 = recoveredValue298;
                        continue looprecoveredValue48;
                     }
                     }
                     case 5: {
                     com.spire.presentation.packages.sprkmfa recoveredValue299 = com.spire.presentation.packages.sprkmfa.spr_u2512__u201C__uFEFF__u2014_();
                     com.spire.presentation.packages.sprkmfa recoveredValue300 = recoveredValue299;
                     ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u3027__u00A9__uFEFF__u2014_((int)(recoveredValue94));
                     ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u2550__u00A7__uFEFF__u2014_((int)(recoveredValue94));
                     com.spire.presentation.packages.sprfpfa recoveredValue302 = new com.spire.presentation.packages.sprfpfa();
                     ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u2157__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprfpfa)(recoveredValue302));
                     com.spire.presentation.packages.sprfpfa recoveredValue303 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                     ((com.spire.presentation.packages.sprfpfa)(recoveredValue303)).spr_u2327__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(null));
                     com.spire.presentation.packages.sprfpfa recoveredValue304 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                     ((com.spire.presentation.packages.sprfpfa)(recoveredValue304)).spr_u3028__u2019__uFEFF__u2014_((int)(0));
                     com.spire.presentation.packages.sprfpfa recoveredValue305 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                     ((com.spire.presentation.packages.sprfpfa)(recoveredValue305)).spr_u2520__u2019__uFEFF__u2014_((com.spire.presentation.packages.sprwaa)(null));
                     com.spire.presentation.packages.sprfpfa recoveredValue306 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                     byte recoveredValue307 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u215A__u250A_();
                     int recoveredValue308 = (recoveredValue307 & 255);
                     com.spire.presentation.packages.sprgffa[] recoveredValue309 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u2026__u2026__uFEFF__u2014_();
                     int recoveredValue310 = recoveredValue309.length;
                     int recoveredValue311 = (recoveredValue308 * recoveredValue310);
                     int recoveredValue312 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue313 = (recoveredValue312 & 65535);
                     int recoveredValue314 = (recoveredValue311 * recoveredValue313);
                     ((com.spire.presentation.packages.sprfpfa)(recoveredValue306)).spr_u322C__u20DD__u2019__uFEFF__u2014_((int)(recoveredValue314));
                     com.spire.presentation.packages.sprfpfa recoveredValue315 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u215D__u2018_();
                     ((com.spire.presentation.packages.sprfpfa)(recoveredValue315)).spr_u222E__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprkmfa)(recoveredValue300));
                     com.spire.presentation.packages.sprjjfa recoveredValue316 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprjjfa)(recoveredValue316)).spr_u25CF__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprsafa)(recoveredValue68));
                     int recoveredValue317 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue318 = (recoveredValue317 & 65535);
                     ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u2504__u00A7_((int)(recoveredValue318));
                     int recoveredValue319 = ((com.spire.presentation.packages.sprsafa)(recoveredValue68)).spr_u3181_();
                     int recoveredValue320 = (recoveredValue319 & 65535);
                     ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u2519__u00A7_((int)(recoveredValue320));
                     com.spire.presentation.packages.sprxeea recoveredValue322 = new com.spire.presentation.packages.sprxeea((com.spire.presentation.packages.spriifa)(recoveredValue18));
                     ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u215E__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprxeea)(recoveredValue322));
                     com.spire.presentation.packages.sprjjfa recoveredValue323 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                     com.spire.presentation.packages.sprpdja recoveredValue324 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue323)).spr_u2550__u00A9__uFEFF__u2014_();
                     long recoveredValue325 = ((com.spire.presentation.packages.sprpdja)(recoveredValue324)).spr_u2031__u2013_();
                     int recoveredValue326 = (recoveredValue325 > 0L ? 1 : recoveredValue325 == 0L ? 0 : -1);
                     if (recoveredValue326 <= 0) {
                        com.spire.presentation.packages.sprbkfa recoveredValue327 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
                        com.spire.presentation.packages.sprtcfa recoveredValue328 = (com.spire.presentation.packages.sprtcfa)(recoveredValue54);
                        com.spire.presentation.packages.sprpgfa recoveredValue329 = (com.spire.presentation.packages.sprpgfa)(recoveredValue55);
                        int recoveredValue330 = (int)(recoveredValue44);
                        int recoveredValue331 = (int)(recoveredValue56);
                        int recoveredValue332 = (int)(recoveredValue46);
                        char[] recoveredValue333 = (char[])(recoveredValue57);
                        recoveredValue41 = recoveredValue327;
                        recoveredValue42 = recoveredValue328;
                        recoveredValue43 = recoveredValue329;
                        recoveredValue44 = recoveredValue330;
                        recoveredValue45 = recoveredValue331;
                        recoveredValue46 = recoveredValue332;
                        recoveredValue47 = recoveredValue333;
                        continue looprecoveredValue48;
                     } else {
                        com.spire.presentation.packages.sprjjfa recoveredValue334 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                        com.spire.presentation.packages.sprpdja recoveredValue335 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue334)).spr_u2550__u00A9__uFEFF__u2014_();
                        long recoveredValue336 = ((com.spire.presentation.packages.sprpdja)(recoveredValue335)).spr_u2509__u2502_((long)(0L), (int)(0));
                        com.spire.presentation.packages.sprbfea recoveredValue340 = new com.spire.presentation.packages.sprbfea((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprjjfa)((((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_()))).spr_u2550__u00A9__uFEFF__u2014_())));
                        ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u215A__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprbfea)(recoveredValue340));
                        com.spire.presentation.packages.sprbfea recoveredValue341 = com.spire.presentation.packages.sprpmfa.spr_u2013__u201C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u2551__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprbfea)(recoveredValue341));
                        com.spire.presentation.packages.sprbkfa recoveredValue342 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
                        com.spire.presentation.packages.sprtcfa recoveredValue343 = (com.spire.presentation.packages.sprtcfa)(recoveredValue54);
                        com.spire.presentation.packages.sprpgfa recoveredValue344 = (com.spire.presentation.packages.sprpgfa)(recoveredValue55);
                        int recoveredValue345 = (int)(recoveredValue44);
                        int recoveredValue346 = (int)(recoveredValue56);
                        int recoveredValue347 = (int)(recoveredValue46);
                        char[] recoveredValue348 = (char[])(recoveredValue57);
                        recoveredValue41 = recoveredValue342;
                        recoveredValue42 = recoveredValue343;
                        recoveredValue43 = recoveredValue344;
                        recoveredValue44 = recoveredValue345;
                        recoveredValue45 = recoveredValue346;
                        recoveredValue46 = recoveredValue347;
                        recoveredValue47 = recoveredValue348;
                        continue looprecoveredValue48;
                     }
                     }
                     default: {
                     com.spire.presentation.packages.sprawja recoveredValue350 = new com.spire.presentation.packages.sprawja();
                     throw recoveredValue350;
                     }
                  }
               }
               }
               case -61: case -59: case -58: case -57: case -55: case -54: case -53: case -51: case -50: case -49: {
               java.lang.String recoveredValue352;
               java.lang.String recoveredValue353;
               java.lang.Object[] recoveredValue354;
               java.lang.Byte recoveredValue355;
               java.lang.String recoveredValue356;
               com.spire.presentation.packages.sprmmia recoveredValue357 = new com.spire.presentation.packages.sprmmia((switch (0) { default -> {
                  recoveredValue352 = "\u000bl?n,wmx}~mj>##l9#>v=s\"q9f)";
                  recoveredValue353 = com.spire.presentation.packages.sprbhea.spr_u2156__u201C_((java.lang.String)(recoveredValue352));
                  recoveredValue354 = new java.lang.Object[1];
                  recoveredValue355 = java.lang.Byte.valueOf((byte)(recoveredValue53));
                  ((java.lang.Object[])(recoveredValue354))[0] = recoveredValue355;
                  recoveredValue356 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue353), (java.lang.Object[])(recoveredValue354));
                  yield (java.lang.String)(recoveredValue356);
               } }));
               throw recoveredValue357;
               }
               case -60: case -56: case -52: case -48: case -47: case -46: case -45: case -44: case -43: case -42: case -41: case -40: case -37: case -36: case -35: case -34: case -33: case -29: case -28: case -27: case -26: case -25: case -24: case -23: case -22: case -21: case -20: case -19: case -16: case -15: case -14: case -13: case -12: case -11: case -10: case -9: case -8: case -7: case -6: case -5: case -4: case -3: default: {
               com.spire.presentation.packages.sprjjfa recoveredValue358 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
               com.spire.presentation.packages.spregfa recoveredValue359 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue358)).spr_u2528__u2026__uFEFF__u2014_();
               com.spire.presentation.packages.sprwcea.spr_u2520__u00A9__uFEFF__u2014_((com.spire.presentation.packages.spregfa)(recoveredValue359));
               com.spire.presentation.packages.sprbkfa recoveredValue360 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
               com.spire.presentation.packages.sprtcfa recoveredValue361 = (com.spire.presentation.packages.sprtcfa)(recoveredValue42);
               com.spire.presentation.packages.sprpgfa recoveredValue362 = (com.spire.presentation.packages.sprpgfa)(recoveredValue43);
               int recoveredValue363 = (int)(recoveredValue44);
               int recoveredValue364 = (int)(recoveredValue45);
               int recoveredValue365 = (int)(recoveredValue46);
               char[] recoveredValue366 = (char[])(recoveredValue47);
               recoveredValue41 = recoveredValue360;
               recoveredValue42 = recoveredValue361;
               recoveredValue43 = recoveredValue362;
               recoveredValue44 = recoveredValue363;
               recoveredValue45 = recoveredValue364;
               recoveredValue46 = recoveredValue365;
               recoveredValue47 = recoveredValue366;
               continue looprecoveredValue48;
               }
               case -39: {
               com.spire.presentation.packages.sprfifa recoveredValue374 = new com.spire.presentation.packages.sprfifa((java.lang.String)((com.spire.presentation.packages.sprbhea.spr_u2156__u201C_((java.lang.String)(("@,m#l9#=b?p(#+j!fc"))))), (com.spire.presentation.packages.sprcqq)((new com.spire.presentation.packages.sprxifa((java.lang.String)((com.spire.presentation.packages.sprmnja.spr_u2156__u201C_((java.lang.String)(("(7\u0012x\u00036\t-\u00010F<\u0007,\u0007x\u000f6F+\u0012*\u00039\u000bv")))))))));
               throw recoveredValue374;
               }
               case -38: {
               int recoveredValue375 = 1;
               com.spire.presentation.packages.sprbkfa recoveredValue376 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
               com.spire.presentation.packages.sprtcfa recoveredValue377 = (com.spire.presentation.packages.sprtcfa)(recoveredValue42);
               com.spire.presentation.packages.sprpgfa recoveredValue378 = (com.spire.presentation.packages.sprpgfa)(recoveredValue43);
               int recoveredValue379 = (int)(recoveredValue44);
               int recoveredValue380 = (int)(recoveredValue45);
               int recoveredValue381 = (int)(recoveredValue375);
               char[] recoveredValue382 = (char[])(recoveredValue47);
               recoveredValue41 = recoveredValue376;
               recoveredValue42 = recoveredValue377;
               recoveredValue43 = recoveredValue378;
               recoveredValue44 = recoveredValue379;
               recoveredValue45 = recoveredValue380;
               recoveredValue46 = recoveredValue381;
               recoveredValue47 = recoveredValue382;
               continue looprecoveredValue48;
               }
               case -32: {
               if (recoveredValue45 != 0) {
                  com.spire.presentation.packages.sprjjfa recoveredValue383 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                  com.spire.presentation.packages.spregfa recoveredValue384 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue383)).spr_u2528__u2026__uFEFF__u2014_();
                  com.spire.presentation.packages.sprwcea.spr_u2520__u00A9__uFEFF__u2014_((com.spire.presentation.packages.spregfa)(recoveredValue384));
                  com.spire.presentation.packages.sprbkfa recoveredValue385 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
                  com.spire.presentation.packages.sprtcfa recoveredValue386 = (com.spire.presentation.packages.sprtcfa)(recoveredValue42);
                  com.spire.presentation.packages.sprpgfa recoveredValue387 = (com.spire.presentation.packages.sprpgfa)(recoveredValue43);
                  int recoveredValue388 = (int)(recoveredValue44);
                  int recoveredValue389 = (int)(recoveredValue45);
                  int recoveredValue390 = (int)(recoveredValue46);
                  char[] recoveredValue391 = (char[])(recoveredValue47);
                  recoveredValue41 = recoveredValue385;
                  recoveredValue42 = recoveredValue386;
                  recoveredValue43 = recoveredValue387;
                  recoveredValue44 = recoveredValue388;
                  recoveredValue45 = recoveredValue389;
                  recoveredValue46 = recoveredValue390;
                  recoveredValue47 = recoveredValue391;
                  continue looprecoveredValue48;
               } else {
                  com.spire.presentation.packages.sprjjfa recoveredValue392 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                  com.spire.presentation.packages.spregfa recoveredValue393 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue392)).spr_u2528__u2026__uFEFF__u2014_();
                  com.spire.presentation.packages.sprtcfa recoveredValue394 = com.spire.presentation.packages.sprtcfa.spr_u2590__u00A7__uFEFF__u2014_((com.spire.presentation.packages.spregfa)(recoveredValue393));
                  com.spire.presentation.packages.sprtcfa recoveredValue395 = recoveredValue394;
                  int recoveredValue396 = 1;
                  com.spire.presentation.packages.sprbkfa recoveredValue397 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
                  com.spire.presentation.packages.sprtcfa recoveredValue398 = (com.spire.presentation.packages.sprtcfa)(recoveredValue395);
                  com.spire.presentation.packages.sprpgfa recoveredValue399 = (com.spire.presentation.packages.sprpgfa)(recoveredValue43);
                  int recoveredValue400 = (int)(recoveredValue44);
                  int recoveredValue401 = (int)(recoveredValue396);
                  int recoveredValue402 = (int)(recoveredValue46);
                  char[] recoveredValue403 = (char[])(recoveredValue47);
                  recoveredValue41 = recoveredValue397;
                  recoveredValue42 = recoveredValue398;
                  recoveredValue43 = recoveredValue399;
                  recoveredValue44 = recoveredValue400;
                  recoveredValue45 = recoveredValue401;
                  recoveredValue46 = recoveredValue402;
                  recoveredValue47 = recoveredValue403;
                  continue looprecoveredValue48;
               }
               }
               case -31: {
               com.spire.presentation.packages.sprbkfa recoveredValue404 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
               com.spire.presentation.packages.sprbkfa recoveredValue442;
               com.spire.presentation.packages.sprbkfa recoveredValue443;
               tryExitrecoveredValue405: {
         tryExitrecoveredValue406: {
         try {
                  if (recoveredValue44 != 0) {
                     com.spire.presentation.packages.sprjjfa recoveredValue407 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                     com.spire.presentation.packages.spregfa recoveredValue408 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue407)).spr_u2528__u2026__uFEFF__u2014_();
                     com.spire.presentation.packages.sprwcea.spr_u2520__u00A9__uFEFF__u2014_((com.spire.presentation.packages.spregfa)(recoveredValue408));
                     
                     break tryExitrecoveredValue405;
                  } else {
                     com.spire.presentation.packages.sprjjfa recoveredValue410 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                     com.spire.presentation.packages.spregfa recoveredValue411 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue410)).spr_u2528__u2026__uFEFF__u2014_();
                     com.spire.presentation.packages.sprbkfa recoveredValue412 = com.spire.presentation.packages.sprwcea.spr_u2153__u00A9__uFEFF__u2014_((com.spire.presentation.packages.spregfa)(recoveredValue411));
                     com.spire.presentation.packages.sprbkfa recoveredValue413 = recoveredValue412;
                     recoveredValue404 = (com.spire.presentation.packages.sprbkfa)(recoveredValue413);
                     recoveredValue442 = (com.spire.presentation.packages.sprbkfa)(recoveredValue413);
         recoveredValue443 = (com.spire.presentation.packages.sprbkfa)(recoveredValue412);
                     break tryExitrecoveredValue406;
                  }
               } catch (java.lang.RuntimeException recoveredValue415) {
                  com.spire.presentation.packages.sprbkfa recoveredValue416 = recoveredValue404;
                  tryExitrecoveredValue417: {
            try {
                     
                     break tryExitrecoveredValue417;
                  } catch (java.lang.Throwable recoveredValue419) {
                     if (recoveredValue416 == null) {
                        int recoveredValue420 = 0;
                        throw recoveredValue419;
                     } else {
                        int recoveredValue421 = 1;
                        throw recoveredValue419;
                     }
                  }
                  }
                  if (recoveredValue416 == null) {
                     int recoveredValue422 = 0;
                     com.spire.presentation.packages.sprbkfa recoveredValue423 = (com.spire.presentation.packages.sprbkfa)(recoveredValue416);
                     com.spire.presentation.packages.sprtcfa recoveredValue424 = (com.spire.presentation.packages.sprtcfa)(recoveredValue42);
                     com.spire.presentation.packages.sprpgfa recoveredValue425 = (com.spire.presentation.packages.sprpgfa)(recoveredValue43);
                     int recoveredValue426 = (int)(recoveredValue422);
                     int recoveredValue427 = (int)(recoveredValue45);
                     int recoveredValue428 = (int)(recoveredValue46);
                     char[] recoveredValue429 = (char[])(recoveredValue47);
                     recoveredValue41 = recoveredValue423;
                     recoveredValue42 = recoveredValue424;
                     recoveredValue43 = recoveredValue425;
                     recoveredValue44 = recoveredValue426;
                     recoveredValue45 = recoveredValue427;
                     recoveredValue46 = recoveredValue428;
                     recoveredValue47 = recoveredValue429;
                     continue looprecoveredValue48;
                  } else {
                     int recoveredValue430 = 1;
                     com.spire.presentation.packages.sprbkfa recoveredValue431 = (com.spire.presentation.packages.sprbkfa)(recoveredValue416);
                     com.spire.presentation.packages.sprtcfa recoveredValue432 = (com.spire.presentation.packages.sprtcfa)(recoveredValue42);
                     com.spire.presentation.packages.sprpgfa recoveredValue433 = (com.spire.presentation.packages.sprpgfa)(recoveredValue43);
                     int recoveredValue434 = (int)(recoveredValue430);
                     int recoveredValue435 = (int)(recoveredValue45);
                     int recoveredValue436 = (int)(recoveredValue46);
                     char[] recoveredValue437 = (char[])(recoveredValue47);
                     recoveredValue41 = recoveredValue431;
                     recoveredValue42 = recoveredValue432;
                     recoveredValue43 = recoveredValue433;
                     recoveredValue44 = recoveredValue434;
                     recoveredValue45 = recoveredValue435;
                     recoveredValue46 = recoveredValue436;
                     recoveredValue47 = recoveredValue437;
                     continue looprecoveredValue48;
                  }
               } catch (java.lang.Throwable recoveredValue438) {
                  com.spire.presentation.packages.sprbkfa recoveredValue439 = recoveredValue404;
                  if (recoveredValue439 == null) {
                     int recoveredValue440 = 0;
                     throw recoveredValue438;
                  } else {
                     int recoveredValue441 = 1;
                     throw recoveredValue438;
                  }
               }
               }
               int recoveredValue447;
               joinrecoveredValue444: {
         if (recoveredValue443 == null) {
                  recoveredValue447 = (int)(0);
                  break joinrecoveredValue444;
               } else {
                  recoveredValue447 = (int)(1);
                  break joinrecoveredValue444;
               }
               }
               int recoveredValue448 = recoveredValue447;
               com.spire.presentation.packages.sprbkfa recoveredValue449 = (com.spire.presentation.packages.sprbkfa)(recoveredValue442);
               com.spire.presentation.packages.sprtcfa recoveredValue450 = (com.spire.presentation.packages.sprtcfa)(recoveredValue42);
               com.spire.presentation.packages.sprpgfa recoveredValue451 = (com.spire.presentation.packages.sprpgfa)(recoveredValue43);
               int recoveredValue452 = (int)(recoveredValue448);
               int recoveredValue453 = (int)(recoveredValue45);
               int recoveredValue454 = (int)(recoveredValue46);
               char[] recoveredValue455 = (char[])(recoveredValue47);
               recoveredValue41 = recoveredValue449;
               recoveredValue42 = recoveredValue450;
               recoveredValue43 = recoveredValue451;
               recoveredValue44 = recoveredValue452;
               recoveredValue45 = recoveredValue453;
               recoveredValue46 = recoveredValue454;
               recoveredValue47 = recoveredValue455;
               continue looprecoveredValue48;
         
               }
               int recoveredValue459;
               joinrecoveredValue456: {
         if (recoveredValue41 == null) {
                  recoveredValue459 = (int)(0);
                  break joinrecoveredValue456;
               } else {
                  recoveredValue459 = (int)(1);
                  break joinrecoveredValue456;
               }
               }
               int recoveredValue460 = recoveredValue459;
               com.spire.presentation.packages.sprbkfa recoveredValue461 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
               com.spire.presentation.packages.sprtcfa recoveredValue462 = (com.spire.presentation.packages.sprtcfa)(recoveredValue42);
               com.spire.presentation.packages.sprpgfa recoveredValue463 = (com.spire.presentation.packages.sprpgfa)(recoveredValue43);
               int recoveredValue464 = (int)(recoveredValue460);
               int recoveredValue465 = (int)(recoveredValue45);
               int recoveredValue466 = (int)(recoveredValue46);
               char[] recoveredValue467 = (char[])(recoveredValue47);
               recoveredValue41 = recoveredValue461;
               recoveredValue42 = recoveredValue462;
               recoveredValue43 = recoveredValue463;
               recoveredValue44 = recoveredValue464;
               recoveredValue45 = recoveredValue465;
               recoveredValue46 = recoveredValue466;
               recoveredValue47 = recoveredValue467;
               continue looprecoveredValue48;
               }
               case -30: {
               com.spire.presentation.packages.sprjjfa recoveredValue468 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
               com.spire.presentation.packages.spregfa recoveredValue469 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue468)).spr_u2528__u2026__uFEFF__u2014_();
               ((com.spire.presentation.packages.spryffa)(recoveredValue5)).spr_u2446__u2026__uFEFF__u2014_((com.spire.presentation.packages.spregfa)(recoveredValue469));
               com.spire.presentation.packages.sprbkfa recoveredValue470 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
               com.spire.presentation.packages.sprtcfa recoveredValue471 = (com.spire.presentation.packages.sprtcfa)(recoveredValue42);
               com.spire.presentation.packages.sprpgfa recoveredValue472 = (com.spire.presentation.packages.sprpgfa)(recoveredValue43);
               int recoveredValue473 = (int)(recoveredValue44);
               int recoveredValue474 = (int)(recoveredValue45);
               int recoveredValue475 = (int)(recoveredValue46);
               char[] recoveredValue476 = (char[])(recoveredValue47);
               recoveredValue41 = recoveredValue470;
               recoveredValue42 = recoveredValue471;
               recoveredValue43 = recoveredValue472;
               recoveredValue44 = recoveredValue473;
               recoveredValue45 = recoveredValue474;
               recoveredValue46 = recoveredValue475;
               recoveredValue47 = recoveredValue476;
               continue looprecoveredValue48;
               }
               case -18: {
               com.spire.presentation.packages.sprjjfa recoveredValue477 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
               com.spire.presentation.packages.spregfa recoveredValue478 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue477)).spr_u2528__u2026__uFEFF__u2014_();
               com.spire.presentation.packages.sprpgfa recoveredValue479 = com.spire.presentation.packages.sprpgfa.spr_u2590__u00A7__uFEFF__u2014_((com.spire.presentation.packages.spregfa)(recoveredValue478));
               com.spire.presentation.packages.sprpgfa recoveredValue480 = recoveredValue479;
               com.spire.presentation.packages.sprbkfa recoveredValue481 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
               com.spire.presentation.packages.sprtcfa recoveredValue482 = (com.spire.presentation.packages.sprtcfa)(recoveredValue42);
               com.spire.presentation.packages.sprpgfa recoveredValue483 = (com.spire.presentation.packages.sprpgfa)(recoveredValue480);
               int recoveredValue484 = (int)(recoveredValue44);
               int recoveredValue485 = (int)(recoveredValue45);
               int recoveredValue486 = (int)(recoveredValue46);
               char[] recoveredValue487 = (char[])(recoveredValue47);
               recoveredValue41 = recoveredValue481;
               recoveredValue42 = recoveredValue482;
               recoveredValue43 = recoveredValue483;
               recoveredValue44 = recoveredValue484;
               recoveredValue45 = recoveredValue485;
               recoveredValue46 = recoveredValue486;
               recoveredValue47 = recoveredValue487;
               continue looprecoveredValue48;
               }
               case -17: {
               com.spire.presentation.packages.sprjjfa recoveredValue488 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
               com.spire.presentation.packages.spregfa recoveredValue489 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue488)).spr_u2528__u2026__uFEFF__u2014_();
               com.spire.presentation.packages.sprwcea.spr_u2520__u00A9__uFEFF__u2014_((com.spire.presentation.packages.spregfa)(recoveredValue489));
               com.spire.presentation.packages.sprbkfa recoveredValue490 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
               com.spire.presentation.packages.sprtcfa recoveredValue491 = (com.spire.presentation.packages.sprtcfa)(recoveredValue42);
               com.spire.presentation.packages.sprpgfa recoveredValue492 = (com.spire.presentation.packages.sprpgfa)(recoveredValue43);
               int recoveredValue493 = (int)(recoveredValue44);
               int recoveredValue494 = (int)(recoveredValue45);
               int recoveredValue495 = (int)(recoveredValue46);
               char[] recoveredValue496 = (char[])(recoveredValue47);
               recoveredValue41 = recoveredValue490;
               recoveredValue42 = recoveredValue491;
               recoveredValue43 = recoveredValue492;
               recoveredValue44 = recoveredValue493;
               recoveredValue45 = recoveredValue494;
               recoveredValue46 = recoveredValue495;
               recoveredValue47 = recoveredValue496;
               continue looprecoveredValue48;
               }
               case -2: {
               int recoveredValue497 = 0;
               int[] recoveredValue498 = new int[1];
               recoveredValue498[0] = recoveredValue497;
               int[] recoveredValue499 = recoveredValue498;
               com.spire.presentation.packages.sprjjfa recoveredValue500 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
               com.spire.presentation.packages.spregfa recoveredValue501 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue500)).spr_u2528__u2026__uFEFF__u2014_();
               boolean recoveredValue502 = ((com.spire.presentation.packages.spregfa)(recoveredValue501)).spr_u2440__u00B6__uFEFF__u2014_((int[])(recoveredValue499));
               int recoveredValue503 = recoveredValue499[0];
               int recoveredValue504 = recoveredValue503;
               int recoveredValue505 = recoveredValue504 + (-2);
               char[] recoveredValue506 = new char[recoveredValue505];
               char[] recoveredValue507 = recoveredValue506;
               int recoveredValue508 = 0;
               int recoveredValue509 = (int)(recoveredValue508);
               int recoveredValue510 = (int)(recoveredValue508);
               looprecoveredValue511: while (true) {
                  if (recoveredValue510 >= recoveredValue505) {
                     com.spire.presentation.packages.sprbkfa recoveredValue512 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
                     com.spire.presentation.packages.sprtcfa recoveredValue513 = (com.spire.presentation.packages.sprtcfa)(recoveredValue42);
                     com.spire.presentation.packages.sprpgfa recoveredValue514 = (com.spire.presentation.packages.sprpgfa)(recoveredValue43);
                     int recoveredValue515 = (int)(recoveredValue44);
                     int recoveredValue516 = (int)(recoveredValue45);
                     int recoveredValue517 = (int)(recoveredValue46);
                     char[] recoveredValue518 = (char[])(recoveredValue507);
                     recoveredValue41 = recoveredValue512;
                     recoveredValue42 = recoveredValue513;
                     recoveredValue43 = recoveredValue514;
                     recoveredValue44 = recoveredValue515;
                     recoveredValue45 = recoveredValue516;
                     recoveredValue46 = recoveredValue517;
                     recoveredValue47 = recoveredValue518;
                     continue looprecoveredValue48;
                  } else {
                     int recoveredValue519 = 0;
                     int[] recoveredValue520 = new int[1];
                     recoveredValue520[0] = recoveredValue519;
                     int[] recoveredValue521 = recoveredValue520;
                     com.spire.presentation.packages.sprjjfa recoveredValue522 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
                     com.spire.presentation.packages.spregfa recoveredValue523 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue522)).spr_u2528__u2026__uFEFF__u2014_();
                     boolean recoveredValue524 = ((com.spire.presentation.packages.spregfa)(recoveredValue523)).spr_u2520__u00A7__uFEFF__u2014_((int[])(recoveredValue521));
                     int recoveredValue525 = recoveredValue521[0];
                     int recoveredValue526 = recoveredValue525;
                     char recoveredValue527 = (char)(recoveredValue526);
                     int recoveredValue528 = recoveredValue509 + (1);
                     recoveredValue507[recoveredValue509] = recoveredValue527;
                     int recoveredValue529 = (int)(recoveredValue528);
                     int recoveredValue530 = (int)(recoveredValue528);
                     recoveredValue509 = recoveredValue529;
                     recoveredValue510 = recoveredValue530;
                     continue looprecoveredValue511;
                  }
               }
               }
               case -1: {
               com.spire.presentation.packages.sprjjfa recoveredValue531 = ((com.spire.presentation.packages.spriifa)(recoveredValue18)).spr_u244A__u00A7__uFEFF__u2014_();
               com.spire.presentation.packages.spregfa recoveredValue532 = ((com.spire.presentation.packages.sprjjfa)(recoveredValue531)).spr_u2528__u2026__uFEFF__u2014_();
               com.spire.presentation.packages.sprwcea.spr_u2520__u00A9__uFEFF__u2014_((com.spire.presentation.packages.spregfa)(recoveredValue532));
               com.spire.presentation.packages.sprbkfa recoveredValue533 = (com.spire.presentation.packages.sprbkfa)(recoveredValue41);
               com.spire.presentation.packages.sprtcfa recoveredValue534 = (com.spire.presentation.packages.sprtcfa)(recoveredValue42);
               com.spire.presentation.packages.sprpgfa recoveredValue535 = (com.spire.presentation.packages.sprpgfa)(recoveredValue43);
               int recoveredValue536 = (int)(recoveredValue44);
               int recoveredValue537 = (int)(recoveredValue45);
               int recoveredValue538 = (int)(recoveredValue46);
               char[] recoveredValue539 = (char[])(recoveredValue47);
               recoveredValue41 = recoveredValue533;
               recoveredValue42 = recoveredValue534;
               recoveredValue43 = recoveredValue535;
               recoveredValue44 = recoveredValue536;
               recoveredValue45 = recoveredValue537;
               recoveredValue46 = recoveredValue538;
               recoveredValue47 = recoveredValue539;
               continue looprecoveredValue48;
               }
            }
         }
      }
      }
      ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u224B__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprtcfa)(recoveredValue541));
      ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u222F__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprbkfa)(recoveredValue540));
      java.lang.String recoveredValue547 = com.spire.presentation.packages.sprraia.spr_u2159__u21C6__uFEFF__u2014_((char[])(recoveredValue546));
      ((com.spire.presentation.packages.sprzjea)(recoveredValue2)).spr_u2328__u2503_((java.lang.String)(recoveredValue547));
      return (com.spire.presentation.packages.sprzjea)(recoveredValue2);
   }

   public void spr_u21A1__u00AE__uFEFF__u2014_/* $VF was: spr↡®﻿— */(sprtcfa sprtcfa) {
      this.spr_u2031_ = sprtcfa;
   }

   private static boolean spr_u250D__u00AE__uFEFF__u2014_(com.spire.presentation.packages.sprvsea arg0, byte[] arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprvsea)(arg0)).spr_u2501__u00A9_();
      int recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != -1) {
         byte recoveredValue2 = (byte)(recoveredValue1);
         arg1[0] = recoveredValue2;
         return ((1 & 1) != 0);
      } else {
         arg1[0] = (byte)(0);
         return ((0 & 1) != 0);
      }
   }

   private static int spr_u252C__u00AE__uFEFF__u2014_(com.spire.presentation.packages.sprsafa arg0, com.spire.presentation.packages.sprpgfa arg1, com.spire.presentation.packages.sprtcfa arg2) {
      com.spire.presentation.packages.sprgffa[] recoveredValue0 = ((com.spire.presentation.packages.sprsafa)(arg0)).spr_u2026__u2026__uFEFF__u2014_();
      int recoveredValue1 = recoveredValue0.length;
      switch (recoveredValue1) {
         case 1: {
         int recoveredValue2 = (int)(0);
         looprecoveredValue3: while (true) {
            if (!(0 != 0)) {
               int recoveredValue4 = recoveredValue2;
               return (int)(recoveredValue2);
            }
            int recoveredValue5 = (int)(recoveredValue2);
            recoveredValue2 = recoveredValue5;
            continue looprecoveredValue3;
         }
         }
         case 2: default: {
         com.spire.presentation.packages.sprmmia recoveredValue9 = new com.spire.presentation.packages.sprmmia((java.lang.String)((com.spire.presentation.packages.sprbhea.spr_u2156__u201C_((java.lang.String)(("\u000bl!o\"t$m*#'s(dm`\"o\"q>s,`(#$pmm\"wmp8s=l?w(gmz(wc"))))));
         throw recoveredValue9;
         }
         case 3: {
         if (!(arg2 == null)) {
            int recoveredValue10 = 3;
            return (int)(3);
         }
         if (!(arg1 == null)) {
            byte recoveredValue11 = ((com.spire.presentation.packages.sprpgfa)(arg1)).spr_u203B__u2122_();
            int recoveredValue12 = (recoveredValue11 & 255);
            if (recoveredValue12 != 0) {
               int recoveredValue13 = 3;
               return (int)(recoveredValue13);
            } else {
               int recoveredValue14 = 1;
               return (int)(recoveredValue14);
            }
         }
         com.spire.presentation.packages.sprgffa[] recoveredValue15 = ((com.spire.presentation.packages.sprsafa)(arg0)).spr_u2026__u2026__uFEFF__u2014_();
         com.spire.presentation.packages.sprgffa recoveredValue16 = recoveredValue15[0];
         byte recoveredValue17 = ((com.spire.presentation.packages.sprgffa)(recoveredValue16)).spr_u2539__u2018_();
         int recoveredValue18 = (recoveredValue17 & 255);
         if (recoveredValue18 != 82) {
            int recoveredValue19 = 3;
            return (int)(3);
         } else {
            com.spire.presentation.packages.sprgffa[] recoveredValue20 = ((com.spire.presentation.packages.sprsafa)(arg0)).spr_u2026__u2026__uFEFF__u2014_();
            com.spire.presentation.packages.sprgffa recoveredValue21 = recoveredValue20[1];
            byte recoveredValue22 = ((com.spire.presentation.packages.sprgffa)(recoveredValue21)).spr_u2539__u2018_();
            int recoveredValue23 = (recoveredValue22 & 255);
            if (recoveredValue23 != 71) {
               int recoveredValue24 = 3;
               return (int)(3);
            } else {
               com.spire.presentation.packages.sprgffa[] recoveredValue25 = ((com.spire.presentation.packages.sprsafa)(arg0)).spr_u2026__u2026__uFEFF__u2014_();
               com.spire.presentation.packages.sprgffa recoveredValue26 = recoveredValue25[2];
               byte recoveredValue27 = ((com.spire.presentation.packages.sprgffa)(recoveredValue26)).spr_u2539__u2018_();
               int recoveredValue28 = (recoveredValue27 & 255);
               if (!(recoveredValue28 != 66)) {
                  int recoveredValue29 = 2;
                  return (int)(2);
               }
               int recoveredValue30 = 3;
               return (int)(3);
            }
         }
         }
         case 4: {
         if (arg1 == null) {
            int recoveredValue31 = 4;
            return (int)(4);
         } else {
            byte recoveredValue32 = ((com.spire.presentation.packages.sprpgfa)(arg1)).spr_u203B__u2122_();
            switch (recoveredValue32) {
               case 0: {
               int recoveredValue33 = (int)(4);
               looprecoveredValue34: while (true) {
                  if (!(0 != 0)) {
                     int recoveredValue35 = recoveredValue33;
                     return (int)(recoveredValue33);
                  }
                  int recoveredValue36 = (int)(recoveredValue33);
                  recoveredValue33 = recoveredValue36;
                  continue looprecoveredValue34;
               }
               }
               case 2: {
               int recoveredValue37 = 5;
               return (int)(5);
               }
               default: {
               int recoveredValue38 = 5;
               return (int)(5);
               }
            }
         }
         }
      }
   }


   public sprwcea() {
      super();
      return;
   }
}
