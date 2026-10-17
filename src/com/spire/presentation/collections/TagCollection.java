package com.spire.presentation.collections;

import com.spire.presentation.packages.sprjsy;
import com.spire.presentation.packages.sprkyq;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprusy;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprww;

public final class TagCollection extends TagList implements sprww {
   public TagCollection(sprkyq sprkyq) {
      super(sprkyq);
   }

   public void copyTo(Object[] aobject, int i) {
      this.spr_u203C_.copyTo(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), i);
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }

   public TagCollection(sprusy sprusy) {
      super(sprusy);
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   @Override
   public int size() {
      return this.getCount();
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public TagCollection() {
   }

   public String[] spr_u3027__u3004_/* $VF was: spr〧〄 */() {
      String[] astring1 = new String[this.spr_u203C_.spr_u257C__u00AC_/* $VF was: spr╼¬ */().size()];
      boolean flag = true;
      String[] astring = astring1;
      int i = 0;

      sprtca a;
      for (sprtca sprtcax = a = this.spr_u203C_.spr_u257C__u00AC_/* $VF was: spr╼¬ */().iterator(); sprtcax.hasNext(); sprtcax = a) {
         int j = i;
         String s = (String)a.next();
         i++;
         astring[j] = s;
      }

      return astring;
   }

   @Override
   public sprtca iterator() {
      return this.spr_u203C_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   public TagCollection(sprjsy sprjsy) {
      super(sprjsy);
   }
}
