package com.spire.presentation.packages;

public class sprfnba implements sprnka {
   private boolean spr_u00B6_;
   private sprlsba spr_u201C_;
   private boolean spr_u2018_;
   private Object spr_u2020_;
   private int spr_u2026_;
   private sprfnba spr_u203C_;
   private String spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public void spr_u233E__u2026_/* $VF was: spr⌾… */(String s) {
      this.spr_u201D_ = s;
   }

   @Override
   public boolean spr_u257C__u00B6_/* $VF was: spr╼¶ */() {
      return this.spr_u00B6_;
   }

   @Override
   public Object spr_u00A9__u2018_/* $VF was: spr©‘ */() {
      return this.spr_u2020_;
   }

   public sprfnba spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprfnba a = new sprfnba(this.spr_u203C_, this.spr_u00A9__u2018_/* $VF was: spr©‘ */());
      a.spr_u2557__u00B6_/* $VF was: spr╗¶ */(this.spr_u257C__u00B6_/* $VF was: spr╼¶ */());
      a.spr_u233E__u2026_/* $VF was: spr⌾… */(this.spr_u2591__u2026_/* $VF was: spr░… */());
      a.spr_u00A9__u2026_/* $VF was: spr©… */(this.spr_u2440__u2018_/* $VF was: spr⑀‘ */());
      return a;
   }

   @Override
   public void spr_u00A9__u2026_/* $VF was: spr©… */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   @Override
   public spruba spr_u21C7__u2018_/* $VF was: spr⇇‘ */() {
      return this.spr_u201C_;
   }

   @Override
   public int spr_u2158__u00B6_/* $VF was: spr⅘¶ */() {
      return this.spr_u2026_;
   }

   public sprfnba(sprfnba sprfnba, Object object) {
      this.spr_u203C_ = sprfnba;
      this.spr_u2020_ = object;
      this.spr_u201C_ = new sprlsba(this);
      this.spr_u00B6_ = true;
      this.spr_u201D_ = "";
      this.spr_u00A9__u2026_/* $VF was: spr©… */(false);
      this.spr_u2589__u2026_/* $VF was: spr▉… */(false);
   }

   @Override
   public boolean spr_u2440__u2018_/* $VF was: spr⑀‘ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u2589__u2026_/* $VF was: spr▉… */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   @Override
   public sprnka spr_u222F__u2026_/* $VF was: spr∯… */() {
      return this.spr_u203C_;
   }

   @Override
   public boolean spr_u2546__u2026_/* $VF was: spr╆… */() {
      return this.spr_u2031_;
   }

   @Override
   public String spr_u2591__u2026_/* $VF was: spr░… */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2557__u00B6_/* $VF was: spr╗¶ */(boolean i) {
      this.spr_u00B6_ = (boolean)i;
   }

   public sprfnba(sprfnba sprfnba, Object object, int i) {
      this.spr_u203C_ = sprfnba;
      this.spr_u2020_ = object;
      this.spr_u2026_ = i;
      this.spr_u201C_ = new sprlsba(this);
      this.spr_u00B6_ = true;
      this.spr_u201D_ = "";
      this.spr_u00A9__u2026_/* $VF was: spr©… */(false);
      this.spr_u2589__u2026_/* $VF was: spr▉… */(false);
   }

   @Override
   public void spr_u252E__u2026_/* $VF was: spr┮… */(Object object) {
      this.spr_u2020_ = object;
   }
}
