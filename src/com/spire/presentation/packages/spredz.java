package com.spire.presentation.packages;

import com.spire.presentation.TriState;

public class spredz {
   private String spr_u2020_;
   private boolean spr_u2026_;
   private TriState spr_u203C_;
   private String spr_u201D_;
   private String spr_u2031_;

   public String spr_u2504__u21C7_/* $VF was: spr┄⇇ */() {
      return this.spr_u2031_;
   }

   public void spr_u2326__u2542_/* $VF was: spr⌦╂ */(String s) {
      this.spr_u2031_ = s;
   }

   public spredz(spredz spredz) {
      this.spr_u2020_ = spredz.spr_u2020_;
      this.spr_u201D_ = spredz.spr_u201D_;
      this.spr_u2031_ = spredz.spr_u2031_;
      this.spr_u203C_ = spredz.spr_u203C_;
      this.spr_u2026_ = spredz.spr_u2026_;
   }

   public String spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u2020_;
   }

   public spredz(String s, String s1, String s2, TriState tristate) {
      this.spr_u2020_ = s;
      this.spr_u201D_ = s1;
      this.spr_u2031_ = s2;
      this.spr_u203C_ = tristate;
      this.spr_u2026_ = true;
   }

   public String spr_u2503__u2590_/* $VF was: spr┃▐ */() {
      String a = this.spr_u201D_;
      int ax;
      return (ax = this.spr_u201D_.lastIndexOf(47)) < 0 ? a : a.substring(ax + 1, ax + 1 + (a.length() - ax - 1));
   }

   public TriState spr_u2586__u258F_/* $VF was: spr▆▏ */() {
      return this.spr_u203C_;
   }

   public String spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u203B__u2590_/* $VF was: spr※▐ */() {
      return this.spr_u2026_;
   }

   public void spr_u2512__u258F_/* $VF was: spr┒▏ */(TriState tristate) {
      this.spr_u203C_ = tristate;
   }

   public void spr_u2588__u2590_/* $VF was: spr█▐ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }
}
