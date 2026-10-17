package com.spire.presentation.packages;

@sprtea
public class sprpeo implements sprrt {
   private sprisp spr_u203C_;
   private int spr_u201D_;
   private sprgeja spr_u2031_;

   @Override
   public int spr_u2583_/* $VF was: spr▃ */() {
      return 4;
   }

   @sprtea
   public void spr_u2531__u2513_/* $VF was: spr┱┓ */(sprhio sprhio) {
      sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      int i = sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2031_ = sprhio.spr_u257F__u2514_/* $VF was: spr╿└ */();
      this.spr_u203C_.spr_u222D_/* $VF was: spr∭ */();
      int j = 0;

      for (int k = j; k < i; k = j) {
         j++;
         this.spr_u203C_.spr_u253F__u2521_/* $VF was: spr┿┡ */(sprhio.spr_u257F__u2514_/* $VF was: spr╿└ */());
      }
   }

   @sprtea
   public void spr_u322F__u20E0__u2513_/* $VF was: spr㈯⃠┓ */(sprgeja sprgeja) {
      this.spr_u2031_ = sprgeja;
   }

   @sprtea
   public sprisp spr_u2530__u2513_/* $VF was: spr┰┓ */() {
      return this.spr_u203C_;
   }

   public sprpeo() {
      this.spr_u2031_ = sprgeja.spr_u2031_;
      this.spr_u203C_ = new sprisp();
   }

   @sprtea
   public sprgeja spr_u2122__u2013_/* $VF was: spr™– */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2555__u00A9_/* $VF was: spr╕© */(int i) {
      this.spr_u201D_ = i;
   }

   @Override
   public int spr_u2157__u00AC_/* $VF was: spr⅗¬ */() {
      return this.spr_u201D_;
   }

   @sprtea
   public void spr_u2554__u2513_/* $VF was: spr╔┓ */(sprkko sprkko) {
      try {
         sprkko.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         sprkko.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         sprkko.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
         sprkko.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         short short1 = sprkko.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         sprkko.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         this.spr_u2031_ = sprkko.spr_u2516__u2518_/* $VF was: spr┖┘ */();
         this.spr_u203C_.spr_u222D_/* $VF was: spr∭ */();
         int i = 0;

         while (i < short1) {
            int j = sprkko.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
            int k = sprkko.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
            int l = sprkko.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;

            int i1;
            for (int l1 = i1 = 0; l1 < j / 2; l1 = i1) {
               int j1 = sprkko.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
               int k1 = sprkko.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
               float f = j1;
               float f1 = k;
               float f2 = k1 - j1;
               int i2 = l - k;
               i1++;
               this.spr_u203C_.spr_u253F__u2521_/* $VF was: spr┿┡ */(new sprgeja(f, f1, f2, i2));
            }

            i++;
            sprkko.spr_u201C__u2514_/* $VF was: spr“└ */();
         }
      } catch (Exception exception) {
      }
   }
}
