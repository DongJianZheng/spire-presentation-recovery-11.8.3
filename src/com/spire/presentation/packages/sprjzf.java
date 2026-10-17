package com.spire.presentation.packages;

public class sprjzf extends spracg {
   private final sprjdg spr_u2031_;

   public sprjzf(sprovf sprovf, byte[] abyte) {
      super(false, sprovf);
      int i = sprovf.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      if (abyte.length != 2 * i) {
         throw new IllegalArgumentException(
            sprdmo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "M\u0002_\u001bT\u0014\u001d\u001cX\u000e\u001d\u0012S\u0014R\u0013T\u0019ZWY\u0018X\u0004\u001d\u0019R\u0003\u001d\u001a\\\u0003^\u001f\u001d\u0007\\\u0005\\\u001aX\u0003X\u0005N"
            )
         );
      }

      this.spr_u2031_ = new sprjdg(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 0, i), sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, i, 2 * i));
   }

   public sprjzf(sprovf sprovf, sprjdg sprjdg) {
      super(false, sprovf);
      this.spr_u2031_ = sprjdg;
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      return sproze.spr_u2584__u201D_/* $VF was: spr▄” */(this.spr_u25D1_/* $VF was: spr◑ */().spr_u2018_/* $VF was: spr‘ */(), this.spr_u2031_.spr_u201D_, this.spr_u2031_.spr_u2031_);
   }

   public byte[] spr_u2531__u2042_/* $VF was: spr┱⁂ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_.spr_u2031_);
   }

   public byte[] spr_u222E__u2031_/* $VF was: spr∮‱ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_.spr_u201D_);
   }
}
