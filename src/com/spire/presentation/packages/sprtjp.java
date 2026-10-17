package com.spire.presentation.packages;

@sprtea
public class sprtjp {
   private byte spr_u203C_;
   private int spr_u201D_ = 0;
   private int spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 2;
      int l1 = 5 << 3 ^ 1;
      int i2 = (3 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   @sprtea
   public static byte[] spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(byte[] abyte) {
      sprpdja sprpdja = new sprpdja();

      try {
         sprtjp sprtjp = new sprtjp();

         int i;
         for (int j = i = 0; j < abyte.length; j = ++i) {
            byte[] abyte1;
            if ((abyte1 = sprtjp.spr_u00AC__u251E_/* $VF was: spr¬┞ */(abyte[i])).length > 0) {
               sprpdja.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte1, 0, abyte1.length);
            }
         }

         return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   @sprtea
   public static byte[] spr_u251C__u201D_/* $VF was: spr├” */(byte[] abyte) {
      int[] aint1 = new int[256];
      int l1 = 1;
      int[] aint = aint1;

      int i;
      for (int k = i = 0; k < abyte.length; k = i) {
         int k1 = abyte[i] & 255;
         l1 = aint[abyte[i] & 0xFF] + 1;
         i++;
         aint[k1] = l1;
      }

      byte b1 = (byte)spr_u2524__u2525_/* $VF was: spr┤┥ */(aint);
      sprpdja sprpdja = new sprpdja();

      try {
         sprpdja.spr_u00AE__u2503_/* $VF was: spr®┃ */(b1);
         int j;
         int l = j = 0;

         while (l < abyte.length) {
            byte b0 = 1;

            for (int i1 = j; i1 + (b0 & 255) < abyte.length && abyte[j + (b0 & 255)] == abyte[j] && (b0 & 255) < 255; i1 = j) {
               b0++;
            }

            int j1;
            if ((b0 & 255) > 3) {
               j1 = j;
               sprpdja.spr_u00AE__u2503_/* $VF was: spr®┃ */(b1);
               sprpdja.spr_u00AE__u2503_/* $VF was: spr®┃ */(b0);
               sprpdja.spr_u00AE__u2503_/* $VF was: spr®┃ */(abyte[j]);
            } else {
               b0 = 1;
               sprpdja.spr_u00AE__u2503_/* $VF was: spr®┃ */(abyte[j]);
               if (abyte[j] == b1) {
                  sprpdja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)0);
               }

               j1 = j;
            }

            l = j = j1 + (b0 & 255);
         }

         return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   private static int spr_u2524__u2525_(int[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = arg0[0];
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 1;
      int recoveredValue4 = (int)(recoveredValue0);
      int recoveredValue5 = (int)(recoveredValue2);
      int recoveredValue6 = (int)(recoveredValue3);
      int recoveredValue7 = (int)(1);
      looprecoveredValue8: while (true) {
         int recoveredValue9 = arg0.length;
         if (recoveredValue7 >= recoveredValue9) {
            return (int)(recoveredValue4);
         } else {
            if (recoveredValue5 != 0) {
               int recoveredValue10 = arg0[recoveredValue6];
               if (recoveredValue10 < recoveredValue5) {
                  int recoveredValue11 = recoveredValue6;
                  int recoveredValue12 = arg0[recoveredValue6];
                  int recoveredValue13 = recoveredValue12;
                  int recoveredValue14 = recoveredValue6 + (1);
                  int recoveredValue15 = (int)(recoveredValue11);
                  int recoveredValue16 = (int)(recoveredValue13);
                  int recoveredValue17 = (int)(recoveredValue14);
                  int recoveredValue18 = (int)(recoveredValue14);
                  recoveredValue4 = recoveredValue15;
                  recoveredValue5 = recoveredValue16;
                  recoveredValue6 = recoveredValue17;
                  recoveredValue7 = recoveredValue18;
                  continue looprecoveredValue8;
               } else {
                  int recoveredValue19 = recoveredValue6 + (1);
                  int recoveredValue20 = (int)(recoveredValue4);
                  int recoveredValue21 = (int)(recoveredValue5);
                  int recoveredValue22 = (int)(recoveredValue19);
                  int recoveredValue23 = (int)(recoveredValue19);
                  recoveredValue4 = recoveredValue20;
                  recoveredValue5 = recoveredValue21;
                  recoveredValue6 = recoveredValue22;
                  recoveredValue7 = recoveredValue23;
                  continue looprecoveredValue8;
               }
            } else {
               return (int)(recoveredValue4);
            }
         }
      }
   }

   private byte[] spr_u00AC__u251E_(byte arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprtjp)(this)).spr_u201D_;
      switch (recoveredValue0) {
         case 0: {
         com.spire.presentation.packages.sprtjp recoveredValue1 = (com.spire.presentation.packages.sprtjp)(this);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprtjp recoveredValue3 = (com.spire.presentation.packages.sprtjp)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               ((com.spire.presentation.packages.sprtjp)(this)).spr_u203C_ = arg0;
               ((com.spire.presentation.packages.sprtjp)(recoveredValue1)).spr_u201D_ = 1;
               byte[] recoveredValue4 = com.spire.presentation.packages.sprkpp.spr_u2031_;
               return (byte[])(recoveredValue4);
            }
         }
         }
         case 1: {
         byte recoveredValue5 = ((com.spire.presentation.packages.sprtjp)(this)).spr_u203C_;
         if (arg0 != recoveredValue5) {
            byte[] recoveredValue6 = com.spire.presentation.packages.sprtjp.spr_u2594__u2525_((byte)(arg0), (int)(1));
            return (byte[])(recoveredValue6);
         } else {
            ((com.spire.presentation.packages.sprtjp)(this)).spr_u201D_ = 2;
            byte[] recoveredValue7 = com.spire.presentation.packages.sprkpp.spr_u2031_;
            return (byte[])(recoveredValue7);
         }
         }
         case 2: {
         if (arg0 != 0) {
            int recoveredValue8 = (arg0 & 255);
            ((com.spire.presentation.packages.sprtjp)(this)).spr_u2031_ = recoveredValue8;
            ((com.spire.presentation.packages.sprtjp)(this)).spr_u201D_ = 3;
            byte[] recoveredValue9 = com.spire.presentation.packages.sprkpp.spr_u2031_;
            return (byte[])(recoveredValue9);
         } else {
            ((com.spire.presentation.packages.sprtjp)(this)).spr_u201D_ = 1;
            byte recoveredValue10 = ((com.spire.presentation.packages.sprtjp)(this)).spr_u203C_;
            byte[] recoveredValue11 = com.spire.presentation.packages.sprtjp.spr_u2594__u2525_((byte)(recoveredValue10), (int)(1));
            return (byte[])(recoveredValue11);
         }
         }
         case 3: {
         ((com.spire.presentation.packages.sprtjp)(this)).spr_u201D_ = 1;
         int recoveredValue12 = ((com.spire.presentation.packages.sprtjp)(this)).spr_u2031_;
         byte[] recoveredValue13 = com.spire.presentation.packages.sprtjp.spr_u2594__u2525_((byte)(arg0), (int)(recoveredValue12));
         return (byte[])(recoveredValue13);
         }
         default: {
         byte[] recoveredValue14 = com.spire.presentation.packages.sprkpp.spr_u2031_;
         return (byte[])(recoveredValue14);
         }
      }
   }

   private static byte[] spr_u2594__u2525_(byte arg0, int arg1) {
      byte[] recoveredValue0 = new byte[arg1];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= arg1) {
            return (byte[])(recoveredValue1);
         } else {
            int recoveredValue6 = recoveredValue3 + (1);
            recoveredValue1[recoveredValue3] = arg0;
            int recoveredValue7 = (int)(recoveredValue6);
            int recoveredValue8 = (int)(recoveredValue6);
            recoveredValue3 = recoveredValue7;
            recoveredValue4 = recoveredValue8;
            continue looprecoveredValue5;
         }
      }
   }
}
