package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprpnh extends spriwh {
   public static final BigInteger spr_u201C_ = sprish.spr_u201C_;
   public sprdth spr_u2018_ = new sprdth(this, null, null);
   private static final int spr_u2020_ = 2;
   private static final sprlsh[] spr_static_spr_u2031_;

   static {
      sprlsh[] asprlsh = new sprlsh[1];
      boolean flag = true;
      boolean flag1 = false;
      asprlsh[0] = new sprish(sprck.spr_u2031_);
      spr_static_spr_u2031_ = asprlsh;
   }

      public com.spire.presentation.packages.spreuh spr_u2509__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1, com.spire.presentation.packages.sprlsh[] arg2) {
      com.spire.presentation.packages.sprdth recoveredValue1 = new com.spire.presentation.packages.sprdth((com.spire.presentation.packages.sprgxh)(this), (com.spire.presentation.packages.sprlsh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1), (com.spire.presentation.packages.sprlsh[])(arg2));
      return (com.spire.presentation.packages.spreuh)(recoveredValue1);
   }


   @Override
   public spreuh spr_u252D__u203C_/* $VF was: spr┭‼ */() {
      return this.spr_u2018_;
   }

   @Override
   public sprlsh spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      return new sprish(biginteger);
   }

   public sprpnh() {
      super(spr_u201C_);
      this.spr_u2046_ = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(sprck.spr_u2020_);
      this.spr_u00AE_ = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger.valueOf(5L));
      this.spr_u2031_ = new BigInteger(
         1,
         sprfqe.spr_uFE3B__u222D_/* $VF was: spr︻∭ */(
            sprxbc.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u007f]~]~]~]~]~]~]~]~]~]~]~]~]~]\u007f)\r(v)|(\r[\u007fUz.\u000f+~,wZ\u007fZxT\b/\u007f+y")
         )
      );
      this.spr_u2122_ = BigInteger.valueOf(1L);
      this.spr_u2019_ = 2;
   }

   @Override
   public sprlsh spr_u2505__u233C_/* $VF was: spr┅⌼ */(SecureRandom securerandom) {
      int[] aint = sprekh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      spraxh.spr_u2515__u233C_/* $VF was: spr┕⌼ */(securerandom, aint);
      return new sprish(aint);
   }

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return spr_u201C_.bitLength();
   }

   @Override
   public sprlsh spr_u250F__u233B_/* $VF was: spr┏⌻ */(SecureRandom securerandom) {
      int[] aint = sprekh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      spraxh.spr_u2531__u233B_/* $VF was: spr┱⌻ */(securerandom, aint);
      return new sprish(aint);
   }

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return spr_u201C_;
   }

   @Override
   public sprfk spr_u2247__u233C_/* $VF was: spr≇⌼ */(spreuh[] aspreuh, int i, int j) {
      int[] aint1 = new int[j * 7 * 2];
      boolean flag = true;
      int[] aint = aint1;
      int k = 0;
      int l;
      int i1 = l = 0;

      while (i1 < j) {
         spreuh spreuh;
         sprekh.spr_u2594__u233A_/* $VF was: spr▔⌺ */(((sprish)(spreuh = aspreuh[i + l]).spr_u258B__u203B_/* $VF was: spr▋※ */()).spr_u201D_, 0, aint, k);
         sprish sprish = (sprish)spreuh.spr_u2524__u203C_/* $VF was: spr┤‼ */();
         k += 7;
         sprekh.spr_u2594__u233A_/* $VF was: spr▔⌺ */(sprish.spr_u201D_, 0, aint, k);
         i1 = ++l;
         k += 7;
      }

      return new sprrwh(this, j, aint);
   }

   @Override
   public sprgxh spr_u232C__u203C_/* $VF was: spr⌬‼ */() {
      return new sprpnh();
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

      public com.spire.presentation.packages.spreuh spr_u253B__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1) {
      com.spire.presentation.packages.sprdth recoveredValue1 = new com.spire.presentation.packages.sprdth((com.spire.presentation.packages.sprgxh)(this), (com.spire.presentation.packages.sprlsh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1));
      return (com.spire.presentation.packages.spreuh)(recoveredValue1);
   }


   public static sprlsh[] spr_u2584__u2022_() {
      return spr_static_spr_u2031_;
   }

}
