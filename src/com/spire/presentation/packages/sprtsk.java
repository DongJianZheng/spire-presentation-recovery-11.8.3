package com.spire.presentation.packages;

public class sprtsk extends sprixk {
   private static final int spr_static_spr_u201D_ = 20;

   @Override
   public void spr_u253A_/* $VF was: spr┺ */(sprgye sprgye) {
      this.spr_u201D_ = sprgye.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      this.spr_u2031_ = (sprgye.spr_u251B__u2046_/* $VF was: spr┛⁆ */() + 7) / 8;
      if (this.spr_u2031_ == 0 || this.spr_u2031_ == 21) {
         this.spr_u2031_ = 24;
      } else if (this.spr_u2031_ == 14) {
         this.spr_u2031_ = 16;
      } else if (this.spr_u2031_ != 24 && this.spr_u2031_ != 16) {
         throw new IllegalArgumentException(sprzjh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eb\tB>BzL?^zJ/T.\u00078Bz\u0016c\u0015zH(\u0007k\u0015b\u00078N.TzK5I=\t"));
      }

      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(spriln.spr_u2156__u201C_/* $VF was: spr⅖“ */("4R#r\u0014r;r\tP\u0015y"), 112, null, spriil.spr_u2018_));
   }

   @Override
   public byte[] spr_u258B__uFE3C_/* $VF was: spr▋︼ */() {
      byte[] abyte1 = new byte[this.spr_u2031_];
      boolean flag = true;
      byte[] abyte = abyte1;
      int i = 0;

      do {
         i++;
         this.spr_u201D_.nextBytes(abyte);
         sprwwk.spr_u2509__u2030_/* $VF was: spr┉‰ */(abyte);
      } while (i < 20 && (sprwwk.spr_u2122__uFE3C_/* $VF was: spr™︼ */(abyte, 0, abyte.length) || !sprwwk.spr_u215D__u2446_/* $VF was: spr⅝⑆ */(abyte, 0)));

      if (!sprwwk.spr_u2122__uFE3C_/* $VF was: spr™︼ */(abyte, 0, abyte.length) && sprwwk.spr_u215D__u2446_/* $VF was: spr⅝⑆ */(abyte, 0)) {
         return abyte;
      } else {
         throw new IllegalStateException(sprzjh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fI;E6BzS5\u0007=B4B(F.Bzc\u001ftwb\u001ebzL?^"));
      }
   }
}
