package com.spire.presentation.packages;

public class sprwkg {
   public static byte[] spr_u2586__u2328_/* $VF was: spr▆⌨ */(spraog spraog, sprvpg sprvpg) {
      byte[] abyte1 = new byte[sprvpg.spr_u258D__u2247_/* $VF was: spr▍≇ */() - 32];
      boolean flag = true;
      byte[] abyte = abyte1;

      int i;
      for (int j = i = 0; j < sprvpg.spr_u2593__u2247_/* $VF was: spr▓≇ */(); j = i) {
         System.arraycopy(spraog.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i).spr_u2594__u2328_/* $VF was: spr▔⌨ */(), 0, abyte, i++ * 320, 320);
      }

      return abyte;
   }

   public static byte[] spr_u258F__u2328_/* $VF was: spr▏⌨ */(byte[] abyte, sprfpg sprfpg, spraog spraog, sprvpg sprvpg) {
      int l = 0;
      byte[] abyte2 = new byte[sprvpg.spr_u2328__u2328_/* $VF was: spr⌨⌨ */()];
      byte b0 = 1;
      byte[] abyte1 = abyte2;
      l += 32;
      System.arraycopy(abyte, 0, abyte1, 0, 32);

      int i;
      for (int i1 = i = 0; i1 < sprvpg.spr_u253A__u2247_/* $VF was: spr┺≇ */(); i1 = i) {
         abyte2 = sprfpg.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i).spr_u257E__u2328_/* $VF was: spr╾⌨ */();
         int l2 = l + i * sprvpg.spr_u25A7__u2247_/* $VF was: spr▧≇ */();
         i++;
         System.arraycopy(abyte2, 0, abyte1, l2, sprvpg.spr_u25A7__u2247_/* $VF was: spr▧≇ */());
      }

      l += sprvpg.spr_u253A__u2247_/* $VF was: spr┺≇ */() * sprvpg.spr_u25A7__u2247_/* $VF was: spr▧≇ */();

      for (int j1 = i = 0; j1 < sprvpg.spr_u224B__u2328_/* $VF was: spr≋⌨ */() + sprvpg.spr_u2593__u2247_/* $VF was: spr▓≇ */(); j1 = i) {
         int k2 = l + i;
         i++;
         abyte1[k2] = 0;
      }

      int k = 0;

      for (int k1 = i = 0; k1 < sprvpg.spr_u2593__u2247_/* $VF was: spr▓≇ */(); k1 = i) {
         int j;
         for (int l1 = j = 0; l1 < 256; l1 = ++j) {
            if (spraog.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i).spr_u2514__u2328_/* $VF was: spr└⌨ */(j) != 0) {
               int i2 = l + k;
               b0 = (byte)j;
               k++;
               abyte1[i2] = b0;
            }
         }

         int j2 = l + sprvpg.spr_u224B__u2328_/* $VF was: spr≋⌨ */() + i;
         b0 = (byte)k;
         i++;
         abyte1[j2] = b0;
      }

      return abyte1;
   }

      public static byte[][] spr_u00AE__u2328_(byte[] arg0, byte[] arg1, byte[] arg2, com.spire.presentation.packages.spraog arg3, com.spire.presentation.packages.sprfpg arg4, com.spire.presentation.packages.spraog arg5, com.spire.presentation.packages.sprvpg arg6) {
      byte[][] recoveredValue0 = new byte[6][];
      byte[][] recoveredValue1 = recoveredValue0;
      ((java.lang.Object[])(recoveredValue1))[0] = arg0;
      ((java.lang.Object[])(recoveredValue1))[1] = arg2;
      ((java.lang.Object[])(recoveredValue1))[2] = arg1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprvpg)(arg6)).spr_u253A__u2247_();
      int recoveredValue3 = ((com.spire.presentation.packages.sprvpg)(arg6)).spr_u250C__u2328_();
      int recoveredValue4 = (recoveredValue2 * recoveredValue3);
      byte[] recoveredValue5 = new byte[recoveredValue4];
      ((java.lang.Object[])(recoveredValue1))[3] = recoveredValue5;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         int recoveredValue10 = ((com.spire.presentation.packages.sprvpg)(arg6)).spr_u253A__u2247_();
         if (recoveredValue8 >= recoveredValue10) {
            int recoveredValue11 = ((com.spire.presentation.packages.sprvpg)(arg6)).spr_u2593__u2247_();
            int recoveredValue12 = ((com.spire.presentation.packages.sprvpg)(arg6)).spr_u250C__u2328_();
            int recoveredValue13 = (recoveredValue11 * recoveredValue12);
            byte[] recoveredValue14 = new byte[recoveredValue13];
            ((java.lang.Object[])(recoveredValue1))[4] = recoveredValue14;
            int recoveredValue15 = 0;
            int recoveredValue16 = (int)(recoveredValue15);
            int recoveredValue17 = (int)(0);
            looprecoveredValue18: while (true) {
               int recoveredValue19 = ((com.spire.presentation.packages.sprvpg)(arg6)).spr_u2593__u2247_();
               if (recoveredValue17 >= recoveredValue19) {
                  int recoveredValue20 = ((com.spire.presentation.packages.sprvpg)(arg6)).spr_u2593__u2247_();
                  int recoveredValue21 = (recoveredValue20 * 416);
                  byte[] recoveredValue22 = new byte[recoveredValue21];
                  ((java.lang.Object[])(recoveredValue1))[5] = recoveredValue22;
                  int recoveredValue23 = 0;
                  int recoveredValue24 = (int)(recoveredValue23);
                  int recoveredValue25 = (int)(0);
                  looprecoveredValue26: while (true) {
                     int recoveredValue27 = ((com.spire.presentation.packages.sprvpg)(arg6)).spr_u2593__u2247_();
                     if (recoveredValue25 >= recoveredValue27) {
                        return (byte[][])(recoveredValue1);
                     } else {
                        com.spire.presentation.packages.sprcjg recoveredValue28 = ((com.spire.presentation.packages.spraog)(arg3)).spr_u215A__u2247_((int)(recoveredValue24));
                        byte[] recoveredValue29 = recoveredValue1[5];
                        int recoveredValue30 = recoveredValue24 + (1);
                        int recoveredValue31 = (recoveredValue24 * 416);
                        byte[] recoveredValue32 = ((com.spire.presentation.packages.sprcjg)(recoveredValue28)).spr_u250E__u2328_((byte[])(recoveredValue29), (int)(recoveredValue31));
                        int recoveredValue33 = (int)(recoveredValue30);
                        int recoveredValue34 = (int)(recoveredValue30);
                        recoveredValue24 = recoveredValue33;
                        recoveredValue25 = recoveredValue34;
                        continue looprecoveredValue26;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprcjg recoveredValue35 = ((com.spire.presentation.packages.spraog)(arg5)).spr_u215A__u2247_((int)(recoveredValue16));
                  byte[] recoveredValue36 = recoveredValue1[4];
                  int recoveredValue37 = recoveredValue16 + (1);
                  int recoveredValue38 = ((com.spire.presentation.packages.sprvpg)(arg6)).spr_u250C__u2328_();
                  int recoveredValue39 = (recoveredValue16 * recoveredValue38);
                  byte[] recoveredValue40 = ((com.spire.presentation.packages.sprcjg)(recoveredValue35)).spr_u2595__u2247_((byte[])(recoveredValue36), (int)(recoveredValue39));
                  int recoveredValue41 = (int)(recoveredValue37);
                  int recoveredValue42 = (int)(recoveredValue37);
                  recoveredValue16 = recoveredValue41;
                  recoveredValue17 = recoveredValue42;
                  continue looprecoveredValue18;
               }
            }
         } else {
            com.spire.presentation.packages.sprcjg recoveredValue43 = ((com.spire.presentation.packages.sprfpg)(arg4)).spr_u215A__u2247_((int)(recoveredValue7));
            byte[] recoveredValue44 = recoveredValue1[3];
            int recoveredValue45 = recoveredValue7 + (1);
            int recoveredValue46 = ((com.spire.presentation.packages.sprvpg)(arg6)).spr_u250C__u2328_();
            int recoveredValue47 = (recoveredValue7 * recoveredValue46);
            byte[] recoveredValue48 = ((com.spire.presentation.packages.sprcjg)(recoveredValue43)).spr_u2595__u2247_((byte[])(recoveredValue44), (int)(recoveredValue47));
            int recoveredValue49 = (int)(recoveredValue45);
            int recoveredValue50 = (int)(recoveredValue45);
            recoveredValue7 = recoveredValue49;
            recoveredValue8 = recoveredValue50;
            continue looprecoveredValue9;
         }
      }
   }


   public static spraog spr_u2532__u2328_/* $VF was: spr┲⌨ */(spraog spraog, byte[] abyte, sprvpg sprvpg) {
      int i;
      for (int j = i = 0; j < sprvpg.spr_u2593__u2247_/* $VF was: spr▓≇ */(); j = i) {
         sprcjg sprcjg = spraog.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i);
         int k = i * 320;
         int l = (i + 1) * 320;
         i++;
         sprcjg.spr_u2581__u2328_/* $VF was: spr▁⌨ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, k, 32 + l));
      }

      return spraog;
   }

      public static void spr_u2243__u2328_(com.spire.presentation.packages.spraog arg0, com.spire.presentation.packages.sprfpg arg1, com.spire.presentation.packages.spraog arg2, byte[] arg3, byte[] arg4, byte[] arg5, com.spire.presentation.packages.sprvpg arg6) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprvpg)(arg6)).spr_u253A__u2247_();
         if (recoveredValue2 >= recoveredValue4) {
            int recoveredValue5 = 0;
            int recoveredValue6 = (int)(recoveredValue5);
            int recoveredValue7 = (int)(0);
            looprecoveredValue8: while (true) {
               int recoveredValue9 = ((com.spire.presentation.packages.sprvpg)(arg6)).spr_u2593__u2247_();
               if (recoveredValue7 >= recoveredValue9) {
                  int recoveredValue10 = 0;
                  int recoveredValue11 = (int)(recoveredValue10);
                  int recoveredValue12 = (int)(0);
                  looprecoveredValue13: while (true) {
                     int recoveredValue14 = ((com.spire.presentation.packages.sprvpg)(arg6)).spr_u2593__u2247_();
                     if (recoveredValue12 >= recoveredValue14) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprcjg recoveredValue15 = ((com.spire.presentation.packages.spraog)(arg0)).spr_u215A__u2247_((int)(recoveredValue11));
                        int recoveredValue16 = recoveredValue11 + (1);
                        int recoveredValue17 = (recoveredValue11 * 416);
                        ((com.spire.presentation.packages.sprcjg)(recoveredValue15)).spr_u2019__u2328_((byte[])(arg3), (int)(recoveredValue17));
                        int recoveredValue18 = (int)(recoveredValue16);
                        int recoveredValue19 = (int)(recoveredValue16);
                        recoveredValue11 = recoveredValue18;
                        recoveredValue12 = recoveredValue19;
                        continue looprecoveredValue13;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprcjg recoveredValue20 = ((com.spire.presentation.packages.spraog)(arg2)).spr_u215A__u2247_((int)(recoveredValue6));
                  int recoveredValue21 = recoveredValue6 + (1);
                  int recoveredValue22 = ((com.spire.presentation.packages.sprvpg)(arg6)).spr_u250C__u2328_();
                  int recoveredValue23 = (recoveredValue6 * recoveredValue22);
                  ((com.spire.presentation.packages.sprcjg)(recoveredValue20)).spr_u322F__u20E0__u2247_((byte[])(arg5), (int)(recoveredValue23));
                  int recoveredValue24 = (int)(recoveredValue21);
                  int recoveredValue25 = (int)(recoveredValue21);
                  recoveredValue6 = recoveredValue24;
                  recoveredValue7 = recoveredValue25;
                  continue looprecoveredValue8;
               }
            }
         } else {
            com.spire.presentation.packages.sprcjg recoveredValue26 = ((com.spire.presentation.packages.sprfpg)(arg1)).spr_u215A__u2247_((int)(recoveredValue1));
            int recoveredValue27 = recoveredValue1 + (1);
            int recoveredValue28 = ((com.spire.presentation.packages.sprvpg)(arg6)).spr_u250C__u2328_();
            int recoveredValue29 = (recoveredValue1 * recoveredValue28);
            ((com.spire.presentation.packages.sprcjg)(recoveredValue26)).spr_u322F__u20E0__u2247_((byte[])(arg4), (int)(recoveredValue29));
            int recoveredValue30 = (int)(recoveredValue27);
            int recoveredValue31 = (int)(recoveredValue27);
            recoveredValue1 = recoveredValue30;
            recoveredValue2 = recoveredValue31;
            continue looprecoveredValue3;
         }
      }
   }


   public static boolean spr_u257D__u2328_/* $VF was: spr╽⌨ */(sprfpg sprfpg, spraog spraog, byte[] abyte, sprvpg sprvpg) {
      int k = 32;

      int i;
      for (int j2 = i = 0; j2 < sprvpg.spr_u253A__u2247_/* $VF was: spr┺≇ */(); j2 = i) {
         sprcjg sprcjgx = sprfpg.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i);
         int k2 = k + i * sprvpg.spr_u25A7__u2247_/* $VF was: spr▧≇ */();
         int l2 = (i + 1) * sprvpg.spr_u25A7__u2247_/* $VF was: spr▧≇ */();
         i++;
         sprcjgx.spr_u21C6__u2328_/* $VF was: spr⇆⌨ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, k2, k + l2));
      }

      k += sprvpg.spr_u253A__u2247_/* $VF was: spr┺≇ */() * sprvpg.spr_u25A7__u2247_/* $VF was: spr▧≇ */();
      byte b0 = 0;

      for (int i1 = i = 0; i1 < sprvpg.spr_u2593__u2247_/* $VF was: spr▓≇ */(); i1 = i) {
         int j;
         for (int j1 = j = 0; j1 < 256; j1 = j) {
            spraog.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i).spr_u2013__u2328_/* $VF was: spr–⌨ */(j++, 0);
         }

         if ((abyte[k + sprvpg.spr_u224B__u2328_/* $VF was: spr≋⌨ */() + i] & 255) < b0
            || (abyte[k + sprvpg.spr_u224B__u2328_/* $VF was: spr≋⌨ */() + i] & 255) > sprvpg.spr_u224B__u2328_/* $VF was: spr≋⌨ */()) {
            return false;
         }

         for (int k1 = j = b0; k1 < (abyte[k + sprvpg.spr_u224B__u2328_/* $VF was: spr≋⌨ */() + i] & 255); k1 = j) {
            if (j > b0 && (abyte[k + j] & 255) <= (abyte[k + j - 1] & 255)) {
               return false;
            }

            sprcjg sprcjg = spraog.spr_u215A__u2247_/* $VF was: spr⅚≇ */(i);
            byte b1 = abyte[k + j];
            j++;
            sprcjg.spr_u2013__u2328_/* $VF was: spr–⌨ */(b1 & 255, 1);
         }

         int i2 = k + sprvpg.spr_u224B__u2328_/* $VF was: spr≋⌨ */() + i;
         i++;
         b0 = abyte[i2];
      }

      int l;
      for (int l1 = l = b0; l1 < sprvpg.spr_u224B__u2328_/* $VF was: spr≋⌨ */(); l1 = ++l) {
         if ((abyte[k + l] & 255) != 0) {
            return false;
         }
      }

      return true;
   }
}
