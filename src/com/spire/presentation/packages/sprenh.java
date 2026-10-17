package com.spire.presentation.packages;

import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;

public class sprenh extends sprqqe {
   private final sprco spr_u203C_;
   public static final sprenh spr_u201D_ = new sprenh(false, null);
   private final boolean spr_u2031_;

   public <T> T spr_uFE3C__u2339_/* $VF was: spr︼⌹ */(final Class<T> oclass) {
      if (this.spr_u2031_) {
         return (T)(this.spr_u203C_.getClass().isInstance(oclass)
            ? oclass.cast(this.spr_u203C_)
            : AccessController.doPrivileged(
               new PrivilegedAction<T>() {
                  @Override
                  public T run() {
                     try {
                        Class oclass1 = oclass;
                        String s = sprpcr.spr_u2156__u201C_/* $VF was: spr⅖“ */("V2E\u001e_$E6_4T");
                        Class[] aclass = new Class[1];
                        boolean flag = true;
                        aclass[0] = Object.class;
                        Method method = oclass1.getMethod(s, aclass);
                        oclass1 = oclass;
                        Object[] aobject = new Object[1];
                        boolean flag1 = true;
                        aobject[0] = sprenh.this.spr_u203C_;
                        return (T)oclass1.cast(method.invoke(null, aobject));
                     } catch (Exception exception) {
                        throw new IllegalStateException(
                           new StringBuilder()
                              .insert(
                                 0,
                                 sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                                    "\u0001J\u0017I\u0006\u0005\fJ\u0016\u0005\u000bK\u0014J\t@BB\u0007Q+K\u0011Q\u0003K\u0001@BJ\f\u0005\u0016\\\u0012@B"
                                 )
                              )
                              .append(exception.getMessage())
                              .toString(),
                           exception
                        );
                     }
                  }
               }
            ));
      } else {
         return null;
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return !this.spr_u2031_ ? spruxm.spr_u2031_ : this.spr_u2500_/* $VF was: spr─ */().spr_u201C_/* $VF was: spr“ */();
   }

   public sprco spr_u2500_/* $VF was: spr─ */() {
      return !this.spr_u2031_ ? spr_u201D_ : this.spr_u203C_;
   }

   @Override
   public int hashCode() {
      int i = super.hashCode();
      i = 31 * i + (this.spr_u2031_ ? 1 : 0);
      return 31 * i + (this.spr_u203C_ != null ? this.spr_u203C_.hashCode() : 0);
   }

   public static <T> T spr_u2586__u2339_/* $VF was: spr▆⌹ */(Class<T> oclass, Object object) {
      sprenh sprenh;
      return !(sprenh = spr_u2531__u201C_/* $VF was: spr┱“ */(object)).spr_u2031_ ? null : sprenh.spr_uFE3C__u2339_/* $VF was: spr︼⌹ */(oclass);
   }

   public static sprenh spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprenh) {
         return (sprenh)object;
      } else {
         return object instanceof sprco ? new sprenh(true, (sprco)object) : spr_u201D_;
      }
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      } else if (object == null || this.getClass() != object.getClass()) {
         return false;
      } else if (!super.equals(object)) {
         return false;
      } else {
         sprenh sprenh = (sprenh)object;
         if (this.spr_u2031_ != sprenh.spr_u2031_) {
            return false;
         } else {
            return this.spr_u203C_ != null ? this.spr_u203C_.equals(sprenh.spr_u203C_) : sprenh.spr_u203C_ == null;
         }
      }
   }

   public boolean spr_u21C6__u2339_/* $VF was: spr⇆⌹ */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      return this.spr_u2031_
         ? new StringBuilder().insert(0, sprisda.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u001e-\u00076\u00008\u0002Q")).append(this.spr_u203C_).append(")").toString()
         : sprsrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017n\u0005i\u0018x");
   }


    public static  sprco spr_u2554__u2339_(sprenh arg0) {
        return arg0.spr_u203C_;
    }

   private sprenh(boolean arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u203C_ = arg1;
   }
}
