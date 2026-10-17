package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public class sprvdm extends sprtem {
   private byte spr_u203C_;
   private byte spr_u201D_;
   private byte spr_u2031_;

   public sprvdm(sprlem sprlem, BigInteger biginteger, int i, int j) {
      super(sprlem, biginteger);
      this.spr_u2031_ = 1;
      this.spr_u203C_ = (byte)i;
      this.spr_u201D_ = (byte)j;
      this.spr_u246B__u2476_/* $VF was: spr⑫⑶ */();
      this.spr_u2013__u2476_/* $VF was: spr–⑶ */();
   }

   public byte spr_u2541__u2013_/* $VF was: spr╁– */() {
      return this.spr_u203C_;
   }

   public byte spr_u2446__u2440_/* $VF was: spr⑆⑀ */() {
      return this.spr_u2031_;
   }

   public byte spr_u2019__u2476_/* $VF was: spr’⑶ */() {
      return this.spr_u201D_;
   }

   public sprvdm(sprmam sprmam) throws IOException {
      super(sprmam);
      byte[] abyte1 = new byte[sprmam.read()];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (abyte1.length != 3) {
         throw new IllegalStateException(
            sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b<\u0005x\u00139\u00119\u000e=\u0017=\u0011+C+\n\"\u0006x\f>CkC=\u001b(\u0006;\u0017=\u0007v")
         );
      }

      sprmam.spr_u21A0__u00A9_/* $VF was: spr↠© */(abyte);
      this.spr_u2031_ = abyte[0];
      this.spr_u203C_ = abyte[1];
      this.spr_u201D_ = abyte[2];
      this.spr_u246B__u2476_/* $VF was: spr⑫⑶ */();
      this.spr_u2013__u2476_/* $VF was: spr–⑶ */();
   }

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      super.spr_u2504__u2013_/* $VF was: spr┄– */(sprjah);
      sprjah.write(3);
      sprjah.write(this.spr_u2031_);
      sprjah.write(this.spr_u203C_);
      sprjah.write(this.spr_u201D_);
   }

   public sprvdm(sprlem sprlem, spreuh spreuh, int i, int j) {
      super(sprlem, spreuh);
      this.spr_u2031_ = 1;
      this.spr_u203C_ = (byte)i;
      this.spr_u201D_ = (byte)j;
      this.spr_u246B__u2476_/* $VF was: spr⑫⑶ */();
      this.spr_u2013__u2476_/* $VF was: spr–⑶ */();
   }

   private void spr_u246B__u2476_() {
      switch (this.spr_u203C_) {
         case 8:
         case 9:
         case 10:
            return;
         default:
            throw new IllegalStateException(sprugg.spr_u2156__u201C_("Tdom<dpbswuqth<hivh%~`<VTD17)3<jn%oqnjrbyw2"));
      }
   }

   private void spr_u2013__u2476_() {
      switch (this.spr_u201D_) {
         case 7:
         case 8:
         case 9:
            return;
         default:
            throw new IllegalStateException(sprugg.spr_u2156__u201C_("Vehq`hwuf<ny|<dpbswuqth<hivh%~`<DYV14.=<jn%oqnjrbyw2"));
      }
   }
}
