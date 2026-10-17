package com.spire.presentation.packages;

@sprtea
public class sprcep {
   public sprxip[] spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 4;
      int l1 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int i2 = 1 << 3 ^ 2 ^ 5;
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

   public static com.spire.presentation.packages.sprcep spr_u2554__u2525_(com.spire.presentation.packages.sprujo arg0, long arg1) {
      com.spire.presentation.packages.spreen recoveredValue0 = ((com.spire.presentation.packages.sprujo)(arg0)).spr_u251A__u250B_();
      long recoveredValue1 = ((com.spire.presentation.packages.spreen)(recoveredValue0)).spr_u2509__u2502_((long)(arg1), (int)(0));
      com.spire.presentation.packages.sprcep recoveredValue3 = new com.spire.presentation.packages.sprcep();
      com.spire.presentation.packages.sprcep recoveredValue4 = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprujo)(arg0)).spr_u201C__u2514_();
      int recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprtlp[] recoveredValue7 = new com.spire.presentation.packages.sprtlp[recoveredValue6];
      com.spire.presentation.packages.sprtlp[] recoveredValue8 = recoveredValue7;
      int recoveredValue9 = 0;
      int recoveredValue10 = (int)(recoveredValue9);
      int recoveredValue11 = (int)(0);
      looprecoveredValue12: while (true) {
         int recoveredValue13 = (recoveredValue6 & 65535);
         if (recoveredValue11 >= recoveredValue13) {
            com.spire.presentation.packages.sprxip[] recoveredValue14 = new com.spire.presentation.packages.sprxip[recoveredValue6];
            ((com.spire.presentation.packages.sprcep)(recoveredValue4)).spr_u2031_ = recoveredValue14;
            com.spire.presentation.packages.sprxip[] recoveredValue15 = recoveredValue14;
            int recoveredValue16 = 0;
            int recoveredValue17 = (int)(recoveredValue16);
            int recoveredValue18 = (int)(0);
            looprecoveredValue19: while (true) {
               int recoveredValue20 = (recoveredValue6 & 65535);
               if (recoveredValue18 >= recoveredValue20) {
                  return (com.spire.presentation.packages.sprcep)(recoveredValue4);
               } else {
                  com.spire.presentation.packages.sprtlp recoveredValue21 = recoveredValue8[recoveredValue17];
                  com.spire.presentation.packages.sprtlp recoveredValue22 = recoveredValue21;
                  int recoveredValue23 = ((com.spire.presentation.packages.sprtlp)(recoveredValue22)).spr_u2031_;
                  int recoveredValue24 = (recoveredValue23 & 65535);
                  long recoveredValue25 = (long)(recoveredValue24);
                  long recoveredValue26 = (arg1 + recoveredValue25);
                  com.spire.presentation.packages.sprxip recoveredValue27 = com.spire.presentation.packages.sprxip.spr_u2554__u2525_((com.spire.presentation.packages.sprujo)(arg0), (long)(recoveredValue26));
                  ((java.lang.Object[])(recoveredValue15))[recoveredValue17] = recoveredValue27;
                  int recoveredValue28 = recoveredValue17 + (1);
                  long recoveredValue29 = ((com.spire.presentation.packages.sprtlp)(recoveredValue22)).spr_u201D_;
                  ((com.spire.presentation.packages.sprxip)(recoveredValue27)).spr_u25A4__u2525_((long)(recoveredValue29));
                  int recoveredValue30 = (int)(recoveredValue28);
                  int recoveredValue31 = (int)(recoveredValue28);
                  recoveredValue17 = recoveredValue30;
                  recoveredValue18 = recoveredValue31;
                  continue looprecoveredValue19;
               }
            }
         } else {
            com.spire.presentation.packages.sprtlp recoveredValue35 = new com.spire.presentation.packages.sprtlp((long)((((com.spire.presentation.packages.sprujo)(arg0)).spr_u00AC__u2518_())), (int)((((com.spire.presentation.packages.sprujo)(arg0)).spr_u201C__u2514_())));
            int recoveredValue36 = recoveredValue10 + (1);
            ((java.lang.Object[])(recoveredValue8))[recoveredValue10] = recoveredValue35;
            int recoveredValue37 = (int)(recoveredValue36);
            int recoveredValue38 = (int)(recoveredValue36);
            recoveredValue10 = recoveredValue37;
            recoveredValue11 = recoveredValue38;
            continue looprecoveredValue12;
         }
      }
   }
}
