package com.spire.presentation.packages;

public class sprvmy extends sprtwr {
   public sprqjy spr_u2020_;
   private long spr_u2026_;
   private long spr_u203C_;
   public static final int spr_u201D_ = 4063;

   public long spr_u2578__u2545_/* $VF was: spr╸╅ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u203C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      this.spr_u2026_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 4);
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 0, (int)(this.spr_u203C_ & 4294967295L));
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 4, (int)(this.spr_u2026_ & 4294967295L));
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public void spr_u201C__u258E_/* $VF was: spr“▎ */(long i) {
      this.spr_u203C_ = i;
   }

   public sprvmy(sprqjy sprqjy) {
      this.spr_u2026_ = 4063;
      this.spr_u2020_ = sprqjy;
      this.spr_u2019_ = sprqjy.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2019_;
   }

   public sprvmy(Object object, int i, int j, int k, byte[] abyte, sprqjy sprqjy) {
      this.spr_u2026_ = i;
      this.spr_u2020_ = sprqjy;
      this.spr_u2019_ = object;
      this.spr_u00AC__u2544_/* $VF was: spr¬╄ */(abyte, j, k);
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4063;
   }

   public void spr_u252A__u2550_/* $VF was: spr┪═ */(long i) {
      this.spr_u2026_ = i;
   }

   public long spr_u2503__uFE34_/* $VF was: spr┃︴ */() {
      return this.spr_u2026_;
   }

   public sprvmy() {
      this.spr_u2026_ = 4063;
   }
}
