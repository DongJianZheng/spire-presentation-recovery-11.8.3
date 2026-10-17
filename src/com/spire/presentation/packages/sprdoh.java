package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprdoh extends spriwh {
   private static final int spr_u2020_ = 2;
   public static final BigInteger spr_u203C_ = sprwwh.spr_u201C_;
   public sprayh spr_u201D_ = new sprayh(this, null, null);
   private static final sprlsh[] spr_static_spr_u2031_;

   @Override
   public sprlsh spr_u2505__u233C_/* $VF was: spr┅⌼ */(SecureRandom securerandom) {
      int[] aint = sprmeh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprunh.spr_u2515__u233C_/* $VF was: spr┕⌼ */(securerandom, aint);
      return new sprwwh(aint);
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

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return spr_u203C_;
   }

   public sprdoh() {
      super(spr_u203C_);
      this.spr_u2046_ = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(
         new BigInteger(
            1, sprfqe.spr_uFE3B__u222D_/* $VF was: spr︻∭ */(sprtkfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("4B4B4B4BB4B4B4B5B4B4B4B4B4B4B4B4B4B4B4B44B4B4B4B4B4B4B4B4B4B4B4G"))
         )
      );
      this.spr_u00AE_ = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(
         new BigInteger(
            1,
            sprfqe.spr_uFE3B__u222D_/* $VF was: spr︻∭ */(
               sprqlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0007\u0018qo\u0001lvas\u0018\u0001\u0018\u000bjwnpjw\u001bp\u001d\u0007l\u0005o\u000ba\nop\u001a\u0004l\u0003\u001d\u0002opiq\u001a\u0007jpito\u0001\u001bq\u001c\u0001\u001a\u0001\u001c\u0000nvk\u0004i\u0006\u001b"
               )
            )
         )
      );
      this.spr_u2031_ = new BigInteger(
         1, sprfqe.spr_uFE3B__u222D_/* $VF was: spr︻∭ */(sprtkfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("4B4B4B4BB4B4B4B44B4B4B4B4B4B4B4B0G724E3@33C3KAJ0470=1E164GD7@1G5"))
      );
      this.spr_u2122_ = BigInteger.valueOf(1L);
      this.spr_u2019_ = 2;
   }

   @Override
   public spreuh spr_u252D__u203C_/* $VF was: spr┭‼ */() {
      return this.spr_u201D_;
   }

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return spr_u203C_.bitLength();
   }

      public com.spire.presentation.packages.spreuh spr_u2509__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1, com.spire.presentation.packages.sprlsh[] arg2) {
      com.spire.presentation.packages.sprayh recoveredValue1 = new com.spire.presentation.packages.sprayh((com.spire.presentation.packages.sprgxh)(this), (com.spire.presentation.packages.sprlsh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1), (com.spire.presentation.packages.sprlsh[])(arg2));
      return (com.spire.presentation.packages.spreuh)(recoveredValue1);
   }


   @Override
   public sprfk spr_u2247__u233C_/* $VF was: spr≇⌼ */(spreuh[] aspreuh, int i, int j) {
      int[] aint1 = new int[j * 8 * 2];
      boolean flag = true;
      int[] aint = aint1;
      int k = 0;
      int l;
      int i1 = l = 0;

      while (i1 < j) {
         spreuh spreuh;
         sprmeh.spr_u2594__u233A_/* $VF was: spr▔⌺ */(((sprwwh)(spreuh = aspreuh[i + l]).spr_u258B__u203B_/* $VF was: spr▋※ */()).spr_u2031_, 0, aint, k);
         sprwwh sprwwh = (sprwwh)spreuh.spr_u2524__u203C_/* $VF was: spr┤‼ */();
         k += 8;
         sprmeh.spr_u2594__u233A_/* $VF was: spr▔⌺ */(sprwwh.spr_u2031_, 0, aint, k);
         i1 = ++l;
         k += 8;
      }

      return new sprqph(this, j, aint);
   }

   @Override
   public sprlsh spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger) {
      return new sprwwh(biginteger);
   }

   static {
      sprlsh[] asprlsh = new sprlsh[1];
      boolean flag = true;
      boolean flag1 = false;
      asprlsh[0] = new sprwwh(sprck.spr_u2031_);
      spr_static_spr_u2031_ = asprlsh;
   }

   @Override
   public sprlsh spr_u250F__u233B_/* $VF was: spr┏⌻ */(SecureRandom securerandom) {
      int[] aint = sprmeh.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      sprunh.spr_u2531__u233B_/* $VF was: spr┱⌻ */(securerandom, aint);
      return new sprwwh(aint);
   }

   @Override
   public sprgxh spr_u232C__u203C_/* $VF was: spr⌬‼ */() {
      return new sprdoh();
   }

      public com.spire.presentation.packages.spreuh spr_u253B__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1) {
      com.spire.presentation.packages.sprayh recoveredValue1 = new com.spire.presentation.packages.sprayh((com.spire.presentation.packages.sprgxh)(this), (com.spire.presentation.packages.sprlsh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1));
      return (com.spire.presentation.packages.spreuh)(recoveredValue1);
   }


   public static sprlsh[] spr_u2584__u2022_() {
      return spr_static_spr_u2031_;
   }

}
