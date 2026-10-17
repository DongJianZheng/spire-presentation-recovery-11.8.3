package com.spire.presentation.packages;

public class sprcgm extends sprqqe implements sprlm {
   private sprxgf spr_u2031_ ;

   public boolean spr_u258C__u21AE_/* $VF was: spr▌↮ */() {
      return this.spr_u2031_ instanceof sprlem;
   }

   public static sprcgm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      if (!i) {
         throw new IllegalArgumentException(
            sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "<\u00030\u0002<\u000e\u007f\u0002+\u000e2K2\u001e,\u001f\u007f\t:K:\u0013/\u00076\b6\u001f3\u0012\u007f\u001f>\f8\u000e;"
            )
         );
      } else {
         return spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm.spr_u2525__u2502_/* $VF was: spr┥│ */());
      }
   }

   public boolean spr_u2544__u21AE_/* $VF was: spr╄↮ */() {
      return this.spr_u2031_ instanceof sprfan;
   }

   public sprxgf spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   

   

   public static sprcgm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprcgm) {
         return (sprcgm)object;
      }

      if (object instanceof sprxgf) {
         return new sprcgm((sprxgf)object);
      }

      if (object instanceof byte[]) {
         try {
            return new sprcgm(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object));
         } catch (Exception exception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0001T\u0015X\u0018_TN\u001b\u001a\u0004[\u0006I\u0011\u001a\u0011T\u0017U\u0010_\u0010\u001a\u0010[\u0000[N\u001a"
                     )
                  )
                  .append(exception.getMessage())
                  .toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u00054\u00050\u001c1K0\t5\u000e<\u001f\u007f\u00021K8\u000e+\"1\u0018+\n1\b:Cv")
         );
      }
   }


   private sprcgm(com.spire.presentation.packages.sprxgf arg0) {
      super();
      this.spr_u2031_ = null;
      this.spr_u2031_ = arg0;
      return;
   }

   public sprcgm(com.spire.presentation.packages.sprfan arg0) {
      super();
      this.spr_u2031_ = null;
      this.spr_u2031_ = arg0;
      return;
   }

   public sprcgm(com.spire.presentation.packages.sprlem arg0) {
      super();
      this.spr_u2031_ = null;
      this.spr_u2031_ = arg0;
      return;
   }

   public sprcgm(com.spire.presentation.packages.sprhfm arg0) {
      super();
      this.spr_u2031_ = null;
      com.spire.presentation.packages.sprxgf recoveredValue0 = ((com.spire.presentation.packages.sprhfm)(arg0)).spr_u201C_();
      this.spr_u2031_ = recoveredValue0;
      return;
   }
}
