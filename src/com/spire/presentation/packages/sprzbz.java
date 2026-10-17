package com.spire.presentation.packages;

public class sprzbz extends sprrys {
   public static final int spr_u201D_ = 4057;

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4057;
   }

   public void spr_u2511__u2587_/* $VF was: spr┑▇ */(String s) {
      this.spr_u250C__u2588_/* $VF was: spr┌█ */((short)2, s);
   }

   public String spr_u258E__u2587_/* $VF was: spr▎▇ */() {
      return this.spr_u222F__u2588_/* $VF was: spr∯█ */((short)1);
   }

   private String spr_u222F__u2588_/* $VF was: spr∯█ */(short instance) {
      for (Object value : this.spr_u2031_) {
         if (value instanceof sprxez && ((sprxez)value).spr_u2591__u2543_() == instance) return ((sprxez)value).spr_u2327_();
      }
      return "";
   }

   private void spr_u250C__u2588_/* $VF was: spr┌█ */(short instance, String value) {
      for (Object item : this.spr_u2031_) {
         if (item instanceof sprxez && ((sprxez)item).spr_u2591__u2543_() == instance) {
            ((sprxez)item).spr_u25A2__u2530_(value);
            return;
         }
      }
      sprovja.spr_u2122__u2446__uFEFF__u2014_(this.spr_u2031_, new sprxez(value, instance));
   }

   public sprzbz(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public void spr_u00A9__u2590_/* $VF was: spr©▐ */(String s) {
      this.spr_u250C__u2588_/* $VF was: spr┌█ */((short)0, s);
   }

   public sprzbz() {
      this.spr_u2026_ = 4057;
   }

   public String spr_u25A2__u258F_/* $VF was: spr▢▏ */() {
      return this.spr_u222F__u2588_/* $VF was: spr∯█ */((short)0);
   }

   public sprwbz spr_u250F__u258F_/* $VF was: spr┏▏ */() {
      return (sprwbz)this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(4058);
   }

   public void spr_u254B__u2587_/* $VF was: spr╋▇ */(String s) {
      this.spr_u250C__u2588_/* $VF was: spr┌█ */((short)1, s);
   }

   public String spr_u25A1__u2587_/* $VF was: spr□▇ */() {
      return this.spr_u222F__u2588_/* $VF was: spr∯█ */((short)2);
   }
}
