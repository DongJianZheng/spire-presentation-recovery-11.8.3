package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;

public class sprouc extends sprwad {
   public sprzk spr_u2031_ = null;

   public sprouc(int i, Vector vector, int[] aint, short[] ashort, short[] ashort1) {
      super(i, vector, aint, ashort, ashort1);
   }

   @Override
   public void spr_u3027_(sprsj sprsj) throws IOException {
      if (!(sprsj instanceof sprzk)) {
         throw new spryad((short)80);
      }

      this.spr_u2591_/* $VF was: spr░ */(sprsj.spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */());
      this.spr_u2031_ = (sprzk)sprsj;
   }

   public sprta spr_u2517__u2023_/* $VF was: spr┗‣ */(sprkc sprkc, sprzuc sprzuc, sprgbd sprgbd) {
      sprta sprta;
      (sprta = sprkc.spr_u2019__uFEFF__u2014_/* $VF was: spr’﻿— */(sprzuc, this.spr_u2018_)).spr_u2449_/* $VF was: spr⑉ */(sprgbd.spr_u00A9_, 0, sprgbd.spr_u00A9_.length);
      sprta.spr_u2449_/* $VF was: spr⑉ */(sprgbd.spr_u00AE_, 0, sprgbd.spr_u00AE_.length);
      return sprta;
   }

   @Override
   public void spr_u251C__uFEFF__u2014_/* $VF was: spr├﻿— */(sprsj sprsj) throws IOException {
      if (!(sprsj instanceof sprzk)) {
         throw new spryad((short)80);
      }
   }

   @Override
   public void spr_u2534__uFEFF__u2014_(java.io.InputStream arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprsc recoveredValue0 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
      com.spire.presentation.packages.sprgbd recoveredValue1 = ((com.spire.presentation.packages.sprsc)(recoveredValue0)).spr_u21C7__uFEFF__u2014_();
      com.spire.presentation.packages.sprgbd recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprowc recoveredValue4 = new com.spire.presentation.packages.sprowc();
      com.spire.presentation.packages.sprowc recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprkpa recoveredValue7 = new com.spire.presentation.packages.sprkpa((java.io.InputStream)(arg0), (java.io.OutputStream)(recoveredValue5));
      com.spire.presentation.packages.sprkpa recoveredValue8 = recoveredValue7;
      int[] recoveredValue9 = ((com.spire.presentation.packages.sprwad)(this)).spr_u2031_;
      short[] recoveredValue10 = ((com.spire.presentation.packages.sprwad)(this)).spr_u2026_;
      com.spire.presentation.packages.sprqid recoveredValue11 = com.spire.presentation.packages.sprrbd.spr_u2541__u2023_((int[])(recoveredValue9), (short[])(recoveredValue10), (java.io.InputStream)(recoveredValue8));
      com.spire.presentation.packages.sprqid recoveredValue12 = recoveredValue11;
      byte[] recoveredValue13 = com.spire.presentation.packages.sprzsc.spr_u25A5__u2022_((java.io.InputStream)(recoveredValue8));
      byte[] recoveredValue14 = recoveredValue13;
      com.spire.presentation.packages.sprsc recoveredValue15 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
      com.spire.presentation.packages.sprpbd recoveredValue16 = com.spire.presentation.packages.sprpbd.spr_u232B__uFE34_((com.spire.presentation.packages.sprsc)(recoveredValue15), (java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprpbd recoveredValue17 = recoveredValue16;
      com.spire.presentation.packages.sprkc recoveredValue18 = ((com.spire.presentation.packages.sprwad)(this)).spr_u201C_;
      com.spire.presentation.packages.sprzuc recoveredValue19 = ((com.spire.presentation.packages.sprpbd)(recoveredValue17)).spr_u250F_();
      com.spire.presentation.packages.sprta recoveredValue20 = ((com.spire.presentation.packages.sprouc)(this)).spr_u2517__u2023_((com.spire.presentation.packages.sprkc)(recoveredValue18), (com.spire.presentation.packages.sprzuc)(recoveredValue19), (com.spire.presentation.packages.sprgbd)(recoveredValue2));
      com.spire.presentation.packages.sprta recoveredValue21 = recoveredValue20;
      ((com.spire.presentation.packages.sprowc)(recoveredValue5)).spr_u246B__uFE3B_((com.spire.presentation.packages.sprta)(recoveredValue21));
      byte[] recoveredValue22 = ((com.spire.presentation.packages.sprpbd)(recoveredValue17)).spr_u2046_();
      boolean recoveredValue23 = ((com.spire.presentation.packages.sprta)(recoveredValue21)).spr_u2505_((byte[])(recoveredValue22));
      if ((recoveredValue23 ? 1 : 0) != 0) {
         short[] recoveredValue24 = ((com.spire.presentation.packages.sprwad)(this)).spr_u2026_;
         com.spire.presentation.packages.sprwmd recoveredValue25 = com.spire.presentation.packages.sprrbd.spr_u2158__u2022_((short[])(recoveredValue24), (com.spire.presentation.packages.sprqid)(recoveredValue12), (byte[])(recoveredValue14));
         com.spire.presentation.packages.sprwmd recoveredValue26 = com.spire.presentation.packages.sprrbd.spr_u25A8__u2023_((com.spire.presentation.packages.sprwmd)(recoveredValue25));
         ((com.spire.presentation.packages.sprwad)(this)).spr_u00B6_ = recoveredValue26;
         return;
      } else {
         com.spire.presentation.packages.spryad recoveredValue28 = new com.spire.presentation.packages.spryad((short)((short)(51)));
         throw recoveredValue28;
      }
   }

   @Override
   public byte[] spr_u25A1__uFEFF__u2014_() throws java.io.IOException {
      int recoveredValue0 = -1;
      int[] recoveredValue1 = ((com.spire.presentation.packages.sprwad)(this)).spr_u2031_;
      if (recoveredValue1 != null) {
         int recoveredValue2 = 0;
         int recoveredValue3 = (int)(recoveredValue0);
         int recoveredValue4 = (int)(recoveredValue2);
         int recoveredValue5 = (int)(0);
         looprecoveredValue6: while (true) {
            int[] recoveredValue7 = ((com.spire.presentation.packages.sprwad)(this)).spr_u2031_;
            int recoveredValue8 = recoveredValue7.length;
            if (recoveredValue5 >= recoveredValue8) {
               java.lang.Object recoveredValue9 = null;
               com.spire.presentation.packages.sprqid recoveredValue28;
               com.spire.presentation.packages.sprqid recoveredValue29;
               joinrecoveredValue10: {
         if (recoveredValue3 < 0) {
                  int[] recoveredValue11 = ((com.spire.presentation.packages.sprwad)(this)).spr_u2031_;
                  boolean recoveredValue12 = com.spire.presentation.packages.sprzra.spr_u2514__u2021_((int[])(recoveredValue11), (int)(65281));
                  if ((recoveredValue12 ? 1 : 0) == 0) {
                     int[] recoveredValue13 = ((com.spire.presentation.packages.sprwad)(this)).spr_u2031_;
                     boolean recoveredValue14 = com.spire.presentation.packages.sprzra.spr_u2514__u2021_((int[])(recoveredValue13), (int)(65282));
                     com.spire.presentation.packages.sprqid recoveredValue20;
                     joinrecoveredValue15: {
               if ((recoveredValue14 ? 1 : 0) == 0) {
                        recoveredValue20 = (com.spire.presentation.packages.sprqid)((com.spire.presentation.packages.sprqid)(recoveredValue9));
                        break joinrecoveredValue15;
                     } else {
                        com.spire.presentation.packages.sprqid recoveredValue17 = com.spire.presentation.packages.sprrbd.spr_u2588__u2023_((int)(10));
                        com.spire.presentation.packages.sprqid recoveredValue18 = recoveredValue17;
                        recoveredValue20 = (com.spire.presentation.packages.sprqid)(recoveredValue18);
                        break joinrecoveredValue15;
                     }
                     }
                     recoveredValue28 = (com.spire.presentation.packages.sprqid)(recoveredValue20);
         recoveredValue29 = (com.spire.presentation.packages.sprqid)(recoveredValue20);
                     break joinrecoveredValue10;
                  } else {
                     com.spire.presentation.packages.sprqid recoveredValue22 = com.spire.presentation.packages.sprrbd.spr_u2588__u2023_((int)(23));
                     com.spire.presentation.packages.sprqid recoveredValue23 = recoveredValue22;
                     recoveredValue28 = (com.spire.presentation.packages.sprqid)(recoveredValue23);
         recoveredValue29 = (com.spire.presentation.packages.sprqid)(recoveredValue22);
                     break joinrecoveredValue10;
                  }
               } else {
                  com.spire.presentation.packages.sprqid recoveredValue25 = com.spire.presentation.packages.sprrbd.spr_u2588__u2023_((int)(recoveredValue3));
                  com.spire.presentation.packages.sprqid recoveredValue26 = recoveredValue25;
                  recoveredValue28 = (com.spire.presentation.packages.sprqid)(recoveredValue26);
         recoveredValue29 = (com.spire.presentation.packages.sprqid)(recoveredValue25);
                  break joinrecoveredValue10;
               }
               }
               if (!(recoveredValue29 != null)) {
                  com.spire.presentation.packages.spryad recoveredValue31 = new com.spire.presentation.packages.spryad((short)((short)(80)));
                  throw recoveredValue31;
               }
               com.spire.presentation.packages.sprsc recoveredValue32 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
               java.security.SecureRandom recoveredValue33 = ((com.spire.presentation.packages.sprsc)(recoveredValue32)).spr_u21C6__uFEFF__u2014_();
               com.spire.presentation.packages.sprwnd recoveredValue34 = com.spire.presentation.packages.sprrbd.spr_u233C__u2023_((java.security.SecureRandom)(recoveredValue33), (com.spire.presentation.packages.sprqid)(recoveredValue28));
               com.spire.presentation.packages.sprwnd recoveredValue35 = recoveredValue34;
               com.spire.presentation.packages.sprhgb recoveredValue36 = ((com.spire.presentation.packages.sprwnd)(recoveredValue34)).spr_u252B_();
               com.spire.presentation.packages.spreed recoveredValue37 = (com.spire.presentation.packages.spreed)((java.lang.Object)(recoveredValue36));
               ((com.spire.presentation.packages.sprwad)(this)).spr_u2020_ = recoveredValue37;
               com.spire.presentation.packages.sprwyc recoveredValue39 = new com.spire.presentation.packages.sprwyc();
               com.spire.presentation.packages.sprwyc recoveredValue40 = recoveredValue39;
               joinrecoveredValue41: {
         if (recoveredValue3 >= 0) {
                  com.spire.presentation.packages.sprrbd.spr_uFE3B__u2023_((int)(recoveredValue3), (java.io.OutputStream)(recoveredValue40));
                  
                  break joinrecoveredValue41;
               } else {
                  short[] recoveredValue43 = ((com.spire.presentation.packages.sprwad)(this)).spr_u2026_;
                  com.spire.presentation.packages.sprrbd.spr_u2447__u2023_((short[])(recoveredValue43), (com.spire.presentation.packages.sprqid)(recoveredValue28), (java.io.OutputStream)(recoveredValue40));
                  
                  break joinrecoveredValue41;
               }
               }
               com.spire.presentation.packages.sprhgb recoveredValue45 = ((com.spire.presentation.packages.sprwnd)(recoveredValue35)).spr_u2155_();
               com.spire.presentation.packages.sprwmd recoveredValue46 = (com.spire.presentation.packages.sprwmd)((java.lang.Object)(recoveredValue45));
               com.spire.presentation.packages.sprwmd recoveredValue47 = recoveredValue46;
               short[] recoveredValue48 = ((com.spire.presentation.packages.sprwad)(this)).spr_u2026_;
               com.spire.presentation.packages.sprrlb recoveredValue49 = ((com.spire.presentation.packages.sprwmd)(recoveredValue47)).spr_u322C__u20DD_();
               com.spire.presentation.packages.sprrbd.spr_u2531__u2023_((short[])(recoveredValue48), (com.spire.presentation.packages.sprrlb)(recoveredValue49), (java.io.OutputStream)(recoveredValue40));
               com.spire.presentation.packages.sprsc recoveredValue50 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
               boolean recoveredValue51 = com.spire.presentation.packages.sprzsc.spr_u2553__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue50));
               if ((recoveredValue51 ? 1 : 0) == 0) {
                  java.lang.Object recoveredValue52 = null;
                  com.spire.presentation.packages.sprfzc recoveredValue54 = new com.spire.presentation.packages.sprfzc();
                  com.spire.presentation.packages.sprfzc recoveredValue55 = recoveredValue54;
                  com.spire.presentation.packages.sprsc recoveredValue56 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
                  com.spire.presentation.packages.sprgbd recoveredValue57 = ((com.spire.presentation.packages.sprsc)(recoveredValue56)).spr_u21C7__uFEFF__u2014_();
                  com.spire.presentation.packages.sprgbd recoveredValue58 = recoveredValue57;
                  byte[] recoveredValue59 = ((com.spire.presentation.packages.sprgbd)(recoveredValue58)).spr_u00A9_;
                  byte[] recoveredValue60 = ((com.spire.presentation.packages.sprgbd)(recoveredValue58)).spr_u00A9_;
                  int recoveredValue61 = recoveredValue60.length;
                  ((com.spire.presentation.packages.sprlc)(recoveredValue55)).spr_u2449_((byte[])(recoveredValue59), (int)(0), (int)(recoveredValue61));
                  byte[] recoveredValue62 = ((com.spire.presentation.packages.sprgbd)(recoveredValue58)).spr_u00AE_;
                  byte[] recoveredValue63 = ((com.spire.presentation.packages.sprgbd)(recoveredValue58)).spr_u00AE_;
                  int recoveredValue64 = recoveredValue63.length;
                  ((com.spire.presentation.packages.sprlc)(recoveredValue55)).spr_u2449_((byte[])(recoveredValue62), (int)(0), (int)(recoveredValue64));
                  ((com.spire.presentation.packages.sprwyc)(recoveredValue40)).spr_u2593__uFE34_((com.spire.presentation.packages.sprlc)(recoveredValue55));
                  int recoveredValue65 = ((com.spire.presentation.packages.sprlc)(recoveredValue55)).spr_u2522__uFEFF__u2014_();
                  byte[] recoveredValue66 = new byte[recoveredValue65];
                  byte[] recoveredValue67 = recoveredValue66;
                  int recoveredValue68 = ((com.spire.presentation.packages.sprlc)(recoveredValue55)).spr_u257E_((byte[])(recoveredValue66), (int)(0));
                  com.spire.presentation.packages.sprzk recoveredValue69 = ((com.spire.presentation.packages.sprouc)(this)).spr_u2031_;
                  byte[] recoveredValue70 = ((com.spire.presentation.packages.sprzk)(recoveredValue69)).spr_u2539__uFEFF__u2014_((byte[])(recoveredValue67));
                  byte[] recoveredValue71 = recoveredValue70;
                  com.spire.presentation.packages.sprpbd recoveredValue73 = new com.spire.presentation.packages.sprpbd((com.spire.presentation.packages.sprzuc)((com.spire.presentation.packages.sprzuc)(recoveredValue52)), (byte[])(recoveredValue71));
                  ((com.spire.presentation.packages.sprpbd)(recoveredValue73)).spr_u251C__u2023_((java.io.OutputStream)(recoveredValue40));
                  byte[] recoveredValue74 = ((com.spire.presentation.packages.sprwyc)(recoveredValue40)).toByteArray();
                  return (byte[])(recoveredValue74);
               } else {
                  com.spire.presentation.packages.sprzk recoveredValue75 = ((com.spire.presentation.packages.sprouc)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprzuc recoveredValue76 = ((com.spire.presentation.packages.sprzk)(recoveredValue75)).spr_u250A__uFEFF__u2014_();
                  com.spire.presentation.packages.sprzuc recoveredValue77 = recoveredValue76;
                  if (!(recoveredValue76 != null)) {
                     com.spire.presentation.packages.spryad recoveredValue79 = new com.spire.presentation.packages.spryad((short)((short)(80)));
                     throw recoveredValue79;
                  }
                  short recoveredValue80 = ((com.spire.presentation.packages.sprzuc)(recoveredValue77)).spr_u322B__u20E1__uFE34_();
                  com.spire.presentation.packages.sprlc recoveredValue81 = com.spire.presentation.packages.sprzsc.spr_u2506__u2023_((short)(recoveredValue80));
                  com.spire.presentation.packages.sprlc recoveredValue82 = recoveredValue81;
                  com.spire.presentation.packages.sprsc recoveredValue83 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
                  com.spire.presentation.packages.sprgbd recoveredValue84 = ((com.spire.presentation.packages.sprsc)(recoveredValue83)).spr_u21C7__uFEFF__u2014_();
                  com.spire.presentation.packages.sprgbd recoveredValue85 = recoveredValue84;
                  byte[] recoveredValue86 = ((com.spire.presentation.packages.sprgbd)(recoveredValue85)).spr_u00A9_;
                  byte[] recoveredValue87 = ((com.spire.presentation.packages.sprgbd)(recoveredValue85)).spr_u00A9_;
                  int recoveredValue88 = recoveredValue87.length;
                  ((com.spire.presentation.packages.sprlc)(recoveredValue82)).spr_u2449_((byte[])(recoveredValue86), (int)(0), (int)(recoveredValue88));
                  byte[] recoveredValue89 = ((com.spire.presentation.packages.sprgbd)(recoveredValue85)).spr_u00AE_;
                  byte[] recoveredValue90 = ((com.spire.presentation.packages.sprgbd)(recoveredValue85)).spr_u00AE_;
                  int recoveredValue91 = recoveredValue90.length;
                  ((com.spire.presentation.packages.sprlc)(recoveredValue82)).spr_u2449_((byte[])(recoveredValue89), (int)(0), (int)(recoveredValue91));
                  ((com.spire.presentation.packages.sprwyc)(recoveredValue40)).spr_u2593__uFE34_((com.spire.presentation.packages.sprlc)(recoveredValue82));
                  int recoveredValue92 = ((com.spire.presentation.packages.sprlc)(recoveredValue82)).spr_u2522__uFEFF__u2014_();
                  byte[] recoveredValue93 = new byte[recoveredValue92];
                  byte[] recoveredValue94 = recoveredValue93;
                  int recoveredValue95 = ((com.spire.presentation.packages.sprlc)(recoveredValue82)).spr_u257E_((byte[])(recoveredValue93), (int)(0));
                  com.spire.presentation.packages.sprzk recoveredValue96 = ((com.spire.presentation.packages.sprouc)(this)).spr_u2031_;
                  byte[] recoveredValue97 = ((com.spire.presentation.packages.sprzk)(recoveredValue96)).spr_u2539__uFEFF__u2014_((byte[])(recoveredValue94));
                  byte[] recoveredValue98 = recoveredValue97;
                  com.spire.presentation.packages.sprpbd recoveredValue100 = new com.spire.presentation.packages.sprpbd((com.spire.presentation.packages.sprzuc)(recoveredValue77), (byte[])(recoveredValue98));
                  ((com.spire.presentation.packages.sprpbd)(recoveredValue100)).spr_u251C__u2023_((java.io.OutputStream)(recoveredValue40));
                  byte[] recoveredValue101 = ((com.spire.presentation.packages.sprwyc)(recoveredValue40)).toByteArray();
                  return (byte[])(recoveredValue101);
               }
            } else {
               int[] recoveredValue102 = ((com.spire.presentation.packages.sprwad)(this)).spr_u2031_;
               int recoveredValue103 = recoveredValue102[recoveredValue4];
               int recoveredValue104 = recoveredValue103;
               boolean recoveredValue105 = com.spire.presentation.packages.sprnvc.spr_u244A__uFE3B_((int)(recoveredValue103));
               if ((recoveredValue105 ? 1 : 0) == 0) {
                  int recoveredValue106 = recoveredValue4 + (1);
                  int recoveredValue107 = (int)(recoveredValue3);
                  int recoveredValue108 = (int)(recoveredValue106);
                  int recoveredValue109 = (int)(recoveredValue106);
                  recoveredValue3 = recoveredValue107;
                  recoveredValue4 = recoveredValue108;
                  recoveredValue5 = recoveredValue109;
                  continue looprecoveredValue6;
               } else {
                  boolean recoveredValue110 = com.spire.presentation.packages.sprrbd.spr_u3004__u2022_((int)(recoveredValue104));
                  if ((recoveredValue110 ? 1 : 0) == 0) {
                     int recoveredValue111 = recoveredValue4 + (1);
                     int recoveredValue112 = (int)(recoveredValue3);
                     int recoveredValue113 = (int)(recoveredValue111);
                     int recoveredValue114 = (int)(recoveredValue111);
                     recoveredValue3 = recoveredValue112;
                     recoveredValue4 = recoveredValue113;
                     recoveredValue5 = recoveredValue114;
                     continue looprecoveredValue6;
                  } else {
                     int recoveredValue115 = recoveredValue104;
                     java.lang.Object recoveredValue116 = null;
                     com.spire.presentation.packages.sprqid recoveredValue135;
                     com.spire.presentation.packages.sprqid recoveredValue136;
                     joinrecoveredValue117: {
               if (recoveredValue115 < 0) {
                        int[] recoveredValue118 = ((com.spire.presentation.packages.sprwad)(this)).spr_u2031_;
                        boolean recoveredValue119 = com.spire.presentation.packages.sprzra.spr_u2514__u2021_((int[])(recoveredValue118), (int)(65281));
                        if ((recoveredValue119 ? 1 : 0) == 0) {
                           int[] recoveredValue120 = ((com.spire.presentation.packages.sprwad)(this)).spr_u2031_;
                           boolean recoveredValue121 = com.spire.presentation.packages.sprzra.spr_u2514__u2021_((int[])(recoveredValue120), (int)(65282));
                           com.spire.presentation.packages.sprqid recoveredValue127;
                           joinrecoveredValue122: {
                     if ((recoveredValue121 ? 1 : 0) == 0) {
                              recoveredValue127 = (com.spire.presentation.packages.sprqid)((com.spire.presentation.packages.sprqid)(recoveredValue116));
                              break joinrecoveredValue122;
                           } else {
                              com.spire.presentation.packages.sprqid recoveredValue124 = com.spire.presentation.packages.sprrbd.spr_u2588__u2023_((int)(10));
                              com.spire.presentation.packages.sprqid recoveredValue125 = recoveredValue124;
                              recoveredValue127 = (com.spire.presentation.packages.sprqid)(recoveredValue125);
                              break joinrecoveredValue122;
                           }
                           }
                           recoveredValue135 = (com.spire.presentation.packages.sprqid)(recoveredValue127);
               recoveredValue136 = (com.spire.presentation.packages.sprqid)(recoveredValue127);
                           break joinrecoveredValue117;
                        } else {
                           com.spire.presentation.packages.sprqid recoveredValue129 = com.spire.presentation.packages.sprrbd.spr_u2588__u2023_((int)(23));
                           com.spire.presentation.packages.sprqid recoveredValue130 = recoveredValue129;
                           recoveredValue135 = (com.spire.presentation.packages.sprqid)(recoveredValue130);
               recoveredValue136 = (com.spire.presentation.packages.sprqid)(recoveredValue129);
                           break joinrecoveredValue117;
                        }
                     } else {
                        com.spire.presentation.packages.sprqid recoveredValue132 = com.spire.presentation.packages.sprrbd.spr_u2588__u2023_((int)(recoveredValue115));
                        com.spire.presentation.packages.sprqid recoveredValue133 = recoveredValue132;
                        recoveredValue135 = (com.spire.presentation.packages.sprqid)(recoveredValue133);
               recoveredValue136 = (com.spire.presentation.packages.sprqid)(recoveredValue132);
                        break joinrecoveredValue117;
                     }
                     }
                     if (!(recoveredValue136 != null)) {
                        com.spire.presentation.packages.spryad recoveredValue138 = new com.spire.presentation.packages.spryad((short)((short)(80)));
                        throw recoveredValue138;
                     }
                     com.spire.presentation.packages.sprsc recoveredValue139 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
                     java.security.SecureRandom recoveredValue140 = ((com.spire.presentation.packages.sprsc)(recoveredValue139)).spr_u21C6__uFEFF__u2014_();
                     com.spire.presentation.packages.sprwnd recoveredValue141 = com.spire.presentation.packages.sprrbd.spr_u233C__u2023_((java.security.SecureRandom)(recoveredValue140), (com.spire.presentation.packages.sprqid)(recoveredValue135));
                     com.spire.presentation.packages.sprwnd recoveredValue142 = recoveredValue141;
                     com.spire.presentation.packages.sprhgb recoveredValue143 = ((com.spire.presentation.packages.sprwnd)(recoveredValue141)).spr_u252B_();
                     com.spire.presentation.packages.spreed recoveredValue144 = (com.spire.presentation.packages.spreed)((java.lang.Object)(recoveredValue143));
                     ((com.spire.presentation.packages.sprwad)(this)).spr_u2020_ = recoveredValue144;
                     com.spire.presentation.packages.sprwyc recoveredValue146 = new com.spire.presentation.packages.sprwyc();
                     com.spire.presentation.packages.sprwyc recoveredValue147 = recoveredValue146;
                     joinrecoveredValue148: {
               if (recoveredValue115 >= 0) {
                        com.spire.presentation.packages.sprrbd.spr_uFE3B__u2023_((int)(recoveredValue115), (java.io.OutputStream)(recoveredValue147));
                        
                        break joinrecoveredValue148;
                     } else {
                        short[] recoveredValue150 = ((com.spire.presentation.packages.sprwad)(this)).spr_u2026_;
                        com.spire.presentation.packages.sprrbd.spr_u2447__u2023_((short[])(recoveredValue150), (com.spire.presentation.packages.sprqid)(recoveredValue135), (java.io.OutputStream)(recoveredValue147));
                        
                        break joinrecoveredValue148;
                     }
                     }
                     com.spire.presentation.packages.sprhgb recoveredValue152 = ((com.spire.presentation.packages.sprwnd)(recoveredValue142)).spr_u2155_();
                     com.spire.presentation.packages.sprwmd recoveredValue153 = (com.spire.presentation.packages.sprwmd)((java.lang.Object)(recoveredValue152));
                     com.spire.presentation.packages.sprwmd recoveredValue154 = recoveredValue153;
                     short[] recoveredValue155 = ((com.spire.presentation.packages.sprwad)(this)).spr_u2026_;
                     com.spire.presentation.packages.sprrlb recoveredValue156 = ((com.spire.presentation.packages.sprwmd)(recoveredValue154)).spr_u322C__u20DD_();
                     com.spire.presentation.packages.sprrbd.spr_u2531__u2023_((short[])(recoveredValue155), (com.spire.presentation.packages.sprrlb)(recoveredValue156), (java.io.OutputStream)(recoveredValue147));
                     com.spire.presentation.packages.sprsc recoveredValue157 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
                     boolean recoveredValue158 = com.spire.presentation.packages.sprzsc.spr_u2553__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue157));
                     if ((recoveredValue158 ? 1 : 0) == 0) {
                        java.lang.Object recoveredValue159 = null;
                        com.spire.presentation.packages.sprfzc recoveredValue161 = new com.spire.presentation.packages.sprfzc();
                        com.spire.presentation.packages.sprfzc recoveredValue162 = recoveredValue161;
                        com.spire.presentation.packages.sprsc recoveredValue163 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprgbd recoveredValue164 = ((com.spire.presentation.packages.sprsc)(recoveredValue163)).spr_u21C7__uFEFF__u2014_();
                        com.spire.presentation.packages.sprgbd recoveredValue165 = recoveredValue164;
                        byte[] recoveredValue166 = ((com.spire.presentation.packages.sprgbd)(recoveredValue165)).spr_u00A9_;
                        byte[] recoveredValue167 = ((com.spire.presentation.packages.sprgbd)(recoveredValue165)).spr_u00A9_;
                        int recoveredValue168 = recoveredValue167.length;
                        ((com.spire.presentation.packages.sprlc)(recoveredValue162)).spr_u2449_((byte[])(recoveredValue166), (int)(0), (int)(recoveredValue168));
                        byte[] recoveredValue169 = ((com.spire.presentation.packages.sprgbd)(recoveredValue165)).spr_u00AE_;
                        byte[] recoveredValue170 = ((com.spire.presentation.packages.sprgbd)(recoveredValue165)).spr_u00AE_;
                        int recoveredValue171 = recoveredValue170.length;
                        ((com.spire.presentation.packages.sprlc)(recoveredValue162)).spr_u2449_((byte[])(recoveredValue169), (int)(0), (int)(recoveredValue171));
                        ((com.spire.presentation.packages.sprwyc)(recoveredValue147)).spr_u2593__uFE34_((com.spire.presentation.packages.sprlc)(recoveredValue162));
                        int recoveredValue172 = ((com.spire.presentation.packages.sprlc)(recoveredValue162)).spr_u2522__uFEFF__u2014_();
                        byte[] recoveredValue173 = new byte[recoveredValue172];
                        byte[] recoveredValue174 = recoveredValue173;
                        int recoveredValue175 = ((com.spire.presentation.packages.sprlc)(recoveredValue162)).spr_u257E_((byte[])(recoveredValue173), (int)(0));
                        com.spire.presentation.packages.sprzk recoveredValue176 = ((com.spire.presentation.packages.sprouc)(this)).spr_u2031_;
                        byte[] recoveredValue177 = ((com.spire.presentation.packages.sprzk)(recoveredValue176)).spr_u2539__uFEFF__u2014_((byte[])(recoveredValue174));
                        byte[] recoveredValue178 = recoveredValue177;
                        com.spire.presentation.packages.sprpbd recoveredValue180 = new com.spire.presentation.packages.sprpbd((com.spire.presentation.packages.sprzuc)((com.spire.presentation.packages.sprzuc)(recoveredValue159)), (byte[])(recoveredValue178));
                        ((com.spire.presentation.packages.sprpbd)(recoveredValue180)).spr_u251C__u2023_((java.io.OutputStream)(recoveredValue147));
                        byte[] recoveredValue181 = ((com.spire.presentation.packages.sprwyc)(recoveredValue147)).toByteArray();
                        return (byte[])(recoveredValue181);
                     } else {
                        com.spire.presentation.packages.sprzk recoveredValue182 = ((com.spire.presentation.packages.sprouc)(this)).spr_u2031_;
                        com.spire.presentation.packages.sprzuc recoveredValue183 = ((com.spire.presentation.packages.sprzk)(recoveredValue182)).spr_u250A__uFEFF__u2014_();
                        com.spire.presentation.packages.sprzuc recoveredValue184 = recoveredValue183;
                        if (!(recoveredValue183 != null)) {
                           com.spire.presentation.packages.spryad recoveredValue186 = new com.spire.presentation.packages.spryad((short)((short)(80)));
                           throw recoveredValue186;
                        }
                        short recoveredValue187 = ((com.spire.presentation.packages.sprzuc)(recoveredValue184)).spr_u322B__u20E1__uFE34_();
                        com.spire.presentation.packages.sprlc recoveredValue188 = com.spire.presentation.packages.sprzsc.spr_u2506__u2023_((short)(recoveredValue187));
                        com.spire.presentation.packages.sprlc recoveredValue189 = recoveredValue188;
                        com.spire.presentation.packages.sprsc recoveredValue190 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprgbd recoveredValue191 = ((com.spire.presentation.packages.sprsc)(recoveredValue190)).spr_u21C7__uFEFF__u2014_();
                        com.spire.presentation.packages.sprgbd recoveredValue192 = recoveredValue191;
                        byte[] recoveredValue193 = ((com.spire.presentation.packages.sprgbd)(recoveredValue192)).spr_u00A9_;
                        byte[] recoveredValue194 = ((com.spire.presentation.packages.sprgbd)(recoveredValue192)).spr_u00A9_;
                        int recoveredValue195 = recoveredValue194.length;
                        ((com.spire.presentation.packages.sprlc)(recoveredValue189)).spr_u2449_((byte[])(recoveredValue193), (int)(0), (int)(recoveredValue195));
                        byte[] recoveredValue196 = ((com.spire.presentation.packages.sprgbd)(recoveredValue192)).spr_u00AE_;
                        byte[] recoveredValue197 = ((com.spire.presentation.packages.sprgbd)(recoveredValue192)).spr_u00AE_;
                        int recoveredValue198 = recoveredValue197.length;
                        ((com.spire.presentation.packages.sprlc)(recoveredValue189)).spr_u2449_((byte[])(recoveredValue196), (int)(0), (int)(recoveredValue198));
                        ((com.spire.presentation.packages.sprwyc)(recoveredValue147)).spr_u2593__uFE34_((com.spire.presentation.packages.sprlc)(recoveredValue189));
                        int recoveredValue199 = ((com.spire.presentation.packages.sprlc)(recoveredValue189)).spr_u2522__uFEFF__u2014_();
                        byte[] recoveredValue200 = new byte[recoveredValue199];
                        byte[] recoveredValue201 = recoveredValue200;
                        int recoveredValue202 = ((com.spire.presentation.packages.sprlc)(recoveredValue189)).spr_u257E_((byte[])(recoveredValue200), (int)(0));
                        com.spire.presentation.packages.sprzk recoveredValue203 = ((com.spire.presentation.packages.sprouc)(this)).spr_u2031_;
                        byte[] recoveredValue204 = ((com.spire.presentation.packages.sprzk)(recoveredValue203)).spr_u2539__uFEFF__u2014_((byte[])(recoveredValue201));
                        byte[] recoveredValue205 = recoveredValue204;
                        com.spire.presentation.packages.sprpbd recoveredValue207 = new com.spire.presentation.packages.sprpbd((com.spire.presentation.packages.sprzuc)(recoveredValue184), (byte[])(recoveredValue205));
                        ((com.spire.presentation.packages.sprpbd)(recoveredValue207)).spr_u251C__u2023_((java.io.OutputStream)(recoveredValue147));
                        byte[] recoveredValue208 = ((com.spire.presentation.packages.sprwyc)(recoveredValue147)).toByteArray();
                        return (byte[])(recoveredValue208);
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue209 = 23;
         java.lang.Object recoveredValue210 = null;
         com.spire.presentation.packages.sprqid recoveredValue229;
         com.spire.presentation.packages.sprqid recoveredValue230;
         joinrecoveredValue211: {
   if (recoveredValue209 < 0) {
            int[] recoveredValue212 = ((com.spire.presentation.packages.sprwad)(this)).spr_u2031_;
            boolean recoveredValue213 = com.spire.presentation.packages.sprzra.spr_u2514__u2021_((int[])(recoveredValue212), (int)(65281));
            if ((recoveredValue213 ? 1 : 0) == 0) {
               int[] recoveredValue214 = ((com.spire.presentation.packages.sprwad)(this)).spr_u2031_;
               boolean recoveredValue215 = com.spire.presentation.packages.sprzra.spr_u2514__u2021_((int[])(recoveredValue214), (int)(65282));
               com.spire.presentation.packages.sprqid recoveredValue221;
               joinrecoveredValue216: {
         if ((recoveredValue215 ? 1 : 0) == 0) {
                  recoveredValue221 = (com.spire.presentation.packages.sprqid)((com.spire.presentation.packages.sprqid)(recoveredValue210));
                  break joinrecoveredValue216;
               } else {
                  com.spire.presentation.packages.sprqid recoveredValue218 = com.spire.presentation.packages.sprrbd.spr_u2588__u2023_((int)(10));
                  com.spire.presentation.packages.sprqid recoveredValue219 = recoveredValue218;
                  recoveredValue221 = (com.spire.presentation.packages.sprqid)(recoveredValue219);
                  break joinrecoveredValue216;
               }
               }
               recoveredValue229 = (com.spire.presentation.packages.sprqid)(recoveredValue221);
   recoveredValue230 = (com.spire.presentation.packages.sprqid)(recoveredValue221);
               break joinrecoveredValue211;
            } else {
               com.spire.presentation.packages.sprqid recoveredValue223 = com.spire.presentation.packages.sprrbd.spr_u2588__u2023_((int)(23));
               com.spire.presentation.packages.sprqid recoveredValue224 = recoveredValue223;
               recoveredValue229 = (com.spire.presentation.packages.sprqid)(recoveredValue224);
   recoveredValue230 = (com.spire.presentation.packages.sprqid)(recoveredValue223);
               break joinrecoveredValue211;
            }
         } else {
            com.spire.presentation.packages.sprqid recoveredValue226 = com.spire.presentation.packages.sprrbd.spr_u2588__u2023_((int)(recoveredValue209));
            com.spire.presentation.packages.sprqid recoveredValue227 = recoveredValue226;
            recoveredValue229 = (com.spire.presentation.packages.sprqid)(recoveredValue227);
   recoveredValue230 = (com.spire.presentation.packages.sprqid)(recoveredValue226);
            break joinrecoveredValue211;
         }
         }
         if (!(recoveredValue230 != null)) {
            com.spire.presentation.packages.spryad recoveredValue232 = new com.spire.presentation.packages.spryad((short)((short)(80)));
            throw recoveredValue232;
         }
         com.spire.presentation.packages.sprsc recoveredValue233 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
         java.security.SecureRandom recoveredValue234 = ((com.spire.presentation.packages.sprsc)(recoveredValue233)).spr_u21C6__uFEFF__u2014_();
         com.spire.presentation.packages.sprwnd recoveredValue235 = com.spire.presentation.packages.sprrbd.spr_u233C__u2023_((java.security.SecureRandom)(recoveredValue234), (com.spire.presentation.packages.sprqid)(recoveredValue229));
         com.spire.presentation.packages.sprwnd recoveredValue236 = recoveredValue235;
         com.spire.presentation.packages.sprhgb recoveredValue237 = ((com.spire.presentation.packages.sprwnd)(recoveredValue235)).spr_u252B_();
         com.spire.presentation.packages.spreed recoveredValue238 = (com.spire.presentation.packages.spreed)((java.lang.Object)(recoveredValue237));
         ((com.spire.presentation.packages.sprwad)(this)).spr_u2020_ = recoveredValue238;
         com.spire.presentation.packages.sprwyc recoveredValue240 = new com.spire.presentation.packages.sprwyc();
         com.spire.presentation.packages.sprwyc recoveredValue241 = recoveredValue240;
         joinrecoveredValue242: {
   if (recoveredValue209 >= 0) {
            com.spire.presentation.packages.sprrbd.spr_uFE3B__u2023_((int)(recoveredValue209), (java.io.OutputStream)(recoveredValue241));
            
            break joinrecoveredValue242;
         } else {
            short[] recoveredValue244 = ((com.spire.presentation.packages.sprwad)(this)).spr_u2026_;
            com.spire.presentation.packages.sprrbd.spr_u2447__u2023_((short[])(recoveredValue244), (com.spire.presentation.packages.sprqid)(recoveredValue229), (java.io.OutputStream)(recoveredValue241));
            
            break joinrecoveredValue242;
         }
         }
         com.spire.presentation.packages.sprhgb recoveredValue246 = ((com.spire.presentation.packages.sprwnd)(recoveredValue236)).spr_u2155_();
         com.spire.presentation.packages.sprwmd recoveredValue247 = (com.spire.presentation.packages.sprwmd)((java.lang.Object)(recoveredValue246));
         com.spire.presentation.packages.sprwmd recoveredValue248 = recoveredValue247;
         short[] recoveredValue249 = ((com.spire.presentation.packages.sprwad)(this)).spr_u2026_;
         com.spire.presentation.packages.sprrlb recoveredValue250 = ((com.spire.presentation.packages.sprwmd)(recoveredValue248)).spr_u322C__u20DD_();
         com.spire.presentation.packages.sprrbd.spr_u2531__u2023_((short[])(recoveredValue249), (com.spire.presentation.packages.sprrlb)(recoveredValue250), (java.io.OutputStream)(recoveredValue241));
         com.spire.presentation.packages.sprsc recoveredValue251 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
         boolean recoveredValue252 = com.spire.presentation.packages.sprzsc.spr_u2553__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue251));
         if ((recoveredValue252 ? 1 : 0) == 0) {
            java.lang.Object recoveredValue253 = null;
            com.spire.presentation.packages.sprfzc recoveredValue255 = new com.spire.presentation.packages.sprfzc();
            com.spire.presentation.packages.sprfzc recoveredValue256 = recoveredValue255;
            com.spire.presentation.packages.sprsc recoveredValue257 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
            com.spire.presentation.packages.sprgbd recoveredValue258 = ((com.spire.presentation.packages.sprsc)(recoveredValue257)).spr_u21C7__uFEFF__u2014_();
            com.spire.presentation.packages.sprgbd recoveredValue259 = recoveredValue258;
            byte[] recoveredValue260 = ((com.spire.presentation.packages.sprgbd)(recoveredValue259)).spr_u00A9_;
            byte[] recoveredValue261 = ((com.spire.presentation.packages.sprgbd)(recoveredValue259)).spr_u00A9_;
            int recoveredValue262 = recoveredValue261.length;
            ((com.spire.presentation.packages.sprlc)(recoveredValue256)).spr_u2449_((byte[])(recoveredValue260), (int)(0), (int)(recoveredValue262));
            byte[] recoveredValue263 = ((com.spire.presentation.packages.sprgbd)(recoveredValue259)).spr_u00AE_;
            byte[] recoveredValue264 = ((com.spire.presentation.packages.sprgbd)(recoveredValue259)).spr_u00AE_;
            int recoveredValue265 = recoveredValue264.length;
            ((com.spire.presentation.packages.sprlc)(recoveredValue256)).spr_u2449_((byte[])(recoveredValue263), (int)(0), (int)(recoveredValue265));
            ((com.spire.presentation.packages.sprwyc)(recoveredValue241)).spr_u2593__uFE34_((com.spire.presentation.packages.sprlc)(recoveredValue256));
            int recoveredValue266 = ((com.spire.presentation.packages.sprlc)(recoveredValue256)).spr_u2522__uFEFF__u2014_();
            byte[] recoveredValue267 = new byte[recoveredValue266];
            byte[] recoveredValue268 = recoveredValue267;
            int recoveredValue269 = ((com.spire.presentation.packages.sprlc)(recoveredValue256)).spr_u257E_((byte[])(recoveredValue267), (int)(0));
            com.spire.presentation.packages.sprzk recoveredValue270 = ((com.spire.presentation.packages.sprouc)(this)).spr_u2031_;
            byte[] recoveredValue271 = ((com.spire.presentation.packages.sprzk)(recoveredValue270)).spr_u2539__uFEFF__u2014_((byte[])(recoveredValue268));
            byte[] recoveredValue272 = recoveredValue271;
            com.spire.presentation.packages.sprpbd recoveredValue274 = new com.spire.presentation.packages.sprpbd((com.spire.presentation.packages.sprzuc)((com.spire.presentation.packages.sprzuc)(recoveredValue253)), (byte[])(recoveredValue272));
            ((com.spire.presentation.packages.sprpbd)(recoveredValue274)).spr_u251C__u2023_((java.io.OutputStream)(recoveredValue241));
            byte[] recoveredValue275 = ((com.spire.presentation.packages.sprwyc)(recoveredValue241)).toByteArray();
            return (byte[])(recoveredValue275);
         } else {
            com.spire.presentation.packages.sprzk recoveredValue276 = ((com.spire.presentation.packages.sprouc)(this)).spr_u2031_;
            com.spire.presentation.packages.sprzuc recoveredValue277 = ((com.spire.presentation.packages.sprzk)(recoveredValue276)).spr_u250A__uFEFF__u2014_();
            com.spire.presentation.packages.sprzuc recoveredValue278 = recoveredValue277;
            if (!(recoveredValue277 != null)) {
               com.spire.presentation.packages.spryad recoveredValue280 = new com.spire.presentation.packages.spryad((short)((short)(80)));
               throw recoveredValue280;
            }
            short recoveredValue281 = ((com.spire.presentation.packages.sprzuc)(recoveredValue278)).spr_u322B__u20E1__uFE34_();
            com.spire.presentation.packages.sprlc recoveredValue282 = com.spire.presentation.packages.sprzsc.spr_u2506__u2023_((short)(recoveredValue281));
            com.spire.presentation.packages.sprlc recoveredValue283 = recoveredValue282;
            com.spire.presentation.packages.sprsc recoveredValue284 = ((com.spire.presentation.packages.sprgtc)(this)).spr_u203C_;
            com.spire.presentation.packages.sprgbd recoveredValue285 = ((com.spire.presentation.packages.sprsc)(recoveredValue284)).spr_u21C7__uFEFF__u2014_();
            com.spire.presentation.packages.sprgbd recoveredValue286 = recoveredValue285;
            byte[] recoveredValue287 = ((com.spire.presentation.packages.sprgbd)(recoveredValue286)).spr_u00A9_;
            byte[] recoveredValue288 = ((com.spire.presentation.packages.sprgbd)(recoveredValue286)).spr_u00A9_;
            int recoveredValue289 = recoveredValue288.length;
            ((com.spire.presentation.packages.sprlc)(recoveredValue283)).spr_u2449_((byte[])(recoveredValue287), (int)(0), (int)(recoveredValue289));
            byte[] recoveredValue290 = ((com.spire.presentation.packages.sprgbd)(recoveredValue286)).spr_u00AE_;
            byte[] recoveredValue291 = ((com.spire.presentation.packages.sprgbd)(recoveredValue286)).spr_u00AE_;
            int recoveredValue292 = recoveredValue291.length;
            ((com.spire.presentation.packages.sprlc)(recoveredValue283)).spr_u2449_((byte[])(recoveredValue290), (int)(0), (int)(recoveredValue292));
            ((com.spire.presentation.packages.sprwyc)(recoveredValue241)).spr_u2593__uFE34_((com.spire.presentation.packages.sprlc)(recoveredValue283));
            int recoveredValue293 = ((com.spire.presentation.packages.sprlc)(recoveredValue283)).spr_u2522__uFEFF__u2014_();
            byte[] recoveredValue294 = new byte[recoveredValue293];
            byte[] recoveredValue295 = recoveredValue294;
            int recoveredValue296 = ((com.spire.presentation.packages.sprlc)(recoveredValue283)).spr_u257E_((byte[])(recoveredValue294), (int)(0));
            com.spire.presentation.packages.sprzk recoveredValue297 = ((com.spire.presentation.packages.sprouc)(this)).spr_u2031_;
            byte[] recoveredValue298 = ((com.spire.presentation.packages.sprzk)(recoveredValue297)).spr_u2539__uFEFF__u2014_((byte[])(recoveredValue295));
            byte[] recoveredValue299 = recoveredValue298;
            com.spire.presentation.packages.sprpbd recoveredValue301 = new com.spire.presentation.packages.sprpbd((com.spire.presentation.packages.sprzuc)(recoveredValue278), (byte[])(recoveredValue299));
            ((com.spire.presentation.packages.sprpbd)(recoveredValue301)).spr_u251C__u2023_((java.io.OutputStream)(recoveredValue241));
            byte[] recoveredValue302 = ((com.spire.presentation.packages.sprwyc)(recoveredValue241)).toByteArray();
            return (byte[])(recoveredValue302);
         }
      }
   }

   @Override
   public void spr_u246B__uFEFF__u2014_/* $VF was: spr⑫﻿— */(sprfrc sprfrc) throws IOException {
      short[] ashort = sprfrc.spr_u2512__uFE3B_/* $VF was: spr┒︻ */();

      int i;
      for (int j = i = 0; j < ashort.length; j = ++i) {
         switch (ashort[i]) {
            case 1:
            case 2:
            case 64:
            default:
               throw new spryad((short)47);
         }
      }
   }
}
