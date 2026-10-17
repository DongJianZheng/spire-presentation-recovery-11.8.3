package com.spire.presentation.packages;

@sprtea
public class sprjqo extends sprwpo {
   private int spr_u2031_;

   @Override
   public void spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo sprruo) {
      int k = 0;
      sprruo.spr_u251B__u2517_/* $VF was: spr┛┗ */(12);
      sprruo.spr_u251B__u2517_/* $VF was: spr┛┗ */(0);
      sprruo.spr_u2536__u2517_/* $VF was: spr┶┗ */(16 + 12 * this.spr_u3180__u251D_/* $VF was: sprㆀ┝ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */());
      sprruo.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2031_);
      sprruo.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u3180__u251D_/* $VF was: sprㆀ┝ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */());

      for (int i = 0; k < this.spr_u3180__u251D_/* $VF was: sprㆀ┝ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k = i) {
         int j = this.spr_u3180__u251D_/* $VF was: sprㆀ┝ */().spr_u2153__u2326_/* $VF was: spr⅓⌦ */(i);
         int l = (Integer)this.spr_u3180__u251D_/* $VF was: sprㆀ┝ */().spr_u253C__u250D_/* $VF was: spr┼┍ */(i);
         i++;
         sprruo.spr_u2536__u2517_/* $VF was: spr┶┗ */(j);
         sprruo.spr_u2536__u2517_/* $VF was: spr┶┗ */(j);
         sprruo.spr_u2536__u2517_/* $VF was: spr┶┗ */(l);
      }
   }

   public static sprjqo spr_u2583__u251D_/* $VF was: spr▃┝ */(sprmzo sprmzo, spruxo spruxo) {
      sprmzo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(spruxo.spr_u25A6_/* $VF was: spr▦ */());
      int i = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
      sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
      sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      int j = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      int k = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      sprdsp sprdsp = new sprdsp();
      int l = 0;

      for (int j2 = l; j2 < k; j2 = ++l) {
         int i1 = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
         int j1 = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
         int k1 = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
         if (i1 > j1 || i1 < 0 || k1 < 0) {
            throw new IllegalStateException(
               sprvzb.spr_u2156__u201C_/* $VF was: spr⅖“ */("1c\u000el\u0014d\u001c->b\n`\u0019yI?X*\u001b`\u0019}_-\fl\u001aa\u001d-\u001dc\f\u007f\u0001#")
            );
         }

         int l1;
         for (int i2 = l1 = i1; i2 <= j1; i2 = l1) {
            sprdsp.spr_u222F__u2506_/* $VF was: spr∯┆ */(l1, k1);
            l1++;
            k1++;
         }
      }

      sprdsp.spr_u222F__u2506_/* $VF was: spr∯┆ */(65535, 0);
      return new sprjqo(spruxo.spr_u2542__u251D_/* $VF was: spr╂┝ */(), spruxo.spr_u2545__u251D_/* $VF was: spr╅┝ */(), sprdsp, j);
   }

   public sprjqo(int i, int j, sprdsp sprdsp, int k) {
      super(i, j, sprdsp);
      this.spr_u2031_ = k;
   }

   public int spr_u2589__u2509_/* $VF was: spr▉┉ */() {
      return this.spr_u2031_;
   }
}
