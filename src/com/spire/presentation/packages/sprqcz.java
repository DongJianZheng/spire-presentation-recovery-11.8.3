package com.spire.presentation.packages;

public class sprqcz extends sprtwr {
   public static final int spr_u201D_ = 12052;
   public spriuaa spr_u2031_;

   public sprqcz(String s) {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2026_ = 12052;
      this.spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)0);
      this.spr_u25A9__u2543_/* $VF was: spr▩╃ */((short)15);
      this.spr_u2031_ = new spriuaa(s);
   }

   public static sprqcz spr_u2538__u258F_/* $VF was: spr┸▏ */(spreen spreen, Object object) throws Exception {
      sprwsy a;
      byte[] abyte1 = new byte[(int)((a = sprwsy.spr_u2523__u2588_/* $VF was: spr┣█ */(spreen)).spr_u2031_ & 4294967295L)];
      boolean flag = true;
      byte[] ax = abyte1;
      spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte1, 0, (int)(a.spr_u2031_ & 4294967295L));
      return (sprqcz)sprupy.spr_u251D__u2590_/* $VF was: spr┝▐ */(
         object,
         (short)(a.spr_u258C__u258F_/* $VF was: spr▌▏ */() << 4 & 4294967295L | a.spr_u2550__u258F_/* $VF was: spr═▏ */() & 4294967295L & 15L),
         a.spr_u203C_ & 65535,
         0,
         (int)(a.spr_u2031_ & 4294967295L),
         ax
      );
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8 + this.spr_u2031_.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 12052;
   }

   public sprqcz(Object object, byte[] abyte) throws Exception {
      super(object, 0, 0, 0, abyte);
      this.spr_u2026_ = 12052;
      this.spr_u00AC__u2544_/* $VF was: spr¬╄ */(abyte, 0, 0);
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) throws Exception {
      this.spr_u2031_ = spriuaa.spr_u2523__u2588_/* $VF was: spr┣█ */(new sprpdja(abyte));
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      this.spr_u2031_.spr_u2449__u2543_/* $VF was: spr⑉╃ */(i, abyte);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }
}
