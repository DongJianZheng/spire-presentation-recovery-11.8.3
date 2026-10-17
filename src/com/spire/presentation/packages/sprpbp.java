package com.spire.presentation.packages;

@sprtea
public class sprpbp {
   private static final byte spr_u201D_ = -4;
   private static final byte spr_u2031_ = -5;

   @sprtea
   public static byte[] spr_u2541__u251E_/* $VF was: spr╁┞ */(sprqbp sprqbp) {
      int i = sprvlp.spr_u2530__u251A_/* $VF was: spr┰┚ */(sprqbp.spr_u2595__u251E_/* $VF was: spr▕┞ */());
      int j = sprvlp.spr_u2530__u251A_/* $VF was: spr┰┚ */(sprqbp.spr_u2595__u251E_/* $VF was: spr▕┞ */());
      sprpdja sprpdja = new sprpdja();

      try {
         sprruo sprruo = new sprruo(sprpdja);
         short[] ashort = spr_u257E__u2526_/* $VF was: spr╾┦ */(sprqbp.spr_u2582__u251E_/* $VF was: spr▂┞ */(), i);
         spreto.spr_u253C__u2524_/* $VF was: spr┼┤ */(sprruo, ashort);
         byte[] abyte = sprqbp.spr_u25A1__u251E_/* $VF was: spr□┞ */().spr_u2046__u2514_/* $VF was: spr⁆└ */(j);
         sprruo.spr_u2581__u2513_/* $VF was: spr▁┓ */(abyte, 0, abyte.length);
         return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   @sprtea
   public static short[] spr_u257E__u2526_/* $VF was: spr╾┦ */(sprmzo sprmzo, int i) {
      short[] ashort1 = new short[i];
      int l = 1;
      short[] ashort = ashort1;
      int j = 0;

      while (j < i) {
         short short1;
         if ((short1 = (short)(sprmzo.spr_u2501__u00A9_/* $VF was: spr━© */() & 0xFF)) == 251) {
            short short2 = ashort[j - 2];
            ashort[j++] = short2;
            l = j;
            short short5 = sprrkp.spr_u2530__u251A_/* $VF was: spr┰┚ */(sprmzo);
            j++;
            ashort[l] = short5;
            ashort[j++] = short2;
         } else if (short1 == 252) {
            short short3 = ashort[j - 2];
            ashort[j++] = short3;
            int i1 = j;
            short short7 = sprrkp.spr_u2530__u251A_/* $VF was: spr┰┚ */(sprmzo);
            j++;
            ashort[i1] = short7;
            ashort[j++] = short3;
            l = j;
            short short6 = sprrkp.spr_u2530__u251A_/* $VF was: spr┰┚ */(sprmzo);
            j++;
            ashort[l] = short6;
            ashort[j++] = short3;
         } else {
            sprmzo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(sprmzo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() - 1L);
            int k = j;
            short short4 = sprrkp.spr_u2530__u251A_/* $VF was: spr┰┚ */(sprmzo);
            j++;
            ashort[k] = short4;
         }
      }

      return ashort;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @sprtea
   public static void spr_u3027__u251E_/* $VF was: spr〧┞ */(sprfso sprfso, byte[] abyte, byte[] abyte1, byte[] abyte2, sprnuo sprnuo) {
      sprpdja sprpdjaxx = new sprpdja(abyte);
      sprpdja sprpdjax = new sprpdja(abyte1);
      sprpdja sprpdjaxx__local76_15 = new sprpdja(abyte2);
      boolean flag = false /* VF: Semaphore variable */;

      sprpdja sprpdjaxxx;
      label163: {
         try {
            flag = true;
            sprqbp sprqbp = new sprqbp(sprpdjaxx__local76_15, sprpdjax, sprpdjaxx__local76_15);
            sprpdja sprpdjaxxxx = new sprpdja();
            boolean flag1 = false /* VF: Semaphore variable */;

            try {
               flag1 = true;
               sprruo sprruo = new sprruo(sprpdjaxxxx);
               sprrpo sprrpo = new sprrpo();

               for (sprpdja sprpdjaxxxxx = sprpdjaxx__local76_15; sprpdjaxxxxx.spr_u25A6_/* $VF was: spr▦ */() < sprpdjaxx__local76_15.spr_u2031__u2013_/* $VF was: spr‱– */(); sprpdjaxxxxx = sprpdjaxx__local76_15) {
                  sprrpo.spr_u215F__u251C_/* $VF was: spr⅟├ */().spr_u2554__u00B6_/* $VF was: spr╔¶ */((int)sprpdjaxxxx.spr_u25A6_/* $VF was: spr▦ */());
                  sprgxo sprgxo;
                  if (!(sprgxo = spr_u2550__u2526_/* $VF was: spr═┦ */(sprqbp)).spr_u250A__u2013_/* $VF was: spr┊– */()) {
                     sprgxo.spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo);
                  }

                  sprmvo.spr_u2102__u2516_/* $VF was: sprℂ┖ */(sprpdjaxxxx, 4);
               }

               sprrpo.spr_u215F__u251C_/* $VF was: spr⅟├ */().spr_u2554__u00B6_/* $VF was: spr╔¶ */((int)sprpdjaxxxx.spr_u25A6_/* $VF was: spr▦ */());
               sprrpo.spr_u2539__u251C_/* $VF was: spr┹├ */();
               sprnuo.spr_u2507__u2524_/* $VF was: spr┇┤ */(sprrpo.spr_u2505__u251C_/* $VF was: spr┅├ */());
               sprfso.spr_u250A__u00AC_/* $VF was: spr┊¬ */("glyf", sprpdjaxxxx.spr_u2584__u222B_/* $VF was: spr▄∫ */());
               sprfso.spr_u250A__u00AC_/* $VF was: spr┊¬ */("loca", sprrpo.spr_u21C7_/* $VF was: spr⇇ */());
               flag1 = false;
            } finally {
               if (flag1) {
                  if (sprpdjaxxxx != null) {
                     sprpdjaxxxx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                  }
               }
            }

            if (sprpdjaxxxx != null) {
               sprpdjaxxx = sprpdjaxx__local76_15;
               sprpdjaxxxx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               flag = false;
               break label163;
            }

            flag = false;
         } finally {
            if (flag) {
               if (sprpdjaxx__local76_15 != null) {
                  sprpdjaxx__local76_15.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               }

               if (sprpdjax != null) {
                  sprpdjax.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               }

               if (sprpdjaxx__local76_15 != null) {
                  sprpdjaxx__local76_15.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               }
            }
         }

         sprpdjaxxx = sprpdjaxx__local76_15;
      }

      if (sprpdjaxxx != null) {
         sprpdjaxx__local76_15.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }

      if (sprpdjax != null) {
         sprpdjax.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }

      if (sprpdjaxx__local76_15 != null) {
         sprpdjaxx__local76_15.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }
   }

   @sprtea
   public static com.spire.presentation.packages.sprgxo spr_u2523__u2526_(com.spire.presentation.packages.sprqbp arg0) {
      com.spire.presentation.packages.sprmzo recoveredValue0 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
      short recoveredValue1 = ((com.spire.presentation.packages.sprmzo)(recoveredValue0)).spr_u2592__u2503_();
      short recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprayo recoveredValue4 = new com.spire.presentation.packages.sprayo();
      com.spire.presentation.packages.sprayo recoveredValue5 = recoveredValue4;
      if (recoveredValue2 != 32767) {
         int recoveredValue6 = 0;
         if (recoveredValue6 == 0) {
            ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u2026_ = recoveredValue2;
            boolean recoveredValue7 = ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u250A__u2013_();
            if ((recoveredValue7 ? 1 : 0) != 0) {
               return (com.spire.presentation.packages.sprgxo)(recoveredValue5);
            } else {
               com.spire.presentation.packages.sprtvp recoveredValue10 = new com.spire.presentation.packages.sprtvp((int)((((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u2026_)));
               com.spire.presentation.packages.sprtvp recoveredValue11 = recoveredValue10;
               int recoveredValue12 = 0;
               int recoveredValue13 = 0;
               int recoveredValue14 = (int)(recoveredValue12);
               int recoveredValue15 = (int)(recoveredValue13);
               int recoveredValue16 = (int)(0);
               looprecoveredValue17: while (true) {
                  short recoveredValue18 = ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u2026_;
                  if (recoveredValue16 >= recoveredValue18) {
                     int recoveredValue19 = (recoveredValue14 + 1);
                     int recoveredValue20 = recoveredValue19;
                     com.spire.presentation.packages.sprmzo recoveredValue21 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
                     byte[] recoveredValue22 = ((com.spire.presentation.packages.sprmzo)(recoveredValue21)).spr_u2046__u2514_((int)(recoveredValue20));
                     byte[] recoveredValue23 = recoveredValue22;
                     com.spire.presentation.packages.sprbyo[] recoveredValue24 = new com.spire.presentation.packages.sprbyo[recoveredValue20];
                     ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u2018_ = recoveredValue24;
                     int recoveredValue25 = 0;
                     int recoveredValue26 = 0;
                     int recoveredValue27 = 0;
                     int recoveredValue28 = (int)(recoveredValue25);
                     int recoveredValue29 = (int)(recoveredValue26);
                     int recoveredValue30 = (int)(recoveredValue27);
                     int recoveredValue31 = (int)(0);
                     looprecoveredValue32: while (true) {
                        if (recoveredValue31 >= recoveredValue20) {
                           if (recoveredValue6 != 0) {
                              byte[] recoveredValue33 = com.spire.presentation.packages.sprpbp.spr_u2541__u251E_((com.spire.presentation.packages.sprqbp)(arg0));
                              ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u203C_ = recoveredValue33;
                              return (com.spire.presentation.packages.sprgxo)(recoveredValue5);
                           } else {
                              ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u322E__u20DE__u250C_();
                              byte[] recoveredValue34 = com.spire.presentation.packages.sprpbp.spr_u2541__u251E_((com.spire.presentation.packages.sprqbp)(arg0));
                              ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u203C_ = recoveredValue34;
                              return (com.spire.presentation.packages.sprgxo)(recoveredValue5);
                           }
                        } else {
                           com.spire.presentation.packages.sprmzo recoveredValue35 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
                           byte recoveredValue36 = recoveredValue23[recoveredValue30];
                           com.spire.presentation.packages.sprrgp recoveredValue37 = com.spire.presentation.packages.sprrgp.spr_u2538__u2526_((com.spire.presentation.packages.sprmzo)(recoveredValue35), (byte)(recoveredValue36));
                           com.spire.presentation.packages.sprrgp recoveredValue38 = recoveredValue37;
                           short recoveredValue39 = ((com.spire.presentation.packages.sprrgp)(recoveredValue38)).spr_u203C_;
                           int recoveredValue40 = (recoveredValue28 + recoveredValue39);
                           int recoveredValue41 = recoveredValue40;
                           short recoveredValue42 = ((com.spire.presentation.packages.sprrgp)(recoveredValue38)).spr_u2031_;
                           int recoveredValue43 = (recoveredValue29 + recoveredValue42);
                           int recoveredValue44 = recoveredValue43;
                           com.spire.presentation.packages.sprbyo recoveredValue50 = new com.spire.presentation.packages.sprbyo((int)((((com.spire.presentation.packages.sprrgp)(recoveredValue38)).spr_u203C_)), (int)((((com.spire.presentation.packages.sprrgp)(recoveredValue38)).spr_u2031_)), (int)(recoveredValue41), (int)(recoveredValue44), (boolean)((((com.spire.presentation.packages.sprrgp)(recoveredValue38)).spr_u201D_)), (boolean)((((com.spire.presentation.packages.sprtvp)(recoveredValue11)).spr_u2534__u2522_((int)(recoveredValue30)))));
                           com.spire.presentation.packages.sprbyo recoveredValue51 = recoveredValue50;
                           com.spire.presentation.packages.sprbyo[] recoveredValue52 = ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u2018_;
                           int recoveredValue53 = recoveredValue30 + (1);
                           ((java.lang.Object[])(recoveredValue52))[recoveredValue30] = recoveredValue51;
                           int recoveredValue54 = (int)(recoveredValue41);
                           int recoveredValue55 = (int)(recoveredValue44);
                           int recoveredValue56 = (int)(recoveredValue53);
                           int recoveredValue57 = (int)(recoveredValue53);
                           recoveredValue28 = recoveredValue54;
                           recoveredValue29 = recoveredValue55;
                           recoveredValue30 = recoveredValue56;
                           recoveredValue31 = recoveredValue57;
                           continue looprecoveredValue32;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprmzo recoveredValue58 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
                     int recoveredValue59 = com.spire.presentation.packages.sprvlp.spr_u2530__u251A_((com.spire.presentation.packages.sprmzo)(recoveredValue58));
                     int recoveredValue60 = (recoveredValue14 + recoveredValue59);
                     int recoveredValue61 = recoveredValue60;
                     int recoveredValue62 = recoveredValue15 + (1);
                     ((com.spire.presentation.packages.sprtvp)(recoveredValue11)).spr_u2554__u00B6_((int)(recoveredValue61));
                     int recoveredValue63 = (int)(recoveredValue61);
                     int recoveredValue64 = (int)(recoveredValue62);
                     int recoveredValue65 = (int)(recoveredValue62);
                     recoveredValue14 = recoveredValue63;
                     recoveredValue15 = recoveredValue64;
                     recoveredValue16 = recoveredValue65;
                     continue looprecoveredValue17;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprmzo recoveredValue66 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
            short recoveredValue67 = ((com.spire.presentation.packages.sprmzo)(recoveredValue66)).spr_u2592__u2503_();
            ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u2026_ = recoveredValue67;
            com.spire.presentation.packages.sprmzo recoveredValue68 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
            short recoveredValue69 = ((com.spire.presentation.packages.sprmzo)(recoveredValue68)).spr_u2592__u2503_();
            ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u2031_ = recoveredValue69;
            com.spire.presentation.packages.sprmzo recoveredValue70 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
            short recoveredValue71 = ((com.spire.presentation.packages.sprmzo)(recoveredValue70)).spr_u2592__u2503_();
            ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u201D_ = recoveredValue71;
            com.spire.presentation.packages.sprmzo recoveredValue72 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
            short recoveredValue73 = ((com.spire.presentation.packages.sprmzo)(recoveredValue72)).spr_u2592__u2503_();
            ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u2020_ = recoveredValue73;
            com.spire.presentation.packages.sprmzo recoveredValue74 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
            short recoveredValue75 = ((com.spire.presentation.packages.sprmzo)(recoveredValue74)).spr_u2592__u2503_();
            ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u203C_ = recoveredValue75;
            boolean recoveredValue76 = ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u250A__u2013_();
            if ((recoveredValue76 ? 1 : 0) != 0) {
               return (com.spire.presentation.packages.sprgxo)(recoveredValue5);
            } else {
               com.spire.presentation.packages.sprtvp recoveredValue79 = new com.spire.presentation.packages.sprtvp((int)((((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u2026_)));
               com.spire.presentation.packages.sprtvp recoveredValue80 = recoveredValue79;
               int recoveredValue81 = 0;
               int recoveredValue82 = 0;
               int recoveredValue83 = (int)(recoveredValue81);
               int recoveredValue84 = (int)(recoveredValue82);
               int recoveredValue85 = (int)(0);
               looprecoveredValue86: while (true) {
                  short recoveredValue87 = ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u2026_;
                  if (recoveredValue85 >= recoveredValue87) {
                     int recoveredValue88 = (recoveredValue83 + 1);
                     int recoveredValue89 = recoveredValue88;
                     com.spire.presentation.packages.sprmzo recoveredValue90 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
                     byte[] recoveredValue91 = ((com.spire.presentation.packages.sprmzo)(recoveredValue90)).spr_u2046__u2514_((int)(recoveredValue89));
                     byte[] recoveredValue92 = recoveredValue91;
                     com.spire.presentation.packages.sprbyo[] recoveredValue93 = new com.spire.presentation.packages.sprbyo[recoveredValue89];
                     ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u2018_ = recoveredValue93;
                     int recoveredValue94 = 0;
                     int recoveredValue95 = 0;
                     int recoveredValue96 = 0;
                     int recoveredValue97 = (int)(recoveredValue94);
                     int recoveredValue98 = (int)(recoveredValue95);
                     int recoveredValue99 = (int)(recoveredValue96);
                     int recoveredValue100 = (int)(0);
                     looprecoveredValue101: while (true) {
                        if (recoveredValue100 >= recoveredValue89) {
                           if (recoveredValue6 != 0) {
                              byte[] recoveredValue102 = com.spire.presentation.packages.sprpbp.spr_u2541__u251E_((com.spire.presentation.packages.sprqbp)(arg0));
                              ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u203C_ = recoveredValue102;
                              return (com.spire.presentation.packages.sprgxo)(recoveredValue5);
                           } else {
                              ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u322E__u20DE__u250C_();
                              byte[] recoveredValue103 = com.spire.presentation.packages.sprpbp.spr_u2541__u251E_((com.spire.presentation.packages.sprqbp)(arg0));
                              ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u203C_ = recoveredValue103;
                              return (com.spire.presentation.packages.sprgxo)(recoveredValue5);
                           }
                        } else {
                           com.spire.presentation.packages.sprmzo recoveredValue104 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
                           byte recoveredValue105 = recoveredValue92[recoveredValue99];
                           com.spire.presentation.packages.sprrgp recoveredValue106 = com.spire.presentation.packages.sprrgp.spr_u2538__u2526_((com.spire.presentation.packages.sprmzo)(recoveredValue104), (byte)(recoveredValue105));
                           com.spire.presentation.packages.sprrgp recoveredValue107 = recoveredValue106;
                           short recoveredValue108 = ((com.spire.presentation.packages.sprrgp)(recoveredValue107)).spr_u203C_;
                           int recoveredValue109 = (recoveredValue97 + recoveredValue108);
                           int recoveredValue110 = recoveredValue109;
                           short recoveredValue111 = ((com.spire.presentation.packages.sprrgp)(recoveredValue107)).spr_u2031_;
                           int recoveredValue112 = (recoveredValue98 + recoveredValue111);
                           int recoveredValue113 = recoveredValue112;
                           com.spire.presentation.packages.sprbyo recoveredValue119 = new com.spire.presentation.packages.sprbyo((int)((((com.spire.presentation.packages.sprrgp)(recoveredValue107)).spr_u203C_)), (int)((((com.spire.presentation.packages.sprrgp)(recoveredValue107)).spr_u2031_)), (int)(recoveredValue110), (int)(recoveredValue113), (boolean)((((com.spire.presentation.packages.sprrgp)(recoveredValue107)).spr_u201D_)), (boolean)((((com.spire.presentation.packages.sprtvp)(recoveredValue80)).spr_u2534__u2522_((int)(recoveredValue99)))));
                           com.spire.presentation.packages.sprbyo recoveredValue120 = recoveredValue119;
                           com.spire.presentation.packages.sprbyo[] recoveredValue121 = ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u2018_;
                           int recoveredValue122 = recoveredValue99 + (1);
                           ((java.lang.Object[])(recoveredValue121))[recoveredValue99] = recoveredValue120;
                           int recoveredValue123 = (int)(recoveredValue110);
                           int recoveredValue124 = (int)(recoveredValue113);
                           int recoveredValue125 = (int)(recoveredValue122);
                           int recoveredValue126 = (int)(recoveredValue122);
                           recoveredValue97 = recoveredValue123;
                           recoveredValue98 = recoveredValue124;
                           recoveredValue99 = recoveredValue125;
                           recoveredValue100 = recoveredValue126;
                           continue looprecoveredValue101;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprmzo recoveredValue127 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
                     int recoveredValue128 = com.spire.presentation.packages.sprvlp.spr_u2530__u251A_((com.spire.presentation.packages.sprmzo)(recoveredValue127));
                     int recoveredValue129 = (recoveredValue83 + recoveredValue128);
                     int recoveredValue130 = recoveredValue129;
                     int recoveredValue131 = recoveredValue84 + (1);
                     ((com.spire.presentation.packages.sprtvp)(recoveredValue80)).spr_u2554__u00B6_((int)(recoveredValue130));
                     int recoveredValue132 = (int)(recoveredValue130);
                     int recoveredValue133 = (int)(recoveredValue131);
                     int recoveredValue134 = (int)(recoveredValue131);
                     recoveredValue83 = recoveredValue132;
                     recoveredValue84 = recoveredValue133;
                     recoveredValue85 = recoveredValue134;
                     continue looprecoveredValue86;
                  }
               }
            }
         }
      } else {
         int recoveredValue135 = 1;
         if (recoveredValue135 == 0) {
            ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u2026_ = recoveredValue2;
            boolean recoveredValue136 = ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u250A__u2013_();
            if ((recoveredValue136 ? 1 : 0) != 0) {
               return (com.spire.presentation.packages.sprgxo)(recoveredValue5);
            } else {
               com.spire.presentation.packages.sprtvp recoveredValue139 = new com.spire.presentation.packages.sprtvp((int)((((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u2026_)));
               com.spire.presentation.packages.sprtvp recoveredValue140 = recoveredValue139;
               int recoveredValue141 = 0;
               int recoveredValue142 = 0;
               int recoveredValue143 = (int)(recoveredValue141);
               int recoveredValue144 = (int)(recoveredValue142);
               int recoveredValue145 = (int)(0);
               looprecoveredValue146: while (true) {
                  short recoveredValue147 = ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u2026_;
                  if (recoveredValue145 >= recoveredValue147) {
                     int recoveredValue148 = (recoveredValue143 + 1);
                     int recoveredValue149 = recoveredValue148;
                     com.spire.presentation.packages.sprmzo recoveredValue150 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
                     byte[] recoveredValue151 = ((com.spire.presentation.packages.sprmzo)(recoveredValue150)).spr_u2046__u2514_((int)(recoveredValue149));
                     byte[] recoveredValue152 = recoveredValue151;
                     com.spire.presentation.packages.sprbyo[] recoveredValue153 = new com.spire.presentation.packages.sprbyo[recoveredValue149];
                     ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u2018_ = recoveredValue153;
                     int recoveredValue154 = 0;
                     int recoveredValue155 = 0;
                     int recoveredValue156 = 0;
                     int recoveredValue157 = (int)(recoveredValue154);
                     int recoveredValue158 = (int)(recoveredValue155);
                     int recoveredValue159 = (int)(recoveredValue156);
                     int recoveredValue160 = (int)(0);
                     looprecoveredValue161: while (true) {
                        if (recoveredValue160 >= recoveredValue149) {
                           if (recoveredValue135 != 0) {
                              byte[] recoveredValue162 = com.spire.presentation.packages.sprpbp.spr_u2541__u251E_((com.spire.presentation.packages.sprqbp)(arg0));
                              ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u203C_ = recoveredValue162;
                              return (com.spire.presentation.packages.sprgxo)(recoveredValue5);
                           } else {
                              ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u322E__u20DE__u250C_();
                              byte[] recoveredValue163 = com.spire.presentation.packages.sprpbp.spr_u2541__u251E_((com.spire.presentation.packages.sprqbp)(arg0));
                              ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u203C_ = recoveredValue163;
                              return (com.spire.presentation.packages.sprgxo)(recoveredValue5);
                           }
                        } else {
                           com.spire.presentation.packages.sprmzo recoveredValue164 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
                           byte recoveredValue165 = recoveredValue152[recoveredValue159];
                           com.spire.presentation.packages.sprrgp recoveredValue166 = com.spire.presentation.packages.sprrgp.spr_u2538__u2526_((com.spire.presentation.packages.sprmzo)(recoveredValue164), (byte)(recoveredValue165));
                           com.spire.presentation.packages.sprrgp recoveredValue167 = recoveredValue166;
                           short recoveredValue168 = ((com.spire.presentation.packages.sprrgp)(recoveredValue167)).spr_u203C_;
                           int recoveredValue169 = (recoveredValue157 + recoveredValue168);
                           int recoveredValue170 = recoveredValue169;
                           short recoveredValue171 = ((com.spire.presentation.packages.sprrgp)(recoveredValue167)).spr_u2031_;
                           int recoveredValue172 = (recoveredValue158 + recoveredValue171);
                           int recoveredValue173 = recoveredValue172;
                           com.spire.presentation.packages.sprbyo recoveredValue179 = new com.spire.presentation.packages.sprbyo((int)((((com.spire.presentation.packages.sprrgp)(recoveredValue167)).spr_u203C_)), (int)((((com.spire.presentation.packages.sprrgp)(recoveredValue167)).spr_u2031_)), (int)(recoveredValue170), (int)(recoveredValue173), (boolean)((((com.spire.presentation.packages.sprrgp)(recoveredValue167)).spr_u201D_)), (boolean)((((com.spire.presentation.packages.sprtvp)(recoveredValue140)).spr_u2534__u2522_((int)(recoveredValue159)))));
                           com.spire.presentation.packages.sprbyo recoveredValue180 = recoveredValue179;
                           com.spire.presentation.packages.sprbyo[] recoveredValue181 = ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u2018_;
                           int recoveredValue182 = recoveredValue159 + (1);
                           ((java.lang.Object[])(recoveredValue181))[recoveredValue159] = recoveredValue180;
                           int recoveredValue183 = (int)(recoveredValue170);
                           int recoveredValue184 = (int)(recoveredValue173);
                           int recoveredValue185 = (int)(recoveredValue182);
                           int recoveredValue186 = (int)(recoveredValue182);
                           recoveredValue157 = recoveredValue183;
                           recoveredValue158 = recoveredValue184;
                           recoveredValue159 = recoveredValue185;
                           recoveredValue160 = recoveredValue186;
                           continue looprecoveredValue161;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprmzo recoveredValue187 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
                     int recoveredValue188 = com.spire.presentation.packages.sprvlp.spr_u2530__u251A_((com.spire.presentation.packages.sprmzo)(recoveredValue187));
                     int recoveredValue189 = (recoveredValue143 + recoveredValue188);
                     int recoveredValue190 = recoveredValue189;
                     int recoveredValue191 = recoveredValue144 + (1);
                     ((com.spire.presentation.packages.sprtvp)(recoveredValue140)).spr_u2554__u00B6_((int)(recoveredValue190));
                     int recoveredValue192 = (int)(recoveredValue190);
                     int recoveredValue193 = (int)(recoveredValue191);
                     int recoveredValue194 = (int)(recoveredValue191);
                     recoveredValue143 = recoveredValue192;
                     recoveredValue144 = recoveredValue193;
                     recoveredValue145 = recoveredValue194;
                     continue looprecoveredValue146;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprmzo recoveredValue195 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
            short recoveredValue196 = ((com.spire.presentation.packages.sprmzo)(recoveredValue195)).spr_u2592__u2503_();
            ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u2026_ = recoveredValue196;
            com.spire.presentation.packages.sprmzo recoveredValue197 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
            short recoveredValue198 = ((com.spire.presentation.packages.sprmzo)(recoveredValue197)).spr_u2592__u2503_();
            ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u2031_ = recoveredValue198;
            com.spire.presentation.packages.sprmzo recoveredValue199 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
            short recoveredValue200 = ((com.spire.presentation.packages.sprmzo)(recoveredValue199)).spr_u2592__u2503_();
            ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u201D_ = recoveredValue200;
            com.spire.presentation.packages.sprmzo recoveredValue201 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
            short recoveredValue202 = ((com.spire.presentation.packages.sprmzo)(recoveredValue201)).spr_u2592__u2503_();
            ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u2020_ = recoveredValue202;
            com.spire.presentation.packages.sprmzo recoveredValue203 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
            short recoveredValue204 = ((com.spire.presentation.packages.sprmzo)(recoveredValue203)).spr_u2592__u2503_();
            ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u203C_ = recoveredValue204;
            boolean recoveredValue205 = ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u250A__u2013_();
            if ((recoveredValue205 ? 1 : 0) != 0) {
               return (com.spire.presentation.packages.sprgxo)(recoveredValue5);
            } else {
               com.spire.presentation.packages.sprtvp recoveredValue208 = new com.spire.presentation.packages.sprtvp((int)((((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u2026_)));
               com.spire.presentation.packages.sprtvp recoveredValue209 = recoveredValue208;
               int recoveredValue210 = 0;
               int recoveredValue211 = 0;
               int recoveredValue212 = (int)(recoveredValue210);
               int recoveredValue213 = (int)(recoveredValue211);
               int recoveredValue214 = (int)(0);
               looprecoveredValue215: while (true) {
                  short recoveredValue216 = ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u2026_;
                  if (recoveredValue214 >= recoveredValue216) {
                     int recoveredValue217 = (recoveredValue212 + 1);
                     int recoveredValue218 = recoveredValue217;
                     com.spire.presentation.packages.sprmzo recoveredValue219 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
                     byte[] recoveredValue220 = ((com.spire.presentation.packages.sprmzo)(recoveredValue219)).spr_u2046__u2514_((int)(recoveredValue218));
                     byte[] recoveredValue221 = recoveredValue220;
                     com.spire.presentation.packages.sprbyo[] recoveredValue222 = new com.spire.presentation.packages.sprbyo[recoveredValue218];
                     ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u2018_ = recoveredValue222;
                     int recoveredValue223 = 0;
                     int recoveredValue224 = 0;
                     int recoveredValue225 = 0;
                     int recoveredValue226 = (int)(recoveredValue223);
                     int recoveredValue227 = (int)(recoveredValue224);
                     int recoveredValue228 = (int)(recoveredValue225);
                     int recoveredValue229 = (int)(0);
                     looprecoveredValue230: while (true) {
                        if (recoveredValue229 >= recoveredValue218) {
                           if (recoveredValue135 != 0) {
                              byte[] recoveredValue231 = com.spire.presentation.packages.sprpbp.spr_u2541__u251E_((com.spire.presentation.packages.sprqbp)(arg0));
                              ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u203C_ = recoveredValue231;
                              return (com.spire.presentation.packages.sprgxo)(recoveredValue5);
                           } else {
                              ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u322E__u20DE__u250C_();
                              byte[] recoveredValue232 = com.spire.presentation.packages.sprpbp.spr_u2541__u251E_((com.spire.presentation.packages.sprqbp)(arg0));
                              ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u203C_ = recoveredValue232;
                              return (com.spire.presentation.packages.sprgxo)(recoveredValue5);
                           }
                        } else {
                           com.spire.presentation.packages.sprmzo recoveredValue233 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
                           byte recoveredValue234 = recoveredValue221[recoveredValue228];
                           com.spire.presentation.packages.sprrgp recoveredValue235 = com.spire.presentation.packages.sprrgp.spr_u2538__u2526_((com.spire.presentation.packages.sprmzo)(recoveredValue233), (byte)(recoveredValue234));
                           com.spire.presentation.packages.sprrgp recoveredValue236 = recoveredValue235;
                           short recoveredValue237 = ((com.spire.presentation.packages.sprrgp)(recoveredValue236)).spr_u203C_;
                           int recoveredValue238 = (recoveredValue226 + recoveredValue237);
                           int recoveredValue239 = recoveredValue238;
                           short recoveredValue240 = ((com.spire.presentation.packages.sprrgp)(recoveredValue236)).spr_u2031_;
                           int recoveredValue241 = (recoveredValue227 + recoveredValue240);
                           int recoveredValue242 = recoveredValue241;
                           com.spire.presentation.packages.sprbyo recoveredValue248 = new com.spire.presentation.packages.sprbyo((int)((((com.spire.presentation.packages.sprrgp)(recoveredValue236)).spr_u203C_)), (int)((((com.spire.presentation.packages.sprrgp)(recoveredValue236)).spr_u2031_)), (int)(recoveredValue239), (int)(recoveredValue242), (boolean)((((com.spire.presentation.packages.sprrgp)(recoveredValue236)).spr_u201D_)), (boolean)((((com.spire.presentation.packages.sprtvp)(recoveredValue209)).spr_u2534__u2522_((int)(recoveredValue228)))));
                           com.spire.presentation.packages.sprbyo recoveredValue249 = recoveredValue248;
                           com.spire.presentation.packages.sprbyo[] recoveredValue250 = ((com.spire.presentation.packages.sprayo)(recoveredValue5)).spr_u2018_;
                           int recoveredValue251 = recoveredValue228 + (1);
                           ((java.lang.Object[])(recoveredValue250))[recoveredValue228] = recoveredValue249;
                           int recoveredValue252 = (int)(recoveredValue239);
                           int recoveredValue253 = (int)(recoveredValue242);
                           int recoveredValue254 = (int)(recoveredValue251);
                           int recoveredValue255 = (int)(recoveredValue251);
                           recoveredValue226 = recoveredValue252;
                           recoveredValue227 = recoveredValue253;
                           recoveredValue228 = recoveredValue254;
                           recoveredValue229 = recoveredValue255;
                           continue looprecoveredValue230;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprmzo recoveredValue256 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
                     int recoveredValue257 = com.spire.presentation.packages.sprvlp.spr_u2530__u251A_((com.spire.presentation.packages.sprmzo)(recoveredValue256));
                     int recoveredValue258 = (recoveredValue212 + recoveredValue257);
                     int recoveredValue259 = recoveredValue258;
                     int recoveredValue260 = recoveredValue213 + (1);
                     ((com.spire.presentation.packages.sprtvp)(recoveredValue209)).spr_u2554__u00B6_((int)(recoveredValue259));
                     int recoveredValue261 = (int)(recoveredValue259);
                     int recoveredValue262 = (int)(recoveredValue260);
                     int recoveredValue263 = (int)(recoveredValue260);
                     recoveredValue212 = recoveredValue261;
                     recoveredValue213 = recoveredValue262;
                     recoveredValue214 = recoveredValue263;
                     continue looprecoveredValue215;
                  }
               }
            }
         }
      }
   }

   private static com.spire.presentation.packages.sprgxo spr_u2550__u2526_(com.spire.presentation.packages.sprqbp arg0) {
      com.spire.presentation.packages.sprmzo recoveredValue0 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
      short recoveredValue1 = ((com.spire.presentation.packages.sprmzo)(recoveredValue0)).spr_u2592__u2503_();
      short recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprmzo recoveredValue3 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
      com.spire.presentation.packages.spreen recoveredValue4 = ((com.spire.presentation.packages.sprmzo)(recoveredValue3)).spr_u251A__u250B_();
      com.spire.presentation.packages.sprmzo recoveredValue5 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
      com.spire.presentation.packages.spreen recoveredValue6 = ((com.spire.presentation.packages.sprmzo)(recoveredValue5)).spr_u251A__u250B_();
      long recoveredValue7 = ((com.spire.presentation.packages.spreen)(recoveredValue6)).spr_u25A6_();
      long recoveredValue8 = (recoveredValue7 - 2L);
      ((com.spire.presentation.packages.spreen)(recoveredValue4)).spr_u25CF__u2501_((long)(recoveredValue8));
      if (recoveredValue2 < 0) {
         com.spire.presentation.packages.sprgxo recoveredValue9 = com.spire.presentation.packages.sprpbp.spr_u222B__u2526_((com.spire.presentation.packages.sprqbp)(arg0));
         com.spire.presentation.packages.sprgxo recoveredValue10 = recoveredValue9;
         return (com.spire.presentation.packages.sprgxo)(recoveredValue10);
      } else {
         com.spire.presentation.packages.sprgxo recoveredValue11 = com.spire.presentation.packages.sprpbp.spr_u2523__u2526_((com.spire.presentation.packages.sprqbp)(arg0));
         com.spire.presentation.packages.sprgxo recoveredValue12 = recoveredValue11;
         return (com.spire.presentation.packages.sprgxo)(recoveredValue12);
      }
   }

   private static com.spire.presentation.packages.sprgxo spr_u222B__u2526_(com.spire.presentation.packages.sprqbp arg0) {
      com.spire.presentation.packages.sprmzo recoveredValue0 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
      short recoveredValue1 = ((com.spire.presentation.packages.sprmzo)(recoveredValue0)).spr_u2592__u2503_();
      short recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprgyo recoveredValue4 = new com.spire.presentation.packages.sprgyo();
      com.spire.presentation.packages.sprgyo recoveredValue5 = recoveredValue4;
      ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u2026_ = recoveredValue2;
      com.spire.presentation.packages.sprmzo recoveredValue6 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
      short recoveredValue7 = ((com.spire.presentation.packages.sprmzo)(recoveredValue6)).spr_u2592__u2503_();
      ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u2031_ = recoveredValue7;
      com.spire.presentation.packages.sprmzo recoveredValue8 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
      short recoveredValue9 = ((com.spire.presentation.packages.sprmzo)(recoveredValue8)).spr_u2592__u2503_();
      ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u201D_ = recoveredValue9;
      com.spire.presentation.packages.sprmzo recoveredValue10 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
      short recoveredValue11 = ((com.spire.presentation.packages.sprmzo)(recoveredValue10)).spr_u2592__u2503_();
      ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u2020_ = recoveredValue11;
      com.spire.presentation.packages.sprmzo recoveredValue12 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
      short recoveredValue13 = ((com.spire.presentation.packages.sprmzo)(recoveredValue12)).spr_u2592__u2503_();
      ((com.spire.presentation.packages.sprgxo)(recoveredValue5)).spr_u203C_ = recoveredValue13;
      com.spire.presentation.packages.sprmzo recoveredValue14 = ((com.spire.presentation.packages.sprqbp)(arg0)).spr_u2595__u251E_();
      ((com.spire.presentation.packages.sprgyo)(recoveredValue5)).spr_u2587__u2524_((com.spire.presentation.packages.sprmzo)(recoveredValue14));
      boolean recoveredValue15 = ((com.spire.presentation.packages.sprgyo)(recoveredValue5)).spr_u2019_;
      if ((recoveredValue15 ? 1 : 0) == 0) {
         return (com.spire.presentation.packages.sprgxo)(recoveredValue5);
      } else {
         byte[] recoveredValue16 = com.spire.presentation.packages.sprpbp.spr_u2541__u251E_((com.spire.presentation.packages.sprqbp)(arg0));
         ((com.spire.presentation.packages.sprgyo)(recoveredValue5)).spr_u203C_ = recoveredValue16;
         return (com.spire.presentation.packages.sprgxo)(recoveredValue5);
      }
   }
}
