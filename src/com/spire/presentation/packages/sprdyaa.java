package com.spire.presentation.packages;

public enum sprdyaa {
   spr_u2026_(sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("=u\u0005}\u001f"), (byte)0),
   spr_u2031_(sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0010g\u0005K0g\u0018u\u001f"), (byte)1),
   spr_u201C_(sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("2{\u001cd\u001dq\tK%q\t`.X\u0010m\u001ea\u0005"), (byte)2),
   spr_u203C_("Symbol", (byte)3);

   private byte spr_u2018_;
   private String spr_u201D_;

   public static sprdyaa spr_u258B__u25A5_/* $VF was: spr▋▥ */(long i) {
      sprdyaa[] asprdyaa = values();

      int a;
      for (int k = a = 0; k < asprdyaa.length; k = ++a) {
         if (i == asprdyaa[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprdyaa[a];
         }
      }

      throw new sprdmia(sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u001e4\u0019u\u0007qQ`\u0019}\u00024\u0002m\u001cv\u001ex\u001es\b@\bd\u0014"));
   }

   static {
      sprdyaa[] asprdyaa = new sprdyaa[4];
      boolean flag = true;
      asprdyaa[0] = spr_u2026_;
      asprdyaa[1] = spr_u2031_;
      asprdyaa[2] = spr_u201C_;
      asprdyaa[3] = spr_u203C_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2018_;
   }

   private sprdyaa(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2018_ = (byte)value;
   }
}
