package com.spire.presentation.packages;

@sprtea
public final class sprceaa {
   private static final int spr_u2026_ = 32;
   private String spr_u203C_;
   private char[] spr_u201D_;
   private static final int spr_u2031_ = 128;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int l1 = 2 << 3 ^ 3;
      int i2 = 5 << 3 ^ 3 ^ 5;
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

   

   public String spr_u2592__u25CF_/* $VF was: spr▒● */() {
      return this.spr_u203C_;
   }

   public char spr_u2557__u25CD_/* $VF was: spr╗◍ */(char i) {
      int a;
      return (a = this.spr_u322B__u20E1__u25CD_/* $VF was: spr㈫⃡◍ */((char)i)) != -1 ? this.spr_u201D_[a] : '\u0000';
   }

   private int spr_u322B__u20E1__u25CD_(char c) {
      int a;
      return (a = c - 32) >= 0 && a < 128 ? a : -1;
   }


   public sprceaa(java.lang.String arg0, char[] arg1) {
      super();
      this.spr_u203C_ = arg0;
      char[] recoveredValue0 = new char[96];
      this.spr_u201D_ = recoveredValue0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue1);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = (int)(recoveredValue2);
         int recoveredValue5 = (int)(recoveredValue2);
         looprecoveredValue6: while (true) {
            int recoveredValue7 = arg1.length;
            if (recoveredValue5 >= recoveredValue7) {
               return;
            } else {
               char recoveredValue8 = arg1[recoveredValue4];
               char recoveredValue9 = recoveredValue8;
               int recoveredValue10 = recoveredValue4 + (1);
               char recoveredValue11 = arg1[recoveredValue10];
               char recoveredValue12 = recoveredValue11;
               int recoveredValue13 = recoveredValue10 + (1);
               int recoveredValue14 = this.spr_u322B__u20E1__u25CD_((char)(recoveredValue9));
               int recoveredValue15 = recoveredValue14;
               if (recoveredValue14 == -1) {
                  int recoveredValue16 = (int)(recoveredValue13);
                  recoveredValue2 = recoveredValue16;
                  continue looprecoveredValue3;
               } else {
                  char[] recoveredValue17 = ((com.spire.presentation.packages.sprceaa)(this)).spr_u201D_;
                  recoveredValue17[recoveredValue15] = recoveredValue12;
                  int recoveredValue18 = (int)(recoveredValue13);
                  int recoveredValue19 = (int)(recoveredValue13);
                  recoveredValue4 = recoveredValue18;
                  recoveredValue5 = recoveredValue19;
                  continue looprecoveredValue6;
               }
            }
         }
      }
   }
}
