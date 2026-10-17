package com.spire.presentation.packages;

public class sprnxda extends spravda {
   private spryhda spr_u203C_;
   private static final sprusca spr_u201D_;
   private sprrtda spr_u2031_;

   @Override
   public void spr_u2500__u215F_/* $VF was: spr─⅟ */(String s) {
      switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:

            this.spr_u203C_ = new spryvda();
            return;
         default:
            this.spr_u203C_ = spryhda.spr_u252D__u215B_/* $VF was: spr┭⅛ */(s);
      }
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = sprdqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u001f}\b\u0000\u001ay");
      spr_u201D_ = new sprusca(astring);
   }

   @Override
   public void spr_u2529__u215E_/* $VF was: spr┩⅞ */(sprcxda sprcxda) {
      if (!spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprcxda, sprrtda.class)) {
         throw new sprquha(
            sprevy.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0010X\u0003[\tX\u0004\u001d\u000bX\u0019\u001d\tN@S\u000fI@\\\u000e\u001d2n!\u001d\u000bX\u0019")
         );
      }

      this.spr_u2031_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprcxda, sprrtda.class);
   }

   public sprnxda(sprcxda sprcxda) {
      this.spr_u2529__u215E_/* $VF was: spr┩⅞ */(sprcxda);
   }

   public sprnxda() {
   }

   @Override
   public byte[] spr_uFE3B__u215E_/* $VF was: spr︻⅞ */(byte[] abyte) {
      if (this.spr_u2031_ == null) {
         throw new sprvlia(sprdqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c3-{#>1{!(h:h5=7${:>.>:>&8-"));
      } else if (this.spr_u203C_ == null) {
         throw new sprvlia(
            sprevy.spr_u2156__u201C_/* $VF was: spr⅖“ */("4U\u0005\u001d\b\\\u0013U@\\\fZ\u000fO\tI\bP@T\u0013\u001d\u0001\u001d\u000eH\fQ@O\u0005[\u0005O\u0005S\u0003XN")
         );
      } else if (abyte == null) {
         throw new sprkyja(sprdqp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f >h)/9\u0000:;3h+)))6-/-)h2;{){&.$7h)-=-)-5+>f"));
      } else {
         return sproaea.spr_u25A8__u215E_/* $VF was: spr▨⅞ */(this.spr_u2031_, this.spr_u203C_, abyte);
      }
   }
}
