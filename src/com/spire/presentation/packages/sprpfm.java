package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;

/** @deprecated */
public class sprpfm {
   private Vector spr_u201D_;
   private Hashtable spr_u2031_ = new Hashtable();

   public void spr_u21C6__u222C_/* $VF was: spr⇆∬ */(sprlem sprlem, boolean i, sprco sprco) {
      try {
         this.spr_u215E__u222C_/* $VF was: spr⅞∬ */(sprlem, (boolean)i, sprco.spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0, sprvgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0018\u001c\u0005\u001cJ\u000b\u0004\r\u0005\n\u0003\u0000\rN\u001c\u000f\u0006\u001b\u000fTJ")
               )
               .append(ioexception)
               .toString()
         );
      }
   }

   public sprpfm() {
      this.spr_u201D_ = new Vector();
   }

   public sprmbm spr_u2023_/* $VF was: spr‣ */() {
      return new sprmbm(this.spr_u201D_, this.spr_u2031_);
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_ = new Hashtable();
      this.spr_u201D_ = new Vector();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ (3 ^ 5) << 1;
      int l1 = 3 << 3 ^ 3;
      int i2 = 3 << 3 ^ 3;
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

   public void spr_u215E__u222C_/* $VF was: spr⅞∬ */(sprlem sprlem, boolean i, byte[] abyte) {
      if (this.spr_u2031_.containsKey(sprlem)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprzuo.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u0016$\u000b>\u001d9\u0001>N"))
               .append(sprlem)
               .append(sprvgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u000b\u0002\u0018\u000b\u000b\n\u0013N\u000b\n\u000e\u000b\u000e"))
               .toString()
         );
      }

      this.spr_u201D_.addElement(sprlem);
      this.spr_u2031_.put(sprlem, new spryim((boolean)i, new sprfvg(abyte)));
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u201D_.isEmpty();
   }
}
