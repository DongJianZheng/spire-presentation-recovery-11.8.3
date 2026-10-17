package com.spire.presentation.packages;

public class sprcqq extends RuntimeException {
   private static final String spr_u201D_ = "Exception of type System.Exception was thrown.";
   public int spr_u2031_;

   public sprvfia spr_u2583_/* $VF was: spr▃ */() {
      return spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(this.getClass());
   }

   public void spr_uFE34__u252E_/* $VF was: spr︴┮ */(int i) {
      this.spr_u2103__u252E_/* $VF was: spr℃┮ */(i);
   }

   public sprcqq(String s, Throwable throwable) {
      super(s, throwable);
   }

   public int spr_u25A5__u252E_/* $VF was: spr▥┮ */() {
      return this.spr_u2031_;
   }

   public void spr_u2103__u252E_/* $VF was: spr℃┮ */(int i) {
      this.spr_u2031_ = i;
   }

   public sprcqq(Throwable throwable) {
      super(throwable);
   }

   public sprcqq() {
      super("Exception of type System.Exception was thrown.");
   }

   @Override
   public String toString() {
      String s;
      String s1;
      sprcqq sprcqq;
      if ((s1 = this.getMessage()) != null && s1.length() > 0) {
         s = new StringBuilder().insert(0, this.getClass().toString()).append(": ").append(s1).toString();
         sprcqq = this;
      } else {
         sprcqq = this;
         s = this.getClass().toString();
      }

      if (sprcqq.getCause() != null) {
         s = new StringBuilder()
            .insert(0, s)
            .append(sprrxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0010v\u0010e\u001d"))
            .append(this.getCause().toString())
            .append(sprbcja.spr_u2026_)
            .append(sprjyk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e`\u000e"))
            .append(sprrxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u0010v\u001d\u001eS?\u001d4[{T5S>O{X#^>M/T4S{N/\\8V{I)\\8X{\u0010v\u0010"))
            .toString();
      }

      if (this.getStackTrace() != null && this.getStackTrace().length > 0) {
         StackTraceElement[] astacktraceelement;
         int i = (astacktraceelement = this.getStackTrace()).length;

         int j;
         for (int k = j = 0; k < i; k = j) {
            StackTraceElement stacktraceelement = astacktraceelement[j];
            StringBuilder stringbuilder = new StringBuilder().insert(0, s).append(sprbcja.spr_u2026_);
            String s2 = stacktraceelement.toString();
            j++;
            s = stringbuilder.append(s2).toString();
         }
      }

      return s;
   }

   public Throwable spr_u2156__u252E_/* $VF was: spr⅖┮ */() {
      return this.getCause();
   }

   public sprcqq(String s) {
      super(s);
   }
}
