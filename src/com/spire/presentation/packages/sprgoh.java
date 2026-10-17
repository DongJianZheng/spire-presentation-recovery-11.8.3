package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprgoh extends sprqsh {
   private static final int spr_u00AE_ = 6;
   private int spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private sprjoh spr_u201D_;
   private int spr_u2031_;

   public int spr_u2585__u2030_/* $VF was: spr▅‰ */() {
      return this.spr_u2020_;
   }

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u244A__u203C_/* $VF was: spr⑊‼ */(int i) {
      switch (i) {
         case 0:
         case 1:
         case 6:

            return true;
         default:
            return false;
      }
   }

      public com.spire.presentation.packages.spreuh spr_u253B__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1) {
      com.spire.presentation.packages.sprjoh recoveredValue1 = new com.spire.presentation.packages.sprjoh((com.spire.presentation.packages.sprgxh)(this), (com.spire.presentation.packages.sprlsh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1));
      return (com.spire.presentation.packages.spreuh)(recoveredValue1);
   }


      public com.spire.presentation.packages.spreuh spr_u2509__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1, com.spire.presentation.packages.sprlsh[] arg2) {
      com.spire.presentation.packages.sprjoh recoveredValue1 = new com.spire.presentation.packages.sprjoh((com.spire.presentation.packages.sprgxh)(this), (com.spire.presentation.packages.sprlsh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1), (com.spire.presentation.packages.sprlsh[])(arg2));
      return (com.spire.presentation.packages.spreuh)(recoveredValue1);
   }


   public int spr_uFE3B__u2031_/* $VF was: spr︻‱ */() {
      return this.spr_u201C_;
   }

   

   

   @Override
   public sprfk spr_u2247__u233C_/* $VF was: spr≇⌼ */(spreuh[] aspreuh, int i, int j) {
      int k = this.spr_u2031_ + 63 >>> 6;
      int[] aint1;
      if (this.spr_u257A__u2020_/* $VF was: spr╺† */()) {
         aint1 = new int[1];
         boolean flag2 = true;
         aint1[0] = this.spr_u2018_;
      } else {
         aint1 = new int[3];
         boolean flag = true;
         aint1[0] = this.spr_u2018_;
         aint1[1] = this.spr_u201C_;
         aint1[2] = this.spr_u2020_;
      }

      int[] aint = aint1;
      long[] along1 = new long[j * k * 2];
      boolean flag1 = true;
      long[] along = along1;
      int l = 0;

      int i1;
      for (int j1 = i1 = 0; j1 < j; j1 = i1) {
         spreuh spreuh;
         ((spryyh)(spreuh = aspreuh[i + i1]).spr_u258B__u203B_/* $VF was: spr▋※ */()).spr_u203C_.spr_u258A__u233B_/* $VF was: spr▊⌻ */(along, l);
         l += k;
         ((spryyh)spreuh.spr_u2524__u203C_/* $VF was: spr┤‼ */()).spr_u203C_.spr_u258A__u233B_/* $VF was: spr▊⌻ */(along, l);
         i1++;
         l += k;
      }

      return new sprxsh(this, j, k, along, aint);
   }

   @Override
   public spreuh spr_u252D__u203C_/* $VF was: spr┭‼ */() {
      return this.spr_u201D_;
   }

   /** @deprecated */
   

   public int spr_u21AE__u2042_/* $VF was: spr↮⁂ */() {
      return this.spr_u2031_;
   }

   /** @deprecated */
   

   @Override
   public com.spire.presentation.packages.sprgxh spr_u232C__u203C_() {
      com.spire.presentation.packages.sprgoh recoveredValue9 = new com.spire.presentation.packages.sprgoh((int)((((com.spire.presentation.packages.sprgoh)(this)).spr_u2031_)), (int)((((com.spire.presentation.packages.sprgoh)(this)).spr_u2018_)), (int)((((com.spire.presentation.packages.sprgoh)(this)).spr_u201C_)), (int)((((com.spire.presentation.packages.sprgoh)(this)).spr_u2020_)), (com.spire.presentation.packages.sprlsh)((((com.spire.presentation.packages.sprgxh)(this)).spr_u2046_)), (com.spire.presentation.packages.sprlsh)((((com.spire.presentation.packages.sprgxh)(this)).spr_u00AE_)), (java.math.BigInteger)((((com.spire.presentation.packages.sprgxh)(this)).spr_u2031_)), (java.math.BigInteger)((((com.spire.presentation.packages.sprgxh)(this)).spr_u2122_)));
      return (com.spire.presentation.packages.sprgxh)(recoveredValue9);
   }

   @Override
   public sprlsh spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      if (biginteger != null && biginteger.signum() >= 0 && biginteger.bitLength() <= this.spr_u2031_) {
         int[] aint1;
         if ((this.spr_u201C_ | this.spr_u2020_) == 0) {
            aint1 = new int[1];
            boolean flag1 = true;
            aint1[0] = this.spr_u2018_;
         } else {
            aint1 = new int[3];
            boolean flag = true;
            aint1[0] = this.spr_u2018_;
            aint1[1] = this.spr_u201C_;
            aint1[2] = this.spr_u2020_;
         }

         int[] aint = aint1;
         return new spryyh(this.spr_u2031_, aint, new sprhrh(biginteger));
      } else {
         throw new IllegalArgumentException(sprvzs.spr_u2156__u201C_/* $VF was: spr⅖“ */("-H#\t9\u001d0H<\u0006#\t9\u00011H<\u0006u.g\u0005u\u000e<\r9\fu\r9\r8\r;\u001c"));
      }
   }

   public boolean spr_u257A__u2020_/* $VF was: spr╺† */() {
      return this.spr_u201C_ == 0 && this.spr_u2020_ == 0;
   }

   public int spr_u244A__u2030_/* $VF was: spr⑊‰ */() {
      return this.spr_u2018_;
   }

   @Override
   public sprfe spr_u251D__u203C_/* $VF was: spr┝‼ */() {
      return this.spr_u2440__u2030_/* $VF was: spr⑀‰ */() ? new sprloh() : super.spr_u251D__u203C_/* $VF was: spr┝‼ */();
   }

   


    public static  int spr_u2528__u233B_(sprgoh arg0) {
        return arg0.spr_u2031_;
    }


   public sprgoh(int arg0, int arg1, int arg2, int arg3, com.spire.presentation.packages.sprlsh arg4, com.spire.presentation.packages.sprlsh arg5, java.math.BigInteger arg6, java.math.BigInteger arg7) {
      super((int)(arg0), (int)(arg1), (int)(arg2), (int)(arg3));
      this.spr_u2031_ = arg0;
      this.spr_u2018_ = arg1;
      this.spr_u201C_ = arg2;
      this.spr_u2020_ = arg3;
      ((com.spire.presentation.packages.sprgxh)(this)).spr_u2031_ = arg6;
      ((com.spire.presentation.packages.sprgxh)(this)).spr_u2122_ = arg7;
      com.spire.presentation.packages.sprjoh recoveredValue1 = new com.spire.presentation.packages.sprjoh((com.spire.presentation.packages.sprgxh)(this), (com.spire.presentation.packages.sprlsh)(null), (com.spire.presentation.packages.sprlsh)(null));
      this.spr_u201D_ = recoveredValue1;
      ((com.spire.presentation.packages.sprgxh)(this)).spr_u2046_ = arg4;
      ((com.spire.presentation.packages.sprgxh)(this)).spr_u00AE_ = arg5;
      ((com.spire.presentation.packages.sprgxh)(this)).spr_u2019_ = 6;
      return;
   }

   public sprgoh(int arg0, int arg1, java.math.BigInteger arg2, java.math.BigInteger arg3, java.math.BigInteger arg4, java.math.BigInteger arg5) {
      this((int)(arg0), (int)(arg1), (int)(0), (int)(0), (java.math.BigInteger)(arg2), (java.math.BigInteger)(arg3), (java.math.BigInteger)(arg4), (java.math.BigInteger)(arg5));
      return;
   }

   public sprgoh(int arg0, int arg1, int arg2, int arg3, java.math.BigInteger arg4, java.math.BigInteger arg5) {
      this((int)(arg0), (int)(arg1), (int)(arg2), (int)(arg3), (java.math.BigInteger)(arg4), (java.math.BigInteger)(arg5), (java.math.BigInteger)(null), (java.math.BigInteger)(null));
      return;
   }

   public sprgoh(int arg0, int arg1, java.math.BigInteger arg2, java.math.BigInteger arg3) {
      this((int)(arg0), (int)(arg1), (int)(0), (int)(0), (java.math.BigInteger)(arg2), (java.math.BigInteger)(arg3), (java.math.BigInteger)(null), (java.math.BigInteger)(null));
      return;
   }

   public sprgoh(int arg0, int arg1, int arg2, int arg3, java.math.BigInteger arg4, java.math.BigInteger arg5, java.math.BigInteger arg6, java.math.BigInteger arg7) {
      super((int)(arg0), (int)(arg1), (int)(arg2), (int)(arg3));
      this.spr_u2031_ = arg0;
      this.spr_u2018_ = arg1;
      this.spr_u201C_ = arg2;
      this.spr_u2020_ = arg3;
      ((com.spire.presentation.packages.sprgxh)(this)).spr_u2031_ = arg6;
      ((com.spire.presentation.packages.sprgxh)(this)).spr_u2122_ = arg7;
      com.spire.presentation.packages.sprjoh recoveredValue1 = new com.spire.presentation.packages.sprjoh((com.spire.presentation.packages.sprgxh)(this), (com.spire.presentation.packages.sprlsh)(null), (com.spire.presentation.packages.sprlsh)(null));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.sprlsh recoveredValue2 = ((com.spire.presentation.packages.sprgoh)(this)).spr_u2158__u2042_((java.math.BigInteger)(arg4));
      ((com.spire.presentation.packages.sprgxh)(this)).spr_u2046_ = recoveredValue2;
      com.spire.presentation.packages.sprlsh recoveredValue3 = ((com.spire.presentation.packages.sprgoh)(this)).spr_u2158__u2042_((java.math.BigInteger)(arg5));
      ((com.spire.presentation.packages.sprgxh)(this)).spr_u00AE_ = recoveredValue3;
      ((com.spire.presentation.packages.sprgxh)(this)).spr_u2019_ = 6;
      return;
   }
}
