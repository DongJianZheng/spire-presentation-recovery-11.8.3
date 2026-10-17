package com.spire.presentation.packages;

import java.util.Map.Entry;

@sprrsa
public class sprnyja extends spryhea<sprnyja> implements Entry {
   private Object spr_u203C_;
   private Object spr_u201D_;

   @Override
   public Object getValue() {
      return this.spr_u203C_;
   }

   public static boolean spr_u201D__u2447__uFEFF__u2014_/* $VF was: spr”⑇﻿— */(sprnyja sprnyja, sprnyja sprnyja2) {
      return sprnyja.equals(sprnyja2);
   }

   @Override
   public boolean equals(Object object) {
      if (!spr_u2031_ && object == null) {
         throw new AssertionError();
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, object)) {
         return false;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object)) {
         return true;
      } else {
         return !(object instanceof sprnyja) ? false : this.spr_u2545__u2446__uFEFF__u2014_/* $VF was: spr╅⑆﻿— */((sprnyja)object);
      }
   }

   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   @Override
   public int hashCode() {
      int i = this.spr_u201D_ != null ? this.spr_u201D_.hashCode() : 0;
      return 31 * i + (this.spr_u203C_ != null ? this.spr_u203C_.hashCode() : 0);
   }

   public void spr_u2518__u2447__uFEFF__u2014_/* $VF was: spr┘⑇﻿— */(Object object) {
      this.spr_u201D_ = object;
   }

   public void spr_u2527__u2447__uFEFF__u2014_/* $VF was: spr┧⑇﻿— */(sprnyja sprnyja) {
      sprnyja.spr_u201D_ = this.spr_u201D_;
      sprnyja.spr_u203C_ = this.spr_u203C_;
   }

   @Override
   public Object setValue(Object object) {
      Object object1 = this.spr_u203C_;
      this.spr_u203C_ = object;
      return object1;
   }

   public sprnyja spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprnyja sprnyja = new sprnyja();
      this.spr_u2527__u2447__uFEFF__u2014_/* $VF was: spr┧⑇﻿— */(sprnyja);
      return sprnyja;
   }

   public sprnyja() {
   }

   @Override
   public Object getKey() {
      return this.spr_u201D_;
   }

   public sprnyja(Object object, Object object1) {
      this.spr_u201D_ = object;
      this.spr_u203C_ = object1;
   }

   public static final boolean spr_u2031_ = !sprnyja.class.desiredAssertionStatus();

   private boolean spr_u2545__u2446__uFEFF__u2014_(sprnyja other) {
      return sprriia.spr_u2533__u2019_(other.spr_u201D_, this.spr_u201D_)
          && sprriia.spr_u2533__u2019_(other.spr_u203C_, this.spr_u203C_);
   }

   /** Compile-only generic override; removed after bridge retargeting. */
   @Override
   public void spr_uFEFF__u2014__u252F_(sprnyja entry) {
      this.spr_u2527__u2447__uFEFF__u2014_(entry);
   }
}
