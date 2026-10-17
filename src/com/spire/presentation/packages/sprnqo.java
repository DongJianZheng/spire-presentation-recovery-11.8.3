package com.spire.presentation.packages;


import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprghp;
import com.spire.presentation.packages.sprmvo;
import com.spire.presentation.packages.sprpdja;
import com.spire.presentation.packages.sprpip;
import com.spire.presentation.packages.sprpln;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprvyo;
import com.spire.presentation.packages.sprwbp;
@sprtea
public class sprnqo {
   private static final int spr_u2031_ = 8;

   public static com.spire.presentation.packages.sprpln spr_u2584__u2517_(byte[] arg0, com.spire.presentation.packages.sprwbp arg1, com.spire.presentation.packages.sprwbp arg2) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprghp recoveredValue1 = new com.spire.presentation.packages.sprghp((com.spire.presentation.packages.sprwbp)(arg2));
         return (com.spire.presentation.packages.sprpln)(recoveredValue1);
      } else {
         boolean recoveredValue2 = com.spire.presentation.packages.sprnqo.spr_u252C__u251A_((byte[])(arg0), (byte)((byte)(-1)));
         if ((recoveredValue2 ? 1 : 0) == 0) {
            boolean recoveredValue3 = com.spire.presentation.packages.sprnqo.spr_u252C__u251A_((byte[])(arg0), (byte)((byte)(0)));
            if ((recoveredValue3 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprpip recoveredValue6 = new com.spire.presentation.packages.sprpip((byte[])((com.spire.presentation.packages.sprnqo.spr_u2543__u251A_((byte[])(arg0), (com.spire.presentation.packages.sprwbp)(arg1), (com.spire.presentation.packages.sprwbp)(arg2)))), (int)(0));
               return (com.spire.presentation.packages.sprpln)(recoveredValue6);
            } else {
               com.spire.presentation.packages.sprghp recoveredValue8 = new com.spire.presentation.packages.sprghp((com.spire.presentation.packages.sprwbp)(arg2));
               return (com.spire.presentation.packages.sprpln)(recoveredValue8);
            }
         } else {
            com.spire.presentation.packages.sprghp recoveredValue10 = new com.spire.presentation.packages.sprghp((com.spire.presentation.packages.sprwbp)(arg2));
            return (com.spire.presentation.packages.sprpln)(recoveredValue10);
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 2 ^ 5;
      int l1 = 4 << 4 ^ 2 << 1;
      int i2 = 5 << 4;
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

   private static /* synthetic */ boolean spr_u252C__u251A_(byte[] arg0, byte arg1) {
        int n;
        int n2 = n = 0;
        while (n2 < arg0.length) {
            if (arg0[n] != arg1) {
                return false;
            }
            n2 = ++n;
        }
        return true;
    }

   private static byte[] spr_u2543__u251A_(byte[] arg0, com.spire.presentation.packages.sprwbp arg1, com.spire.presentation.packages.sprwbp arg2) {
      com.spire.presentation.packages.sprvyo recoveredValue1 = new com.spire.presentation.packages.sprvyo((int)(8), (int)(8));
      com.spire.presentation.packages.sprvyo recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprpdja recoveredValue34;
      byte[] recoveredValue35;
      tryExitrecoveredValue3: {
try {
         int recoveredValue4 = 0;
         int recoveredValue5 = (int)(recoveredValue4);
         int recoveredValue6 = (int)(0);
         looprecoveredValue7: while (true) {
            if (recoveredValue6 >= 8) {
               com.spire.presentation.packages.sprpdja recoveredValue9 = new com.spire.presentation.packages.sprpdja();
               com.spire.presentation.packages.sprpdja recoveredValue10 = recoveredValue9;
               ((com.spire.presentation.packages.sprvyo)(recoveredValue2)).spr_u2550__u251A_((com.spire.presentation.packages.spreen)(recoveredValue10), (int)(6));
               byte[] recoveredValue11 = com.spire.presentation.packages.sprmvo.spr_u25A2__u2516_((com.spire.presentation.packages.spreen)(recoveredValue10));
               byte[] recoveredValue12 = recoveredValue11;
               recoveredValue34 = (com.spire.presentation.packages.sprpdja)(recoveredValue10);
recoveredValue35 = (byte[])(recoveredValue12);
               break tryExitrecoveredValue3;
            } else {
               int recoveredValue14 = 0;
               int recoveredValue15 = (int)(recoveredValue14);
               int recoveredValue16 = (int)(0);
               looprecoveredValue17: while (true) {
                  if (recoveredValue16 >= 8) {
                     int recoveredValue18 = recoveredValue5 + (1);
                     int recoveredValue19 = (int)(recoveredValue18);
                     int recoveredValue20 = (int)(recoveredValue18);
                     recoveredValue5 = recoveredValue19;
                     recoveredValue6 = recoveredValue20;
                     continue looprecoveredValue7;
                  } else {
                     byte recoveredValue21 = arg0[recoveredValue5];
                     int recoveredValue22 = (recoveredValue21 & 255);
                     int recoveredValue23 = (128 >> recoveredValue15);
                     int recoveredValue24 = (recoveredValue22 & recoveredValue23);
                     if (recoveredValue24 <= 0) {
                        com.spire.presentation.packages.sprwbp recoveredValue25 = arg1;
                        int recoveredValue26 = recoveredValue15 + (1);
                        ((com.spire.presentation.packages.sprvyo)(recoveredValue2)).spr_uFE3C__u251C_((int)(recoveredValue15), (int)(recoveredValue5), (com.spire.presentation.packages.sprwbp)(recoveredValue25));
                        int recoveredValue27 = (int)(recoveredValue26);
                        int recoveredValue28 = (int)(recoveredValue26);
                        recoveredValue15 = recoveredValue27;
                        recoveredValue16 = recoveredValue28;
                        continue looprecoveredValue17;
                     } else {
                        com.spire.presentation.packages.sprwbp recoveredValue29 = arg2;
                        int recoveredValue30 = recoveredValue15 + (1);
                        ((com.spire.presentation.packages.sprvyo)(recoveredValue2)).spr_uFE3C__u251C_((int)(recoveredValue15), (int)(recoveredValue5), (com.spire.presentation.packages.sprwbp)(recoveredValue29));
                        int recoveredValue31 = (int)(recoveredValue30);
                        int recoveredValue32 = (int)(recoveredValue30);
                        recoveredValue15 = recoveredValue31;
                        recoveredValue16 = recoveredValue32;
                        continue looprecoveredValue17;
                     }
                  }
               }
            }
         }
      } catch (java.lang.Throwable recoveredValue33) {
         if (recoveredValue2 == null) {
            throw recoveredValue33;
         } else {
            ((com.spire.presentation.packages.sprvyo)(recoveredValue2)).spr_u215D__u2122_();
            throw recoveredValue33;
         }
      }
      }
      if (recoveredValue2 == null) {
         return (byte[])(recoveredValue35);
      } else {
         ((com.spire.presentation.packages.sprvyo)(recoveredValue2)).spr_u215D__u2122_();
         return (byte[])(recoveredValue35);
      }
   }
}
