package com.spire.presentation.packages;

import java.util.Collections;
import java.util.Set;

public class sprmxl {
   private spreyl[] spr_u00B6_;
   private int[] spr_u201C_;
   private final spreyl spr_u2018_;
   private final boolean spr_u2020_;
   private int[] spr_u2026_;
   private final Set spr_u203C_;
   private final int spr_u201D_;
   private final int spr_u2031_;

   public spreyl spr_u224B__u21A0_/* $VF was: spr≋↠ */() {
      if (this.spr_u2018_ != null) {
         return this.spr_u2018_;
      } else {
         return !this.spr_u203C_.isEmpty() ? new spreyl(sprmwd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bm5b3g1f9#\u001eq4w4`<o}F%w8m.j2m.")) : null;
      }
   }

   public int spr_u2159__u2476_/* $VF was: spr⅙⑶ */() {
      return this.spr_u2031_;
   }

   public spreyl[] spr_u3028__u2476_/* $VF was: spr〨⑶ */() {
      if (this.spr_u00B6_ != null) {
         spreyl[] aspreyl1 = new spreyl[this.spr_u00B6_.length];
         boolean flag = true;
         spreyl[] aspreyl = aspreyl1;
         System.arraycopy(this.spr_u00B6_, 0, aspreyl, 0, this.spr_u00B6_.length);
         return aspreyl;
      } else if (!this.spr_u203C_.isEmpty()) {
         spreyl[] aspreyl2 = new spreyl[1];
         boolean flag1 = true;
         boolean flag2 = false;
         aspreyl2[0] = new spreyl(sprjxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u000fk\u0000m\u0005o\u0004gA@\u0013j\u0015j\u0002b\r#${\u0015f\u000fp\bl\u000fp"));
         return aspreyl2;
      } else {
         return null;
      }
   }

   public int[] spr_u00A7__u2500_/* $VF was: spr§─ */() {
      return sproze.spr_u2247__u2021_/* $VF was: spr≇‡ */(this.spr_u2026_);
   }

   public boolean spr_u2556__u21A1_/* $VF was: spr╖↡ */() {
      return this.spr_u201C_ != null;
   }

   public int spr_u2328__u2476_/* $VF was: spr⌨⑶ */() {
      return this.spr_u201D_;
   }

   public Set spr_u2526__u21A0_/* $VF was: spr┦↠ */() {
      return this.spr_u203C_;
   }

   public int[] spr_u2506__u2500_/* $VF was: spr┆─ */() {
      return sproze.spr_u2247__u2021_/* $VF was: spr≇‡ */(this.spr_u201C_);
   }

   public sprmxl(sprxwl sprxwl, int[] aint, int[] aint1, spreyl[] aspreyl) {
      this.spr_u203C_ = Collections.unmodifiableSet(sprxwl.spr_u2526__u21A0_/* $VF was: spr┦↠ */());
      this.spr_u2020_ = false;
      this.spr_u2018_ = aspreyl[0];
      this.spr_u201D_ = aint[0];
      this.spr_u2031_ = aint1[0];
      this.spr_u00B6_ = aspreyl;
      this.spr_u201C_ = aint;
      this.spr_u2026_ = aint1;
   }

   public sprmxl(sprxwl sprxwl) {
      this.spr_u203C_ = Collections.unmodifiableSet(sprxwl.spr_u2526__u21A0_/* $VF was: spr┦↠ */());
      this.spr_u2020_ = this.spr_u203C_.isEmpty();
      this.spr_u201D_ = -1;
      this.spr_u2031_ = -1;
      this.spr_u2018_ = null;
   }

   public sprmxl(sprxwl sprxwl, int i, int j, spreyl spreyl) {
      this.spr_u203C_ = Collections.unmodifiableSet(sprxwl.spr_u2526__u21A0_/* $VF was: spr┦↠ */());
      this.spr_u2020_ = false;
      this.spr_u201D_ = i;
      this.spr_u2031_ = j;
      this.spr_u2018_ = spreyl;
   }

   public boolean spr_u2046__u2026_/* $VF was: spr⁆… */() {
      return this.spr_u2020_;
   }
}
