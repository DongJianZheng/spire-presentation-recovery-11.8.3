package com.spire.presentation.packages;

import com.spire.presentation.IShape;
import com.spire.presentation.drawing.animation.AnimationTriggerType;

public class sprcwr {
   private sprtfr spr_u2022_;
   private float spr_u00AE_;
   private float spr_u00A9_;
   private sprwvn spr_u2019_;
   private sprwvn spr_u00B6_ = new sprwvn();
   private sprtjt spr_u201C_;
   private sprrtr spr_u2018_;
   private int spr_u2020_;
   private IShape spr_u2026_;
   private float spr_u203C_;
   private sprtjt spr_u201D_;
   private AnimationTriggerType spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 1;
      int k1 = (2 ^ 5) << 3 ^ 4;
      int l1 = 1 << 3 ^ 4;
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

   public float spr_u2529__u2542_/* $VF was: spr┩╂ */() {
      return this.spr_u00AE_;
   }

   public void spr_u2154__u2541_/* $VF was: spr⅔╁ */(int i) {
      this.spr_u2020_ = i;
   }

   public void spr_u2595__u2542_/* $VF was: spr▕╂ */(AnimationTriggerType animationtriggertype) {
      this.spr_u2031_ = animationtriggertype;
   }

   public sprwvn spr_u2023__u2542_/* $VF was: spr‣╂ */() {
      return this.spr_u2019_;
   }

   public void spr_u322D__u20DF__u2541_/* $VF was: spr㈭⃟╁ */(sprtjt sprtjt) {
      this.spr_u201C_ = sprtjt;
   }

   public void spr_u258F__u2541_/* $VF was: spr▏╁ */(float f) {
      this.spr_u00AE_ = f;
   }

   public void spr_u2582__u2542_/* $VF was: spr▂╂ */(sprtfr sprtfr) {
      this.spr_u2022_ = sprtfr;
   }

   public sprcwr() {
      this.spr_u2019_ = new sprwvn();
      this.spr_u2018_ = new sprrtr();
   }

   public int spr_u251F__u2542_/* $VF was: spr┟╂ */() {
      return this.spr_u2020_;
   }

   public sprtjt spr_u257D__u2542_/* $VF was: spr╽╂ */() {
      return this.spr_u201C_;
   }

   public IShape spr_u2544__u253A_/* $VF was: spr╄┺ */() {
      return this.spr_u2026_;
   }

   public sprrtr spr_u257C__u2541_/* $VF was: spr╼╁ */() {
      return this.spr_u2018_;
   }

   public float spr_u2589__u2541_/* $VF was: spr▉╁ */() {
      return this.spr_u203C_;
   }

   public void spr_u2519__u2542_/* $VF was: spr┙╂ */(float f) {
      this.spr_u00A9_ = f;
   }

   public sprtjt spr_u203B__u2542_/* $VF was: spr※╂ */() {
      return this.spr_u201D_;
   }

   public sprwvn spr_u2550__u2509_/* $VF was: spr═┉ */() {
      return this.spr_u00B6_;
   }

   public void spr_u2512__u2542_/* $VF was: spr┒╂ */(float f) {
      this.spr_u203C_ = f;
   }

   public sprtfr spr_u2156__u2542_/* $VF was: spr⅖╂ */() {
      return this.spr_u2022_;
   }

   public void spr_u25A4__u2541_/* $VF was: spr▤╁ */(IShape ishape) {
      this.spr_u2026_ = ishape;
   }

   public AnimationTriggerType spr_u322C__u20DD__u2541_/* $VF was: spr㈬⃝╁ */() {
      return this.spr_u2031_;
   }

   public float spr_u215E__u2542_/* $VF was: spr⅞╂ */() {
      return this.spr_u00A9_;
   }

   public void spr_u322E__u20DE__u2541_/* $VF was: spr㈮⃞╁ */(sprwvn sprwvn) {
      this.spr_u00B6_ = sprwvn;
   }

   public void spr_u2122__u2542_/* $VF was: spr™╂ */(sprtjt sprtjt) {
      this.spr_u201D_ = sprtjt;
   }
}
