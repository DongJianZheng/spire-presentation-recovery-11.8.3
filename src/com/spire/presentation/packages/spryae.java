package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;

public class spryae {
   private Vector spr_u201D_;
   private Hashtable spr_u2031_ = new Hashtable();

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_ = new Hashtable();
      this.spr_u201D_ = new Vector();
   }

   public void spr_u258B__u201C_/* $VF was: spr▋“ */(sprtzd sprtzd, boolean i, spra spra) throws IOException {
      this.spr_u2154__u201C_/* $VF was: spr⅔“ */(sprtzd, (boolean)i, spra.spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
   }

   public void spr_u2154__u201C_/* $VF was: spr⅔“ */(sprtzd sprtzd, boolean i, byte[] abyte) {
      if (this.spr_u2031_.containsKey(sprtzd)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprqnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" (15+#,?+p"))
               .append(sprtzd)
               .append(sprmky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0019W\n^\u0019_\u0001\u001b\u0019_\u001c^\u001c"))
               .toString()
         );
      }

      this.spr_u201D_.addElement(sprtzd);
      this.spr_u2031_.put(sprtzd, new sprtie(sprtzd, (boolean)i, new sprlqe(abyte)));
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u201D_.isEmpty();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 2 << 2 ^ 1;
      int l1 = (3 ^ 5) << 3 ^ 5;
      int i2 = 4 << 4 ^ 1 << 1;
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

   public spryae() {
      this.spr_u201D_ = new Vector();
   }

   public sprszd spr_u2023_/* $VF was: spr‣ */() {
      sprtie[] asprtie1 = new sprtie[this.spr_u201D_.size()];
      boolean flag = true;
      sprtie[] asprtie = asprtie1;

      int i;
      for (int j = i = 0; j != this.spr_u201D_.size(); j = i) {
         int k = i;
         sprtie sprtie = (sprtie)this.spr_u2031_.get(this.spr_u201D_.elementAt(i));
         i++;
         asprtie[k] = sprtie;
      }

      return new sprszd(asprtie);
   }
}
