package com.spire.presentation.packages;

public final class sprgtaa implements Iterable {
   private sprwvn spr_u2031_ = new sprwvn();

   public sprtca spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return this.spr_u2031_.iterator();
   }

   public sprboaa spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprboaa)this.spr_u2031_.get(i);
   }

   public int spr_u2121__u3180_/* $VF was: spr℡ㆀ */(String s, sprqwaa sprqwaa) throws sprftaa {
      try {
         return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, new sprboaa(s, true, sprqwaa));
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new sprftaa(sprytp.spr_u2156__u201C_/* $VF was: spr⅖“ */("/U\u001aU\u0005"), illegalargumentexception);
      }
   }

   public sprqwaa spr_u253B__u3180_/* $VF was: spr┻ㆀ */(String s) {
      int a;
      for (int j = a = this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1; j >= 0; j = --a) {
         sprboaa ax;
         if ((ax = this.spr_u2534_/* $VF was: spr┴ */(a)).spr_u2046__u3181_/* $VF was: spr⁆ㆁ */(s)) {
            return ax.spr_u254B__u3180_/* $VF was: spr╋ㆀ */();
         }
      }

      return sprqwaa.spr_u2020_;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public void spr_u2155__u25A2_/* $VF was: spr⅕▢ */(int i, String s, sprqwaa sprqwaa) {
      this.spr_u2031_.add(i, new sprboaa(s, false, sprqwaa));
   }

   public int spr_u21AE__u3181_/* $VF was: spr↮ㆁ */(String s, sprqwaa sprqwaa) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, new sprboaa(s, false, sprqwaa));
   }

   public void spr_u2449__u3181_/* $VF was: spr⑉ㆁ */(int i, String s, sprqwaa sprqwaa) throws sprftaa {
      try {
         this.spr_u2031_.add(i, new sprboaa(s, true, sprqwaa));
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new sprftaa(sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002A7A("), illegalargumentexception);
      }
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.remove(i);
   }

   public void spr_u2023__u3180_/* $VF was: spr‣ㆀ */(sprboaa sprboaa) {
      this.spr_u2031_.remove(sprboaa);
   }
   @Override
   public java.util.Iterator iterator() {
      return this.spr_u222D__u00AC_();
   }
}
