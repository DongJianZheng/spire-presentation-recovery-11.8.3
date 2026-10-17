package com.spire.presentation.packages;

@sprtea
public abstract class sprvjn implements Cloneable {
   private sprkmn spr_u2031_;

   public abstract void spr_u2591__u2509_/* $VF was: spr░┉ */(sprsmn sprsmn);

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   @sprtea
   public sprvjn spr_u2446__u2509_/* $VF was: spr⑆┉ */() {
      return this.spr_u222F__u2026_/* $VF was: spr∯… */() != null ? this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u258B__u2509_/* $VF was: spr▋┉ */(this) : null;
   }

   public sprkmn spr_u222F__u2026_/* $VF was: spr∯… */() {
      return this.spr_u2031_;
   }

   @sprtea
   public sprvjn spr_u2122__u250A_/* $VF was: spr™┊ */() {
      return this.spr_u222F__u2026_/* $VF was: spr∯… */() != null ? this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2541__u2509_/* $VF was: spr╁┉ */(this) : null;
   }

   public void spr_u251F__u2509_/* $VF was: spr┟┉ */(sprkmn sprkmn) {
      this.spr_u2031_ = sprkmn;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3;
      int k1 = 5 << 4 ^ 5;
      int l1 = (2 ^ 5) << 3 ^ 3 ^ 5;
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

   public sprvjn spr_u2547__u2509_/* $VF was: spr╇┉ */() {
      return (sprvjn)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }
}
