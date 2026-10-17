package com.spire.presentation.packages;

public class sprvkca {
   private final String spr_u203C_;
   private final String spr_u201D_;
   private final String spr_u2031_;

   public final String spr_u2510__u2157_/* $VF was: spr┐⅗ */() {
      return this.spr_u201D_;
   }

   public sprvkca(Package opackage) {
      sprdhea.spr_u2042__u2121_/* $VF was: spr⁂℡ */(opackage, sprlhz.spr_u2156__u201C_/* $VF was: spr⅖“ */("M:^0\\<X"));
      String s = opackage.getImplementationTitle();
      this.spr_u203C_ = s != null ? s : opackage.getName();
      String s1 = opackage.getImplementationVendor();
      this.spr_u201D_ = s1 != null ? s1 : spr_u25CF__u2157_/* $VF was: spr●⅗ */(opackage);
      String s2 = opackage.getImplementationVersion();
      this.spr_u2031_ = s2 != null ? s2 : this.spr_u2580__u2157_/* $VF was: spr▀⅗ */(opackage);
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, this.spr_u203C_)
         .append(sprlhz.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u001d"))
         .append(this.spr_u2031_)
         .append(sprrbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u0010LR"))
         .append(this.spr_u201D_)
         .toString();
   }

   public final String spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_;
   }

   private java.lang.String spr_u2580__u2157_(java.lang.Package arg0) {
      java.lang.String recoveredValue0 = ((java.lang.Package)(arg0)).getName();
      java.lang.String recoveredValue1 = "\u0011Z\u001f\u001b\u0006B\u0017Y\u0004P\u001fZ\u001c^\u0017L\u0001";
      java.lang.String recoveredValue2 = com.spire.presentation.packages.sprrbfa.spr_u2156__u201C_((java.lang.String)(recoveredValue1));
      boolean recoveredValue3 = ((java.lang.String)(recoveredValue0)).startsWith((java.lang.String)(recoveredValue2));
      if (!((recoveredValue3 ? 1 : 0) == 0)) {
         java.lang.String recoveredValue4 = "y\u001ek";
         java.lang.String recoveredValue5 = com.spire.presentation.packages.sprlhz.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
         return (java.lang.String)(recoveredValue5);
      }
      java.lang.String recoveredValue6 = "'[\u0001E\u0017V\u001bS\u001bP\u0016";
      java.lang.String recoveredValue7 = com.spire.presentation.packages.sprrbfa.spr_u2156__u201C_((java.lang.String)(recoveredValue6));
      return (java.lang.String)(recoveredValue7);
   }

   private static java.lang.String spr_u25CF__u2157_(java.lang.Package arg0) {
      java.lang.String recoveredValue0 = ((java.lang.Package)(arg0)).getName();
      java.lang.String recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = "^4PuI,X7K>P4S0X\"N";
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprlhz.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
      boolean recoveredValue4 = ((java.lang.String)(recoveredValue0)).startsWith((java.lang.String)(recoveredValue3));
      if (!((recoveredValue4 ? 1 : 0) == 0)) {
         java.lang.String recoveredValue5 = "&B\u0017Y\u0004P?Z\u001c^\u0017L\u0001";
         java.lang.String recoveredValue6 = com.spire.presentation.packages.sprrbfa.spr_u2156__u201C_((java.lang.String)(recoveredValue5));
         return (java.lang.String)(recoveredValue6);
      }
      return (java.lang.String)(recoveredValue1);
   }
}
