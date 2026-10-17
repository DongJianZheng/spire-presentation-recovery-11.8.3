package com.spire.presentation.packages;

@sprtea
public class spruap {
   private float spr_u203C_;
   private float spr_u201D_;
   private int spr_u2031_;

   public int spr_u258A__u251B_/* $VF was: spr▊┛ */() {
      return this.spr_u2031_;
   }

   public spruap() {
      this(0, 0.5F, 0.5F);
   }

   public static boolean spr_u2513__u251B_/* $VF was: spr┓┛ */(int i) {
      return i == 0;
   }

   public float spr_u25D1__u2508_/* $VF was: spr◑┈ */() {
      return this.spr_u203C_;
   }

   public static boolean spr_u2547__u251B_/* $VF was: spr╇┛ */(float f) {
      float f1 = 0.01F;
      return f > 0.5F - f1 && f < 0.5F + f1;
   }

   public static boolean spr_u2026__u251B_/* $VF was: spr…┛ */(float f) {
      float f1 = 0.01F;
      return f > 0.5F - f1 && f < 0.5F + f1;
   }

   public spruap(int i, float f, float f1) {
      this.spr_u2031_ = i;
      this.spr_u203C_ = f > 1.0F ? 1.0F : (f < 0.0F ? 0.0F : f);
      this.spr_u201D_ = f1 > 1.0F ? 1.0F : (f1 < 0.0F ? 0.0F : f1);
   }

   public boolean spr_u250D__u2018_/* $VF was: spr┍‘ */() {
      return spr_u2513__u251B_/* $VF was: spr┓┛ */(this.spr_u258A__u251B_/* $VF was: spr▊┛ */())
         && spr_u2026__u251B_/* $VF was: spr…┛ */(this.spr_u25D1__u2508_/* $VF was: spr◑┈ */())
         && spr_u2547__u251B_/* $VF was: spr╇┛ */(this.spr_u322D__u20DF__u2508_/* $VF was: spr㈭⃟┈ */());
   }

   public float spr_u322D__u20DF__u2508_/* $VF was: spr㈭⃟┈ */() {
      return this.spr_u201D_;
   }
}
