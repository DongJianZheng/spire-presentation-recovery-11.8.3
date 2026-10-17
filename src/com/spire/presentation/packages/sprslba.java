package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Iterator;

public final class sprslba implements sprww {
   public int spr_u203C_ = 0;
   private spryrba spr_u201D_;
   private sprwvn spr_u2031_ = new sprwvn();

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   public sprkpba spr_u252A__u2538_/* $VF was: spr┪┸ */() throws Exception {
      spryfz spryfz = new spryfz(
         new StringBuilder()
            .insert(0, sproxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("]L\u0012U$J\u0012G\u0003}"))
            .append(this.spr_u201D_.spr_u2020_.spr_u2544__u2591_/* $VF was: spr╄░ */())
            .append(sprlcd.spr_u2156__u201C_/* $VF was: spr⅖“ */("R+\u0011?"))
            .toString()
      );
      sprxhba sprxhba = this.spr_u201D_.spr_u2020_;
      spryfz.spr_u00B6_ = new sprtjba();
      (spryfz.spr_u00B6_.spr_u00AE_ = spryfz).spr_u00B6_.spr_u2022_ = new sprpcz();
      sprxhba.spr_u2449__u322C__u20DD_/* $VF was: spr⑉㈬⃝ */(spryfz.spr_u00B6_);
      sprxhba.spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(spryfz.spr_u2018_, spryfz);
      spryfz.spr_u201C_ = "application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml";
      spryfz spryfzx = new spryfz(sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(spryfz.spr_u2018_));
      spryfzx.spr_u2020_ = spryfz.spr_u00B6_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */();
      spryfzx.spr_u201C_ = "application/vnd.openxmlformats-package.relationships+xml";
      sprxhba.spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(spryfzx.spr_u2018_, spryfzx);
      sprkpba sprkpba = new sprkpba(this.spr_u201D_, (sprvhba)spryfz.spr_u00B6_.spr_u252F__u253B_/* $VF was: spr┯┻ */(), this.spr_u201D_.spr_u00A9_);
      if ("*".equals(sprkpba.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
         sprkpba.spr_u2503__u00AC_/* $VF was: spr┃¬ */(new StringBuilder().insert(0, sproxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u001fG\u0012V")).append(this.spr_u203C_).toString());
      }

      sprkpba.spr_u2512__u222F_/* $VF was: spr┒∯ */(this.spr_u203C_++);
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprkpba);
      return sprkpba;
   }

   @Override
   public int size() {
      return this.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
   }

   public sprkpba spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprkpba)this.spr_u2031_.get(i);
   }

   public sprkpba spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(String s) throws Exception {
      sprkpba sprkpba = this.spr_u252A__u2538_/* $VF was: spr┪┸ */();
      sprkpba.spr_u2503__u00AC_/* $VF was: spr┃¬ */(s);
      return sprkpba;
   }

   public void spr_u215C__u2505_/* $VF was: spr⅜┅ */(Object[] aobject, int i) {
      sprovja.spr_u232D__u2444__uFEFF__u2014_/* $VF was: spr⌭⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u2031_), aobject, i);
   }

   public sprslba(spryrba spryrba) {
      this.spr_u201D_ = spryrba;
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   public int spr_u222D__u3004_/* $VF was: spr∭〄 */(sprkpba sprkpba) {
      if (this.spr_u203C_ < sprkpba.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */()) {
         this.spr_u203C_ = sprkpba.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() + 1;
      }

      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprkpba);
   }

   public sprkpba spr_u251A_/* $VF was: spr┚ */(String s) {
      Iterator iterator = this.spr_u2031_.iterator();

      while (iterator.hasNext()) {
         sprkpba a;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((a = (sprkpba)iterator.next()).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), s)) {
            return a;
         }
      }

      return null;
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }
}
