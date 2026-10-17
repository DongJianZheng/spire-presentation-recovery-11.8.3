package com.spire.presentation.packages;

import com.spire.presentation.converter.equation.word.dls.collections.entityCollection.ChangeItemsReflect;
import com.spire.presentation.converter.equation.word.dls.collections.entityCollection.ObjectMethod;
import java.util.Iterator;

@sprtea
public class sprggaa implements Iterable {
   private ChangeItemsReflect spr_u2031_ = new ChangeItemsReflect();

   public void spr_u2532__u25A4_/* $VF was: spr┲▤ */(ObjectMethod objectmethod) {
      if (!this.spr_u2031_.getMethodList().contains(objectmethod)) {
         throw new IllegalArgumentException(sprlhz.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\\5Y7X)\u001d5R/\u001d>E2N/N"));
      }

      this.spr_u2031_.getMethodList().remove(objectmethod);
   }

   public void spr_u224C__u25A4_/* $VF was: spr≌▤ */(int i, sprdzz sprdzz) {
      this.spr_u2031_.dynamicInvoke(i, sprdzz);
   }

   public void spr_u25A4__u25A5_/* $VF was: spr▤▥ */(ObjectMethod objectmethod) {
      if (this.spr_u2031_.getMethodList().contains(objectmethod)) {
         throw new IllegalArgumentException(sprcgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("7*1/3.-k>'-.>/&k:368+8"));
      }

      this.spr_u2031_.getMethodList().add(objectmethod);
   }

   @Override
   public Iterator iterator() {
      return this.spr_u2031_.getMethodList().spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }
}
