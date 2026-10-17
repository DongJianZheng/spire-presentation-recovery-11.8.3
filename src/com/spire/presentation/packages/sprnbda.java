package com.spire.presentation.packages;

public abstract class sprnbda implements sprmca {
   public sprwko spr_u201D_;
   public sprpjo spr_u2031_;

   public void spr_u253B__u215A_/* $VF was: spr┻⅚ */(char[] achar, int i, int j, byte[] abyte, int k) {
      if (achar == null) {
         throw new sprkyja(sprprn.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u007f`er"));
      }

      if (abyte == null) {
         throw new sprkyja(sprrsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("5m#q$"));
      }

      if (i >= 0 && i <= achar.length) {
         if (j < 0 || j > achar.length - i) {
            throw new sprawja(sprprn.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u007f`eBxtyu"), sprrsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("U%s\u0005u9s2K\u0016f%u."));
         } else if (k < 0 || k > abyte.length) {
            throw new sprawja(sprprn.spr_u2156__u201C_/* $VF was: spr⅖“ */("cnurHyery"), sprrsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("U%s\u0005u9s2K\u0016f%u."));
         }
      } else {
         throw new sprawja(sprprn.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u007f`eHyery"), sprrsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("U%s\u0005u9s2K\u0016f%u."));
      }
   }

   public sprnbda(sprwko sprwko) {
      this.spr_u201D_ = sprwko;
      this.spr_u2031_ = sprwko.spr_u2018__u2519_/* $VF was: spr‘┙ */();
   }

   @Override
   public int spr_u232B__u2019_/* $VF was: spr⌫’ */(char[] achar, int i, int j, byte[] abyte, int k) {
      return this.spr_u2243__u2019_/* $VF was: spr≃’ */(achar, i, j, abyte, k, true);
   }

   public sprtuca spr_u2524__u215A_/* $VF was: spr┤⅚ */(char[] achar, int i, int j, byte[] abyte, int k, boolean l) {
      return new sprtuca(achar, i, j, abyte, k, (boolean)l);
   }

   public abstract int spr_u21A1__u215B_/* $VF was: spr↡⅛ */(int i);

   @Override
   public int spr_u253E__u2018_/* $VF was: spr┾‘ */(char[] achar, int i, int j) {
      return this.spr_u251D__u2018_/* $VF was: spr┝‘ */(achar, i, j, true);
   }

   @Override
   public int spr_u251D__u2018_/* $VF was: spr┝‘ */(char[] achar, int i, int j, boolean k) {
      byte[] abyte1 = new byte[this.spr_u21A1__u215B_/* $VF was: spr↡⅛ */(j)];
      boolean flag = true;
      byte[] abyte = abyte1;
      return this.spr_u2243__u2019_/* $VF was: spr≃’ */(achar, i, j, abyte, 0, (boolean)k);
   }

   public abstract void spr_u215B__u215A_/* $VF was: spr⅛⅚ */(sprtuca sprtuca);

   @Override
   public int spr_u2243__u2019_/* $VF was: spr≃’ */(char[] achar, int i, int j, byte[] abyte, int k, boolean l) {
      this.spr_u253B__u215A_/* $VF was: spr┻⅚ */(achar, i, j, abyte, k);
      if (j == 0) {
         return 0;
      }

      sprtuca sprtucax;
      sprtuca sprtucax__local66_15 = sprtucax = this.spr_u2524__u215A_/* $VF was: spr┤⅚ */(achar, i, j, abyte, k, (boolean)l);

      while (sprtucax__local66_15.spr_u2020_ < sprtucax__local66_15.spr_u203C_) {
         sprtucax__local66_15 = sprtucax__local66_15;
         this.spr_u215B__u215A_/* $VF was: spr⅛⅚ */(sprtucax__local66_15);
      }

      this.spr_u2109__u2159_/* $VF was: spr℉⅙ */(sprtucax__local66_15);
      return sprtucax__local66_15.spr_u201D_ - k;
   }

   public void spr_u2109__u2159_/* $VF was: spr℉⅙ */(sprtuca sprtuca) {
   }
}
