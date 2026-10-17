package com.spire.presentation.packages;

import com.spire.presentation.Shape;
import com.spire.presentation.drawing.animation.AnimationEffect;

public abstract class spruqr {
   public float spr_u00B6_;
   public float spr_u201C_;
   public AnimationEffect spr_u2018_;
   public float spr_u2020_;
   public float spr_u2026_;
   public float spr_u203C_;
   public Shape spr_u201D_;
   public sproxq spr_u2031_;

   public float spr_u201C__u2541_/* $VF was: spr“╁ */(float f) {
      return -f * (f - 2.0F);
   }

   public float spr_u2521__u253D_/* $VF was: spr┡┽ */() {
      return this.spr_u203C_;
   }

   public abstract float[] spr_u251C__u2541_/* $VF was: spr├╁ */(float f, int i);

   public spruqr(AnimationEffect animationeffect) {
      this.spr_u201D_ = animationeffect.spr_u203C_;
      this.spr_u2018_ = animationeffect;
      this.spr_u00B6_ = animationeffect.spr_u2013_.spr_u201D_;
   }

   public float spr_u2247__u253E_/* $VF was: spr≇┾ */() {
      return this.spr_u2020_;
   }

   public abstract void spr_u233B__u2541_/* $VF was: spr⌻╁ */() throws Exception;

   public abstract float spr_u2541__u2541_/* $VF was: spr╁╁ */(int i, int j);

   public float spr_u233E__u253E_/* $VF was: spr⌾┾ */() {
      return this.spr_u201C_;
   }

   public abstract void spr_u322D__u20DF__u2536_/* $VF was: spr㈭⃟┶ */() throws Exception;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 5 << 1;
      int k1 = (2 ^ 5) << 4 ^ 1;
      int l1 = 1 << 3 ^ 2;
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

   public float spr_u2578__u253E_/* $VF was: spr╸┾ */() {
      return this.spr_u2026_;
   }

   public abstract void spr_u2543__u2540_/* $VF was: spr╃╀ */() throws Exception;
}
