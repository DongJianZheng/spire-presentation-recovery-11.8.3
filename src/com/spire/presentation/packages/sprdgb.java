package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;

public class sprdgb {
   private sprbbe spr_u2031_;

   public sprbbe spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u2031_;
   }

   public sprdgb(sprbbe sprbbe) {
      this.spr_u2031_ = sprbbe;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 4;
      int l1 = (3 ^ 5) << 4 ^ 3;
      int i2 = (2 ^ 5) << 3 ^ 4;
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

   public sprmke spr_u2509__u203B_/* $VF was: spr┉※ */(sprua sprua) throws sprfxa {
      try {
         sprfa sprfa = sprua.spr_u2446_/* $VF was: spr⑆ */(this.spr_u2031_.spr_u2594__u21C7_/* $VF was: spr▔⇇ */());
         ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(this.spr_u2031_.spr_u06E9__u21C6_/* $VF was: spr۩⇆ */());
         return sprmke.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbsa.spr_u203C__u201D_/* $VF was: spr‼” */(sprfa.spr_u2508_/* $VF was: spr┈ */(bytearrayinputstream)));
      } catch (Exception exception) {
         throw new sprfxa(
            new StringBuilder()
               .insert(0, sprxbc.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u0003/\u000f\"\bn\u0019!M<\b/\tn\b \u000e<\u0014>\u0019+\tn\t/\u0019/Wn"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   public sprdgb(byte[] abyte) throws IOException {
      this(spr_u233E__u203B_/* $VF was: spr⌾※ */(abyte));
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */();
   }

   private static sprbbe spr_u233E__u203B_(byte[] arg0) throws IOException {
      try {
         return sprbbe.spr_u2531__u201C_(sprvva.spr_u25D1__u2019_(arg0));
      } catch (ClassCastException var2) {
         throw new sprqwd((new StringBuilder()).insert(0, sprxbc.spr_u2156__u201C_("\u0000/\u0001(\u0002<\u0000+\tn\t/\u0019/Wn")).append(var2.getMessage()).toString(), var2);
      } catch (IllegalArgumentException var3) {
         throw new sprqwd((new StringBuilder()).insert(0, sprbjk.spr_u2156__u201C_("1R0U3A1V8\u00138R(Rf\u0013")).append(var3.getMessage()).toString(), var3);
      }
   }
}
