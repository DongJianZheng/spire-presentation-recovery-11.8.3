package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprysh extends sprqsh {
   private static final int spr_u2020_ = 6;
   public spruth spr_u201D_ = new spruth(this, null, null);
   private static final sprlsh[] spr_u2031_;

      public com.spire.presentation.packages.spreuh spr_u253B__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1) {
      com.spire.presentation.packages.spruth recoveredValue1 = new com.spire.presentation.packages.spruth((com.spire.presentation.packages.sprgxh)(this), (com.spire.presentation.packages.sprlsh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1));
      return (com.spire.presentation.packages.spreuh)(recoveredValue1);
   }


   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return 571;
   }

   @Override
   public spreuh spr_u252D__u203C_/* $VF was: spr┭‼ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprgxh spr_u232C__u203C_/* $VF was: spr⌬‼ */() {
      return new sprysh();
   }

   @Override
   public boolean spr_u2440__u2030_/* $VF was: spr⑀‰ */() {
      return true;
   }

   @Override
   public sprlsh spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      return new sprqxh(biginteger);
   }

      public com.spire.presentation.packages.spreuh spr_u2509__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1, com.spire.presentation.packages.sprlsh[] arg2) {
      com.spire.presentation.packages.spruth recoveredValue1 = new com.spire.presentation.packages.spruth((com.spire.presentation.packages.sprgxh)(this), (com.spire.presentation.packages.sprlsh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1), (com.spire.presentation.packages.sprlsh[])(arg2));
      return (com.spire.presentation.packages.spreuh)(recoveredValue1);
   }


   public sprysh() {
      super(571, 2, 5, 10);
      this.spr_u2046_ = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger.valueOf(0L));
      this.spr_u00AE_ = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger.valueOf(1L));
      ((sprgxh)this).spr_u2031_ = new BigInteger(
         1,
         sprfqe.spr_uFE3B__u222D_/* $VF was: spr︻∭ */(
            sprqkh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "(\u0000(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002(\u0002)\u0001)\n-\u0002]\u0003^\u0003!s.\u0001]\u0006Z\u0001!\u0003Y\n\\p!\u0003/t,\u0003+\nZ\u0004+\u0002\\\n,p]\u0007\\\u0004+\u000b+\n)w!\u0003\\wZ\u0006-q^w/\u0005 t.\u0001/q)\u0002(\u0003"
            )
         )
      );
      this.spr_u2122_ = BigInteger.valueOf(4L);
      this.spr_u2019_ = 6;
   }

   public int spr_u244A__u2030_/* $VF was: spr⑊‰ */() {
      return 2;
   }

   public int spr_uFE3B__u2031_/* $VF was: spr︻‱ */() {
      return 5;
   }

   static {
      sprlsh[] asprlsh = new sprlsh[1];
      boolean flag = true;
      boolean flag1 = false;
      asprlsh[0] = new sprqxh(sprck.spr_u2031_);
      spr_u2031_ = asprlsh;
   }

   public boolean spr_u257A__u2020_/* $VF was: spr╺† */() {
      return false;
   }

   public int spr_u21AE__u2042_/* $VF was: spr↮⁂ */() {
      return 571;
   }

   public int spr_u2585__u2030_/* $VF was: spr▅‰ */() {
      return 10;
   }

   @Override
   public sprfk spr_u2247__u233C_/* $VF was: spr≇⌼ */(spreuh[] aspreuh, int i, int j) {
      long[] along1 = new long[j * 9 * 2];
      boolean flag = true;
      long[] along = along1;
      int k = 0;
      int l;
      int i1 = l = 0;

      while (i1 < j) {
         spreuh spreuh;
         sprolh.spr_u2019__u233A_/* $VF was: spr’⌺ */(((sprqxh)(spreuh = aspreuh[i + l]).spr_u258B__u203B_/* $VF was: spr▋※ */()).spr_u2031_, 0, along, k);
         sprqxh sprqxh = (sprqxh)spreuh.spr_u2524__u203C_/* $VF was: spr┤‼ */();
         k += 9;
         sprolh.spr_u2019__u233A_/* $VF was: spr’⌺ */(sprqxh.spr_u2031_, 0, along, k);
         i1 = ++l;
         k += 9;
      }

      return new sprzrh(this, j, along);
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

   @Override
   public sprfe spr_u251D__u203C_/* $VF was: spr┝‼ */() {
      return new sprloh();
   }


   public static sprlsh[] spr_u2584__u2022_() {
      return spr_u2031_;
   }
}
