package com.spire.presentation.packages;

public abstract class sprleda extends sprlwca {
   public boolean spr_u2031_;

   public sprleda(boolean i, sprukha sprukha) {
      super(sprukha);
      this.spr_u2031_ = (boolean)i;
   }

   public abstract int spr_u2525__u215B_/* $VF was: spr┥⅛ */(int[] aint);

   public abstract int[] spr_u2122__u215B_/* $VF was: spr™⅛ */(sprycda sprycda);

   public abstract boolean spr_u251D__u215C_/* $VF was: spr┝⅜ */(sprycda sprycda);

   @Override
   public void spr_u25CF__u215B_/* $VF was: spr●⅛ */(sprycda sprycda) {
      if (!this.spr_u251D__u215C_/* $VF was: spr┝⅜ */(sprycda)) {
         this.spr_u244A__u215B_/* $VF was: spr⑊⅛ */(sprycda);
      } else {
         int i = this.spr_u2525__u215B_/* $VF was: spr┥⅛ */(this.spr_u2122__u215B_/* $VF was: spr™⅛ */(sprycda));
         this.spr_u2532__u215C_/* $VF was: spr┲⅜ */(sprycda, i);
      }
   }

   public abstract void spr_u2532__u215C_/* $VF was: spr┲⅜ */(sprycda sprycda, int i);
}
