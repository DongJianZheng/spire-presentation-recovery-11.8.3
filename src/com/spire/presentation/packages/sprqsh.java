package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Random;

public abstract class sprqsh extends sprgxh {
   private BigInteger[] spr_u2031_ = null;

   @Override
   public spreuh spr_u250D__u203C_/* $VF was: spr┍‼ */(int i, BigInteger biginteger) {
      sprlsh sprlshxxxx = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger);
      sprlsh sprlshx = null;
      sprlsh sprlshxx;
      if (sprlshxxxx.spr_u21AE_/* $VF was: spr↮ */()) {
         sprlshxx = sprlshx = this.spr_u2512__u00AC_/* $VF was: spr┒¬ */().spr_u2505__u203C_/* $VF was: spr┅‼ */();
      } else {
         label37: {
            sprlsh sprlshxxx = sprlshxxxx.spr_u2584__u2021_/* $VF was: spr▄‡ */()
               .spr_u233A_/* $VF was: spr⌺ */()
               .spr_u244A__u233C_/* $VF was: spr⑊⌼ */(this.spr_u2512__u00AC_/* $VF was: spr┒¬ */())
               .spr_u2020__u233C_/* $VF was: spr†⌼ */(this.spr_u2026__u00A9_/* $VF was: spr…© */())
               .spr_u2020__u233C_/* $VF was: spr†⌼ */(sprlshxxxx);
            sprlsh sprlshxxxx__local24_20;
            if ((sprlshxxxx__local24_20 = this.spr_u25A0__u233B_/* $VF was: spr■⌻ */(sprlshxxx)) != null) {
               if (sprlshxxxx__local24_20.spr_u251C__u203C_/* $VF was: spr├‼ */() != (i == 1)) {
                  sprlshxxxx__local24_20 = sprlshxxxx__local24_20.spr_u2592__u203C_/* $VF was: spr▒‼ */();
               }

               switch (this.spr_u257C__u203C_/* $VF was: spr╼‼ */()) {
                  case 5:
                  case 6:

                     sprlshxx = sprlshx = sprlshxxxx__local24_20.spr_u2020__u233C_/* $VF was: spr†⌼ */(sprlshxxxx__local24_20);
                     break label37;
                  default:
                     sprlshx = sprlshxxxx__local24_20.spr_u244A__u233C_/* $VF was: spr⑊⌼ */(sprlshxxxx__local24_20);
               }
            }

            sprlshxx = sprlshx;
         }
      }

      if (sprlshxx == null) {
         throw new IllegalArgumentException(sprrob.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003A<N&F.\u000f:@#A>\u000f)@'_8J9\\#@$"));
      } else {
         return this.spr_u253B__u233B_/* $VF was: spr┻⌻ */(sprlshxxxx, sprlshx);
      }
   }

   @Override
   public sprlsh spr_u2505__u233C_/* $VF was: spr┅⌼ */(SecureRandom securerandom) {
      int i;
      sprlsh sprlshx = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(spr_u258E__u233B_/* $VF was: spr▎⌻ */(securerandom, i = this.spr_u2588_/* $VF was: spr█ */()));
      sprlsh sprlshx__local56_14 = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(spr_u258E__u233B_/* $VF was: spr▎⌻ */(securerandom, i));
      return sprlshx__local56_14.spr_u244A__u233C_/* $VF was: spr⑊⌼ */(sprlshx__local56_14);
   }

   public sprqsh(int i, int j, int k, int l) {
      super(spr_u2507__u2030_/* $VF was: spr┇‰ */(i, j, k, l));
   }

   @Override
   public sprlsh spr_u250F__u233B_/* $VF was: spr┏⌻ */(SecureRandom securerandom) {
      return this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(sprhdf.spr_u203B__u222D_/* $VF was: spr※∭ */(this.spr_u2588_/* $VF was: spr█ */(), securerandom));
   }

   public synchronized BigInteger[] spr_u251B__u2031_/* $VF was: spr┛‱ */() {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = spravh.spr_u2519__u233B_/* $VF was: spr┙⌻ */(this);
      }

      return this.spr_u2031_;
   }

   @Override
   public spreuh spr_u2595__u203B_/* $VF was: spr▕※ */(BigInteger biginteger, BigInteger biginteger1) {
      sprlsh sprlshx = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger);
      sprlsh sprlshx__local80_14 = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger1);
      sprqsh sprqsh;
      switch (this.spr_u257C__u203C_/* $VF was: spr╼‼ */()) {
         case 5:
         case 6:

            if (!sprlshx__local80_14.spr_u21AE_/* $VF was: spr↮ */()) {
               sprlshx__local80_14 = sprlshx__local80_14.spr_u2542__u233B_/* $VF was: spr╂⌻ */(sprlshx__local80_14).spr_u2020__u233C_/* $VF was: spr†⌼ */(sprlshx__local80_14);
               sprqsh = this;
               break;
            } else if (!sprlshx__local80_14.spr_u2584__u2021_/* $VF was: spr▄‡ */().equals(this.spr_u2512__u00AC_/* $VF was: spr┒¬ */())) {
               throw new IllegalArgumentException();
            }
         default:
            sprqsh = this;
      }

      return sprqsh.spr_u253B__u233B_/* $VF was: spr┻⌻ */(sprlshx__local80_14, sprlshx__local80_14);
   }

   @Override
   public boolean spr_u2506__u233C_/* $VF was: spr┆⌼ */(BigInteger biginteger) {
      return biginteger != null && biginteger.signum() >= 0 && biginteger.bitLength() <= this.spr_u2588_/* $VF was: spr█ */();
   }

   public static BigInteger spr_u252A__u233C_/* $VF was: spr┪⌼ */(int i, int[] aint, BigInteger biginteger) {
      return new sprhrh(biginteger).spr_u2518__u203C_/* $VF was: spr┘‼ */(i, aint).spr_u2158__u203C_/* $VF was: spr⅘‼ */();
   }

   public sprlsh spr_u25A0__u233B_/* $VF was: spr■⌻ */(sprlsh sprlsh) {
      sprcyh sprcyh;
      boolean flag;
      if ((flag = (sprcyh = (sprcyh)sprlsh).spr_u2580__u233B_/* $VF was: spr▀⌻ */()) && 0 != sprcyh.spr_u2157__u2021_/* $VF was: spr⅗‡ */()) {
         return null;
      }

      int i = this.spr_u2588_/* $VF was: spr█ */();
      if (0 != (i & 1)) {
         sprlsh sprlshx = sprcyh.spr_u25CF__u2020_/* $VF was: spr●† */();
         return !flag && !sprlshx.spr_u2584__u2021_/* $VF was: spr▄‡ */().spr_u2020__u233C_/* $VF was: spr†⌼ */(sprlshx).spr_u2020__u233C_/* $VF was: spr†⌼ */(sprlsh).spr_u21AE_/* $VF was: spr↮ */()
            ? null
            : sprlshx;
      }

      if (sprlsh.spr_u21AE_/* $VF was: spr↮ */()) {
         return sprlsh;
      }

      sprlsh sprlshx = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(sprck.spr_u2020_);
      Random random = new Random();

      sprlsh sprlshxx;
      do {
         sprlsh sprlshxxx = this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(new BigInteger(i, random));
         sprlshxx = sprlshx;
         sprlsh sprlshxxxx = sprlsh;

         int j;
         for (int k = j = 1; k < i; k = j) {
            sprlsh sprlshxxxxx = sprlshxxxx.spr_u2584__u2021_/* $VF was: spr▄‡ */();
            sprlshxx = sprlshxx.spr_u2584__u2021_/* $VF was: spr▄‡ */().spr_u2020__u233C_/* $VF was: spr†⌼ */(sprlshxxxxx.spr_u244A__u233C_/* $VF was: spr⑊⌼ */(sprlshxxx));
            j++;
            sprlshxxxx = sprlshxxxxx.spr_u2020__u233C_/* $VF was: spr†⌼ */(sprlsh);
         }

         if (!sprlshxxxx.spr_u21AE_/* $VF was: spr↮ */()) {
            return null;
         }
      } while (sprlshxx.spr_u2584__u2021_/* $VF was: spr▄‡ */().spr_u2020__u233C_/* $VF was: spr†⌼ */(sprlshxx).spr_u21AE_/* $VF was: spr↮ */());

      return sprlshxx;
   }

   public boolean spr_u2440__u2030_/* $VF was: spr⑀‰ */() {
      return this.spr_u2031_ != null
         && this.spr_u2122_ != null
         && this.spr_u00AE_.spr_u224C_/* $VF was: spr≌ */()
         && (this.spr_u2046_.spr_u21AE_/* $VF was: spr↮ */() || this.spr_u2046_.spr_u224C_/* $VF was: spr≌ */());
   }

   private static BigInteger spr_u258E__u233B_(SecureRandom arg0, int arg1) {
      BigInteger var2;
      while((var2 = sprhdf.spr_u203B__u222D_(arg1, arg0)).signum() <= 0) {
      }

      return var2;
   }

   private static com.spire.presentation.packages.sprjd spr_u2507__u2030_(int arg0, int arg1, int arg2, int arg3) {
      int recoveredValue0 = (arg2 | arg3);
      if (recoveredValue0 != 0) {
         int[] recoveredValue1 = new int[5];
         recoveredValue1[0] = 0;
         recoveredValue1[1] = arg1;
         recoveredValue1[2] = arg2;
         recoveredValue1[3] = arg3;
         recoveredValue1[4] = arg0;
         int[] recoveredValue2 = recoveredValue1;
         com.spire.presentation.packages.sprik recoveredValue3 = com.spire.presentation.packages.sprrhh.spr_u215D__u203C_((int[])(recoveredValue2));
         return (com.spire.presentation.packages.sprjd)(recoveredValue3);
      } else {
         int[] recoveredValue4 = new int[3];
         recoveredValue4[0] = 0;
         recoveredValue4[1] = arg1;
         recoveredValue4[2] = arg0;
         int[] recoveredValue5 = recoveredValue4;
         com.spire.presentation.packages.sprik recoveredValue6 = com.spire.presentation.packages.sprrhh.spr_u215D__u203C_((int[])(recoveredValue5));
         return (com.spire.presentation.packages.sprjd)(recoveredValue6);
      }
   }
}
