package com.spire.presentation.packages;

import java.security.spec.KeySpec;

public class spruna implements KeySpec {
   private sprxta[] spr_u00A9_;
   private sprkqa spr_u2019_;
   private int spr_u00B6_;
   private sprkqa spr_u201C_;
   private int spr_u2018_;
   private sprmpa spr_u2020_;
   private sprxta spr_u2026_;
   private sprjta spr_u203C_;
   private sprjta spr_u201D_;
   private String spr_u2031_;

   public sprxta spr_u2242__u2042_/* $VF was: spr≂⁂ */() {
      return this.spr_u2026_;
   }

   public sprxta[] spr_u2542__u2046_/* $VF was: spr╂⁆ */() {
      return this.spr_u00A9_;
   }

      public spruna(java.lang.String arg0, int arg1, int arg2, com.spire.presentation.packages.sprmpa arg3, com.spire.presentation.packages.sprxta arg4, com.spire.presentation.packages.sprjta arg5, com.spire.presentation.packages.sprkqa arg6, com.spire.presentation.packages.sprkqa arg7, com.spire.presentation.packages.sprjta arg8, com.spire.presentation.packages.sprxta[] arg9) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u00B6_ = arg2;
      this.spr_u2018_ = arg1;
      this.spr_u2020_ = arg3;
      this.spr_u2026_ = arg4;
      this.spr_u201D_ = arg5;
      this.spr_u2019_ = arg6;
      this.spr_u201C_ = arg7;
      this.spr_u203C_ = arg8;
      this.spr_u00A9_ = arg9;
      return;
   }


      public spruna(java.lang.String arg0, int arg1, int arg2, byte[] arg3, byte[] arg4, byte[] arg5, byte[] arg6, byte[] arg7, byte[] arg8, byte[][] arg9) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u2018_ = arg1;
      this.spr_u00B6_ = arg2;
      com.spire.presentation.packages.sprmpa recoveredValue1 = new com.spire.presentation.packages.sprmpa((byte[])(arg3));
      this.spr_u2020_ = recoveredValue1;
      com.spire.presentation.packages.sprxta recoveredValue4 = new com.spire.presentation.packages.sprxta((com.spire.presentation.packages.sprmpa)((((com.spire.presentation.packages.spruna)(this)).spr_u2020_)), (byte[])(arg4));
      this.spr_u2026_ = recoveredValue4;
      com.spire.presentation.packages.sprjta recoveredValue6 = new com.spire.presentation.packages.sprjta((byte[])(arg5));
      this.spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprkqa recoveredValue8 = new com.spire.presentation.packages.sprkqa((byte[])(arg6));
      this.spr_u2019_ = recoveredValue8;
      com.spire.presentation.packages.sprkqa recoveredValue10 = new com.spire.presentation.packages.sprkqa((byte[])(arg7));
      this.spr_u201C_ = recoveredValue10;
      com.spire.presentation.packages.sprjta recoveredValue12 = new com.spire.presentation.packages.sprjta((byte[])(arg8));
      this.spr_u203C_ = recoveredValue12;
      int recoveredValue13 = arg9.length;
      com.spire.presentation.packages.sprxta[] recoveredValue14 = new com.spire.presentation.packages.sprxta[recoveredValue13];
      this.spr_u00A9_ = recoveredValue14;
      int recoveredValue15 = 0;
      int recoveredValue16 = (int)(recoveredValue15);
      int recoveredValue17 = (int)(0);
      looprecoveredValue18: while (true) {
         int recoveredValue19 = arg9.length;
         if (recoveredValue17 >= recoveredValue19) {
            return;
         } else {
            com.spire.presentation.packages.sprxta[] recoveredValue20 = ((com.spire.presentation.packages.spruna)(this)).spr_u00A9_;
            com.spire.presentation.packages.sprxta recoveredValue24 = new com.spire.presentation.packages.sprxta((com.spire.presentation.packages.sprmpa)((((com.spire.presentation.packages.spruna)(this)).spr_u2020_)), (byte[])((arg9[recoveredValue16])));
            int recoveredValue25 = recoveredValue16 + (1);
            ((java.lang.Object[])(recoveredValue20))[recoveredValue16] = recoveredValue24;
            int recoveredValue26 = (int)(recoveredValue25);
            int recoveredValue27 = (int)(recoveredValue25);
            recoveredValue16 = recoveredValue26;
            recoveredValue17 = recoveredValue27;
            continue looprecoveredValue18;
         }
      }
   }


   public sprjta spr_u322F__u20E0__u2046_/* $VF was: spr㈯⃠⁆ */() {
      return this.spr_u201D_;
   }

   public int spr_u2522__u2046_/* $VF was: spr┢⁆ */() {
      return this.spr_u00B6_;
   }

   public sprmpa spr_u2580__u2020_/* $VF was: spr▀† */() {
      return this.spr_u2020_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 1;
      int k1 = (3 ^ 5) << 4 ^ 3 << 2 ^ 3;
      int l1 = 3 ^ 5;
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

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u2018_;
   }

   public String spr_u00AE__u2042_/* $VF was: spr®⁂ */() {
      return this.spr_u2031_;
   }

   public sprkqa spr_u2326__u2046_/* $VF was: spr⌦⁆ */() {
      return this.spr_u201C_;
   }

   public sprkqa spr_u2534__u2046_/* $VF was: spr┴⁆ */() {
      return this.spr_u2019_;
   }

   public sprjta spr_u2507__u2046_/* $VF was: spr┇⁆ */() {
      return this.spr_u203C_;
   }
}
