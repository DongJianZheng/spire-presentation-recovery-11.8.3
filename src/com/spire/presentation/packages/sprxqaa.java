package com.spire.presentation.packages;

public final class sprxqaa {
   public spralq spr_u00AE_;
   public spralq spr_u00A9_;
   public sprqeka spr_u2019_;
   public spralq spr_u00B6_ = new spralq();
   public spralq spr_u201C_;
   private sprqeka spr_u2018_;
   public spralq spr_u2020_;
   public sprewz spr_u2026_;
   public spralq spr_u203C_;
   public sprwvn spr_u201D_;
   public spralq spr_u2031_;

   public sprxqaa(sprewz sprewz) {
      this.spr_u2019_ = new sprqeka();
      this.spr_u201D_ = new sprwvn();
      this.spr_u00A9_ = new spralq();
      this.spr_u203C_ = new spralq();
      this.spr_u00AE_ = new spralq();
      this.spr_u2020_ = new spralq();
      this.spr_u201C_ = new spralq();
      this.spr_u2018_ = new sprqeka();
      this.spr_u2031_ = new spralq();
      this.spr_u2026_ = sprewz;
   }

   public String spr_u00AC__u3180_/* $VF was: spr¬ㆀ */(String s, String s1) {
      String s2 = null;
      if (s != null) {
         s2 = (String)this.spr_u2031_.get(s);
      }

      if (s2 == null) {
         Object a;
         int i = (a = this.spr_u2018_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s1)) != null ? (Integer)a : 0;
         this.spr_u2018_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(s1, ++i);
         s2 = new StringBuilder().insert(0, s1).append(i).toString();
         this.spr_u2031_.put(s, s2);
      }

      return s2;
   }
}
