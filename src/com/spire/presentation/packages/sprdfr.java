package com.spire.presentation.packages;

public class sprdfr extends sprver {
   private int spr_u201D_;
   public static sprdfr spr_u2031_ = new sprdfr(0);

   public sprdfr(int i) {
      this.spr_u201D_ = i;
   }

   @Override
   public String toString() {
      return Integer.toString(this.spr_u201D_);
   }

   public static boolean spr_u2440__u2538_/* $VF was: spr⑀┸ */(sprdfr sprdfr, Object object) {
      return sprdfr != null ? !sprdfr.equals(object) : object != null;
   }

   public int spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   public static boolean spr_u21A0__u2538_/* $VF was: spr↠┸ */(sprdfr sprdfr, Object object) {
      return sprdfr != null ? sprdfr.equals(object) : object == null;
   }

   @Override
   public boolean equals(Object object) {
      sprdfr a;
      return (a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprdfr.class)) != null ? this.spr_u201D_ == a.spr_u201D_ : false;
   }

   public void spr_u224C__u252C_/* $VF was: spr≌┬ */(int i) {
      this.spr_u201D_ = i;
   }

   @Override
   public int hashCode() {
      return this.spr_u201D_;
   }
}
