package com.spire.presentation.packages;


import com.spire.presentation.packages.sprck;
import com.spire.presentation.packages.sprcwh;
import com.spire.presentation.packages.spreuh;
import com.spire.presentation.packages.sprpg;
import com.spire.presentation.packages.sprpk;
import com.spire.presentation.packages.sprzxh;
import com.spire.presentation.packages.sprzyh;
import java.math.BigInteger;

public abstract class sprqvh {
   public static final String spr_u2031_ = "bc_endo";

   public static spreuh spr_u25D0__u233B_/* $VF was: spr◐⌻ */(sprpg sprpg, spreuh spreuh) {
      return ((sprcwh)spreuh.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u250B__u233C_/* $VF was: spr┋⌼ */(spreuh, "bc_endo", new sprzxh(sprpg, spreuh))).spr_u2523__u233C_/* $VF was: spr┣⌼ */();
   }

   public static BigInteger[] spr_u2476__u233B_/* $VF was: spr⑶⌻ */(sprzyh sprzyh, BigInteger biginteger) {
      int i = sprzyh.spr_u25CF__u203B_/* $VF was: spr●※ */();
      BigInteger biginteger1 = spr_u2109__u203C_/* $VF was: spr℉‼ */(biginteger, sprzyh.spr_u2120__u203C_/* $VF was: spr℠‼ */(), i);
      BigInteger biginteger2 = spr_u2109__u203C_/* $VF was: spr℉‼ */(biginteger, sprzyh.spr_u25A1__u203C_/* $VF was: spr□‼ */(), i);
      BigInteger biginteger3 = biginteger.subtract(
         biginteger1.multiply(sprzyh.spr_u252B__u233C_/* $VF was: spr┫⌼ */()).add(biginteger2.multiply(sprzyh.spr_u250C__u233B_/* $VF was: spr┌⌻ */()))
      );
      BigInteger biginteger4 = biginteger1.multiply(sprzyh.spr_u2591__u233B_/* $VF was: spr░⌻ */()).add(biginteger2.multiply(sprzyh.spr_uFE3B__u233C_/* $VF was: spr︻⌼ */())).negate();
      BigInteger[] abiginteger = new BigInteger[2];
      boolean flag = true;
      abiginteger[0] = biginteger3;
      abiginteger[1] = biginteger4;
      return abiginteger;
   }

   private static /* synthetic */ BigInteger spr_u2109__u203C_(BigInteger arg0, BigInteger arg1, int arg2) {
        boolean bl = arg1.signum() < 0;
        BigInteger bigInteger = arg0.multiply(arg1.abs());
        boolean bl2 = bigInteger.testBit(arg2 - 1);
        bigInteger = bigInteger.shiftRight(arg2);
        if (bl2) {
            bigInteger = bigInteger.add(sprck.spr_u2031_);
        }
        if (bl) {
            return bigInteger.negate();
        }
        return bigInteger;
    }
}
