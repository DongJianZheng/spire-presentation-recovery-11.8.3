package com.spire.presentation.packages;

public class sprnyq {
   public static final String spr_u201D_ = "<dgm:colorsDef xmlns:dgm=\"http://schemas.openxmlformats.org/drawingml/2006/diagram\" xmlns:a=\"http://schemas.openxmlformats.org/drawingml/2006/main\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" uniqueId=\"urn:microsoft.com/office/officeart/2005/8/colors/accent1_2\" />";
   public final sprxdr spr_u2031_ = new sprxdr();

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) throws sprpvaa {
      this.spr_u2031_.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int l1 = (3 ^ 5) << 3 ^ 2;
      int i2 = (2 ^ 5) << 3 ^ 2 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public void spr_u2505__u253B_/* $VF was: spr┅┻ */(sprkyq sprkyq) throws Exception {
      sprihja a = new sprihja(
         "<dgm:colorsDef xmlns:dgm=\"http://schemas.openxmlformats.org/drawingml/2006/diagram\" xmlns:a=\"http://schemas.openxmlformats.org/drawingml/2006/main\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" uniqueId=\"urn:microsoft.com/office/officeart/2005/8/colors/accent1_2\" />"
      );
      sprkyq.spr_u3181__u253A_/* $VF was: sprㆁ┺ */(new sprniga(a));
      this.spr_u2031_.spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprkyq.spr_u252F__u253B_/* $VF was: spr┯┻ */());
   }
}
