package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprigy implements Iterable, sprkq, Cloneable {
   private spragp spr_u2031_ = new spragp();

   @sprtea
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      long a = sprfgja.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u2031_.size());

      Iterator ax;
      for (Iterator iterator1 = ax = this.spr_u2031_.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator(); iterator1.hasNext(); iterator1 = ax) {
         ((sprecy)ax.next()).spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
      }
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      ((sprecy)this.spr_u2031_.spr_u253C__u250D_/* $VF was: spr┼┍ */(i)).spr_u258E__u2585_/* $VF was: spr▎▅ */(null);
      this.spr_u2031_.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   public void spr_uFEFF__u2014__u2586_/* $VF was: spr﻿—▆ */(int i) {
      int a;
      if ((a = this.spr_u2031_.spr_u2591__u251F_/* $VF was: spr░┟ */((short)i)) >= 0) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(a);
      }
   }

   public sprecy spr_u2122__u2585_/* $VF was: spr™▅ */(int i) {
      return this.spr_u2031_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(i) ? (sprecy)this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(i) : null;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public sprigy() {
   }

   @sprtea
   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return 2 + this.spr_u2031_.size() * 4;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2031_.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprecy)a.next()).spr_u258E__u2585_/* $VF was: spr▎▅ */(null);
      }

      this.spr_u2031_.clear();
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   @sprtea
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      int a = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
      this.spr_u2031_.clear();

      int ax;
      for (int k = ax = 0; k < (a & 65535); k = ax) {
         ax++;
         this.spr_u222C__u2586_/* $VF was: spr∬▆ */(new sprecy(sprujo));
      }
   }

   @sprtea
   public boolean spr_u25A4__u2585_/* $VF was: spr▤▅ */(sprigy sprigy) {
      if (this.spr_u2031_.size() != sprigy.spr_u2031_.size()) {
         return false;
      }

      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
         sprecy sprecy = (sprecy)this.spr_u2031_.spr_u253C__u250D_/* $VF was: spr┼┍ */(a);
         sprecy sprecyx = (sprecy)sprigy.spr_u2031_.spr_u253C__u250D_/* $VF was: spr┼┍ */(a);
         if (sprecy.spr_u25A6_/* $VF was: spr▦ */() != sprecyx.spr_u25A6_/* $VF was: spr▦ */() || sprecy.spr_u251A__u2586_/* $VF was: spr┚▆ */() != sprecyx.spr_u251A__u2586_/* $VF was: spr┚▆ */()
            )
          {
            return false;
         }
      }

      return true;
   }

   public sprecy spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprecy)this.spr_u2031_.spr_u253C__u250D_/* $VF was: spr┼┍ */(i);
   }

   @Override
   public Iterator iterator() {
      return this.spr_u2031_.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();
   }

   public sprigy(sprujo sprujo) throws Exception {
      this.spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo);
   }

   public int spr_u222C__u2586_/* $VF was: spr∬▆ */(sprecy sprecy) throws Exception {
      if (sprecy.spr_u2588__u2585_/* $VF was: spr█▅ */() != null) {
         throw new sprdwaa(sprlcd.spr_u2156__u201C_/* $VF was: spr⅖“ */("9!\u000e<\u000es\u0015=\\2\u00187\\'\u001d1"));
      }

      sprecy.spr_u258E__u2585_/* $VF was: spr▎▅ */(this);
      if (this.spr_u2031_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprecy.spr_u25A6_/* $VF was: spr▦ */())) {
         if (((sprecy)this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprecy.spr_u25A6_/* $VF was: spr▦ */())).spr_u251A__u2586_/* $VF was: spr┚▆ */() == 0) {
            this.spr_u2031_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprecy.spr_u25A6_/* $VF was: spr▦ */(), sprecy);
            return this.spr_u2031_.spr_u2591__u251F_/* $VF was: spr░┟ */(sprecy.spr_u25A6_/* $VF was: spr▦ */());
         }
      } else {
         this.spr_u2031_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprecy.spr_u25A6_/* $VF was: spr▦ */(), sprecy);
      }

      return this.spr_u2031_.spr_u2591__u251F_/* $VF was: spr░┟ */(sprecy.spr_u25A6_/* $VF was: spr▦ */());
   }
}
