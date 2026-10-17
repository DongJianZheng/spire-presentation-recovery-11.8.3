package com.spire.presentation.packages;

public class sprlsba extends sprisq implements spruba {
   private sprfnba spr_u2031_;

   public sprlsba(sprfnba sprfnba) {
      this.spr_u2031_ = sprfnba;
   }

   @Override
   public void clear() {
   }

   @Override
   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().size();
   }

   @Override
   public void removeAt(int i) {
   }

   @Override
   public sprnka spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprnka)this.spr_u2546__u2506_/* $VF was: spr╆┆ */().get(i);
   }

   @Override
   public sprnka spr_u3027__u2026_/* $VF was: spr〧… */(Object object) {
      sprfnba sprfnba = new sprfnba(this.spr_u2031_, object);
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2546__u2506_/* $VF was: spr╆┆ */(), sprfnba);
      return sprfnba;
   }

   @Override
   public void spr_u2021__u2026_/* $VF was: spr‡… */(Object... aobject) {
      int a;
      for (int j = a = 0; j < aobject.length; j = a) {
         this.spr_u3027__u2026_/* $VF was: spr〧… */(aobject[a++]);
      }
   }

   public sprfnba spr_u2030__u3004_/* $VF was: spr‰〄 */(int i) {
      return (sprfnba)this.spr_u2546__u2506_/* $VF was: spr╆┆ */().get(i);
   }

   @Override
   public sprnka spr_u251C__u2026_/* $VF was: spr├… */(Object object, int i) {
      sprfnba sprfnba = new sprfnba(this.spr_u2031_, object, i);
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2546__u2506_/* $VF was: spr╆┆ */(), sprfnba);
      return sprfnba;
   }
}
