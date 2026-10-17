package com.spire.presentation.packages;

@sprtea
public class sprjvo {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 3 << 1;
      int k1 = (3 ^ 5) << 4 ^ 4 << 1;
      int l1 = 4 << 4 ^ 3 << 2 ^ 1;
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
   public static java.lang.String spr_u2326__u2516_(int arg0) {
      java.lang.String recoveredValue0 = "4\u00012J~L";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprpwp.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      java.lang.Object[] recoveredValue2 = new java.lang.Object[2];
      java.lang.Integer recoveredValue3 = java.lang.Integer.valueOf((int)(arg0));
      ((java.lang.Object[])(recoveredValue2))[0] = recoveredValue3;
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprjvo.spr_u250A__u251A_((int)(arg0));
      ((java.lang.Object[])(recoveredValue2))[1] = recoveredValue4;
      java.lang.String recoveredValue5 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue1), (java.lang.Object[])(recoveredValue2));
      return (java.lang.String)(recoveredValue5);
   }

   @sprtea
   public static java.lang.String spr_u2502__u251A_(int arg0, int arg1) {
      java.lang.String recoveredValue0 = "F]@\u0016\f\u0010";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprali.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      java.lang.Object[] recoveredValue2 = new java.lang.Object[2];
      java.lang.Integer recoveredValue3 = java.lang.Integer.valueOf((int)(arg0));
      ((java.lang.Object[])(recoveredValue2))[0] = recoveredValue3;
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprjvo.spr_u222B__u251A_((int)(arg0), (int)(arg1));
      ((java.lang.Object[])(recoveredValue2))[1] = recoveredValue4;
      java.lang.String recoveredValue5 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue1), (java.lang.Object[])(recoveredValue2));
      return (java.lang.String)(recoveredValue5);
   }

   private static java.lang.String spr_u250A__u251A_(int arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprrgga.spr_u2538__u224B_((int)(arg0));
      int recoveredValue1 = (recoveredValue0 % 100);
      int recoveredValue2 = recoveredValue1;
      if (recoveredValue1 < 4) {
         int recoveredValue3 = (recoveredValue2 % 10);
         switch (recoveredValue3) {
            case 1: {
            java.lang.String recoveredValue4 = "st";
            java.lang.String recoveredValue5 = (java.lang.String)(recoveredValue4);
            looprecoveredValue6: while (true) {
               if (0 != 0) {
                  java.lang.String recoveredValue7 = (java.lang.String)(recoveredValue5);
                  recoveredValue5 = recoveredValue7;
                  continue looprecoveredValue6;
               } else {
                  return (java.lang.String)(recoveredValue5);
               }
            }
            }
            case 2: {
            java.lang.String recoveredValue8 = "S\t";
            java.lang.String recoveredValue9 = com.spire.presentation.packages.sprali.spr_u2156__u201C_((java.lang.String)(recoveredValue8));
            return (java.lang.String)(recoveredValue9);
            }
            case 3: {
            java.lang.String recoveredValue10 = "rd";
            return (java.lang.String)(recoveredValue10);
            }
            default: {
            java.lang.String recoveredValue11 = ";Y";
            java.lang.String recoveredValue12 = com.spire.presentation.packages.sprpwp.spr_u2156__u201C_((java.lang.String)(recoveredValue11));
            return (java.lang.String)(recoveredValue12);
            }
         }
      } else {
         if (recoveredValue2 <= 20) {
            java.lang.String recoveredValue13 = ";Y";
            java.lang.String recoveredValue14 = com.spire.presentation.packages.sprpwp.spr_u2156__u201C_((java.lang.String)(recoveredValue13));
            return (java.lang.String)(recoveredValue14);
         } else {
            int recoveredValue15 = (recoveredValue2 % 10);
            switch (recoveredValue15) {
               case 1: {
               java.lang.String recoveredValue16 = "st";
               java.lang.String recoveredValue17 = (java.lang.String)(recoveredValue16);
               looprecoveredValue18: while (true) {
                  if (0 != 0) {
                     java.lang.String recoveredValue19 = (java.lang.String)(recoveredValue17);
                     recoveredValue17 = recoveredValue19;
                     continue looprecoveredValue18;
                  } else {
                     return (java.lang.String)(recoveredValue17);
                  }
               }
               }
               case 2: {
               java.lang.String recoveredValue20 = "S\t";
               java.lang.String recoveredValue21 = com.spire.presentation.packages.sprali.spr_u2156__u201C_((java.lang.String)(recoveredValue20));
               return (java.lang.String)(recoveredValue21);
               }
               case 3: {
               java.lang.String recoveredValue22 = "rd";
               return (java.lang.String)(recoveredValue22);
               }
               default: {
               java.lang.String recoveredValue23 = ";Y";
               java.lang.String recoveredValue24 = com.spire.presentation.packages.sprpwp.spr_u2156__u201C_((java.lang.String)(recoveredValue23));
               return (java.lang.String)(recoveredValue24);
               }
            }
         }
      }
   }

   private static java.lang.String spr_u222B__u251A_(int arg0, int arg1) {
      int recoveredValue0 = arg1;
      int recoveredValue1 = com.spire.presentation.packages.sprjvo.spr_u2507__u251A_((int)(arg1));
      switch (recoveredValue1) {
         case 0: {
         int recoveredValue2 = (int)(arg0);
         looprecoveredValue3: while (true) {
            if (!(0 != 0)) {
               java.lang.String recoveredValue4 = com.spire.presentation.packages.sprjvo.spr_u250A__u251A_((int)(recoveredValue2));
               return (java.lang.String)(recoveredValue4);
            }
            int recoveredValue5 = (int)(recoveredValue2);
            recoveredValue2 = recoveredValue5;
            continue looprecoveredValue3;
         }
         }
         case 1: {
         java.lang.String recoveredValue6 = ".";
         return (java.lang.String)(recoveredValue6);
         }
         case 2: {
         java.lang.String recoveredValue7 = "\u00d7";
         java.lang.String recoveredValue8 = com.spire.presentation.packages.sprali.spr_u2156__u201C_((java.lang.String)(recoveredValue7));
         return (java.lang.String)(recoveredValue8);
         }
         case 3: {
         java.lang.String recoveredValue9 = com.spire.presentation.packages.sprjvo.spr_u2585__u2516_((int)(arg0), (int)(recoveredValue0));
         return (java.lang.String)(recoveredValue9);
         }
         case 4: {
         java.lang.String recoveredValue10 = "b\u0408";
         java.lang.String recoveredValue11 = com.spire.presentation.packages.sprpwp.spr_u2156__u201C_((java.lang.String)(recoveredValue10));
         return (java.lang.String)(recoveredValue11);
         }
         case 5: {
         java.lang.String recoveredValue12 = "\u00dd";
         java.lang.String recoveredValue13 = com.spire.presentation.packages.sprali.spr_u2156__u201C_((java.lang.String)(recoveredValue12));
         return (java.lang.String)(recoveredValue13);
         }
         case 6: {
         java.lang.String recoveredValue14 = "\u038e";
         java.lang.String recoveredValue15 = com.spire.presentation.packages.sprpwp.spr_u2156__u201C_((java.lang.String)(recoveredValue14));
         return (java.lang.String)(recoveredValue15);
         }
         case 7: {
         java.lang.String recoveredValue16 = com.spire.presentation.packages.sprjvo.spr_u253A__u2516_((int)(arg0));
         return (java.lang.String)(recoveredValue16);
         }
         case 8: {
         java.lang.String recoveredValue17 = com.spire.presentation.packages.sprjvo.spr_u250E__u251A_((int)(arg0));
         return (java.lang.String)(recoveredValue17);
         }
         case 9: {
         java.lang.String recoveredValue18 = com.spire.presentation.packages.sprjvo.spr_u2022__u251A_((int)(arg0));
         return (java.lang.String)(recoveredValue18);
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue20 = new java.lang.IllegalArgumentException();
         throw recoveredValue20;
         }
      }
   }

   private static java.lang.String spr_u2585__u2516_(int arg0, int arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprhqp.spr_u2153__u2523_((int)(19), (int)(arg1));
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         java.lang.String recoveredValue1 = "e";
         return (java.lang.String)(recoveredValue1);
      }
      switch (arg0) {
         case -1: case 1: {
         java.lang.String recoveredValue2 = "X\u001f";
         java.lang.String recoveredValue3 = (java.lang.String)(recoveredValue2);
         looprecoveredValue4: while (true) {
            if (0 != 0) {
               java.lang.String recoveredValue5 = (java.lang.String)(recoveredValue3);
               recoveredValue3 = recoveredValue5;
               continue looprecoveredValue4;
            } else {
               java.lang.String recoveredValue6 = com.spire.presentation.packages.sprali.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
               return (java.lang.String)(recoveredValue6);
            }
         }
         }
         case 0: {
         java.lang.String recoveredValue7 = "";
         return (java.lang.String)(recoveredValue7);
         }
         default: {
         java.lang.String recoveredValue8 = "e";
         return (java.lang.String)(recoveredValue8);
         }
      }
   }

   private static java.lang.String spr_u253A__u2516_(int arg0) {
      if (!(arg0 != 0)) {
         java.lang.String recoveredValue0 = "I\b";
         java.lang.String recoveredValue1 = com.spire.presentation.packages.sprali.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
         return (java.lang.String)(recoveredValue1);
      }
      int recoveredValue2 = com.spire.presentation.packages.sprrgga.spr_u2538__u224B_((int)(arg0));
      int recoveredValue3 = (recoveredValue2 % 100);
      switch (recoveredValue3) {
         case 0: {
         java.lang.String recoveredValue4 = "*_+T";
         java.lang.String recoveredValue5 = (java.lang.String)(recoveredValue4);
         looprecoveredValue6: while (true) {
            if (!(0 != 0)) {
               java.lang.String recoveredValue7 = com.spire.presentation.packages.sprpwp.spr_u2156__u201C_((java.lang.String)(recoveredValue5));
               return (java.lang.String)(recoveredValue7);
            }
            java.lang.String recoveredValue8 = (java.lang.String)(recoveredValue5);
            recoveredValue5 = recoveredValue8;
            continue looprecoveredValue6;
         }
         }
         case 1: {
         java.lang.String recoveredValue9 = "\u001eI\b";
         java.lang.String recoveredValue10 = com.spire.presentation.packages.sprali.spr_u2156__u201C_((java.lang.String)(recoveredValue9));
         return (java.lang.String)(recoveredValue10);
         }
         case 2: {
         java.lang.String recoveredValue11 = "!U*_";
         java.lang.String recoveredValue12 = com.spire.presentation.packages.sprpwp.spr_u2156__u201C_((java.lang.String)(recoveredValue11));
         return (java.lang.String)(recoveredValue12);
         }
         case 3: {
         java.lang.String recoveredValue13 = "\tW\b";
         java.lang.String recoveredValue14 = com.spire.presentation.packages.sprali.spr_u2156__u201C_((java.lang.String)(recoveredValue13));
         return (java.lang.String)(recoveredValue14);
         }
         case 4: {
         java.lang.String recoveredValue15 = "C+T";
         java.lang.String recoveredValue16 = com.spire.presentation.packages.sprpwp.spr_u2156__u201C_((java.lang.String)(recoveredValue15));
         return (java.lang.String)(recoveredValue16);
         }
         case 5: case 6: case 11: case 12: case 30: {
         java.lang.String recoveredValue17 = "I\b";
         java.lang.String recoveredValue18 = com.spire.presentation.packages.sprali.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
         return (java.lang.String)(recoveredValue18);
         }
         case 7: case 8: case 9: case 10: case 13: case 14: case 15: case 16: case 17: case 18: case 19: case 20: case 21: case 22: case 23: case 24: case 25: case 26: case 27: case 28: case 29: default: {
         java.lang.String recoveredValue19 = "_+T";
         java.lang.String recoveredValue20 = com.spire.presentation.packages.sprpwp.spr_u2156__u201C_((java.lang.String)(recoveredValue19));
         return (java.lang.String)(recoveredValue20);
         }
      }
   }

   private static java.lang.String spr_u250E__u251A_(int arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprrgga.spr_u2538__u224B_((int)(arg0));
      int recoveredValue1 = (recoveredValue0 % 100);
      int recoveredValue2 = recoveredValue1;
      if (recoveredValue1 < 10) {
         int recoveredValue3 = (recoveredValue2 % 10);
         switch (recoveredValue3) {
            case 1: case 2: {
            java.lang.String recoveredValue4 = "\u0007\f";
            java.lang.String recoveredValue5 = (java.lang.String)(recoveredValue4);
            looprecoveredValue6: while (true) {
               if (0 != 0) {
                  java.lang.String recoveredValue7 = (java.lang.String)(recoveredValue5);
                  recoveredValue5 = recoveredValue7;
                  continue looprecoveredValue6;
               } else {
                  java.lang.String recoveredValue8 = com.spire.presentation.packages.sprali.spr_u2156__u201C_((java.lang.String)(recoveredValue5));
                  return (java.lang.String)(recoveredValue8);
               }
            }
            }
            default: {
            java.lang.String recoveredValue9 = "uT";
            java.lang.String recoveredValue10 = com.spire.presentation.packages.sprpwp.spr_u2156__u201C_((java.lang.String)(recoveredValue9));
            return (java.lang.String)(recoveredValue10);
            }
         }
      } else {
         if (recoveredValue2 <= 20) {
            java.lang.String recoveredValue11 = "uT";
            java.lang.String recoveredValue12 = com.spire.presentation.packages.sprpwp.spr_u2156__u201C_((java.lang.String)(recoveredValue11));
            return (java.lang.String)(recoveredValue12);
         } else {
            int recoveredValue13 = (recoveredValue2 % 10);
            switch (recoveredValue13) {
               case 1: case 2: {
               java.lang.String recoveredValue14 = "\u0007\f";
               java.lang.String recoveredValue15 = (java.lang.String)(recoveredValue14);
               looprecoveredValue16: while (true) {
                  if (0 != 0) {
                     java.lang.String recoveredValue17 = (java.lang.String)(recoveredValue15);
                     recoveredValue15 = recoveredValue17;
                     continue looprecoveredValue16;
                  } else {
                     java.lang.String recoveredValue18 = com.spire.presentation.packages.sprali.spr_u2156__u201C_((java.lang.String)(recoveredValue15));
                     return (java.lang.String)(recoveredValue18);
                  }
               }
               }
               default: {
               java.lang.String recoveredValue19 = "uT";
               java.lang.String recoveredValue20 = com.spire.presentation.packages.sprpwp.spr_u2156__u201C_((java.lang.String)(recoveredValue19));
               return (java.lang.String)(recoveredValue20);
               }
            }
         }
      }
   }

   private static java.lang.String spr_u2022__u251A_(int arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprrgga.spr_u2538__u224B_((int)(arg0));
      switch (recoveredValue0) {
         case 1: case 3: {
         java.lang.String recoveredValue1 = "r";
         java.lang.String recoveredValue2 = (java.lang.String)(recoveredValue1);
         looprecoveredValue3: while (true) {
            if (!(0 != 0)) {
               return (java.lang.String)(recoveredValue2);
            }
            java.lang.String recoveredValue4 = (java.lang.String)(recoveredValue2);
            recoveredValue2 = recoveredValue4;
            continue looprecoveredValue3;
         }
         }
         case 2: {
         java.lang.String recoveredValue5 = "n";
         return (java.lang.String)(recoveredValue5);
         }
         case 4: {
         java.lang.String recoveredValue6 = "t";
         return (java.lang.String)(recoveredValue6);
         }
         case 5: case 6: case 7: case 8: case 9: case 10: case 11: case 12: case 13: default: {
         java.lang.String recoveredValue7 = "\u00d9";
         java.lang.String recoveredValue8 = com.spire.presentation.packages.sprpwp.spr_u2156__u201C_((java.lang.String)(recoveredValue7));
         return (java.lang.String)(recoveredValue8);
         }
         case 14: {
         java.lang.String recoveredValue9 = "\u00d5\u0005";
         java.lang.String recoveredValue10 = com.spire.presentation.packages.sprali.spr_u2156__u201C_((java.lang.String)(recoveredValue9));
         return (java.lang.String)(recoveredValue10);
         }
      }
   }

   private static int spr_u2507__u251A_(int arg0) {
      switch (arg0) {
         case 3: case 1027: {
         int recoveredValue0 = (int)(9);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               int recoveredValue2 = (int)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               return (int)(recoveredValue0);
            }
         }
         }
         case 5: case 7: case 11: case 14: case 20: case 21: case 26: case 31: case 36: case 37: case 45: case 1029: case 1031: case 1035: case 1038: case 1044: case 1045: case 1050: case 1055: case 1060: case 1061: case 1069: case 2055: case 2068: case 2074: case 3079: case 3098: case 4103: case 4122: case 5127: case 5146: case 6170: case 7194: case 8218: case 31770: {
         return (int)(1);
         }
         case 6: case 1030: {
         return (int)(7);
         }
         case 8: case 1032: {
         return (int)(6);
         }
         case 10: case 22: case 1034: case 1046: case 2058: case 2070: case 3082: case 4106: case 5130: case 6154: case 7178: case 8202: case 9226: case 10250: case 11274: case 12298: case 13322: case 14346: case 15370: case 16394: case 17418: case 18442: case 19466: case 20490: {
         return (int)(2);
         }
         case 12: case 19: case 1036: case 1043: case 2060: case 2067: case 3084: case 4108: case 5132: case 6156: case 7180: case 8204: case 9228: case 10252: case 11276: case 12300: case 13324: case 14348: case 15372: {
         return (int)(3);
         }
         case 16: case 1040: case 2064: {
         return (int)(5);
         }
         case 25: case 1049: case 2073: {
         return (int)(4);
         }
         case 29: case 1053: case 2077: {
         return (int)(8);
         }
         default: {
         return (int)(0);
         }
      }
   }
}
