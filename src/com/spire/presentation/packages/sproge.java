package com.spire.presentation.packages;

public class sproge extends sprkra implements sprkj {
   private spra spr_u201D_;
   private int spr_u2031_;

   public spra spr_u2591__u201D_/* $VF was: spr░” */() {
      return this.spr_u201D_;
   }

   public static sproge spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(spryte.spr_u2514__u2022_/* $VF was: spr└• */());
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return new sprhse(false, this.spr_u2031_, this.spr_u201D_);
   }

   public sproge(int i, spra spra) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = spra;
   }

   public sproge(sprwae sprwae) {
      this.spr_u2031_ = 1;
      this.spr_u201D_ = sprwae;
   }

   public sproge(spryte spryte) {
      this.spr_u2031_ = spryte.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */();
      switch (spryte.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
         case 0:

            this.spr_u201D_ = sprume.spr_u201D_;
            return;
         case 1:
            this.spr_u201D_ = sprwae.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, false);
            return;
         case 2:
            this.spr_u201D_ = sprume.spr_u201D_;
      }
   }

   public int spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() {
      return this.spr_u2031_;
   }

   public sproge() {
      this.spr_u2031_ = 0;
      this.spr_u201D_ = sprume.spr_u201D_;
   }

   public static sproge spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sproge) {
         return (sproge)object;
      } else if (object instanceof spryte) {
         return new sproge((spryte)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, spresy.spr_u2156__u201C_/* $VF was: spr⅖“ */("TVJVNOO\u0018NZK]BL\u0001QO\u0018GYBLNJX\u0002\u0001"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }
}
