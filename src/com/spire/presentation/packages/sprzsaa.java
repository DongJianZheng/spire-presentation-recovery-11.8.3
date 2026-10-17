package com.spire.presentation.packages;

public class sprzsaa {
   private int spr_u201C_ = -1;
   public float spr_u2018_;
   private static sprgzaa spr_u2020_;
   public int spr_u2026_;
   public float spr_u203C_;
   public int[] spr_u201D_;
   public int spr_u2031_;

   public void spr_uFE3B__u25A2_/* $VF was: spr︻▢ */() {
      this.spr_u201C_ = 1;
   }

   public void spr_u253C__u25A2_/* $VF was: spr┼▢ */() {
      this.spr_u201C_ = 0;
   }

   public static sprzsaa spr_u2243__u25A2_/* $VF was: spr≃▢ */(sprvkja sprvkja) throws Exception {
      sprzsaa a = spr_u2020_.spr_u2243__u25A2_/* $VF was: spr≃▢ */(sprvkja);
      a.spr_u203C_ = sprvkja.spr_u2026__u2513_/* $VF was: spr…┓ */();
      a.spr_u2018_ = sprvkja.spr_u2544__u250F_/* $VF was: spr╄┏ */();
      return a;
   }

   static {
      try {
         sprizaa sprizaa = new sprizaa(null);
         sprvkja sprvkja = new sprvkja(16, 16, 2498570);
         sprizaa.spr_u2243__u25A2_/* $VF was: spr≃▢ */(sprvkja);
         spr_u2020_ = sprizaa;
      } catch (sprczia sprczia) {
         spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(sprczia);
         spr_u2020_ = new sprhpaa(null);
      }
   }

   public void spr_u2504__u25A2_/* $VF was: spr┄▢ */() {
      if (this.spr_u201C_ < 0) {
         int a;
         for (int j = a = 0; j < this.spr_u201D_.length; j = ++a) {
            if ((this.spr_u201D_[a] & 4278190080L) != 4278190080L) {
               this.spr_u201C_ = 1;
               return;
            }
         }

         this.spr_u201C_ = 0;
      }
   }

   public sprvkja spr_u2586__u25A2_/* $VF was: spr▆▢ */() {
      sprvkja sprvkja = spr_u2020_.spr_u2536__u25A2_/* $VF was: spr┶▢ */(this);
      sprvkja.spr_u215F__u2517_/* $VF was: spr⅟┗ */(this.spr_u203C_, this.spr_u2018_);
      return sprvkja;
   }

   public boolean spr_u2446__u25A2_/* $VF was: spr⑆▢ */() {
      return this.spr_u201C_ != 0;
   }

   public void spr_u2540__u25A4_/* $VF was: spr╀▤ */() {
      this.spr_u201C_ = -1;
   }

   public sprzsaa(int i, int j) {
      this.spr_u2026_ = i;
      this.spr_u2031_ = j;
      int[] aint = new int[this.spr_u2026_ * this.spr_u2031_];
      boolean flag = true;
      this.spr_u201D_ = aint;
   }
}
