package com.spire.presentation.packages;

public class sprudg {
   public static int spr_u2545__u2242_/* $VF was: spr╅≂ */(int i) {
      return i == 0 ? 0 : 32 - spr_u2511__u2242_/* $VF was: spr┑≂ */(i - 1);
   }

   public static void spr_u2541__u2243_(byte[] arg0, int arg1, byte arg2) {
      int recoveredValue0 = (arg1 >>> 3);
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (arg1 & 7);
      int recoveredValue3 = (recoveredValue2 ^ 7);
      int recoveredValue4 = recoveredValue3;
      byte recoveredValue5 = arg0[recoveredValue1];
      byte recoveredValue6 = recoveredValue5;
      int recoveredValue7 = (1 << recoveredValue4);
      int recoveredValue8 = (recoveredValue7 ^ -1);
      int recoveredValue9 = (recoveredValue5 & recoveredValue8);
      int recoveredValue10 = recoveredValue9;
      int recoveredValue11 = (arg2 << recoveredValue4);
      int recoveredValue12 = (recoveredValue9 | recoveredValue11);
      int recoveredValue13 = recoveredValue12;
      byte recoveredValue14 = (byte)(recoveredValue13);
      arg0[recoveredValue1] = recoveredValue14;
      return;
   }

   public static byte spr_u253A__u2243_/* $VF was: spr┺≃ */(byte[] abyte, int i) {
      int j = i >>> 2;
      int k = i << 1 & 6 ^ 6;
      int l;
      return (byte)(((l = abyte[j] >>> k) & 1) << 1 | (l & 2) >> 1);
   }

   public static int spr_u25D0__u2242_/* $VF was: spr◐≂ */(int[] aint, int i) {
      return spr_u2592__u2042_/* $VF was: spr▒⁂ */(aint, i);
   }

   public static int spr_u2531__u2242_/* $VF was: spr┱≂ */(int i) {
      return i == 0 ? 0 : (i - 1) / 8 + 1;
   }

   public static void spr_uFE34__u2243_/* $VF was: spr︴≃ */(int[] aint, int i, int j) {
      int k = i >>> 5;
      int l = i & 31 ^ 7;
      int i1;
      i1 = (i1 = aint[k]) & ~(1 << l) | j << l;
      aint[k] = i1;
   }

   public static int spr_u253B__u2243_/* $VF was: spr┻≃ */(int i) {
      return spruaf.spr_u2551__u2021_/* $VF was: spr║‡ */(i) & 1;
   }

   public static int spr_u2046__u2243_/* $VF was: spr⁆≃ */(int i) {
      return spruaf.spr_u2551__u2021_/* $VF was: spr║‡ */(i & 65535) & 1;
   }

   public static int spr_u2592__u2042_/* $VF was: spr▒⁂ */(int[] aint, int i) {
      int j = i >>> 5;
      int k = i & 31 ^ 7;
      return aint[j] >>> k & 1;
   }

   public static int spr_u2539__u2242_/* $VF was: spr┹≂ */(int i, int j) {
      int k = j ^ 7;
      return i >>> k & 1;
   }

   public static int spr_u2581__u2242_/* $VF was: spr▁≂ */(byte[] abyte, int i) {
      byte b0 = abyte[0];

      int j;
      for (int k = j = 1; k < i; k = j) {
         byte b1 = abyte[j];
         j++;
         b0 ^= b1;
      }

      return spruaf.spr_u2551__u2021_/* $VF was: spr║‡ */(b0 & 0xFF) & 1;
   }

   public static void spr_u2534__u2242_/* $VF was: spr┴≂ */(int[] aint, int i) {
      if ((i & 31) != 0) {
         aint[i >>> 5] = aint[i >>> 5] & spr_u2339__u2243_/* $VF was: spr⌹≃ */(i);
      }
   }

   public static void spr_u2446__u2243_/* $VF was: spr⑆≃ */(int[] aint, int i, int j) {
      spr_uFE34__u2243_/* $VF was: spr︴≃ */(aint, i, j);
   }

   public static int spr_u233B__u2243_/* $VF was: spr⌻≃ */(int i, int j, int k) {
      int l = j ^ 7;
      int i1;
      return (i1 = i & ~(1 << l)) | k << l;
   }

   public static int spr_u2339__u2243_/* $VF was: spr⌹≃ */(int i) {
      int j = i & -8;
      int k = ~(-1 << j);
      int l;
      if ((l = i & 7) != 0) {
         k ^= (65280 >>> l & 0xFF) << j;
      }

      return k;
   }

   public static byte spr_u215F__u2021_/* $VF was: spr⅟‡ */(byte[] abyte, int i) {
      int j = i >>> 3;
      int k = i & 7 ^ 7;
      return (byte)(abyte[j] >>> k & 1);
   }

   private static int spr_u2511__u2242_(int arg0) {
      if (arg0 != 0) {
         int recoveredValue0 = 1;
         int recoveredValue1 = (arg0 >>> 16);
         if (recoveredValue1 != 0) {
            int recoveredValue2 = (arg0 >>> 24);
            if (recoveredValue2 != 0) {
               int recoveredValue3 = (arg0 >>> 28);
               if (recoveredValue3 != 0) {
                  int recoveredValue4 = (arg0 >>> 30);
                  if (recoveredValue4 != 0) {
                     int recoveredValue5 = (arg0 >>> 31);
                     int recoveredValue6 = (recoveredValue0 - recoveredValue5);
                     int recoveredValue7 = recoveredValue6;
                     return (int)(recoveredValue6);
                  } else {
                     int recoveredValue8 = (recoveredValue0 + 2);
                     int recoveredValue9 = recoveredValue8;
                     int recoveredValue10 = (arg0 << 2);
                     int recoveredValue11 = recoveredValue10;
                     int recoveredValue12 = (recoveredValue11 >>> 31);
                     int recoveredValue13 = (recoveredValue9 - recoveredValue12);
                     int recoveredValue14 = recoveredValue13;
                     return (int)(recoveredValue13);
                  }
               } else {
                  int recoveredValue15 = (recoveredValue0 + 4);
                  int recoveredValue16 = recoveredValue15;
                  int recoveredValue17 = (arg0 << 4);
                  int recoveredValue18 = recoveredValue17;
                  int recoveredValue19 = (recoveredValue18 >>> 30);
                  if (recoveredValue19 != 0) {
                     int recoveredValue20 = (recoveredValue18 >>> 31);
                     int recoveredValue21 = (recoveredValue16 - recoveredValue20);
                     int recoveredValue22 = recoveredValue21;
                     return (int)(recoveredValue21);
                  } else {
                     int recoveredValue23 = (recoveredValue16 + 2);
                     int recoveredValue24 = recoveredValue23;
                     int recoveredValue25 = (recoveredValue18 << 2);
                     int recoveredValue26 = recoveredValue25;
                     int recoveredValue27 = (recoveredValue26 >>> 31);
                     int recoveredValue28 = (recoveredValue24 - recoveredValue27);
                     int recoveredValue29 = recoveredValue28;
                     return (int)(recoveredValue28);
                  }
               }
            } else {
               int recoveredValue30 = (recoveredValue0 + 8);
               int recoveredValue31 = recoveredValue30;
               int recoveredValue32 = (arg0 << 8);
               int recoveredValue33 = recoveredValue32;
               int recoveredValue34 = (recoveredValue33 >>> 28);
               if (recoveredValue34 != 0) {
                  int recoveredValue35 = (recoveredValue33 >>> 30);
                  if (recoveredValue35 != 0) {
                     int recoveredValue36 = (recoveredValue33 >>> 31);
                     int recoveredValue37 = (recoveredValue31 - recoveredValue36);
                     int recoveredValue38 = recoveredValue37;
                     return (int)(recoveredValue37);
                  } else {
                     int recoveredValue39 = (recoveredValue31 + 2);
                     int recoveredValue40 = recoveredValue39;
                     int recoveredValue41 = (recoveredValue33 << 2);
                     int recoveredValue42 = recoveredValue41;
                     int recoveredValue43 = (recoveredValue42 >>> 31);
                     int recoveredValue44 = (recoveredValue40 - recoveredValue43);
                     int recoveredValue45 = recoveredValue44;
                     return (int)(recoveredValue44);
                  }
               } else {
                  int recoveredValue46 = (recoveredValue31 + 4);
                  int recoveredValue47 = recoveredValue46;
                  int recoveredValue48 = (recoveredValue33 << 4);
                  int recoveredValue49 = recoveredValue48;
                  int recoveredValue50 = (recoveredValue49 >>> 30);
                  if (recoveredValue50 != 0) {
                     int recoveredValue51 = (recoveredValue49 >>> 31);
                     int recoveredValue52 = (recoveredValue47 - recoveredValue51);
                     int recoveredValue53 = recoveredValue52;
                     return (int)(recoveredValue52);
                  } else {
                     int recoveredValue54 = (recoveredValue47 + 2);
                     int recoveredValue55 = recoveredValue54;
                     int recoveredValue56 = (recoveredValue49 << 2);
                     int recoveredValue57 = recoveredValue56;
                     int recoveredValue58 = (recoveredValue57 >>> 31);
                     int recoveredValue59 = (recoveredValue55 - recoveredValue58);
                     int recoveredValue60 = recoveredValue59;
                     return (int)(recoveredValue59);
                  }
               }
            }
         } else {
            int recoveredValue61 = (recoveredValue0 + 16);
            int recoveredValue62 = recoveredValue61;
            int recoveredValue63 = (arg0 << 16);
            int recoveredValue64 = recoveredValue63;
            int recoveredValue65 = (recoveredValue64 >>> 24);
            if (recoveredValue65 != 0) {
               int recoveredValue66 = (recoveredValue64 >>> 28);
               if (recoveredValue66 != 0) {
                  int recoveredValue67 = (recoveredValue64 >>> 30);
                  if (recoveredValue67 != 0) {
                     int recoveredValue68 = (recoveredValue64 >>> 31);
                     int recoveredValue69 = (recoveredValue62 - recoveredValue68);
                     int recoveredValue70 = recoveredValue69;
                     return (int)(recoveredValue69);
                  } else {
                     int recoveredValue71 = (recoveredValue62 + 2);
                     int recoveredValue72 = recoveredValue71;
                     int recoveredValue73 = (recoveredValue64 << 2);
                     int recoveredValue74 = recoveredValue73;
                     int recoveredValue75 = (recoveredValue74 >>> 31);
                     int recoveredValue76 = (recoveredValue72 - recoveredValue75);
                     int recoveredValue77 = recoveredValue76;
                     return (int)(recoveredValue76);
                  }
               } else {
                  int recoveredValue78 = (recoveredValue62 + 4);
                  int recoveredValue79 = recoveredValue78;
                  int recoveredValue80 = (recoveredValue64 << 4);
                  int recoveredValue81 = recoveredValue80;
                  int recoveredValue82 = (recoveredValue81 >>> 30);
                  if (recoveredValue82 != 0) {
                     int recoveredValue83 = (recoveredValue81 >>> 31);
                     int recoveredValue84 = (recoveredValue79 - recoveredValue83);
                     int recoveredValue85 = recoveredValue84;
                     return (int)(recoveredValue84);
                  } else {
                     int recoveredValue86 = (recoveredValue79 + 2);
                     int recoveredValue87 = recoveredValue86;
                     int recoveredValue88 = (recoveredValue81 << 2);
                     int recoveredValue89 = recoveredValue88;
                     int recoveredValue90 = (recoveredValue89 >>> 31);
                     int recoveredValue91 = (recoveredValue87 - recoveredValue90);
                     int recoveredValue92 = recoveredValue91;
                     return (int)(recoveredValue91);
                  }
               }
            } else {
               int recoveredValue93 = (recoveredValue62 + 8);
               int recoveredValue94 = recoveredValue93;
               int recoveredValue95 = (recoveredValue64 << 8);
               int recoveredValue96 = recoveredValue95;
               int recoveredValue97 = (recoveredValue96 >>> 28);
               if (recoveredValue97 != 0) {
                  int recoveredValue98 = (recoveredValue96 >>> 30);
                  if (recoveredValue98 != 0) {
                     int recoveredValue99 = (recoveredValue96 >>> 31);
                     int recoveredValue100 = (recoveredValue94 - recoveredValue99);
                     int recoveredValue101 = recoveredValue100;
                     return (int)(recoveredValue100);
                  } else {
                     int recoveredValue102 = (recoveredValue94 + 2);
                     int recoveredValue103 = recoveredValue102;
                     int recoveredValue104 = (recoveredValue96 << 2);
                     int recoveredValue105 = recoveredValue104;
                     int recoveredValue106 = (recoveredValue105 >>> 31);
                     int recoveredValue107 = (recoveredValue103 - recoveredValue106);
                     int recoveredValue108 = recoveredValue107;
                     return (int)(recoveredValue107);
                  }
               } else {
                  int recoveredValue109 = (recoveredValue94 + 4);
                  int recoveredValue110 = recoveredValue109;
                  int recoveredValue111 = (recoveredValue96 << 4);
                  int recoveredValue112 = recoveredValue111;
                  int recoveredValue113 = (recoveredValue112 >>> 30);
                  if (recoveredValue113 != 0) {
                     int recoveredValue114 = (recoveredValue112 >>> 31);
                     int recoveredValue115 = (recoveredValue110 - recoveredValue114);
                     int recoveredValue116 = recoveredValue115;
                     return (int)(recoveredValue115);
                  } else {
                     int recoveredValue117 = (recoveredValue110 + 2);
                     int recoveredValue118 = recoveredValue117;
                     int recoveredValue119 = (recoveredValue112 << 2);
                     int recoveredValue120 = recoveredValue119;
                     int recoveredValue121 = (recoveredValue120 >>> 31);
                     int recoveredValue122 = (recoveredValue118 - recoveredValue121);
                     int recoveredValue123 = recoveredValue122;
                     return (int)(recoveredValue122);
                  }
               }
            }
         }
      } else {
         return (int)(32);
      }
   }
}
