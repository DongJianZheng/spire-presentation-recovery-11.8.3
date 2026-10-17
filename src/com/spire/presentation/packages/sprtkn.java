package com.spire.presentation.packages;

@sprtea
public abstract class sprtkn extends sprbln {
   private String spr_u203C_;
   private int spr_u201D_ = -1;
   private sprgeja spr_u2031_;

   @sprtea
   public void spr_u2539__u250B_/* $VF was: spr┹┋ */(int i) {
      this.spr_u201D_ = i;
   }

   @sprtea
   public abstract String spr_u201C__u250A_/* $VF was: spr“┊ */();

   @sprtea
   public abstract void spr_u232D__u00A9_/* $VF was: spr⌭© */(sprfy sprfy, sprmjp sprmjp);

   public sprtkn(sprgdo sprgdo, sprgeja sprgeja, String s) {
      super(sprgdo);
      this.spr_u2031_ = sprgeja.spr_u2031_;
      this.spr_u2031_ = sprgeja;
      this.spr_u203C_ = s;
   }

   @Override
   public void spr_u2582__u250C_/* $VF was: spr▂┌ */(spryjn spryjn) {
      spryjn.spr_u251B__u250A_/* $VF was: spr┛┊ */();
      spryjn.spr_u2544__u250A_/* $VF was: spr╄┊ */(sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u0005^!B"), sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("~T?{>a"));
      spryjn.spr_u2544__u250A_/* $VF was: spr╄┊ */(sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("~t$E%^!B"), this.spr_u201C__u250A_/* $VF was: spr“┊ */());
      spryjn.spr_u251A__u250A_/* $VF was: spr┚┊ */(sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u0003p2a"), this.spr_u2339__u2509_/* $VF was: spr⌹┉ */());
      if (sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(this.spr_u203C_)) {
         spryjn.spr_u232B__u250B_/* $VF was: spr⌫┋ */(sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u0012H?S4I%T"), this.spr_u203C_);
      }

      this.spr_u2533__u250C_/* $VF was: spr┳┌ */(spryjn);
      spryjn.spr_u2502__u250B_/* $VF was: spr│┋ */();
   }

   public abstract void spr_u2533__u250C_/* $VF was: spr┳┌ */(spryjn spryjn);

   @sprtea
   public int spr_u25A9__u250B_/* $VF was: spr▩┋ */() {
      return this.spr_u201D_;
   }

   @sprtea
   public sprgeja spr_u2339__u2509_/* $VF was: spr⌹┉ */() {
      return this.spr_u2031_;
   }
}
