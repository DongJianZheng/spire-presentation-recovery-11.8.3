package com.spire.presentation.packages;

public class sprcry extends sprtwr {
   private long spr_u2020_;
   private long spr_u2026_;
   public static final int spr_u203C_ = 61736;
   private long spr_u201D_;
   private long spr_u2031_;

   public void spr_u252A__u258F_/* $VF was: spr┪▏ */(sprdpx sprdpx) {
      this.spr_u201D_ = sprdpx.spr_u2540_/* $VF was: spr╀ */();
   }

   public long spr_u2031__u2585_/* $VF was: spr‱▅ */() {
      return this.spr_u2031_;
   }

   public sprcry(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public long spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u2026_;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i, this.spr_u201D_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 4, this.spr_u2031_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 8, this.spr_u2020_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 12, this.spr_u2026_ & 4294967295L);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public void spr_u2554__u2551_/* $VF was: spr╔║ */(long i) {
      this.spr_u2026_ = (int)(i & 4294967295L);
   }

   public sprcry() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 61736;
   }

   public sprdpx spr_u2120__u2584_/* $VF was: spr℠▄ */() {
      return sprdpx.spr_u2042__u2585_/* $VF was: spr⁂▅ */(this.spr_u201D_ & 4294967295L);
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 16;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u201D_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i);
      this.spr_u2031_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 4);
      this.spr_u2020_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 8);
      this.spr_u2026_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 12);
   }

   public int spr_u2444__u2555_/* $VF was: spr⑄╕ */() {
      return (int)(this.spr_u2026_ & 4294967295L);
   }

   public void spr_u2528__u2585_/* $VF was: spr┨▅ */(long i) {
      this.spr_u2031_ = i;
   }

   public void spr_u2538__u2584_/* $VF was: spr┸▄ */(int i) {
      this.spr_u2026_ = i;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 61736;
   }
}
