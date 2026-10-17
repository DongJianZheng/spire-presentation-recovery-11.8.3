package com.spire.presentation.packages;

@sprtea
public class sprpmn {
   private sprakn spr_u2020_;
   private int[] spr_u2026_;
   private int[] spr_u203C_;
   private int[] spr_u201D_;
   private int[] spr_u2031_;

   @sprtea
   public sprekn spr_u2538__u2507_/* $VF was: spr┸┇ */(int i) {
      return this.spr_u2031_[i] == -1 ? null : sprakn.spr_u222B__u2509_/* $VF was: spr∫┉ */(this.spr_u2020_)[this.spr_u2031_[i]];
   }

   @sprtea
   public float spr_u2444__u2508_/* $VF was: spr⑄┈ */(int i) {
      return this.spr_u2026_[i] == -1 ? 0.0F : sprakn.spr_u2102__u2508_/* $VF was: sprℂ┈ */(this.spr_u2020_)[this.spr_u2026_[i]];
   }

   @sprtea
   public float spr_u2506__u2508_/* $VF was: spr┆┈ */(int i) {
      return this.spr_u201D_[i] == -1 ? 0.0F : sprakn.spr_u00B6__u250A_/* $VF was: spr¶┊ */(this.spr_u2020_)[this.spr_u201D_[i]];
   }

   @sprtea
   public float spr_u2525__u2507_/* $VF was: spr┥┇ */(int i) {
      return this.spr_u203C_[i] == -1 ? -1.0F : sprakn.spr_u322D__u20DF__u2509_/* $VF was: spr㈭⃟┉ */(this.spr_u2020_)[this.spr_u203C_[i]];
   }

   @sprtea
   public sprpmn(sprakn sprakn) {
      this.spr_u2020_ = sprakn;
      int[] aint = new int[sprakn.spr_u2508__u2509_/* $VF was: spr┈┉ */(sprakn).length];
      boolean flag = true;
      this.spr_u203C_ = aint;
      aint = new int[sprakn.spr_u2508__u2509_/* $VF was: spr┈┉ */(sprakn).length];
      flag = true;
      this.spr_u2026_ = aint;
      aint = new int[sprakn.spr_u2508__u2509_/* $VF was: spr┈┉ */(sprakn).length];
      flag = true;
      this.spr_u201D_ = aint;
      aint = new int[sprakn.spr_u2508__u2509_/* $VF was: spr┈┉ */(sprakn).length];
      flag = true;
      this.spr_u2031_ = aint;
      int i = 0;
      int j = 0;
      int k = 0;
      int l = 0;

      int i1;
      for (int j1 = i1 = 0; j1 < sprakn.spr_u2508__u2509_/* $VF was: spr┈┉ */(sprakn).length; j1 = ++i1) {
         byte b0;
         byte b1;
         if (((b0 = sprakn.spr_u2508__u2509_/* $VF was: spr┈┉ */(sprakn)[i1]) & 255 & 1) == 1) {
            this.spr_u203C_[i1] = i++;
            b1 = b0;
         } else {
            this.spr_u203C_[i1] = -1;
            b1 = b0;
         }

         if ((b1 & 255 & 2) == 2) {
            this.spr_u2026_[i1] = j++;
            b1 = b0;
         } else {
            this.spr_u2026_[i1] = -1;
            b1 = b0;
         }

         if ((b1 & 255 & 4) == 4) {
            this.spr_u201D_[i1] = k++;
            b1 = b0;
         } else {
            this.spr_u201D_[i1] = -1;
            b1 = b0;
         }

         if ((b1 & 255 & 8) == 8) {
            this.spr_u2031_[i1] = l++;
         } else {
            this.spr_u2031_[i1] = -1;
         }
      }
   }

   @sprtea
   public int spr_u257F__u2507_/* $VF was: spr╿┇ */() {
      return sprakn.spr_u2508__u2509_/* $VF was: spr┈┉ */(this.spr_u2020_).length;
   }
}
