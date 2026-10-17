package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class sprpsd {
   private sprza spr_u203C_;
   private List spr_u201D_;
   private List spr_u2031_ = new ArrayList();

   public sprpsd spr_u2122__u21AE_/* $VF was: spr™↮ */(sprcyd sprcyd, BigInteger biginteger) {
      this.spr_u2031_.add(sprcyd);
      this.spr_u201D_.add(biginteger);
      return this;
   }

   public sprrod spr_u2449__u21AE_/* $VF was: spr⑉↮ */(spraa spraa) throws spryvd {
      sprlre sprlre = new sprlre();

      int i;
      for (int j = i = 0; j != this.spr_u2031_.size(); j = i) {
         sprcyd sprcyd = (sprcyd)this.spr_u2031_.get(i);
         BigInteger biginteger = (BigInteger)this.spr_u201D_.get(i);
         sprije sprije;
         if ((sprije = this.spr_u203C_.spr_u2516_/* $VF was: spr┖ */(sprcyd.spr_u2509__u201D_/* $VF was: spr┉” */().spr_u2518__u203B_/* $VF was: spr┘※ */())) == null) {
            throw new spryvd(sprtci.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y?T0U*\u001a8S0^~[2]1H7N6W~\\1H~^7];I*\u001a8H1W~I7]0[*O,_"));
         }

         sprpa sprpa;
         try {
            sprpa = spraa.spr_u2446_/* $VF was: spr⑆ */(sprije);
         } catch (sprfya sprfya) {
            throw new spryvd(
               new StringBuilder()
                  .insert(0, sprolj.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\"U.X)\u00148[lW>Q-@)\u0014(]+Q?@v\u0014"))
                  .append(sprfya.getMessage())
                  .toString(),
               sprfya
            );
         }

         sprdrd.spr_u322C__u20DD__u21AE_/* $VF was: spr㈬⃝↮ */(sprcyd.spr_u2509__u201D_/* $VF was: spr┉” */(), sprpa.spr_u233C_/* $VF was: spr⌼ */());
         byte[] abyte = sprpa.spr_u2525_/* $VF was: spr┥ */();
         i++;
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprfse(abyte, biginteger));
      }

      return new sprrod(sprsne.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprpse(sprlre)), this.spr_u203C_);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 1 << 1;
      int k1 = (3 ^ 5) << 3 ^ 2;
      int l1 = 5 << 4 ^ 4 << 1;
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

   public sprpsd() {
      this(new sprggb());
   }

   public sprpsd(sprza sprza) {
      this.spr_u201D_ = new ArrayList();
      this.spr_u203C_ = sprza;
   }
}
