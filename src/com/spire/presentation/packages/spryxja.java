package com.spire.presentation.packages;

import java.util.Date;

public class spryxja {
   private final int spr_u2022_;
   private final String spr_u00AE_;
   private final int spr_u00A9_;
   private final String spr_u2019_;
   private final String spr_u00B6_;
   private final int spr_u201C_;
   private final int spr_u2018_;
   private final String spr_u2020_;
   private final int spr_u2026_;
   private final String spr_u203C_;
   private final String spr_u201D_;
   private final String spr_u2031_;

   public int spr_u2592__u2449__uFEFF__u2014_/* $VF was: spr▒⑉﻿— */() {
      return this.spr_u2022_;
   }

   public int spr_u2476__u246B__uFEFF__u2014_/* $VF was: spr⑶⑫﻿— */() {
      return this.spr_u2026_;
   }

   public spryxja(sprtvja sprtvja, sprvxja sprvxja, sprkwja sprkwja, Date date) {
      this.spr_u2031_ = sprtvja.spr_u2154__u2449__uFEFF__u2014_/* $VF was: spr⅔⑉﻿— */();
      this.spr_u203C_ = sprtvja.spr_u253D__u215D_/* $VF was: spr┽⅝ */();
      this.spr_u201D_ = sprtvja.spr_u201D_/* $VF was: spr” */();
      this.spr_u2019_ = sprtvja.spr_u201D__u244A__uFEFF__u2014_/* $VF was: spr”⑊﻿— */();
      this.spr_u2020_ = sprmzja.spr_u25A8__u2449__uFEFF__u2014_/* $VF was: spr▨⑉﻿— */(sprtvja.spr_u21A1__u2449__uFEFF__u2014_/* $VF was: spr↡⑉﻿— */());
      this.spr_u2018_ = sprtvja.spr_u2529__u2449__uFEFF__u2014_/* $VF was: spr┩⑉﻿— */() ? 1 : 0;
      this.spr_u00B6_ = sprvxja.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
      this.spr_u201C_ = sprvxja.spr_u2542__u2449__uFEFF__u2014_/* $VF was: spr╂⑉﻿— */().spr_u2535__u2449__uFEFF__u2014_/* $VF was: spr┵⑉﻿— */();
      this.spr_u00A9_ = sprvxja.spr_u2542__u2449__uFEFF__u2014_/* $VF was: spr╂⑉﻿— */().spr_u2500__u2449__uFEFF__u2014_/* $VF was: spr─⑉﻿— */();
      this.spr_u2026_ = sprvxja.spr_u2542__u2449__uFEFF__u2014_/* $VF was: spr╂⑉﻿— */().spr_u2582__u2449__uFEFF__u2014_/* $VF was: spr▂⑉﻿— */();
      this.spr_u2022_ = sprkwja.spr_u2540_/* $VF was: spr╀ */();
      this.spr_u00AE_ = sprmzja.spr_u25A8__u2449__uFEFF__u2014_/* $VF was: spr▨⑉﻿— */(date != null ? date : new Date(0L));
   }

   public int spr_u2593__u244A__uFEFF__u2014_/* $VF was: spr▓⑊﻿— */() {
      return this.spr_u2018_;
   }

   public int spr_u251F__u246B__uFEFF__u2014_/* $VF was: spr┟⑫﻿— */() {
      return this.spr_u00A9_;
   }

   public String spr_u2019__u2018_/* $VF was: spr’‘ */() {
      return this.spr_u00B6_;
   }

   public String spr_u222D__u244A__uFEFF__u2014_/* $VF was: spr∭⑊﻿— */() {
      return this.spr_u00AE_;
   }

   public int spr_u2584__u2449__uFEFF__u2014_/* $VF was: spr▄⑉﻿— */() {
      return this.spr_u201C_;
   }

   public String spr_u21C6__u2449__uFEFF__u2014_/* $VF was: spr⇆⑉﻿— */() {
      return this.spr_u2020_;
   }

   public String spr_u2505__u244A__uFEFF__u2014_/* $VF was: spr┅⑊﻿— */() {
      return this.spr_u2019_
         .replace(sprcvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("g"), sprqpaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("⁃"))
         .replace(sprcvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("b"), sprqpaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("⁇"))
         .replace(",", sprcvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("ｉ"));
   }

   public String spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u2031_;
   }

   public String spr_u3027__u2449__uFEFF__u2014_/* $VF was: spr〧⑉﻿— */() {
      return this.spr_u201D_;
   }

   public String spr_u257D__u250C_/* $VF was: spr╽┌ */() {
      return this.spr_u203C_
         .replace(sprqpaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("|"), sprcvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("⁘"))
         .replace(sprqpaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("y"), sprcvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("⁜"))
         .replace(",", sprqpaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("ｒ"));
   }
}
