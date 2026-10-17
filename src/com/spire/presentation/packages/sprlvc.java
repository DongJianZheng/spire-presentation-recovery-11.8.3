package com.spire.presentation.packages;

public class sprlvc implements spric {
   public final spruad spr_u2031_;

   public sprlvc(spruad spruad) {
      this.spr_u2031_ = spruad;
   }

   @Override
   public byte[] spr_u2153_/* $VF was: spr⅓ */(sprhgb sprhgb) {
      byte[] abyte2 = new byte[(((sprnid)sprhgb).spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */().bitLength() + 7) / 8];
      boolean flag = true;
      byte[] abyte = abyte2;
      byte[] abyte1;
      if ((abyte1 = sprvpa.spr_u2508__u201D_/* $VF was: spr┈” */(((sprmgd)sprhgb).spr_u3181_())).length > abyte.length) {
         throw new IllegalArgumentException(
            sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "_\u001fb\u001ei\b\u007f]\u007fZ|\u000fn\u0016e\u0019,\u0011i\u0003,\u0016c\u0014k\u001f~Zx\u0012m\u0014,\u001ft\ni\u0019x\u001fhT"
            )
         );
      }

      System.arraycopy(abyte1, 0, abyte, abyte.length - abyte1.length, abyte1.length);
      return abyte;
   }
}
