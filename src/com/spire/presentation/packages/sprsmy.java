package com.spire.presentation.packages;

public class sprsmy extends sprtwr {
   private int spr_u2022_;
   private int spr_u00AE_;
   private long spr_u00A9_;
   private int spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   public static final int spr_u2020_ = 4085;
   private int spr_u203C_ = 28;
   private int spr_u201D_;

   public void spr_u2530__u258E_/* $VF was: spr┰▎ */(int i) {
      this.spr_u2019_ = i;
   }

   public int spr_u2500__u258F_/* $VF was: spr─▏ */() {
      return this.spr_u201C_;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4085;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 0 + i, (int)(this.spr_u00A9_ & 4294967295L));
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 4 + i, 50335164);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 8 + i, this.spr_u00B6_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 12 + i, this.spr_u00AE_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 16 + i, this.spr_u201C_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 20 + i, this.spr_u2022_);
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, 24 + i, (short)this.spr_u2019_);
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, 26 + i, (short)18);
      if (this.spr_u201D_ != 0) {
         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 28 + i, this.spr_u201D_);
      }

      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public void spr_u2122__u258E_/* $VF was: spr™▎ */(int i) {
      this.spr_u00B6_ = i;
   }

   public int spr_u2532__u2585_/* $VF was: spr┲▅ */() {
      return this.spr_u201D_;
   }

   public int spr_u2534__u258E_/* $VF was: spr┴▎ */() {
      return this.spr_u2019_;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) throws sprpvaa {
      this.spr_u203C_ = j;
      this.spr_u00A9_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      this.spr_u00B6_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 8);
      this.spr_u00AE_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 12);
      this.spr_u201C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 16);
      this.spr_u2022_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 20);
      this.spr_u2019_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + 24);
      switch (j) {
         case 28:

            this.spr_u2509__u258F_/* $VF was: spr┉▏ */(0);
            return;
         case 32:
            this.spr_u2509__u258F_/* $VF was: spr┉▏ */(sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 28));
            return;
         default:
            throw new sprpvaa(sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u0000~\u001cvRb\u001bk\u00171\u001dwRD\u0001t\u0000T\u0016x\u0006P\u0006~\u001f?"));
      }
   }

   public void spr_u215C__u258D_/* $VF was: spr⅜▍ */(int i) {
      this.spr_u201C_ = i;
   }

   public int spr_u2525__u258E_/* $VF was: spr┥▎ */() {
      return this.spr_u2022_;
   }

   public void spr_u2502__u258E_/* $VF was: spr│▎ */(long i) {
      this.spr_u00A9_ = i;
   }

   public sprsmy(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
      this.spr_u00A9_ = 256L;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return this.spr_u203C_;
   }

   public long spr_u252C__u258E_/* $VF was: spr┬▎ */() {
      return this.spr_u00A9_;
   }

   public sprsmy() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u00A9_ = 256L;
      this.spr_u2026_ = 4085;
   }

   public void spr_u2509__u258F_/* $VF was: spr┉▏ */(int i) {
      sprsmy sprsmy;
      if (i == 0) {
         sprsmy = this;
         this.spr_u203C_ = 28;
      } else {
         sprsmy = this;
         this.spr_u203C_ = 32;
      }

      sprsmy.spr_u201D_ = i;
   }

   public void spr_u3004__u2584_/* $VF was: spr〄▄ */(int i) {
      this.spr_u00AE_ = i;
   }

   public int spr_u253C__u2585_/* $VF was: spr┼▅ */() {
      return this.spr_u00AE_;
   }

   public int spr_u2508__u2585_/* $VF was: spr┈▅ */() {
      return this.spr_u00B6_;
   }

   public void spr_u2026__u258F_/* $VF was: spr…▏ */(int i) {
      this.spr_u2022_ = i;
   }
}
