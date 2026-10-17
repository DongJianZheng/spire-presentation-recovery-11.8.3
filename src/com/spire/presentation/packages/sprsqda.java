package com.spire.presentation.packages;

public class sprsqda extends sprluda {
   private static final sprusca spr_u203C_;
   private sprrtda spr_u201D_;
   private spryhda spr_u2031_;

   @Override
   public void spr_u2529__u215E_/* $VF was: spr┩⅞ */(sprcxda sprcxda) {
      if (!spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprcxda, sprrtda.class)) {
         throw new sprquha(sprafba.spr_u2156__u201C_/* $VF was: spr⅖“ */("36\u0005%\u0006/\u0005\"@-\u0005?@/\u0013f\u000e)\u0014f\u0001(@\u00143\u0007@-\u0005?"));
      }

      this.spr_u201D_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprcxda, sprrtda.class);
   }

   @Override
   public void spr_u2500__u215F_/* $VF was: spr─⅟ */(String s) {
      switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:

            this.spr_u2031_ = new spryvda();
            return;
         default:
            this.spr_u2031_ = spryhda.spr_u252D__u215B_/* $VF was: spr┭⅛ */(s);
      }
   }

   public sprsqda(sprcxda sprcxda) {
      this.spr_u2529__u215E_/* $VF was: spr┩⅞ */(sprcxda);
   }

   @Override
   public boolean spr_u2506_/* $VF was: spr┆ */(byte[] abyte, byte[] abyte1) {
      if (this.spr_u201D_ == null) {
         throw new sprvlia(sprsxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("kBZ\nTOF\nVY\u001fK\u001fDJFS\nMOYOMOQIZ"));
      } else if (this.spr_u2031_ == null) {
         throw new sprvlia(
            sprafba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\b#@.\u00015\bf\u0001*\u0007)\u0012/\u0014.\rf\t5@'@(\u0015*\ff\u0012#\u0006#\u0012#\u000e%\u0005h")
         );
      } else if (abyte == null) {
         throw new sprkyja(sprsxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("~WO\u001fXXHwKLB\u001fZ^X^GZ^ZX\u001fCL\n^\nQ_SF\u001fXZLZXZD\\O\u0011"));
      } else {
         return sproaea.spr_u251A__u215E_/* $VF was: spr┚⅞ */(this.spr_u201D_, this.spr_u2031_, abyte, abyte1);
      }
   }

   public sprsqda() {
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = sprafba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b$s3\u000e!w");
      spr_u203C_ = new sprusca(astring);
   }
}
