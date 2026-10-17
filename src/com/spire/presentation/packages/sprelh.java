package com.spire.presentation.packages;

import java.lang.reflect.Method;
import java.security.PrivilegedAction;

public class sprelh<T> implements PrivilegedAction<T> {
   // $VF: synthetic field
   public final Class spr_u201D_;
   // $VF: synthetic field
   public final sprenh spr_u2031_;

   public sprelh(sprenh arg0, Class arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
   }
   @Override
   public T run() {
      try {
         Class var10000 = this.spr_u201D_;
         String var10001 = sprpcr.spr_u2156__u201C_/* $VF was: spr⅖“ */("V2E\u001e_$E6_4T");
         Class[] var10002 = new Class[1];
         boolean var10004 = true;
         var10002[0] = Object.class;
         Method var1 = var10000.getMethod(var10001, var10002);
         var10000 = this.spr_u201D_;
         Object[] var10003 = new Object[1];
         boolean var10005 = true;
         var10003[0] = sprenh.spr_u2554__u2339_/* $VF was: spr╔⌹ */(this.spr_u2031_);
         return (T)var10000.cast(var1.invoke(null, var10003));
      } catch (Exception var2) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(
                  0,
                  sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0001J\u0017I\u0006\u0005\fJ\u0016\u0005\u000bK\u0014J\t@BB\u0007Q+K\u0011Q\u0003K\u0001@BJ\f\u0005\u0016\\\u0012@B"
                  )
               )
               .append(var2.getMessage())
               .toString(),
            var2
         );
      }
   }
}
