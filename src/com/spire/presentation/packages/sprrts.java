package com.spire.presentation.packages;

public class sprrts extends sprvzs {
   private String[] spr_u201D_;
   private String spr_u2031_;

   public sprrts(sprlnga sprlnga) {
      super(sprlnga);
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "http://schemas.openxmlformats.org/presentationml/2006/main";
      astring[1] = "http://schemas.openxmlformats.org/drawingml/2006/main";
      astring[2] = "http://schemas.openxmlformats.org/drawingml/2006/chart";
      astring[3] = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
      this.spr_u201D_ = astring;
   }

   public sprrts() {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "http://schemas.openxmlformats.org/presentationml/2006/main";
      astring[1] = "http://schemas.openxmlformats.org/drawingml/2006/main";
      astring[2] = "http://schemas.openxmlformats.org/drawingml/2006/chart";
      astring[3] = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
      this.spr_u201D_ = astring;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      String a = this.spr_u2157__u253A_/* $VF was: spr⅗┺ */();
      String[] ax = this.spr_u201D_;
      int i = this.spr_u201D_.length;

      int axx;
      for (int k = axx = 0; k < i; k = ++axx) {
         String s3 = ax[axx];
         String axxx;
         if ((axxx = sprnmga.spr_u3027__u2018_/* $VF was: spr〧‘ */(s3)) != null) {
            a = a.replace(
               sprquba.spr_u2156__u201C_/* $VF was: spr⅖“ */("J@\u0007T\u0004KP")
                  + axxx
                  + sprjsr.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ly")
                  + s3
                  + sprquba.spr_u2156__u201C_/* $VF was: spr⅖“ */("H"),
               ""
            );
         }
      }

      sprnmga.spr_u21C6__u00A9_/* $VF was: spr⇆© */(a);
   }

   public void spr_u2540__u2555_/* $VF was: spr╀╕ */(String s) {
      this.spr_u2031_ = s;
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      this.spr_u2031_ = sprlnga.spr_u2546__u2542_/* $VF was: spr╆╂ */();
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   public String spr_u2157__u253A_/* $VF was: spr⅗┺ */() {
      return this.spr_u2031_;
   }
}
