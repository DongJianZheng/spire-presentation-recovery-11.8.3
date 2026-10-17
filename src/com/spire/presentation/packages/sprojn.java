package com.spire.presentation.packages;

@sprtea
public class sprojn {
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static sprqyo spr_uFEFF__u2014__u2508_/* $VF was: spr﻿—┈ */(sprvqo sprvqo, String s) {
      sprpdja sprpdja = new sprpdja();
      boolean flag = false /* VF: Semaphore variable */;

      byte[] abyte;
      try {
         flag = true;
         sprvqo.spr_u2512__u250A_/* $VF was: spr┒┊ */(sprpdja);
         abyte = sprmvo.spr_u25A2__u2516_/* $VF was: spr▢┖ */(sprpdja);
         flag = false;
      } finally {
         if (flag) {
            if (sprpdja != null) {
               sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      }

      byte[] abyte1;
      if (sprpdja != null) {
         abyte1 = abyte;
         sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      } else {
         abyte1 = abyte;
      }

      return spr_u00AC__u2508_/* $VF was: spr¬┈ */(abyte1, s);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int k1 = 5 << 4 ^ 2 << 2 ^ 3;
      int l1 = 4 << 4 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   private static com.spire.presentation.packages.sprqyo spr_u00AC__u2508_(byte[] arg0, java.lang.String arg1) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprojn.spr_u2546__u2508_((byte[])(arg0), (java.lang.String)(arg1));
      byte[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprqyo recoveredValue4 = new com.spire.presentation.packages.sprqyo((java.lang.String)(arg1), (java.lang.String)(("application/vnd.ms-package.obfuscated-opentype")));
      com.spire.presentation.packages.sprqyo recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.spreen recoveredValue6 = ((com.spire.presentation.packages.sprqyo)(recoveredValue4)).spr_u25D1__u250D_();
      int recoveredValue7 = recoveredValue1.length;
      ((com.spire.presentation.packages.spreen)(recoveredValue6)).spr_u215F__u00A9_((byte[])(recoveredValue1), (int)(0), (int)(recoveredValue7));
      return (com.spire.presentation.packages.sprqyo)(recoveredValue5);
   }

   private static byte[] spr_u2546__u2508_(byte[] arg0, java.lang.String arg1) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprojn.spr_u2522__u2508_((java.lang.String)(arg1));
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= 32) {
            return (byte[])(arg0);
         } else {
            int recoveredValue6 = recoveredValue1.length;
            int recoveredValue7 = recoveredValue1.length;
            int recoveredValue8 = (recoveredValue3 % recoveredValue7);
            int recoveredValue9 = (recoveredValue6 - recoveredValue8);
            int recoveredValue10 = (recoveredValue9 - 1);
            int recoveredValue11 = recoveredValue10;
            byte recoveredValue12 = arg0[recoveredValue3];
            byte recoveredValue13 = recoveredValue1[recoveredValue11];
            int recoveredValue14 = (recoveredValue12 ^ recoveredValue13);
            byte recoveredValue15 = (byte)(recoveredValue14);
            int recoveredValue16 = recoveredValue3 + (1);
            arg0[recoveredValue3] = recoveredValue15;
            int recoveredValue17 = (int)(recoveredValue16);
            int recoveredValue18 = (int)(recoveredValue16);
            recoveredValue3 = recoveredValue17;
            recoveredValue4 = recoveredValue18;
            continue looprecoveredValue5;
         }
      }
   }

   private static byte[] spr_u2522__u2508_(java.lang.String arg0) {
      java.lang.String recoveredValue0 = com.spire.presentation.packages.sprazia.spr_u246B__u2326__uFEFF__u2014_((java.lang.String)(arg0));
      java.lang.String recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprlzia recoveredValue3 = new com.spire.presentation.packages.sprlzia((java.lang.String)(recoveredValue1));
      byte[] recoveredValue4 = com.spire.presentation.packages.sprkpp.spr_u232C__u252B_((com.spire.presentation.packages.sprlzia)(recoveredValue3));
      return (byte[])(recoveredValue4);
   }
}
