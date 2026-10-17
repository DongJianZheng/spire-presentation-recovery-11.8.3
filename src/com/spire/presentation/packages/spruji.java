package com.spire.presentation.packages;


import com.spire.presentation.packages.sprebi;
import com.spire.presentation.packages.sprpdp;
import com.spire.presentation.packages.sprsek;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprtxk;
import com.spire.presentation.packages.spruaf;
import com.spire.presentation.packages.spruci;
import com.spire.presentation.packages.sprvtb;
import com.spire.presentation.packages.sprxci;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.spryei;
import com.spire.presentation.packages.sprzhi;
import java.security.PrivilegedActionException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;

public class spruji {
   private static final Method spr_u2026_;
   public static final Class spr_u203C_ = spruci.spr_u2023__u222F_/* $VF was: spr‣∯ */(
      spruji.class, sprvtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("P(L(BgY;C9N&\u0014:J,Yg}\nw\u0019[;[$_=_;i9_*")
   );
   private static final Constructor spr_u201D_;
   private static final Method spr_u2031_;

   static {
      if (spr_u203C_ != null) {
         spr_u201D_ = spr_u2154__u233C_/* $VF was: spr⅔⌼ */();
         spr_u2026_ = spr_u257C__u233E_/* $VF was: spr╼⌾ */(sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("(c;R\u0003c!"));
         spr_u2031_ = spr_u257C__u233E_/* $VF was: spr╼⌾ */(sprvtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("._=s\u001f"));
      } else {
         spr_u201D_ = null;
         spr_u2026_ = null;
         spr_u2031_ = null;
      }
   }

   public static AlgorithmParameterSpec spr_u253D__u233E_/* $VF was: spr┽⌾ */(sprxgf sprxgf) throws InvalidParameterSpecException {
      try {
         sprsek sprsek = com.spire.presentation.packages.sprsek.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf);
         Constructor constructor = spr_u201D_;
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(sprsek.spr_u2159__u222B_/* $VF was: spr⅙∫ */() * 8);
         aobject[1] = sprsek.spr_u2587__u2013_/* $VF was: spr▇– */();
         return (AlgorithmParameterSpec)constructor.newInstance(aobject);
      } catch (Exception exception) {
         throw new InvalidParameterSpecException(
            new StringBuilder().insert(0, sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fi!u;t:e;o ho`.o#c+<o")).append(exception.getMessage()).toString()
         );
      }
   }

   public static com.spire.presentation.packages.sprtxk spr_u2102__u233E_(com.spire.presentation.packages.sprtpk arg0, java.security.spec.AlgorithmParameterSpec arg1) throws java.security.InvalidAlgorithmParameterException {
      try {
         com.spire.presentation.packages.sprzhi recoveredValue1 = new com.spire.presentation.packages.sprzhi((com.spire.presentation.packages.sprtpk)(arg0), (java.security.spec.AlgorithmParameterSpec)(arg1));
         java.lang.Object recoveredValue2 = java.security.AccessController.doPrivileged((java.security.PrivilegedExceptionAction)(recoveredValue1));
         com.spire.presentation.packages.sprtxk recoveredValue3 = (com.spire.presentation.packages.sprtxk)((java.lang.Object)(recoveredValue2));
         return (com.spire.presentation.packages.sprtxk)(recoveredValue3);
      } catch (java.lang.Exception recoveredValue4) {
         java.security.InvalidAlgorithmParameterException recoveredValue8 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprvtb.spr_u2156__u201C_((java.lang.String)(("y(T'U=\u001a9H&Y,I:\u001a\u000ey\u0004j(H(W,N,H\u001aJ,Yg"))))));
         throw recoveredValue8;
      }
   }

   public static boolean spr_u215F__u233C_/* $VF was: spr⅟⌼ */(Class oclass) {
      return spr_u203C_ == oclass;
   }

   public static boolean spr_u2159__u233C_/* $VF was: spr⅙⌼ */() {
      return spr_u201D_ != null;
   }

   public static boolean spr_u2524__u233E_/* $VF was: spr┤⌾ */() {
      return spr_u203C_ != null;
   }

   public static boolean spr_u25A4__u233E_/* $VF was: spr▤⌾ */(AlgorithmParameterSpec algorithmparameterspec) {
      return spr_u203C_ != null && spr_u203C_.isInstance(algorithmparameterspec);
   }

   public static com.spire.presentation.packages.sprsek spr_u2155__u233C_(java.security.spec.AlgorithmParameterSpec arg0) throws java.security.spec.InvalidParameterSpecException {
      try {
         com.spire.presentation.packages.sprebi recoveredValue1 = new com.spire.presentation.packages.sprebi((java.security.spec.AlgorithmParameterSpec)(arg0));
         java.lang.Object recoveredValue2 = java.security.AccessController.doPrivileged((java.security.PrivilegedExceptionAction)(recoveredValue1));
         com.spire.presentation.packages.sprsek recoveredValue3 = (com.spire.presentation.packages.sprsek)((java.lang.Object)(recoveredValue2));
         return (com.spire.presentation.packages.sprsek)(recoveredValue3);
      } catch (java.lang.Exception recoveredValue4) {
         java.security.spec.InvalidParameterSpecException recoveredValue8 = new java.security.spec.InvalidParameterSpecException((java.lang.String)((com.spire.presentation.packages.sprpdp.spr_u2156__u201C_((java.lang.String)(("\fg!h rov=i,c<uoA\fK\u001fg=g\"c;c=U?c,"))))));
         throw recoveredValue8;
      }
   }

   
       public static /* synthetic */ Method spr_u2584__u2022_() {
           return spr_u2026_;
       }

   public static Method spr_u2587__uFE3B_() {
      return spr_u2031_;
   }

   private static /* synthetic */ Method spr_u257C__u233E_(String arg0) {
        try {
            return (Method)AccessController.doPrivileged(new sprxci(arg0));
        }
        catch (PrivilegedActionException privilegedActionException) {
            return null;
        }
    }

   private static java.lang.reflect.Constructor spr_u2154__u233C_() {
      try {
         com.spire.presentation.packages.spryei recoveredValue1 = new com.spire.presentation.packages.spryei();
         java.lang.Object recoveredValue2 = java.security.AccessController.doPrivileged((java.security.PrivilegedExceptionAction)(recoveredValue1));
         java.lang.reflect.Constructor recoveredValue3 = (java.lang.reflect.Constructor)((java.lang.Object)(recoveredValue2));
         return (java.lang.reflect.Constructor)(recoveredValue3);
      } catch (java.security.PrivilegedActionException recoveredValue4) {
         return (java.lang.reflect.Constructor)(null);
      }
   }
}
