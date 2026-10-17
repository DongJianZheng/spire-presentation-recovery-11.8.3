package com.spire.presentation.packages;

@sprtea
public class sprpvo {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 3;
      int k1 = 4 << 3;
      int l1 = (2 ^ 5) << 3 ^ 1;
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

   @sprtea
   public static sprsuja[] spr_u251E__u250B_/* $VF was: spr┞┋ */(sprgdp sprgdp) {
      float f = sprgdp.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u2580__u2509_/* $VF was: spr▀┉ */();
      float f1 = sprgdp.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u2109__u2513_/* $VF was: spr℉┓ */();
      float f2;
      float f3 = f2 = (sprgdp.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u2518__u250A_/* $VF was: spr┘┊ */() - sprgdp.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u250E__u250A_/* $VF was: spr┎┊ */()) / 2.0F;
      sprsuja[] asprsuja1 = new sprsuja[2];
      boolean flag = true;
      boolean flag1 = false;
      asprsuja1[0] = new sprsuja(f, f2);
      asprsuja1[1] = new sprsuja(f1, f3);
      sprsuja[] asprsuja = asprsuja1;
      switch (sprgdp.spr_u2013__u250B_/* $VF was: spr–┋ */()) {
         case 0:
         case 1:
         case 2:
         case 3:
         default:
            return asprsuja;
      }
   }

      public static com.spire.presentation.packages.sprdsp spr_u2158__u2515_(com.spire.presentation.packages.sprdsp arg0, com.spire.presentation.packages.sprdsp arg1) {
      com.spire.presentation.packages.sprdsp recoveredValue1 = new com.spire.presentation.packages.sprdsp();
      com.spire.presentation.packages.sprdsp recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = ((com.spire.presentation.packages.sprdsp)(arg0)).spr_u2593__u00AC_();
         if (recoveredValue5 >= recoveredValue7) {
            int recoveredValue8 = 0;
            int recoveredValue9 = (int)(recoveredValue8);
            int recoveredValue10 = (int)(0);
            looprecoveredValue11: while (true) {
               int recoveredValue12 = ((com.spire.presentation.packages.sprdsp)(arg1)).spr_u2593__u00AC_();
               if (recoveredValue10 >= recoveredValue12) {
                  return (com.spire.presentation.packages.sprdsp)(recoveredValue2);
               } else {
                  int recoveredValue13 = ((com.spire.presentation.packages.sprdsp)(arg1)).spr_u2153__u2326_((int)(recoveredValue9));
                  int recoveredValue14 = recoveredValue13;
                  java.lang.Object recoveredValue15 = ((com.spire.presentation.packages.sprdsp)(arg1)).spr_u253C__u250D_((int)(recoveredValue9));
                  java.lang.Integer recoveredValue16 = (java.lang.Integer)((java.lang.Object)(recoveredValue15));
                  int recoveredValue17 = ((java.lang.Integer)(recoveredValue16)).intValue();
                  int recoveredValue18 = recoveredValue17;
                  boolean recoveredValue19 = ((com.spire.presentation.packages.sprdsp)(recoveredValue2)).spr_u252B__u2529_((int)(recoveredValue18));
                  joinrecoveredValue20: {
            if ((recoveredValue19 ? 1 : 0) != 0) {
                     
                     break joinrecoveredValue20;
                  } else {
                     java.lang.Integer recoveredValue22 = java.lang.Integer.valueOf((int)(recoveredValue14));
                     ((com.spire.presentation.packages.sprdsp)(recoveredValue2)).spr_u222B__u2514_((int)(recoveredValue18), (java.lang.Object)(recoveredValue22));
                     
                     break joinrecoveredValue20;
                  }
                  }
                  int recoveredValue24 = recoveredValue9 + (1);
                  int recoveredValue25 = (int)(recoveredValue24);
                  int recoveredValue26 = (int)(recoveredValue24);
                  recoveredValue9 = recoveredValue25;
                  recoveredValue10 = recoveredValue26;
                  continue looprecoveredValue11;
               }
            }
         } else {
            int recoveredValue27 = ((com.spire.presentation.packages.sprdsp)(arg0)).spr_u2153__u2326_((int)(recoveredValue4));
            int recoveredValue28 = recoveredValue27;
            java.lang.Object recoveredValue29 = ((com.spire.presentation.packages.sprdsp)(arg0)).spr_u253C__u250D_((int)(recoveredValue4));
            java.lang.Integer recoveredValue30 = (java.lang.Integer)((java.lang.Object)(recoveredValue29));
            int recoveredValue31 = ((java.lang.Integer)(recoveredValue30)).intValue();
            int recoveredValue32 = recoveredValue31;
            boolean recoveredValue33 = ((com.spire.presentation.packages.sprdsp)(recoveredValue2)).spr_u252B__u2529_((int)(recoveredValue32));
            joinrecoveredValue34: {
      if ((recoveredValue33 ? 1 : 0) != 0) {
               
               break joinrecoveredValue34;
            } else {
               java.lang.Integer recoveredValue36 = java.lang.Integer.valueOf((int)(recoveredValue28));
               ((com.spire.presentation.packages.sprdsp)(recoveredValue2)).spr_u222B__u2514_((int)(recoveredValue32), (java.lang.Object)(recoveredValue36));
               
               break joinrecoveredValue34;
            }
            }
            int recoveredValue38 = recoveredValue4 + (1);
            int recoveredValue39 = (int)(recoveredValue38);
            int recoveredValue40 = (int)(recoveredValue38);
            recoveredValue4 = recoveredValue39;
            recoveredValue5 = recoveredValue40;
            continue looprecoveredValue6;
         }
      }
   }

}
