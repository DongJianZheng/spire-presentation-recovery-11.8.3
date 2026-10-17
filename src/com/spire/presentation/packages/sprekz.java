package com.spire.presentation.packages;

public class sprekz extends sprzmz {
   public static String spr_u201D_ = "default-style";
   public static sprgnz spr_u2031_;

   public sprekz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   static {
      String[] astring = new String[15];
      boolean flag = true;
      astring[0] = "paragraph";
      astring[1] = "text";
      astring[2] = "section";
      astring[3] = "table";
      astring[4] = "table-column";
      astring[5] = "table-row";
      astring[6] = "table-cell";
      astring[7] = "table-page";
      astring[8] = "chart";
      astring[9] = "default";
      astring[10] = "drawing-page";
      astring[11] = "graphic";
      astring[12] = "presentation";
      astring[13] = "control";
      astring[14] = "ruby";
      spr_u2031_ = new sprgnz(astring);
   }

   public void spr_u2547__u2589_/* $VF was: spr╇▉ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u2031_, "family", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), i);
   }

   public sprsgz spr_u2515__u2519_/* $VF was: spr┕┙ */() {
      return sprsgz.spr_uFE3C__u2593_/* $VF was: spr︼▓ */(
         this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u2031_, "family", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), sprsgz.spr_u203C_.spr_u2540_/* $VF was: spr╀ */())
      );
   }
}
