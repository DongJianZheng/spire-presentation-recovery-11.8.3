package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PublicKey;
import java.security.Signature;

public class sprkxg implements sprid {
   public final spravg spr_u2031_;

   private int spr_u203C_;
   private int spr_u201D_;

   public sprkxg(spravg spravg, int i, int j) {
      this.spr_u2031_ = spravg;
      this.spr_u201D_ = i;
      this.spr_u203C_ = j;
   }

   @Override
   public spreg spr_u2020__u2013_/* $VF was: spr†– */(sprvbh sprvbh) throws sprtqg {
      Signature signature = spravg.spr_u251D__u232B_/* $VF was: spr┝⌫ */(this.spr_u2031_).spr_u2155__u2326_/* $VF was: spr⅕⌦ */(this.spr_u201D_, this.spr_u203C_);
      sprsm sprsm = spravg.spr_u2541__u2326_/* $VF was: spr╁⌦ */(this.spr_u2031_).spr_u2535__u2013_/* $VF was: spr┵– */().spr_u2534_/* $VF was: spr┴ */(this.spr_u203C_);
      PublicKey publickey = spravg.spr_u2509__u2326_/* $VF was: spr┉⌦ */(this.spr_u2031_).spr_u2527__u2326_/* $VF was: spr┧⌦ */(sprvbh);

      try {
         signature.initVerify(publickey);
      } catch (InvalidKeyException invalidkeyexception) {
         throw new sprtqg(sprgkz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001/\u001e \u0004(\fa\u0003$\u0011o"), invalidkeyexception);
      }

      return new sprxqg(this, sprvbh, publickey, signature, sprsm);
   }

   public static int spr_u2512__u2326_(sprkxg arg0) {
      return arg0.spr_u201D_;
   }

   public static int spr_u258E__u2326_(com.spire.presentation.packages.sprkxg arg0) {
      int recoveredValue0 = arg0.spr_u203C_;
      return recoveredValue0;
   }
}
