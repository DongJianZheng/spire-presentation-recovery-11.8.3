package com.spire.presentation.packages;

public class sprlxx extends sprwmx {
   public static final int spr_u2018_ = 12000;
   private sprcby spr_u2020_;
   private sprxhy spr_u2026_;
   private sprcby spr_u203C_;
   private static int[] spr_u201D_;
   private sprcby spr_u2031_;

   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u203C_ != null ? this.spr_u203C_.spr_u2327_/* $VF was: spr⌧ */() : "";
   }

   public sprxhy spr_u257A__u2588_/* $VF was: spr╺█ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      sprujo sprujox = sprujo;
      long a = sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */();

      while (sprujox.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() < a) {
         sprppx ax;
         if ((ax = sprryx.spr_u2500__u2587_/* $VF was: spr─▇ */(sprujo, this)) instanceof sprcby) {
            switch (ax.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */()) {
               case 0:

                  this.spr_u2020_ = (sprcby)ax;
                  sprujox = sprujo;
                  break;
               case 1:
                  this.spr_u203C_ = (sprcby)ax;
                  sprujox = sprujo;
                  break;
               case 2:
                  this.spr_u2031_ = (sprcby)ax;
                  sprujox = sprujo;
                  break;
               default:
                  throw new Exception(sprxbc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0003%\u0003!\u001a M\r>:\u001f'\u0003)M<\b-\u0002<\t`"));
            }
         } else {
            if (!(ax instanceof sprxhy)) {
               throw new Exception(sprgxha.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u0012w\u0012s\u000br\\n\u0019\u007f\u0013n\u00182"));
            }

            this.spr_u2522__u2588_/* $VF was: spr┢█ */((sprxhy)ax);
            sprujox = sprujo;
         }
      }
   }

   static {
      int[] aint = new int[8];
      boolean flag = true;
      aint[0] = 4026;
      aint[1] = 0;
      aint[2] = 4026;
      aint[3] = 1;
      aint[4] = 4026;
      aint[5] = 2;
      aint[6] = 12001;
      aint[7] = Integer.MAX_VALUE;
      spr_u201D_ = aint;
   }

   @Override
   public int[] spr_u233E__u2556_/* $VF was: spr⌾╖ */() {
      return spr_u201D_;
   }

   public void spr_u252B__u2512_/* $VF was: spr┫┒ */(String s) {
      if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
         this.spr_u2020_ = null;
      } else {
         if (this.spr_u2020_ == null) {
            this.spr_u2020_ = new sprcby("", (short)0);
         }

         this.spr_u2020_.spr_u25A2__u2530_/* $VF was: spr▢┰ */(s);
      }
   }

   public String spr_u222F__u2588_/* $VF was: spr∯█ */(short i) {
      int a;
      for (int k = a = 0; k < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); k = ++a) {
         if (this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a) instanceof sprcby
            && ((sprcby)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */() == i) {
            return ((sprcby)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2327_/* $VF was: spr⌧ */();
         }
      }

      return "";
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      int i = 0;
      if (this.spr_u2020_ != null) {
         i += this.spr_u2020_.spr_u222B__u2518_/* $VF was: spr∫┘ */() + 8;
      }

      if (this.spr_u203C_ != null) {
         i += this.spr_u203C_.spr_u222B__u2518_/* $VF was: spr∫┘ */() + 8;
      }

      if (this.spr_u2031_ != null) {
         i += this.spr_u2031_.spr_u222B__u2518_/* $VF was: spr∫┘ */() + 8;
      }

      if (this.spr_u257A__u2588_/* $VF was: spr╺█ */() != null) {
         i += this.spr_u257A__u2588_/* $VF was: spr╺█ */().spr_u222B__u2518_/* $VF was: spr∫┘ */() + 8;
      }

      return i;
   }

   public void spr_u2511__u00A7_/* $VF was: spr┑§ */(String s) {
      if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
         this.spr_u203C_ = null;
      } else {
         if (this.spr_u203C_ == null) {
            this.spr_u203C_ = new sprcby("", (short)1);
         }

         this.spr_u203C_.spr_u25A2__u2530_/* $VF was: spr▢┰ */(s);
      }
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja);
      }

      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja);
      }

      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja);
      }

      if (this.spr_u257A__u2588_/* $VF was: spr╺█ */() != null) {
         this.spr_u257A__u2588_/* $VF was: spr╺█ */().spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja);
      } else {
         throw new Exception(sprxbc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u001f<\u0002<M'\u0003n.!\u0000#\b \u0019\u007f]\u000f\u0019!\u0000`"));
      }
   }

   public String spr_u257C__u2578_/* $VF was: spr╼╸ */() {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u2327_/* $VF was: spr⌧ */() : "";
   }

   public sprlxx() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(12000);
      this.spr_u2522__u2588_/* $VF was: spr┢█ */(new sprxhy());
   }

   public void spr_u3004__u2578_/* $VF was: spr〄╸ */(String s) {
      if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
         this.spr_u2031_ = null;
      } else {
         if (this.spr_u2031_ == null) {
            this.spr_u2031_ = new sprcby("", (short)2);
         }

         this.spr_u2031_.spr_u25A2__u2530_/* $VF was: spr▢┰ */(s);
      }
   }

   public String spr_u2555__u2509_/* $VF was: spr╕┉ */() {
      return this.spr_u2020_ != null ? this.spr_u2020_.spr_u2327_/* $VF was: spr⌧ */() : "";
   }

   private void spr_u2522__u2588_(sprxhy value) {
      this.spr_u2026_ = value;
   }
}
