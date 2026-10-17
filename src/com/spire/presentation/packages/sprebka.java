package com.spire.presentation.packages;

public class sprebka extends spryhea<sprebka> {
   public static final boolean spr_u2031_ = !spralq.class.desiredAssertionStatus();

   public Object spr_u2026_;
   public int spr_u203C_;
   public Object spr_u201D_;

   @Override
   public boolean equals(Object object) {
      if (!spr_u2031_ && object == null) {
         throw new AssertionError();
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, object)) {
         return false;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object)) {
         return true;
      } else {
         return !(object instanceof sprebka) ? false : this.spr_u233B__u2447__uFEFF__u2014_/* $VF was: spr⌻⑇﻿— */((sprebka)object);
      }
   }

   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public sprebka spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprebka sprebka = new sprebka();
      this.spr_u2544__u2446__uFEFF__u2014_/* $VF was: spr╄⑆﻿— */(sprebka);
      return sprebka;
   }

   public void spr_u2544__u2446__uFEFF__u2014_/* $VF was: spr╄⑆﻿— */(sprebka sprebka) {
      sprebka.spr_u2026_ = this.spr_u2026_;
      sprebka.spr_u201D_ = this.spr_u201D_;
      sprebka.spr_u203C_ = this.spr_u203C_;
   }

   public static boolean spr_u258D__u2447__uFEFF__u2014_/* $VF was: spr▍⑇﻿— */(sprebka sprebka, sprebka sprebka2) {
      return sprebka.equals(sprebka2);
   }

   @Override
   public int hashCode() {
      int i = this.spr_u2026_ != null ? this.spr_u2026_.hashCode() : 0;
      i = 31 * i + (this.spr_u201D_ != null ? this.spr_u201D_.hashCode() : 0);
      return 31 * i + this.spr_u203C_;
   }

   @Override
   public void spr_uFEFF__u2014__u252F_(sprebka value) {
      this.spr_u2544__u2446__uFEFF__u2014_(value);
   }

   private boolean spr_u233B__u2447__uFEFF__u2014_(sprebka other) {
      return sprriia.spr_u2533__u2019_(other.spr_u2026_, this.spr_u2026_)
         && sprriia.spr_u2533__u2019_(other.spr_u201D_, this.spr_u201D_)
         && other.spr_u203C_ == this.spr_u203C_;
   }
}
