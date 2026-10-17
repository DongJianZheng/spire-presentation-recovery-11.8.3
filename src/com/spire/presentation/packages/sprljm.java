package com.spire.presentation.packages;

import java.util.Vector;

public class sprljm {
   private Vector spr_u201D_ = new Vector();
   private spruu spr_u2031_;

   public sprljm spr_u2527__u2501_/* $VF was: spr┧━ */(sprlem[] asprlem, String[] astring) {
      sprco[] asprco1 = new sprco[astring.length];
      boolean flag = true;
      sprco[] asprco = asprco1;

      int i;
      for (int j = i = 0; j != asprco.length; j = i) {
         int k = i;
         sprco sprco = this.spr_u2031_.spr_u222C__u00AC_/* $VF was: spr∬¬ */(asprlem[i], astring[i]);
         i++;
         asprco[k] = sprco;
      }

      return this.spr_u252A__u2500_/* $VF was: spr┪─ */(asprlem, asprco);
   }

   public sprljm spr_u2512__u2500_/* $VF was: spr┒─ */(sprmem sprmem) {
      this.spr_u201D_.addElement(new sprxjm(sprmem));
      return this;
   }

   public sprljm spr_u252A__u2500_/* $VF was: spr┪─ */(sprlem[] asprlem, sprco[] asprco) {
      sprmem[] asprmem1 = new sprmem[asprlem.length];
      boolean flag = true;
      sprmem[] asprmem = asprmem1;

      int i;
      for (int j = i = 0; j != asprlem.length; j = i) {
         int k = i;
         sprmem sprmem = new sprmem(asprlem[i], asprco[i]);
         i++;
         asprmem[k] = sprmem;
      }

      return this.spr_u2502__u2501_/* $VF was: spr│━ */(asprmem);
   }

   public sprljm(spruu spruu) {
      this.spr_u2031_ = spruu;
   }

   public sprnbm spr_u2535__u2013_/* $VF was: spr┵– */() {
      sprxjm[] asprxjm1 = new sprxjm[this.spr_u201D_.size()];
      boolean flag = true;
      sprxjm[] asprxjm = asprxjm1;

      int i;
      for (int j = i = 0; j != asprxjm.length; j = i) {
         int k = i;
         sprxjm sprxjm = (sprxjm)this.spr_u201D_.elementAt(i);
         i++;
         asprxjm[k] = sprxjm;
      }

      return new sprnbm(this.spr_u2031_, asprxjm);
   }

   public sprljm spr_u2551__u2501_/* $VF was: spr║━ */(sprlem sprlem, sprco sprco) {
      this.spr_u201D_.addElement(new sprxjm(sprlem, sprco));
      return this;
   }

   public sprljm spr_u2502__u2501_/* $VF was: spr│━ */(sprmem[] asprmem) {
      this.spr_u201D_.addElement(new sprxjm(asprmem));
      return this;
   }

   public sprljm spr_u2587__u2500_/* $VF was: spr▇─ */(sprlem sprlem, String s) {
      this.spr_u2551__u2501_/* $VF was: spr║━ */(sprlem, this.spr_u2031_.spr_u222C__u00AC_/* $VF was: spr∬¬ */(sprlem, s));
      return this;
   }

   public sprljm() {
      this(sprebm.spr_u06E9_);
   }
}
