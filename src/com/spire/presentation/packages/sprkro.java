package com.spire.presentation.packages;

@sprtea
public class sprkro {
   private sprbvo spr_u2020_;
   private sprgeja spr_u2026_;
   private int spr_u203C_;
   private sprsuo spr_u201D_;
   private sprgeja spr_u2031_;

   @sprtea
   public void spr_u3181__u251A_/* $VF was: sprㆁ┚ */(sprgeja sprgeja) {
      this.spr_u2031_ = sprgeja;
   }

   @sprtea
   public sprbvo spr_u322B__u20E1__u251A_/* $VF was: spr㈫⃡┚ */() {
      return this.spr_u2020_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 2;
      int k1 = 4 << 3 ^ 3;
      int l1 = 4 << 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   @sprtea
   public void spr_u252D__u2517_/* $VF was: spr┭┗ */(sprgeja sprgeja) {
      this.spr_u2026_ = sprgeja;
   }

   @sprtea
   public void spr_u2533__u2517_/* $VF was: spr┳┗ */(sprsuo sprsuo) {
      this.spr_u201D_ = sprsuo;
   }

   @sprtea
   public sprgeja spr_u233C__u2517_/* $VF was: spr⌼┗ */() {
      return this.spr_u2026_;
   }

   @sprtea
   public sprgeja spr_u2589__u251A_/* $VF was: spr▉┚ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public sprsuo spr_u254B__u2517_/* $VF was: spr╋┗ */() {
      return this.spr_u201D_;
   }

   public sprkro() {
      this.spr_u2026_ = sprgeja.spr_u2031_;
      this.spr_u2031_ = sprgeja.spr_u2031_;
   }

   @sprtea
   public int spr_u253A__uFE34_/* $VF was: spr┺︴ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public void spr_u2243__u2517_/* $VF was: spr≃┗ */(int i) {
      this.spr_u203C_ = i;
   }

   @sprtea
   public void spr_u2503__u2517_/* $VF was: spr┃┗ */(sprbvo sprbvo) {
      this.spr_u2020_ = sprbvo;
   }
}
