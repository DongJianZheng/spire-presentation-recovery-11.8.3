package com.spire.presentation.packages;

import java.lang.reflect.Method;
import java.security.PrivilegedAction;

public final class sprqih<T> implements PrivilegedAction<T> {
   public final sprvlh spr_u203C_;
   public final sprzdh spr_u201D_;
   public final java.lang.Class spr_u2031_;

   public sprqih(sprzdh sprzdh, sprvlh sprvlh, Class oclass) {
      this.spr_u201D_ = sprzdh;
      this.spr_u203C_ = sprvlh;
      this.spr_u2031_ = oclass;
   }

   @Override
   public T run() {
      try {
         sprco sprco = sprnfh.spr_u2581__u2339_/* $VF was: spr▁⌹ */(sprzdh.spr_u232E__u232D_/* $VF was: spr⌮⌭ */(this.spr_u201D_), this.spr_u203C_);
         Class oclass = this.spr_u2031_;
         String s = sprpxo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0001l-v\u0017l\u0005v\u0007}");
         Class[] aclass = new Class[1];
         boolean flag = true;
         aclass[0] = Object.class;
         Method method = oclass.getMethod(s, aclass);
         oclass = this.spr_u2031_;
         Object[] aobject = new Object[1];
         boolean flag1 = true;
         aobject[0] = sprco;
         return (T)oclass.cast(method.invoke(null, aobject));
      } catch (Exception exception) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(
                  0,
                  sprjdda.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "s\u001ce\u001ftS~\u001cdSy\u001df\u001c{\u00160\u0014u\u0007Y\u001dc\u0007q\u001ds\u00160\u001c~Sd\n`\u00160"
                  )
               )
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }
}
