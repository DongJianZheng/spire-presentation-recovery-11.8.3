package com.spire.presentation.packages;

import java.io.IOException;

public class sprxwg {
   private final String spr_u2026_;
   private final byte[] spr_u203C_;
   private final sprnj spr_u201D_;
   private final byte[] spr_u2031_;

   public String spr_u252E__u232B_/* $VF was: spr┮⌫ */() {
      return this.spr_u2026_;
   }

   public sprirg spr_u2440__u2326_/* $VF was: spr⑀⌦ */(sprog sprog) throws IOException {
      try {
         sproe sproe = sprog.spr_u251A_/* $VF was: spr┚ */(this.spr_u2026_);
         return this.spr_u201D_.spr_u2529_/* $VF was: spr┩ */(sproe.spr_u2521_/* $VF was: spr┡ */(this.spr_u2031_, this.spr_u203C_));
      } catch (IOException ioexception) {
         throw ioexception;
      } catch (sprhjg sprhjg) {
         throw new spragg(
            new StringBuilder()
               .insert(
                  0,
                  sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\b@\u0007A\u001d\u000e\n\\\fO\u001dKIK\u0011Z\u001bO\nZ\u0000A\u0007\u000e\u0006^\f\\\bZ\u0006\\S\u000e")
               )
               .append(sprhjg.getMessage())
               .toString(),
            sprhjg
         );
      } catch (Exception exception) {
         throw new spragg(
            new StringBuilder()
               .insert(0, sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("-A+\\8M!V&\u00198K'Z-J;P&^hR-@hI)P:\u0003h"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   public sprxwg(String s, byte[] abyte, byte[] abyte1, sprnj sprnj) {
      this.spr_u2026_ = s;
      this.spr_u203C_ = abyte;
      this.spr_u2031_ = abyte1;
      this.spr_u201D_ = sprnj;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 2;
      int k1 = 3 << 3;
      int l1 = 3 << 3 ^ 3 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }
}
