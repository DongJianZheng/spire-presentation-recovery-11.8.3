package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;

/** @deprecated */
public class sprvce {
   private Vector spr_u201D_;
   private Hashtable spr_u2031_ = new Hashtable();

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_ = new Hashtable();
      this.spr_u201D_ = new Vector();
   }

   public void spr_u258B__u201C_/* $VF was: spr▋“ */(sprtzd sprtzd, boolean i, spra spra) {
      try {
         this.spr_u2154__u201C_/* $VF was: spr⅔“ */(sprtzd, (boolean)i, spra.spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprdtaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014T\u0003I\u0003\u0006\u0014H\u0012I\u0015O\u001fAQP\u0010J\u0004CK\u0006"))
               .append(ioexception)
               .toString()
         );
      }
   }

   public void spr_u2154__u201C_/* $VF was: spr⅔“ */(sprtzd sprtzd, boolean i, byte[] abyte) {
      if (this.spr_u2031_.containsKey(sprtzd)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprdqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("hjywcad}c2"))
               .append(sprtzd)
               .append(sprdtaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("QG\u001dT\u0014G\u0015_QG\u0015B\u0014B"))
               .toString()
         );
      }

      this.spr_u201D_.addElement(sprtzd);
      this.spr_u2031_.put(sprtzd, new sprfje((boolean)i, new sprlqe(abyte)));
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u201D_.isEmpty();
   }

   public sprvce() {
      this.spr_u201D_ = new Vector();
   }

   public sprude spr_u2023_/* $VF was: spr‣ */() {
      return new sprude(this.spr_u201D_, this.spr_u2031_);
   }
}
