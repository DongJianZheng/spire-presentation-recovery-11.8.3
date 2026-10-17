package com.spire.presentation.packages;

public class sprdxx extends sprppx {
   private sprwdy spr_u00B6_;
   private int spr_u201C_ = 1;
   private int spr_u2018_;
   private sprwdy spr_u2020_ = new sprwdy();
   private boolean spr_u2026_;
   private boolean spr_u203C_;
   private boolean spr_u201D_;
   public static final int spr_u2031_ = 1045;

   public int spr_u2021__u2588_/* $VF was: spr‡█ */() {
      return this.spr_u201C_;
   }

   public boolean spr_u232D__u2588_/* $VF was: spr⌭█ */() {
      return this.spr_u201D_;
   }

   public void spr_u2521__u2587_/* $VF was: spr┡▇ */(int i) {
      this.spr_u201C_ = i;
   }

   public void spr_u2327__u2587_/* $VF was: spr⌧▇ */(sprwdy sprwdy) {
      this.spr_u2020_ = sprwdy;
   }

   public sprwdy spr_u2020__u2588_/* $VF was: spr†█ */() {
      return this.spr_u2020_;
   }

   public void spr_u2512__u2587_/* $VF was: spr┒▇ */(int i) {
      this.spr_u2018_ = i;
   }

   public void spr_u2550__u2587_/* $VF was: spr═▇ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      this.spr_u2020_.spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
      this.spr_u00B6_.spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)this.spr_u2018_);
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)this.spr_u201C_);
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(this.spr_u232D__u2588_/* $VF was: spr⌭█ */() ? 1 : 0));
      byte b0;
      sprdxx sprdxx;
      if (this.spr_u2476__u2588_/* $VF was: spr⑶█ */()) {
         b0 = 1;
         sprdxx = this;
      } else {
         b0 = 0;
         sprdxx = this;
      }

      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(b0 + (sprdxx.spr_u232E__u2587_/* $VF was: spr⌮▇ */() ? 2 : 0)));
   }

   public int spr_u2339__u2587_/* $VF was: spr⌹▇ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u2020_.spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo);
      this.spr_u00B6_.spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo);
      this.spr_u2018_ = sprujo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255;
      this.spr_u201C_ = sprujo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255;
      this.spr_u257D__u2587_/* $VF was: spr╽▇ */(sprujo.spr_u2501__u00A9_/* $VF was: spr━© */() != 0);
      byte a;
      this.spr_u2550__u2587_/* $VF was: spr═▇ */(((a = (byte)(sprujo.spr_u2501__u00A9_/* $VF was: spr━© */() & 0xFF)) & 255 & 1) != 0);
      this.spr_u2515__u2587_/* $VF was: spr┕▇ */((a & 255 & 2) != 0);
   }

   public void spr_u2515__u2587_/* $VF was: spr┕▇ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public void spr_u2515__u2584_/* $VF was: spr┕▄ */() {
      this.spr_u2020_ = new sprwdy(-156200006, 1000000000);
      this.spr_u00B6_ = new sprwdy(-946600019, 1000000000);
      this.spr_u2018_ = 1;
      this.spr_u201C_ = 1;
      this.spr_u257D__u2587_/* $VF was: spr╽▇ */(false);
      this.spr_u2550__u2587_/* $VF was: spr═▇ */(false);
      this.spr_u2515__u2587_/* $VF was: spr┕▇ */(false);
   }

   public void spr_u25A8__u2587_/* $VF was: spr▨▇ */(sprwdy sprwdy) {
      this.spr_u00B6_ = sprwdy;
   }

   public sprwdy spr_u2501__u2588_/* $VF was: spr━█ */() {
      return this.spr_u00B6_;
   }

   public void spr_u257D__u2587_/* $VF was: spr╽▇ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public boolean spr_u232E__u2587_/* $VF was: spr⌮▇ */() {
      return this.spr_u2026_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 20;
   }

   public sprdxx() {
      this.spr_u00B6_ = new sprwdy();
      this.spr_u2018_ = 1;
      this.spr_u2515__u2587_/* $VF was: spr┕▇ */(false);
      this.spr_u2550__u2587_/* $VF was: spr═▇ */(false);
      this.spr_u257D__u2587_/* $VF was: spr╽▇ */(false);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(1045);
   }

   public boolean spr_u2476__u2588_/* $VF was: spr⑶█ */() {
      return this.spr_u203C_;
   }
}
