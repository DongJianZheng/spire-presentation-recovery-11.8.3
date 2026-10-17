package com.spire.presentation.packages;

import java.io.IOException;

public class sprcen extends sprszm {
   private int spr_u2031_ = -1;

   public sprcen(sprrvm sprrvm) {
      super(sprrvm);
   }

   public sprcen(sprco[] asprco, boolean i) {
      super(asprco, (boolean)i);
   }

   @Override
   public sprxgf spr_u253C__u201D_/* $VF was: spr┼” */() {
      return this;
   }

   @Override
   public spridn spr_u2023__u2503_/* $VF was: spr‣┃ */() {
      return new sprsgn(false, this.spr_u3181__u2501_/* $VF was: sprㆁ━ */());
   }

   @Override
   public sprgzm spr_uFE34__u2502_/* $VF was: spr︴│ */() {
      return new sprowm(this);
   }

   public sprcen(sprco[] asprco) {
      super(asprco);
   }

   @Override
   public int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) throws IOException {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u250C__u2502_/* $VF was: spr┌│ */());
   }

   public sprcen(sprco sprco) {
      super(sprco);
   }

   @Override
   public sprgbf spr_u00A7__u2502_/* $VF was: spr§│ */() {
      return new sprdye(sprwwm.spr_u253A__u2502_/* $VF was: spr┺│ */(this.spr_u3181__u2502_/* $VF was: sprㆁ│ */()), false);
   }

   public static sprcen spr_u2122__u2502_/* $VF was: spr™│ */(sprszm sprszm) {
      return (sprcen)sprszm.spr_u253C__u201D_/* $VF was: spr┼” */();
   }

   @Override
   public sproug spr_u2595__u2501_/* $VF was: spr▕━ */() {
      return new sprfvg(sprfwm.spr_u322F__u20E0__u2501_/* $VF was: spr㈯⃠━ */(this.spr_u2042__u2503_/* $VF was: spr⁂┃ */()));
   }

   @Override
   public void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2031__u2503_/* $VF was: spr‱┃ */((boolean)i, 48);
      sprubn sprubn = sproen.spr_u2582__u222B_/* $VF was: spr▂∫ */();
      int j = super.spr_u2031_.length;
      if (this.spr_u2031_ < 0 && j <= 16) {
         int i1 = 0;
         sprxgf[] asprxgf1 = new sprxgf[j];
         boolean flag = true;
         sprxgf[] asprxgf = asprxgf1;

         int l;
         for (int k1 = l = 0; k1 < j; k1 = l) {
            sprxgf sprxgfxx = super.spr_u2031_[l].spr_u201C_/* $VF was: spr“ */().spr_u253C__u201D_/* $VF was: spr┼” */();
            asprxgf[l] = sprxgfxx;
            l++;
            i1 += sprxgfxx.spr_u2578__u222E_/* $VF was: spr╸∮ */(true);
         }

         this.spr_u2031_ = i1;
         int l1 = 0;
         sproen.spr_u2531__u2502_/* $VF was: spr┱│ */(i1);

         for (int j1 = 0; l1 < j; l1 = j1) {
            sprxgf sprxgf = asprxgf[j1];
            j1++;
            sprxgf.spr_u25A2__u222D_/* $VF was: spr▢∭ */(sprubn, true);
         }
      } else {
         sproen.spr_u2531__u2502_/* $VF was: spr┱│ */(this.spr_u250C__u2502_/* $VF was: spr┌│ */());

         int k;
         for (int i2 = k = 0; i2 < j; i2 = k) {
            sprxgf sprxgfx = super.spr_u2031_[k].spr_u201C_/* $VF was: spr“ */().spr_u253C__u201D_/* $VF was: spr┼” */();
            k++;
            sprxgfx.spr_u25A2__u222D_/* $VF was: spr▢∭ */(sprubn, true);
         }
      }
   }

   @Override
   public sprxgf spr_u06E9__u201D_/* $VF was: spr۩” */() {
      return this;
   }

   public sprcen() {
   }

   private int spr_u250C__u2502_() throws IOException {
      if (this.spr_u2031_ < 0) {
         int var1 = super.spr_u2031_.length;
         int var2 = 0;

         int var3;
         for(int var10000 = var3 = 0; var10000 < var1; var10000 = var3) {
            sprxgf var4 = super.spr_u2031_[var3].spr_u201C_().spr_u253C__u201D_();
            ++var3;
            var2 += var4.spr_u2578__u222E_(true);
         }

         this.spr_u2031_ = var2;
      }

      return this.spr_u2031_;
   }
}
