package com.spire.presentation.packages;

public final class sprejfa extends sprshfa {
   private static final int spr_u201D_ = 256;
   private final byte[] spr_u2031_;

   @Override
   public void spr_u250B__u201C__uFEFF__u2014_/* $VF was: spr┋“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1) {
      int k1 = (j + k * this.spr_u2018_ - 1) / 8;
      int l1 = j / 8;
      int i2 = k1 - l1 + 1;

      int j2;
      for (int k3 = j2 = 0; k3 < l; k3 = ++j2) {
         int k2 = i + this.spr_u00A9_ * j2;
         int l2 = j2 * j1 + i1;

         int i3;
         for (int j3 = i3 = 0; j3 < i2; j3 = i3) {
            byte b0 = this.spr_u2031_[abyte[k2 + i3] & 0xFF];
            int l3 = l2 + i3;
            i3++;
            abyte1[l3] = b0;
         }
      }
   }

   


   public sprejfa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprvna arg3, com.spire.presentation.packages.sprkmfa arg4, com.spire.presentation.packages.sprcrfa arg5, int arg6, com.spire.presentation.packages.sprvna arg7, int arg8, com.spire.presentation.packages.sprwaa arg9, int arg10) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg5)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg4), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg4), (int)(arg6));
      if (!(arg3 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue4 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprqtha.spr_u2156__u201C_((java.lang.String)(("'h!u7b\u0004f8b s1"))))));
         throw recoveredValue4;
      }
      if (!(arg7 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue8 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.spridb.spr_u2156__u201C_((java.lang.String)(("zBmSwI\u007fSwHpw\u007fK{SjB"))))));
         throw recoveredValue8;
      }
      byte[] recoveredValue9 = new byte[256];
      this.spr_u2031_ = recoveredValue9;
      int recoveredValue10 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
      double recoveredValue11 = (double)(recoveredValue10);
      double recoveredValue12 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(2.0D), (double)(recoveredValue11));
      int recoveredValue13 = (int)(recoveredValue12);
      int recoveredValue14 = recoveredValue13;
      java.lang.Object recoveredValue15 = null;
      int recoveredValue16 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
      int recoveredValue17 = (8 / recoveredValue16);
      int recoveredValue18 = recoveredValue17;
      int recoveredValue19 = (recoveredValue14 - 1);
      int recoveredValue20 = recoveredValue19;
      int recoveredValue21 = recoveredValue19;
      if (arg8 != 2) {
         int recoveredValue22 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
         com.spire.presentation.packages.sprvna recoveredValue23 = com.spire.presentation.packages.sprejfa.spr_u258D__u2019__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(arg3), (int)(recoveredValue22));
         int[] recoveredValue24 = ((com.spire.presentation.packages.sprvna)(recoveredValue23)).spr_u2557__u2019_();
         int[] recoveredValue25 = recoveredValue24;
         int recoveredValue26 = 0;
         int recoveredValue27 = (int)(recoveredValue26);
         int recoveredValue28 = (int)(0);
         looprecoveredValue29: while (true) {
            if (recoveredValue28 >= 256) {
               return;
            } else {
               int recoveredValue30 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
               int recoveredValue31 = (8 - recoveredValue30);
               int recoveredValue32 = recoveredValue31;
               int recoveredValue33 = 0;
               int recoveredValue34 = 0;
               int recoveredValue35 = (int)(recoveredValue32);
               int recoveredValue36 = (int)(recoveredValue33);
               int recoveredValue37 = (int)(recoveredValue34);
               int recoveredValue38 = (int)(0);
               looprecoveredValue39: while (true) {
                  if (recoveredValue38 >= recoveredValue18) {
                     byte[] recoveredValue40 = ((com.spire.presentation.packages.sprejfa)(this)).spr_u2031_;
                     int recoveredValue41 = recoveredValue27 + (1);
                     recoveredValue40[recoveredValue27] = (byte)(recoveredValue36);
                     int recoveredValue42 = (int)(recoveredValue41);
                     int recoveredValue43 = (int)(recoveredValue41);
                     recoveredValue27 = recoveredValue42;
                     recoveredValue28 = recoveredValue43;
                     continue looprecoveredValue29;
                  } else {
                     int recoveredValue44 = (recoveredValue27 >> recoveredValue35);
                     int recoveredValue45 = (recoveredValue44 & recoveredValue20);
                     int recoveredValue46 = recoveredValue45;
                     int recoveredValue47 = recoveredValue25[recoveredValue46];
                     int recoveredValue48 = ((com.spire.presentation.packages.sprvna)(arg7)).spr_u00A9__u2019_((int)(recoveredValue47));
                     int recoveredValue49 = recoveredValue48;
                     int recoveredValue54;
                     joinrecoveredValue50: {
               if (recoveredValue48 <= recoveredValue21) {
                        recoveredValue54 = (int)(recoveredValue49);
                        break joinrecoveredValue50;
                     } else {
                        int recoveredValue52 = arg10;
                        recoveredValue54 = (int)(recoveredValue52);
                        break joinrecoveredValue50;
                     }
                     }
                     int recoveredValue55 = (recoveredValue36 & 255);
                     int recoveredValue56 = (recoveredValue54 << recoveredValue35);
                     int recoveredValue57 = (recoveredValue56 & 255);
                     int recoveredValue58 = (recoveredValue55 | recoveredValue57);
                     byte recoveredValue59 = (byte)(recoveredValue58);
                     byte recoveredValue60 = recoveredValue59;
                     int recoveredValue61 = recoveredValue37 + (1);
                     int recoveredValue62 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
                     int recoveredValue63 = (recoveredValue35 - recoveredValue62);
                     int recoveredValue64 = recoveredValue63;
                     int recoveredValue65 = (int)(recoveredValue64);
                     int recoveredValue66 = (int)(recoveredValue60);
                     int recoveredValue67 = (int)(recoveredValue61);
                     int recoveredValue68 = (int)(recoveredValue61);
                     recoveredValue35 = recoveredValue65;
                     recoveredValue36 = recoveredValue66;
                     recoveredValue37 = recoveredValue67;
                     recoveredValue38 = recoveredValue68;
                     continue looprecoveredValue39;
                  }
               }
            }
         }
      } else {
         byte[] recoveredValue69 = com.spire.presentation.packages.sprejfa.spr_u2578__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprwaa)(arg9), (com.spire.presentation.packages.sprkmfa)(arg4), (com.spire.presentation.packages.sprkmfa)(arg4), (int)(recoveredValue14), (int)(recoveredValue14));
         byte[] recoveredValue70 = recoveredValue69;
         int recoveredValue71 = 0;
         int recoveredValue72 = (int)(recoveredValue71);
         int recoveredValue73 = (int)(0);
         looprecoveredValue74: while (true) {
            if (recoveredValue73 >= 256) {
               return;
            } else {
               int recoveredValue75 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
               int recoveredValue76 = (8 - recoveredValue75);
               int recoveredValue77 = recoveredValue76;
               int recoveredValue78 = 0;
               int recoveredValue79 = 0;
               int recoveredValue80 = (int)(recoveredValue77);
               int recoveredValue81 = (int)(recoveredValue78);
               int recoveredValue82 = (int)(recoveredValue79);
               int recoveredValue83 = (int)(0);
               looprecoveredValue84: while (true) {
                  if (recoveredValue83 >= recoveredValue18) {
                     byte[] recoveredValue85 = ((com.spire.presentation.packages.sprejfa)(this)).spr_u2031_;
                     int recoveredValue86 = recoveredValue72 + (1);
                     recoveredValue85[recoveredValue72] = (byte)(recoveredValue81);
                     int recoveredValue87 = (int)(recoveredValue86);
                     int recoveredValue88 = (int)(recoveredValue86);
                     recoveredValue72 = recoveredValue87;
                     recoveredValue73 = recoveredValue88;
                     continue looprecoveredValue74;
                  } else {
                     int recoveredValue89 = (recoveredValue72 >> recoveredValue80);
                     int recoveredValue90 = (recoveredValue89 & recoveredValue20);
                     int recoveredValue91 = recoveredValue90;
                     byte recoveredValue92 = recoveredValue70[recoveredValue91];
                     int recoveredValue93 = (recoveredValue92 & 255);
                     int recoveredValue94 = recoveredValue93;
                     int recoveredValue95 = (recoveredValue81 & 255);
                     int recoveredValue96 = (recoveredValue94 << recoveredValue80);
                     int recoveredValue97 = (recoveredValue96 & 255);
                     int recoveredValue98 = (recoveredValue95 | recoveredValue97);
                     byte recoveredValue99 = (byte)(recoveredValue98);
                     byte recoveredValue100 = recoveredValue99;
                     int recoveredValue101 = recoveredValue82 + (1);
                     int recoveredValue102 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
                     int recoveredValue103 = (recoveredValue80 - recoveredValue102);
                     int recoveredValue104 = recoveredValue103;
                     int recoveredValue105 = (int)(recoveredValue104);
                     int recoveredValue106 = (int)(recoveredValue100);
                     int recoveredValue107 = (int)(recoveredValue101);
                     int recoveredValue108 = (int)(recoveredValue101);
                     recoveredValue80 = recoveredValue105;
                     recoveredValue81 = recoveredValue106;
                     recoveredValue82 = recoveredValue107;
                     recoveredValue83 = recoveredValue108;
                     continue looprecoveredValue84;
                  }
               }
            }
         }
      }
   }
}
