package com.spire.presentation.packages;

public class sprbfz extends sprrys {
   public static final int spr_u201D_ = 12000;

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 12000;
   }

   public String spr_u2555__u2509_/* $VF was: spr╕┉ */() {
      return this.spr_u222F__u2588_/* $VF was: spr∯█ */((short)0);
   }

   public String spr_u257C__u2578_/* $VF was: spr╼╸ */() {
      return this.spr_u222F__u2588_/* $VF was: spr∯█ */((short)2);
   }

   public sprbfz(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u222F__u2588_/* $VF was: spr∯█ */((short)1);
   }

   public sprbfz() {
      this.spr_u2026_ = 12000;
   }

   public sprhwy spr_u2120__u2500_/* $VF was: spr℠─ */() {
      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(12001), sprhwy.class);
   }

   private String spr_u222F__u2588_(short instance) {
      int a;
      for(int var10000 = a = 0; var10000 < this.spr_u2031_.size(); var10000 = a) {
         if (this.spr_u2031_.get(a) instanceof sprxez && ((sprxez)this.spr_u2031_.get(a)).spr_u2591__u2543_() == instance) {
            return ((sprxez)this.spr_u2031_.get(a)).spr_u2327_();
         }

         ++a;
      }

      return "";
   }
}
