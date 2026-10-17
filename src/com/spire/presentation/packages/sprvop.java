package com.spire.presentation.packages;

@sprtea
public abstract class sprvop extends sprhop {
   @sprtea
   public static int spr_u2440__u252A_/* $VF was: spr⑀┪ */(byte[] abyte, int i, byte[][] abyte1) {
      int j = 0;
      int k = 0;
      int l = 0;
      int i1 = 0;

      for (int l1 = j; l1 < i; l1 = ++j) {
         label41: {
            if (abyte[j] == 27) {
               int k1;
               if ((k1 = spr_u224C__u2523_/* $VF was: spr≌┣ */(abyte, i, j, abyte1)) > 0) {
                  k++;
                  j += k1 - 1;
                  break label41;
               }

               l++;
            }
         }

         if (abyte[j] == 14 || abyte[j] == 15) {
            i1++;
         }
      }

      if (k == 0) {
         return 0;
      }

      int j1 = (100 * k - 100 * l) / (k + l);
      if (k + i1 < 5) {
         j1 -= (5 - (k + i1)) * 10;
      }

      if (j1 < 0) {
         j1 = 0;
      }

      return j1;
   }

   private static int spr_u224C__u2523_(byte[] arg0, int arg1, int arg2, byte[][] arg3) {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = arg3.length;
         if (recoveredValue4 >= recoveredValue6) {
            return (int)(recoveredValue2);
         } else {
            byte[] recoveredValue7 = arg3[recoveredValue3];
            byte[] recoveredValue8 = recoveredValue7;
            int recoveredValue9 = (arg1 - arg2);
            int recoveredValue10 = recoveredValue8.length;
            if (recoveredValue9 < recoveredValue10) {
               int recoveredValue11 = recoveredValue3 + (1);
               int recoveredValue12 = 0;
               int recoveredValue13 = (int)(recoveredValue12);
               int recoveredValue14 = (int)(recoveredValue11);
               int recoveredValue15 = (int)(recoveredValue11);
               recoveredValue2 = recoveredValue13;
               recoveredValue3 = recoveredValue14;
               recoveredValue4 = recoveredValue15;
               continue looprecoveredValue5;
            } else {
               int recoveredValue16 = 1;
               int recoveredValue17 = (int)(recoveredValue2);
               int recoveredValue18 = (int)(recoveredValue16);
               int recoveredValue19 = (int)(1);
               looprecoveredValue20: while (true) {
                  int recoveredValue21 = recoveredValue8.length;
                  if (recoveredValue19 >= recoveredValue21) {
                     int recoveredValue22 = recoveredValue3 + (1);
                     int recoveredValue23 = 0;
                     int recoveredValue24 = (int)(recoveredValue23);
                     int recoveredValue25 = (int)(recoveredValue22);
                     int recoveredValue26 = (int)(recoveredValue22);
                     recoveredValue2 = recoveredValue24;
                     recoveredValue3 = recoveredValue25;
                     recoveredValue4 = recoveredValue26;
                     continue looprecoveredValue5;
                  } else {
                     byte recoveredValue27 = recoveredValue8[recoveredValue18];
                     int recoveredValue28 = (arg2 + recoveredValue18);
                     byte recoveredValue29 = arg0[recoveredValue28];
                     if (recoveredValue27 != recoveredValue29) {
                        int recoveredValue30 = 0;
                        int recoveredValue31 = recoveredValue8.length;
                        if (0 != recoveredValue31) {
                           int recoveredValue32 = recoveredValue18 + (1);
                           int recoveredValue33 = (int)(recoveredValue30);
                           int recoveredValue34 = (int)(recoveredValue32);
                           int recoveredValue35 = (int)(recoveredValue32);
                           recoveredValue17 = recoveredValue33;
                           recoveredValue18 = recoveredValue34;
                           recoveredValue19 = recoveredValue35;
                           continue looprecoveredValue20;
                        } else {
                           return (int)(recoveredValue30);
                        }
                     } else {
                        int recoveredValue36 = recoveredValue17 + (1);
                        int recoveredValue37 = recoveredValue8.length;
                        if (recoveredValue36 != recoveredValue37) {
                           int recoveredValue38 = recoveredValue18 + (1);
                           int recoveredValue39 = (int)(recoveredValue36);
                           int recoveredValue40 = (int)(recoveredValue38);
                           int recoveredValue41 = (int)(recoveredValue38);
                           recoveredValue17 = recoveredValue39;
                           recoveredValue18 = recoveredValue40;
                           recoveredValue19 = recoveredValue41;
                           continue looprecoveredValue20;
                        } else {
                           return (int)(recoveredValue36);
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
