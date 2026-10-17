package com.spire.presentation.packages;

import java.util.Vector;

public class sprvfe {
   private sprok spr_u201D_;
   private Vector spr_u2031_ = new Vector();

   public sprvfe() {
      this(sprmhe.spr_u2339_);
   }

   public sprvfe spr_u322C__u20DD__u21C7_/* $VF was: spr㈬⃝⇇ */(sprqge[] asprqge) {
      this.spr_u2031_.addElement(new sprnke(asprqge));
      return this;
   }

   public sprvfe(sprok sprok) {
      this.spr_u201D_ = sprok;
   }

   public sprvfe spr_u250E__u21C7_/* $VF was: spr┎⇇ */(sprtzd sprtzd, String s) {
      this.spr_u2519__u21C6_/* $VF was: spr┙⇆ */(sprtzd, this.spr_u201D_.spr_u233A__uFEFF__u2014_/* $VF was: spr⌺﻿— */(sprtzd, s));
      return this;
   }

   public sprvfe spr_u2587__u21C7_/* $VF was: spr▇⇇ */(sprtzd[] asprtzd, String[] astring) {
      spra[] aspra1 = new spra[astring.length];
      boolean flag = true;
      spra[] aspra = aspra1;

      int i;
      for (int j = i = 0; j != aspra.length; j = i) {
         int k = i;
         spra spra = this.spr_u201D_.spr_u233A__uFEFF__u2014_/* $VF was: spr⌺﻿— */(asprtzd[i], astring[i]);
         i++;
         aspra[k] = spra;
      }

      return this.spr_u2476__u21C7_/* $VF was: spr⑶⇇ */(asprtzd, aspra);
   }

   public sprvfe spr_u2519__u21C6_/* $VF was: spr┙⇆ */(sprtzd sprtzd, spra spra) {
      this.spr_u2031_.addElement(new sprnke(sprtzd, spra));
      return this;
   }

   public sprvfe spr_u2155__u21C7_/* $VF was: spr⅕⇇ */(sprqge sprqge) {
      this.spr_u2031_.addElement(new sprnke(sprqge));
      return this;
   }

   public sprvfe spr_u2476__u21C7_/* $VF was: spr⑶⇇ */(sprtzd[] asprtzd, spra[] aspra) {
      sprqge[] asprqge1 = new sprqge[asprtzd.length];
      boolean flag = true;
      sprqge[] asprqge = asprqge1;

      int i;
      for (int j = i = 0; j != asprtzd.length; j = i) {
         int k = i;
         sprqge sprqge = new sprqge(asprtzd[i], aspra[i]);
         i++;
         asprqge[k] = sprqge;
      }

      return this.spr_u322C__u20DD__u21C7_/* $VF was: spr㈬⃝⇇ */(asprqge);
   }

   public spruhe spr_u2535__u2013_/* $VF was: spr┵– */() {
      sprnke[] asprnke1 = new sprnke[this.spr_u2031_.size()];
      boolean flag = true;
      sprnke[] asprnke = asprnke1;

      int i;
      for (int j = i = 0; j != asprnke.length; j = i) {
         int k = i;
         sprnke sprnke = (sprnke)this.spr_u2031_.elementAt(i);
         i++;
         asprnke[k] = sprnke;
      }

      return new spruhe(this.spr_u201D_, asprnke);
   }
}
