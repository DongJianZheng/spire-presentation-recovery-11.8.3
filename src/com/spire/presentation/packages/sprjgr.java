package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprjgr implements sproq {
   private static final sprusca spr_u203C_;
   private String[] spr_u201D_;
   private sprwvn spr_u2031_ = new sprwvn();

   public sprjgr() {
      String[] astring = new String[9];
      boolean flag = true;
      astring[0] = "animLvl";
      astring[1] = "animOne";
      astring[2] = "bulletEnabled";
      astring[3] = "chMax";
      astring[4] = "chPref";
      astring[5] = "dir";
      astring[6] = "hierBranch";
      astring[7] = "orgChart";
      astring[8] = "resizeHandles";
      this.spr_u201D_ = astring;
   }

   public void spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfr sprhfr, String s) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 0) {
         sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, "http://schemas.openxmlformats.org/drawingml/2006/diagram");

         Iterator a;
         for (Iterator iterator1 = a = this.iterator(); iterator1.hasNext(); iterator1 = a) {
            ((sprivq)a.next()).spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr);
         }
      }
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   public int spr_u258F__u253A_/* $VF was: spr▏┺ */(sprivq sprivq) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprivq);
   }

   public void spr_u25D0__u253B_/* $VF was: spr◐┻ */(sprhfr sprhfr, String s) throws sprpvaa {
      if ((sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, "http://schemas.openxmlformats.org/drawingml/2006/diagram")) != null) {
         sprhfr[] asprhfr;
         sprhfr[] asprhfr2 = asprhfr = sprhfr.spr_u2504__u253B_/* $VF was: spr┄┻ */(this.spr_u201D_, "http://schemas.openxmlformats.org/drawingml/2006/diagram");
         this.spr_u2031_.clear();
         if (asprhfr2.length != 0) {
            sprhfr[] a = asprhfr;
            int i = asprhfr.length;

            int ax;
            for (int k = ax = 0; k < i; k = ax) {
               sprhfr sprhfrx = a[ax];
               sprivq sprivq = null;
               sprivq sprivqx;
               switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     sprivqx = sprivq = new sprgbr();
                     break;
                  case 1:
                     sprivqx = sprivq = new sprdxq();
                     break;
                  case 2:
                     sprivqx = sprivq = new sprher();
                     break;
                  case 3:
                     sprivqx = sprivq = new sprgdr();
                     break;
                  case 4:
                     sprivqx = sprivq = new spryfr();
                     break;
                  case 5:
                     sprivqx = sprivq = new sprmxq();
                     break;
                  case 6:
                     sprivqx = sprivq = new spriyq();
                     break;
                  case 7:
                     sprivqx = sprivq = new sprsxq();
                     break;
                  case 8:
                     sprivq = new sprbzq();
                  default:
                     sprivqx = sprivq;
               }

               sprivqx.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfrx);
               ax++;
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprivq);
            }
         }
      }
   }

   static {
      String[] astring = new String[9];
      boolean flag = true;
      astring[0] = "animLvl";
      astring[1] = "animOne";
      astring[2] = "bulletEnabled";
      astring[3] = "chMax";
      astring[4] = "chPref";
      astring[5] = "dir";
      astring[6] = "hierBranch";
      astring[7] = "orgChart";
      astring[8] = "resizeHandles";
      spr_u203C_ = new sprusca(astring);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public sprivq spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprivq)this.spr_u2031_.get(i);
   }
}
