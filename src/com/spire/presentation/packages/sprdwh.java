package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprdwh extends spriwh {
   private static final sprlsh[] spr_u2018_;
   private static final int spr_u2020_ = 2;
   public static final BigInteger spr_u201D_ = sprwxh.spr_u201C_;
   public sprvvh spr_u2031_ ;

   @Override
   public sprlsh spr_u2505__u233C_/* $VF was: spr┅⌼ */(SecureRandom securerandom) {
      int[] aint = sprinh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprtyh.spr_u2515__u233C_/* $VF was: spr┕⌼ */(securerandom, aint);
      return new sprwxh(aint);
   }

      public com.spire.presentation.packages.spreuh spr_u2509__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1, com.spire.presentation.packages.sprlsh[] arg2) {
      com.spire.presentation.packages.sprvvh recoveredValue1 = new com.spire.presentation.packages.sprvvh((com.spire.presentation.packages.sprgxh)(this), (com.spire.presentation.packages.sprlsh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1), (com.spire.presentation.packages.sprlsh[])(arg2));
      return (com.spire.presentation.packages.spreuh)(recoveredValue1);
   }


   

   @Override
   public sprlsh spr_u250F__u233B_/* $VF was: spr┏⌻ */(SecureRandom securerandom) {
      int[] aint = sprinh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprtyh.spr_u2531__u233B_/* $VF was: spr┱⌻ */(securerandom, aint);
      return new sprwxh(aint);
   }

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return spr_u201D_.bitLength();
   }

   @Override
   public spreuh spr_u252D__u203C_/* $VF was: spr┭‼ */() {
      return this.spr_u2031_;
   }

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return spr_u201D_;
   }

   @Override
   public sprgxh spr_u232C__u203C_/* $VF was: spr⌬‼ */() {
      return new sprdwh();
   }

   @Override
   public boolean spr_u244A__u203C_/* $VF was: spr⑊‼ */(int i) {
      switch (i) {
         case 2:

            return true;
         default:
            return false;
      }
   }

   @Override
   public sprfk spr_u2247__u233C_/* $VF was: spr≇⌼ */(spreuh[] aspreuh, int i, int j) {
      int[] aint1 = new int[j * 6 * 2];
      boolean flag = true;
      int[] aint = aint1;
      int k = 0;
      int l;
      int i1 = l = 0;

      while (i1 < j) {
         spreuh spreuh;
         sprinh.spr_u2594__u233A_/* $VF was: spr▔⌺ */(((sprwxh)(spreuh = aspreuh[i + l]).spr_u258B__u203B_/* $VF was: spr▋※ */()).spr_u2031_, 0, aint, k);
         sprwxh sprwxh = (sprwxh)spreuh.spr_u2524__u203C_/* $VF was: spr┤‼ */();
         k += 6;
         sprinh.spr_u2594__u233A_/* $VF was: spr▔⌺ */(sprwxh.spr_u2031_, 0, aint, k);
         i1 = ++l;
         k += 6;
      }

      return new sprjwh(this, j, aint);
   }

      public com.spire.presentation.packages.spreuh spr_u253B__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1) {
      com.spire.presentation.packages.sprvvh recoveredValue1 = new com.spire.presentation.packages.sprvvh((com.spire.presentation.packages.sprgxh)(this), (com.spire.presentation.packages.sprlsh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1));
      return (com.spire.presentation.packages.spreuh)(recoveredValue1);
   }


   @Override
   public sprlsh spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      return new sprwxh(biginteger);
   }

   static {
      sprlsh[] asprlsh = new sprlsh[1];
      boolean flag = true;
      boolean flag1 = false;
      asprlsh[0] = new sprwxh(sprck.spr_u2031_);
      spr_u2018_ = asprlsh;
   }

   public static sprlsh[] spr_u2584__u2022_() {
      return spr_u2018_;
   }



   public sprdwh() {
      java.math.BigInteger recoveredValue0 = com.spire.presentation.packages.sprdwh.spr_u201D_;
      super((java.math.BigInteger)(recoveredValue0));
      com.spire.presentation.packages.sprvvh recoveredValue2 = new com.spire.presentation.packages.sprvvh((com.spire.presentation.packages.sprgxh)(this), (com.spire.presentation.packages.sprlsh)(null), (com.spire.presentation.packages.sprlsh)(null));
      this.spr_u2031_ = recoveredValue2;
      java.math.BigInteger recoveredValue3 = com.spire.presentation.packages.sprck.spr_u2020_;
      com.spire.presentation.packages.sprlsh recoveredValue4 = ((com.spire.presentation.packages.sprdwh)(this)).spr_u2158__u2042_((java.math.BigInteger)(recoveredValue3));
      ((com.spire.presentation.packages.sprgxh)(this)).spr_u2046_ = recoveredValue4;
      java.math.BigInteger recoveredValue5 = java.math.BigInteger.valueOf((long)(3L));
      com.spire.presentation.packages.sprlsh recoveredValue6 = ((com.spire.presentation.packages.sprdwh)(this)).spr_u2158__u2042_((java.math.BigInteger)(recoveredValue5));
      ((com.spire.presentation.packages.sprgxh)(this)).spr_u00AE_ = recoveredValue6;
      java.math.BigInteger recoveredValue11 = new java.math.BigInteger((int)(1), (byte[])((com.spire.presentation.packages.sprfqe.spr_uFE3B__u222D_((java.lang.String)((com.spire.presentation.packages.sprywe.spr_u2156__u201C_((java.lang.String)(("\u001f\u0015\u001f\u0015\u001f\u0015\u001f\u0015\u001f\u0015\u001f\u0015\u001f\u0015\u001f\u0015\u001f\u0015\u001f\u0015\u001f\u0015\u001f\u0016ke\u001fa\u001f\u0010hdi\u0015ojmeo\u0012ng\u001d\u0016\u001f\u0017a\u0017")))))))));
      ((com.spire.presentation.packages.sprgxh)(this)).spr_u2031_ = recoveredValue11;
      java.math.BigInteger recoveredValue12 = java.math.BigInteger.valueOf((long)(1L));
      ((com.spire.presentation.packages.sprgxh)(this)).spr_u2122_ = recoveredValue12;
      ((com.spire.presentation.packages.sprgxh)(this)).spr_u2019_ = 2;
      return;
   }
}
