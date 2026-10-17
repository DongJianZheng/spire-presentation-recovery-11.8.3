package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprnwh extends spriwh {
   public sproxh spr_u201C_ = new sproxh(this, null, null);
   public static final BigInteger spr_u2018_ = sprjuh.spr_u201C_;
   private static final int spr_u2020_ = 2;
   private static final sprlsh[] spr_static_spr_u2031_;

      public com.spire.presentation.packages.spreuh spr_u253B__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1) {
      com.spire.presentation.packages.sproxh recoveredValue1 = new com.spire.presentation.packages.sproxh((com.spire.presentation.packages.sprgxh)(this), (com.spire.presentation.packages.sprlsh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1));
      return (com.spire.presentation.packages.spreuh)(recoveredValue1);
   }


      public com.spire.presentation.packages.spreuh spr_u2509__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1, com.spire.presentation.packages.sprlsh[] arg2) {
      com.spire.presentation.packages.sproxh recoveredValue1 = new com.spire.presentation.packages.sproxh((com.spire.presentation.packages.sprgxh)(this), (com.spire.presentation.packages.sprlsh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1), (com.spire.presentation.packages.sprlsh[])(arg2));
      return (com.spire.presentation.packages.spreuh)(recoveredValue1);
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
   public int spr_u2588_/* $VF was: spr█ */() {
      return spr_u2018_.bitLength();
   }

   @Override
   public sprgxh spr_u232C__u203C_/* $VF was: spr⌬‼ */() {
      return new sprnwh();
   }

   static {
      sprlsh[] asprlsh = new sprlsh[1];
      boolean flag = true;
      boolean flag1 = false;
      asprlsh[0] = new sprjuh(sprck.spr_u2031_);
      spr_static_spr_u2031_ = asprlsh;
   }

   @Override
   public sprfk spr_u2247__u233C_/* $VF was: spr≇⌼ */(spreuh[] aspreuh, int i, int j) {
      int[] aint1 = new int[j * 5 * 2];
      boolean flag = true;
      int[] aint = aint1;
      int k = 0;
      int l;
      int i1 = l = 0;

      while (i1 < j) {
         spreuh spreuh;
         sprqkh.spr_u2594__u233A_/* $VF was: spr▔⌺ */(((sprjuh)(spreuh = aspreuh[i + l]).spr_u258B__u203B_/* $VF was: spr▋※ */()).spr_u2031_, 0, aint, k);
         sprjuh sprjuh = (sprjuh)spreuh.spr_u2524__u203C_/* $VF was: spr┤‼ */();
         k += 5;
         sprqkh.spr_u2594__u233A_/* $VF was: spr▔⌺ */(sprjuh.spr_u2031_, 0, aint, k);
         i1 = ++l;
         k += 5;
      }

      return new sprdqh(this, j, aint);
   }

   @Override
   public spreuh spr_u252D__u203C_/* $VF was: spr┭‼ */() {
      return this.spr_u201C_;
   }

   @Override
   public sprlsh spr_u250F__u233B_/* $VF was: spr┏⌻ */(SecureRandom securerandom) {
      int[] aint = sprqkh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprmrh.spr_u2531__u233B_/* $VF was: spr┱⌻ */(securerandom, aint);
      return new sprjuh(aint);
   }

   @Override
   public sprlsh spr_u2505__u233C_/* $VF was: spr┅⌼ */(SecureRandom securerandom) {
      int[] aint = sprqkh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprmrh.spr_u2515__u233C_/* $VF was: spr┕⌼ */(securerandom, aint);
      return new sprjuh(aint);
   }

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return spr_u2018_;
   }

   public sprnwh() {
      super(spr_u2018_);
      this.spr_u2046_ = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(sprck.spr_u2020_);
      this.spr_u00AE_ = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger.valueOf(7L));
      this.spr_u2031_ = new BigInteger(
         1,
         sprfqe.spr_uFE3B__u222D_/* $VF was: spr︻∭ */(
            spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\n\u0018\n\u0019\n\u0019\n\u0019\n\u0019\n\u0019\n\u0019\n\u0019\n\u0019\n\u0019\n\u0018x\u0011|h\u000b\u001f~o{k\u0003hyh\u000b\u001fx\u001fx\u001a"
            )
         )
      );
      this.spr_u2122_ = BigInteger.valueOf(1L);
      this.spr_u2019_ = 2;
   }

   @Override
   public sprlsh spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      return new sprjuh(biginteger);
   }

   public static sprlsh[] spr_u2584__u2022_() {
      return spr_static_spr_u2031_;
   }

}
