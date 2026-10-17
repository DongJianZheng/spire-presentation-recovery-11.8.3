package com.spire.presentation.packages;

@sprtea
public class sprtwo {
   private String spr_u2020_;
   private int spr_u2026_;
   private String spr_u203C_;
   private static final char spr_u201D_ = '-';
   private boolean spr_u2031_ = false;

   @sprtea
   public void spr_u2524__u2516_/* $VF was: spr┤┖ */(int i) {
      this.spr_u2026_ = i;
   }

   @sprtea
   public String spr_u257C__u2516_/* $VF was: spr╼┖ */() {
      return new StringBuilder().insert(0, Character.toString('-')).append(" ").toString();
   }

   @sprtea
   public int spr_u2588__u2516_/* $VF was: spr█┖ */() {
      return this.spr_u2026_;
   }

   @sprtea
   public void spr_u258C__u2516_/* $VF was: spr▌┖ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   @sprtea
   public void spr_u258B__u2516_/* $VF was: spr▋┖ */(String s) {
      this.spr_u203C_ = s;
   }

   @sprtea
   public void spr_u2339__u2516_/* $VF was: spr⌹┖ */(String s) {
      this.spr_u2020_ = s;
   }

   @sprtea
   public String spr_u322E__u20DE__u2516_/* $VF was: spr㈮⃞┖ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public boolean spr_u252B__u2516_/* $VF was: spr┫┖ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public String spr_u25A8__u2516_/* $VF was: spr▨┖ */() {
      return new StringBuilder().insert(0, this.spr_u2020_).append(" ").toString();
   }

   public sprtwo() {
      this.spr_u2020_ = "1.";
      this.spr_u203C_ = "";
      this.spr_u2026_ = 0;
   }
}
