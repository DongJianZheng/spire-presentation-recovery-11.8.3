package com.spire.presentation.packages;

public abstract class sprvlca {
   private Object spr_u2026_;
   private final int spr_u203C_;
   public static final sprvlca spr_u201D_ = spr_u2543__u2583_/* $VF was: spr╃▃ */(null);
   private final int spr_u2031_;

   public int spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u2031_;
   }

   public abstract long spr_u252F__u2013_/* $VF was: spr┯– */();

   public static sprvlca spr_u232D__u2159_/* $VF was: spr⌭⅙ */(long i) {
      int j = (int)(i >> 32);
      int k = (int)i;
      return sprhrca.spr_u25A2__u2159_/* $VF was: spr▢⅙ */(sprbpca.spr_u2534_/* $VF was: spr┴ */(j), j, k);
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      } else if (object != null && this.getClass() == object.getClass()) {
         sprvlca sprvlca = (sprvlca)object;
         return this.spr_u203C_ == sprvlca.spr_u203C_ && (this.spr_u2026_ == null ? sprvlca.spr_u2026_ == null : this.spr_u2026_ == sprvlca.spr_u2026_);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Long.valueOf(this.spr_u2109__u2158_/* $VF was: spr℉⅘ */()).hashCode();
   }

   public Object spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u2026_;
   }

   public long spr_u2109__u2158_/* $VF was: spr℉⅘ */() {
      return spr_u25A1__u2158_/* $VF was: spr□⅘ */(this.spr_u2447_/* $VF was: spr⑇ */(), this.spr_u257B__u00A7_/* $VF was: spr╻§ */());
   }

   public int spr_u257B__u00A7_/* $VF was: spr╻§ */() {
      return this.spr_u203C_;
   }

   public static long spr_u25A1__u2158_/* $VF was: spr□⅘ */(int i, int j) {
      return (long)i << 32 | j;
   }

   public sprrgja spr_u3020__u2158_/* $VF was: spr〠⅘ */() {
      return new sprrgja(this);
   }

   public static sprvlca spr_u2588__u2158_/* $VF was: spr█⅘ */(Object object, int i) {
      int j = object == null ? 0 : sprbpca.spr_u2504__u2159_/* $VF was: spr┄⅙ */(object);
      return sprhrca.spr_u25A2__u2159_/* $VF was: spr▢⅙ */(object, j, i);
   }

   public sprvlca(Object object, int i, int j) {
      this.spr_u2026_ = object;
      this.spr_u2031_ = i;
      this.spr_u203C_ = j;
   }

   public static sprvlca spr_u2543__u2583_/* $VF was: spr╃▃ */(Object object) {
      return spr_u2588__u2158_/* $VF was: spr█⅘ */(object, 0);
   }

   public void spr_u2502__u2159_/* $VF was: spr│⅙ */() {
      sprbpca.spr_u2584__u2159_/* $VF was: spr▄⅙ */(this.spr_u2031_);
   }
}
