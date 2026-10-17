package com.spire.presentation.packages;

@sprtea
public class sprtcp {
   private int spr_u203C_;
   private sprmjp spr_u201D_;
   private int spr_u2031_;

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();
      this.spr_u2031_ = -1;
   }

   public String spr_u2594__u2521_/* $VF was: spr▔┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprmjp.spr_u2514__u2521_/* $VF was: spr└┡ */(this.spr_u201D_)[this.spr_u2031_];
   }

   public Object spr_u2327__u2521_/* $VF was: spr⌧┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprmjp.spr_u2518__u2529_/* $VF was: spr┘┩ */(this.spr_u201D_)[this.spr_u2031_];
   }

   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();

      while (++this.spr_u2031_ < sprmjp.spr_u2476__u2521_/* $VF was: spr⑶┡ */(this.spr_u201D_)) {
         if (sprmjp.spr_u00AC__u2529_/* $VF was: spr¬┩ */(this.spr_u201D_)[this.spr_u2031_] >= 0) {
            return true;
         }
      }

      this.spr_u2031_ = -1;
      return false;
   }

   @sprtea
   public sprtcp(sprmjp sprmjp) {
      this.spr_u201D_ = sprmjp;
      this.spr_u203C_ = sprmjp.spr_u232C__u2529_/* $VF was: spr⌬┩ */(sprmjp);
      this.spr_u2031_ = -1;
   }


   private /* synthetic */ void spr_u253B__u2521_() {
           sprtcp sprtcp2 = this;
           if (sprtcp2.spr_u203C_ != sprmjp.spr_u232C__u2529_((sprmjp)sprtcp2.spr_u201D_)) {
               throw new IllegalStateException(sprwzq.spr_u2156__u201C_((String)"\n\r;E:\f=\u00117\n0\u0004,\u001c~\r?\u0016~\u0007;\u00000E=\r?\u000b9\u0000:I~\u00116\u0000~\u00000\u00103\u0000,\u0004*\f1\u000b~\u0006?\u000b~\u000b1\u0011~\u0015,\n=\u0000;\u0001p"));
           }
       }


   private void spr_u2539__u2521_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprtcp)(this)).spr_u2031_;
      if (!(recoveredValue0 != -1)) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.collections.CommentList.spr_u2156__u201C_((java.lang.String)(("\u000f\fn\u0007 \u0017#\u0007<\u0003:\u000b!\fn\u0011&\r;\u000e*B,\u0007n\u0011:\u0003<\u0016+\u0006n\u0000+\u0004!\u0010+B/\u0001-\u0007=\u0011'\f)B-\u0017<\u0010+\f:B%\u00077B!\u0010n\u0014/\u000e;\u0007`"))))));
         throw recoveredValue4;
      }
      return;
   }
}
