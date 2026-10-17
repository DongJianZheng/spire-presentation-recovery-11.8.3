package com.spire.presentation.packages;

import java.io.IOException;

public class sprkdn extends sprnvm {
   public sprkdn(int i, sprco sprco) {
      super(true, i, sprco);
   }

   @Override
   public sprszm spr_u3004__u2502_/* $VF was: spr〄│ */(sprxgf sprxgf) {
      return new sprqcn(sprxgf);
   }

   @Override
   public void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sprxgf sprxgf = this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
      boolean flag = this.spr_u2546__u222B_/* $VF was: spr╆∫ */();
      if (i) {
         int j = this.spr_u201C_;
         if (flag || sprxgf.spr_u25CD__u222D_/* $VF was: spr◍∭ */()) {
            j |= 32;
         }

         sproen.spr_u2154__u2502_/* $VF was: spr⅔│ */(true, j, this.spr_u2020_);
      }

      if (flag) {
         sproen.spr_u2502__u222B_/* $VF was: spr│∫ */(128);
         sprxgf.spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen, true);
         sproen.spr_u2502__u222B_/* $VF was: spr│∫ */(0);
         sproen.spr_u2502__u222B_/* $VF was: spr│∫ */(0);
      } else {
         sprxgf.spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen, false);
      }
   }

   @Override
   public int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) throws IOException {
      sprxgf sprxgf = this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
      boolean flag = this.spr_u2546__u222B_/* $VF was: spr╆∫ */();
      int j = sprxgf.spr_u2578__u222E_/* $VF was: spr╸∮ */(flag);
      if (flag) {
         j += 3;
      }

      int k;
      return k = j + (i ? sproen.spr_u252F__u2502_/* $VF was: spr┯│ */(this.spr_u2020_) : 0);
   }

   @Override
   public sprnvm spr_u2534__u2502_/* $VF was: spr┴│ */(int i, int j) {
      return new sprkdn(this.spr_u00B6_, i, j, this.spr_u2031_);
   }

   public sprkdn(int i, int j, int k, sprco sprco) {
      super(i, j, k, sprco);
   }

   @Override
   public String spr_u2532__u2502_/* $VF was: spr┲│ */() {
      return "BER";
   }

   public sprkdn(int i, int j, sprco sprco) {
      super(true, i, j, sprco);
   }

   public sprkdn(boolean i, int j, int k, sprco sprco) {
      super((boolean)i, j, k, sprco);
   }

   @Override
   public boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return this.spr_u2546__u222B_/* $VF was: spr╆∫ */() || this.spr_u2031_.spr_u201C_/* $VF was: spr“ */().spr_u25CD__u222D_/* $VF was: spr◍∭ */();
   }

   public sprkdn(boolean i, int j, sprco sprco) {
      super((boolean)i, j, sprco);
   }
}
