package com.spire.presentation.packages;

public class sprzzca extends sprcuca {
   private final sprlc spr_u2031_ = new sprfmd();

   @Deprecated
   @Override
   public sprt spr_u2122__u2031_/* $VF was: spr™‱ */(int i) {
      return this.spr_u257D__u2030_/* $VF was: spr╽‰ */(i);
   }

   public sprt spr_u2540__u215A_/* $VF was: spr╀⅚ */(String s, int i, int j) {
      i /= 8;
      j /= 8;
      byte[] abyte = this.spr_u2031__u2447_/* $VF was: spr‱⑇ */(i + j);
      sprnld sprnld = sprobda.spr_u2046__u215B_/* $VF was: spr⁆⅛ */(s, abyte, 0, i);
      return new sprnjd(sprnld, abyte, i, j);
   }

   public sprt spr_u222D__u215B_/* $VF was: spr∭⅛ */(String s, int i) {
      i /= 8;
      byte[] abyte = this.spr_u2031__u2447_/* $VF was: spr‱⑇ */(i);
      return sprobda.spr_u2046__u215B_/* $VF was: spr⁆⅛ */(s, abyte, 0, i);
   }

   @Override
   public void spr_u2508__u2031_/* $VF was: spr┈‱ */(byte[] abyte, byte[] abyte1, int i) {
      super.spr_u2508__u2031_/* $VF was: spr┈‱ */(abyte, abyte1, 1);
   }

   @Override
   public sprt spr_u257D__u2030_/* $VF was: spr╽‰ */(int i) {
      i /= 8;
      byte[] abyte = this.spr_u2031__u2447_/* $VF was: spr‱⑇ */(i);
      return new sprnld(abyte, 0, i);
   }

   @Override
   public void spr_u2517__u2447_/* $VF was: spr┗⑇ */(byte[] abyte, byte[] abyte1) {
      super.spr_u2508__u2031_/* $VF was: spr┈‱ */(abyte, abyte1, 1);
   }

   @Deprecated
   @Override
   public sprt spr_u222F__u2030_/* $VF was: spr∯‰ */(int i, int j) {
      i /= 8;
      j /= 8;
      byte[] abyte = this.spr_u2031__u2447_/* $VF was: spr‱⑇ */(i + j);
      return new sprnjd(new sprnld(abyte, 0, i), abyte, i, j);
   }

   private byte[] spr_u2031__u2447_(int arg0) {
      sprzzca var10000 = this;
      byte[] var10001 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_()];
      boolean var10003 = true;
      byte[] var2 = var10001;
      var10001 = new byte[arg0];
      var10003 = true;
      byte[] var3 = var10001;
      int var4 = 0;

      while(true) {
         var10000.spr_u2031_.spr_u2449_(this.spr_u2522_(), 0, this.spr_u2522_().length);
         this.spr_u2031_.spr_u2449_(this.spr_u2501__u2031_(), 0, this.spr_u2501__u2031_().length);
         this.spr_u2031_.spr_u257E_(var2, 0);
         int var5 = arg0 > var2.length ? var2.length : arg0;
         sprvvja.spr_u2026__u2449__uFEFF__u2014_(sprvvja.spr_u2243__u2158_(var2), 0, sprvvja.spr_u2243__u2158_(var3), var4, var5);
         var4 += var5;
         if ((arg0 -= var5) == 0) {
            return var3;
         }

         this.spr_u2031_.spr_u2504_();
         this.spr_u2031_.spr_u2449_(var2, 0, var2.length);
         var10000 = this;
      }
   }
}
