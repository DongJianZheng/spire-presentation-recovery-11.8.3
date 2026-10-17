package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public abstract class spriwh extends sprgxh {
   public spriwh(BigInteger biginteger) {
      super(sprrhh.spr_uFE3B__u203C_/* $VF was: spr︻‼ */(biginteger));
   }

   @Override
   public sprlsh spr_u2505__u233C_/* $VF was: spr┅⌼ */(SecureRandom securerandom) {
      BigInteger biginteger = this.spr_u2580__u2020_/* $VF was: spr▀† */().spr_u2518_/* $VF was: spr┘ */();
      sprlsh sprlshx = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(spr_u3180__u233B_/* $VF was: sprㆀ⌻ */(securerandom, biginteger));
      sprlsh sprlshx__local15_14 = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(spr_u3180__u233B_/* $VF was: sprㆀ⌻ */(securerandom, biginteger));
      return sprlshx__local15_14.spr_u244A__u233C_/* $VF was: spr⑊⌼ */(sprlshx__local15_14);
   }

   @Override
   public spreuh spr_u250D__u203C_/* $VF was: spr┍‼ */(int i, BigInteger biginteger) {
      sprlsh sprlshx;
      sprlsh sprlshx__local22_14;
      if ((
            sprlshx__local22_14 = (sprlshx__local22_14 = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger))
               .spr_u2584__u2021_/* $VF was: spr▄‡ */()
               .spr_u2020__u233C_/* $VF was: spr†⌼ */(this.spr_u2046_)
               .spr_u244A__u233C_/* $VF was: spr⑊⌼ */(sprlshx__local22_14)
               .spr_u2020__u233C_/* $VF was: spr†⌼ */(this.spr_u00AE_)
               .spr_u2505__u203C_/* $VF was: spr┅‼ */()
         )
         == null) {
         throw new IllegalArgumentException(
            sprnra.spr_u2156__u201C_/* $VF was: spr⅖“ */("'_\u0018P\u0002X\n\u0011\u001e^\u0007_\u001a\u0011\r^\u0003A\u001cT\u001dB\u0007^\u0000")
         );
      }

      if (sprlshx__local22_14.spr_u251C__u203C_/* $VF was: spr├‼ */() != (i == 1)) {
         sprlshx__local22_14 = sprlshx__local22_14.spr_u00AE__u2030_/* $VF was: spr®‰ */();
      }

      return this.spr_u253B__u233B_/* $VF was: spr┻⌻ */(sprlshx__local22_14, sprlshx__local22_14);
   }

   @Override
   public boolean spr_u2506__u233C_/* $VF was: spr┆⌼ */(BigInteger biginteger) {
      return biginteger != null && biginteger.signum() >= 0 && biginteger.compareTo(this.spr_u2580__u2020_/* $VF was: spr▀† */().spr_u2518_/* $VF was: spr┘ */()) < 0;
   }

   @Override
   public sprlsh spr_u250F__u233B_/* $VF was: spr┏⌻ */(SecureRandom securerandom) {
      BigInteger biginteger = this.spr_u2580__u2020_/* $VF was: spr▀† */().spr_u2518_/* $VF was: spr┘ */();
      sprlsh sprlshx = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(spr_u2103__u233B_/* $VF was: spr℃⌻ */(securerandom, biginteger));
      sprlsh sprlshx__local53_14 = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(spr_u2103__u233B_/* $VF was: spr℃⌻ */(securerandom, biginteger));
      return sprlshx__local53_14.spr_u244A__u233C_/* $VF was: spr⑊⌼ */(sprlshx__local53_14);
   }

   private static BigInteger spr_u3180__u233B_(SecureRandom arg0, BigInteger arg1) {
      BigInteger var2;
      while((var2 = sprhdf.spr_u203B__u222D_(arg1.bitLength(), arg0)).signum() <= 0 || var2.compareTo(arg1) >= 0) {
      }

      return var2;
   }

   private static BigInteger spr_u2103__u233B_(SecureRandom arg0, BigInteger arg1) {
      BigInteger var2;
      while((var2 = sprhdf.spr_u203B__u222D_(arg1.bitLength(), arg0)).compareTo(arg1) >= 0) {
      }

      return var2;
   }
}
