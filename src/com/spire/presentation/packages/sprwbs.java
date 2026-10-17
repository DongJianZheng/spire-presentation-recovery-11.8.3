package com.spire.presentation.packages;

public abstract class sprwbs {
   private sprjqs spr_u2031_;

   public static double spr_u257D__u2543_/* $VF was: spr╽╃ */(double d0, double d1, double d2) {
      return d0 * Math.cos(Math.atan2(d2, d1));
   }

   public static double spr_u3180__u2543_/* $VF was: sprㆀ╃ */(double d0, double d1) {
      return Math.atan2(d1, d0) * 60000.0 * 180.0 / Math.PI;
   }

   public static double spr_u2543__u2543_/* $VF was: spr╃╃ */(double d0, double d1) {
      return d0 * Math.tan(d1 * Math.PI / 1.08E7);
   }

   public static double spr_u201C__u2544_/* $VF was: spr“╄ */(double d0, double d1, double d2) {
      return d0 > 0.0 ? d1 : d2;
   }

   public sproda spr_u2555__u253C_/* $VF was: spr╕┼ */() {
      if (null == this.spr_u2031_) {
         this.spr_u2031_ = new sprjqs();
         this.spr_u2508__u2544_/* $VF was: spr┈╄ */(this.spr_u2031_);
      }

      return this.spr_u2031_;
   }

   public void spr_u232C__u2543_/* $VF was: spr⌬╃ */() {
      this.spr_u2031_ = null;
   }

   public static double spr_u2243__u2543_/* $VF was: spr≃╃ */(double d0, double d1, double d2) {
      return Math.sqrt(d0 * d0 + d1 * d1 + d2 * d2);
   }

   public static double spr_u2510__u2544_/* $VF was: spr┐╄ */(double d0, double d1) {
      return d0 * Math.cos(d1 * Math.PI / 1.08E7);
   }

   public static double spr_u2102__u2543_/* $VF was: sprℂ╃ */(double d0, double d1, double d2) {
      if (d1 < d0) {
         return d0;
      } else {
         return d1 > d2 ? d2 : d1;
      }
   }

   public static double spr_u251C__u2544_/* $VF was: spr├╄ */(double d0, double d1, double d2) {
      return (d0 + d1) / d2;
   }

   public static double spr_u322C__u20DD__u2543_/* $VF was: spr㈬⃝╃ */(double d0, double d1, double d2) {
      return d0 * Math.sin(Math.atan2(d2, d1));
   }

   public static double spr_u2444__u2543_/* $VF was: spr⑄╃ */(double d0, double d1, double d2) {
      return d0 * d1 / d2;
   }

   public static double spr_u322D__u20DF__u2543_/* $VF was: spr㈭⃟╃ */(double d0, double d1) {
      return d0 * Math.sin(d1 * Math.PI / 1.08E7);
   }

   public static double spr_u2553__u2543_/* $VF was: spr╓╃ */(double d0, double d1, double d2) {
      return d0 + d1 - d2;
   }

   public void spr_u2508__u2544_/* $VF was: spr┈╄ */(sprkfa sprkfa) {
   }
}
