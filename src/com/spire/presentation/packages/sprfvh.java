package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprfvh extends spriwh {
   public spriyh spr_u2018_ = new spriyh(this, null, null);
   private static final int spr_u2020_ = 2;
   private static final sprlsh[] spr_u203C_;
   public static final BigInteger spr_u201D_ = sprtph.spr_u201C_;

      public com.spire.presentation.packages.spreuh spr_u2509__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1, com.spire.presentation.packages.sprlsh[] arg2) {
      com.spire.presentation.packages.spriyh recoveredValue1 = new com.spire.presentation.packages.spriyh((com.spire.presentation.packages.sprgxh)(this), (com.spire.presentation.packages.sprlsh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1), (com.spire.presentation.packages.sprlsh[])(arg2));
      return (com.spire.presentation.packages.spreuh)(recoveredValue1);
   }


   @Override
   public spreuh spr_u252D__u203C_/* $VF was: spr┭‼ */() {
      return this.spr_u2018_;
   }

   public sprfvh() {
      super(spr_u201D_);
      this.spr_u2046_ = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(
         new BigInteger(
            1,
            sprfqe.spr_uFE3B__u222D_/* $VF was: spr︻∭ */(
               sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\b"
               )
            )
         )
      );
      this.spr_u00AE_ = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(
         new BigInteger(
            1,
            sprfqe.spr_uFE3B__u222D_/* $VF was: spr︻∭ */(
               sprato.spr_u2156__u201C_/* $VF was: spr⅖“ */("Xt*u*\u0001\"u*\u0003*tXs[\u0002\\u.q)r/v/p.tXpXw^wX\u0006^xX\u0001(w*\u0002)y.s(s/u\\\u0006Xt")
            )
         )
      );
      this.spr_u2031_ = new BigInteger(
         1,
         sprfqe.spr_uFE3B__u222D_/* $VF was: spr︻∭ */(
            sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b`\u000b\u0017{g\u007fc}du`}\u0015\b\u0017~b\t\u0014t\u0012x\u0013\u000e\u0013\u000e\u0014\f\u0015\t"
            )
         )
      );
      this.spr_u2122_ = BigInteger.valueOf(1L);
      this.spr_u2019_ = 2;
   }

   static {
      sprlsh[] asprlsh = new sprlsh[1];
      boolean flag = true;
      boolean flag1 = false;
      asprlsh[0] = new sprtph(sprck.spr_u2031_);
      spr_u203C_ = asprlsh;
   }

      public com.spire.presentation.packages.spreuh spr_u253B__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1) {
      com.spire.presentation.packages.spriyh recoveredValue1 = new com.spire.presentation.packages.spriyh((com.spire.presentation.packages.sprgxh)(this), (com.spire.presentation.packages.sprlsh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1));
      return (com.spire.presentation.packages.spreuh)(recoveredValue1);
   }


   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return spr_u201D_.bitLength();
   }

   @Override
   public sprlsh spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      return new sprtph(biginteger);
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
         sprekh.spr_u2594__u233A_/* $VF was: spr▔⌺ */(((sprtph)(spreuh = aspreuh[i + l]).spr_u258B__u203B_/* $VF was: spr▋※ */()).spr_u00B6_, 0, aint, k);
         sprtph sprtph = (sprtph)spreuh.spr_u2524__u203C_/* $VF was: spr┤‼ */();
         k += 7;
         sprekh.spr_u2594__u233A_/* $VF was: spr▔⌺ */(sprtph.spr_u00B6_, 0, aint, k);
         i1 = ++l;
         k += 7;
      }

      return new spryqh(this, j, aint);
   }

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return spr_u201D_;
   }

   @Override
   public sprlsh spr_u250F__u233B_/* $VF was: spr┏⌻ */(SecureRandom securerandom) {
      int[] aint = sprekh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprnyh.spr_u2531__u233B_/* $VF was: spr┱⌻ */(securerandom, aint);
      return new sprtph(aint);
   }

   @Override
   public sprlsh spr_u2505__u233C_/* $VF was: spr┅⌼ */(SecureRandom securerandom) {
      int[] aint = sprekh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprnyh.spr_u2515__u233C_/* $VF was: spr┕⌼ */(securerandom, aint);
      return new sprtph(aint);
   }

   @Override
   public sprgxh spr_u232C__u203C_/* $VF was: spr⌬‼ */() {
      return new sprfvh();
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

   public static sprlsh[] spr_u2584__u2022_() {
      return spr_u203C_;
   }

}
