package com.spire.presentation.packages;

@sprtea
public class sprcnp {
   private int spr_u203C_;
   private sprlpp spr_u201D_;
   private int spr_u2031_;

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();
      this.spr_u2031_ = -1;
   }

   @sprtea
   public sprcnp(sprlpp sprlpp) {
      this.spr_u201D_ = sprlpp;
      this.spr_u203C_ = sprlpp.spr_u2519__u2522_/* $VF was: spr┙┢ */(sprlpp);
      this.spr_u2031_ = -1;
   }

   public Object spr_u2594__u2521_/* $VF was: spr▔┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprlpp.spr_u2031__u2522_/* $VF was: spr‱┢ */(this.spr_u201D_)[this.spr_u2031_];
   }

   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();

      while (++this.spr_u2031_ < sprlpp.spr_u2446__u2522_/* $VF was: spr⑆┢ */(this.spr_u201D_)) {
         if (sprlpp.spr_u252C__u2529_/* $VF was: spr┬┩ */(this.spr_u201D_)[this.spr_u2031_] >= 0) {
            return true;
         }
      }

      this.spr_u2031_ = -1;
      return false;
   }

   public Object spr_u2327__u2521_/* $VF was: spr⌧┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprlpp.spr_u2544__u2529_/* $VF was: spr╄┩ */(this.spr_u201D_)[this.spr_u2031_];
   }


   private /* synthetic */ void spr_u253B__u2521_() {
           sprcnp sprcnp2 = this;
           if (sprcnp2.spr_u203C_ != sprlpp.spr_u2519__u2522_((sprlpp)sprcnp2.spr_u201D_)) {
               throw new IllegalStateException(sprplc.spr_u2156__u201C_((String)"\u0019\u000e(F)\u000f.\u0012$\t#\u0007?\u001fm\u000e,\u0015m\u0004(\u0003#F.\u000e,\b*\u0003)Jm\u0012%\u0003m\u0003#\u0013 \u0003?\u00079\u000f\"\bm\u0005,\bm\b\"\u0012m\u0016?\t.\u0003(\u0002c"));
           }
       }


   private /* synthetic */ void spr_u2539__u2521_() {
           if (this.spr_u2031_ == -1) {
               throw new IllegalStateException(sprwtba.spr_u2156__u201C_((String)"\u001eV\u007f]1M2]-Y+Q0V\u007fK7W*T;\u0018=]\u007fK+Y-L:\\\u007fZ:^0J:\u0018>[<],K6V8\u0018<M-J:V+\u00184]&\u00180J\u007fN>T*]q"));
           }
       }
}
