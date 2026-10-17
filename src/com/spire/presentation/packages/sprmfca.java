package com.spire.presentation.packages;

public enum sprmfca {
   spr_u2031_(sprmcp.spr_u2156__u201C_/* $VF was: spr⅖“ */("^}~w"), (byte)0),
   spr_u203C_(sprmcp.spr_u2156__u201C_/* $VF was: spr⅖“ */("^qfy|"), (byte)1),
   spr_u201D_(sprmcp.spr_u2156__u201C_/* $VF was: spr⅖“ */("UscfOSc{q|"), (byte)2),
   spr_u201C_(sprmcp.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u007f\u007f`~ujOFujdM\\si}ef"), (byte)4),
   spr_u2018_("Symbol", (byte)8);

   private byte spr_u00B6_;
   private String spr_u2026_;

   static {
      sprmfca[] asprmfca = new sprmfca[5];
      boolean flag = true;
      asprmfca[0] = spr_u2031_;
      asprmfca[1] = spr_u203C_;
      asprmfca[2] = spr_u201D_;
      asprmfca[3] = spr_u201C_;
      asprmfca[4] = spr_u2018_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u00B6_;
   }

   public static sprmfca spr_u25A2__u3027_/* $VF was: spr▢〧 */(long i) {
      sprmfca[] asprmfca = values();

      int a;
      for (int k = a = 0; k < asprmfca.length; k = ++a) {
         if (i == asprmfca[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprmfca[a];
         }
      }

      throw new sprdmia(sprmcp.spr_u2156__u201C_/* $VF was: spr⅖“ */("^}0zqdu2dzya0ai\u007fr}|}wkDk`w"));
   }

   private sprmfca(String name, byte value) {
      this.spr_u2026_ = name;
      this.spr_u00B6_ = (byte)value;
   }
}
