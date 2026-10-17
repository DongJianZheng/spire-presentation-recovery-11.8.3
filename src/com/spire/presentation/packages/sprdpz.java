package com.spire.presentation.packages;

public class sprdpz {
   public spralq spr_u201C_;
   public sprduz spr_u2018_;
   public sproqz spr_u2020_;
   private sprhdn spr_u2026_;
   public boolean spr_u203C_ = false;
   public spralq spr_u201D_;
   public int spr_u2031_;

   public void spr_u251B__u2591_/* $VF was: spr┛░ */(String s, String s1) {
      this.spr_u201C_.put(s, s1);
      this.spr_u201C_.put(sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(s), sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(s1));
   }

   public sprhdn spr_u2019__u2591_/* $VF was: spr’░ */() {
      return this.spr_u2026_;
   }

   public String spr_u06E9__u2592_/* $VF was: spr۩▒ */(String s) {
      Object a;
      if ((a = this.spr_u201C_.get(s)) == null) {
         return s;
      } else if (a instanceof Boolean) {
         return (Boolean)a ? s : null;
      } else {
         return (String)a;
      }
   }

   public void spr_u203B__u2592_/* $VF was: spr※▒ */(String s, boolean i) {
      this.spr_u201C_.put(s, Boolean.valueOf((boolean)i));
   }

   public sprdpz(sprhdn sprhdn, sprduz sprduz) {
      this.spr_u2020_ = sproqz.spr_u2031_;
      this.spr_u2031_ = 1038;
      this.spr_u2026_ = sprhdn;
      this.spr_u201C_ = new spralq();
      this.spr_u201D_ = new spralq();
      this.spr_u2018_ = sprduz != null ? sprduz.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() : new sprduz();
   }

   public boolean spr_u2593__u2590_/* $VF was: spr▓▐ */(String s) {
      Object a;
      if ((a = this.spr_u201C_.get(s)) == null) {
         return true;
      } else {
         return a instanceof Boolean ? (Boolean)a : true;
      }
   }
}
