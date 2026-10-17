package com.spire.presentation.collections;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.TabAlignmentType;
import com.spire.presentation.TabStop;
import com.spire.presentation.packages.spragp;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprrob;
import java.util.Iterator;

public class TabStopList {
   public spragp spr_u201D_ = new spragp();
   public long spr_u2031_;

   public void spr_u2546__u253F_/* $VF was: spr╆┿ */() {
      this.spr_u2031_++;
   }

   public void removeAt(int i) {
      ((TabStop)this.spr_u201D_.spr_u253C__u250D_/* $VF was: spr┼┍ */(i)).spr_u201D_ = null;
      this.spr_u201D_.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void clear() {
      Iterator a;
      for (Iterator iterator1 = a = this.spr_u201D_.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator(); iterator1.hasNext(); iterator1 = a) {
         ((TabStop)a.next()).spr_u201D_ = null;
      }

      this.spr_u201D_.clear();
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void spr_u2519__u3004_/* $VF was: spr┙〄 */(TabStopCollection tabstopcollection) throws DocumentEditException {
      this.clear();
      int i = tabstopcollection.size();

      int a;
      for (int k = a = 0; k < i; k = a) {
         TabStop ax = (TabStop)tabstopcollection.spr_u201D_.spr_u253C__u250D_/* $VF was: spr┼┍ */(a);
         double d0 = ax.getPosition();
         a++;
         this.append(new TabStop(d0, ax.getAlignment()));
      }
   }

   @Override
   public boolean equals(Object object) {
      TabStopCollection a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, TabStopCollection.class)) == null) {
         return super.equals(object);
      }

      int ax;
      if ((ax = this.getCount()) != a.getCount()) {
         return false;
      }

      int axx;
      for (int k = axx = 0; k < ax; k = ++axx) {
         TabStop tabstop = (TabStop)this.spr_u201D_.spr_u253C__u250D_/* $VF was: spr┼┍ */(axx);
         TabStop tabstop1 = (TabStop)a.spr_u201D_.spr_u253C__u250D_/* $VF was: spr┼┍ */(axx);
         if (tabstop.getPosition() != tabstop1.getPosition() || tabstop.getAlignment() != tabstop1.getAlignment()) {
            return false;
         }
      }

      return true;
   }

   public TabStop get(int i) {
      return (TabStop)this.spr_u201D_.spr_u253C__u250D_/* $VF was: spr┼┍ */(i);
   }

   @Override
   public int hashCode() {
      return this.hashCode();
   }

   public int getCount() {
      return this.spr_u201D_.size();
   }

   public int append(TabStop tabstop) throws DocumentEditException {
      if (tabstop.spr_u201D_ != null) {
         throw new DocumentEditException(sprrob.spr_u2156__u201C_/* $VF was: spr⅖“ */("l+Am[jN.KjN&]/N.VjZ9J.\u000f>N("));
      }

      TabStopList tabstoplist1;
      label17: {
         tabstop.spr_u201D_ = (TabStopCollection)this;
         if (this.spr_u201D_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(tabstop.getPosition())) {
            if (((TabStop)this.spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */(tabstop.getPosition())).getAlignment() == TabAlignmentType.LEFT) {
               tabstoplist1 = this;
               this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(tabstop.getPosition(), tabstop);
               break label17;
            }
         } else {
            this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(tabstop.getPosition(), tabstop);
         }

         tabstoplist1 = this;
      }

      tabstoplist1.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      return this.spr_u201D_.spr_u2591__u251F_/* $VF was: spr░┟ */(tabstop.getPosition());
   }

   public void spr_u00A9__u3020_/* $VF was: spr©〠 */(double d0) {
      int a;
      if ((a = this.spr_u201D_.spr_u2591__u251F_/* $VF was: spr░┟ */(d0)) >= 0) {
         this.removeAt(a);
      }
   }
}
