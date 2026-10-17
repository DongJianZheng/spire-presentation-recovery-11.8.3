package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprwsh extends sprqsh {
   private static final sprlsh[] spr_u203C_;
   public sprfqh spr_u201D_ = new sprfqh(this, null, null);
   private static final int spr_u2031_ = 6;

   public int spr_u244A__u2030_/* $VF was: spr⑊‰ */() {
      return 9;
   }

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return 113;
   }

   @Override
   public boolean spr_u2440__u2030_/* $VF was: spr⑀‰ */() {
      return false;
   }

   @Override
   public boolean spr_u244A__u203C_/* $VF was: spr⑊‼ */(int i) {
      switch (i) {
         case 6:

            return true;
         default:
            return false;
      }
   }

      public com.spire.presentation.packages.spreuh spr_u253B__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1) {
      com.spire.presentation.packages.sprfqh recoveredValue1 = new com.spire.presentation.packages.sprfqh((com.spire.presentation.packages.sprgxh)(this), (com.spire.presentation.packages.sprlsh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1));
      return (com.spire.presentation.packages.spreuh)(recoveredValue1);
   }


      public com.spire.presentation.packages.spreuh spr_u2509__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1, com.spire.presentation.packages.sprlsh[] arg2) {
      com.spire.presentation.packages.sprfqh recoveredValue1 = new com.spire.presentation.packages.sprfqh((com.spire.presentation.packages.sprgxh)(this), (com.spire.presentation.packages.sprlsh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1), (com.spire.presentation.packages.sprlsh[])(arg2));
      return (com.spire.presentation.packages.spreuh)(recoveredValue1);
   }


   public sprwsh() {
      super(113, 9, 0, 0);
      this.spr_u2046_ = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(
         new BigInteger(
            1, sprfqe.spr_uFE3B__u222D_/* $VF was: spr︻∭ */(sprjoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("b*a*j\"`/bY\u0013,\u0017-\u0011-\u0014_d.kY\u0017\"g\"`*\u0014-"))
         )
      );
      this.spr_u00AE_ = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(
         new BigInteger(
            1,
            sprfqe.spr_uFE3B__u222D_/* $VF was: spr︻∭ */(
               sprbxp.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u001f[\u0017\\j[\u001bZ\u001c[\u001d,\u0019.\u0018*\u001b/\u0017&m[\u001f[\u0016]\u0018,\u001c")
            )
         )
      );
      ((sprgxh)this).spr_u2031_ = new BigInteger(1, sprfqe.spr_uFE3B__u222D_/* $VF was: spr︻∭ */(sprjoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("b+b*b*b*b*b*b*b*\u0016#\u0011Y\u0017Yj[a#\u0017/d\\")));
      this.spr_u2122_ = BigInteger.valueOf(2L);
      this.spr_u2019_ = 6;
   }

   @Override
   public spreuh spr_u252D__u203C_/* $VF was: spr┭‼ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprfk spr_u2247__u233C_/* $VF was: spr≇⌼ */(spreuh[] aspreuh, int i, int j) {
      long[] along1 = new long[j * 2 * 2];
      boolean flag = true;
      long[] along = along1;
      int k = 0;
      int l;
      int i1 = l = 0;

      while (i1 < j) {
         spreuh spreuh;
         sprthh.spr_u2019__u233A_/* $VF was: spr’⌺ */(((sprbwh)(spreuh = aspreuh[i + l]).spr_u258B__u203B_/* $VF was: spr▋※ */()).spr_u2031_, 0, along, k);
         sprbwh sprbwh = (sprbwh)spreuh.spr_u2524__u203C_/* $VF was: spr┤‼ */();
         k += 2;
         sprthh.spr_u2019__u233A_/* $VF was: spr’⌺ */(sprbwh.spr_u2031_, 0, along, k);
         i1 = ++l;
         k += 2;
      }

      return new sprpyh(this, j, along);
   }

   public int spr_u2585__u2030_/* $VF was: spr▅‰ */() {
      return 0;
   }

   public int spr_uFE3B__u2031_/* $VF was: spr︻‱ */() {
      return 0;
   }

   static {
      sprlsh[] asprlsh = new sprlsh[1];
      boolean flag = true;
      boolean flag1 = false;
      asprlsh[0] = new sprbwh(sprck.spr_u2031_);
      spr_u203C_ = asprlsh;
   }

   public boolean spr_u257A__u2020_/* $VF was: spr╺† */() {
      return true;
   }

   @Override
   public sprgxh spr_u232C__u203C_/* $VF was: spr⌬‼ */() {
      return new sprwsh();
   }

   public int spr_u21AE__u2042_/* $VF was: spr↮⁂ */() {
      return 113;
   }

   @Override
   public sprlsh spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      return new sprbwh(biginteger);
   }


   public static sprlsh[] spr_u2584__u2022_() {
      return spr_u203C_;
   }
}
