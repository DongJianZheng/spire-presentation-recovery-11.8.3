package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public abstract class sprngk {
   public final sprapm spr_u203C_;
   private final sprgem spr_u201D_ = new sprgem();
   private final sprzql spr_u2031_ = new sprzql();

   public sprzmk spr_u258D__u2446_/* $VF was: spr▍⑆ */(sprirm sprirm) throws sprvgk {
      if (!this.spr_u201D_.spr_u250A__u2013_/* $VF was: spr┊– */()) {
         this.spr_u203C_.spr_u253D__u2501_/* $VF was: spr┽━ */(this.spr_u201D_.spr_u2023_/* $VF was: spr‣ */());
      }

      sprosm sprosm = new sprosm(this.spr_u203C_.spr_u2535__u2013_/* $VF was: spr┵– */(), sprirm);
      return new sprzmk(new sprlvm(sprvr.spr_u2031_, sprosm));
   }

   public void spr_u21C6__u222C_/* $VF was: spr⇆∬ */(sprlem sprlem, boolean i, sprco sprco) throws sprvgk {
      try {
         this.spr_u201D_.spr_u21C6__u222C_/* $VF was: spr⇆∬ */(sprlem, (boolean)i, sprco);
      } catch (IOException ioexception) {
         throw new sprvgk(
            new StringBuilder()
               .insert(
                  0,
                  sprczx.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0012\u001b\u001f\u0014\u001e\u000eQ\u001f\u001f\u0019\u001e\u001e\u0014Z\u0014\u0002\u0005\u001f\u001f\t\u0018\u0015\u001f@Q"
                  )
               )
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public sprngk(sprapm sprapm) {
      this.spr_u203C_ = sprapm;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 1;
      int l1 = 5 << 3 ^ 3;
      int i2 = 4 << 3 ^ 2;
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

   public void spr_u251A__u2446_/* $VF was: spr┚⑆ */(sprigm sprigm) {
      this.spr_u203C_.spr_u251A__u2446_/* $VF was: spr┚⑆ */(sprigm);
   }

   public void spr_u215C__u2444_/* $VF was: spr⅜⑄ */(sprigm sprigm) {
      this.spr_u203C_.spr_u215C__u2444_/* $VF was: spr⅜⑄ */(sprigm);
   }

   public void spr_u2524__u2022_/* $VF was: spr┤• */(BigInteger biginteger) {
      this.spr_u203C_.spr_u2524__u2022_/* $VF was: spr┤• */(biginteger);
   }

   public void spr_u252A__u2444_/* $VF was: spr┪⑄ */(spraem spraem) {
      this.spr_u203C_.spr_u252A__u2444_/* $VF was: spr┪⑄ */(spraem);
   }

   public void spr_u25CF__u2444_/* $VF was: spr●⑄ */(spraem spraem) {
      this.spr_u203C_.spr_u25CF__u2444_/* $VF was: spr●⑄ */(spraem);
   }

   public void spr_u2544__u2446_/* $VF was: spr╄⑆ */(sprigm sprigm) {
      this.spr_u203C_.spr_u2544__u2446_/* $VF was: spr╄⑆ */(sprigm);
   }
}
