package com.spire.presentation.packages;

public class sprcvf extends spracg {
   public final sprjdg spr_u201D_;
   public final sprawf spr_u2031_;

   public byte[] spr_u222E__u2031_/* $VF was: spr∮‱ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_.spr_u2031_);
   }

   public sprcvf(sprovf sprovf, byte[] abyte, byte[] abyte1, byte[] abyte2, byte[] abyte3) {
      super(true, sprovf);
      this.spr_u2031_ = new sprawf(abyte, abyte1);
      this.spr_u201D_ = new sprjdg(abyte2, abyte3);
   }

   public byte[] spr_u3020__u21A1_/* $VF was: spr〠↡ */() {
      return sproze.spr_u2584__u201D_/* $VF was: spr▄” */(this.spr_u25D1_/* $VF was: spr◑ */().spr_u2018_/* $VF was: spr‘ */(), this.spr_u201D_.spr_u201D_, this.spr_u201D_.spr_u2031_);
   }

   public byte[] spr_u2157_/* $VF was: spr⅗ */() {
      return sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(this.spr_u201D_.spr_u201D_, this.spr_u201D_.spr_u2031_);
   }

   public byte[] spr_u2531__u2042_/* $VF was: spr┱⁂ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_.spr_u2031_);
   }

   public sprcvf(sprovf sprovf, sprawf sprawf, sprjdg sprjdg) {
      super(true, sprovf);
      this.spr_u2031_ = sprawf;
      this.spr_u201D_ = sprjdg;
   }

   public byte[] spr_u2243__u2022_/* $VF was: spr≃• */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_.spr_u201D_);
   }

   public byte[] spr_u250F__u222F_/* $VF was: spr┏∯ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_.spr_u201D_);
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      byte[][] abyte = new byte[5][];
      boolean flag = true;
      abyte[0] = this.spr_u25D1_/* $VF was: spr◑ */().spr_u2018_/* $VF was: spr‘ */();
      abyte[1] = this.spr_u2031_.spr_u2031_;
      abyte[2] = this.spr_u2031_.spr_u201D_;
      abyte[3] = this.spr_u201D_.spr_u201D_;
      abyte[4] = this.spr_u201D_.spr_u2031_;
      return sproze.spr_u2551__u2046_/* $VF was: spr║⁆ */(abyte);
   }

   public sprcvf(sprovf sprovf, byte[] abyte) {
      super(true, sprovf);
      int i = sprovf.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      if (abyte.length != 4 * i) {
         throw new IllegalArgumentException(
            sprwzq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0015,\f(\u0004*\u0000~\u000e;\u001c~\u00000\u00061\u00017\u000b9E:\n;\u0016~\u000b1\u0011~\b?\u0011=\r~\u0015?\u0017?\b;\u0011;\u0017-"
            )
         );
      }

      this.spr_u2031_ = new sprawf(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 0, i), sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, i, 2 * i));
      this.spr_u201D_ = new sprjdg(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 2 * i, 3 * i), sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 3 * i, 4 * i));
   }
}
