package com.spire.presentation.packages;

public class sprhqg extends sprqqe {
   private int spr_u2026_;
   private byte[] spr_u203C_;
   private sprang spr_u201D_;
   private byte[] spr_u2031_;

   public sprang spr_u2157_/* $VF was: spr⅗ */() {
      return this.spr_u201D_;
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2026_;
   }

   public byte[] spr_u224B__u2327_/* $VF was: spr≋⌧ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm();
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u2026_));
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u203C_));
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u2031_));
      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprang(this.spr_u201D_.spr_u25A1__u2327_/* $VF was: spr□⌧ */(), this.spr_u201D_.spr_u2120__u2327_/* $VF was: spr℠⌧ */()));
      }

      return new sprcen(sprrvm);
   }

   public sprhqg(int i, byte[] abyte, byte[] abyte1, sprang sprang) {
      this.spr_u2026_ = i;
      this.spr_u203C_ = abyte;
      this.spr_u2031_ = abyte1;
      this.spr_u201D_ = sprang;
   }

   /** @deprecated */
   public sprhqg(sprszm sprszm) {
      this.spr_u2026_ = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0)).spr_u2122__u232E_/* $VF was: spr™⌮ */();
      if (this.spr_u2026_ != 0) {
         throw new IllegalArgumentException(sprfkba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017,\u0010'\u0001-\u0005,\u000b8\u0007&B4\u00070\u0011+\r,"));
      }

      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(1)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(2)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
      if (sprszm.spr_u2339_/* $VF was: spr⌹ */() == 4) {
         this.spr_u201D_ = sprang.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(3));
      }
   }

   public static sprhqg spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprhqg) {
         return (sprhqg)object;
      } else {
         return object != null ? new sprhqg(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public byte[] spr_u2509__u2327_/* $VF was: spr┉⌧ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public sprhqg(int i, byte[] abyte, byte[] abyte1) {
      this(i, abyte, abyte1, null);
   }
}
