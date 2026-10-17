package com.spire.presentation.packages;

import java.io.IOException;

public class sprycn extends sprnvm {
   @Override
   public String spr_u2532__u2502_/* $VF was: spr┲│ */() {
      return "DER";
   }

   

   @Override
   public void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sprxgf sprxgf = this.spr_u2031_.spr_u201C_/* $VF was: spr“ */().spr_u253C__u201D_/* $VF was: spr┼” */();
      boolean flag = this.spr_u2546__u222B_/* $VF was: spr╆∫ */();
      if (i) {
         int j = this.spr_u201C_;
         if (flag || sprxgf.spr_u25CD__u222D_/* $VF was: spr◍∭ */()) {
            j |= 32;
         }

         sproen.spr_u2154__u2502_/* $VF was: spr⅔│ */(true, j, this.spr_u2020_);
      }

      if (flag) {
         sproen.spr_u2531__u2502_/* $VF was: spr┱│ */(sprxgf.spr_u2578__u222E_/* $VF was: spr╸∮ */(true));
      }

      sprxgf.spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen.spr_u2582__u222B_/* $VF was: spr▂∫ */(), flag);
   }

   

   @Override
   public sprxgf spr_u253C__u201D_/* $VF was: spr┼” */() {
      return this;
   }

   

   @Override
   public int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) throws IOException {
      sprxgf sprxgf = this.spr_u2031_.spr_u201C_/* $VF was: spr“ */().spr_u253C__u201D_/* $VF was: spr┼” */();
      boolean flag = this.spr_u2546__u222B_/* $VF was: spr╆∫ */();
      int j = sprxgf.spr_u2578__u222E_/* $VF was: spr╸∮ */(flag);
      if (flag) {
         j += sproen.spr_u215F__u2501_/* $VF was: spr⅟━ */(j);
      }

      int k;
      return k = j + (i ? sproen.spr_u252F__u2502_/* $VF was: spr┯│ */(this.spr_u2020_) : 0);
   }

   

   @Override
   public boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return this.spr_u2546__u222B_/* $VF was: spr╆∫ */() || this.spr_u2031_.spr_u201C_/* $VF was: spr“ */().spr_u253C__u201D_/* $VF was: spr┼” */().spr_u25CD__u222D_/* $VF was: spr◍∭ */();
   }

   @Override
   public sprszm spr_u3004__u2502_/* $VF was: spr〄│ */(sprxgf sprxgf) {
      return new sprcen(sprxgf);
   }

   

   @Override
   public sprxgf spr_u06E9__u201D_/* $VF was: spr۩” */() {
      return this;
   }

   @Override
   public sprnvm spr_u2534__u2502_/* $VF was: spr┴│ */(int i, int j) {
      return new sprycn(this.spr_u00B6_, i, j, this.spr_u2031_);
   }


   public sprycn(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprco arg3) {
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprco)(arg3));
      return;
   }

   public sprycn(int arg0, com.spire.presentation.packages.sprco arg1) {
      super((boolean)(((1 & 1) != 0)), (int)(arg0), (com.spire.presentation.packages.sprco)(arg1));
      return;
   }

   public sprycn(int arg0, int arg1, com.spire.presentation.packages.sprco arg2) {
      super((boolean)(((1 & 1) != 0)), (int)(arg0), (int)(arg1), (com.spire.presentation.packages.sprco)(arg2));
      return;
   }

   public sprycn(boolean arg0, int arg1, com.spire.presentation.packages.sprco arg2) {
      super((boolean)(arg0), (int)(arg1), (com.spire.presentation.packages.sprco)(arg2));
      return;
   }

   public sprycn(boolean arg0, int arg1, int arg2, com.spire.presentation.packages.sprco arg3) {
      super((boolean)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprco)(arg3));
      return;
   }
}
